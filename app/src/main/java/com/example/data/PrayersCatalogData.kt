package com.example.data

import com.example.domain.model.NamazRuling
import com.example.domain.model.NamazRuleGroup
import com.example.domain.model.PrayerCategory
import com.example.domain.model.PrayerGuide
import com.example.domain.model.RakatRow
import com.example.domain.model.RuleItem

/**
 * Complete catalog of Namaz prayer guides (Hanafi method) covering:
 * - Five Daily Prayers (Fajr, Zuhr, Asr, Maghrib, Isha)
 * - 2, 3, and 4 Rakat guides
 * - Farz, Sunnah, Witr, Nafl, Tahajjud, Ishraq & Chasht, Jumu'ah, Eid
 * - Men's & Women's prayer guides
 * - Sharaait, Farz, Wajibat, Sunnatein, and Mufsidat
 */
object PrayersCatalogData {

    private val twoRakatSteps = listOf(
        "niyyat", "takbeer_tahreema", "sana", "taawwuz", "tasmiyah",
        "surah_fatihah", "additional_surah", "ruku", "qaumah", "sajdah_1",
        "jalsa", "sajdah_2", "tashahhud", "durood_ibrahimi", "dua_masura", "salam"
    )

    private val threeRakatWitrSteps = listOf(
        "niyyat", "takbeer_tahreema", "sana", "taawwuz", "tasmiyah",
        "surah_fatihah", "additional_surah", "ruku", "qaumah", "sajdah_1",
        "jalsa", "sajdah_2", "tashahhud", "dua_qunoot", "durood_ibrahimi",
        "dua_masura", "salam"
    )

    private val fullFourRakatSteps = listOf(
        "niyyat", "takbeer_tahreema", "sana", "taawwuz", "tasmiyah",
        "surah_fatihah", "additional_surah", "ruku", "qaumah", "sajdah_1",
        "jalsa", "sajdah_2", "tashahhud", "durood_ibrahimi", "dua_masura", "salam"
    )

    val allPrayers: List<PrayerGuide> = listOf(
        // === FIVE DAILY PRAYERS ===
        PrayerGuide(
            id = "fajr",
            title = "Fajr (Dawn Prayer)",
            urduTitle = "نمازِ فجر",
            category = PrayerCategory.DAILY,
            totalSummary = "4 Rakats (2 Sunnah + 2 Farz)",
            timeWindow = "True dawn (Subh Sadiq) until just before sunrise",
            overview = "Fajr opens the Muslim day with light and tranquility. Its two Sunnah Mu'akkadah rakats carry immense prophetic emphasis, followed by two obligatory Farz rakats.",
            niyyatArabicNote = "Intend: '2 rakats Sunnah/Farz of Fajr for Allah, facing the Qiblah.'",
            breakdown = listOf(
                RakatRow("Sunnah Mu'akkadah", 2, NamazRuling.SUNNAH, "Recite Surah Al-Fatihah + Surah in both rakats silently."),
                RakatRow("Farz", 2, NamazRuling.FARD, "Imam recites aloud in congregation; silent if praying alone or as woman.")
            ),
            stepIds = twoRakatSteps,
            keyRules = listOf(
                "Perform 2 Sunnah before the 2 Farz.",
                "Do not perform any Nafl prayer after Fajr Farz until after sunrise.",
                "If arriving as the Imam begins Farz, join the Farz directly unless you are certain you can catch the second rakat after quickly praying Sunnah."
            ),
            fiqhNote = "Hanafi method: Reciting Surah Al-Fatihah + an additional Surah is Wajib in all rakats of Sunnah and Farz Fajr.",
            reference = "Sahih Muslim 725; Al-Hidayah"
        ),
        PrayerGuide(
            id = "zuhr",
            title = "Zuhr (Midday Prayer)",
            urduTitle = "نمازِ ظہر",
            category = PrayerCategory.DAILY,
            totalSummary = "12 Rakats (4 Sunnah + 4 Farz + 2 Sunnah + 2 Nafl)",
            timeWindow = "After solar zenith (Zawal) until shadow reaches 2× object length (Hanafi)",
            overview = "Zuhr pauses the busy midday to reconnect with Allah. It comprises twelve rakats including four emphasized Sunnah before Farz and two after Farz.",
            niyyatArabicNote = "Intend each unit separately: '4 Sunnah', '4 Farz', '2 Sunnah', '2 Nafl' of Zuhr.",
            breakdown = listOf(
                RakatRow("Sunnah Mu'akkadah", 4, NamazRuling.SUNNAH, "Recite Fatihah + Surah in ALL 4 rakats; after 2nd rakat sit for Tashahhud only."),
                RakatRow("Farz", 4, NamazRuling.FARD, "Silent recitation. Fatihah + Surah in rakats 1 & 2; Fatihah only in rakats 3 & 4."),
                RakatRow("Sunnah Mu'akkadah", 2, NamazRuling.SUNNAH, "Recite Fatihah + Surah in both rakats."),
                RakatRow("Nafl (Optional)", 2, NamazRuling.NAFL, "Voluntary reward-bearing concluding rakats.")
            ),
            stepIds = fullFourRakatSteps,
            keyRules = listOf(
                "Do NOT pray during zenith (Zawal) when the sun is directly overhead.",
                "In the first sitting (Qa'dah Ula) of 4-rakat prayers, recite Tashahhud only and stand up saying 'Allahu Akbar'.",
                "In Hanafi fiqh, Zuhr time ends when an object's shadow becomes twice its height (plus midday shadow); Shafi'i/Maliki/Hanbali hold one times."
            ),
            fiqhNote = "In 4-rakat Sunnah Mu'akkadah, all 4 rakats have Fatihah + Surah. In 4-rakat Farz, only rakats 1 & 2 have an additional Surah.",
            reference = "Jami at-Tirmidhi 428; Nur al-Idah"
        ),
        PrayerGuide(
            id = "asr",
            title = "Asr (Afternoon Prayer)",
            urduTitle = "نمازِ عصر",
            category = PrayerCategory.DAILY,
            totalSummary = "8 Rakats (4 Sunnah Ghair Mu'akkadah + 4 Farz)",
            timeWindow = "End of Zuhr time until sunset (avoid delaying until sun turns pale)",
            overview = "Asr is highlighted in the Quran as the 'Middle Prayer' (Salat al-Wusta). It has four optional Sunnah Ghair Mu'akkadah followed by four obligatory Farz rakats.",
            niyyatArabicNote = "Intend: '4 Sunnah Ghair Mu'akkadah' (optional) or '4 Farz of Asr'.",
            breakdown = listOf(
                RakatRow("Sunnah Ghair Mu'akkadah", 4, NamazRuling.SUNNAH, "Highly rewarding optional prayer; recite Durood & Dua after Tashahhud in 2nd rakat too."),
                RakatRow("Farz", 4, NamazRuling.FARD, "Silent recitation. Fatihah + Surah in rakats 1 & 2; Fatihah only in rakats 3 & 4.")
            ),
            stepIds = fullFourRakatSteps,
            keyRules = listOf(
                "No Nafl prayers are offered after Asr Farz until after Maghrib sunset.",
                "In 4-rakat Sunnah Ghair Mu'akkadah (Hanafi), it is recommended to read Durood-e-Ibrahimi in the 2nd rakat sitting, then start the 3rd rakat with Sana, Ta'awwuz, and Tasmiyah."
            ),
            fiqhNote = "Hanafi note: Asr begins at Mithlayn (two shadow lengths). Always verify local mosque timetables aligned to your followed school.",
            reference = "Surah Al-Baqarah 2:238; Sunan Abi Dawud 1271"
        ),
        PrayerGuide(
            id = "maghrib",
            title = "Maghrib (Sunset Prayer)",
            urduTitle = "نمازِ مغرب",
            category = PrayerCategory.DAILY,
            totalSummary = "7 Rakats (3 Farz + 2 Sunnah + 2 Nafl)",
            timeWindow = "Immediately after sunset until twilight (Shafaq) disappears",
            overview = "Maghrib should be prayed promptly after sunset. It contains three obligatory Farz rakats, two emphasized Sunnah rakats, and two optional Nafl rakats.",
            niyyatArabicNote = "Intend: '3 Farz of Maghrib' first, followed by '2 Sunnah' and '2 Nafl'.",
            breakdown = listOf(
                RakatRow("Farz", 3, NamazRuling.FARD, "Imam recites aloud in rakats 1 & 2 (Fatihah + Surah); rakat 3 has Fatihah silently only."),
                RakatRow("Sunnah Mu'akkadah", 2, NamazRuling.SUNNAH, "Prayed immediately after Farz; Fatihah + Surah in both."),
                RakatRow("Nafl (Optional)", 2, NamazRuling.NAFL, "Voluntary rakats for extra reward.")
            ),
            stepIds = fullFourRakatSteps,
            keyRules = listOf(
                "Stand promptly for Maghrib after sunset without unnecessary delay.",
                "In the 2nd rakat of Farz, sit for Qa'dah Ula (Tashahhud only), then rise for the 3rd rakat.",
                "In the 3rd rakat of Farz, recite Surah Al-Fatihah silently without an additional Surah."
            ),
            fiqhNote = "For the Imam, rakats 1 & 2 are audible; rakat 3 is silent. Solo women recite all 3 rakats silently.",
            reference = "Sahih al-Bukhari 559; Nur al-Idah"
        ),
        PrayerGuide(
            id = "isha",
            title = "Isha (Night Prayer)",
            urduTitle = "نمازِ عشاء",
            category = PrayerCategory.DAILY,
            totalSummary = "17 Rakats (4 Sunnah + 4 Farz + 2 Sunnah + 2 Nafl + 3 Witr + 2 Nafl)",
            timeWindow = "Disappearance of twilight until true dawn (Subh Sadiq)",
            overview = "Isha closes the day's obligatory prayers and concludes with the highly emphasized 3-rakat Witr prayer containing Dua-e-Qunoot.",
            niyyatArabicNote = "Intend each unit separately, culminating in '3 Witr Wajib'.",
            breakdown = listOf(
                RakatRow("Sunnah Ghair Mu'akkadah", 4, NamazRuling.SUNNAH, "Recommended before Farz; read Durood in 2nd sitting."),
                RakatRow("Farz", 4, NamazRuling.FARD, "Rakats 1 & 2 aloud in congregation; rakats 3 & 4 silent (Fatihah only)."),
                RakatRow("Sunnah Mu'akkadah", 2, NamazRuling.SUNNAH, "Emphasized Sunnah after Farz."),
                RakatRow("Nafl", 2, NamazRuling.NAFL, "Voluntary rakats before Witr."),
                RakatRow("Witr (Hanafi Wajib)", 3, NamazRuling.WAJIB, "Includes Takbeer & Dua-e-Qunoot in 3rd rakat before Ruku."),
                RakatRow("Nafl", 2, NamazRuling.NAFL, "Optional sitting/standing Nafl after Witr.")
            ),
            stepIds = threeRakatWitrSteps,
            keyRules = listOf(
                "In Hanafi fiqh, Witr is Wajib and prayed as 3 connected rakats with ONE Salam at the end.",
                "In the 3rd rakat of Witr, after Fatihah + Surah, raise hands saying 'Allahu Akbar', fold them, and read Dua-e-Qunoot.",
                "If you intend to wake for Tahajjud, you may delay Witr until after Tahajjud."
            ),
            fiqhNote = "Difference of opinion: Hanafi school treats Witr as Wajib (3 continuous rakats); Shafi'i/Hanbali treat it as Sunnah Mu'akkadah (often 2 + 1).",
            reference = "Sahih Muslim 746; Sunan Abi Dawud 1418; Al-Hidayah"
        ),

        // === BY RAKAT COUNT ===
        PrayerGuide(
            id = "two_rakat",
            title = "Complete 2 Rakat Namaz",
            urduTitle = "مکمل دو رکعت نماز",
            category = PrayerCategory.RAKATS,
            totalSummary = "Single sitting at end of 2nd rakat",
            timeWindow = "Applies to Fajr Farz, Fajr/Zuhr/Maghrib/Isha Sunnah, Jumu'ah, Eid, and 2-rakat Nafl",
            overview = "The foundational building block of Islamic prayer. Complete both rakats continuously, concluding with one sitting (Qa'dah Akhirah) and Salam.",
            niyyatArabicNote = "Specify exact prayer name, ruling, and '2 rakats'.",
            breakdown = listOf(
                RakatRow("Rakat 1", 1, NamazRuling.FARD, "Niyyat → Takbeer → Sana → Ta'awwuz → Tasmiyah → Fatihah → Surah → Ruku → Qaumah → 2 Sajdahs."),
                RakatRow("Rakat 2", 1, NamazRuling.FARD, "Stand up → Tasmiyah → Fatihah → Surah → Ruku → Qaumah → 2 Sajdahs → Tashahhud → Durood → Dua → Salam.")
            ),
            stepIds = twoRakatSteps,
            keyRules = listOf(
                "Sana and Ta'awwuz are recited ONLY in Rakat 1.",
                "Do NOT say Salam after Rakat 1; rise immediately from the second Sajdah saying 'Allahu Akbar'.",
                "In Rakat 2 after the second Sajdah, remain seated for Tashahhud, Durood, Dua, and Salam."
            ),
            fiqhNote = "Master this 2-rakat sequence first—it makes 3- and 4-rakat prayers effortless.",
            reference = "Sahih al-Bukhari 757; Nur al-Idah"
        ),
        PrayerGuide(
            id = "three_rakat",
            title = "Complete 3 Rakat Namaz",
            urduTitle = "مکمل تین رکعت نماز",
            category = PrayerCategory.RAKATS,
            totalSummary = "Two sittings (Qa'dah Ula after 2nd + Final after 3rd)",
            timeWindow = "Applies to Maghrib Farz and Witr Wajib",
            overview = "In a 3-rakat prayer, you sit after the 2nd rakat for Tashahhud ONLY, then stand for the 3rd rakat. Note the difference between Maghrib Farz and Witr.",
            niyyatArabicNote = "Specify '3 Farz of Maghrib' or '3 Witr Wajib'.",
            breakdown = listOf(
                RakatRow("Rakats 1 & 2", 2, NamazRuling.FARD, "Fatihah + Surah in both. Sit after 2nd rakat for Tashahhud ONLY."),
                RakatRow("Rakat 3 (Maghrib)", 1, NamazRuling.FARD, "Recite Fatihah ONLY (no extra Surah), then Ruku, Qaumah, 2 Sajdahs, final sitting & Salam."),
                RakatRow("Rakat 3 (Witr)", 1, NamazRuling.WAJIB, "Recite Fatihah + Surah → raise hands saying Allahu Akbar → Dua-e-Qunoot → Ruku → Qaumah → 2 Sajdahs → final sitting & Salam.")
            ),
            stepIds = threeRakatWitrSteps,
            keyRules = listOf(
                "Do NOT recite Durood-e-Ibrahimi in the first sitting (Qa'dah Ula); stop after Tashahhud and rise.",
                "In Maghrib Rakat 3, do not add a Surah after Fatihah.",
                "In Witr Rakat 3, adding a Surah and reciting Dua-e-Qunoot are both Wajib (Hanafi)."
            ),
            fiqhNote = "If you accidentally skip Qa'dah Ula in a 3- or 4-rakat prayer and fully stand, complete the prayer with Sajdah Sahw at the end.",
            reference = "Al-Hidayah; Sahih al-Bukhari 828"
        ),
        PrayerGuide(
            id = "four_rakat",
            title = "Complete 4 Rakat Namaz",
            urduTitle = "مکمل چار رکعت نماز",
            category = PrayerCategory.RAKATS,
            totalSummary = "Two sittings (after Rakat 2 and Rakat 4)",
            timeWindow = "Applies to Zuhr, Asr, and Isha 4-rakat Farz and Sunnah prayers",
            overview = "Follow the exact pattern of 2 rakats, pause in Qa'dah Ula for Tashahhud, then complete Rakats 3 and 4 finishing with Durood, Dua, and Salam.",
            niyyatArabicNote = "Specify whether 4 Farz, 4 Sunnah Mu'akkadah, or 4 Sunnah Ghair Mu'akkadah.",
            breakdown = listOf(
                RakatRow("Rakats 1 & 2", 2, NamazRuling.FARD, "Full recitation: Fatihah + Surah in both rakats."),
                RakatRow("First Sitting", 0, NamazRuling.WAJIB, "Tashahhud ONLY in Farz & Sunnah Mu'akkadah. (Read Durood in Ghair Mu'akkadah/Nafl.)"),
                RakatRow("Rakats 3 & 4", 2, NamazRuling.FARD, "Farz: Fatihah only. Sunnah/Nafl: Fatihah + additional Surah in both."),
                RakatRow("Final Sitting", 0, NamazRuling.FARD, "Tashahhud + Durood-e-Ibrahimi + Dua + Salam.")
            ),
            stepIds = fullFourRakatSteps,
            keyRules = listOf(
                "Key difference: In 4-rakat Farz, rakats 3 & 4 have ONLY Surah Al-Fatihah. In 4-rakat Sunnah/Nafl, rakats 3 & 4 include an additional Surah too.",
                "Always sit calmly for Qa'dah Ula and Qa'dah Akhirah (resting peacefully in each posture)."
            ),
            fiqhNote = "In 4-rakat Sunnah Ghair Mu'akkadah (like Asr/Isha initial Sunnah) and 4-rakat Nafl, treat each pair similarly to 2 rakats by reading Sana in Rakat 3 as well (Hanafi).",
            reference = "Nur al-Idah; Sahih Muslim 451"
        ),

        // === SPECIAL & VOLUNTARY ===
        PrayerGuide(
            id = "farz_guide",
            title = "Understanding Farz Namaz",
            urduTitle = "فرض نماز کی وضاحت",
            category = PrayerCategory.SPECIAL,
            totalSummary = "Obligatory — 17 Farz rakats daily",
            timeWindow = "Fajr (2) + Zuhr (4) + Asr (4) + Maghrib (3) + Isha (4) = 17 daily",
            overview = "Farz (obligatory) prayers are directly commanded in the Quran and established with absolute certainty. Performing them on time is a pillar of Islam; neglecting one intentionally is a major sin requiring repentance and Qaza (make-up).",
            niyyatArabicNote = "Intend Farz explicitly (e.g., '4 Farz of Zuhr').",
            breakdown = listOf(
                RakatRow("Fajr Farz", 2, NamazRuling.FARD, "Congregation aloud"),
                RakatRow("Zuhr Farz", 4, NamazRuling.FARD, "Silent"),
                RakatRow("Asr Farz", 4, NamazRuling.FARD, "Silent"),
                RakatRow("Maghrib Farz", 3, NamazRuling.FARD, "First 2 aloud, 3rd silent"),
                RakatRow("Isha Farz", 4, NamazRuling.FARD, "First 2 aloud, 3rd & 4th silent")
            ),
            stepIds = twoRakatSteps,
            keyRules = listOf(
                "For men, praying the five Farz prayers in congregation (Jama'ah) at the mosque is Sunnah Mu'akkadah (strongly emphasized).",
                "Missed Farz prayers must be made up (Qaza).",
                "If following an Imam, Hanafi followers remain silent during Quran recitation and say 'Rabbana wa lakal-hamd' after Ruku."
            ),
            fiqhNote = "Clearly distinguish Farz (obligatory) from Wajib (necessary, Hanafi category), Sunnah (prophetic practice), and Nafl (voluntary).",
            reference = "Surah An-Nisa 4:103; Sahih al-Bukhari 528"
        ),
        PrayerGuide(
            id = "sunnah_guide",
            title = "Sunnah & Nafl Guide",
            urduTitle = "سنت اور نفل نمازیں",
            category = PrayerCategory.SPECIAL,
            totalSummary = "Sunnah Mu'akkadah (12 daily) + Ghair Mu'akkadah + Nafl",
            timeWindow = "Before and after the daily Farz prayers",
            overview = "Sunnah Mu'akkadah prayers are the 12 daily rakats consistently practiced by the Prophet ﷺ (2 before Fajr, 4 before & 2 after Zuhr, 2 after Maghrib, 2 after Isha). Nafl prayers are entirely voluntary for closeness to Allah.",
            niyyatArabicNote = "Intend 'Sunnah' or 'Nafl' prayer explicitly.",
            breakdown = listOf(
                RakatRow("Before Fajr", 2, NamazRuling.SUNNAH, "Most emphasized Sunnah"),
                RakatRow("Before Zuhr", 4, NamazRuling.SUNNAH, "Mu'akkadah"),
                RakatRow("After Zuhr", 2, NamazRuling.SUNNAH, "Mu'akkadah"),
                RakatRow("After Maghrib", 2, NamazRuling.SUNNAH, "Mu'akkadah"),
                RakatRow("After Isha", 2, NamazRuling.SUNNAH, "Mu'akkadah")
            ),
            stepIds = twoRakatSteps,
            keyRules = listOf(
                "The Prophet ﷺ said whoever prays 12 Sunnah rakats daily will have a house built for them in Paradise (Sahih Muslim 728).",
                "Sunnah Ghair Mu'akkadah (4 before Asr, 4 before Isha) bring immense reward if prayed.",
                "Nafl can be prayed in sets of 2 or 4 rakats at any permissible (non-Makruh) time."
            ),
            fiqhNote = "Leaving Sunnah Mu'akkadah habitually without excuse is blameworthy; leaving Nafl carries no sin.",
            reference = "Sahih Muslim 728; Jami at-Tirmidhi 415"
        ),
        PrayerGuide(
            id = "witr",
            title = "Witr Namaz (Hanafi Method)",
            urduTitle = "نمازِ وتر",
            category = PrayerCategory.SPECIAL,
            totalSummary = "3 Connected Rakats with Dua-e-Qunoot",
            timeWindow = "After Isha Farz until just before true dawn (Subh Sadiq)",
            overview = "Witr means 'odd-numbered'. In the Hanafi school, Witr is Wajib and consists of three connected rakats ending with one Salam and featuring Dua-e-Qunoot in the 3rd rakat.",
            niyyatArabicNote = "Intend: '3 rakats Witr Wajib for Allah, facing the Qiblah.'",
            breakdown = listOf(
                RakatRow("Rakats 1 & 2", 2, NamazRuling.WAJIB, "Fatihah + Surah in both. Sit after 2nd rakat for Tashahhud only."),
                RakatRow("Rakat 3", 1, NamazRuling.WAJIB, "Fatihah + Surah → raise hands saying Allahu Akbar → Dua-e-Qunoot → Ruku → 2 Sajdahs → Final Sitting & Salam.")
            ),
            stepIds = threeRakatWitrSteps,
            keyRules = listOf(
                "Saying 'Allahu Akbar' and raising hands before Dua-e-Qunoot is Wajib in Hanafi Witr.",
                "If someone does not yet memorize Dua-e-Qunoot, they may recite 'Rabbana atina fid-dunya hasanatan...' or say 'Allahummaghfir li' three times until memorized.",
                "If missed due to sleep, make up (Qaza) Witr in Hanafi fiqh."
            ),
            fiqhNote = "Hanafi: 3 connected rakats, Wajib, Qunoot BEFORE Ruku. Shafi'i: commonly 2 + 1, Sunnah Mu'akkadah, Qunoot in second half of Ramadan.",
            reference = "Sunan Abi Dawud 1418; Al-Hidayah"
        ),
        PrayerGuide(
            id = "tahajjud",
            title = "Tahajjud (Night Vigil)",
            urduTitle = "نمازِ تہجد",
            category = PrayerCategory.SPECIAL,
            totalSummary = "2 to 8+ Rakats (prayed in pairs of 2)",
            timeWindow = "Final third of the night after sleeping, before Fajr true dawn",
            overview = "Tahajjud is the most virtuous voluntary prayer after the obligatory prayers—a quiet spiritual conversation with Allah during the blessed last third of the night.",
            niyyatArabicNote = "Intend: '2 rakats Nafl of Tahajjud for Allah.'",
            breakdown = listOf(
                RakatRow("Standard Practice", 8, NamazRuling.NAFL, "Prayed as 4 sets of 2 rakats (2+2+2+2). Even 2 or 4 rakats earn immense reward."),
                RakatRow("Witr (if delayed)", 3, NamazRuling.WAJIB, "Pray Witr after Tahajjud if you did not pray it after Isha.")
            ),
            stepIds = twoRakatSteps,
            keyRules = listOf(
                "Ideally prayed after waking from a short sleep following Isha.",
                "Lengthen Qiyam (standing), Ruku, and Sajdah calmly with heartfelt supplication.",
                "Allah descends in majesty in the last third of the night answering callers (Sahih al-Bukhari 1145)."
            ),
            fiqhNote = "If unsure you will wake up, pray Witr after Isha and still pray Tahajjud if you wake—do NOT repeat Witr.",
            reference = "Surah Al-Isra 17:79; Sahih al-Bukhari 1145"
        ),
        PrayerGuide(
            id = "ishraq_chasht",
            title = "Ishraq & Chasht (Duha)",
            urduTitle = "نمازِ اشراق و چاشت",
            category = PrayerCategory.SPECIAL,
            totalSummary = "2 to 4 (Ishraq) • 2 to 12 (Chasht / Duha)",
            timeWindow = "Ishraq: ~15–20 mins after sunrise • Chasht: mid-morning before Zawal",
            overview = "Ishraq and Chasht are blessed morning Nafl prayers bringing spiritual freshness, gratitude for every joint of the body, and barakah in sustenance.",
            niyyatArabicNote = "Intend '2 rakats Nafl of Ishraq' or '2/4 rakats Nafl of Chasht (Duha)'.",
            breakdown = listOf(
                RakatRow("Ishraq", 2, NamazRuling.NAFL, "Best after staying in zikr from Fajr until ~15–20 min past sunrise (up to 4 rakats)."),
                RakatRow("Chasht (Duha)", 4, NamazRuling.NAFL, "2 to 12 rakats in sets of 2 or 4 during mid-morning until ~10 min before Zuhr Zawal.")
            ),
            stepIds = twoRakatSteps,
            keyRules = listOf(
                "Never pray directly as the sun is rising; wait ~15–20 minutes until it rises above a spear's height.",
                "Praying two rakats of Duha fulfills the charity due for every joint of the body (Sahih Muslim 720)."
            ),
            fiqhNote = "Both Ishraq and Chasht belong to the broader morning Salat al-Duha window.",
            reference = "Sahih Muslim 720; Jami at-Tirmidhi 586"
        ),
        PrayerGuide(
            id = "jumuah",
            title = "Jumu'ah (Friday Prayer)",
            urduTitle = "نمازِ جمعہ",
            category = PrayerCategory.SPECIAL,
            totalSummary = "14 Rakats (4 Sunnah + 2 Khutbah + 2 Farz + 4 Sunnah + 2 Sunnah + 2 Nafl)",
            timeWindow = "Replaces Zuhr on Friday",
            overview = "Jumu'ah is the weekly congregation of Muslims, obligatory upon free, healthy, resident adult men. The Imam delivers two Arabic sermons (Khutbah) before leading 2 Farz rakats aloud.",
            niyyatArabicNote = "Intend: '2 Farz of Jumu'ah following the Imam.'",
            breakdown = listOf(
                RakatRow("Sunnah Mu'akkadah (Before)", 4, NamazRuling.SUNNAH, "Prayed after first Azan before Khutbah."),
                RakatRow("Two Khutbahs", 0, NamazRuling.FARD, "Listen in complete silence—no talking or praying while Imam speaks."),
                RakatRow("Farz (Aloud in Jama'ah)", 2, NamazRuling.FARD, "Led by Imam aloud."),
                RakatRow("Sunnah Mu'akkadah (After)", 4, NamazRuling.SUNNAH, "Followed by 2 Sunnah & 2 Nafl.")
            ),
            stepIds = twoRakatSteps,
            keyRules = listOf(
                "Taking a bath (Ghusl), wearing clean clothes, trimming nails, and using perfume (for men) are Sunnah on Friday.",
                "Women and excused travelers pray regular Zuhr (not Jumu'ah), though they may attend if attending a mosque.",
                "Recite Surah Al-Kahf and send abundant Durood upon the Prophet ﷺ."
            ),
            fiqhNote = "Hanafi: Talking, eating, or initiating Sunnah prayer while the Imam delivers the Khutbah is prohibited.",
            reference = "Surah Al-Jumu'ah 62:9; Sahih al-Bukhari 877"
        ),
        PrayerGuide(
            id = "eid",
            title = "Eid Namaz (Hanafi Method)",
            urduTitle = "نمازِ عیدین",
            category = PrayerCategory.SPECIAL,
            totalSummary = "2 Wajib Rakats with 6 Extra Takbeers + Khutbah",
            timeWindow = "After sunrise (~20 min) until before midday Zawal on Eid-ul-Fitr & Eid-ul-Adha",
            overview = "Eid prayer is a joyful communal expression of gratitude led by an Imam with six additional Takbeers across the two rakats, followed by two sermons.",
            niyyatArabicNote = "Intend: '2 rakats Wajib of Eid with 6 extra Takbeers, following the Imam.'",
            breakdown = listOf(
                RakatRow("Rakat 1", 1, NamazRuling.WAJIB, "Takbeer-e-Tahreema → Sana → 3 EXTRA Takbeers (raise hands each time, drop hands after 1st & 2nd, fold after 3rd) → Fatihah + Surah → Ruku & 2 Sajdahs."),
                RakatRow("Rakat 2", 1, NamazRuling.WAJIB, "Fatihah + Surah → 3 EXTRA Takbeers (raise hands each time, drop hands) → 4th Takbeer directly into Ruku → complete prayer & Salam."),
                RakatRow("Eid Khutbah", 0, NamazRuling.SUNNAH, "Listen quietly to the two Khutbahs delivered AFTER the prayer.")
            ),
            stepIds = twoRakatSteps,
            keyRules = listOf(
                "There is NO Azan and NO Iqamah for Eid prayer.",
                "On Eid-ul-Fitr, eat an odd number of dates before going; on Eid-ul-Adha, delay eating until after returning if offering Qurbani.",
                "Hanafi method uses 6 extra Takbeers (3 in Rakat 1 before recitation, 3 in Rakat 2 after recitation)."
            ),
            fiqhNote = "Comparison: Hanafi = 6 extra Takbeers (3+3). Shafi'i/Hanbali = 12 extra Takbeers (7+5). Follow the local Imam.",
            reference = "Sunan Abi Dawud 1150; Al-Hidayah"
        ),

        // === MEN & WOMEN ===
        PrayerGuide(
            id = "mens_guide",
            title = "Men's Namaz Guide (Hanafi)",
            urduTitle = "مردوں کی نماز کا طریقہ",
            category = PrayerCategory.GENDER,
            totalSummary = "Sunnah postures tailored for men",
            timeWindow = "Applies across all daily and voluntary prayers",
            overview = "All Fard pillars and recitations are identical for men and women. Certain Sunnah posture details differ in the Hanafi school based on prophetic traditions promoting dignity and natural form.",
            niyyatArabicNote = "Use the Men's Posture toggle in Settings or step viewer.",
            breakdown = listOf(
                RakatRow("Takbeer", 0, NamazRuling.SUNNAH, "Raise hands up to earlobes."),
                RakatRow("Qiyam", 0, NamazRuling.SUNNAH, "Fold hands below the navel, grasping left wrist."),
                RakatRow("Ruku", 0, NamazRuling.SUNNAH, "Back flat and level; grip knees firmly with spread fingers; elbows away from sides."),
                RakatRow("Sajdah", 0, NamazRuling.SUNNAH, "Lift elbows off floor, keep stomach off thighs, toes curled facing Qiblah."),
                RakatRow("Sitting", 0, NamazRuling.SUNNAH, "Sit on flat left foot with right foot upright (Iftirash).")
            ),
            stepIds = twoRakatSteps,
            keyRules = listOf(
                "Keep feet roughly four fingers apart while standing.",
                "Cover Satr properly (navel to below the knees minimum; full modest attire with covered shoulders is Sunnah).",
                "Praying obligatory prayers in mosque congregation is strongly emphasized for men."
            ),
            fiqhNote = "Hanafi fiqh basis: classical Athar of Companions (e.g., Sayyiduna Ali and Ibn Mas'ud) and Sunan collections.",
            reference = "Nur al-Idah; Fatawa Alamgiri"
        ),
        PrayerGuide(
            id = "womens_guide",
            title = "Women's Namaz Guide (Hanafi)",
            urduTitle = "خواتین کی نماز کا طریقہ",
            category = PrayerCategory.GENDER,
            totalSummary = "Modest, compact Sunnah postures (Hanafi)",
            timeWindow = "Applies across all daily and voluntary prayers",
            overview = "Women share every single Fard pillar, Wajib act, and recitation with men. In the Hanafi school, women adopt more compact, concealed postures for added modesty (satr).",
            niyyatArabicNote = "Use the Women's Posture toggle in Settings or step viewer.",
            breakdown = listOf(
                RakatRow("Takbeer", 0, NamazRuling.SUNNAH, "Raise hands only to shoulder level (within scarf/chadar)."),
                RakatRow("Qiyam", 0, NamazRuling.SUNNAH, "Rest right hand gently over left hand on the chest (do not grasp wrist)."),
                RakatRow("Ruku", 0, NamazRuling.SUNNAH, "Moderate bow until hands reach knees; keep fingers together and elbows tucked."),
                RakatRow("Sajdah", 0, NamazRuling.SUNNAH, "Rest forearms softly near the floor/sides, keep torso close to thighs, feet outward to right."),
                RakatRow("Sitting", 0, NamazRuling.SUNNAH, "Rest on left hip with both feet emerging outward to the right side (Tawarruk).")
            ),
            stepIds = twoRakatSteps,
            keyRules = listOf(
                "Women recite softly in ALL prayers (never aloud, even at night).",
                "Ensure full modest covering: only face, hands (to wrists), and feet (per Hanafi ruling) remain uncovered during prayer.",
                "Prayer is exempt during menstruation (Haiz) and post-natal bleeding (Nifas) and is not made up afterward."
            ),
            fiqhNote = "Note on schools: Hanafi distinguishes men's & women's Sunnah postures for modesty; some modern scholars hold both postures are largely similar. All Fard acts are 100% identical.",
            reference = "Sunan al-Bayhaqi 3201; Al-Hidayah; Bahishti Zewar"
        )
    )

    val ruleGroups: List<NamazRuleGroup> = listOf(
        NamazRuleGroup(
            id = "sharaait",
            title = "Namaz ki Sharaait (7 Conditions)",
            urduTitle = "نماز کی شرائط",
            subtitle = "Prerequisites required BEFORE starting prayer",
            items = listOf(
                RuleItem(1, "Taharah (Purity of Body)", "بدن کا پاک ہونا", "Being free from minor impurity (requires Wuzu) and major impurity (requires Ghusl)."),
                RuleItem(2, "Purity of Clothes", "کپڑوں کا پاک ہونا", "Garments must be free from impure substances (Najasah) beyond excused traces."),
                RuleItem(3, "Purity of Place", "جگہ کا پاک ہونا", "The surface touched by feet, knees, hands, nose, and forehead must be clean."),
                RuleItem(4, "Satr-e-Awrat (Covering)", "ستر عورت", "Men: navel to below knees. Women: entire body except face, palms/hands, and feet (Hanafi)."),
                RuleItem(5, "Waqt (Proper Time)", "وقت کا ہونا", "The prayer's valid time window must have entered."),
                RuleItem(6, "Istiqbal-e-Qiblah", "قبلہ رخ ہونا", "Facing the Ka'bah in Makkah as accurately as possible."),
                RuleItem(7, "Niyyat (Intention)", "نیت کرنا", "Sincere intention in the heart specifying the prayer being performed.")
            )
        ),
        NamazRuleGroup(
            id = "faraiz",
            title = "Namaz ke Farz (6 Internal Pillars)",
            urduTitle = "نماز کے فرائض (ارکان)",
            subtitle = "Missing ANY one renders the prayer invalid (must repeat)",
            items = listOf(
                RuleItem(1, "Takbeer-e-Tahreema", "تکبیر تحریمہ", "Opening 'Allahu Akbar' to enter the sacred state of prayer."),
                RuleItem(2, "Qiyam (Standing)", "قیام", "Standing upright for anyone physically able in Farz/Wajib prayers."),
                RuleItem(3, "Qira'at (Quran Recitation)", "قراءت", "Reciting from the Quran (minimum 1 long ayah or 3 short ayahs in Hanafi Fard; Surah Al-Fatihah is Wajib)."),
                RuleItem(4, "Ruku (Bowing)", "رکوع", "Bowing at least until hands can touch the knees."),
                RuleItem(5, "Two Sajdahs (Prostrations)", "دونوں سجدے", "Placing forehead firmly on the ground (with nose per Wajib) twice per rakat."),
                RuleItem(6, "Qa'dah Akhirah", "قعدہ اخیرہ", "Final sitting long enough to recite complete Tashahhud.")
            )
        ),
        NamazRuleGroup(
            id = "wajibat",
            title = "Namaz ke Wajibat (Key Hanafi Duties)",
            urduTitle = "نماز کے واجبات",
            subtitle = "Forgetting requires Sajdah Sahw; intentionally omitting requires repeating",
            items = listOf(
                RuleItem(1, "Reciting Surah Al-Fatihah", "سورہ فاتحہ پڑھنا", "Required in every rakat of Sunnah, Nafl, Witr, and first 2 of Farz."),
                RuleItem(2, "Adding a Surah after Fatihah", "فاتحہ کے ساتھ سورت ملانا", "At least 3 short ayahs or 1 long ayah in first 2 rakats of Farz and all of Sunnah/Witr."),
                RuleItem(3, "Sequence (Tarteeb)", "ترتیب کا خیال", "Performing Qira'at before Ruku, Ruku before Sajdah, etc."),
                RuleItem(4, "Qa'dah Ula", "قعدہ اولیٰ", "First sitting after Rakat 2 in 3- and 4-rakat prayers."),
                RuleItem(5, "Reading Tashahhud in both sittings", "دونوں قعدوں میں التحیات پڑھنا", "Complete Attahiyyat in Qa'dah Ula and Akhirah."),
                RuleItem(6, "Ta'deel-e-Arkan", "تعدیلِ ارکان", "Pausing calmly in Ruku, Qaumah, Sajdah, and Jalsa."),
                RuleItem(7, "Dua-e-Qunoot in Witr", "وتر میں دعائے قنوت", "Reciting Qunoot in the 3rd rakat of Witr."),
                RuleItem(8, "Concluding with Salam", "لفظِ السلام سے نماز ختم کرنا", "Turning right and left saying 'As-salamu alaykum wa rahmatullah'."),
                RuleItem(9, "Audible vs Silent recitation", "جہر اور اخفاء", "Aloud for Imam in Fajr and first 2 of Maghrib/Isha; silent in Zuhr, Asr, etc."),
                RuleItem(10, "Six Extra Takbeers in Eid", "عید کی چھ زائد تکبیریں", "Three in each rakat of Eid prayer.")
            )
        ),
        NamazRuleGroup(
            id = "sunnatein",
            title = "Namaz ki Sunnatein (Selected Key Sunnahs)",
            urduTitle = "نماز کی سنتیں",
            subtitle = "Missing does not break prayer or require Sajdah Sahw, but following earns great reward",
            items = listOf(
                RuleItem(1, "Raising hands in Takbeer", "ہاتھ اٹھانا", "Earlobes for men, shoulders for women."),
                RuleItem(2, "Folding hands in Qiyam", "ہاتھ باندھنا", "Below navel for men, on chest for women (Hanafi)."),
                RuleItem(3, "Reciting Sana, Ta'awwuz & Tasmiyah", "ثناء، تعوذ اور تسمیہ", "Sana & Ta'awwuz in Rakat 1 only; Bismillah before Fatihah in every rakat."),
                RuleItem(4, "Saying 'Ameen' softly", "آہستہ آمین کہنا", "At the end of Surah Al-Fatihah."),
                RuleItem(5, "Tasbeehat in Ruku & Sajdah", "رکوع اور سجدے کی تسبیحات", "Saying Subhana Rabbiyal-Azeem / A'la 3, 5, or 7 times."),
                RuleItem(6, "Saying 'Sami'Allahu liman hamidah'", "قومہ کے کلمات", "Followed by 'Rabbana wa lakal-hamd'."),
                RuleItem(7, "Transition Takbeers", "انتقالی تکبیریں", "Saying 'Allahu Akbar' when moving between postures."),
                RuleItem(8, "Raising index finger in Tashahhud", "تشہد میں انگلی اٹھانا", "At 'La ilaha', lowered at 'illallah'."),
                RuleItem(9, "Durood-e-Ibrahimi & Dua Masura", "درود ابراہیمی اور دعا", "Recited after Tashahhud in the final sitting.")
            )
        ),
        NamazRuleGroup(
            id = "mufsidat",
            title = "Namaz ko Kharab Karne Wali Cheezen",
            urduTitle = "مفسداتِ نماز (نماز توڑنے والی چیزیں)",
            subtitle = "Acts that invalidate the prayer immediately (must restart)",
            items = listOf(
                RuleItem(1, "Speaking deliberately or accidentally", "نماز میں بات کرنا", "Any ordinary worldly speech invalidates prayer."),
                RuleItem(2, "Eating or drinking anything", "کھانا یا پینا", "Even a tiny crumb or sip breaks prayer."),
                RuleItem(3, "Audible laughter (Qahqaha)", "قہقہہ لگا کر ہنسنا", "Breaks both Namaz and Wuzu for adults!"),
                RuleItem(4, "Turning chest away from Qiblah", "سینہ قبلہ سے پھیر لینا", "Turning the chest significantly off-axis without excuse."),
                RuleItem(5, "Excessive unrelated movement (Amal-e-Kaseer)", "عملِ کثیر", "Continuous action that looks to an observer as if one is not praying."),
                RuleItem(6, "Greeting someone or replying to Salam", "سلام کرنا یا جواب دینا", "Replying verbally or gesturing in response to worldly greetings."),
                RuleItem(7, "Breaking Wuzu", "وضو کا ٹوٹ جانا", "Loss of ritual purity during prayer."),
                RuleItem(8, "Major error in Quran changing meaning", "معنی بدلنے والی غلطی", "Severe mispronunciation altering core meaning (Lahn Jali).")
            )
        )
    )

    val byId: Map<String, PrayerGuide> = allPrayers.associateBy { it.id }
}
