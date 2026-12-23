package com.example.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.audio.AudioPlaybackState
import com.example.data.audio.AudioQueueItem
import com.example.data.audio.BibleAudioPlayer
import com.example.data.bible.BibleBooksCatalog
import com.example.data.bible.BibleRepository
import com.example.data.bible.BibleSearchSummary
import com.example.data.bible.BibleThemeTopic
import com.example.data.bible.BibleTranslationDownloader
import com.example.data.bible.DailyVerseAndPlansData
import com.example.data.bible.DailyVerseItem
import com.example.data.bible.DownloadProgress
import com.example.data.local.AppDatabase
import com.example.data.local.BibleVerseEntity
import com.example.data.local.BibleVersionEntity
import com.example.data.local.BookmarkEntity
import com.example.data.local.QuizCompletionEntity
import com.example.data.local.ReadingPlanEntity
import com.example.data.local.WeeklyExamResultEntity
import com.example.data.prefs.UserPreferences
import com.example.data.prefs.UserPreferencesRepository
import com.example.data.quiz.QuizEngine
import com.example.data.quiz.SundayExamInfo
import com.example.ui.theme.PastelThemeId
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

@OptIn(ExperimentalCoroutinesApi::class)
class AppViewModel(application: Application) : AndroidViewModel(application) {

    private val database = AppDatabase.getInstance(application)
    private val downloader = BibleTranslationDownloader(database.bibleDao())
    private val repository = BibleRepository(database.bibleDao(), database.studyProgressDao(), downloader)
    private val prefsRepo = UserPreferencesRepository(application)
    private val audioPlayer = BibleAudioPlayer(application)

    val preferences: StateFlow<UserPreferences> = prefsRepo.preferencesFlow.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = UserPreferences()
    )

    val versions: StateFlow<List<BibleVersionEntity>> = repository.versionsFlow.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )

    val bookmarks: StateFlow<List<BookmarkEntity>> = repository.bookmarksFlow.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )

    val readingPlans: StateFlow<List<ReadingPlanEntity>> = repository.readingPlansFlow.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )

    val weeklyExamResults: StateFlow<List<WeeklyExamResultEntity>> = repository.weeklyExamResultsFlow.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )

    val quizCompletions: StateFlow<List<QuizCompletionEntity>> = preferences
        .map { it.quizCycleNumber }
        .distinctUntilChanged()
        .flatMapLatest { cycle -> repository.observeQuizCompletionsForCycle(cycle) }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    private val _selectedBookIndex = MutableStateFlow(0)
    val selectedBookIndex: StateFlow<Int> = _selectedBookIndex.asStateFlow()

    private val _selectedChapter = MutableStateFlow(1)
    val selectedChapter: StateFlow<Int> = _selectedChapter.asStateFlow()

    val currentChapterVerses: StateFlow<List<BibleVerseEntity>> = combine(
        preferences.map { it.activeVersionCode }.distinctUntilChanged(),
        _selectedBookIndex,
        _selectedChapter
    ) { version, book, chapter -> Triple(version, book, chapter) }
        .flatMapLatest { (version, book, chapter) ->
            repository.observeChapterVerses(version, book, chapter)
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    val availableChaptersForBook: StateFlow<List<Int>> = combine(
        preferences.map { it.activeVersionCode }.distinctUntilChanged(),
        _selectedBookIndex
    ) { version, book -> version to book }
        .flatMapLatest { (version, book) ->
            repository.observeAvailableChapters(version, book)
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    val audioState: StateFlow<AudioPlaybackState> = audioPlayer.state

    private val _downloadProgress = MutableStateFlow<DownloadProgress?>(null)
    val downloadProgress: StateFlow<DownloadProgress?> = _downloadProgress.asStateFlow()

    private val _downloadMessage = MutableStateFlow<String?>(null)
    val downloadMessage: StateFlow<String?> = _downloadMessage.asStateFlow()

    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    private val _isSearching = MutableStateFlow(false)
    val isSearching: StateFlow<Boolean> = _isSearching.asStateFlow()

    private val _searchSummary = MutableStateFlow<BibleSearchSummary?>(null)
    val searchSummary: StateFlow<BibleSearchSummary?> = _searchSummary.asStateFlow()

    val dailyVerse: DailyVerseItem = DailyVerseAndPlansData.verseForToday()

    private val _sundayExamInfo = MutableStateFlow(QuizEngine.getCurrentSundayExamInfo())
    val sundayExamInfo: StateFlow<SundayExamInfo> = _sundayExamInfo.asStateFlow()

    init {
        viewModelScope.launch {
            repository.ensureSeeded()
            prefsRepo.ensureQuizStartEpochDay()
        }
        viewModelScope.launch {
            preferences.collect { prefs ->
                audioPlayer.setSpeechRate(prefs.ttsSpeed)
                val v = versions.value.firstOrNull { it.versionCode == prefs.activeVersionCode }
                if (v != null) {
                    audioPlayer.setLanguageTag(v.languageTag)
                }
            }
        }
    }

    fun selectBookAndChapter(bookIndex: Int, chapter: Int) {
        val safeBook = bookIndex.coerceIn(0, BibleBooksCatalog.books.lastIndex)
        val maxChap = BibleBooksCatalog.byIndex(safeBook).totalChapters
        val safeChap = chapter.coerceIn(1, maxChap)
        _selectedBookIndex.value = safeBook
        _selectedChapter.value = safeChap
        viewModelScope.launch {
            prefsRepo.setLastRead(safeBook, safeChap)
        }
    }

    fun setTheme(themeId: PastelThemeId) {
        viewModelScope.launch { prefsRepo.setTheme(themeId) }
    }

    fun setFontSize(sizeSp: Float) {
        viewModelScope.launch { prefsRepo.setFontSize(sizeSp) }
    }

    fun setTtsSpeed(speed: Float) {
        audioPlayer.setSpeechRate(speed)
        viewModelScope.launch { prefsRepo.setTtsSpeed(speed) }
    }

    fun selectVersion(version: BibleVersionEntity) {
        if (!version.isDownloaded) return
        audioPlayer.setLanguageTag(version.languageTag)
        viewModelScope.launch {
            prefsRepo.setActiveVersion(version.versionCode)
            if (_searchQuery.value.isNotBlank()) {
                performSearch(_searchQuery.value, version.versionCode)
            }
        }
    }

    fun downloadVersion(version: BibleVersionEntity) {
        if (_downloadProgress.value != null) return
        _downloadMessage.value = null
        viewModelScope.launch {
            val result = repository.downloadTranslation(version) { progress ->
                _downloadProgress.value = progress
            }
            _downloadProgress.value = null
            result.fold(
                onSuccess = { count ->
                    prefsRepo.setActiveVersion(version.versionCode)
                    audioPlayer.setLanguageTag(version.languageTag)
                    _downloadMessage.value = "${version.name} baixada com sucesso ($count versículos offline)!"
                },
                onFailure = { err ->
                    _downloadMessage.value = "Sem conexão ou erro no download: ${err.localizedMessage ?: "verifique sua internet"}."
                }
            )
        }
    }

    fun removeDownloadedVersion(version: BibleVersionEntity) {
        viewModelScope.launch {
            repository.removeDownloadedVersion(version)
            if (!version.isBuiltIn && preferences.value.activeVersionCode == version.versionCode) {
                prefsRepo.setActiveVersion("ACF")
            }
            _downloadMessage.value = if (version.isBuiltIn) {
                "Versão ${version.versionCode} restaurada para o pacote essencial offline."
            } else {
                "Tradução ${version.versionCode} removida do armazenamento local."
            }
        }
    }

    fun clearDownloadMessage() {
        _downloadMessage.value = null
    }

    fun updateSearchQuery(query: String) {
        _searchQuery.value = query
    }

    fun performSearch(
        query: String = _searchQuery.value,
        versionCode: String = preferences.value.activeVersionCode
    ) {
        _searchQuery.value = query
        if (query.isBlank()) {
            _searchSummary.value = null
            return
        }
        viewModelScope.launch {
            _isSearching.value = true
            _searchSummary.value = repository.searchTermWithExactCounts(versionCode, query)
            _isSearching.value = false
        }
    }

    fun searchByTheme(topic: BibleThemeTopic) {
        _searchQuery.value = topic.title
        viewModelScope.launch {
            _isSearching.value = true
            _searchSummary.value = repository.searchByThemeKeywords(preferences.value.activeVersionCode, topic)
            _isSearching.value = false
        }
    }

    fun toggleBookmark(verse: BibleVerseEntity) {
        viewModelScope.launch {
            repository.toggleBookmark(verse, bookmarks.value)
        }
    }

    fun deleteBookmark(id: Long) {
        viewModelScope.launch { repository.deleteBookmark(id) }
    }

    fun toggleReadingPlanDay(plan: ReadingPlanEntity, day: Int) {
        viewModelScope.launch { repository.toggleReadingPlanDay(plan, day) }
    }

    fun createCustomReadingPlan(title: String, focusArea: String, days: Int) {
        viewModelScope.launch { repository.createCustomReadingPlan(title, focusArea, days) }
    }

    fun deleteReadingPlan(id: Long) {
        viewModelScope.launch { repository.deleteReadingPlan(id) }
    }

    fun recordDailyQuizCompletion(dayNumber: Int, score: Int, total: Int) {
        viewModelScope.launch {
            repository.recordDailyQuizCompletion(
                cycleNumber = preferences.value.quizCycleNumber,
                dayNumber = dayNumber,
                score = score,
                total = total
            )
        }
    }

    fun startNextQuizCycle() {
        viewModelScope.launch {
            prefsRepo.startNewQuizCycle(preferences.value.quizCycleNumber + 1)
        }
    }

    fun refreshSundayExamInfo() {
        _sundayExamInfo.value = QuizEngine.getCurrentSundayExamInfo()
    }

    fun recordWeeklyExamResult(isOfficialSunday: Boolean, score: Int, total: Int, durationSeconds: Int) {
        val info = _sundayExamInfo.value
        viewModelScope.launch {
            repository.recordWeeklyExamResult(
                weekKey = info.weekKey,
                weekLabel = info.weekLabel,
                isOfficialSunday = isOfficialSunday,
                score = score,
                total = total,
                durationSeconds = durationSeconds
            )
        }
    }

    // Audio playback helpers
    fun playDailyVerseAudio() {
        audioPlayer.setLanguageTag("pt-BR")
        audioPlayer.playSingle(
            title = "Versículo do Dia · ${dailyVerse.reference}",
            text = "${dailyVerse.reference}. ${dailyVerse.text}",
            verseNumber = dailyVerse.verse
        )
    }

    fun playChapterAudio(verses: List<BibleVerseEntity>, startIndex: Int = 0) {
        if (verses.isEmpty()) return
        val first = verses.first()
        val version = versions.value.firstOrNull { it.versionCode == first.versionCode }
        if (version != null) {
            audioPlayer.setLanguageTag(version.languageTag)
        }
        val items = verses.map { v ->
            AudioQueueItem(
                id = "v_${v.bookIndex}_${v.chapter}_${v.verse}",
                label = "${v.bookName} ${v.chapter}:${v.verse}",
                verseNumber = v.verse,
                text = v.text
            )
        }
        audioPlayer.playQueue(
            title = "${first.bookName} ${first.chapter} (${first.versionCode})",
            items = items,
            startIndex = startIndex
        )
    }

    fun playArticleAudio(title: String, fullText: String) {
        audioPlayer.setLanguageTag("pt-BR")
        val paragraphs = fullText
            .split("\n\n")
            .map { it.trim() }
            .filter { it.isNotEmpty() }
            .ifEmpty { listOf(fullText) }
        val items = paragraphs.mapIndexed { idx, para ->
            AudioQueueItem(
                id = "art_$idx",
                label = title,
                verseNumber = idx + 1,
                text = para
            )
        }
        audioPlayer.playQueue(title = title, items = items, startIndex = 0)
    }

    fun toggleAudioPlayPause() = audioPlayer.togglePlayPause()
    fun skipAudioNext() = audioPlayer.skipNext()
    fun skipAudioPrevious() = audioPlayer.skipPrevious()
    fun stopAudio() = audioPlayer.stop()

    override fun onCleared() {
        super.onCleared()
        audioPlayer.release()
    }
}
