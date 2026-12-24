package com.example.data

import com.example.domain.model.DuaItem
import com.example.domain.model.GlossaryTerm
import com.example.domain.model.PurificationGuide
import com.example.domain.model.PurificationStep
import com.example.domain.model.TasbeehPreset

/**
 * Offline library for:
 * - Wuzu, Ghusl, Tayammum (Hanafi method)
 * - Ayat-ul-Kursi, Four Quls, Masnoon & Daily Duas
 * - Tasbeeh Presets
 * - Islamic Glossary
 */
object PurificationAndDuasData {

    val purificationGuides: List<PurificationGuide> = listOf(
        PurificationGuide(
            id = "wuzu",
            title = "Complete Wuzu (Ablution)",
            urduTitle = "وضو کا مکمل طریقہ",
            summary = "4 Fard • 13+ Key Sunnah acts • Hanafi method",
            fardItems = listOf(
                "Washing the entire face once (hairline to below chin, earlobe to earlobe).",
                "Washing both arms completely including the elbows once.",
                "Wiping (Masah) one-quarter of the head once with wet hands.",
                "Washing both feet completely including the ankles once."
            ),
            sunnahSteps = listOf(
                PurificationStep(1, "Niyyat & Bismillah", "نیت اور بسم اللہ", "Make intention for purity and say 'Bismillahir-Rahmanir-Raheem'."),
                PurificationStep(2, "Wash Both Hands", "دونوں ہاتھ دھونا", "Wash both hands up to the wrists 3 times, interlocking fingers."),
                PurificationStep(3, "Rinse the Mouth (Madmadah)", "کلی کرنا", "Gargle/rinse mouth thoroughly 3 times (use miswak if available; gentle if fasting)."),
                PurificationStep(4, "Cleanse the Nose (Istinshaq)", "ناک میں پانی ڈالنا", "Sniff water softly into nostrils and blow out with left hand 3 times."),
                PurificationStep(5, "Wash the Entire Face", "چہرہ دھونا", "Wash face thoroughly 3 times from forehead hairline to beneath chin and ear to ear. Comb thick beard lightly (Khilal).", isFard = true),
                PurificationStep(6, "Wash Both Arms to Elbows", "کہنیوں سمیت بازو دھونا", "Right arm 3 times, then left arm 3 times, ensuring elbows are thoroughly wet.", isFard = true),
                PurificationStep(7, "Masah of Head, Ears & Neck", "سر اور کانوں کا مسح", "Wet hands and wipe the entire head once (front to back & back to front), clean inner ears with index fingers and back with thumbs. (Light wiping of back of neck with backs of fingers is considered Mustahab in Hanafi texts.)", isFard = true),
                PurificationStep(8, "Wash Both Feet to Ankles", "ٹخنوں سمیت پاؤں دھونا", "Right foot 3 times, then left foot 3 times, passing little finger between toes (Khilal).", isFard = true),
                PurificationStep(9, "Dua after Wuzu", "وضو کے بعد کی دعا", "Recite Ash-hadu an la ilaha illallah... Allahummaj-'alni minat-tawwabeen waj-'alni minal-mutatahhireen.")
            ),
            nullifiers = listOf(
                "Passing urine, stool, or gas.",
                "Flowing blood or pus from any wound leaving its spot (Hanafi).",
                "Mouthful of vomit.",
                "Sleeping lying down or leaning heavily so that waking would cause collapse.",
                "Fainting, unconsciousness, or intoxication.",
                "Audible laughter (Qahqaha) during Namaz for an adult (Hanafi)."
            ),
            reference = "Surah Al-Ma'idah 5:6; Sahih al-Bukhari 159; Nur al-Idah"
        ),
        PurificationGuide(
            id = "ghusl",
            title = "Complete Ghusl (Ritual Bath)",
            urduTitle = "غسل کا مکمل طریقہ",
            summary = "3 Fard (Hanafi) • Removes major ritual impurity (Janabah, Haiz, Nifas)",
            fardItems = listOf(
                "Rinsing the entire mouth thoroughly once (including throat if not fasting).",
                "Putting water into the nostrils up to the soft bone once.",
                "Pouring water over the entire body so not even a hair-width stays dry."
            ),
            sunnahSteps = listOf(
                PurificationStep(1, "Niyyat & Bismillah", "نیت اور بسم اللہ", "Form intention to attain ritual purity (Taharah) from major impurity."),
                PurificationStep(2, "Wash Hands & Private Parts", "ہاتھ اور استنجا دھونا", "Wash both hands up to wrists, then cleanse any physical impurity from body."),
                PurificationStep(3, "Perform Complete Wuzu", "مکمل وضو کرنا", "Perform a standard Wuzu (if water pools at feet, delay washing feet until the end)."),
                PurificationStep(4, "Rinse Mouth & Nose Thoroughly", "کلی اور ناک کی صفائی", "Ensure water reaches every corner of the mouth and soft part of the nose.", isFard = true),
                PurificationStep(5, "Pour Water Over Head & Shoulders", "پہلے سر، پھر دائیں، پھر بائیں کندھے پر پانی", "Pour water 3 times over the head, then 3 times over the right shoulder, then 3 times over the left shoulder."),
                PurificationStep(6, "Rub Entire Body", "تمام بدن پر پانی پہنچانا", "Rub gently to confirm water reaches navel, behind ears, armpits, hair roots, skin folds, and toes.", isFard = true)
            ),
            nullifiers = listOf(
                "Events requiring Ghusl: Janabah (sexual emission/intercourse), end of menstruation (Haiz), and end of post-natal bleeding (Nifas).",
                "Sunnah Ghusl is recommended for Jumu'ah, Eid-ul-Fitr, Eid-ul-Adha, and entering Ihram."
            ),
            reference = "Surah Al-Ma'idah 5:6; Sahih al-Bukhari 248; Al-Hidayah"
        ),
        PurificationGuide(
            id = "tayammum",
            title = "Tayammum (Dry Purification)",
            urduTitle = "تیمم کا طریقہ",
            summary = "3 Fard (Hanafi) • Permitted when water is unavailable or harmful",
            fardItems = listOf(
                "Sincere intention (Niyyat) of purification for prayer (Fard in Tayammum!).",
                "Striking clean pure earth/dust/stone once and wiping the entire face.",
                "Striking clean pure earth/dust/stone a second time and wiping both arms including elbows."
            ),
            sunnahSteps = listOf(
                PurificationStep(1, "Say Bismillah & Make Niyyat", "نیت اور بسم اللہ", "Intend 'I perform Tayammum to attain purity and make prayer permissible.'", isFard = true),
                PurificationStep(2, "First Strike — Wipe Face", "پہلی ضرب اور چہرے کا مسح", "Place both open palms gently on clean dry earth/stone/unpainted clay, shake off excess dust, and wipe the entire face once.", isFard = true),
                PurificationStep(3, "Second Strike — Wipe Arms", "دوسری ضرب اور دونوں بازوؤں کا مسح", "Strike clean earth again, shake off excess, wipe left hand over right arm (including elbow) and right hand over left arm (including elbow) completely.", isFard = true)
            ),
            nullifiers = listOf(
                "Everything that breaks Wuzu (or requires Ghusl) breaks Tayammum.",
                "Finding sufficient usable water (when able to use it without medical harm)."
            ),
            reference = "Surah An-Nisa 4:43; Sahih al-Bukhari 338; Nur al-Idah"
        )
    )

    val duas: List<DuaItem> = listOf(
        DuaItem(
            id = "ayat_ul_kursi",
            category = "Quranic Protection",
            title = "Ayat-ul-Kursi (Verse of the Throne)",
            urduTitle = "آیۃ الکرسی",
            arabic = "اللَّهُ لَا إِلٰهَ إِلَّا هُوَ الْحَيُّ الْقَيُّومُ ۚ لَا تَأْخُذُهُ سِنَةٌ وَلَا نَوْمٌ ۚ لَّهُ مَا فِي السَّمَاوَاتِ وَمَا فِي الْأَرْضِ ۗ مَن ذَا الَّذِي يَشْفَعُ عِندَهُ إِلَّا بِإِذْنِهِ ۚ يَعْلَمُ مَا بَيْنَ أَيْدِيهِمْ وَمَا خَلْفَهُمْ ۖ وَلَا يُحِيطُونَ بِشَيْءٍ مِّنْ عِلْمِهِ إِلَّا بِمَا شَاءَ ۚ وَسِعَ كُرْسِيُّهُ السَّمَاوَاتِ وَالْأَرْضَ ۖ وَلَا يَئُودُهُ حِفْظُهُمَا ۚ وَهُوَ الْعَلِيُّ الْعَظِيمُ",
            romanUrdu = "Allahu la ilaha illa Huwal-Hayyul-Qayyum. La ta'khudhuhu sinatun wa la nawm. Lahu ma fis-samawati wa ma fil-ard. Man dhal-ladhi yashfa'u 'indahu illa bi-idhnih. Ya'lamu ma bayna aydeehim wa ma khalfahum, wa la yuheetuna bi-shay'in min 'ilmihi illa bima sha'. Wasi'a Kursiyyuhus-samawati wal-ard, wa la ya'uduhu hifzhuhuma, wa Huwal-'Aliyyul-'Azeem.",
            urdu = "اللہ، اس کے سوا کوئی معبود نہیں، وہ زندہ ہے، سب کا تھامنے والا ہے۔ نہ اسے اونگھ آتی ہے اور نہ نیند۔ اسی کا ہے جو کچھ آسمانوں میں اور زمین میں ہے۔ کون ہے جو اس کی اجازت کے بغیر اس کے ہاں سفارش کر سکے؟ وہ جانتا ہے جو ان کے آگے ہے اور جو ان کے پیچھے ہے، اور وہ اس کے علم میں سے کسی چیز کا احاطہ نہیں کر سکتے مگر جتنا وہ چاہے۔ اس کی کرسی آسمانوں اور زمین کو سمائے ہوئے ہے اور ان دونوں کی حفاظت اسے نہیں تھکاتی، اور وہ بلند و عظمت والا ہے۔",
            english = "Allah — there is no deity except Him, the Ever-Living, the Sustainer of all existence. Neither drowsiness overtakes Him nor sleep. To Him belongs whatever is in the heavens and whatever is on the earth. Who is it that can intercede with Him except by His permission? He knows what is before them and what will be after them, and they encompass not a thing of His knowledge except for what He wills. His Kursi extends over the heavens and the earth, and their preservation tires Him not. And He is the Most High, the Most Great.",
            benefitOrNote = "Recite after every obligatory prayer and before sleeping for Allah's protection.",
            reference = "Surah Al-Baqarah 2:255; Sahih al-Bukhari 2311"
        ),
        DuaItem(
            id = "qul_kafirun",
            category = "Four Quls",
            title = "Surah Al-Kafirun (109)",
            urduTitle = "سورۃ الکافرون",
            arabic = "بِسْمِ اللَّهِ الرَّحْمٰنِ الرَّحِيمِ\nقُلْ يَا أَيُّهَا الْكَافِرُونَ ﴿١﴾ لَا أَعْبُدُ مَا تَعْبُدُونَ ﴿٢﴾ وَلَا أَنتُمْ عَابِدُونَ مَا أَعْبُدُ ﴿٣﴾ وَلَا أَنَا عَابِدٌ مَّا عَبَدتُّمْ ﴿٤﴾ وَلَا أَنتُمْ عَابِدُونَ مَا أَعْبُدُ ﴿٥﴾ لَكُمْ دِينُكُمْ وَلِيَ دِينِ ﴿٦﴾",
            romanUrdu = "Qul ya ayyuhal-kafirun. La a'budu ma ta'budun. Wa la antum 'abiduna ma a'bud. Wa la ana 'abidun ma 'abadtum. Wa la antum 'abiduna ma a'bud. Lakum deenukum wa liya deen.",
            urdu = "کہہ دیجیے: اے کافرو! میں اس کی عبادت نہیں کرتا جس کی تم عبادت کرتے ہو۔ اور نہ تم اس کی عبادت کرنے والے ہو جس کی میں عبادت کرتا ہوں۔ اور نہ میں اس کی عبادت کرنے والا ہوں جس کی تم عبادت کرتے رہے ہو۔ اور نہ تم اس کی عبادت کرنے والے ہو جس کی میں عبادت کرتا ہوں۔ تمہارے لیے تمہارا دین ہے اور میرے لیے میرا دین۔",
            english = "Say: O disbelievers, I do not worship what you worship. Nor are you worshippers of what I worship. Nor will I be a worshipper of what you worship. Nor will you be worshippers of what I worship. For you is your religion, and for me is my religion.",
            benefitOrNote = "A clear declaration of pure monotheism; Sunnah to recite in Fajr Sunnah & before sleep.",
            reference = "Surah Al-Kafirun 109:1–6"
        ),
        DuaItem(
            id = "qul_ikhlas",
            category = "Four Quls",
            title = "Surah Al-Ikhlas (112)",
            urduTitle = "سورۃ الاخلاص",
            arabic = "بِسْمِ اللَّهِ الرَّحْمٰنِ الرَّحِيمِ\nقُلْ هُوَ اللَّهُ أَحَدٌ ﴿١﴾ اللَّهُ الصَّمَدُ ﴿٢﴾ لَمْ يَلِدْ وَلَمْ يُولَدْ ﴿٣﴾ وَلَمْ يَكُن لَّهُ كُفُوًا أَحَدٌ ﴿٤﴾",
            romanUrdu = "Qul huwallahu Ahad. Allahus-Samad. Lam yalid wa lam yoolad. Wa lam yakun lahu kufuwan ahad.",
            urdu = "کہہ دیجیے: وہ اللہ ایک ہے۔ اللہ بے نیاز ہے۔ نہ اس نے کسی کو جنا اور نہ وہ کسی سے جنا گیا۔ اور نہ کوئی اس کا ہمسر ہے۔",
            english = "Say: He is Allah, the One. Allah, the Eternal Refuge. He neither begets nor is born, nor is there to Him any equivalent.",
            benefitOrNote = "Equal to one-third of the Quran in meaning and reward (Sahih al-Bukhari 5013).",
            reference = "Surah Al-Ikhlas 112:1–4"
        ),
        DuaItem(
            id = "qul_falaq",
            category = "Four Quls",
            title = "Surah Al-Falaq (113)",
            urduTitle = "سورۃ الفلق",
            arabic = "بِسْمِ اللَّهِ الرَّحْمٰنِ الرَّحِيمِ\nقُلْ أَعُوذُ بِرَبِّ الْفَلَقِ ﴿١﴾ مِن شَرِّ مَا خَلَقَ ﴿٢﴾ وَمِن شَرِّ غَاسِقٍ إِذَا وَقَبَ ﴿٣﴾ وَمِن شَرِّ النَّفَّاثَاتِ فِي الْعُقَدِ ﴿٤﴾ وَمِن شَرِّ حَاسِدٍ إِذَا حَسَدَ ﴿٥﴾",
            romanUrdu = "Qul a'udhu bi-rabbil-falaq. Min sharri ma khalaq. Wa min sharri ghasiqin idha waqab. Wa min sharrin-naffathati fil-'uqad. Wa min sharri hasidin idha hasad.",
            urdu = "کہہ دیجیے: میں صبح کے رب کی پناہ مانگتا ہوں۔ ہر اس چیز کے شر سے جو اس نے پیدا کی۔ اور اندھیری رات کے شر سے جب وہ چھا جائے۔ اور گرہوں میں پھونک مارنے والیوں کے شر سے۔ اور حسد کرنے والے کے شر سے جب وہ حسد کرے۔",
            english = "Say: I seek refuge in the Lord of daybreak, from the evil of that which He created, and from the evil of darkness when it settles, and from the evil of the blowers in knots, and from the evil of an envier when he envies.",
            benefitOrNote = "Recite morning, evening, after prayers, and before sleeping for protection.",
            reference = "Surah Al-Falaq 113:1–5"
        ),
        DuaItem(
            id = "qul_nas",
            category = "Four Quls",
            title = "Surah An-Nas (114)",
            urduTitle = "سورۃ الناس",
            arabic = "بِسْمِ اللَّهِ الرَّحْمٰنِ الرَّحِيمِ\nقُلْ أَعُوذُ بِرَبِّ النَّاسِ ﴿١﴾ مَلِكِ النَّاسِ ﴿٢﴾ إِلٰهِ النَّاسِ ﴿٣﴾ مِن شَرِّ الْوَسْوَاسِ الْخَنَّاسِ ﴿٤﴾ الَّذِي يُوَسْوِسُ فِي صُدُورِ النَّاسِ ﴿٥﴾ مِنَ الْجِنَّةِ وَالنَّاسِ ﴿٦﴾",
            romanUrdu = "Qul a'udhu bi-rabbin-nas. Malikin-nas. Ilahin-nas. Min sharril-waswasil-khannas. Alladhi yuwaswisu fi sudurin-nas. Minal-jinnati wan-nas.",
            urdu = "کہہ دیجیے: میں لوگوں کے رب کی پناہ مانگتا ہوں، لوگوں کے بادشاہ کی، لوگوں کے معبود کی۔ وسوسہ ڈالنے والے پیچھے ہٹ جانے والے کے شر سے، جو لوگوں کے سینوں میں وسوسہ ڈالتا ہے، خواہ وہ جنوں میں سے ہو یا انسانوں میں سے۔",
            english = "Say: I seek refuge in the Lord of mankind, the Sovereign of mankind, the God of mankind, from the evil of the retreating whisperer—who whispers into the breasts of mankind—from among the jinn and mankind.",
            benefitOrNote = "Recite 3× morning and evening with Ikhlas and Falaq.",
            reference = "Surah An-Nas 114:1–6"
        ),
        DuaItem(
            id = "dua_waking",
            category = "Masnoon Daily",
            title = "Upon Waking Up",
            urduTitle = "نیند سے بیدار ہونے کی دعا",
            arabic = "الْحَمْدُ لِلَّهِ الَّذِي أَحْيَانَا بَعْدَ مَا أَمَاتَنَا وَإِلَيْهِ النُّشُورُ",
            romanUrdu = "Alhamdu lillahil-ladhi ahyana ba'da ma amatana wa ilayhin-nushur.",
            urdu = "سب تعریفیں اللہ کے لیے ہیں جس نے ہمیں مارنے (سلانے) کے بعد زندہ کیا اور اسی کی طرف لوٹ کر جانا ہے۔",
            english = "All praise is for Allah who gave us life after having taken it from us, and unto Him is the resurrection.",
            benefitOrNote = "Begin the morning in gratitude.",
            reference = "Sahih al-Bukhari 6312"
        ),
        DuaItem(
            id = "dua_sleeping",
            category = "Masnoon Daily",
            title = "Before Sleeping",
            urduTitle = "سونے سے پہلے کی دعا",
            arabic = "اللَّهُمَّ بِاسْمِكَ أَمُوتُ وَأَحْيَا",
            romanUrdu = "Allahumma bismika amutu wa ahya.",
            urdu = "اے اللہ! میں تیرے ہی نام کے ساتھ مرتا (سوتا) ہوں اور جیتا (جاگتا) ہوں۔",
            english = "O Allah, in Your name I die and I live.",
            benefitOrNote = "Also recite Ayat-ul-Kursi and the 3 Quls before resting.",
            reference = "Sahih al-Bukhari 6324"
        ),
        DuaItem(
            id = "dua_after_wuzu",
            category = "Masnoon Daily",
            title = "After Completing Wuzu",
            urduTitle = "وضو کے بعد کی دعا",
            arabic = "أَشْهَدُ أَنْ لَّا إِلٰهَ إِلَّا اللَّهُ وَحْدَهُ لَا شَرِيكَ لَهُ وَأَشْهَدُ أَنَّ مُحَمَّدًا عَبْدُهُ وَرَسُولُهُ، اللَّهُمَّ اجْعَلْنِي مِنَ التَّوَّابِينَ وَاجْعَلْنِي مِنَ الْمُتَطَهِّرِينَ",
            romanUrdu = "Ash-hadu an la ilaha illallahu wahdahu la shareeka lah, wa ash-hadu anna Muhammadan 'abduhu wa Rasuluh. Allahummaj-'alni minat-tawwabeena waj-'alni minal-mutatahhireen.",
            urdu = "میں گواہی دیتا ہوں کہ اللہ کے سوا کوئی معبود نہیں وہ اکیلا ہے اس کا کوئی شریک نہیں اور محمد ﷺ اس کے بندے اور رسول ہیں۔ اے اللہ! مجھے توبہ کرنے والوں اور پاک رہنے والوں میں سے بنا دے۔",
            english = "I bear witness there is no deity except Allah, Alone without partner, and Muhammad is His servant and Messenger. O Allah, make me among those who repent and purify themselves.",
            benefitOrNote = "Eight gates of Paradise open for the one who recites it after Wuzu.",
            reference = "Sahih Muslim 234; Jami at-Tirmidhi 55"
        ),
        DuaItem(
            id = "dua_enter_mosque",
            category = "Mosque & Azan",
            title = "Entering the Mosque",
            urduTitle = "مسجد میں داخل ہونے کی دعا",
            arabic = "اللَّهُمَّ افْتَحْ لِي أَبْوَابَ رَحْمَتِكَ",
            romanUrdu = "Allahummaftah li abwaba rahmatik.",
            urdu = "اے اللہ! میرے لیے اپنی رحمت کے دروازے کھول دے۔",
            english = "O Allah, open for me the gates of Your mercy.",
            benefitOrNote = "Step in with the right foot.",
            reference = "Sahih Muslim 713"
        ),
        DuaItem(
            id = "dua_leave_mosque",
            category = "Mosque & Azan",
            title = "Leaving the Mosque",
            urduTitle = "مسجد سے نکلنے کی دعا",
            arabic = "اللَّهُمَّ إِنِّي أَسْأَلُكَ مِنْ فَضْلِكَ",
            romanUrdu = "Allahumma inni as'aluka min fadlik.",
            urdu = "اے اللہ! میں تجھ سے تیرا فضل مانگتا ہوں۔",
            english = "O Allah, I ask You from Your bounty.",
            benefitOrNote = "Step out with the left foot.",
            reference = "Sahih Muslim 713"
        ),
        DuaItem(
            id = "dua_before_meal",
            category = "Masnoon Daily",
            title = "Before Eating",
            urduTitle = "کھانے سے پہلے کی دعا",
            arabic = "بِسْمِ اللَّهِ وَعَلَىٰ بَرَكَةِ اللَّهِ",
            romanUrdu = "Bismillahi wa 'ala barakatillah.",
            urdu = "اللہ کے نام سے اور اللہ کی برکت کے ساتھ شروع کرتا ہوں۔",
            english = "In the name of Allah and with the blessings of Allah.",
            benefitOrNote = "Eat with your right hand. If forgotten, say 'Bismillahi awwalahu wa akhirahu'.",
            reference = "Sahih al-Bukhari 5376; Sunan Abi Dawud 3767"
        ),
        DuaItem(
            id = "dua_after_meal",
            category = "Masnoon Daily",
            title = "After Eating",
            urduTitle = "کھانے کے بعد کی دعا",
            arabic = "الْحَمْدُ لِلَّهِ الَّذِي أَطْعَمَنَا وَسَقَانَا وَجَعَلَنَا مُسْلِمِينَ",
            romanUrdu = "Alhamdu lillahil-ladhi at'amana wa saqana wa ja'alana muslimeen.",
            urdu = "تمام تعریفیں اللہ کے لیے ہیں جس نے ہمیں کھلایا اور پلایا اور ہمیں مسلمان بنایا۔",
            english = "All praise is for Allah who fed us, gave us drink, and made us Muslims.",
            benefitOrNote = "Express gratitude after every meal.",
            reference = "Sunan Abi Dawud 3850"
        ),
        DuaItem(
            id = "dua_travel",
            category = "Masnoon Daily",
            title = "Dua for Traveling (Safar)",
            urduTitle = "سفر کی دعا",
            arabic = "سُبْحَانَ الَّذِي سَخَّرَ لَنَا هٰذَا وَمَا كُنَّا لَهُ مُقْرِنِينَ، وَإِنَّا إِلَىٰ رَبِّنَا لَمُنقَلِبُونَ",
            romanUrdu = "Subhanal-ladhi sakhkhara lana hadha wa ma kunna lahu muqrineen, wa inna ila Rabbina lamunqalibun.",
            urdu = "پاک ہے وہ ذات جس نے ہمارے لیے اس سواری کو مسخر کر دیا حالانکہ ہم اسے قابو میں لانے والے نہ تھے، اور بے شک ہم اپنے رب کی طرف لوٹ کر جانے والے ہیں۔",
            english = "Glory be to Him who has subjected this to us, and we could never have done so by ourselves. Surely to our Lord we will return.",
            benefitOrNote = "Recite when boarding any vehicle or starting a journey.",
            reference = "Surah Az-Zukhruf 43:13–14; Sahih Muslim 1342"
        ),
        DuaItem(
            id = "dua_knowledge",
            category = "Quranic Supplications",
            title = "Dua for Increasing Knowledge",
            urduTitle = "علم میں اضافے کی دعا",
            arabic = "رَبِّ زِدْنِي عِلْمًا",
            romanUrdu = "Rabbi zidni 'ilma.",
            urdu = "اے میرے رب! میرے علم میں اضافہ فرما۔",
            english = "My Lord, increase me in knowledge.",
            benefitOrNote = "Short, deeply powerful Quranic prayer for students and lifelong learners.",
            reference = "Surah Ta-Ha 20:114"
        ),
        DuaItem(
            id = "dua_parents",
            category = "Quranic Supplications",
            title = "Dua for Parents",
            urduTitle = "والدین کے لیے دعا",
            arabic = "رَبِّ ارْحَمْهُمَا كَمَا رَبَّيَانِي صَغِيرًا",
            romanUrdu = "Rabbir-hamhuma kama rabbayani sagheera.",
            urdu = "اے میرے رب! ان دونوں پر رحم فرما جیسا کہ انہوں نے بچپن میں میری پرورش کی۔",
            english = "My Lord, have mercy upon them both as they raised me when I was young.",
            benefitOrNote = "A cherished daily supplication for both living and deceased parents.",
            reference = "Surah Al-Isra 17:24"
        ),
        DuaItem(
            id = "dua_rabbana_atina",
            category = "Quranic Supplications",
            title = "Goodness in Both Worlds",
            urduTitle = "دنیا و آخرت کی بھلائی کی دعا",
            arabic = "رَبَّنَا آتِنَا فِي الدُّنْيَا حَسَنَةً وَفِي الْآخِرَةِ حَسَنَةً وَقِنَا عَذَابَ النَّارِ",
            romanUrdu = "Rabbana atina fid-dunya hasanatan wa fil-akhirati hasanatan wa qina 'adhaban-nar.",
            urdu = "اے ہمارے رب! ہمیں دنیا میں بھلائی عطا فرما اور آخرت میں بھی بھلائی عطا فرما اور ہمیں آگ کے عذاب سے بچا۔",
            english = "Our Lord, grant us goodness in this world and goodness in the Hereafter, and protect us from the punishment of the Fire.",
            benefitOrNote = "The most frequently recited supplication of the Prophet ﷺ (Sahih al-Bukhari 6389).",
            reference = "Surah Al-Baqarah 2:201"
        ),
        DuaItem(
            id = "dua_distress",
            category = "Quranic Supplications",
            title = "Dua in Distress (Yunus AS)",
            urduTitle = "پریشانی دور کرنے کی دعا",
            arabic = "لَا إِلٰهَ إِلَّا أَنتَ سُبْحَانَكَ إِنِّي كُنتُ مِنَ الظَّالِمِينَ",
            romanUrdu = "La ilaha illa Anta Subhanaka inni kuntu minaz-zalimeen.",
            urdu = "تیرے سوا کوئی معبود نہیں، تو پاک ہے، بے شک میں ہی زیادتی کرنے والوں میں سے ہوں۔",
            english = "There is no deity except You; exalted are You. Indeed, I have been of the wrongdoers.",
            benefitOrNote = "Recited with humility during anxiety, grief, or hardship.",
            reference = "Surah Al-Anbiya 21:87; Jami at-Tirmidhi 3505"
        )
    )

    val tasbeehPresets: List<TasbeehPreset> = listOf(
        TasbeehPreset("subhanallah", "SubhanAllah", "سُبْحَانَ اللَّهِ", "SubhanAllah", "Glory be to Allah", 33, "Sahih Muslim 597"),
        TasbeehPreset("alhamdulillah", "Alhamdulillah", "الْحَمْدُ لِلَّهِ", "Alhamdulillah", "All praise is for Allah", 33, "Sahih Muslim 597"),
        TasbeehPreset("allahuakbar", "Allahu Akbar", "اللَّهُ أَكْبَرُ", "Allahu Akbar", "Allah is the Greatest", 34, "Sahih Muslim 597"),
        TasbeehPreset("astaghfar", "Istighfar", "أَسْتَغْفِرُ اللَّهَ", "Astaghfirullah", "I seek forgiveness from Allah", 100, "Sahih Muslim 2702"),
        TasbeehPreset("durood", "Durood Shareef", "صَلَّى اللَّهُ عَلَيْهِ وَسَلَّمَ", "Sallallahu 'alayhi wa sallam", "Peace & blessings upon the Prophet ﷺ", 100, "Sahih Muslim 408"),
        TasbeehPreset("kalma", "La ilaha illallah", "لَا إِلٰهَ إِلَّا اللَّهُ", "La ilaha illallah", "There is no deity except Allah", 100, "Jami at-Tirmidhi 3383")
    )

    val glossaryTerms: List<GlossaryTerm> = listOf(
        GlossaryTerm("g1", "Adhan (Azan)", "اذان", "Prayer", "The sacred Islamic call announcing the entry of an obligatory prayer time."),
        GlossaryTerm("g2", "Awrah / Satr", "ستر عورت", "Conditions", "The parts of the body that must be modestly covered during prayer and in public."),
        GlossaryTerm("g3", "Durood (Salawat)", "درود شریف", "Recitation", "Sending salutations and blessings upon Prophet Muhammad ﷺ and his family."),
        GlossaryTerm("g4", "Farz (Fard)", "فرض", "Ruling", "A strictly obligatory act commanded with decisive proof. Omitting it invalidates prayer or incurs sin."),
        GlossaryTerm("g5", "Fard-e-Kifayah", "فرضِ کفایہ", "Ruling", "A communal obligation (like Namaz-e-Janaza): if enough Muslims perform it, the community is absolved."),
        GlossaryTerm("g6", "Ghusl", "غسل", "Purity", "Full ritual bath required to remove major impurity (Janabah, Haiz, or Nifas)."),
        GlossaryTerm("g7", "Imam", "امام", "Congregation", "The person leading the congregational prayer whom followers (Muqtadis) emulate."),
        GlossaryTerm("g8", "Iqamah", "اقامت", "Prayer", "The second call recited immediately before the congregational Farz prayer begins."),
        GlossaryTerm("g9", "Jalsa", "جلسہ", "Posture", "The calm sitting pause between the two prostrations (Sajdahs) of a rakat."),
        GlossaryTerm("g10", "Jama'ah", "جماعت", "Congregation", "Performing prayer together in congregation led by an Imam."),
        GlossaryTerm("g11", "Khushoo'", "خشوع", "Spirituality", "Deep humility, presence of heart, and tranquil focus during worship."),
        GlossaryTerm("g12", "Khutbah", "خطبہ", "Special", "Formal Islamic sermon delivered before Jumu'ah and after Eid prayers."),
        GlossaryTerm("g13", "Makruh", "مکروہ", "Ruling", "Disliked or discouraged action that diminishes reward without necessarily breaking prayer."),
        GlossaryTerm("g14", "Nafl", "نفل", "Ruling", "Voluntary worship offering extra spiritual reward; no sin for omitting."),
        GlossaryTerm("g15", "Niyyat", "نیت", "Conditions", "Sincere intention formed in the heart specifying the act of worship for Allah."),
        GlossaryTerm("g16", "Qa'dah", "قعدہ", "Posture", "Sitting posture during Tashahhud (Qa'dah Ula after Rakat 2; Qa'dah Akhirah at the end)."),
        GlossaryTerm("g17", "Qaumah", "قومہ", "Posture", "Standing fully upright in stillness after rising from Ruku before prostrating."),
        GlossaryTerm("g18", "Qaza", "قضا", "Prayer", "Making up a missed obligatory (Farz) or necessary (Witr) prayer after its time has passed."),
        GlossaryTerm("g19", "Qiblah", "قبلہ", "Conditions", "The direction of the Holy Ka'bah in Makkah toward which Muslims face in prayer."),
        GlossaryTerm("g20", "Qiyam", "قیام", "Posture", "Standing upright during the recitation phase of prayer."),
        GlossaryTerm("g21", "Qunoot", "دعائے قنوت", "Recitation", "Special supplication recited in the 3rd rakat of Witr prayer before Ruku (Hanafi)."),
        GlossaryTerm("g22", "Rakat", "رکعت", "Structure", "One complete unit of prayer consisting of Qiyam, Ruku, Qaumah, and two Sajdahs."),
        GlossaryTerm("g23", "Ruku", "رکوع", "Posture", "Bowing posture glorifying Allah with 'Subhana Rabbiyal-Azeem'."),
        GlossaryTerm("g24", "Sajdah", "سجدہ", "Posture", "Prostration with forehead, nose, palms, knees, and toes touching the floor in utmost humility."),
        GlossaryTerm("g25", "Sajdah Sahw", "سجدہ سہو", "Rules", "Two extra prostrations at the end of prayer to rectify forgetting a Wajib act."),
        GlossaryTerm("g26", "Sunnah Mu'akkadah", "سنتِ مؤکدہ", "Ruling", "Emphasized prophetic practice performed consistently; neglecting habitually is blameworthy."),
        GlossaryTerm("g27", "Taharah", "طہارت", "Purity", "Ritual cleanliness and purity of body, garments, and prayer space."),
        GlossaryTerm("g28", "Tashahhud", "تشہد (التحیات)", "Recitation", "Declaration recited while seated affirming Allah's praise and the two testimonies of faith."),
        GlossaryTerm("g29", "Tayammum", "تیمم", "Purity", "Dry purification using clean earth/dust when water is unavailable or harmful."),
        GlossaryTerm("g30", "Wajib", "واجب", "Ruling", "Hanafi category between Farz and Sunnah. Leaving forgetfully requires Sajdah Sahw."),
        GlossaryTerm("g31", "Wuzu (Wudu)", "وضو", "Purity", "Ritual washing of face, arms, head wiping, and feet before prayer.")
    )
}
