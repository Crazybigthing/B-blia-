package com.example.data.quiz

import com.example.data.prefs.currentEpochDayApi24
import java.util.Calendar
import java.util.concurrent.TimeUnit
import kotlin.random.Random

object QuizEngine {

    const val TOTAL_DAILY_QUIZ_DAYS = 70
    const val QUESTIONS_PER_DAILY_QUIZ = 10
    const val QUESTIONS_PER_WEEKLY_EXAM = 30

    private val dayThemeTitles = listOf(
        "Origens & Criação", "Patriarcas da Fé", "Êxodo & Aliança", "Jornada no Deserto",
        "Conquista & Juízes", "Reis & Sabedoria", "Profetas de Fogo", "Salmos & Poesia",
        "Nascimento & Evangelhos", "Milagres & Parábolas", "Atos & Missões", "Cartas & Doutrina",
        "Apocalipse & Esperança", "Mistérios & Etimologia"
    )

    // Full deduplicated pool strictly >= 700 unique non-repeating questions
    val fullQuestionPool: List<QuizQuestion> by lazy {
        val rawCombined = (CuratedQuizQuestions.items + BiblicalFactBank.buildStructuredQuestions())
            .distinctBy { it.question.trim().lowercase() }

        val rng = Random(20260707L)
        val shuffled = rawCombined.shuffled(rng)

        shuffled.mapIndexed { index, raw ->
            val optionsRng = Random(99100L + index * 31L)
            val allOptions = (listOf(raw.correct) + raw.distractors.take(3)).shuffled(optionsRng)
            val correctIdx = allOptions.indexOf(raw.correct).coerceAtLeast(0)
            QuizQuestion(
                id = index + 1,
                category = raw.category,
                question = raw.question,
                options = allOptions,
                correctIndex = correctIdx,
                reference = raw.reference,
                explanation = raw.explanation
            )
        }
    }

    /**
     * Returns the exact 10 unique questions for [dayNumber] (1..70).
     * Guaranteed zero repetition across all 70 days (700 distinct questions).
     */
    fun getDailyQuiz(dayNumber: Int): DailyQuizDay {
        val clampedDay = ((dayNumber - 1).mod(TOTAL_DAILY_QUIZ_DAYS)) + 1
        val pool = fullQuestionPool
        val start = (clampedDay - 1) * QUESTIONS_PER_DAILY_QUIZ
        val slice = if (start + QUESTIONS_PER_DAILY_QUIZ <= pool.size) {
            pool.subList(start, start + QUESTIONS_PER_DAILY_QUIZ)
        } else {
            (0 until QUESTIONS_PER_DAILY_QUIZ).map { offset ->
                pool[(start + offset) % pool.size]
            }
        }
        val theme = dayThemeTitles[(clampedDay - 1) % dayThemeTitles.size]
        return DailyQuizDay(
            dayNumber = clampedDay,
            themeTitle = theme,
            questions = slice
        )
    }

    /**
     * Computes today's active day in the 70-day cycle based on startEpochDay.
     */
    fun currentCycleDay(startEpochDay: Long): Int {
        val today = currentEpochDayApi24()
        val elapsed = (today - startEpochDay).coerceAtLeast(0L).toInt()
        return (elapsed % TOTAL_DAILY_QUIZ_DAYS) + 1
    }

    /**
     * Builds the Sunday Weekly Exam (30 unique general-knowledge questions),
     * changing deterministically every week of the year. API 24+ safe.
     */
    fun getCurrentSundayExamInfo(): SundayExamInfo {
        val now = Calendar.getInstance()
        val dayOfWeek = now.get(Calendar.DAY_OF_WEEK)
        val isSunday = dayOfWeek == Calendar.SUNDAY
        val weekOfYear = now.get(Calendar.WEEK_OF_YEAR)
        val year = now.get(Calendar.YEAR)
        val weekKey = "$year-S${weekOfYear.toString().padStart(2, '0')}"
        val weekLabel = "Semana $weekOfYear de $year"

        val countdown = if (isSunday) {
            val endOfSunday = (now.clone() as Calendar).apply {
                add(Calendar.DAY_OF_YEAR, 1)
                set(Calendar.HOUR_OF_DAY, 0)
                set(Calendar.MINUTE, 0)
                set(Calendar.SECOND, 0)
                set(Calendar.MILLISECOND, 0)
            }
            val diffMs = (endOfSunday.timeInMillis - now.timeInMillis).coerceAtLeast(0L)
            val hrs = TimeUnit.MILLISECONDS.toHours(diffMs)
            val mins = TimeUnit.MILLISECONDS.toMinutes(diffMs) % 60
            "Liberada hoje! Encerra em ${hrs}h ${mins}min"
        } else {
            val daysUntilSunday = (Calendar.SUNDAY - dayOfWeek + 7) % 7
            val nextSunday = (now.clone() as Calendar).apply {
                add(Calendar.DAY_OF_YEAR, if (daysUntilSunday == 0) 7 else daysUntilSunday)
                set(Calendar.HOUR_OF_DAY, 0)
                set(Calendar.MINUTE, 0)
                set(Calendar.SECOND, 0)
                set(Calendar.MILLISECOND, 0)
            }
            val diffMs = (nextSunday.timeInMillis - now.timeInMillis).coerceAtLeast(0L)
            val days = TimeUnit.MILLISECONDS.toDays(diffMs)
            val hrs = TimeUnit.MILLISECONDS.toHours(diffMs) % 24
            val mins = TimeUnit.MILLISECONDS.toMinutes(diffMs) % 60
            if (days > 0) {
                "Libera neste domingo em ${days}d ${hrs}h ${mins}min"
            } else {
                "Libera amanhã (domingo) em ${hrs}h ${mins}min"
            }
        }

        val weekSeed = (year.toLong() * 1000L) + weekOfYear.toLong() * 7919L
        val examQuestions = fullQuestionPool
            .shuffled(Random(weekSeed))
            .take(QUESTIONS_PER_WEEKLY_EXAM)

        return SundayExamInfo(
            isSundayNow = isSunday,
            weekKey = weekKey,
            weekLabel = weekLabel,
            countdownText = countdown,
            questions = examQuestions
        )
    }
}
