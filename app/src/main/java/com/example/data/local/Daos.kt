package com.example.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Transaction
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface BibleDao {
    @Query("SELECT * FROM bible_versions ORDER BY isBuiltIn DESC, isDownloaded DESC, name ASC")
    fun observeVersions(): Flow<List<BibleVersionEntity>>

    @Query("SELECT * FROM bible_versions WHERE versionCode = :code LIMIT 1")
    suspend fun getVersion(code: String): BibleVersionEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertVersions(versions: List<BibleVersionEntity>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertVersion(version: BibleVersionEntity)

    @Query("SELECT COUNT(*) FROM bible_verses WHERE versionCode = :versionCode")
    suspend fun countVersesForVersion(versionCode: String): Int

    @Query("SELECT DISTINCT chapter FROM bible_verses WHERE versionCode = :versionCode AND bookIndex = :bookIndex ORDER BY chapter ASC")
    fun observeAvailableChapters(versionCode: String, bookIndex: Int): Flow<List<Int>>

    @Query("SELECT * FROM bible_verses WHERE versionCode = :versionCode AND bookIndex = :bookIndex AND chapter = :chapter ORDER BY verse ASC")
    fun observeChapterVerses(versionCode: String, bookIndex: Int, chapter: Int): Flow<List<BibleVerseEntity>>

    @Query("SELECT * FROM bible_verses WHERE versionCode = :versionCode AND bookIndex = :bookIndex AND chapter = :chapter ORDER BY verse ASC")
    suspend fun getChapterVersesOnce(versionCode: String, bookIndex: Int, chapter: Int): List<BibleVerseEntity>

    @Query("SELECT * FROM bible_verses WHERE versionCode = :versionCode AND text LIKE '%' || :query || '%' ORDER BY bookIndex ASC, chapter ASC, verse ASC")
    suspend fun searchVerses(versionCode: String, query: String): List<BibleVerseEntity>

    @Query("SELECT * FROM bible_verses WHERE versionCode = :versionCode ORDER BY bookIndex ASC, chapter ASC, verse ASC")
    suspend fun getAllVersesForVersion(versionCode: String): List<BibleVerseEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertVerses(verses: List<BibleVerseEntity>)

    @Query("DELETE FROM bible_verses WHERE versionCode = :versionCode")
    suspend fun deleteVersesForVersion(versionCode: String)

    @Transaction
    suspend fun replaceVersionVerses(versionCode: String, verses: List<BibleVerseEntity>) {
        deleteVersesForVersion(versionCode)
        verses.chunked(800).forEach { chunk ->
            insertVerses(chunk)
        }
    }
}

@Dao
interface StudyProgressDao {
    @Query("SELECT * FROM bookmarks ORDER BY createdAt DESC")
    fun observeBookmarks(): Flow<List<BookmarkEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertBookmark(bookmark: BookmarkEntity)

    @Query("DELETE FROM bookmarks WHERE id = :id")
    suspend fun deleteBookmark(id: Long)

    @Query("SELECT * FROM reading_plans ORDER BY isCustom DESC, createdAt DESC")
    fun observeReadingPlans(): Flow<List<ReadingPlanEntity>>

    @Query("SELECT COUNT(*) FROM reading_plans")
    suspend fun countReadingPlans(): Int

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertReadingPlans(plans: List<ReadingPlanEntity>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertReadingPlan(plan: ReadingPlanEntity): Long

    @Update
    suspend fun updateReadingPlan(plan: ReadingPlanEntity)

    @Query("DELETE FROM reading_plans WHERE id = :id")
    suspend fun deleteReadingPlan(id: Long)

    @Query("SELECT * FROM quiz_completions WHERE cycleNumber = :cycleNumber ORDER BY dayNumber ASC")
    fun observeQuizCompletions(cycleNumber: Int): Flow<List<QuizCompletionEntity>>

    @Query("SELECT * FROM quiz_completions ORDER BY completedAt DESC")
    fun observeAllQuizCompletions(): Flow<List<QuizCompletionEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertQuizCompletion(completion: QuizCompletionEntity)

    @Query("SELECT * FROM weekly_exam_results ORDER BY completedAt DESC")
    fun observeWeeklyExamResults(): Flow<List<WeeklyExamResultEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertWeeklyExamResult(result: WeeklyExamResultEntity)
}
