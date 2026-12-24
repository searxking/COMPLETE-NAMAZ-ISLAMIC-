package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Slider
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.BuildConfig
import com.example.R
import com.example.domain.model.PrayerGender
import com.example.domain.model.PrimaryLanguage
import com.example.domain.model.ThemeMode
import com.example.domain.model.UserSettings
import com.example.ui.theme.arabicTextStyle

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsScreen(
    settings: UserSettings,
    onBack: () -> Unit,
    onThemeMode: (ThemeMode) -> Unit,
    onPrimaryLanguage: (PrimaryLanguage) -> Unit,
    onPrayerGender: (PrayerGender) -> Unit,
    onShowArabic: (Boolean) -> Unit,
    onShowUrdu: (Boolean) -> Unit,
    onShowRomanUrdu: (Boolean) -> Unit,
    onShowEnglish: (Boolean) -> Unit,
    onFontScale: (Float) -> Unit,
    onHaptic: (Boolean) -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Settings & Privacy") },
                navigationIcon = {
                    IconButton(onClick = onBack, modifier = Modifier.testTag("settings_back")) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                            contentDescription = stringResource(R.string.cd_back)
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = MaterialTheme.colorScheme.background)
            )
        }
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier.fillMaxSize().padding(innerPadding),
            contentPadding = PaddingValues(horizontal = 20.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Appearance
            item {
                SettingsCard("Appearance & Theme") {
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        ThemeMode.entries.forEach { mode ->
                            FilterChip(
                                selected = settings.themeMode == mode,
                                onClick = { onThemeMode(mode) },
                                label = { Text(mode.label) },
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = MaterialTheme.colorScheme.primary,
                                    selectedLabelColor = MaterialTheme.colorScheme.onPrimary
                                ),
                                modifier = Modifier.testTag("theme_${mode.name.lowercase()}")
                            )
                        }
                    }
                }
            }

            // Default Posture
            item {
                SettingsCard("Default Prayer Posture (Hanafi)") {
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        PrayerGender.entries.forEach { gender ->
                            FilterChip(
                                selected = settings.prayerGender == gender,
                                onClick = { onPrayerGender(gender) },
                                label = { Text(gender.label) },
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = MaterialTheme.colorScheme.primary,
                                    selectedLabelColor = MaterialTheme.colorScheme.onPrimary
                                )
                            )
                        }
                    }
                }
            }

            // Language & Script Display
            item {
                SettingsCard("Languages & Script Display") {
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        PrimaryLanguage.entries.forEach { lang ->
                            FilterChip(
                                selected = settings.primaryLanguage == lang,
                                onClick = { onPrimaryLanguage(lang) },
                                label = { Text(lang.label) }
                            )
                        }
                    }
                    SettingsToggleRow("Arabic Script (RTL)", settings.showArabic, onShowArabic)
                    SettingsToggleRow("Urdu Translation (Nastaliq)", settings.showUrdu, onShowUrdu)
                    SettingsToggleRow("Roman Urdu Pronunciation", settings.showRomanUrdu, onShowRomanUrdu)
                    SettingsToggleRow("English Translation", settings.showEnglish, onShowEnglish)
                }
            }

            // Font Size Adjustment with live preview
            item {
                SettingsCard("Arabic & Translation Text Size") {
                    Text(
                        text = "Scale: ${(settings.fontScale * 100).toInt()}%",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.secondary
                    )
                    Slider(
                        value = settings.fontScale,
                        onValueChange = onFontScale,
                        valueRange = 0.85f..1.4f,
                        steps = 10,
                        modifier = Modifier.testTag("font_scale_slider")
                    )
                    Surface(
                        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.6f),
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            text = "سُبْحَانَ اللَّهِ وَبِحَمْدِهِ",
                            style = arabicTextStyle(scale = settings.fontScale, baseSize = 22f),
                            color = MaterialTheme.colorScheme.onSurface,
                            modifier = Modifier.padding(12.dp)
                        )
                    }
                }
            }

            // Tasbeeh Haptics
            item {
                SettingsCard("Tasbeeh Preferences") {
                    SettingsToggleRow("Haptic tap feedback", settings.hapticFeedback, onHaptic)
                }
            }

            // Privacy Policy & About
            item {
                SettingsCard("Privacy Policy (Zero Data Collection)") {
                    Text(
                        text = "Complete Namaz operates 100% offline with zero Android permissions requested. No INTERNET, no analytics, no advertisements, no cloud servers, and no tracking SDKs are included. Tap any speaker icon to listen using your phone's built-in Text-to-Speech engine—requiring zero permissions. Your preferences, bookmarks, and Tasbeeh counts remain strictly inside private app storage on your device.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            item {
                SettingsCard("About & Version") {
                    Text(
                        text = "Complete Namaz – Islamic Guide",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = "Developer: Wren Developer\nContact: zakaking436@gmail.com\nVersion ${BuildConfig.VERSION_NAME} (Code ${BuildConfig.VERSION_CODE})\nPackage: ${BuildConfig.APPLICATION_ID}\nMethod: Hanafi Jurisprudence (with comparative school notes)\nScholarly Review: Recommended prior to final public distribution.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }
    }
}

@Composable
private fun SettingsCard(
    title: String,
    content: @Composable () -> Unit
) {
    Card(
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.5f)),
        modifier = Modifier.fillMaxWidth().widthIn(max = 720.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface
            )
            content()
        }
    }
}

@Composable
private fun SettingsToggleRow(
    label: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurface
        )
        Switch(checked = checked, onCheckedChange = onCheckedChange)
    }
}
