package com.example.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.audio.PronunciationSpeaker
import com.example.data.local.AppDatabase
import com.example.data.local.UserPreferences
import com.example.data.local.UserPrefsState
import com.example.data.model.AccentOption
import com.example.data.model.AppTab
import com.example.data.model.FontScaleOption
import com.example.data.model.QuizMode
import com.example.data.model.QuizQuestion
import com.example.data.model.QuizSessionState
import com.example.data.model.TopicInfo
import com.example.data.model.TopicWithProgress
import com.example.data.model.TtsStatus
import com.example.data.model.WordEntity
import com.example.data.model.WordFilter
import com.example.data.repository.LearningRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

data class MainUiState(
    val isLoading: Boolean = true,
    val allWords: List<WordEntity> = emptyList(),
    val topicsWithProgress: List<TopicWithProgress> = emptyList(),
    val totalWords: Int = 0,
    val learnedWords: Int = 0,
    val prefs: UserPrefsState = UserPrefsState(),
    val activeTab: AppTab = AppTab.LESSONS,
    val activeTopicId: String? = null,
    val activeWordId: Int? = null,
    val wordFilter: WordFilter = WordFilter.SAVED,
    val searchQuery: String = "",
    val quizSession: QuizSessionState? = null,
    val showSettingsSheet: Boolean = false,
    val ttsStatus: TtsStatus = TtsStatus.INITIALIZING,
    val activeUtteranceTag: String? = null
) {
    val activeTopic: TopicInfo?
        get() = topicsWithProgress.firstOrNull { it.topic.id == activeTopicId }?.topic

    val activeTopicWords: List<WordEntity>
        get() = if (activeTopicId == null) emptyList()
        else allWords.filter { it.topicId == activeTopicId }

    val activeWordIndex: Int
        get() {
            val words = activeTopicWords
            if (words.isEmpty()) return 0
            val idx = words.indexOfFirst { it.id == activeWordId }
            return if (idx >= 0) idx else 0
        }

    val activeWord: WordEntity?
        get() = activeTopicWords.getOrNull(activeWordIndex)

    val filteredMyWords: List<WordEntity>
        get() {
            val base = when (wordFilter) {
                WordFilter.SAVED -> allWords.filter { it.isFavorite }
                WordFilter.LEARNED -> allWords.filter { it.isLearned }
                WordFilter.ALL -> allWords
            }
            val q = searchQuery.trim()
            if (q.isEmpty()) return base
            return base.filter {
                it.english.contains(q, ignoreCase = true) ||
                    it.persianMeaning.contains(q) ||
                    it.persianPhonetic.contains(q)
            }
        }
}

class LearningViewModel(application: Application) : AndroidViewModel(application) {

    private val database = AppDatabase.getInstance(application)
    private val preferences = UserPreferences(application)
    private val repository = LearningRepository(database.wordDao(), preferences)
    private val speaker = PronunciationSpeaker(application)

    private val _activeTab = MutableStateFlow(AppTab.LESSONS)
    private val _activeTopicId = MutableStateFlow<String?>(null)
    private val _activeWordId = MutableStateFlow<Int?>(null)
    private val _wordFilter = MutableStateFlow(WordFilter.SAVED)
    private val _searchQuery = MutableStateFlow("")
    private val _quizSession = MutableStateFlow<QuizSessionState?>(null)
    private val _showSettingsSheet = MutableStateFlow(false)

    private data class NavState(
        val tab: AppTab,
        val topicId: String?,
        val wordId: Int?,
        val filter: WordFilter,
        val query: String,
        val quiz: QuizSessionState?,
        val showSheet: Boolean
    )

    private val navFlow = combine(
        _activeTab,
        _activeTopicId,
        _activeWordId,
        _wordFilter,
        _searchQuery
    ) { tab, topicId, wordId, filter, query ->
        NavState(tab, topicId, wordId, filter, query, null, false)
    }.combine(_quizSession) { nav, quiz ->
        nav.copy(quiz = quiz)
    }.combine(_showSettingsSheet) { nav, showSheet ->
        nav.copy(showSheet = showSheet)
    }

    val uiState: StateFlow<MainUiState> = combine(
        repository.allWordsFlow,
        repository.prefsFlow,
        navFlow,
        speaker.status,
        speaker.activeUtteranceId
    ) { words, prefs, nav, ttsStatus, utteranceId ->
        val topicsProgress = repository.topics.map { topic ->
            val topicWords = words.filter { it.topicId == topic.id }
            TopicWithProgress(
                topic = topic,
                totalCount = topicWords.size,
                learnedCount = topicWords.count { it.isLearned }
            )
        }
        val tagPrefix = utteranceId?.substringBeforeLast("_")
        MainUiState(
            isLoading = words.isEmpty(),
            allWords = words,
            topicsWithProgress = topicsProgress,
            totalWords = words.size,
            learnedWords = words.count { it.isLearned },
            prefs = prefs,
            activeTab = nav.tab,
            activeTopicId = nav.topicId,
            activeWordId = nav.wordId,
            wordFilter = nav.filter,
            searchQuery = nav.query,
            quizSession = nav.quiz,
            showSettingsSheet = nav.showSheet,
            ttsStatus = ttsStatus,
            activeUtteranceTag = tagPrefix
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = MainUiState()
    )

    init {
        viewModelScope.launch {
            repository.ensureSeeded()
        }
        viewModelScope.launch {
            repository.prefsFlow
                .map { it.accent }
                .distinctUntilChanged()
                .collect { speaker.setAccent(it) }
        }
    }

    fun selectTab(tab: AppTab) {
        speaker.stop()
        _activeTab.value = tab
        if (tab != AppTab.LESSONS) {
            _activeTopicId.value = null
            _activeWordId.value = null
        }
    }

    fun openTopic(topicId: String, initialWordId: Int? = null) {
        val words = uiState.value.allWords.filter { it.topicId == topicId }
        val targetWord = when {
            initialWordId != null && words.any { it.id == initialWordId } -> words.first { it.id == initialWordId }
            else -> words.firstOrNull { !it.isLearned } ?: words.firstOrNull()
        }
        _activeTopicId.value = topicId
        _activeWordId.value = targetWord?.id
        if (targetWord != null) {
            viewModelScope.launch {
                repository.saveLastPosition(topicId, targetWord.id)
            }
        }
    }

    fun openWordFromList(word: WordEntity) {
        _activeTab.value = AppTab.LESSONS
        _activeTopicId.value = word.topicId
        _activeWordId.value = word.id
        viewModelScope.launch {
            repository.saveLastPosition(word.topicId, word.id)
        }
    }

    fun continueLearning() {
        val all = uiState.value.allWords
        if (all.isEmpty()) return
        val prefs = uiState.value.prefs
        val lastWord = all.firstOrNull { it.id == prefs.lastWordId && !it.isLearned }
        val nextUnlearned = lastWord ?: all.firstOrNull { !it.isLearned } ?: all.first()
        openTopic(nextUnlearned.topicId, nextUnlearned.id)
    }

    fun closeFlashcards() {
        speaker.stop()
        _activeTopicId.value = null
        _activeWordId.value = null
    }

    fun goToPreviousWord() {
        val words = uiState.value.activeTopicWords
        val currentIdx = uiState.value.activeWordIndex
        if (currentIdx > 0) {
            speaker.stop()
            val prev = words[currentIdx - 1]
            _activeWordId.value = prev.id
            viewModelScope.launch {
                repository.saveLastPosition(prev.topicId, prev.id)
            }
        }
    }

    fun goToNextWord() {
        val words = uiState.value.activeTopicWords
        val currentIdx = uiState.value.activeWordIndex
        if (currentIdx < words.lastIndex) {
            speaker.stop()
            val next = words[currentIdx + 1]
            _activeWordId.value = next.id
            viewModelScope.launch {
                repository.saveLastPosition(next.topicId, next.id)
            }
        }
    }

    fun toggleLearned(word: WordEntity) {
        viewModelScope.launch {
            repository.setWordLearned(word.id, !word.isLearned)
        }
    }

    fun toggleFavorite(word: WordEntity) {
        viewModelScope.launch {
            repository.setWordFavorite(word.id, !word.isFavorite)
        }
    }

    fun speakText(text: String, slow: Boolean, tag: String) {
        speaker.speak(text, slow = slow, tag = tag)
    }

    fun setWordFilter(filter: WordFilter) {
        _wordFilter.value = filter
    }

    fun setSearchQuery(query: String) {
        _searchQuery.value = query
    }

    fun startQuiz(mode: QuizMode) {
        val all = uiState.value.allWords
        if (all.size < 3) return
        val learnedFirst = all.filter { !it.isLearned }.shuffled() + all.filter { it.isLearned }.shuffled()
        val chosen = learnedFirst.take(6)
        val questions = chosen.map { target ->
            val distractors = all
                .filter { it.id != target.id && it.persianMeaning != target.persianMeaning }
                .shuffled()
                .take(2)
            QuizQuestion(
                word = target,
                options = (listOf(target) + distractors).shuffled()
            )
        }
        _quizSession.value = QuizSessionState(mode = mode, questions = questions)
        questions.firstOrNull()?.let { first ->
            speaker.speak(first.word.english, slow = false, tag = "quiz_word")
        }
    }

    fun selectQuizOption(optionWord: WordEntity) {
        val session = _quizSession.value ?: return
        if (session.isAnswered) return
        val current = session.currentQuestion ?: return
        val isCorrect = optionWord.id == current.word.id
        _quizSession.value = session.copy(
            selectedOptionId = optionWord.id,
            correctCount = if (isCorrect) session.correctCount + 1 else session.correctCount
        )
        if (!isCorrect) {
            speaker.speak(current.word.english, slow = true, tag = "quiz_word_slow")
        }
    }

    fun nextQuizQuestion() {
        val session = _quizSession.value ?: return
        speaker.stop()
        val nextIndex = session.currentIndex + 1
        if (nextIndex >= session.questions.size) {
            _quizSession.value = session.copy(isFinished = true)
        } else {
            _quizSession.value = session.copy(
                currentIndex = nextIndex,
                selectedOptionId = null
            )
            session.questions.getOrNull(nextIndex)?.let { q ->
                speaker.speak(q.word.english, slow = false, tag = "quiz_word")
            }
        }
    }

    fun exitQuiz() {
        speaker.stop()
        _quizSession.value = null
    }

    fun openSettingsSheet() {
        _showSettingsSheet.value = true
    }

    fun dismissSettingsSheet() {
        _showSettingsSheet.value = false
    }

    fun setFontScale(option: FontScaleOption) {
        viewModelScope.launch {
            repository.setFontScale(option)
        }
    }

    fun setAccent(option: AccentOption) {
        speaker.setAccent(option)
        viewModelScope.launch {
            repository.setAccent(option)
        }
    }

    override fun onCleared() {
        super.onCleared()
        speaker.shutdown()
    }
}
