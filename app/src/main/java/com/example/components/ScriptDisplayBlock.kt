package com.example.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material.icons.rounded.Stop
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.domain.model.UserSettings
import com.example.ui.theme.GoldBright
import com.example.ui.theme.GoldLight
import com.example.ui.theme.GoldPrimary
import com.example.ui.theme.LocalIsDarkTheme
import com.example.ui.theme.arabicTextStyle
import com.example.ui.theme.urduTextStyle
import com.example.utils.LocalRecitationSpeaker
import com.example.utils.SpeechLang

/**
 * Animated 48.dp touch-target speaker button using zero-permission on-device TextToSpeech.
 * Pulses gently in gold while speaking; tap again to stop.
 */
@Composable
fun SpeakerIconButton(
    utteranceId: String,
    text: String,
    lang: SpeechLang,
    contentDescription: String,
    modifier: Modifier = Modifier
) {
    val speaker = LocalRecitationSpeaker.current ?: return
    val activeId by speaker.activeId.collectAsStateWithLifecycle()
    val isPlaying = activeId == utteranceId

    val pulseTransition = rememberInfiniteTransition(label = "speakerPulse")
    val pulseScale by pulseTransition.animateFloat(
        initialValue = 1.0f,
        targetValue = 1.14f,
        animationSpec = infiniteRepeatable(
            animation = tween(560, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "speakerScale"
    )
    val bgTint by animateColorAsState(
        targetValue = if (isPlaying) GoldBright else MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.7f),
        animationSpec = tween(220),
        label = "speakerBg"
    )
    val iconTint by animateColorAsState(
        targetValue = if (isPlaying) MaterialTheme.colorScheme.onSecondary else MaterialTheme.colorScheme.onSecondaryContainer,
        animationSpec = tween(220),
        label = "speakerIcon"
    )

    IconButton(
        onClick = { speaker.toggleSpeak(utteranceId, text, lang) },
        modifier = modifier.testTag("speaker_$utteranceId")
    ) {
        Box(
            modifier = Modifier
                .size(34.dp)
                .graphicsLayer {
                    val s = if (isPlaying) pulseScale else 1f
                    scaleX = s
                    scaleY = s
                }
                .background(bgTint, CircleShape)
                .border(
                    width = 1.dp,
                    color = if (isPlaying) GoldLight else GoldPrimary.copy(alpha = 0.35f),
                    shape = CircleShape
                ),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = if (isPlaying) Icons.Rounded.Stop else Icons.AutoMirrored.Rounded.VolumeUp,
                contentDescription = if (isPlaying) "Stop reading $contentDescription" else "Listen to $contentDescription",
                tint = iconTint,
                modifier = Modifier.size(18.dp)
            )
        }
    }
}

/**
 * Luxury manuscript-inspired RTL multi-script display block with gilded Arabic frame,
 * fine gold accent rails, and zero-permission speaker buttons on every readable section.
 */
@Composable
fun ScriptDisplayBlock(
    arabic: String,
    romanUrdu: String,
    urdu: String,
    english: String,
    settings: UserSettings,
    modifier: Modifier = Modifier,
    arabicBaseSize: Float = 24f,
    highlightArabicCard: Boolean = true,
    speechKeyPrefix: String? = null
) {
    val isDark = LocalIsDarkTheme.current
    val baseKey = speechKeyPrefix ?: rememberStableKey(arabic, english)

    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        if (settings.showArabic && arabic.isNotBlank()) {
            val arabicContent: @Composable () -> Unit = {
                Column(modifier = Modifier.fillMaxWidth()) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(start = if (highlightArabicCard) 12.dp else 0.dp, end = if (highlightArabicCard) 6.dp else 0.dp, top = if (highlightArabicCard) 6.dp else 0.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "ARABIC",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.secondary,
                            fontWeight = FontWeight.Bold
                        )
                        SpeakerIconButton(
                            utteranceId = "${baseKey}_ar",
                            text = arabic,
                            lang = SpeechLang.ARABIC,
                            contentDescription = "Arabic text"
                        )
                    }
                    CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
                        Text(
                            text = arabic,
                            style = arabicTextStyle(scale = settings.fontScale, baseSize = arabicBaseSize),
                            color = MaterialTheme.colorScheme.onSurface,
                            textAlign = TextAlign.Right,
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(
                                    start = if (highlightArabicCard) 18.dp else 0.dp,
                                    end = if (highlightArabicCard) 18.dp else 0.dp,
                                    bottom = if (highlightArabicCard) 16.dp else 0.dp
                                )
                        )
                    }
                }
            }
            if (highlightArabicCard) {
                val frameShape = RoundedCornerShape(18.dp)
                val panelBrush = if (isDark) {
                    Brush.verticalGradient(
                        listOf(
                            MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.85f),
                            MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.45f)
                        )
                    )
                } else {
                    Brush.verticalGradient(
                        listOf(
                            MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.35f),
                            MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.72f)
                        )
                    )
                }
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(frameShape)
                        .background(panelBrush)
                        .border(
                            width = 1.dp,
                            brush = Brush.horizontalGradient(
                                listOf(
                                    GoldPrimary.copy(alpha = 0.25f),
                                    GoldBright.copy(alpha = 0.65f),
                                    GoldPrimary.copy(alpha = 0.25f)
                                )
                            ),
                            shape = frameShape
                        )
                ) {
                    Box(
                        modifier = Modifier
                            .align(Alignment.TopCenter)
                            .padding(top = 6.dp)
                            .width(42.dp)
                            .height(2.dp)
                            .background(GoldBright.copy(alpha = 0.55f), RoundedCornerShape(50))
                    )
                    arabicContent()
                    Box(
                        modifier = Modifier
                            .align(Alignment.BottomCenter)
                            .padding(bottom = 6.dp)
                            .width(42.dp)
                            .height(2.dp)
                            .background(GoldBright.copy(alpha = 0.55f), RoundedCornerShape(50))
                    )
                }
            } else {
                arabicContent()
            }
        }

        if (settings.showRomanUrdu && romanUrdu.isNotBlank()) {
            TranslationRailSection(
                label = "ROMAN URDU",
                speakerSlot = null
            ) {
                Text(
                    text = romanUrdu,
                    style = MaterialTheme.typography.bodyMedium.copy(
                        fontStyle = FontStyle.Italic,
                        fontSize = MaterialTheme.typography.bodyMedium.fontSize * settings.fontScale,
                        lineHeight = MaterialTheme.typography.bodyMedium.lineHeight * settings.fontScale
                    ),
                    color = MaterialTheme.colorScheme.onSurface
                )
            }
        }

        if (settings.showUrdu && urdu.isNotBlank()) {
            TranslationRailSection(
                label = "URDU TRANSLATION",
                speakerSlot = {
                    SpeakerIconButton(
                        utteranceId = "${baseKey}_ur",
                        text = urdu,
                        lang = SpeechLang.URDU,
                        contentDescription = "Urdu translation"
                    )
                }
            ) {
                CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
                    Text(
                        text = urdu,
                        style = urduTextStyle(scale = settings.fontScale, baseSize = 16.5f),
                        color = MaterialTheme.colorScheme.onSurface,
                        textAlign = TextAlign.Right,
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            }
        }

        if (settings.showEnglish && english.isNotBlank()) {
            TranslationRailSection(
                label = "ENGLISH TRANSLATION",
                speakerSlot = {
                    SpeakerIconButton(
                        utteranceId = "${baseKey}_en",
                        text = english,
                        lang = SpeechLang.ENGLISH,
                        contentDescription = "English translation"
                    )
                }
            ) {
                Text(
                    text = english,
                    style = MaterialTheme.typography.bodyMedium.copy(
                        fontSize = MaterialTheme.typography.bodyMedium.fontSize * settings.fontScale,
                        lineHeight = MaterialTheme.typography.bodyMedium.lineHeight * settings.fontScale
                    ),
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

private fun rememberStableKey(arabic: String, english: String): String {
    return "tts_${(arabic.hashCode() xor english.hashCode()).toUInt().toString(16)}"
}

@Composable
private fun TranslationRailSection(
    label: String,
    speakerSlot: (@Composable () -> Unit)?,
    content: @Composable () -> Unit
) {
    Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Box(
                    modifier = Modifier
                        .width(12.dp)
                        .height(2.dp)
                        .background(MaterialTheme.colorScheme.secondary, RoundedCornerShape(50))
                )
                Text(
                    text = label,
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.secondary,
                    fontWeight = FontWeight.Bold
                )
            }
            speakerSlot?.invoke()
        }
        content()
    }
}
