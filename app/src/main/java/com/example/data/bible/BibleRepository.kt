package com.example.data.bible

import com.example.data.local.BibleDao
import com.example.data.local.BibleVerseEntity
import com.example.data.local.BibleVersionEntity
import com.example.data.local.BookmarkEntity
import com.example.data.local.QuizCompletionEntity
import com.example.data.local.ReadingPlanEntity
import com.example.data.local.StudyProgressDao
import com.example.data.local.WeeklyExamResultEntity
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.withContext
import java.text.Normalizer

data class BookOccurrenceCount(
    val bookIndex: Int,
    val bookName: String,
    val testament: String,
    val occurrences: Int
)

data class BibleSearchSummary(
    val query: String,
    val versionCode: String,
    val isFullTextInstalled: Boolean,
    val totalOccurrences: Int,
    val matchingVersesCount: Int,
    val oldTestamentOccurrences: Int,
    val newTestamentOccurrences: Int,
    val topBooks: List<BookOccurrenceCount>,
    val matches: List<BibleVerseEntity>
)

class BibleRepository(
    private val bibleDao: BibleDao,
    private val studyDao: StudyProgressDao,
    private val downloader: BibleTranslationDownloader
) {
    val versionsFlow: Flow<List<BibleVersionEntity>> = bibleDao.observeVersions()
    val bookmarksFlow: Flow<List<BookmarkEntity>> = studyDao.observeBookmarks()
    val readingPlansFlow: Flow<List<ReadingPlanEntity>> = studyDao.observeReadingPlans()
    val allQuizCompletionsFlow: Flow<List<QuizCompletionEntity>> = studyDao.observeAllQuizCompletions()
    val weeklyExamResultsFlow: Flow<List<WeeklyExamResultEntity>> = studyDao.observeWeeklyExamResults()

    fun observeChapterVerses(versionCode: String, bookIndex: Int, chapter: Int): Flow<List<BibleVerseEntity>> =
        bibleDao.observeChapterVerses(versionCode, bookIndex, chapter)

    fun observeAvailableChapters(versionCode: String, bookIndex: Int): Flow<List<Int>> =
        bibleDao.observeAvailableChapters(versionCode, bookIndex)

    fun observeQuizCompletionsForCycle(cycleNumber: Int): Flow<List<QuizCompletionEntity>> =
        studyDao.observeQuizCompletions(cycleNumber)

    suspend fun ensureSeeded() = withContext(Dispatchers.IO) {
        val existingAcf = bibleDao.getVersion("ACF")
        if (existingAcf == null) {
            val starterVerses = BuiltInBibleData.buildOfflineStarterVerses()
            val versions = BuiltInBibleData.catalogVersions.map { v ->
                if (v.versionCode == "ACF") v.copy(verseCount = starterVerses.size) else v
            }
            bibleDao.upsertVersions(versions)
            bibleDao.replaceVersionVerses("ACF", starterVerses)
        } else {
            // Ensure catalog versions exist
            BuiltInBibleData.catalogVersions.forEach { cat ->
                if (bibleDao.getVersion(cat.versionCode) == null) {
                    bibleDao.upsertVersion(cat)
                }
            }
            if (bibleDao.countVersesForVersion("ACF") == 0) {
                val starterVerses = BuiltInBibleData.buildOfflineStarterVerses()
                bibleDao.replaceVersionVerses("ACF", starterVerses)
                bibleDao.upsertVersion(existingAcf.copy(verseCount = starterVerses.size, isDownloaded = true))
            }
        }

        if (studyDao.countReadingPlans() == 0) {
            studyDao.insertReadingPlans(DailyVerseAndPlansData.defaultReadingPlans())
        }
    }

    suspend fun downloadTranslation(
        version: BibleVersionEntity,
        onProgress: (DownloadProgress) -> Unit
    ): Result<Int> = downloader.downloadVersion(version, onProgress)

    suspend fun removeDownloadedVersion(version: BibleVersionEntity) = withContext(Dispatchers.IO) {
        if (version.isBuiltIn) {
            val starter = BuiltInBibleData.buildOfflineStarterVerses()
            bibleDao.replaceVersionVerses(version.versionCode, starter)
            bibleDao.upsertVersion(
                version.copy(
                    isDownloaded = true,
                    isFullTextDownloaded = false,
                    verseCount = starter.size
                )
            )
        } else {
            bibleDao.deleteVersesForVersion(version.versionCode)
            bibleDao.upsertVersion(
                version.copy(
                    isDownloaded = false,
                    isFullTextDownloaded = false,
                    downloadedAt = 0L
                )
            )
        }
    }

    suspend fun searchTermWithExactCounts(
        versionCode: String,
        rawQuery: String
    ): BibleSearchSummary = withContext(Dispatchers.IO) {
        val cleanQuery = rawQuery.trim()
        val version = bibleDao.getVersion(versionCode)
        val isFull = version?.isFullTextDownloaded == true
        if (cleanQuery.isBlank()) {
            return@withContext BibleSearchSummary(
                query = "",
                versionCode = versionCode,
                isFullTextInstalled = isFull,
                totalOccurrences = 0,
                matchingVersesCount = 0,
                oldTestamentOccurrences = 0,
                newTestamentOccurrences = 0,
                topBooks = emptyList(),
                matches = emptyList()
            )
        }

        val normalizedQuery = normalizeForSearch(cleanQuery)
        val allVerses = bibleDao.getAllVersesForVersion(versionCode)
        var totalOccurrences = 0
        var atOccurrences = 0
        var ntOccurrences = 0
        val bookCounts = LinkedHashMap<Int, BookOccurrenceCount>()
        val matchedVerses = mutableListOf<BibleVerseEntity>()

        for (v in allVerses) {
            val normalizedText = normalizeForSearch(v.text)
            val normalizedRef = normalizeForSearch("${v.bookName} ${v.chapter}:${v.verse}")
            val occurrencesInText = countSubstringOccurrences(normalizedText, normalizedQuery)
            val refMatched = occurrencesInText == 0 && normalizedRef.contains(normalizedQuery)
            if (occurrencesInText > 0 || refMatched) {
                val weight = if (occurrencesInText > 0) occurrencesInText else 1
                totalOccurrences += weight
                if (v.testament == "AT") atOccurrences += weight else ntOccurrences += weight
                matchedVerses.add(v)
                val existing = bookCounts[v.bookIndex]
                bookCounts[v.bookIndex] = if (existing == null) {
                    BookOccurrenceCount(v.bookIndex, v.bookName, v.testament, weight)
                } else {
                    existing.copy(occurrences = existing.occurrences + weight)
                }
            }
        }

        val sortedBooks = bookCounts.values.sortedByDescending { it.occurrences }.take(8)
        BibleSearchSummary(
            query = cleanQuery,
            versionCode = versionCode,
            isFullTextInstalled = isFull,
            totalOccurrences = totalOccurrences,
            matchingVersesCount = matchedVerses.size,
            oldTestamentOccurrences = atOccurrences,
            newTestamentOccurrences = ntOccurrences,
            topBooks = sortedBooks,
            matches = matchedVerses.take(150)
        )
    }

    suspend fun searchByThemeKeywords(
        versionCode: String,
        topic: BibleThemeTopic
    ): BibleSearchSummary = withContext(Dispatchers.IO) {
        val version = bibleDao.getVersion(versionCode)
        val isFull = version?.isFullTextDownloaded == true
        val normalizedKeywords = topic.keywords.map { normalizeForSearch(it) }
        val allVerses = bibleDao.getAllVersesForVersion(versionCode)
        var totalOccurrences = 0
        var atOccurrences = 0
        var ntOccurrences = 0
        val bookCounts = LinkedHashMap<Int, BookOccurrenceCount>()
        val matched = mutableListOf<BibleVerseEntity>()

        for (v in allVerses) {
            val normText = normalizeForSearch(v.text)
            var verseCount = 0
            for (kw in normalizedKeywords) {
                verseCount += countSubstringOccurrences(normText, kw)
            }
            if (verseCount > 0) {
                totalOccurrences += verseCount
                if (v.testament == "AT") atOccurrences += verseCount else ntOccurrences += verseCount
                matched.add(v)
                val existing = bookCounts[v.bookIndex]
                bookCounts[v.bookIndex] = if (existing == null) {
                    BookOccurrenceCount(v.bookIndex, v.bookName, v.testament, verseCount)
                } else {
                    existing.copy(occurrences = existing.occurrences + verseCount)
                }
            }
        }

        BibleSearchSummary(
            query = "Tema: ${topic.title}",
            versionCode = versionCode,
            isFullTextInstalled = isFull,
            totalOccurrences = totalOccurrences,
            matchingVersesCount = matched.size,
            oldTestamentOccurrences = atOccurrences,
            newTestamentOccurrences = ntOccurrences,
            topBooks = bookCounts.values.sortedByDescending { it.occurrences }.take(8),
            matches = matched.take(120)
        )
    }

    private fun normalizeForSearch(input: String): String {
        val decomposed = Normalizer.normalize(input.lowercase(), Normalizer.Form.NFD)
        return decomposed.replace(Regex("\\p{InCombiningDiacriticalMarks}+"), "")
    }

    private fun countSubstringOccurrences(text: String, needle: String): Int {
        if (needle.isEmpty()) return 0
        var count = 0
        var idx = text.indexOf(needle, 0)
        while (idx >= 0) {
            count++
            idx = text.indexOf(needle, idx + needle.length)
        }
        return count
    }

    suspend fun toggleBookmark(verse: BibleVerseEntity, existingBookmarks: List<BookmarkEntity>) {
        val found = existingBookmarks.firstOrNull {
            it.bookIndex == verse.bookIndex &&
                it.chapter == verse.chapter &&
                it.verse == verse.verse &&
                it.versionCode == verse.versionCode
        }
        if (found != null) {
            studyDao.deleteBookmark(found.id)
        } else {
            studyDao.insertBookmark(
                BookmarkEntity(
                    versionCode = verse.versionCode,
                    bookIndex = verse.bookIndex,
                    bookName = verse.bookName,
                    chapter = verse.chapter,
                    verse = verse.verse,
                    text = verse.text
                )
            )
        }
    }

    suspend fun deleteBookmark(id: Long) = studyDao.deleteBookmark(id)

    suspend fun toggleReadingPlanDay(plan: ReadingPlanEntity, day: Int) {
        val current = plan.completedDaySet().toMutableSet()
        if (!current.add(day)) {
            current.remove(day)
        }
        val updated = plan.copy(completedDaysCsv = current.sorted().joinToString(","))
        studyDao.updateReadingPlan(updated)
    }

    suspend fun createCustomReadingPlan(title: String, focusArea: String, days: Int) {
        val plan = DailyVerseAndPlansData.generateCustomPlan(title, focusArea, days)
        studyDao.insertReadingPlan(plan)
    }

    suspend fun deleteReadingPlan(id: Long) = studyDao.deleteReadingPlan(id)

    suspend fun recordDailyQuizCompletion(cycleNumber: Int, dayNumber: Int, score: Int, total: Int) {
        studyDao.upsertQuizCompletion(
            QuizCompletionEntity(
                cycleNumber = cycleNumber,
                dayNumber = dayNumber,
                score = score,
                totalQuestions = total
            )
        )
    }

    suspend fun recordWeeklyExamResult(
        weekKey: String,
        weekLabel: String,
        isOfficialSunday: Boolean,
        score: Int,
        total: Int,
        durationSeconds: Int
    ) {
        studyDao.insertWeeklyExamResult(
            WeeklyExamResultEntity(
                weekKey = weekKey,
                weekLabel = weekLabel,
                isOfficialSunday = isOfficialSunday,
                score = score,
                totalQuestions = total,
                durationSeconds = durationSeconds
            )
        )
    }
}
