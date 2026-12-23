package com.example.ui

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.BookmarkBorder
import androidx.compose.material.icons.outlined.MenuBook
import androidx.compose.material.icons.outlined.Quiz
import androidx.compose.material.icons.rounded.Bookmark
import androidx.compose.material.icons.rounded.FormatSize
import androidx.compose.material.icons.rounded.MenuBook
import androidx.compose.material.icons.rounded.Quiz
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.R
import com.example.data.model.AppTab
import com.example.ui.components.AccessibilitySettingsSheet
import com.example.ui.screens.FlashcardScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.MyWordsScreen
import com.example.ui.screens.PracticeScreen
import com.example.ui.theme.AsanZabanTheme
import com.example.ui.viewmodel.LearningViewModel

@Composable
fun AsanZabanApp(
    viewModel: LearningViewModel = viewModel()
) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()

    CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
        AsanZabanTheme(fontScaleMultiplier = state.prefs.fontScale.multiplier) {
            val activeTopic = state.activeTopic
            val activeWord = state.activeWord

            if (activeTopic != null && activeWord != null) {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    FlashcardScreen(
                        topic = activeTopic,
                        word = activeWord,
                        currentIndex = state.activeWordIndex,
                        totalCount = state.activeTopicWords.size,
                        ttsStatus = state.ttsStatus,
                        activeUtteranceTag = state.activeUtteranceTag,
                        onBack = viewModel::closeFlashcards,
                        onSpeakWord = { text, slow ->
                            val tag = if (slow) "word_slow_${activeWord.id}" else "word_normal_${activeWord.id}"
                            viewModel.speakText(text, slow = slow, tag = tag)
                        },
                        onSpeakExample = { example ->
                            viewModel.speakText(example, slow = false, tag = "example_${activeWord.id}")
                        },
                        onToggleLearned = { viewModel.toggleLearned(activeWord) },
                        onToggleFavorite = { viewModel.toggleFavorite(activeWord) },
                        onPrevious = viewModel::goToPreviousWord,
                        onNext = viewModel::goToNextWord,
                        modifier = Modifier.statusBarsPadding()
                    )
                }
            } else {
                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    containerColor = MaterialTheme.colorScheme.background,
                    contentWindowInsets = WindowInsets.safeDrawing,
                    topBar = {
                        MainTopBar(
                            title = when (state.activeTab) {
                                AppTab.LESSONS -> stringResource(R.string.app_name)
                                AppTab.PRACTICE -> stringResource(R.string.nav_practice)
                                AppTab.MY_WORDS -> stringResource(R.string.nav_my_words)
                            },
                            onOpenSettings = viewModel::openSettingsSheet
                        )
                    },
                    bottomBar = {
                        MainBottomBar(
                            activeTab = state.activeTab,
                            onSelectTab = viewModel::selectTab
                        )
                    }
                ) { innerPadding ->
                    if (state.isLoading) {
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(innerPadding),
                            contentAlignment = Alignment.Center
                        ) {
                            CircularProgressIndicator(color = MaterialTheme.colorScheme.primary)
                        }
                    } else {
                        AnimatedContent(
                            targetState = state.activeTab,
                            transitionSpec = { fadeIn() togetherWith fadeOut() },
                            modifier = Modifier.padding(innerPadding),
                            label = "tabSwitch"
                        ) { tab ->
                            when (tab) {
                                AppTab.LESSONS -> HomeScreen(
                                    topics = state.topicsWithProgress,
                                    learnedWords = state.learnedWords,
                                    totalWords = state.totalWords,
                                    dailyTenLearned = state.dailyTenLearnedCount,
                                    dailyTenTotal = state.dailyTenWords.size,
                                    onContinueLearning = viewModel::continueLearning,
                                    onOpenDailyTen = viewModel::openDailyTen,
                                    onOpenTopic = { topicId -> viewModel.openTopic(topicId) }
                                )

                                AppTab.PRACTICE -> PracticeScreen(
                                    session = state.quizSession,
                                    activeUtteranceTag = state.activeUtteranceTag,
                                    onStartQuiz = viewModel::startQuiz,
                                    onSelectOption = viewModel::selectQuizOption,
                                    onNextQuestion = viewModel::nextQuizQuestion,
                                    onExitQuiz = viewModel::exitQuiz,
                                    onSpeakWord = { text, slow ->
                                        viewModel.speakText(
                                            text = text,
                                            slow = slow,
                                            tag = if (slow) "quiz_word_slow" else "quiz_word"
                                        )
                                    }
                                )

                                AppTab.MY_WORDS -> MyWordsScreen(
                                    words = state.filteredMyWords,
                                    topics = state.topicsWithProgress.map { it.topic },
                                    filter = state.wordFilter,
                                    selectedTopicId = state.selectedTopicFilter,
                                    searchQuery = state.searchQuery,
                                    activeUtteranceTag = state.activeUtteranceTag,
                                    onFilterChange = viewModel::setWordFilter,
                                    onTopicFilterChange = viewModel::setTopicFilter,
                                    onSearchChange = viewModel::setSearchQuery,
                                    onPlayWord = { word ->
                                        viewModel.speakText(word.english, slow = false, tag = "list_${word.id}")
                                    },
                                    onToggleFavorite = viewModel::toggleFavorite,
                                    onOpenWord = viewModel::openWordFromList
                                )
                            }
                        }
                    }
                }
            }

            if (state.showSettingsSheet) {
                val sample = stringResource(R.string.settings_sample_sentence)
                AccessibilitySettingsSheet(
                    fontScale = state.prefs.fontScale,
                    accent = state.prefs.accent,
                    ttsStatus = state.ttsStatus,
                    accentFallbackActive = state.accentFallbackActive,
                    onSelectFontScale = viewModel::setFontScale,
                    onSelectAccent = viewModel::setAccent,
                    onTestAudio = { viewModel.speakText(sample, slow = false, tag = "settings_test") },
                    onDismiss = viewModel::dismissSettingsSheet
                )
            }
        }
    }
}

@Composable
private fun MainTopBar(
    title: String,
    onOpenSettings: () -> Unit
) {
    Surface(
        color = MaterialTheme.colorScheme.background,
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .statusBarsPadding()
                .padding(horizontal = 18.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = title,
                style = MaterialTheme.typography.headlineLarge,
                color = MaterialTheme.colorScheme.onBackground
            )

            Surface(
                onClick = onOpenSettings,
                modifier = Modifier.testTag("open_settings_button"),
                shape = RoundedCornerShape(16.dp),
                color = MaterialTheme.colorScheme.surface,
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Rounded.FormatSize,
                        contentDescription = stringResource(R.string.action_text_size),
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(22.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = stringResource(R.string.action_text_size),
                        style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }
            }
        }
    }
}

@Composable
private fun MainBottomBar(
    activeTab: AppTab,
    onSelectTab: (AppTab) -> Unit
) {
    NavigationBar(
        containerColor = MaterialTheme.colorScheme.surface,
        tonalElevation = 4.dp,
        windowInsets = WindowInsets.navigationBars
    ) {
        NavigationBarItem(
            selected = activeTab == AppTab.LESSONS,
            onClick = { onSelectTab(AppTab.LESSONS) },
            icon = {
                Icon(
                    imageVector = if (activeTab == AppTab.LESSONS) Icons.Rounded.MenuBook else Icons.Outlined.MenuBook,
                    contentDescription = stringResource(R.string.nav_lessons),
                    modifier = Modifier.size(26.dp)
                )
            },
            label = {
                Text(
                    text = stringResource(R.string.nav_lessons),
                    style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold)
                )
            },
            colors = NavigationBarItemDefaults.colors(
                selectedIconColor = MaterialTheme.colorScheme.onPrimaryContainer,
                selectedTextColor = MaterialTheme.colorScheme.primary,
                indicatorColor = MaterialTheme.colorScheme.primaryContainer
            ),
            modifier = Modifier.testTag("tab_lessons")
        )
        NavigationBarItem(
            selected = activeTab == AppTab.PRACTICE,
            onClick = { onSelectTab(AppTab.PRACTICE) },
            icon = {
                Icon(
                    imageVector = if (activeTab == AppTab.PRACTICE) Icons.Rounded.Quiz else Icons.Outlined.Quiz,
                    contentDescription = stringResource(R.string.nav_practice),
                    modifier = Modifier.size(26.dp)
                )
            },
            label = {
                Text(
                    text = stringResource(R.string.nav_practice),
                    style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold)
                )
            },
            colors = NavigationBarItemDefaults.colors(
                selectedIconColor = MaterialTheme.colorScheme.onPrimaryContainer,
                selectedTextColor = MaterialTheme.colorScheme.primary,
                indicatorColor = MaterialTheme.colorScheme.primaryContainer
            ),
            modifier = Modifier.testTag("tab_practice")
        )
        NavigationBarItem(
            selected = activeTab == AppTab.MY_WORDS,
            onClick = { onSelectTab(AppTab.MY_WORDS) },
            icon = {
                Icon(
                    imageVector = if (activeTab == AppTab.MY_WORDS) Icons.Rounded.Bookmark else Icons.Outlined.BookmarkBorder,
                    contentDescription = stringResource(R.string.nav_my_words),
                    modifier = Modifier.size(26.dp)
                )
            },
            label = {
                Text(
                    text = stringResource(R.string.nav_my_words),
                    style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold)
                )
            },
            colors = NavigationBarItemDefaults.colors(
                selectedIconColor = MaterialTheme.colorScheme.onPrimaryContainer,
                selectedTextColor = MaterialTheme.colorScheme.primary,
                indicatorColor = MaterialTheme.colorScheme.primaryContainer
            ),
            modifier = Modifier.testTag("tab_my_words")
        )
    }
}
