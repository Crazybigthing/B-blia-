package com.example

import com.example.data.bible.BibleBooksCatalog
import com.example.data.quiz.QuizEngine
import com.example.data.studies.BiblicalMysteriesData
import com.example.data.studies.ChristianTraditionsData
import com.example.data.studies.ExtraBiblicalData
import com.example.ui.theme.PastelThemeId
import com.example.ui.theme.toColorScheme
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class QuizAndDataIntegrityTest {

    @Test
    fun dailyQuizzesHave700StrictlyNonRepeatingQuestions() {
        val allPrompts = mutableSetOf<String>()
        for (day in 1..QuizEngine.TOTAL_DAILY_QUIZ_DAYS) {
            val quiz = QuizEngine.getDailyQuiz(day)
            assertEquals("Day $day should have 10 questions", 10, quiz.questions.size)
            quiz.questions.forEach { q ->
                assertEquals("Each question must have 4 options", 4, q.options.size)
                assertTrue("Correct index in bounds", q.correctIndex in 0..3)
                assertTrue("Question repeated on day $day: ${q.question}", allPrompts.add(q.question))
            }
        }
        assertEquals(700, allPrompts.size)
    }

    @Test
    fun weeklySundayExamHas30DistinctQuestions() {
        val exam = QuizEngine.getCurrentSundayExamInfo()
        assertEquals(30, exam.questions.size)
        assertEquals(30, exam.questions.map { it.question }.toSet().size)
    }

    @Test
    fun catalogsAnd12PastelThemesAreComplete() {
        assertEquals(12, PastelThemeId.entries.size)
        PastelThemeId.entries.forEach { it.toColorScheme() }
        assertEquals(66, BibleBooksCatalog.books.size)
        assertTrue(ExtraBiblicalData.books.size >= 10)
        assertTrue(ChristianTraditionsData.traditions.size >= 16)
        assertTrue(BiblicalMysteriesData.articles.size >= 12)
    }
}
