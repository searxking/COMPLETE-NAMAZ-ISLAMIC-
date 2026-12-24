package com.example.navigation

/**
 * Navigation routes for Complete Namaz – Islamic Guide.
 */
object AppRoutes {
    const val HOME = "home"
    const val NAMAZ = "namaz"
    const val PRAYER_DETAIL = "prayer/{prayerId}"
    const val NAMAZ_RULES = "namaz_rules"
    const val KALMAS = "kalmas"
    const val JANAZA = "janaza"
    const val PURIFICATION = "purification"
    const val DUAS = "duas"
    const val TASBEEH = "tasbeeh"
    const val GLOSSARY = "glossary"
    const val FAVORITES = "favorites"
    const val SETTINGS = "settings"

    fun prayerDetail(prayerId: String): String = "prayer/$prayerId"

    val bottomNavRoutes = setOf(HOME, NAMAZ, KALMAS, DUAS, TASBEEH)
}
