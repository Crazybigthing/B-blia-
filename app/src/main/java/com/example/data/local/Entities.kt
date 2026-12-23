package com.example.data.local

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(tableName = "bible_versions")
data class BibleVersionEntity(
    @PrimaryKey val versionCode: String,
    val name: String,
    val language: String,
    val languageTag: String,
    val description: String,
    val downloadUrl: String,
    val isDownloaded: Boolean,
    val isFullTextDownloaded: Boolean,
    val isBuiltIn: Boolean,
    val verseCount: Int,
    val downloadedAt: Long = 0L
)

@Entity(
    tableName = "bible_verses",
    indices = [
        Index(value = ["versionCode", "bookIndex", "chapter"]),
        Index(value = ["versionCode", "bookIndex", "chapter", "verse"], unique = true)
    ]
)
data class BibleVerseEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0L,
    val versionCode: String,
    val bookIndex: Int,
    val bookAbbrev: String,
    val bookName: String,
    val testament: String,
    val chapter: Int,
    val verse: Int,
    val text: String
)

@Entity(tableName = "bookmarks")
data class BookmarkEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0L,
    val versionCode: String,
    val bookIndex: Int,
    val bookName: String,
    val chapter: Int,
    val verse: Int,
    val text: String,
    val note: String = "",
    val createdAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "reading_plans")
data class ReadingPlanEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0L,
    val title: String,
    val description: String,
    val focusCategory: String,
    val totalDays: Int,
    val completedDaysCsv: String = "",
    val dailyReadingsSerialized: String,
    val isCustom: Boolean = false,
    val createdAt: Long = System.currentTimeMillis()
) {
    fun completedDaySet(): Set<Int> =
        completedDaysCsv.split(",").mapNotNull { it.trim().toIntOrNull() }.toSet()

    fun dailyReadings(): List<String> =
        if (dailyReadingsSerialized.isBlank()) emptyList()
        else dailyReadingsSerialized.split("||")
}

@Entity(
    tableName = "quiz_completions",
    primaryKeys = ["cycleNumber", "dayNumber"]
)
data class QuizCompletionEntity(
    val cycleNumber: Int,
    val dayNumber: Int,
    val score: Int,
    val totalQuestions: Int,
    val completedAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "weekly_exam_results")
data class WeeklyExamResultEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0L,
    val weekKey: String,
    val weekLabel: String,
    val isOfficialSunday: Boolean,
    val score: Int,
    val totalQuestions: Int,
    val durationSeconds: Int,
    val completedAt: Long = System.currentTimeMillis()
)
