package com.example.ui.screens

import android.content.Intent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.automirrored.filled.VolumeUp
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.BookmarkBorder
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.CloudDownload
import androidx.compose.material.icons.filled.DeleteOutline
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material.icons.filled.Headphones
import androidx.compose.material.icons.filled.Palette
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Quiz
import androidx.compose.material.icons.filled.RadioButtonUnchecked
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.AssistChip
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.FilledTonalIconButton
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.audio.AudioPlaybackState
import com.example.data.bible.BibleBooksCatalog
import com.example.data.bible.DailyVerseItem
import com.example.data.local.BibleVerseEntity
import com.example.data.local.BibleVersionEntity
import com.example.data.local.BookmarkEntity
import com.example.data.local.ReadingPlanEntity
import com.example.data.prefs.UserPreferences
import com.example.data.quiz.QuizEngine
import com.example.data.quiz.SundayExamInfo
import com.example.ui.theme.ScriptureSerifFont

enum class BibleSubTab(val label: String) {
    INICIO("Início"),
    LEITOR("Leitura"),
    PLANOS("Planos"),
    SALVOS("Salvos")
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BibleHomeAndReaderScreen(
    subTab: BibleSubTab,
    onSelectSubTab: (BibleSubTab) -> Unit,
    preferences: UserPreferences,
    dailyVerse: DailyVerseItem,
    selectedBookIndex: Int,
    selectedChapter: Int,
    verses: List<BibleVerseEntity>,
    availableChapters: List<Int>,
    activeVersion: BibleVersionEntity?,
    bookmarks: List<BookmarkEntity>,
    readingPlans: List<ReadingPlanEntity>,
    completedQuizDaysCount: Int,
    sundayExamInfo: SundayExamInfo,
    audioState: AudioPlaybackState,
    onSelectBookAndChapter: (Int, Int) -> Unit,
    onPlayDailyVerse: () -> Unit,
    onPlayChapterAudio: (List<BibleVerseEntity>, Int) -> Unit,
    onToggleBookmark: (BibleVerseEntity) -> Unit,
    onDeleteBookmark: (Long) -> Unit,
    onTogglePlanDay: (ReadingPlanEntity, Int) -> Unit,
    onCreateCustomPlan: (String, String, Int) -> Unit,
    onDeletePlan: (Long) -> Unit,
    onFontSizeChange: (Float) -> Unit,
    onOpenVersionsTab: () -> Unit,
    onOpenThemesTab: () -> Unit,
    onOpenQuizzesTab: (Boolean) -> Unit,
    onOpenStudiesTab: (Int) -> Unit
) {
    val context = LocalContext.current
    var showBookPicker by remember { mutableStateOf(false) }
    var showCreatePlanDialog by remember { mutableStateOf(false) }

    Column(modifier = Modifier.fillMaxSize()) {
        // Cozy editorial header
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "A Melhor Bíblia",
                    style = MaterialTheme.typography.headlineMedium,
                    color = MaterialTheme.colorScheme.onBackground
                )
                Text(
                    text = "100% offline · ${preferences.themeId.displayName}",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically) {
                Surface(
                    onClick = onOpenVersionsTab,
                    shape = RoundedCornerShape(50),
                    color = MaterialTheme.colorScheme.primaryContainer,
                    modifier = Modifier.testTag("header_version_chip")
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = preferences.activeVersionCode,
                            style = MaterialTheme.typography.labelLarge,
                            color = MaterialTheme.colorScheme.onPrimaryContainer
                        )
                    }
                }
                FilledTonalIconButton(
                    onClick = onOpenThemesTab,
                    modifier = Modifier.testTag("header_theme_button")
                ) {
                    Icon(
                        imageVector = Icons.Filled.Palette,
                        contentDescription = "Escolher entre os 12 temas pastel"
                    )
                }
            }
        }

        // Sub-navigation pill strip
        LazyRow(
            contentPadding = PaddingValues(horizontal = 20.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier.padding(bottom = 8.dp)
        ) {
            items(BibleSubTab.entries) { tab ->
                FilterChip(
                    selected = subTab == tab,
                    onClick = { onSelectSubTab(tab) },
                    label = { Text(tab.label) },
                    modifier = Modifier.testTag("bible_subtab_${tab.name.lowercase()}")
                )
            }
        }

        when (subTab) {
            BibleSubTab.INICIO -> HomeOverviewContent(
                dailyVerse = dailyVerse,
                selectedBookIndex = selectedBookIndex,
                selectedChapter = selectedChapter,
                activeVersionCode = preferences.activeVersionCode,
                readingPlans = readingPlans,
                completedQuizDaysCount = completedQuizDaysCount,
                todayCycleDay = QuizEngine.currentCycleDay(preferences.quizCycleStartEpochDay),
                sundayExamInfo = sundayExamInfo,
                onPlayDailyVerse = onPlayDailyVerse,
                onShareDailyVerse = {
                    val shareIntent = Intent(Intent.ACTION_SEND).apply {
                        type = "text/plain"
                        putExtra(
                            Intent.EXTRA_TEXT,
                            "\"${dailyVerse.text}\"\n— ${dailyVerse.reference} (A Melhor Bíblia)"
                        )
                    }
                    context.startActivity(Intent.createChooser(shareIntent, "Compartilhar Versículo"))
                },
                onReadDailyVerseChapter = {
                    onSelectBookAndChapter(dailyVerse.bookIndex, dailyVerse.chapter)
                    onSelectSubTab(BibleSubTab.LEITOR)
                },
                onContinueReading = { onSelectSubTab(BibleSubTab.LEITOR) },
                onOpenPlans = { onSelectSubTab(BibleSubTab.PLANOS) },
                onOpenDailyQuiz = { onOpenQuizzesTab(false) },
                onOpenWeeklyExam = { onOpenQuizzesTab(true) },
                onOpenStudies = onOpenStudiesTab
            )

            BibleSubTab.LEITOR -> ReaderContent(
                selectedBookIndex = selectedBookIndex,
                selectedChapter = selectedChapter,
                verses = verses,
                availableChapters = availableChapters,
                activeVersion = activeVersion,
                fontSizeSp = preferences.scriptureFontSizeSp,
                bookmarks = bookmarks,
                audioState = audioState,
                onOpenBookPicker = { showBookPicker = true },
                onSelectChapter = { chap -> onSelectBookAndChapter(selectedBookIndex, chap) },
                onPlayChapter = { idx -> onPlayChapterAudio(verses, idx) },
                onToggleBookmark = onToggleBookmark,
                onShareVerse = { v ->
                    val intent = Intent(Intent.ACTION_SEND).apply {
                        type = "text/plain"
                        putExtra(
                            Intent.EXTRA_TEXT,
                            "\"${v.text}\"\n— ${v.bookName} ${v.chapter}:${v.verse} (${v.versionCode})"
                        )
                    }
                    context.startActivity(Intent.createChooser(intent, "Compartilhar Versículo"))
                },
                onFontSizeChange = onFontSizeChange,
                onOpenVersionsTab = onOpenVersionsTab
            )

            BibleSubTab.PLANOS -> ReadingPlansContent(
                plans = readingPlans,
                onTogglePlanDay = onTogglePlanDay,
                onDeletePlan = onDeletePlan,
                onOpenCreateDialog = { showCreatePlanDialog = true }
            )

            BibleSubTab.SALVOS -> BookmarksContent(
                bookmarks = bookmarks,
                onOpenBookmark = { bm ->
                    onSelectBookAndChapter(bm.bookIndex, bm.chapter)
                    onSelectSubTab(BibleSubTab.LEITOR)
                },
                onDeleteBookmark = onDeleteBookmark
            )
        }
    }

    if (showBookPicker) {
        BookAndChapterPickerSheet(
            currentBookIndex = selectedBookIndex,
            currentChapter = selectedChapter,
            onDismiss = { showBookPicker = false },
            onSelect = { bIdx, chap ->
                onSelectBookAndChapter(bIdx, chap)
                showBookPicker = false
            }
        )
    }

    if (showCreatePlanDialog) {
        CreateCustomPlanDialog(
            onDismiss = { showCreatePlanDialog = false },
            onCreate = { title, focus, days ->
                onCreateCustomPlan(title, focus, days)
                showCreatePlanDialog = false
            }
        )
    }
}

@Composable
private fun HomeOverviewContent(
    dailyVerse: DailyVerseItem,
    selectedBookIndex: Int,
    selectedChapter: Int,
    activeVersionCode: String,
    readingPlans: List<ReadingPlanEntity>,
    completedQuizDaysCount: Int,
    todayCycleDay: Int,
    sundayExamInfo: SundayExamInfo,
    onPlayDailyVerse: () -> Unit,
    onShareDailyVerse: () -> Unit,
    onReadDailyVerseChapter: () -> Unit,
    onContinueReading: () -> Unit,
    onOpenPlans: () -> Unit,
    onOpenDailyQuiz: () -> Unit,
    onOpenWeeklyExam: () -> Unit,
    onOpenStudies: (Int) -> Unit
) {
    val currentBook = BibleBooksCatalog.byIndex(selectedBookIndex)
    LazyColumn(
        contentPadding = PaddingValues(start = 20.dp, end = 20.dp, top = 4.dp, bottom = 100.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Illustrated Daily Verse Hero Card
        item {
            Card(
                shape = RoundedCornerShape(26.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLowest),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(155.dp)
                    ) {
                        Image(
                            painter = painterResource(id = R.drawable.img_daily_verse_banner_1798059013069),
                            contentDescription = "Paisagem pastel serena do versículo do dia",
                            contentScale = ContentScale.Crop,
                            modifier = Modifier.fillMaxSize()
                        )
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .background(
                                    Brush.verticalGradient(
                                        listOf(
                                            Color.Transparent,
                                            MaterialTheme.colorScheme.surfaceContainerLowest.copy(alpha = 0.88f)
                                        )
                                    )
                                )
                        )
                        Surface(
                            shape = RoundedCornerShape(50),
                            color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.92f),
                            modifier = Modifier
                                .align(Alignment.TopStart)
                                .padding(14.dp)
                        ) {
                            Text(
                                text = "Versículo do Dia · ${dailyVerse.themeTag}",
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.onPrimaryContainer,
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                            )
                        }
                    }

                    Column(modifier = Modifier.padding(horizontal = 20.dp, vertical = 14.dp)) {
                        Text(
                            text = "“${dailyVerse.text}”",
                            fontFamily = ScriptureSerifFont,
                            fontSize = 19.sp,
                            lineHeight = 29.sp,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Spacer(modifier = Modifier.height(10.dp))
                        Text(
                            text = "— ${dailyVerse.reference}",
                            style = MaterialTheme.typography.titleSmall,
                            color = MaterialTheme.colorScheme.primary
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = dailyVerse.reflection,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Spacer(modifier = Modifier.height(14.dp))
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            FilledTonalButton(
                                onClick = onPlayDailyVerse,
                                modifier = Modifier.testTag("daily_verse_audio_button")
                            ) {
                                Icon(Icons.Filled.Headphones, contentDescription = null, modifier = Modifier.size(18.dp))
                                Spacer(Modifier.width(6.dp))
                                Text("Ouvir")
                            }
                            OutlinedButton(
                                onClick = onReadDailyVerseChapter,
                                modifier = Modifier.testTag("daily_verse_read_button")
                            ) {
                                Text("Ler capítulo")
                            }
                            Spacer(Modifier.weight(1f))
                            IconButton(
                                onClick = onShareDailyVerse,
                                modifier = Modifier.testTag("daily_verse_share_button")
                            ) {
                                Icon(Icons.Filled.Share, contentDescription = "Compartilhar versículo diário")
                            }
                        }
                    }
                }
            }
        }

        // Continue Reading Card
        item {
            Card(
                onClick = onContinueReading,
                shape = RoundedCornerShape(22.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.55f)),
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("continue_reading_card")
            ) {
                Row(
                    modifier = Modifier.padding(18.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Surface(
                        shape = CircleShape,
                        color = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(48.dp)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.MenuBook,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.onPrimary
                            )
                        }
                    }
                    Spacer(Modifier.width(14.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "Continuar leitura ($activeVersionCode)",
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.primary
                        )
                        Text(
                            text = "${currentBook.name} · Capítulo $selectedChapter",
                            style = MaterialTheme.typography.titleLarge,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Text(
                            text = "Com áudio offline e marcação de versículos",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                        contentDescription = "Abrir leitor",
                        tint = MaterialTheme.colorScheme.primary
                    )
                }
            }
        }

        // Quick Highlights Row: Daily Quiz 70d & Sunday Weekly Exam 30q
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Card(
                    onClick = onOpenDailyQuiz,
                    shape = RoundedCornerShape(22.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.7f)),
                    modifier = Modifier
                        .weight(1f)
                        .testTag("home_daily_quiz_card")
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Icon(
                            Icons.Filled.Quiz,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.secondary
                        )
                        Spacer(Modifier.height(10.dp))
                        Text(
                            text = "Quiz Dia $todayCycleDay/70",
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.onSecondaryContainer
                        )
                        Text(
                            text = "10 perguntas inéditas · $completedQuizDaysCount feitos",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
                Card(
                    onClick = onOpenWeeklyExam,
                    shape = RoundedCornerShape(22.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.75f)),
                    modifier = Modifier
                        .weight(1f)
                        .testTag("home_weekly_exam_card")
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Icon(
                            Icons.Filled.Star,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.tertiary
                        )
                        Spacer(Modifier.height(10.dp))
                        Text(
                            text = if (sundayExamInfo.isSundayNow) "Prova Liberada!" else "Prova de Domingo",
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.onTertiaryContainer
                        )
                        Text(
                            text = "30 questões · ${sundayExamInfo.weekLabel}",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            maxLines = 2,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }
            }
        }

        // Unique Exclusive Pillars Section
        item {
            Text(
                text = "Estudos Exclusivos",
                style = MaterialTheme.typography.titleLarge,
                modifier = Modifier.padding(top = 4.dp)
            )
            Spacer(Modifier.height(10.dp))
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                ExclusiveShortcutRow(
                    title = "Mistérios & O Que Poucos Ensinam",
                    subtitle = "Nephilins, Abadom vs. Shiva, código de Gênesis 5, Conselho Divino e significados ocultos",
                    badge = "12 estudos",
                    onClick = { onOpenStudies(0) }
                )
                ExclusiveShortcutRow(
                    title = "Livros Relacionados (Fora do Cânon)",
                    subtitle = "1 Enoque, Jubileus, Jasar, Didaquê, Evangelho de Tomé, Macabeus e mais",
                    badge = "10 livros",
                    onClick = { onOpenStudies(1) }
                )
                ExclusiveShortcutRow(
                    title = "Vertentes do Cristianismo",
                    subtitle = "Católica, Ortodoxa, Batista, Assembleia, CCB, Luterana, Presbiteriana, Adventista e outras",
                    badge = "16 vertentes",
                    onClick = { onOpenStudies(2) }
                )
            }
        }

        // Active Reading Plan preview
        val featuredPlan = readingPlans.firstOrNull()
        if (featuredPlan != null) {
            item {
                val done = featuredPlan.completedDaySet().size
                val frac = (done.toFloat() / featuredPlan.totalDays.coerceAtLeast(1)).coerceIn(0f, 1f)
                Card(
                    onClick = onOpenPlans,
                    shape = RoundedCornerShape(22.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLow),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                ) {
                    Column(modifier = Modifier.padding(18.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "Plano de Leitura",
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.primary
                            )
                            Text(
                                text = "$done / ${featuredPlan.totalDays} dias",
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        Spacer(Modifier.height(4.dp))
                        Text(featuredPlan.title, style = MaterialTheme.typography.titleMedium)
                        Spacer(Modifier.height(10.dp))
                        LinearProgressIndicator(
                            progress = { frac },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(8.dp)
                                .clip(RoundedCornerShape(50))
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun ExclusiveShortcutRow(
    title: String,
    subtitle: String,
    badge: String,
    onClick: () -> Unit
) {
    Card(
        onClick = onClick,
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLowest),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(title, style = MaterialTheme.typography.titleMedium)
                Spacer(Modifier.height(4.dp))
                Text(
                    subtitle,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            Spacer(Modifier.width(12.dp))
            Surface(
                shape = RoundedCornerShape(50),
                color = MaterialTheme.colorScheme.primaryContainer
            ) {
                Text(
                    text = badge,
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onPrimaryContainer,
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                )
            }
        }
    }
}

@Composable
private fun ReaderContent(
    selectedBookIndex: Int,
    selectedChapter: Int,
    verses: List<BibleVerseEntity>,
    availableChapters: List<Int>,
    activeVersion: BibleVersionEntity?,
    fontSizeSp: Float,
    bookmarks: List<BookmarkEntity>,
    audioState: AudioPlaybackState,
    onOpenBookPicker: () -> Unit,
    onSelectChapter: (Int) -> Unit,
    onPlayChapter: (Int) -> Unit,
    onToggleBookmark: (BibleVerseEntity) -> Unit,
    onShareVerse: (BibleVerseEntity) -> Unit,
    onFontSizeChange: (Float) -> Unit,
    onOpenVersionsTab: () -> Unit
) {
    val book = BibleBooksCatalog.byIndex(selectedBookIndex)
    val bookmarkedKeys = remember(bookmarks) {
        bookmarks.map { "${it.versionCode}_${it.bookIndex}_${it.chapter}_${it.verse}" }.toSet()
    }

    Column(modifier = Modifier.fillMaxSize()) {
        // Reader Control Bar
        Surface(
            color = MaterialTheme.colorScheme.surfaceContainerLow,
            shape = RoundedCornerShape(20.dp),
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp, vertical = 4.dp)
        ) {
            Row(
                modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(
                    modifier = Modifier
                        .clip(RoundedCornerShape(14.dp))
                        .clickable(onClick = onOpenBookPicker)
                        .padding(horizontal = 10.dp, vertical = 8.dp)
                        .testTag("reader_book_selector"),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "${book.name} $selectedChapter",
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Icon(Icons.Filled.ExpandMore, contentDescription = "Trocar livro ou capítulo")
                }

                Row(verticalAlignment = Alignment.CenterVertically) {
                    IconButton(onClick = { onFontSizeChange(fontSizeSp - 2f) }) {
                        Text("A-", style = MaterialTheme.typography.labelLarge)
                    }
                    IconButton(onClick = { onFontSizeChange(fontSizeSp + 2f) }) {
                        Text("A+", style = MaterialTheme.typography.labelLarge)
                    }
                    FilledTonalIconButton(
                        onClick = { onPlayChapter(0) },
                        enabled = verses.isNotEmpty(),
                        modifier = Modifier.testTag("reader_play_audio_button")
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.VolumeUp,
                            contentDescription = "Ouvir capítulo em áudio offline"
                        )
                    }
                }
            }
        }

        if (verses.isEmpty()) {
            // Chapter not in offline starter pack -> graceful guidance + jump to offline chapters or download full text
            LazyColumn(
                contentPadding = PaddingValues(20.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                item {
                    Card(
                        shape = RoundedCornerShape(24.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLowest),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                    ) {
                        Column(modifier = Modifier.padding(20.dp)) {
                            Text(
                                text = "${book.name} · Capítulo $selectedChapter",
                                style = MaterialTheme.typography.titleLarge
                            )
                            Spacer(Modifier.height(8.dp))
                            Text(
                                text = "O pacote inicial offline traz os capítulos essenciais de todos os 66 livros. Para ler este capítulo completo e todos os 31.102 versículos 100% offline, baixe a tradução completa na aba Versões.",
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            Spacer(Modifier.height(14.dp))
                            Button(onClick = onOpenVersionsTab) {
                                Icon(Icons.Filled.CloudDownload, contentDescription = null, modifier = Modifier.size(18.dp))
                                Spacer(Modifier.width(8.dp))
                                Text("Baixar Bíblia Completa")
                            }
                            if (availableChapters.isNotEmpty()) {
                                Spacer(Modifier.height(16.dp))
                                Text(
                                    text = "Capítulos de ${book.name} já disponíveis offline agora:",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = MaterialTheme.colorScheme.primary
                                )
                                Spacer(Modifier.height(8.dp))
                                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                    items(availableChapters) { ch ->
                                        AssistChip(
                                            onClick = { onSelectChapter(ch) },
                                            label = { Text("Cap. $ch") }
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }
        } else {
            LazyColumn(
                contentPadding = PaddingValues(start = 20.dp, end = 20.dp, top = 10.dp, bottom = 120.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                if (activeVersion?.isFullTextDownloaded == false) {
                    item {
                        Surface(
                            shape = RoundedCornerShape(14.dp),
                            color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.55f),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = "Seleção essencial offline · Baixe a versão completa para ter todos os 31.102 versículos.",
                                    style = MaterialTheme.typography.bodySmall,
                                    modifier = Modifier.weight(1f)
                                )
                                TextButton(onClick = onOpenVersionsTab) {
                                    Text("Baixar")
                                }
                            }
                        }
                    }
                }

                itemsIndexed(verses, key = { _, v -> "${v.versionCode}_${v.bookIndex}_${v.chapter}_${v.verse}" }) { index, verse ->
                    val isBookmarked = bookmarkedKeys.contains("${verse.versionCode}_${verse.bookIndex}_${verse.chapter}_${verse.verse}")
                    val isSpeaking = audioState.isPlaying && audioState.currentVerseNumber == verse.verse &&
                        audioState.currentTitle.startsWith("${book.name} $selectedChapter")
                    var showActions by remember { mutableStateOf(false) }

                    Surface(
                        shape = RoundedCornerShape(16.dp),
                        color = when {
                            isSpeaking -> MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.75f)
                            isBookmarked -> MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.4f)
                            else -> Color.Transparent
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { showActions = !showActions }
                    ) {
                        Column(modifier = Modifier.padding(horizontal = 10.dp, vertical = 8.dp)) {
                            Row(verticalAlignment = Alignment.Top) {
                                Text(
                                    text = "${verse.verse}",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = MaterialTheme.colorScheme.primary,
                                    fontWeight = FontWeight.Bold,
                                    modifier = Modifier.padding(top = 5.dp, end = 10.dp)
                                )
                                Text(
                                    text = verse.text,
                                    fontFamily = ScriptureSerifFont,
                                    fontSize = fontSizeSp.sp,
                                    lineHeight = (fontSizeSp * 1.58f).sp,
                                    color = MaterialTheme.colorScheme.onBackground,
                                    modifier = Modifier.weight(1f)
                                )
                            }
                            AnimatedVisibility(visible = showActions) {
                                Row(
                                    modifier = Modifier.padding(top = 8.dp, start = 20.dp),
                                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                                ) {
                                    TextButton(onClick = { onToggleBookmark(verse) }) {
                                        Icon(
                                            if (isBookmarked) Icons.Filled.Bookmark else Icons.Filled.BookmarkBorder,
                                            contentDescription = null,
                                            modifier = Modifier.size(18.dp)
                                        )
                                        Spacer(Modifier.width(4.dp))
                                        Text(if (isBookmarked) "Salvo" else "Salvar")
                                    }
                                    TextButton(onClick = { onPlayChapter(index) }) {
                                        Icon(Icons.Filled.PlayArrow, contentDescription = null, modifier = Modifier.size(18.dp))
                                        Spacer(Modifier.width(4.dp))
                                        Text("Ouvir daqui")
                                    }
                                    TextButton(onClick = { onShareVerse(verse) }) {
                                        Icon(Icons.Filled.Share, contentDescription = null, modifier = Modifier.size(18.dp))
                                        Spacer(Modifier.width(4.dp))
                                        Text("Enviar")
                                    }
                                }
                            }
                        }
                    }
                }

                // Chapter footer navigation
                item {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 12.dp),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        OutlinedButton(
                            onClick = { onSelectChapter((selectedChapter - 1).coerceAtLeast(1)) },
                            enabled = selectedChapter > 1
                        ) {
                            Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = null, modifier = Modifier.size(18.dp))
                            Spacer(Modifier.width(6.dp))
                            Text("Anterior")
                        }
                        OutlinedButton(
                            onClick = { onSelectChapter((selectedChapter + 1).coerceAtMost(book.totalChapters)) },
                            enabled = selectedChapter < book.totalChapters
                        ) {
                            Text("Próximo")
                            Spacer(Modifier.width(6.dp))
                            Icon(Icons.AutoMirrored.Filled.ArrowForward, contentDescription = null, modifier = Modifier.size(18.dp))
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun ReadingPlansContent(
    plans: List<ReadingPlanEntity>,
    onTogglePlanDay: (ReadingPlanEntity, Int) -> Unit,
    onDeletePlan: (Long) -> Unit,
    onOpenCreateDialog: () -> Unit
) {
    LazyColumn(
        contentPadding = PaddingValues(start = 20.dp, end = 20.dp, top = 6.dp, bottom = 110.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text("Planos de Leitura", style = MaterialTheme.typography.headlineSmall)
                    Text(
                        "Siga jornadas prontas ou monte seu próprio plano personalizado.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                Spacer(Modifier.width(8.dp))
                FilledTonalButton(
                    onClick = onOpenCreateDialog,
                    modifier = Modifier.testTag("create_custom_plan_button")
                ) {
                    Icon(Icons.Filled.Add, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(Modifier.width(4.dp))
                    Text("Criar")
                }
            }
        }

        items(plans, key = { it.id }) { plan ->
            var expanded by rememberSaveable(plan.id) { mutableStateOf(false) }
            val completed = plan.completedDaySet()
            val readings = plan.dailyReadings()
            val progress = (completed.size.toFloat() / plan.totalDays.coerceAtLeast(1)).coerceIn(0f, 1f)

            Card(
                shape = RoundedCornerShape(22.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLowest),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
            ) {
                Column(modifier = Modifier.padding(18.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "${plan.focusCategory}${if (plan.isCustom) " · Personalizado" else ""}",
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.primary
                            )
                            Text(plan.title, style = MaterialTheme.typography.titleMedium)
                            Spacer(Modifier.height(4.dp))
                            Text(
                                plan.description,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        if (plan.isCustom) {
                            IconButton(onClick = { onDeletePlan(plan.id) }) {
                                Icon(Icons.Filled.DeleteOutline, contentDescription = "Remover plano personalizado")
                            }
                        }
                    }

                    Spacer(Modifier.height(12.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            "${completed.size} de ${plan.totalDays} dias concluídos",
                            style = MaterialTheme.typography.labelMedium
                        )
                        Text(
                            "${(progress * 100).toInt()}%",
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.primary
                        )
                    }
                    Spacer(Modifier.height(6.dp))
                    LinearProgressIndicator(
                        progress = { progress },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(8.dp)
                            .clip(RoundedCornerShape(50))
                    )
                    Spacer(Modifier.height(8.dp))
                    TextButton(onClick = { expanded = !expanded }) {
                        Text(if (expanded) "Ocultar cronograma" else "Ver dias do plano")
                        Spacer(Modifier.width(4.dp))
                        Icon(
                            if (expanded) Icons.Filled.ExpandLess else Icons.Filled.ExpandMore,
                            contentDescription = null
                        )
                    }

                    AnimatedVisibility(visible = expanded) {
                        Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                            readings.forEachIndexed { idx, label ->
                                val dayNum = idx + 1
                                val isDone = completed.contains(dayNum)
                                Surface(
                                    onClick = { onTogglePlanDay(plan, dayNum) },
                                    shape = RoundedCornerShape(14.dp),
                                    color = if (isDone) MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.55f)
                                    else MaterialTheme.colorScheme.surfaceContainerLow
                                ) {
                                    Row(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .padding(horizontal = 12.dp, vertical = 12.dp),
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Icon(
                                            imageVector = if (isDone) Icons.Filled.CheckCircle else Icons.Filled.RadioButtonUnchecked,
                                            contentDescription = if (isDone) "Dia concluído" else "Marcar dia como lido",
                                            tint = if (isDone) MaterialTheme.colorScheme.secondary else MaterialTheme.colorScheme.outline
                                        )
                                        Spacer(Modifier.width(10.dp))
                                        Text(
                                            text = label,
                                            style = MaterialTheme.typography.bodyMedium,
                                            color = MaterialTheme.colorScheme.onSurface
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun BookmarksContent(
    bookmarks: List<BookmarkEntity>,
    onOpenBookmark: (BookmarkEntity) -> Unit,
    onDeleteBookmark: (Long) -> Unit
) {
    if (bookmarks.isEmpty()) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(32.dp),
            contentAlignment = Alignment.Center
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Icon(
                    Icons.Filled.BookmarkBorder,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(48.dp)
                )
                Spacer(Modifier.height(12.dp))
                Text("Nenhum versículo salvo ainda", style = MaterialTheme.typography.titleMedium)
                Spacer(Modifier.height(6.dp))
                Text(
                    "Toque em qualquer versículo durante a leitura para salvá-lo aqui offline.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    } else {
        LazyColumn(
            contentPadding = PaddingValues(start = 20.dp, end = 20.dp, top = 8.dp, bottom = 110.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(bookmarks, key = { it.id }) { bm ->
                Card(
                    onClick = { onOpenBookmark(bm) },
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLowest),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "${bm.bookName} ${bm.chapter}:${bm.verse} (${bm.versionCode})",
                                style = MaterialTheme.typography.titleSmall,
                                color = MaterialTheme.colorScheme.primary
                            )
                            IconButton(onClick = { onDeleteBookmark(bm.id) }) {
                                Icon(Icons.Filled.DeleteOutline, contentDescription = "Remover favorito")
                            }
                        }
                        Text(
                            text = "“${bm.text}”",
                            fontFamily = ScriptureSerifFont,
                            fontStyle = FontStyle.Italic,
                            fontSize = 16.sp,
                            lineHeight = 24.sp
                        )
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun BookAndChapterPickerSheet(
    currentBookIndex: Int,
    currentChapter: Int,
    onDismiss: () -> Unit,
    onSelect: (Int, Int) -> Unit
) {
    var testamentFilter by remember { mutableStateOf("AT") }
    var pickedBook by remember { mutableStateOf<Int?>(null) }

    ModalBottomSheet(onDismissRequest = onDismiss) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .height(480.dp)
                .padding(horizontal = 20.dp)
        ) {
            if (pickedBook == null) {
                Text("Escolha um Livro (66 livros)", style = MaterialTheme.typography.titleLarge)
                Spacer(Modifier.height(10.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    FilterChip(
                        selected = testamentFilter == "AT",
                        onClick = { testamentFilter = "AT" },
                        label = { Text("Antigo Testamento (39)") }
                    )
                    FilterChip(
                        selected = testamentFilter == "NT",
                        onClick = { testamentFilter = "NT" },
                        label = { Text("Novo Testamento (27)") }
                    )
                }
                Spacer(Modifier.height(10.dp))
                val filtered = BibleBooksCatalog.books.filter { it.testament == testamentFilter }
                LazyColumn(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    items(filtered, key = { it.index }) { book ->
                        val isCurrent = book.index == currentBookIndex
                        Surface(
                            onClick = { pickedBook = book.index },
                            shape = RoundedCornerShape(14.dp),
                            color = if (isCurrent) MaterialTheme.colorScheme.primaryContainer
                            else MaterialTheme.colorScheme.surfaceContainerLow
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 14.dp, vertical = 14.dp),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Column {
                                    Text(book.name, style = MaterialTheme.typography.titleSmall)
                                    Text(
                                        book.category,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                                Text(
                                    "${book.totalChapters} cap.",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = MaterialTheme.colorScheme.primary
                                )
                            }
                        }
                    }
                }
            } else {
                val meta = BibleBooksCatalog.byIndex(pickedBook!!)
                Row(verticalAlignment = Alignment.CenterVertically) {
                    IconButton(onClick = { pickedBook = null }) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Voltar para livros")
                    }
                    Text("${meta.name} · Escolha o Capítulo", style = MaterialTheme.typography.titleLarge)
                }
                Spacer(Modifier.height(10.dp))
                LazyVerticalGrid(
                    columns = GridCells.Adaptive(minSize = 58.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items((1..meta.totalChapters).toList()) { ch ->
                        val isSelected = meta.index == currentBookIndex && ch == currentChapter
                        Surface(
                            onClick = { onSelect(meta.index, ch) },
                            shape = RoundedCornerShape(14.dp),
                            color = if (isSelected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surfaceContainerLow,
                            modifier = Modifier.height(48.dp)
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Text(
                                    text = "$ch",
                                    style = MaterialTheme.typography.labelLarge,
                                    color = if (isSelected) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurface
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun CreateCustomPlanDialog(
    onDismiss: () -> Unit,
    onCreate: (String, String, Int) -> Unit
) {
    var title by remember { mutableStateOf("") }
    val focusOptions = listOf(
        "Bíblia Toda",
        "Novo Testamento",
        "Antigo Testamento",
        "Evangelhos & Cartas",
        "Salmos & Sabedoria",
        "Profetas & Apocalipse"
    )
    var selectedFocus by remember { mutableStateOf(focusOptions.first()) }
    val dayOptions = listOf(7, 14, 21, 30, 60)
    var selectedDays by remember { mutableIntStateOf(14) }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Novo Plano Personalizado", style = MaterialTheme.typography.titleLarge) },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                OutlinedTextField(
                    value = title,
                    onValueChange = { title = it },
                    label = { Text("Nome do plano") },
                    placeholder = { Text("Ex.: Minha Jornada Matinal") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
                Text("Foco da leitura:", style = MaterialTheme.typography.labelMedium)
                LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    items(focusOptions) { opt ->
                        FilterChip(
                            selected = selectedFocus == opt,
                            onClick = { selectedFocus = opt },
                            label = { Text(opt) }
                        )
                    }
                }
                Text("Duração (dias):", style = MaterialTheme.typography.labelMedium)
                LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    items(dayOptions) { d ->
                        FilterChip(
                            selected = selectedDays == d,
                            onClick = { selectedDays = d },
                            label = { Text("$d dias") }
                        )
                    }
                }
            }
        },
        confirmButton = {
            Button(onClick = { onCreate(title, selectedFocus, selectedDays) }) {
                Text("Criar Plano")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Cancelar")
            }
        }
    )
}
