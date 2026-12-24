package com.example.domain.model

/**
 * Core immutable domain models for Complete Namaz – Islamic Guide.
 * 100% offline local data schema following Hanafi jurisprudence with clear comparative notes.
 */

enum class NamazRuling(val label: String, val urduLabel: String) {
    FARD("Fard (Obligatory)", "فرض"),
    WAJIB("Wajib (Necessary)", "واجب"),
    SUNNAH("Sunnah (Prophetic)", "سنت"),
    NAFL("Nafl (Voluntary)", "نفل")
}

enum class NamazPosture {
    NIYYAT,
    TAKBEER_STAND,
    QIYAM_FOLDED,
    RUKU,
    QAUMAH,
    SAJDAH,
    JALSA,
    TASHAHHUD,
    SALAM,
    DUA_RAISE_HANDS
}

enum class PrayerCategory(val title: String) {
    DAILY("Five Daily"),
    RAKATS("By Rakats"),
    SPECIAL("Special & Voluntary"),
    GENDER("Men & Women")
}

enum class ThemeMode(val label: String) {
    LIGHT("Light"),
    DARK("Dark"),
    SYSTEM("System")
}

enum class PrayerGender(val label: String) {
    MEN("Men's Posture"),
    WOMEN("Women's Posture")
}

enum class PrimaryLanguage(val label: String) {
    ENGLISH("English"),
    URDU("اردو"),
    ROMAN_URDU("Roman Urdu")
}

data class NamazStep(
    val id: String,
    val stepNumber: Int,
    val title: String,
    val urduTitle: String,
    val posture: NamazPosture,
    val ruling: NamazRuling,
    val arabic: String,
    val romanUrdu: String,
    val urdu: String,
    val english: String,
    val instructionMen: String,
    val instructionWomen: String,
    val repeatCount: String? = null,
    val reference: String
)

data class RakatRow(
    val label: String,
    val count: Int,
    val ruling: NamazRuling,
    val note: String
)

data class PrayerGuide(
    val id: String,
    val title: String,
    val urduTitle: String,
    val category: PrayerCategory,
    val totalSummary: String,
    val timeWindow: String,
    val overview: String,
    val niyyatArabicNote: String,
    val breakdown: List<RakatRow>,
    val stepIds: List<String>,
    val keyRules: List<String>,
    val fiqhNote: String,
    val reference: String
)

data class NamazRuleGroup(
    val id: String,
    val title: String,
    val urduTitle: String,
    val subtitle: String,
    val items: List<RuleItem>
)

data class RuleItem(
    val number: Int,
    val title: String,
    val urdu: String,
    val explanation: String,
    val reference: String? = null
)

data class KalmaItem(
    val id: String,
    val number: Int,
    val title: String,
    val urduTitle: String,
    val arabic: String,
    val romanUrdu: String,
    val urdu: String,
    val english: String,
    val explanation: String,
    val note: String
)

data class JanazaStep(
    val id: String,
    val stepNumber: Int,
    val title: String,
    val urduTitle: String,
    val ruling: NamazRuling,
    val arabic: String,
    val romanUrdu: String,
    val urdu: String,
    val english: String,
    val instructions: String,
    val reference: String
)

data class PurificationGuide(
    val id: String,
    val title: String,
    val urduTitle: String,
    val summary: String,
    val fardItems: List<String>,
    val sunnahSteps: List<PurificationStep>,
    val nullifiers: List<String>,
    val reference: String
)

data class PurificationStep(
    val number: Int,
    val title: String,
    val urduTitle: String,
    val detail: String,
    val isFard: Boolean = false
)

data class DuaItem(
    val id: String,
    val category: String,
    val title: String,
    val urduTitle: String,
    val arabic: String,
    val romanUrdu: String,
    val urdu: String,
    val english: String,
    val benefitOrNote: String,
    val reference: String
)

data class TasbeehPreset(
    val id: String,
    val title: String,
    val arabic: String,
    val romanUrdu: String,
    val meaning: String,
    val defaultTarget: Int,
    val reference: String
)

data class GlossaryTerm(
    val id: String,
    val term: String,
    val urduTerm: String,
    val category: String,
    val definition: String
)

data class FavoriteEntry(
    val id: String,
    val type: String,
    val title: String,
    val subtitle: String,
    val route: String
)

data class UserSettings(
    val onboardingCompleted: Boolean = false,
    val themeMode: ThemeMode = ThemeMode.LIGHT,
    val primaryLanguage: PrimaryLanguage = PrimaryLanguage.ENGLISH,
    val prayerGender: PrayerGender = PrayerGender.MEN,
    val showArabic: Boolean = true,
    val showUrdu: Boolean = true,
    val showRomanUrdu: Boolean = true,
    val showEnglish: Boolean = true,
    val fontScale: Float = 1.0f,
    val hapticFeedback: Boolean = true,
    val favoriteIds: Set<String> = emptySet(),
    val tasbeehPresetId: String = "subhanallah",
    val tasbeehCount: Int = 0,
    val tasbeehTarget: Int = 33,
    val tasbeehLifetimeTotal: Int = 0
)
