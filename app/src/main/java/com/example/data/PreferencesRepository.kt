package com.example.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.floatPreferencesKey
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.core.stringSetPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.domain.model.PrayerGender
import com.example.domain.model.PrimaryLanguage
import com.example.domain.model.ThemeMode
import com.example.domain.model.UserSettings
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map
import java.io.IOException

private val Context.completeNamazDataStore: DataStore<Preferences> by preferencesDataStore(
    name = "complete_namaz_prefs"
)

/**
 * 100% offline local DataStore persistence for user preferences, favorites, and Tasbeeh counts.
 * Uses private app internal storage only—requires zero Android permissions.
 */
class PreferencesRepository(private val context: Context) {

    private object Keys {
        val ONBOARDING_DONE = booleanPreferencesKey("onboarding_done")
        val THEME_MODE = stringPreferencesKey("theme_mode")
        val PRIMARY_LANG = stringPreferencesKey("primary_lang")
        val PRAYER_GENDER = stringPreferencesKey("prayer_gender")
        val SHOW_ARABIC = booleanPreferencesKey("show_arabic")
        val SHOW_URDU = booleanPreferencesKey("show_urdu")
        val SHOW_ROMAN = booleanPreferencesKey("show_roman")
        val SHOW_ENGLISH = booleanPreferencesKey("show_english")
        val FONT_SCALE = floatPreferencesKey("font_scale")
        val HAPTIC = booleanPreferencesKey("haptic_feedback")
        val FAVORITES = stringSetPreferencesKey("favorite_ids")
        val TASBEEH_PRESET = stringPreferencesKey("tasbeeh_preset_id")
        val TASBEEH_COUNT = intPreferencesKey("tasbeeh_count")
        val TASBEEH_TARGET = intPreferencesKey("tasbeeh_target")
        val TASBEEH_LIFETIME = intPreferencesKey("tasbeeh_lifetime")
    }

    val settingsFlow: Flow<UserSettings> = context.completeNamazDataStore.data
        .catch { e ->
            if (e is IOException) {
                emit(androidx.datastore.preferences.core.emptyPreferences())
            } else {
                throw e
            }
        }
        .map { prefs ->
            UserSettings(
                onboardingCompleted = prefs[Keys.ONBOARDING_DONE] ?: false,
                themeMode = prefs[Keys.THEME_MODE]
                    ?.let { runCatching { ThemeMode.valueOf(it) }.getOrNull() }
                    ?: ThemeMode.LIGHT,
                primaryLanguage = prefs[Keys.PRIMARY_LANG]
                    ?.let { runCatching { PrimaryLanguage.valueOf(it) }.getOrNull() }
                    ?: PrimaryLanguage.ENGLISH,
                prayerGender = prefs[Keys.PRAYER_GENDER]
                    ?.let { runCatching { PrayerGender.valueOf(it) }.getOrNull() }
                    ?: PrayerGender.MEN,
                showArabic = prefs[Keys.SHOW_ARABIC] ?: true,
                showUrdu = prefs[Keys.SHOW_URDU] ?: true,
                showRomanUrdu = prefs[Keys.SHOW_ROMAN] ?: true,
                showEnglish = prefs[Keys.SHOW_ENGLISH] ?: true,
                fontScale = (prefs[Keys.FONT_SCALE] ?: 1.0f).coerceIn(0.85f, 1.4f),
                hapticFeedback = prefs[Keys.HAPTIC] ?: true,
                favoriteIds = prefs[Keys.FAVORITES] ?: emptySet(),
                tasbeehPresetId = prefs[Keys.TASBEEH_PRESET] ?: "subhanallah",
                tasbeehCount = prefs[Keys.TASBEEH_COUNT] ?: 0,
                tasbeehTarget = prefs[Keys.TASBEEH_TARGET] ?: 33,
                tasbeehLifetimeTotal = prefs[Keys.TASBEEH_LIFETIME] ?: 0
            )
        }

    suspend fun setOnboardingCompleted(done: Boolean) {
        context.completeNamazDataStore.edit { it[Keys.ONBOARDING_DONE] = done }
    }

    suspend fun setThemeMode(mode: ThemeMode) {
        context.completeNamazDataStore.edit { it[Keys.THEME_MODE] = mode.name }
    }

    suspend fun setPrimaryLanguage(lang: PrimaryLanguage) {
        context.completeNamazDataStore.edit { it[Keys.PRIMARY_LANG] = lang.name }
    }

    suspend fun setPrayerGender(gender: PrayerGender) {
        context.completeNamazDataStore.edit { it[Keys.PRAYER_GENDER] = gender.name }
    }

    suspend fun setShowArabic(enabled: Boolean) {
        context.completeNamazDataStore.edit { it[Keys.SHOW_ARABIC] = enabled }
    }

    suspend fun setShowUrdu(enabled: Boolean) {
        context.completeNamazDataStore.edit { it[Keys.SHOW_URDU] = enabled }
    }

    suspend fun setShowRomanUrdu(enabled: Boolean) {
        context.completeNamazDataStore.edit { it[Keys.SHOW_ROMAN] = enabled }
    }

    suspend fun setShowEnglish(enabled: Boolean) {
        context.completeNamazDataStore.edit { it[Keys.SHOW_ENGLISH] = enabled }
    }

    suspend fun setFontScale(scale: Float) {
        context.completeNamazDataStore.edit { it[Keys.FONT_SCALE] = scale.coerceIn(0.85f, 1.4f) }
    }

    suspend fun setHapticFeedback(enabled: Boolean) {
        context.completeNamazDataStore.edit { it[Keys.HAPTIC] = enabled }
    }

    suspend fun toggleFavorite(itemId: String) {
        context.completeNamazDataStore.edit { prefs ->
            val current = prefs[Keys.FAVORITES] ?: emptySet()
            prefs[Keys.FAVORITES] = if (itemId in current) current - itemId else current + itemId
        }
    }

    suspend fun incrementTasbeeh() {
        context.completeNamazDataStore.edit { prefs ->
            val current = prefs[Keys.TASBEEH_COUNT] ?: 0
            val lifetime = prefs[Keys.TASBEEH_LIFETIME] ?: 0
            prefs[Keys.TASBEEH_COUNT] = current + 1
            prefs[Keys.TASBEEH_LIFETIME] = lifetime + 1
        }
    }

    suspend fun resetTasbeeh() {
        context.completeNamazDataStore.edit { it[Keys.TASBEEH_COUNT] = 0 }
    }

    suspend fun selectTasbeehPreset(presetId: String, target: Int) {
        context.completeNamazDataStore.edit { prefs ->
            prefs[Keys.TASBEEH_PRESET] = presetId
            prefs[Keys.TASBEEH_TARGET] = target
            prefs[Keys.TASBEEH_COUNT] = 0
        }
    }

    suspend fun setTasbeehTarget(target: Int) {
        context.completeNamazDataStore.edit { it[Keys.TASBEEH_TARGET] = target.coerceIn(1, 10000) }
    }
}
