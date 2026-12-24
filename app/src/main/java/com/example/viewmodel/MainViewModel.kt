package com.example.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.IslamicContentRepository
import com.example.data.PreferencesRepository
import com.example.domain.model.FavoriteEntry
import com.example.domain.model.PrayerGender
import com.example.domain.model.PrimaryLanguage
import com.example.domain.model.TasbeehPreset
import com.example.domain.model.ThemeMode
import com.example.domain.model.UserSettings
import com.example.utils.RecitationSpeaker
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

/**
 * Shared ViewModel managing offline settings, favorites, Tasbeeh state via DataStore,
 * and zero-permission on-device TextToSpeech playback.
 */
class MainViewModel(application: Application) : AndroidViewModel(application) {

    val contentRepository = IslamicContentRepository()
    val speaker = RecitationSpeaker(application)
    private val preferencesRepository = PreferencesRepository(application)

    override fun onCleared() {
        speaker.release()
        super.onCleared()
    }

    val settings: StateFlow<UserSettings> = preferencesRepository.settingsFlow
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = UserSettings()
        )

    val favoriteEntries: StateFlow<List<FavoriteEntry>> = settings
        .map { contentRepository.resolveFavorites(it.favoriteIds) }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = emptyList()
        )

    fun completeOnboarding() = viewModelScope.launch {
        preferencesRepository.setOnboardingCompleted(true)
    }

    fun setThemeMode(mode: ThemeMode) = viewModelScope.launch {
        preferencesRepository.setThemeMode(mode)
    }

    fun setPrimaryLanguage(lang: PrimaryLanguage) = viewModelScope.launch {
        preferencesRepository.setPrimaryLanguage(lang)
    }

    fun setPrayerGender(gender: PrayerGender) = viewModelScope.launch {
        preferencesRepository.setPrayerGender(gender)
    }

    fun setShowArabic(show: Boolean) = viewModelScope.launch {
        preferencesRepository.setShowArabic(show)
    }

    fun setShowUrdu(show: Boolean) = viewModelScope.launch {
        preferencesRepository.setShowUrdu(show)
    }

    fun setShowRomanUrdu(show: Boolean) = viewModelScope.launch {
        preferencesRepository.setShowRomanUrdu(show)
    }

    fun setShowEnglish(show: Boolean) = viewModelScope.launch {
        preferencesRepository.setShowEnglish(show)
    }

    fun setFontScale(scale: Float) = viewModelScope.launch {
        preferencesRepository.setFontScale(scale)
    }

    fun setHapticFeedback(enabled: Boolean) = viewModelScope.launch {
        preferencesRepository.setHapticFeedback(enabled)
    }

    fun toggleFavorite(itemId: String) = viewModelScope.launch {
        preferencesRepository.toggleFavorite(itemId)
    }

    fun incrementTasbeeh() = viewModelScope.launch {
        preferencesRepository.incrementTasbeeh()
    }

    fun resetTasbeeh() = viewModelScope.launch {
        preferencesRepository.resetTasbeeh()
    }

    fun selectTasbeehPreset(preset: TasbeehPreset) = viewModelScope.launch {
        preferencesRepository.selectTasbeehPreset(preset.id, preset.defaultTarget)
    }

    fun setTasbeehTarget(target: Int) = viewModelScope.launch {
        preferencesRepository.setTasbeehTarget(target)
    }
}
