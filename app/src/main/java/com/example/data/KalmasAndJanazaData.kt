package com.example.data

import com.example.domain.model.JanazaStep
import com.example.domain.model.KalmaItem
import com.example.domain.model.NamazRuling

/**
 * Complete Six Kalmas & Complete Namaz-e-Janaza (explicitly Hanafi method).
 * Every Arabic text preserves complete diacritics (tashkeel).
 */
object KalmasAndJanazaData {

    val sixKalmas: List<KalmaItem> = listOf(
        KalmaItem(
            id = "kalma_1",
            number = 1,
            title = "First Kalma — Tayyab (Purity)",
            urduTitle = "پہلا کلمہ طیب",
            arabic = "لَا إِلٰهَ إِلَّا اللَّهُ مُحَمَّدٌ رَّسُولُ اللَّهِ",
            romanUrdu = "La ilaha illallahu Muhammadur-Rasulullah.",
            urdu = "اللہ کے سوا کوئی معبود نہیں، محمد ﷺ اللہ کے رسول ہیں۔",
            english = "There is no deity worthy of worship except Allah; Muhammad is the Messenger of Allah.",
            explanation = "The foundational declaration of Islamic faith (Tawheed & Risalah). Sincere belief in this testimony affirms Allah's absolute oneness and the prophethood of Muhammad ﷺ.",
            note = "Authentic foundational Islamic testimony. Core pillar of Iman."
        ),
        KalmaItem(
            id = "kalma_2",
            number = 2,
            title = "Second Kalma — Shahadat (Testimony)",
            urduTitle = "دوسرا کلمہ شہادت",
            arabic = "أَشْهَدُ أَنْ لَّا إِلٰهَ إِلَّا اللَّهُ وَحْدَهُ لَا شَرِيكَ لَهُ، وَأَشْهَدُ أَنَّ مُحَمَّدًا عَبْدُهُ وَرَسُولُهُ",
            romanUrdu = "Ash-hadu an la ilaha illallahu wahdahu la shareeka lah, wa ash-hadu anna Muhammadan 'abduhu wa Rasuluh.",
            urdu = "میں گواہی دیتا ہوں کہ اللہ کے سوا کوئی معبود نہیں، وہ اکیلا ہے اس کا کوئی شریک نہیں، اور میں گواہی دیتا ہوں کہ محمد ﷺ اس کے بندے اور رسول ہیں۔",
            english = "I bear witness that there is no deity worthy of worship except Allah, Alone without any partner; and I bear witness that Muhammad is His servant and Messenger.",
            explanation = "The solemn personal testimony of faith, affirming Allah has no partner and emphasizing the Prophet's ﷺ honored status as both servant ('abd) and Messenger.",
            note = "Recited after Wuzu, inside Tashahhud, and when formally testifying to Islam."
        ),
        KalmaItem(
            id = "kalma_3",
            number = 3,
            title = "Third Kalma — Tamjeed (Glorification)",
            urduTitle = "تیسرا کلمہ تمجید",
            arabic = "سُبْحَانَ اللَّهِ وَالْحَمْدُ لِلَّهِ وَلَا إِلٰهَ إِلَّا اللَّهُ وَاللَّهُ أَكْبَرُ، وَلَا حَوْلَ وَلَا قُوَّةَ إِلَّا بِاللَّهِ الْعَلِيِّ الْعَظِيمِ",
            romanUrdu = "SubhanAllahi wal-hamdu lillahi wa la ilaha illallahu wallahu Akbar, wa la hawla wa la quwwata illa billahil-'Aliyyil-'Azeem.",
            urdu = "اللہ پاک ہے، سب تعریفیں اللہ ہی کے لیے ہیں، اللہ کے سوا کوئی معبود نہیں، اللہ سب سے بڑا ہے، اور گناہ سے بچنے کی طاقت اور نیکی کی قوت نہیں مگر اللہ ہی کی طرف سے جو بہت بلند اور عظمت والا ہے۔",
            english = "Glory be to Allah, all praise is for Allah, there is no deity worthy of worship except Allah, and Allah is the Greatest. There is no power nor strength except through Allah, the Most High, the Most Great.",
            explanation = "Unites the four most beloved phrases of remembrance (Tasbeeh, Tahmeed, Tahleel, Takbeer) with complete humble reliance upon Allah (Hawqalah).",
            note = "Rooted in Sahih Muslim 2137 & Sahih al-Bukhari 4205."
        ),
        KalmaItem(
            id = "kalma_4",
            number = 4,
            title = "Fourth Kalma — Tauheed (Oneness)",
            urduTitle = "چوتھا کلمہ توحید",
            arabic = "لَا إِلٰهَ إِلَّا اللَّهُ وَحْدَهُ لَا شَرِيكَ لَهُ، لَهُ الْمُلْكُ وَلَهُ الْحَمْدُ، يُحْيِي وَيُمِيتُ وَهُوَ حَيٌّ لَّا يَمُوتُ أَبَدًا أَبَدًا، ذُو الْجَلَالِ وَالْإِكْرَامِ، بِيَدِهِ الْخَيْرُ وَهُوَ عَلَىٰ كُلِّ شَيْءٍ قَدِيرٌ",
            romanUrdu = "La ilaha illallahu wahdahu la shareeka lah, lahul-mulku wa lahul-hamd, yuhyee wa yumeetu wa huwa Hayyun la yamootu abadan abada, Dhul-Jalali wal-Ikram, biyadihil-khayru wa huwa 'ala kulli shay'in Qadeer.",
            urdu = "اللہ کے سوا کوئی معبود نہیں، وہ اکیلا ہے اس کا کوئی شریک نہیں، اسی کی بادشاہت ہے اور اسی کے لیے سب تعریفیں ہیں، وہی زندہ کرتا ہے اور وہی مارتا ہے، وہ ہمیشہ زندہ رہنے والا ہے جسے کبھی موت نہیں، بڑی جلالت اور بزرگی والا ہے، اسی کے ہاتھ میں تمام بھلائی ہے اور وہ ہر چیز پر قادر ہے۔",
            english = "There is no deity worthy of worship except Allah, Alone without partner. To Him belongs all dominion and all praise. He gives life and causes death, and He is Ever-Living, never dying forever and ever. Possessor of Majesty and Honor. In His hand is all good, and He is Over All Things Competent.",
            explanation = "An expansive affirmation of Allah's absolute sovereignty, eternal life, power over life and death, and boundless goodness.",
            note = "Widely taught classical curriculum compilation based on authentic Hadith phrases (Jami at-Tirmidhi 3428)."
        ),
        KalmaItem(
            id = "kalma_5",
            number = 5,
            title = "Fifth Kalma — Astaghfar (Repentance)",
            urduTitle = "پانچواں کلمہ استغفار",
            arabic = "أَسْتَغْفِرُ اللَّهَ رَبِّي مِنْ كُلِّ ذَنْبٍ أَذْنَبْتُهُ عَمَدًا أَوْ خَطَأً، سِرًّا أَوْ عَلَانِيَةً، وَأَتُوبُ إِلَيْهِ مِنَ الذَّنْبِ الَّذِي أَعْلَمُ وَمِنَ الذَّنْبِ الَّذِي لَا أَعْلَمُ، إِنَّكَ أَنْتَ عَلَّامُ الْغُيُوبِ، وَسَتَّارُ الْعُيُوبِ، وَغَفَّارُ الذُّنُوبِ، وَلَا حَوْلَ وَلَا قُوَّةَ إِلَّا بِاللَّهِ الْعَلِيِّ الْعَظِيمِ",
            romanUrdu = "Astaghfirullaha Rabbi min kulli dhambin adhnabtuhu 'amadan aw khata'an, sirran aw 'alaniyatan, wa atubu ilayhi minadh-dhambil-ladhi a'lamu wa minadh-dhambil-ladhi la a'lam. Innaka Anta 'Allamul-ghuyub, wa Sattarul-'uyub, wa Ghaffarudh-dhunub, wa la hawla wa la quwwata illa billahil-'Aliyyil-'Azeem.",
            urdu = "میں اپنے رب اللہ سے ہر اس گناہ کی معافی مانگتا ہوں جو میں نے جان بوجھ کر یا بھول چوک سے، چھپ کر یا ظاہر ہو کر کیا، اور میں اس کے حضور توبہ کرتا ہوں اس گناہ سے بھی جسے میں جانتا ہوں اور اس سے بھی جسے میں نہیں جانتا۔ بے شک تو غیبوں کا خوب جاننے والا، عیبوں کا پردہ رکھنے والا اور گناہوں کا بخشنے والا ہے، اور گناہ سے بچنے کی طاقت و نیکی کی قوت نہیں مگر اللہ ہی کی مدد سے جو بلند و عظمت والا ہے۔",
            english = "I seek forgiveness from Allah, my Lord, for every sin I committed knowingly or unknowingly, secretly or openly. I turn to Him in repentance from the sin that I know and from the sin that I do not know. Surely You are the Knower of the unseen, the Concealer of faults, and the Forgiver of sins. And there is no power nor strength except through Allah, the Most High, the Most Great.",
            explanation = "A heartfelt prayer of sincere Tawbah asking Allah to forgive all sins—past, hidden, accidental, or forgotten.",
            note = "Traditional South Asian instructional compilation of authentic Istighfar meanings. Scholarly review recommended for publication."
        ),
        KalmaItem(
            id = "kalma_6",
            number = 6,
            title = "Sixth Kalma — Radde Kufr (Rejection of Disbelief)",
            urduTitle = "چھٹا کلمہ ردِ کفر",
            arabic = "اللَّهُمَّ إِنِّي أَعُوذُ بِكَ مِنْ أَنْ أُشْرِكَ بِكَ شَيْئًا وَأَنَا أَعْلَمُ بِهِ، وَأَسْتَغْفِرُكَ لِمَا لَا أَعْلَمُ بِهِ، تُبْتُ عَنْهُ وَتَبَرَّأْتُ مِنَ الْكُفْرِ وَالشِّرْكِ وَالْكِذْبِ وَالْغِيبَةِ وَالْبِدْعَةِ وَالنَّمِيمَةِ وَالْفَوَاحِشِ وَالْبُهْتَانِ وَالْمَعَاصِي كُلِّهَا، وَأَسْلَمْتُ وَأَقُولُ لَا إِلٰهَ إِلَّا اللَّهُ مُحَمَّدٌ رَّسُولُ اللَّهِ",
            romanUrdu = "Allahumma inni a'udhu bika min an ushrika bika shay'an wa ana a'lamu bih, wa astaghfiruka lima la a'lamu bih. Tubtu 'anhu wa tabarra'tu minal-kufri wash-shirki wal-kidhbi wal-gheebati wal-bid'ati wan-nameemati wal-fawahishi wal-buhtani wal-ma'asi kulliha, wa aslamtu wa aqulu: La ilaha illallahu Muhammadur-Rasulullah.",
            urdu = "اے اللہ! بے شک میں تیری پناہ مانگتا ہوں اس بات سے کہ میں جان بوجھ کر کسی چیز کو تیرا شریک ٹھہراؤں، اور تجھ سے معافی مانگتا ہوں اس کے لیے جو میں نہیں جانتا۔ میں نے اس سے توبہ کی اور بیزار ہوا کفر، شرک، جھوٹ، غیبت، بدعت، چغل خوری، بے حیائی، بہتان اور تمام گناہوں سے۔ میں نے اسلام قبول کیا اور کہتا ہوں: اللہ کے سوا کوئی معبود نہیں، محمد ﷺ اللہ کے رسول ہیں۔",
            english = "O Allah, I seek refuge in You from associating anything with You knowingly, and I seek Your forgiveness for what I do not know. I repent from it and disassociate myself from disbelief, polytheism, lying, backbiting, religious innovation, tale-carrying, indecency, slander, and all sins. I submit and declare: There is no deity worthy of worship except Allah; Muhammad is the Messenger of Allah.",
            explanation = "Renews pure devotion by seeking protection against both conscious and unconscious shirk and rejecting harmful moral sins, ending with Kalma Tayyab.",
            note = "Opening line authentically documented in Al-Adab al-Mufrad 716; remaining phrases are traditional instructional compilation."
        )
    )

    val janazaSteps: List<JanazaStep> = listOf(
        JanazaStep(
            id = "janaza_niyyat",
            stepNumber = 1,
            title = "Preparation & Niyyat (Intention)",
            urduTitle = "تیاری اور نیت",
            ruling = NamazRuling.FARD,
            arabic = "نَوَيْتُ أَنْ أُؤَدِّيَ صَلَاةَ الْجَنَازَةِ فَرْضَ الْكِفَايَةِ",
            romanUrdu = "Intend sincerely in your heart: 'I intend to offer this Namaz-e-Janaza (Fard-e-Kifayah) for Allah, sending praise and dua for this deceased person, facing the Qiblah, behind this Imam.'",
            urdu = "دل میں نیت کریں: میں اللہ تعالیٰ کے لیے اس جنازہ کی نماز فرض کفایہ، ثنا، درود اور اس میت کے لیے دعا کی نیت سے، اس امام کے پیچھے قبلہ رخ ادا کرتا ہوں۔",
            english = "Stand in clean Wuzu facing the Qiblah behind the Imam (the deceased lies horizontally in front, head toward the Imam's right side). Form the intention in your heart for Namaz-e-Janaza (Fard-e-Kifayah — communal obligation).",
            instructions = "Important: Namaz-e-Janaza has NO Ruku, NO Sajdah, and NO sitting. It is performed entirely standing with 4 Takbeers followed by Salam.",
            reference = "Al-Hidayah; Nur al-Idah (Hanafi Janaza)"
        ),
        JanazaStep(
            id = "janaza_t1",
            stepNumber = 2,
            title = "1st Takbeer & Sana",
            urduTitle = "پہلی تکبیر اور ثناء",
            ruling = NamazRuling.FARD,
            arabic = "اللَّهُ أَكْبَرُ\nسُبْحَانَكَ اللَّهُمَّ وَبِحَمْدِكَ، وَتَبَارَكَ اسْمُكَ، وَتَعَالَىٰ جَدُّكَ، وَجَلَّ ثَنَاؤُكَ، وَلَا إِلٰهَ غَيْرُكَ",
            romanUrdu = "Allahu Akbar.\nSubhanaka Allahumma wa bihamdika, wa tabarakasmuka, wa ta'ala jadduka, wa jalla thana'uka, wa la ilaha ghairuk.",
            urdu = "اللہ سب سے بڑا ہے۔\nاے اللہ! تو پاک ہے اپنی تعریف کے ساتھ، تیرا نام بابرکت ہے، تیری شان بلند ہے، تیری تعریف عظیم ہے اور تیرے سوا کوئی معبود نہیں۔",
            english = "Allah is the Greatest.\nGlory be to You, O Allah, and praise be to You. Blessed is Your Name, exalted is Your Majesty, glorious is Your Praise, and there is no deity worthy of worship besides You.",
            instructions = "Raise hands to earlobes (men) or shoulders (women) ONLY on this 1st Takbeer. Fold hands immediately and recite Sana quietly (note the extra phrase 'wa jalla thana'uka' commonly added in Hanafi Janaza). Keep hands folded for the rest of the prayer.",
            reference = "Hanafi fiqh method (compare: Shafi'i recites Surah Al-Fatihah after 1st Takbeer)"
        ),
        JanazaStep(
            id = "janaza_t2",
            stepNumber = 3,
            title = "2nd Takbeer & Durood-e-Ibrahimi",
            urduTitle = "دوسری تکبیر اور درود ابراہیمی",
            ruling = NamazRuling.SUNNAH,
            arabic = "اللَّهُ أَكْبَرُ\nاللَّهُمَّ صَلِّ عَلَىٰ مُحَمَّدٍ وَعَلَىٰ آلِ مُحَمَّدٍ، كَمَا صَلَّيْتَ عَلَىٰ إِبْرَاهِيمَ وَعَلَىٰ آلِ إِبْرَاهِيمَ، إِنَّكَ حَمِيدٌ مَّجِيدٌ.\nاللَّهُمَّ بَارِكْ عَلَىٰ مُحَمَّدٍ وَعَلَىٰ آلِ مُحَمَّدٍ، كَمَا بَارَكْتَ عَلَىٰ إِبْرَاهِيمَ وَعَلَىٰ آلِ إِبْرَاهِيمَ، إِنَّكَ حَمِيدٌ مَّجِيدٌ",
            romanUrdu = "Allahu Akbar. (Do NOT raise hands.)\nAllahumma salli 'ala Muhammadin wa 'ala ali Muhammad, kama sallayta 'ala Ibraheema wa 'ala ali Ibraheem, innaka Hameedum-Majeed. Allahumma barik 'ala Muhammadin wa 'ala ali Muhammad, kama barakta 'ala Ibraheema wa 'ala ali Ibraheem, innaka Hameedum-Majeed.",
            urdu = "اللہ سب سے بڑا ہے۔ (ہاتھ نہ اٹھائیں)\nدرود ابراہیمی مکمل آہستہ پڑھیں۔",
            english = "Allah is the Greatest. (Keep hands folded; do NOT raise them in Hanafi method.) Recite the complete Durood-e-Ibrahimi silently.",
            instructions = "In the Hanafi school, hands are NOT raised on the 2nd, 3rd, or 4th Takbeers. (Note: In the Shafi'i/Hanbali schools, hands are raised on every Takbeer.)",
            reference = "Al-Hidayah; Sahih al-Bukhari 3370"
        ),
        JanazaStep(
            id = "janaza_t3_adult",
            stepNumber = 4,
            title = "3rd Takbeer — Dua for Deceased Adult (Male & Female)",
            urduTitle = "تیسری تکبیر — بالغ مرد اور عورت کی دعا",
            ruling = NamazRuling.SUNNAH,
            arabic = "اللَّهُ أَكْبَرُ\nاللَّهُمَّ اغْفِرْ لِحَيِّنَا وَمَيِّتِنَا، وَشَاهِدِنَا وَغَائِبِنَا، وَصَغِيرِنَا وَكَبِيرِنَا، وَذَكَرِنَا وَأُنْثَانَا. اللَّهُمَّ مَنْ أَحْيَيْتَهُ مِنَّا فَأَحْيِهِ عَلَى الْإِسْلَامِ، وَمَنْ تَوَفَّيْتَهُ مِنَّا فَتَوَفَّهُ عَلَى الْإِيمَانِ",
            romanUrdu = "Allahu Akbar.\nAllahummaghfir lihayyina wa mayyitina, wa shahidina wa gha'ibina, wa sagheerina wa kabeerina, wa dhakarina wa unthana. Allahumma man ahyaytahu minna fa-ahyihi 'alal-Islam, wa man tawaffaytahu minna fatawaffahu 'alal-Iman.",
            urdu = "اللہ سب سے بڑا ہے۔\nاے اللہ! ہمارے زندوں اور مردوں، حاضر اور غائب، چھوٹوں اور بڑوں، مردوں اور عورتوں کی مغفرت فرما۔ اے اللہ! ہم میں سے جسے تو زندہ رکھے اسے اسلام پر زندہ رکھ، اور جسے تو وفات دے اسے ایمان پر وفات دے۔",
            english = "Allah is the Greatest.\nO Allah, forgive our living and our dead, those present and those absent, our young and our old, our males and our females. O Allah, whomever among us You keep alive, keep him alive upon Islam; and whomever among us You cause to die, cause him to die upon Iman (faith).",
            instructions = "This authentic general dua is recited identically for BOTH an adult deceased man and an adult deceased woman in the Hanafi school (no gender pronoun change is needed here).",
            reference = "Sunan Abi Dawud 3201; Jami at-Tirmidhi 1024; Sahih Muslim 963 (alternative adult dua)"
        ),
        JanazaStep(
            id = "janaza_t3_boy",
            stepNumber = 5,
            title = "3rd Takbeer — Dua for Deceased Minor Boy",
            urduTitle = "نابالغ لڑکے کے جنازے کی دعا",
            ruling = NamazRuling.SUNNAH,
            arabic = "اللَّهُمَّ اجْعَلْهُ لَنَا فَرَطًا، وَاجْعَلْهُ لَنَا أَجْرًا وَّذُخْرًا، وَاجْعَلْهُ لَنَا شَافِعًا وَّمُشَفَّعًا",
            romanUrdu = "Allahummaj-'alhu lana farata, waj-'alhu lana ajran wa dhukhra, waj-'alhu lana shafi'an wa mushaffa'a.",
            urdu = "اے اللہ! اسے ہمارے لیے آگے جا کر سامانِ بخشش بنانے والا کر دے، اور اسے ہمارے لیے اجر و ذخیرہ بنا دے، اور اسے ہمارے لیے شفاعت کرنے والا اور جس کی شفاعت قبول کی جائے، بنا دے۔",
            english = "O Allah, make him a forerunner for us (in Paradise), make him a reward and a treasure for us, and make him an intercessor for us whose intercession is accepted.",
            instructions = "Used specifically when the deceased is a minor boy (before puberty), because children are sinless and do not require prayers asking forgiveness for sins.",
            reference = "Sahih al-Bukhari (chapter headings); Al-Hidayah; Nur al-Idah"
        ),
        JanazaStep(
            id = "janaza_t3_girl",
            stepNumber = 6,
            title = "3rd Takbeer — Dua for Deceased Minor Girl",
            urduTitle = "نابالغ لڑکی کے جنازے کی دعا",
            ruling = NamazRuling.SUNNAH,
            arabic = "اللَّهُمَّ اجْعَلْهَا لَنَا فَرَطًا، وَاجْعَلْهَا لَنَا أَجْرًا وَّذُخْرًا، وَاجْعَلْهَا لَنَا شَافِعَةً وَّمُشَفَّعَةً",
            romanUrdu = "Allahummaj-'alha lana farata, waj-'alha lana ajran wa dhukhra, waj-'alha lana shafi'atan wa mushaffa'a.",
            urdu = "اے اللہ! اسے ہمارے لیے آگے جا کر سامانِ بخشش بنانے والی کر دے، اور اسے ہمارے لیے اجر و ذخیرہ بنا دے، اور اسے ہمارے لیے شفاعت کرنے والی اور جس کی شفاعت قبول کی جائے، بنا دے۔",
            english = "O Allah, make her a forerunner for us (in Paradise), make her a reward and a treasure for us, and make her an intercessor for us whose intercession is accepted.",
            instructions = "Notice the feminine pronouns (-ha, shafi'atan, mushaffa'atan) when the deceased is a minor girl (before puberty).",
            reference = "Al-Hidayah; Nur al-Idah; Bahishti Zewar"
        ),
        JanazaStep(
            id = "janaza_t4_salam",
            stepNumber = 7,
            title = "4th Takbeer & Final Salam",
            urduTitle = "چوتھی تکبیر اور سلام",
            ruling = NamazRuling.FARD,
            arabic = "اللَّهُ أَكْبَرُ\nالسَّلَامُ عَلَيْكُمْ وَرَحْمَةُ اللَّهِ",
            romanUrdu = "Allahu Akbar. (Drop nothing yet, pause briefly, then turn head right and left saying:)\nAs-salamu 'alaykum wa rahmatullah.",
            urdu = "اللہ سب سے بڑا ہے۔ (مختصر توقف کے بعد دائیں اور بائیں سلام پھیریں)\nتم پر سلامتی ہو اور اللہ کی رحمت ہو۔",
            english = "Allah is the Greatest. Pause briefly without reciting any dua, then turn the head to the right and say 'As-salamu alaykum wa rahmatullah', then turn the head to the left and repeat (releasing hands on Salam per Hanafi practice).",
            instructions = "Jurisprudential Note: Hanafi school says two Salams (right and left) after the 4th Takbeer with no dua in between. (Shafi'i/Maliki often conclude with one Salam to the right.)",
            reference = "Al-Hidayah; Sunan al-Bayhaqi"
        )
    )
}
