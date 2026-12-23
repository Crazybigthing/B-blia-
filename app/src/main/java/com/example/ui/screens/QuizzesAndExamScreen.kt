package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.LockOpen
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Timer
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.local.QuizCompletionEntity
import com.example.data.local.WeeklyExamResultEntity
import com.example.data.prefs.UserPreferences
import com.example.data.quiz.QuizEngine
import com.example.data.quiz.QuizQuestion
import com.example.data.quiz.SundayExamInfo
import com.example.ui.theme.ScriptureSerifFont
import kotlinx.coroutines.delay

private sealed class ActiveQuizSession {
    data class Daily(val dayNumber: Int, val themeTitle: String, val questions: List<QuizQuestion>) : ActiveQuizSession()
    data class WeeklyExam(val isOfficialSunday: Boolean, val weekLabel: String, val questions: List<QuizQuestion>) : ActiveQuizSession()
}

@Composable
fun QuizzesAndExamScreen(
    selectedTabIsWeekly: Boolean,
    onSelectTabWeekly: (Boolean) -> Unit,
    preferences: UserPreferences,
    quizCompletions: List<QuizCompletionEntity>,
    sundayExamInfo: SundayExamInfo,
    weeklyExamResults: List<WeeklyExamResultEntity>,
    onCompleteDailyQuiz: (Int, Int, Int) -> Unit,
    onStartNextCycle: () -> Unit,
    onCompleteWeeklyExam: (Boolean, Int, Int, Int) -> Unit
) {
    var activeSession by remember { mutableStateOf<ActiveQuizSession?>(null) }

    if (activeSession != null) {
        BackHandler { activeSession = null }
        when (val session = activeSession!!) {
            is ActiveQuizSession.Daily -> QuizSessionRunner(
                title = "Quiz Diário · Dia ${session.dayNumber}/70",
                subtitle = session.themeTitle,
                questions = session.questions,
                showInstantExplanation = true,
                onExit = { activeSession = null },
                onFinish = { score, total, _ ->
                    onCompleteDailyQuiz(session.dayNumber, score, total)
                }
            )

            is ActiveQuizSession.WeeklyExam -> QuizSessionRunner(
                title = if (session.isOfficialSunday) "Prova Oficial de Domingo" else "Simulado Semanal (30q)",
                subtitle = session.weekLabel,
                questions = session.questions,
                showInstantExplanation = false,
                onExit = { activeSession = null },
                onFinish = { score, total, seconds ->
                    onCompleteWeeklyExam(session.isOfficialSunday, score, total, seconds)
                }
            )
        }
        return
    }

    Column(modifier = Modifier.fillMaxSize()) {
        Column(modifier = Modifier.padding(horizontal = 20.dp, vertical = 12.dp)) {
            Text("Quizzes & Prova Semanal", style = MaterialTheme.typography.headlineMedium)
            Text(
                text = "70 quizzes diários sem repetição (700 perguntas) + Prova semanal todo domingo.",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Spacer(Modifier.height(10.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                FilterChip(
                    selected = !selectedTabIsWeekly,
                    onClick = { onSelectTabWeekly(false) },
                    label = { Text("Quiz Diário (70 dias)") },
                    modifier = Modifier.testTag("tab_daily_quiz")
                )
                FilterChip(
                    selected = selectedTabIsWeekly,
                    onClick = { onSelectTabWeekly(true) },
                    label = { Text("Prova Semanal (30q)") },
                    modifier = Modifier.testTag("tab_weekly_exam")
                )
            }
        }

        if (!selectedTabIsWeekly) {
            DailyQuizDashboard(
                cycleNumber = preferences.quizCycleNumber,
                todayDay = QuizEngine.currentCycleDay(preferences.quizCycleStartEpochDay),
                completions = quizCompletions,
                onLaunchDay = { day ->
                    val quiz = QuizEngine.getDailyQuiz(day)
                    activeSession = ActiveQuizSession.Daily(day, quiz.themeTitle, quiz.questions)
                },
                onStartNextCycle = onStartNextCycle
            )
        } else {
            WeeklySundayExamHub(
                examInfo = sundayExamInfo,
                pastResults = weeklyExamResults,
                onStartExam = { official ->
                    activeSession = ActiveQuizSession.WeeklyExam(
                        isOfficialSunday = official,
                        weekLabel = sundayExamInfo.weekLabel,
                        questions = sundayExamInfo.questions
                    )
                }
            )
        }
    }
}

@Composable
private fun DailyQuizDashboard(
    cycleNumber: Int,
    todayDay: Int,
    completions: List<QuizCompletionEntity>,
    onLaunchDay: (Int) -> Unit,
    onStartNextCycle: () -> Unit
) {
    val completionMap = remember(completions) { completions.associateBy { it.dayNumber } }
    val completedCount = completionMap.size
    val todayQuiz = remember(todayDay) { QuizEngine.getDailyQuiz(todayDay) }
    val all70Done = completedCount >= QuizEngine.TOTAL_DAILY_QUIZ_DAYS

    LazyColumn(
        contentPadding = PaddingValues(start = 20.dp, end = 20.dp, top = 4.dp, bottom = 110.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        // Hero card for Today's Daily Quiz
        item {
            Card(
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.7f)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(20.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Surface(
                            shape = RoundedCornerShape(50),
                            color = MaterialTheme.colorScheme.primary
                        ) {
                            Text(
                                text = "Ciclo $cycleNumber · Dia $todayDay de 70",
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.onPrimary,
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                            )
                        }
                        Text(
                            text = "${QuizEngine.fullQuestionPool.size} perguntas no banco",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onPrimaryContainer
                        )
                    }
                    Spacer(Modifier.height(12.dp))
                    Text(
                        text = "Quiz de Hoje: ${todayQuiz.themeTitle}",
                        style = MaterialTheme.typography.headlineSmall,
                        color = MaterialTheme.colorScheme.onPrimaryContainer
                    )
                    Spacer(Modifier.height(6.dp))
                    Text(
                        text = "10 perguntas bíblicas exclusivas deste dia. Nenhuma pergunta se repete durante os 70 dias completos do ciclo!",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.85f)
                    )
                    Spacer(Modifier.height(14.dp))
                    Button(
                        onClick = { onLaunchDay(todayDay) },
                        shape = RoundedCornerShape(16.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("start_today_quiz_button")
                    ) {
                        Icon(Icons.Filled.PlayArrow, contentDescription = null)
                        Spacer(Modifier.width(6.dp))
                        Text(
                            if (completionMap.containsKey(todayDay)) "Refazer Quiz do Dia $todayDay"
                            else "Começar Quiz do Dia $todayDay (10 perguntas)"
                        )
                    }
                }
            }
        }

        // Cycle Progress Bar
        item {
            Card(
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLowest),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text("Progresso do Ciclo de 70 Dias", style = MaterialTheme.typography.titleSmall)
                        Text(
                            "$completedCount / 70 dias",
                            style = MaterialTheme.typography.labelLarge,
                            color = MaterialTheme.colorScheme.primary
                        )
                    }
                    Spacer(Modifier.height(8.dp))
                    LinearProgressIndicator(
                        progress = { (completedCount / 70f).coerceIn(0f, 1f) },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(8.dp)
                            .clip(RoundedCornerShape(50))
                    )
                    if (all70Done) {
                        Spacer(Modifier.height(12.dp))
                        FilledTonalButton(
                            onClick = onStartNextCycle,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Icon(Icons.Filled.Refresh, contentDescription = null)
                            Spacer(Modifier.width(8.dp))
                            Text("Ciclo completo! Iniciar Ciclo ${cycleNumber + 1}")
                        }
                    }
                }
            }
        }

        item {
            Text("Calendário dos 70 Quizzes Diários", style = MaterialTheme.typography.titleMedium)
            Text(
                "Cada dia possui 10 perguntas únicas (Dia 1 ao Dia 70 = 700 perguntas sem repetição).",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }

        // 70-day grid rendered in neat rows of 5 inside LazyColumn
        val dayRows = (1..QuizEngine.TOTAL_DAILY_QUIZ_DAYS).chunked(5)
        items(dayRows) { rowDays ->
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                rowDays.forEach { dayNum ->
                    val record = completionMap[dayNum]
                    val isToday = dayNum == todayDay
                    Surface(
                        onClick = { onLaunchDay(dayNum) },
                        shape = RoundedCornerShape(14.dp),
                        color = when {
                            record != null -> MaterialTheme.colorScheme.secondaryContainer
                            isToday -> MaterialTheme.colorScheme.primary
                            else -> MaterialTheme.colorScheme.surfaceContainerLow
                        },
                        border = if (isToday) BorderStroke(2.dp, MaterialTheme.colorScheme.primary) else null,
                        modifier = Modifier
                            .weight(1f)
                            .height(58.dp)
                    ) {
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.Center,
                            modifier = Modifier.padding(4.dp)
                        ) {
                            Text(
                                text = "D$dayNum",
                                style = MaterialTheme.typography.labelLarge,
                                color = when {
                                    isToday && record == null -> MaterialTheme.colorScheme.onPrimary
                                    record != null -> MaterialTheme.colorScheme.onSecondaryContainer
                                    else -> MaterialTheme.colorScheme.onSurface
                                }
                            )
                            Text(
                                text = if (record != null) "${record.score}/10" else if (isToday) "Hoje" else "10q",
                                style = MaterialTheme.typography.labelSmall,
                                color = when {
                                    isToday && record == null -> MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.85f)
                                    record != null -> MaterialTheme.colorScheme.secondary
                                    else -> MaterialTheme.colorScheme.onSurfaceVariant
                                }
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun WeeklySundayExamHub(
    examInfo: SundayExamInfo,
    pastResults: List<WeeklyExamResultEntity>,
    onStartExam: (Boolean) -> Unit
) {
    LazyColumn(
        contentPadding = PaddingValues(start = 20.dp, end = 20.dp, top = 4.dp, bottom = 110.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Card(
                shape = RoundedCornerShape(26.dp),
                colors = CardDefaults.cardColors(
                    containerColor = if (examInfo.isSundayNow) MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.78f)
                    else MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.55f)
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("weekly_exam_hero_card")
            ) {
                Column(modifier = Modifier.padding(22.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = if (examInfo.isSundayNow) Icons.Filled.LockOpen else Icons.Filled.Lock,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary
                        )
                        Spacer(Modifier.width(8.dp))
                        Text(
                            text = if (examInfo.isSundayNow) "PROVA DE DOMINGO LIBERADA" else "LIBERA TODO DOMINGO",
                            style = MaterialTheme.typography.labelLarge,
                            color = MaterialTheme.colorScheme.primary
                        )
                    }
                    Spacer(Modifier.height(10.dp))
                    Text(
                        text = "Prova Semanal Geral da Bíblia",
                        style = MaterialTheme.typography.headlineSmall
                    )
                    Spacer(Modifier.height(4.dp))
                    Text(
                        text = "${examInfo.weekLabel} · 30 questões novas toda semana",
                        style = MaterialTheme.typography.titleSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Spacer(Modifier.height(10.dp))
                    Surface(
                        shape = RoundedCornerShape(14.dp),
                        color = MaterialTheme.colorScheme.surfaceContainerLowest
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 14.dp, vertical = 12.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(Icons.Filled.CalendarMonth, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                            Spacer(Modifier.width(10.dp))
                            Text(
                                text = examInfo.countdownText,
                                style = MaterialTheme.typography.bodyMedium,
                                fontWeight = FontWeight.Medium
                            )
                        }
                    }
                    Spacer(Modifier.height(12.dp))
                    Text(
                        text = "Testa conhecimento geral de toda a Escritura: Antigo e Novo Testamento, personagens, geografia, significados de nomes, profecias e história cristã.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Spacer(Modifier.height(16.dp))
                    if (examInfo.isSundayNow) {
                        Button(
                            onClick = { onStartExam(true) },
                            shape = RoundedCornerShape(16.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("start_official_sunday_exam_button")
                        ) {
                            Icon(Icons.Filled.PlayArrow, contentDescription = null)
                            Spacer(Modifier.width(8.dp))
                            Text("Iniciar Prova Oficial de Domingo (30 questões)")
                        }
                    } else {
                        OutlinedButton(
                            onClick = { onStartExam(false) },
                            shape = RoundedCornerShape(16.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("start_practice_exam_button")
                        ) {
                            Icon(Icons.Filled.PlayArrow, contentDescription = null)
                            Spacer(Modifier.width(8.dp))
                            Text("Fazer Simulado de Treino (30 questões)")
                        }
                    }
                }
            }
        }

        item {
            Text("Histórico de Provas Semanais", style = MaterialTheme.typography.titleMedium)
        }

        if (pastResults.isEmpty()) {
            item {
                Card(
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLow)
                ) {
                    Column(modifier = Modifier.padding(18.dp)) {
                        Text("Nenhuma prova concluída ainda", style = MaterialTheme.typography.titleSmall)
                        Spacer(Modifier.height(4.dp))
                        Text(
                            "Complete a Prova de Domingo ou um simulado de 30 questões para registrar sua nota, tempo e classificação bíblica aqui.",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
        } else {
            items(pastResults, key = { it.id }) { res ->
                val pct = ((res.score * 100f) / res.totalQuestions.coerceAtLeast(1)).toInt()
                Card(
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLowest),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "${res.weekLabel} · ${if (res.isOfficialSunday) "Domingo Oficial" else "Simulado"}",
                                style = MaterialTheme.typography.titleSmall
                            )
                            Text(
                                text = "${res.score}/${res.totalQuestions} acertos · ${formatSeconds(res.durationSeconds)}",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        Surface(
                            shape = RoundedCornerShape(50),
                            color = MaterialTheme.colorScheme.primaryContainer
                        ) {
                            Text(
                                text = "$pct%",
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.onPrimaryContainer,
                                modifier = Modifier.padding(horizontal = 14.dp, vertical = 6.dp)
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun QuizSessionRunner(
    title: String,
    subtitle: String,
    questions: List<QuizQuestion>,
    showInstantExplanation: Boolean,
    onExit: () -> Unit,
    onFinish: (score: Int, total: Int, elapsedSeconds: Int) -> Unit
) {
    var currentIndex by remember { mutableIntStateOf(0) }
    val selectedAnswers = remember { mutableStateMapOf<Int, Int>() }
    var isFinished by remember { mutableStateOf(false) }
    var elapsedSeconds by remember { mutableIntStateOf(0) }

    LaunchedEffect(isFinished) {
        while (!isFinished) {
            delay(1000)
            elapsedSeconds += 1
        }
    }

    if (isFinished) {
        val score = questions.indices.count { idx -> selectedAnswers[idx] == questions[idx].correctIndex }
        val pct = ((score * 100f) / questions.size.coerceAtLeast(1)).toInt()
        val rank = when {
            pct >= 90 -> "Mestre das Escrituras"
            pct >= 75 -> "Escriba Dedicado"
            pct >= 55 -> "Discípulo Atento"
            else -> "Explorador da Palavra"
        }

        LazyColumn(
            contentPadding = PaddingValues(start = 20.dp, end = 20.dp, top = 16.dp, bottom = 100.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp),
            modifier = Modifier.fillMaxSize()
        ) {
            item {
                Card(
                    shape = RoundedCornerShape(26.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.72f)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Icon(
                            Icons.Filled.EmojiEvents,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(48.dp)
                        )
                        Spacer(Modifier.height(10.dp))
                        Text(rank, style = MaterialTheme.typography.headlineSmall)
                        Spacer(Modifier.height(6.dp))
                        Text(
                            text = "$score / ${questions.size} acertos ($pct%)",
                            fontFamily = ScriptureSerifFont,
                            fontSize = 30.sp,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.primary
                        )
                        Spacer(Modifier.height(4.dp))
                        Text(
                            text = "$title · Tempo: ${formatSeconds(elapsedSeconds)}",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onPrimaryContainer
                        )
                        Spacer(Modifier.height(16.dp))
                        Button(onClick = onExit, modifier = Modifier.fillMaxWidth()) {
                            Text("Concluir e Voltar")
                        }
                    }
                }
            }

            item {
                Text("Revisão das Questões", style = MaterialTheme.typography.titleMedium)
            }

            items(questions.indices.toList()) { idx ->
                val q = questions[idx]
                val chosen = selectedAnswers[idx]
                val correct = chosen == q.correctIndex
                Card(
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = if (correct) MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.45f)
                        else MaterialTheme.colorScheme.errorContainer.copy(alpha = 0.35f)
                    )
                ) {
                    Column(modifier = Modifier.padding(14.dp)) {
                        Text("${idx + 1}. ${q.question}", style = MaterialTheme.typography.titleSmall)
                        Spacer(Modifier.height(4.dp))
                        Text(
                            text = "Resposta correta: ${q.options[q.correctIndex]} (${q.reference})",
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.primary
                        )
                        Spacer(Modifier.height(4.dp))
                        Text(q.explanation, style = MaterialTheme.typography.bodySmall)
                    }
                }
            }
        }
        return
    }

    val currentQuestion = questions[currentIndex]
    val chosenForCurrent = selectedAnswers[currentIndex]

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 20.dp, vertical = 10.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            IconButton(onClick = onExit) {
                Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Sair do quiz")
            }
            Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.weight(1f)) {
                Text(title, style = MaterialTheme.typography.titleSmall)
                Text(subtitle, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Filled.Timer, contentDescription = null, modifier = Modifier.size(16.dp))
                Spacer(Modifier.width(4.dp))
                Text(formatSeconds(elapsedSeconds), style = MaterialTheme.typography.labelMedium)
            }
        }

        Spacer(Modifier.height(8.dp))
        LinearProgressIndicator(
            progress = { (currentIndex + 1).toFloat() / questions.size.coerceAtLeast(1) },
            modifier = Modifier
                .fillMaxWidth()
                .height(8.dp)
                .clip(RoundedCornerShape(50))
        )
        Spacer(Modifier.height(6.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = "Questão ${currentIndex + 1} de ${questions.size}",
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.primary
            )
            Text(
                text = currentQuestion.category,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }

        Spacer(Modifier.height(14.dp))

        LazyColumn(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            item {
                Card(
                    shape = RoundedCornerShape(22.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLowest),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                ) {
                    Text(
                        text = currentQuestion.question,
                        fontFamily = ScriptureSerifFont,
                        fontSize = 19.sp,
                        lineHeight = 28.sp,
                        modifier = Modifier.padding(20.dp)
                    )
                }
            }

            items(currentQuestion.options.indices.toList()) { optIdx ->
                val isSelected = chosenForCurrent == optIdx
                val revealResult = showInstantExplanation && chosenForCurrent != null
                val isCorrectOption = optIdx == currentQuestion.correctIndex

                val bgColor = when {
                    revealResult && isCorrectOption -> MaterialTheme.colorScheme.secondaryContainer
                    revealResult && isSelected && !isCorrectOption -> MaterialTheme.colorScheme.errorContainer
                    isSelected -> MaterialTheme.colorScheme.primaryContainer
                    else -> MaterialTheme.colorScheme.surfaceContainerLow
                }

                Surface(
                    onClick = {
                        if (!showInstantExplanation || chosenForCurrent == null) {
                            selectedAnswers[currentIndex] = optIdx
                        }
                    },
                    shape = RoundedCornerShape(18.dp),
                    color = bgColor,
                    border = if (isSelected) BorderStroke(1.5.dp, MaterialTheme.colorScheme.primary) else null,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 15.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        val letter = ('A' + optIdx).toString()
                        Surface(
                            shape = RoundedCornerShape(10.dp),
                            color = MaterialTheme.colorScheme.surfaceContainerLowest,
                            modifier = Modifier.size(30.dp)
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Text(letter, style = MaterialTheme.typography.labelLarge)
                            }
                        }
                        Spacer(Modifier.width(12.dp))
                        Text(
                            text = currentQuestion.options[optIdx],
                            style = MaterialTheme.typography.bodyLarge,
                            modifier = Modifier.weight(1f)
                        )
                        if (revealResult && isCorrectOption) {
                            Icon(Icons.Filled.CheckCircle, contentDescription = "Correta", tint = MaterialTheme.colorScheme.secondary)
                        }
                    }
                }
            }

            if (showInstantExplanation && chosenForCurrent != null) {
                item {
                    Card(
                        shape = RoundedCornerShape(18.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.55f))
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text(
                                text = "Referência: ${currentQuestion.reference}",
                                style = MaterialTheme.typography.labelLarge,
                                color = MaterialTheme.colorScheme.primary
                            )
                            Spacer(Modifier.height(4.dp))
                            Text(currentQuestion.explanation, style = MaterialTheme.typography.bodyMedium)
                        }
                    }
                }
            }
        }

        Spacer(Modifier.height(10.dp))
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 8.dp),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            if (currentIndex > 0) {
                OutlinedButton(
                    onClick = { currentIndex -= 1 },
                    modifier = Modifier.weight(1f)
                ) {
                    Text("Anterior")
                }
            }
            Button(
                onClick = {
                    if (currentIndex < questions.lastIndex) {
                        currentIndex += 1
                    } else {
                        val score = questions.indices.count { i -> selectedAnswers[i] == questions[i].correctIndex }
                        isFinished = true
                        onFinish(score, questions.size, elapsedSeconds)
                    }
                },
                enabled = chosenForCurrent != null,
                modifier = Modifier
                    .weight(1.4f)
                    .testTag("quiz_next_finish_button")
            ) {
                Text(
                    if (currentIndex < questions.lastIndex) "Próxima" else "Finalizar e Ver Nota",
                    textAlign = TextAlign.Center
                )
            }
        }
    }
}

private fun formatSeconds(totalSeconds: Int): String {
    val m = totalSeconds / 60
    val s = totalSeconds % 60
    return "${m.toString().padStart(2, '0')}:${s.toString().padStart(2, '0')}"
}
