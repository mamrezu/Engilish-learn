package com.example.data.local

import com.example.data.model.TopicInfo
import com.example.data.model.WordEntity

object SeedVocabulary {

    val topics: List<TopicInfo> = listOf(
        TopicInfo(
            id = "greetings",
            titleFa = "سلام و احوالپرسی",
            titleEn = "Greetings & Polite Phrases",
            descriptionFa = "جمله‌های ضروری شروع گفتگو",
            iconKey = "greetings",
            accentIndex = 0
        ),
        TopicInfo(
            id = "family",
            titleFa = "خانواده و خانه",
            titleEn = "Family & Home",
            descriptionFa = "کلمات مهم درباره خانواده و منزل",
            iconKey = "family",
            accentIndex = 1
        ),
        TopicInfo(
            id = "food",
            titleFa = "غذا و نوشیدنی",
            titleEn = "Food & Drink",
            descriptionFa = "نام خوراکی‌ها و سفارش غذا",
            iconKey = "food",
            accentIndex = 2
        ),
        TopicInfo(
            id = "shopping",
            titleFa = "خرید و قیمت",
            titleEn = "Shopping & Money",
            descriptionFa = "پرسیدن قیمت و خرید روزمره",
            iconKey = "shopping",
            accentIndex = 3
        ),
        TopicInfo(
            id = "health",
            titleFa = "سلامتی و پزشک",
            titleEn = "Health & Doctor",
            descriptionFa = "گفتن حال خود به پزشک و داروخانه",
            iconKey = "health",
            accentIndex = 4
        ),
        TopicInfo(
            id = "directions",
            titleFa = "مسیر و سفر",
            titleEn = "Directions & Travel",
            descriptionFa = "پیدا کردن آدرس و رفت‌وآمد",
            iconKey = "directions",
            accentIndex = 5
        ),
        TopicInfo(
            id = "time",
            titleFa = "زمان و روزها",
            titleEn = "Time & Days",
            descriptionFa = "ساعت، امروز، فردا و قرارها",
            iconKey = "time",
            accentIndex = 6
        )
    )

    val words: List<WordEntity> = listOf(
        // --- GREETINGS (12) ---
        WordEntity(1, "greetings", "Hello", "heh-LOH", "هِلو", "سلام", "Hello, how are you today?", "سلام، امروز حالتان چطور است؟", orderIndex = 1),
        WordEntity(2, "greetings", "Good morning", "gud MOR-ning", "گود مورنینگ", "صبح بخیر", "Good morning! Did you sleep well?", "صبح بخیر! خوب خوابیدید؟", orderIndex = 2),
        WordEntity(3, "greetings", "Good afternoon", "gud af-ter-NOON", "گود افترنون", "عصر بخیر", "Good afternoon, nice to see you.", "عصر بخیر، از دیدنتان خوشحالم.", orderIndex = 3),
        WordEntity(4, "greetings", "Good evening", "gud EEV-ning", "گود ایونینگ", "شب بخیر / عصر بخیر", "Good evening, welcome to our home.", "عصر بخیر، به خانه ما خوش آمدید.", orderIndex = 4),
        WordEntity(5, "greetings", "Good night", "gud NYT", "گود نایت", "شب بخیر (موقع خواب)", "Good night, sleep well.", "شب بخیر، خوب بخوابید.", orderIndex = 5),
        WordEntity(6, "greetings", "How are you?", "how ahr YOO", "هاو آر یو؟", "حال شما چطور است؟", "Hello my friend, how are you?", "سلام دوست من، حالتان چطور است؟", orderIndex = 6),
        WordEntity(7, "greetings", "I am fine, thank you", "ey am FYN, thank yoo", "آی اِم فاین، تِنک یو", "من خوبم، متشکرم", "I am fine, thank you. And you?", "من خوبم، متشکرم. شما چطور؟", orderIndex = 7),
        WordEntity(8, "greetings", "Please", "PLEEZ", "پلیز", "لطفاً", "A cup of tea, please.", "یک فنجان چای، لطفاً.", orderIndex = 8),
        WordEntity(9, "greetings", "Thank you very much", "THANK yoo VEHR-ee much", "تِنک یو وِری ماچ", "خیلی ممنونم", "Thank you very much for your help.", "از کمکتان خیلی ممنونم.", orderIndex = 9),
        WordEntity(10, "greetings", "Excuse me", "ik-SKYOOZ mee", "اِکسکیوز می", "ببخشید (برای جلب توجه یا عبور)", "Excuse me, can you help me?", "ببخشید، می‌توانید به من کمک کنید؟", orderIndex = 10),
        WordEntity(11, "greetings", "I am sorry", "ey am SOR-ee", "آی اِم ساری", "معذرت می‌خواهم", "I am sorry, I am late.", "معذرت می‌خواهم، دیر رسیدم.", orderIndex = 11),
        WordEntity(12, "greetings", "Goodbye", "gud-BY", "گود بای", "خداحافظ", "Goodbye! See you soon.", "خداحافظ! به‌زودی می‌بینمت.", orderIndex = 12),

        // --- FAMILY & HOME (12) ---
        WordEntity(13, "family", "Family", "FAM-uh-lee", "فَمِلی", "خانواده", "I love my family very much.", "من خانواده‌ام را خیلی دوست دارم.", orderIndex = 1),
        WordEntity(14, "family", "Father", "FAH-ther", "فادِر", "پدر", "My father is very kind.", "پدر من خیلی مهربان است.", orderIndex = 2),
        WordEntity(15, "family", "Mother", "MUTH-er", "مادِر", "مادر", "My mother cooks delicious food.", "مادرم غذای خوشمزه می‌پزد.", orderIndex = 3),
        WordEntity(16, "family", "Son", "SUN", "سان", "پسر (فرزند)", "My son lives in another city.", "پسرم در شهر دیگری زندگی می‌کند.", orderIndex = 4),
        WordEntity(17, "family", "Daughter", "DAW-ter", "داتِر", "دختر (فرزند)", "My daughter called me today.", "دخترم امروز به من زنگ زد.", orderIndex = 5),
        WordEntity(18, "family", "Wife", "WYF", "وایف", "همسر (خانم)", "My wife and I went for a walk.", "من و همسرم به پیاده‌روی رفتیم.", orderIndex = 6),
        WordEntity(19, "family", "House", "HOWS", "هاوس", "خانه / منزل", "This is a quiet and warm house.", "این یک خانه آرام و گرم است.", orderIndex = 7),
        WordEntity(20, "family", "Kitchen", "KICH-in", "کیچِن", "آشپزخانه", "The tea is in the kitchen.", "چای در آشپزخانه است.", orderIndex = 8),
        WordEntity(21, "family", "Room", "ROOM", "روم", "اتاق", "Please open the window in this room.", "لطفاً پنجره این اتاق را باز کنید.", orderIndex = 9),
        WordEntity(22, "family", "Phone", "FOHN", "فون", "تلفن / موبایل", "My phone battery is low.", "باتری گوشی من کم است.", orderIndex = 10),
        WordEntity(23, "family", "Key", "KEE", "کی", "کلید", "Where is the front door key?", "کلید درِ ورودی کجاست؟", orderIndex = 11),
        WordEntity(24, "family", "Glasses", "GLAS-iz", "گلسِز", "عینک", "I need my reading glasses.", "به عینک مطالعه‌ام نیاز دارم.", orderIndex = 12),

        // --- FOOD & DRINK (12) ---
        WordEntity(25, "food", "Water", "WAW-ter", "واتِر", "آب", "Could I have a glass of water?", "می‌توانم یک لیوان آب داشته باشم؟", orderIndex = 1),
        WordEntity(26, "food", "Tea", "TEE", "تی", "چای", "I like hot tea in the morning.", "من صبح‌ها چای داغ دوست دارم.", orderIndex = 2),
        WordEntity(27, "food", "Coffee", "KAW-fee", "کافی", "قهوه", "One coffee with milk, please.", "یک قهوه با شیر، لطفاً.", orderIndex = 3),
        WordEntity(28, "food", "Bread", "BRED", "برِد", "نان", "We bought fresh bread today.", "ما امروز نان تازه خریدیم.", orderIndex = 4),
        WordEntity(29, "food", "Rice", "RYS", "رایس", "برنج", "Rice and kebab is delicious.", "برنج و کباب خوشمزه است.", orderIndex = 5),
        WordEntity(30, "food", "Fruit", "FROOT", "فروت", "میوه", "Eat fresh fruit every day.", "هر روز میوه تازه بخورید.", orderIndex = 6),
        WordEntity(31, "food", "Milk", "MILK", "میلک", "شیر", "Please buy a bottle of milk.", "لطفاً یک بطری شیر بخرید.", orderIndex = 7),
        WordEntity(32, "food", "Breakfast", "BREK-fust", "برِکفِست", "صبحانه", "Breakfast is ready on the table.", "صبحانه روی میز آماده است.", orderIndex = 8),
        WordEntity(33, "food", "Lunch", "LUNCH", "لانچ", "ناهار", "What would you like for lunch?", "برای ناهار چه میل دارید؟", orderIndex = 9),
        WordEntity(34, "food", "Dinner", "DIN-er", "دینِر", "شام", "We have dinner at seven o'clock.", "ما ساعت هفت شام می‌خوریم.", orderIndex = 10),
        WordEntity(35, "food", "Delicious", "dih-LISH-us", "دیلیشِس", "خوشمزه", "This soup is very delicious.", "این سوپ خیلی خوشمزه است.", orderIndex = 11),
        WordEntity(36, "food", "The bill, please", "the BIL, pleez", "دِ بیل، پلیز", "صورتحساب را بیاورید لطفاً", "Excuse me, the bill, please.", "ببخشید، صورتحساب لطفاً.", orderIndex = 12),

        // --- SHOPPING & MONEY (10) ---
        WordEntity(37, "shopping", "How much is this?", "how MUCH iz this", "هاو ماچ ایز دیس؟", "قیمت این چقدر است؟", "Excuse me, how much is this shirt?", "ببخشید، قیمت این پیراهن چقدر است؟", orderIndex = 1),
        WordEntity(38, "shopping", "Price", "PRYS", "پرایس", "قیمت", "This store has a good price.", "این فروشگاه قیمت خوبی دارد.", orderIndex = 2),
        WordEntity(39, "shopping", "Money", "MUN-ee", "مانی", "پول", "I need to take some money.", "باید کمی پول بردارم.", orderIndex = 3),
        WordEntity(40, "shopping", "Card", "KAHRD", "کارد", "کارت بانکی", "Can I pay by card?", "می‌توانم با کارت پرداخت کنم؟", orderIndex = 4),
        WordEntity(41, "shopping", "Cash", "KASH", "کَش", "پول نقد", "Do you accept cash?", "آیا پول نقد قبول می‌کنید؟", orderIndex = 5),
        WordEntity(42, "shopping", "Cheap", "CHEEP", "چیپ", "ارزان", "The apples are cheap today.", "سیب‌ها امروز ارزان هستند.", orderIndex = 6),
        WordEntity(43, "shopping", "Expensive", "ik-SPEN-siv", "اِکسپِنسِو", "گران", "This bag is too expensive.", "این کیف خیلی گران است.", orderIndex = 7),
        WordEntity(44, "shopping", "Open", "OH-pun", "اوپِن", "باز است", "Is the pharmacy open now?", "آیا داروخانه الان باز است؟", orderIndex = 8),
        WordEntity(45, "shopping", "Closed", "KLOHZD", "کلوزد", "بسته است", "The bank is closed on Sunday.", "بانک روز یکشنبه بسته است.", orderIndex = 9),
        WordEntity(46, "shopping", "Receipt", "rih-SEET", "ریسیت", "رسید / فیش خرید", "May I have the receipt, please?", "می‌توانم رسید را داشته باشم؟", orderIndex = 10),

        // --- HEALTH & DOCTOR (10) ---
        WordEntity(47, "health", "Doctor", "DOK-ter", "داکتِر", "دکتر / پزشک", "I need to see a doctor.", "باید به پزشک مراجعه کنم.", orderIndex = 1),
        WordEntity(48, "health", "Pharmacy", "FAR-muh-see", "فارمِسی", "داروخانه", "Where is the nearest pharmacy?", "نزدیک‌ترین داروخانه کجاست؟", orderIndex = 2),
        WordEntity(49, "health", "Medicine", "MED-ih-sin", "مِدِسین", "دارو", "Take this medicine after lunch.", "این دارو را بعد از ناهار بخورید.", orderIndex = 3),
        WordEntity(50, "health", "I feel sick", "ey feel SIK", "آی فیل سیک", "حالم خوب نیست", "Please help, I feel sick.", "لطفاً کمک کنید، حالم خوب نیست.", orderIndex = 4),
        WordEntity(51, "health", "Pain", "PAYN", "پِین", "درد", "I have pain in my back.", "در کمرم درد دارم.", orderIndex = 5),
        WordEntity(52, "health", "Headache", "HED-ayk", "هِدِیک", "سردرد", "I have a bad headache.", "سردرد بدی دارم.", orderIndex = 6),
        WordEntity(53, "health", "Blood pressure", "BLUD presh-er", "بلاد پرِشِر", "فشار خون", "The nurse checked my blood pressure.", "پرستار فشار خون مرا گرفت.", orderIndex = 7),
        WordEntity(54, "health", "Hospital", "HOS-pih-tul", "هاسپیتِل", "بیمارستان", "Take me to the hospital.", "مرا به بیمارستان ببرید.", orderIndex = 8),
        WordEntity(55, "health", "Rest", "REST", "رِست", "استراحت", "You need some rest today.", "شما امروز نیاز به استراحت دارید.", orderIndex = 9),
        WordEntity(56, "health", "Better", "BET-er", "بِتِر", "بهتر", "I feel much better now.", "الان خیلی بهتر احساس می‌کنم.", orderIndex = 10),

        // --- DIRECTIONS & TRAVEL (10) ---
        WordEntity(57, "directions", "Where is...?", "WAIR iz", "وِر ایز...؟", "... کجاست؟", "Where is the bus stop?", "ایستگاه اتوبوس کجاست؟", orderIndex = 1),
        WordEntity(58, "directions", "Left", "LEFT", "لِفت", "چپ", "Turn left at the corner.", "سرِ پیچ به چپ بپیچید.", orderIndex = 2),
        WordEntity(59, "directions", "Right", "RYT", "رایت", "راست", "The market is on your right.", "بازار در سمت راست شماست.", orderIndex = 3),
        WordEntity(60, "directions", "Straight ahead", "STRAYT uh-hed", "اِسترِیت اَهِد", "مستقیم بروید", "Walk straight ahead for two minutes.", "دو دقیقه مستقیم راه بروید.", orderIndex = 4),
        WordEntity(61, "directions", "Near", "NEER", "نیر", "نزدیک", "The park is near our house.", "پارک نزدیک خانه ماست.", orderIndex = 5),
        WordEntity(62, "directions", "Far", "FAHR", "فار", "دور", "Is the airport far from here?", "آیا فرودگاه از اینجا دور است؟", orderIndex = 6),
        WordEntity(63, "directions", "Bus stop", "BUS stop", "باس اِستاپ", "ایستگاه اتوبوس", "I am waiting at the bus stop.", "من در ایستگاه اتوبوس منتظرم.", orderIndex = 7),
        WordEntity(64, "directions", "Airport", "AIR-port", "اِرپورت", "فرودگاه", "We are going to the airport.", "ما داریم به فرودگاه می‌رویم.", orderIndex = 8),
        WordEntity(65, "directions", "Taxi", "TAK-see", "تَکسی", "تاکسی", "Please call a taxi for me.", "لطفاً یک تاکسی برایم خبر کنید.", orderIndex = 9),
        WordEntity(66, "directions", "Bathroom", "BATH-room", "بَث‌روم", "سرویس بهداشتی", "Excuse me, where is the bathroom?", "ببخشید، سرویس بهداشتی کجاست؟", orderIndex = 10),

        // --- TIME & DAYS (10) ---
        WordEntity(67, "time", "Today", "tuh-DAY", "تودِی", "امروز", "The weather is sunny today.", "هوا امروز آفتابی است.", orderIndex = 1),
        WordEntity(68, "time", "Tomorrow", "tuh-MOR-oh", "تومارو", "فردا", "We will meet tomorrow morning.", "فردا صبح همدیگر را می‌بینیم.", orderIndex = 2),
        WordEntity(69, "time", "Yesterday", "YES-ter-day", "یِستِردِی", "دیروز", "Yesterday I visited my friend.", "دیروز به دیدن دوستم رفتم.", orderIndex = 3),
        WordEntity(70, "time", "Now", "NOW", "ناو", "الان / اکنون", "Let us go home now.", "بیایید الان به خانه برویم.", orderIndex = 4),
        WordEntity(71, "time", "Later", "LAY-ter", "لِیتِر", "بعداً", "I will call you later.", "بعداً به شما زنگ می‌زنم.", orderIndex = 5),
        WordEntity(72, "time", "Morning", "MOR-ning", "مورنینگ", "صبح", "I walk every morning.", "من هر صبح پیاده‌روی می‌کنم.", orderIndex = 6),
        WordEntity(73, "time", "Night", "NYT", "نایت", "شب", "The stars are bright at night.", "شب‌ها ستاره‌ها درخشان هستند.", orderIndex = 7),
        WordEntity(74, "time", "What time is it?", "wut TYM iz it", "وات تایم ایز ایت؟", "ساعت چند است؟", "Excuse me, what time is it?", "ببخشید، ساعت چند است؟", orderIndex = 8),
        WordEntity(75, "time", "Wait a moment", "WAYT uh MOH-munt", "وِیت اِ مومِنت", "یک لحظه صبر کنید", "Please wait a moment.", "لطفاً یک لحظه صبر کنید.", orderIndex = 9),
        WordEntity(76, "time", "Every day", "EV-ree day", "اِوری دِی", "هر روز", "Practice a little every day.", "هر روز کمی تمرین کنید.", orderIndex = 10)
    )
}
