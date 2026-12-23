package com.example.data.repository

import com.example.data.local.SeedVocabulary
import com.example.data.local.UserPreferences
import com.example.data.local.UserPrefsState
import com.example.data.local.WordDao
import com.example.data.model.AccentOption
import com.example.data.model.FontScaleOption
import com.example.data.model.TopicInfo
import com.example.data.model.WordEntity
import kotlinx.coroutines.flow.Flow

class LearningRepository(
    private val wordDao: WordDao,
    private val preferences: UserPreferences
) {
    val topics: List<TopicInfo> = SeedVocabulary.topics

    val allWordsFlow: Flow<List<WordEntity>> = wordDao.observeAllWords()

    val prefsFlow: Flow<UserPrefsState> = preferences.prefsFlow

    suspend fun ensureSeeded() {
        if (wordDao.countWords() < SeedVocabulary.words.size) {
            wordDao.insertAll(SeedVocabulary.words)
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
