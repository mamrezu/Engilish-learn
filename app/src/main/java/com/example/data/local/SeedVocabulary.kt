package com.example.data.local

import android.content.Context
import com.example.data.model.TopicInfo
import com.example.data.model.WordEntity
import org.json.JSONArray

object SeedVocabulary {

    const val ASSET_FILE_NAME = "vocabulary_400.json"

    val topics: List<TopicInfo> = listOf(
        TopicInfo(
            id = "greetings",
            titleFa = "سلام و احوالپرسی",
            titleEn = "Greetings & Polite Phrases",
            descriptionFa = "جمله‌های ضروری شروع گفتگو و ادب",
            iconKey = "greetings",
            accentIndex = 0
        ),
        TopicInfo(
            id = "family",
            titleFa = "خانواده و افراد",
            titleEn = "Family & People",
            descriptionFa = "کلمات مهم درباره خانواده و اطرافیان",
            iconKey = "family",
            accentIndex = 1
        ),
        TopicInfo(
            id = "home",
            titleFa = "خانه و وسایل",
            titleEn = "Home & Daily Objects",
            descriptionFa = "وسایل پرکاربرد داخل منزل",
            iconKey = "home",
            accentIndex = 2
        ),
        TopicInfo(
            id = "food",
            titleFa = "غذا و نوشیدنی",
            titleEn = "Food & Drink",
            descriptionFa = "نام خوراکی‌ها، میوه و سفارش غذا",
            iconKey = "food",
            accentIndex = 3
        ),
        TopicInfo(
            id = "shopping",
            titleFa = "خرید و پول",
            titleEn = "Shopping & Money",
            descriptionFa = "پرسیدن قیمت، خرید و پرداخت",
            iconKey = "shopping",
            accentIndex = 4
        ),
        TopicInfo(
            id = "health",
            titleFa = "سلامتی و پزشک",
            titleEn = "Health & Body",
            descriptionFa = "اعضای بدن، داروخانه و حال خود",
            iconKey = "health",
            accentIndex = 5
        ),
        TopicInfo(
            id = "directions",
            titleFa = "مسیر و سفر",
            titleEn = "Directions & Travel",
            descriptionFa = "پیدا کردن آدرس و رفت‌وآمد",
            iconKey = "directions",
            accentIndex = 6
        ),
        TopicInfo(
            id = "time",
            titleFa = "زمان، روزها و هوا",
            titleEn = "Time, Days & Weather",
            descriptionFa = "ساعت، روزهای هفته، فصل و آب‌وهوا",
            iconKey = "time",
            accentIndex = 0
        ),
        TopicInfo(
            id = "numbers",
            titleFa = "اعداد و مقدار",
            titleEn = "Numbers & Quantities",
            descriptionFa = "شمردن، قیمت‌ها و اندازه‌ها",
            iconKey = "numbers",
            accentIndex = 1
        ),
        TopicInfo(
            id = "emergencies",
            titleFa = "مواقع ضروری",
            titleEn = "Emergencies & Help",
            descriptionFa = "جمله‌های مهم برای درخواست کمک",
            iconKey = "emergencies",
            accentIndex = 2
        ),
        TopicInfo(
            id = "actions",
            titleFa = "کارهای روزمره",
            titleEn = "Everyday Verbs",
            descriptionFa = "فعل‌های ساده و پرکاربرد روزانه",
            iconKey = "actions",
            accentIndex = 3
        ),
        TopicInfo(
            id = "descriptions",
            titleFa = "صفت‌ها و حالت‌ها",
            titleEn = "Useful Descriptions",
            descriptionFa = "کلمات توصیف اندازه، حالت و کیفیت",
            iconKey = "descriptions",
            accentIndex = 4
        )
    )

    fun loadWordsFromAssets(context: Context): List<WordEntity> {
        val jsonText = context.assets.open(ASSET_FILE_NAME).bufferedReader(Charsets.UTF_8).use {
            it.readText()
        }
        val array = JSONArray(jsonText)
        val result = ArrayList<WordEntity>(array.length())
        for (i in 0 until array.length()) {
            val obj = array.getJSONObject(i)
            result.add(
                WordEntity(
                    id = obj.getInt("id"),
                    topicId = obj.getString("topicId"),
                    english = obj.getString("english"),
                    simplePhonetic = obj.getString("simplePhonetic"),
                    persianPhonetic = obj.getString("persianPhonetic"),
                    persianMeaning = obj.getString("persianMeaning"),
                    exampleEnglish = obj.getString("exampleEnglish"),
                    examplePersian = obj.getString("examplePersian"),
                    orderIndex = obj.getInt("orderIndex")
                )
            )
        }
        return result
    }
}
