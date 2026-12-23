package com.example.data.repository

import android.content.Context
import com.example.data.local.SeedVocabulary
import com.example.data.local.UserPreferences
import com.example.data.local.UserPrefsState
import com.example.data.local.WordDao
import com.example.data.model.AccentOption
import com.example.data.model.FontScaleOption
import com.example.data.model.TopicInfo
import com.example.data.model.WordEntity
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.withContext

class LearningRepository(
    private val context: Context,
    private val wordDao: WordDao,
    private val preferences: UserPreferences
) {
    val topics: List<TopicInfo> = SeedVocabulary.topics

    val allWordsFlow: Flow<List<WordEntity>> = wordDao.observeAllWords()

    val prefsFlow: Flow<UserPrefsState> = preferences.prefsFlow

    suspend fun ensureSeeded() = withContext(Dispatchers.IO) {
        val bundledWords = SeedVocabulary.loadWordsFromAssets(context)
        val existingCount = wordDao.countWords()
        if (existingCount < bundledWords.size) {
            wordDao.insertAll(bundledWords)
            // Keep existing IDs' learned/favorite flags while updating topic assignment (e.g. home items 19..24)
            if (existingCount > 0) {
                bundledWords.filter { it.id <= 76 }.forEach { w ->
                    wordDao.refreshWordContentKeepingProgress(
                        id = w.id,
                        topicId = w.topicId,
                        english = w.english,
                        simplePhonetic = w.simplePhonetic,
                        persianPhonetic = w.persianPhonetic,
                        persianMeaning = w.persianMeaning,
                        exampleEnglish = w.exampleEnglish,
                        examplePersian = w.examplePersian,
                        orderIndex = w.orderIndex
                    )
                }
            }
        }
    }

    suspend fun setWordLearned(wordId: Int, learned: Boolean) {
        wordDao.updateLearned(wordId, learned)
    }

    suspend fun setWordFavorite(wordId: Int, favorite: Boolean) {
        wordDao.updateFavorite(wordId, favorite)
    }

    suspend fun setFontScale(option: FontScaleOption) {
        preferences.setFontScale(option)
    }

    suspend fun setAccent(option: AccentOption) {
        preferences.setAccent(option)
    }

    suspend fun saveLastPosition(topicId: String, wordId: Int) {
        preferences.setLastPosition(topicId, wordId)
    }
}
