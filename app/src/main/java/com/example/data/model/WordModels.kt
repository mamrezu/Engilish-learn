package com.example.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "words")
data class WordEntity(
    @PrimaryKey val id: Int,
    val topicId: String,
    val english: String,
    val simplePhonetic: String,
    val persianPhonetic: String,
    val persianMeaning: String,
    val exampleEnglish: String,
    val examplePersian: String,
    val isLearned: Boolean = false,
    val isFavorite: Boolean = false,
    val orderIndex: Int = 0
)

data class TopicInfo(
    val id: String,
    val titleFa: String,
    val titleEn: String,
    val descriptionFa: String,
    val iconKey: String,
    val accentIndex: Int
)

data class TopicWithProgress(
    val topic: TopicInfo,
    val totalCount: Int,
    val learnedCount: Int
)

enum class FontScaleOption(val labelResName: String, val multiplier: Float, val faLabel: String) {
    NORMAL("normal", 1.0f, "معمولی"),
    LARGE("large", 1.15f, "بزرگ"),
    EXTRA_LARGE("extra_large", 1.30f, "خیلی بزرگ");

    companion object {
        fun fromKey(key: String?): FontScaleOption =
            entries.firstOrNull { it.name == key } ?: LARGE
    }
}

enum class AccentOption(val code: String, val faLabel: String) {
    US("en-US", "آمریکایی"),
    UK("en-GB", "بریتانیایی");

    companion object {
        fun fromKey(key: String?): AccentOption =
            entries.firstOrNull { it.name == key } ?: US
    }
}

enum class WordFilter {
    SAVED,
    LEARNED,
    ALL
}

enum class QuizMode {
    MEANING,
    LISTENING
}

data class QuizQuestion(
    val word: WordEntity,
    val options: List<WordEntity>
)

data class QuizSessionState(
    val mode: QuizMode,
    val questions: List<QuizQuestion>,
    val currentIndex: Int = 0,
    val selectedOptionId: Int? = null,
    val correctCount: Int = 0,
    val isFinished: Boolean = false
) {
    val currentQuestion: QuizQuestion?
        get() = questions.getOrNull(currentIndex)
    val isAnswered: Boolean
        get() = selectedOptionId != null
}

enum class TtsStatus {
    INITIALIZING,
    READY,
    UNAVAILABLE
}

enum class AppTab {
    LESSONS,
    PRACTICE,
    MY_WORDS
}
