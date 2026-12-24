package com.example.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Transaction
import com.example.data.model.WordEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface WordDao {
    @Query("SELECT * FROM words ORDER BY topicId ASC, orderIndex ASC")
    fun observeAllWords(): Flow<List<WordEntity>>

    @Query("SELECT * FROM words WHERE topicId = :topicId ORDER BY orderIndex ASC")
    fun observeWordsByTopic(topicId: String): Flow<List<WordEntity>>

    @Query("SELECT COUNT(*) FROM words")
    suspend fun countWords(): Int

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertAll(words: List<WordEntity>)

    @Query(
        "UPDATE words SET topicId = :topicId, english = :english, simplePhonetic = :simplePhonetic, " +
            "persianPhonetic = :persianPhonetic, persianMeaning = :persianMeaning, " +
            "exampleEnglish = :exampleEnglish, examplePersian = :examplePersian, orderIndex = :orderIndex " +
            "WHERE id = :id"
    )
    suspend fun refreshWordContentKeepingProgress(
        id: Int,
        topicId: String,
        english: String,
        simplePhonetic: String,
        persianPhonetic: String,
        persianMeaning: String,
        exampleEnglish: String,
        examplePersian: String,
        orderIndex: Int
    )

    @Transaction
    suspend fun seedOrUpgrade(bundledWords: List<WordEntity>) {
        val existingCount = countWords()
        if (existingCount < bundledWords.size) {
            insertAll(bundledWords)
            if (existingCount > 0) {
                bundledWords.filter { it.id <= 76 }.forEach { w ->
                    refreshWordContentKeepingProgress(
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

    @Query("UPDATE words SET isLearned = :isLearned WHERE id = :wordId")
    suspend fun updateLearned(wordId: Int, isLearned: Boolean)

    @Query("UPDATE words SET isFavorite = :isFavorite WHERE id = :wordId")
    suspend fun updateFavorite(wordId: Int, isFavorite: Boolean)
}
