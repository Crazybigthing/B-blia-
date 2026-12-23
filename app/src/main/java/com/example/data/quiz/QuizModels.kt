package com.example.data.quiz

data class QuizQuestion(
    val id: Int,
    val category: String,
    val question: String,
    val options: List<String>,
    val correctIndex: Int,
    val reference: String,
    val explanation: String
)

data class DailyQuizDay(
    val dayNumber: Int, // 1..70
    val themeTitle: String,
    val questions: List<QuizQuestion>
)

data class SundayExamInfo(
    val isSundayNow: Boolean,
    val weekKey: String,
    val weekLabel: String,
    val countdownText: String,
    val questions: List<QuizQuestion>
)
