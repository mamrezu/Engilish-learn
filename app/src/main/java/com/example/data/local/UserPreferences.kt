package com.example.data.local

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.data.model.AccentOption
import com.example.data.model.FontScaleOption
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "asan_zaban_prefs")

data class UserPrefsState(
    val fontScale: FontScaleOption = FontScaleOption.LARGE,
    val accent: AccentOption = AccentOption.US,
    val lastTopicId: String = "greetings",
    val lastWordId: Int = 1
)

class UserPreferences(private val context: Context) {
    private object Keys {
        val FONT_SCALE = stringPreferencesKey("font_scale")
        val ACCENT = stringPreferencesKey("accent")
        val LAST_TOPIC_ID = stringPreferencesKey("last_topic_id")
        val LAST_WORD_ID = intPreferencesKey("last_word_id")
    }

    val prefsFlow: Flow<UserPrefsState> = context.dataStore.data.map { prefs ->
        UserPrefsState(
            fontScale = FontScaleOption.fromKey(prefs[Keys.FONT_SCALE]),
            accent = AccentOption.fromKey(prefs[Keys.ACCENT]),
            lastTopicId = prefs[Keys.LAST_TOPIC_ID] ?: "greetings",
            lastWordId = prefs[Keys.LAST_WORD_ID] ?: 1
        )
    }

    suspend fun setFontScale(option: FontScaleOption) {
        context.dataStore.edit { it[Keys.FONT_SCALE] = option.name }
    }

    suspend fun setAccent(option: AccentOption) {
        context.dataStore.edit { it[Keys.ACCENT] = option.name }
    }

    suspend fun setLastPosition(topicId: String, wordId: Int) {
        context.dataStore.edit {
            it[Keys.LAST_TOPIC_ID] = topicId
            it[Keys.LAST_WORD_ID] = wordId
        }
    }
}
