package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Headphones
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.SkipNext
import androidx.compose.material.icons.filled.SkipPrevious
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.data.audio.AudioPlaybackState
import com.example.ui.AppViewModel
import com.example.ui.BottomDestination
import com.example.ui.screens.BibleHomeAndReaderScreen
import com.example.ui.screens.BibleSubTab
import com.example.ui.screens.QuizzesAndExamScreen
import com.example.ui.screens.SearchScreen
import com.example.ui.screens.StudiesHubScreen
import com.example.ui.screens.VersionsAndThemesScreen
import com.example.ui.theme.AMelhorBibliaTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val viewModel: AppViewModel = viewModel()
            AMelhorBibliaApp(viewModel = viewModel)
        }
    }
}

@Composable
private fun AMelhorBibliaApp(viewModel: AppViewModel) {
    val preferences by viewModel.preferences.collectAsStateWithLifecycle()
    val versions by viewModel.versions.collectAsStateWithLifecycle()
    val bookmarks by viewModel.bookmarks.collectAsStateWithLifecycle()
    val readingPlans by viewModel.readingPlans.collectAsStateWithLifecycle()
    val quizCompletions by viewModel.quizCompletions.collectAsStateWithLifecycle()
    val weeklyExamResults by viewModel.weeklyExamResults.collectAsStateWithLifecycle()
    val selectedBookIndex by viewModel.selectedBookIndex.collectAsStateWithLifecycle()
    val selectedChapter by viewModel.selectedChapter.collectAsStateWithLifecycle()
    val verses by viewModel.currentChapterVerses.collectAsStateWithLifecycle()
    val availableChapters by viewModel.availableChaptersForBook.collectAsStateWithLifecycle()
    val audioState by viewModel.audioState.collectAsStateWithLifecycle()
    val downloadProgress by viewModel.downloadProgress.collectAsStateWithLifecycle()
    val downloadMessage by viewModel.downloadMessage.collectAsStateWithLifecycle()
    val searchQuery by viewModel.searchQuery.collectAsStateWithLifecycle()
    val isSearching by viewModel.isSearching.collectAsStateWithLifecycle()
    val searchSummary by viewModel.searchSummary.collectAsStateWithLifecycle()
    val sundayExamInfo by viewModel.sundayExamInfo.collectAsStateWithLifecycle()

    var currentDestination by rememberSaveable { mutableStateOf(BottomDestination.BIBLIA) }
    var bibleSubTab by rememberSaveable { mutableStateOf(BibleSubTab.INICIO) }
    var quizzesTabIsWeekly by rememberSaveable { mutableStateOf(false) }
    var studiesTabIndex by rememberSaveable { mutableIntStateOf(0) }
    var customizeTabIsThemes by rememberSaveable { mutableStateOf(false) }

    val activeVersion = versions.firstOrNull { it.versionCode == preferences.activeVersionCode }

    // Graceful back navigation from secondary bottom tabs to Home
    BackHandler(enabled = currentDestination != BottomDestination.BIBLIA || bibleSubTab != BibleSubTab.INICIO) {
        if (currentDestination != BottomDestination.BIBLIA) {
            currentDestination = BottomDestination.BIBLIA
        } else {
            bibleSubTab = BibleSubTab.INICIO
        }
    }

    AMelhorBibliaTheme(themeId = preferences.themeId) {
        BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
            val useRail = maxWidth >= 600.dp

            val contentSlot: @Composable (Modifier) -> Unit = { contentModifier ->
                Box(
                    modifier = contentModifier.fillMaxSize(),
                    contentAlignment = Alignment.TopCenter
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxHeight()
                            .widthIn(max = 860.dp)
                            .fillMaxWidth()
                    ) {
                        when (currentDestination) {
                            BottomDestination.BIBLIA -> BibleHomeAndReaderScreen(
                                subTab = bibleSubTab,
                                onSelectSubTab = { bibleSubTab = it },
                                preferences = preferences,
                                dailyVerse = viewModel.dailyVerse,
                                selectedBookIndex = selectedBookIndex,
                                selectedChapter = selectedChapter,
                                verses = verses,
                                availableChapters = availableChapters,
                                activeVersion = activeVersion,
                                bookmarks = bookmarks,
                                readingPlans = readingPlans,
                                completedQuizDaysCount = quizCompletions.size,
                                sundayExamInfo = sundayExamInfo,
                                audioState = audioState,
                                onSelectBookAndChapter = viewModel::selectBookAndChapter,
                                onPlayDailyVerse = viewModel::playDailyVerseAudio,
                                onPlayChapterAudio = viewModel::playChapterAudio,
                                onToggleBookmark = viewModel::toggleBookmark,
                                onDeleteBookmark = viewModel::deleteBookmark,
                                onTogglePlanDay = viewModel::toggleReadingPlanDay,
                                onCreateCustomPlan = viewModel::createCustomReadingPlan,
                                onDeletePlan = viewModel::deleteReadingPlan,
                                onFontSizeChange = viewModel::setFontSize,
                                onOpenVersionsTab = {
                                    customizeTabIsThemes = false
                                    currentDestination = BottomDestination.PERSONALIZAR
                                },
                                onOpenThemesTab = {
                                    customizeTabIsThemes = true
                                    currentDestination = BottomDestination.PERSONALIZAR
                                },
                                onOpenQuizzesTab = { weekly ->
                                    quizzesTabIsWeekly = weekly
                                    viewModel.refreshSundayExamInfo()
                                    currentDestination = BottomDestination.QUIZZES
                                },
                                onOpenStudiesTab = { tabIdx ->
                                    studiesTabIndex = tabIdx
                                    currentDestination = BottomDestination.ESTUDOS
                                }
                            )

                            BottomDestination.PESQUISA -> SearchScreen(
                                query = searchQuery,
                                activeVersionCode = preferences.activeVersionCode,
                                isSearching = isSearching,
                                summary = searchSummary,
                                onQueryChange = viewModel::updateSearchQuery,
                                onSubmitSearch = { viewModel.performSearch(it) },
                                onSelectTheme = viewModel::searchByTheme,
                                onOpenVerseInReader = { bIdx, chap ->
                                    viewModel.selectBookAndChapter(bIdx, chap)
                                    bibleSubTab = BibleSubTab.LEITOR
                                    currentDestination = BottomDestination.BIBLIA
                                },
                                onOpenVersionsTab = {
                                    customizeTabIsThemes = false
                                    currentDestination = BottomDestination.PERSONALIZAR
                                }
                            )

                            BottomDestination.QUIZZES -> QuizzesAndExamScreen(
                                selectedTabIsWeekly = quizzesTabIsWeekly,
                                onSelectTabWeekly = {
                                    quizzesTabIsWeekly = it
                                    if (it) viewModel.refreshSundayExamInfo()
                                },
                                preferences = preferences,
                                quizCompletions = quizCompletions,
                                sundayExamInfo = sundayExamInfo,
                                weeklyExamResults = weeklyExamResults,
                                onCompleteDailyQuiz = viewModel::recordDailyQuizCompletion,
                                onStartNextCycle = viewModel::startNextQuizCycle,
                                onCompleteWeeklyExam = viewModel::recordWeeklyExamResult
                            )

                            BottomDestination.ESTUDOS -> StudiesHubScreen(
                                selectedTabIndex = studiesTabIndex,
                                onSelectTabIndex = { studiesTabIndex = it },
                                onPlayAudio = viewModel::playArticleAudio
                            )

                            BottomDestination.PERSONALIZAR -> VersionsAndThemesScreen(
                                selectedTabIsThemes = customizeTabIsThemes,
                                onSelectTabThemes = { customizeTabIsThemes = it },
                                preferences = preferences,
                                versions = versions,
                                downloadProgress = downloadProgress,
                                downloadMessage = downloadMessage,
                                onSelectVersion = viewModel::selectVersion,
                                onDownloadVersion = viewModel::downloadVersion,
                                onRemoveVersion = viewModel::removeDownloadedVersion,
                                onDismissDownloadMessage = viewModel::clearDownloadMessage,
                                onSelectTheme = viewModel::setTheme,
                                onFontSizeChange = viewModel::setFontSize,
                                onTtsSpeedChange = viewModel::setTtsSpeed
                            )
                        }

                        // Cozy floating Mini Audio Player whenever TTS audio is active
                        AnimatedVisibility(
                            visible = audioState.currentTitle.isNotEmpty() && (audioState.isPlaying || audioState.totalItems > 0),
                            modifier = Modifier
                                .align(Alignment.BottomCenter)
                                .padding(horizontal = 16.dp, vertical = 10.dp)
                        ) {
                            MiniAudioPlayerBar(
                                state = audioState,
                                onPlayPause = viewModel::toggleAudioPlayPause,
                                onPrev = viewModel::skipAudioPrevious,
                                onNext = viewModel::skipAudioNext,
                                onStop = viewModel::stopAudio
                            )
                        }
                    }
                }
            }

            if (useRail) {
                Scaffold(
                    contentWindowInsets = WindowInsets.safeDrawing,
                    containerColor = MaterialTheme.colorScheme.background
                ) { innerPadding ->
                    Row(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(innerPadding)
                    ) {
                        NavigationRail(containerColor = MaterialTheme.colorScheme.surfaceContainerLow) {
                            Spacer(Modifier.weight(1f))
                            BottomDestination.entries.forEach { dest ->
                                val selected = dest == currentDestination
                                NavigationRailItem(
                                    selected = selected,
                                    onClick = { currentDestination = dest },
                                    icon = {
                                        Icon(
                                            imageVector = if (selected) dest.selectedIcon else dest.unselectedIcon,
                                            contentDescription = dest.label
                                        )
                                    },
                                    label = { Text(dest.label, maxLines = 1) },
                                    modifier = Modifier.testTag(dest.testTag)
                                )
                            }
                            Spacer(Modifier.weight(1f))
                        }
                        contentSlot(Modifier.weight(1f))
                    }
                }
            } else {
                Scaffold(
                    contentWindowInsets = WindowInsets.safeDrawing,
                    containerColor = MaterialTheme.colorScheme.background,
                    bottomBar = {
                        NavigationBar(
                            windowInsets = WindowInsets.navigationBars,
                            containerColor = MaterialTheme.colorScheme.surfaceContainerLow
                        ) {
                            BottomDestination.entries.forEach { dest ->
                                val selected = dest == currentDestination
                                NavigationBarItem(
                                    selected = selected,
                                    onClick = { currentDestination = dest },
                                    icon = {
                                        Icon(
                                            imageVector = if (selected) dest.selectedIcon else dest.unselectedIcon,
                                            contentDescription = dest.label
                                        )
                                    },
                                    label = {
                                        Text(
                                            text = dest.label,
                                            maxLines = 1,
                                            overflow = TextOverflow.Ellipsis
                                        )
                                    },
                                    modifier = Modifier.testTag(dest.testTag)
                                )
                            }
                        }
                    }
                ) { innerPadding ->
                    contentSlot(Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
private fun MiniAudioPlayerBar(
    state: AudioPlaybackState,
    onPlayPause: () -> Unit,
    onPrev: () -> Unit,
    onNext: () -> Unit,
    onStop: () -> Unit
) {
    Surface(
        shape = RoundedCornerShape(22.dp),
        color = MaterialTheme.colorScheme.surfaceContainerHighest,
        tonalElevation = 6.dp,
        shadowElevation = 6.dp,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        modifier = Modifier
            .fillMaxWidth()
            .testTag("mini_audio_player_bar")
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(2.dp)
        ) {
            Icon(
                Icons.Filled.Headphones,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary
            )
            Spacer(Modifier.width(8.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = state.currentTitle,
                    style = MaterialTheme.typography.labelLarge,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = if (state.errorMessage != null) state.errorMessage
                    else if (state.totalItems > 1) "Trecho ${state.currentIndex + 1} de ${state.totalItems} · ${"%.2f".format(state.speechRate)}×"
                    else "Áudio offline · ${"%.2f".format(state.speechRate)}×",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1
                )
            }
            if (state.totalItems > 1) {
                IconButton(onClick = onPrev) {
                    Icon(Icons.Filled.SkipPrevious, contentDescription = "Versículo anterior")
                }
            }
            IconButton(onClick = onPlayPause) {
                Icon(
                    imageVector = if (state.isPlaying) Icons.Filled.Pause else Icons.Filled.PlayArrow,
                    contentDescription = if (state.isPlaying) "Pausar áudio" else "Reproduzir áudio"
                )
            }
            if (state.totalItems > 1) {
                IconButton(onClick = onNext) {
                    Icon(Icons.Filled.SkipNext, contentDescription = "Próximo versículo")
                }
            }
            IconButton(onClick = onStop) {
                Icon(Icons.Filled.Close, contentDescription = "Fechar reprodutor de áudio")
            }
        }
    }
}
