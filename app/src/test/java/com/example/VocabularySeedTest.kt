package com.example

import android.content.Context
import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import com.example.data.local.AppDatabase
import com.example.data.local.SeedVocabulary
import com.example.data.local.UserPreferences
import com.example.data.model.WordEntity
import com.example.data.repository.LearningRepository
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class VocabularySeedTest {

    @Test
    fun freshInstallLoads400WordsAcross12Topics() = runTest {
        val context = ApplicationProvider.getApplicationContext<Context>()
        val db = Room.inMemoryDatabaseBuilder(context, AppDatabase::class.java)
            .allowMainThreadQueries()
            .build()
        try {
            val repo = LearningRepository(context, db.wordDao(), UserPreferences(context))
            repo.ensureSeeded()
            val words = repo.allWordsFlow.first()
            assertEquals(400, words.size)
            assertEquals(12, repo.topics.size)
            assertEquals(30, words.count { it.topicId == "greetings" })
            assertEquals(32, words.count { it.topicId == "family" })
            assertEquals(36, words.count { it.topicId == "home" })
            assertEquals(40, words.count { it.topicId == "food" })
            assertEquals(34, words.count { it.topicId == "shopping" })
            assertEquals(36, words.count { it.topicId == "health" })
            assertEquals(36, words.count { it.topicId == "directions" })
            assertEquals(34, words.count { it.topicId == "time" })
            assertEquals(32, words.count { it.topicId == "numbers" })
            assertEquals(24, words.count { it.topicId == "emergencies" })
            assertEquals(38, words.count { it.topicId == "actions" })
            assertEquals(28, words.count { it.topicId == "descriptions" })
        } finally {
            db.close()
        }
    }

    @Test
    fun upgradeFrom76WordsExpandsTo400AndPreservesProgress() = runTest {
        val context = ApplicationProvider.getApplicationContext<Context>()
        val db = Room.inMemoryDatabaseBuilder(context, AppDatabase::class.java)
            .allowMainThreadQueries()
            .build()
        try {
            val oldWords = (1..76).map { id ->
                WordEntity(
                    id = id,
                    topicId = if (id in 13..24) "family" else "greetings",
                    english = "OldWord$id",
                    simplePhonetic = "old",
                    persianPhonetic = "قدیم",
                    persianMeaning = "معنی قدیم",
                    exampleEnglish = "Old example.",
                    examplePersian = "مثال قدیم.",
                    isLearned = (id == 1 || id == 19),
                    isFavorite = (id == 19),
                    orderIndex = id
                )
            }
            db.wordDao().insertAll(oldWords)
            assertEquals(76, db.wordDao().countWords())

            val repo = LearningRepository(context, db.wordDao(), UserPreferences(context))
            repo.ensureSeeded()

            val words = repo.allWordsFlow.first()
            assertEquals(400, words.size)

            val house = words.first { it.id == 19 }
            assertEquals("home", house.topicId)
            assertEquals("House", house.english)
            assertTrue("Expected id 19 learned state preserved", house.isLearned)
            assertTrue("Expected id 19 favorite state preserved", house.isFavorite)

            val hello = words.first { it.id == 1 }
            assertTrue("Expected id 1 learned state preserved", hello.isLearned)
        } finally {
            db.close()
        }
    }
}
