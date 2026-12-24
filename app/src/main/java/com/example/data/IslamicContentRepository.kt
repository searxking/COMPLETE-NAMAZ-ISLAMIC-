package com.example.data

import com.example.domain.model.DuaItem
import com.example.domain.model.FavoriteEntry
import com.example.domain.model.GlossaryTerm
import com.example.domain.model.JanazaStep
import com.example.domain.model.KalmaItem
import com.example.domain.model.NamazRuleGroup
import com.example.domain.model.NamazStep
import com.example.domain.model.PrayerCategory
import com.example.domain.model.PrayerGuide
import com.example.domain.model.PurificationGuide
import com.example.domain.model.TasbeehPreset

/**
 * Single offline repository exposing all Islamic educational content.
 * Zero network calls, zero external APIs.
 */
class IslamicContentRepository {

    fun getAllPrayers(): List<PrayerGuide> = PrayersCatalogData.allPrayers

    fun getPrayersByCategory(category: PrayerCategory): List<PrayerGuide> =
        PrayersCatalogData.allPrayers.filter { it.category == category }

    fun getPrayerById(id: String): PrayerGuide? = PrayersCatalogData.byId[id]

    fun getStepsForPrayer(prayerId: String): List<NamazStep> {
        val prayer = PrayersCatalogData.byId[prayerId] ?: return NamazStepsData.allSteps
        return NamazStepsData.getSteps(prayer.stepIds)
    }

    fun getAllNamazSteps(): List<NamazStep> = NamazStepsData.allSteps

    fun getNamazRuleGroups(): List<NamazRuleGroup> = PrayersCatalogData.ruleGroups

    fun getSixKalmas(): List<KalmaItem> = KalmasAndJanazaData.sixKalmas

    fun getJanazaSteps(): List<JanazaStep> = KalmasAndJanazaData.janazaSteps

    fun getPurificationGuides(): List<PurificationGuide> = PurificationAndDuasData.purificationGuides

    fun getAllDuas(): List<DuaItem> = PurificationAndDuasData.duas

    fun getDuaCategories(): List<String> =
        listOf("All") + PurificationAndDuasData.duas.map { it.category }.distinct()

    fun getTasbeehPresets(): List<TasbeehPreset> = PurificationAndDuasData.tasbeehPresets

    fun getGlossaryTerms(): List<GlossaryTerm> = PurificationAndDuasData.glossaryTerms

    fun resolveFavorites(favoriteIds: Set<String>): List<FavoriteEntry> {
        if (favoriteIds.isEmpty()) return emptyList()
        val entries = mutableListOf<FavoriteEntry>()
        favoriteIds.forEach { id ->
            PrayersCatalogData.byId[id]?.let {
                entries.add(FavoriteEntry(id, "Namaz", it.title, it.totalSummary, "prayer/$id"))
            }
            KalmasAndJanazaData.sixKalmas.firstOrNull { it.id == id }?.let {
                entries.add(FavoriteEntry(id, "Kalma", it.title, it.urduTitle, "kalmas"))
            }
            PurificationAndDuasData.duas.firstOrNull { it.id == id }?.let {
                entries.add(FavoriteEntry(id, "Dua", it.title, it.category, "duas"))
            }
            PurificationAndDuasData.purificationGuides.firstOrNull { it.id == id }?.let {
                entries.add(FavoriteEntry(id, "Purity", it.title, it.summary, "purification"))
            }
        }
        return entries
    }
}
