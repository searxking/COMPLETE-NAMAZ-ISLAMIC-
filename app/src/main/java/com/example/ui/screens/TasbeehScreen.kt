package com.example.ui.screens

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.ripple
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.components.FloatingAmbientGlow
import com.example.components.IslamicGeometricOverlay
import com.example.components.RotatingIslamicMandala
import com.example.components.SpeakerIconButton
import com.example.components.StaggeredReveal
import com.example.components.rememberGoldShimmerBrush
import com.example.domain.model.TasbeehPreset
import com.example.domain.model.UserSettings
import com.example.ui.theme.EmeraldDeep
import com.example.ui.theme.EmeraldMid
import com.example.ui.theme.GoldBright
import com.example.ui.theme.GoldLight
import com.example.ui.theme.arabicTextStyle
import com.example.utils.SpeechLang
import kotlinx.coroutines.launch

@Composable
fun TasbeehScreen(
    presets: List<TasbeehPreset>,
    settings: UserSettings,
    onIncrement: () -> Unit,
    onReset: () -> Unit,
    onSelectPreset: (TasbeehPreset) -> Unit,
    onSetTarget: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    val activePreset = presets.firstOrNull { it.id == settings.tasbeehPresetId } ?: presets.first()
    val haptic = LocalHapticFeedback.current
    val scope = rememberCoroutineScope()
    val shimmerBrush = rememberGoldShimmerBrush()

    val target = settings.tasbeehTarget.coerceAtLeast(1)
    val progress by animateFloatAsState(
        targetValue = (settings.tasbeehCount % target).let {
            if (settings.tasbeehCount > 0 && it == 0) 1f else it.toFloat() / target.toFloat()
        },
        animationSpec = spring(dampingRatio = 0.72f, stiffness = 320f),
        label = "tasbeehProgress"
    )
    val completedRounds = settings.tasbeehCount / target
    val isRoundJustCompleted = settings.tasbeehCount > 0 && settings.tasbeehCount % target == 0
    val tapCd = stringResource(R.string.cd_tasbeeh_tap)

    // Tap punch scale + radiating golden pulse ring
    val dialScale = remember { Animatable(1f) }
    val rippleProgress = remember { Animatable(1f) }

    LaunchedEffect(isRoundJustCompleted) {
        if (isRoundJustCompleted) {
            rippleProgress.snapTo(0f)
            rippleProgress.animateTo(1f, tween(900))
        }
    }

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(top = 16.dp, bottom = 112.dp),
        verticalArrangement = Arrangement.spacedBy(18.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        item {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 720.dp)
                    .padding(horizontal = 20.dp),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Text(
                    text = "Digital Tasbeeh",
                    style = MaterialTheme.typography.displaySmall,
                    color = MaterialTheme.colorScheme.onBackground
                )
                Text(
                    text = "Offline Zikr Counter • Saved automatically on device",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }

        // Preset selector
        item {
            LazyRow(
                contentPadding = PaddingValues(horizontal = 20.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.fillMaxWidth().widthIn(max = 720.dp)
            ) {
                items(presets, key = { it.id }) { preset ->
                    FilterChip(
                        selected = preset.id == activePreset.id,
                        onClick = { onSelectPreset(preset) },
                        label = { Text(preset.title) },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = MaterialTheme.colorScheme.primary,
                            selectedLabelColor = MaterialTheme.colorScheme.onPrimary
                        ),
                        modifier = Modifier.testTag("tasbeeh_preset_${preset.id}")
                    )
                }
            }
        }

        // Animated Active Zikr Card
        item {
            StaggeredReveal(
                delayMillis = 60,
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 720.dp)
                    .padding(horizontal = 20.dp)
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(22.dp))
                        .background(MaterialTheme.colorScheme.surface)
                        .border(1.1.dp, shimmerBrush, RoundedCornerShape(22.dp))
                ) {
                    AnimatedContent(
                        targetState = activePreset,
                        transitionSpec = {
                            (fadeIn(tween(260)) + slideInVertically { it / 6 }) togetherWith
                                (fadeOut(tween(180)) + slideOutVertically { -it / 6 })
                        },
                        label = "zikrPresetSwap"
                    ) { preset ->
                        Box(modifier = Modifier.fillMaxWidth()) {
                            SpeakerIconButton(
                                utteranceId = "tasbeeh_${preset.id}",
                                text = preset.arabic,
                                lang = SpeechLang.ARABIC,
                                contentDescription = preset.title,
                                modifier = Modifier
                                    .align(Alignment.TopEnd)
                                    .padding(4.dp)
                            )
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 24.dp, vertical = 18.dp),
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                Text(
                                    text = preset.arabic,
                                    style = arabicTextStyle(scale = settings.fontScale, baseSize = 31f),
                                    color = MaterialTheme.colorScheme.onSurface,
                                    textAlign = TextAlign.Center
                                )
                                Text(
                                    text = preset.romanUrdu,
                                    style = MaterialTheme.typography.titleMedium,
                                    color = MaterialTheme.colorScheme.secondary
                                )
                                Text(
                                    text = "${preset.meaning}  •  ${preset.reference}",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    textAlign = TextAlign.Center
                                )
                            }
                        }
                    }
                }
            }
        }

        // Mesmerizing Emerald & Gold Jewel Dial with Counter-Rotating Mandalas & Pulse Burst
        item {
            val interactionSource = remember { MutableInteractionSource() }
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier.size(310.dp)
            ) {
                // Soft drifting golden aura behind dial
                FloatingAmbientGlow(
                    modifier = Modifier.fillMaxSize(),
                    glowColor = if (isRoundJustCompleted) Color(0xFFFFE58F) else GoldLight
                )

                // Outer slow-rotating geometric halo
                RotatingIslamicMandala(
                    modifier = Modifier.size(304.dp),
                    color = GoldBright.copy(alpha = 0.24f),
                    durationMillis = 38_000
                )

                // Radiating golden tap ripple ring
                Canvas(modifier = Modifier.size(290.dp)) {
                    val rp = rippleProgress.value
                    if (rp < 1f) {
                        val radius = (size.minDimension * 0.36f) + (size.minDimension * 0.14f * rp)
                        drawCircle(
                            color = GoldLight.copy(alpha = (1f - rp) * 0.72f),
                            radius = radius,
                            style = Stroke(width = (6.dp.toPx() * (1f - rp) + 1.dp.toPx()))
                        )
                    }
                }

                // Main tactile bouncing jewel sphere
                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier
                        .size(258.dp)
                        .graphicsLayer {
                            scaleX = dialScale.value
                            scaleY = dialScale.value
                        }
                        .clip(CircleShape)
                        .clickable(
                            interactionSource = interactionSource,
                            indication = ripple(bounded = true, color = GoldLight),
                            onClick = {
                                if (settings.hapticFeedback) {
                                    haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                                }
                                onIncrement()
                                scope.launch {
                                    dialScale.snapTo(0.93f)
                                    dialScale.animateTo(1.0f, spring(dampingRatio = 0.45f, stiffness = 520f))
                                }
                                scope.launch {
                                    rippleProgress.snapTo(0f)
                                    rippleProgress.animateTo(1f, tween(520))
                                }
                            }
                        )
                        .semantics { contentDescription = tapCd }
                        .testTag("tasbeeh_tap_circle")
                ) {
                    Box(
                        modifier = Modifier
                            .size(228.dp)
                            .clip(CircleShape)
                            .background(
                                Brush.radialGradient(
                                    listOf(EmeraldMid, EmeraldDeep, Color(0xFF032118))
                                )
                            )
                            .border(1.2.dp, GoldLight.copy(alpha = 0.38f), CircleShape)
                    ) {
                        IslamicGeometricOverlay(
                            modifier = Modifier.fillMaxSize(),
                            color = GoldLight.copy(alpha = 0.10f),
                            cellSizeDp = 38f
                        )
                        RotatingIslamicMandala(
                            modifier = Modifier.fillMaxSize().padding(14.dp),
                            color = GoldLight.copy(alpha = 0.16f),
                            durationMillis = 28_000,
                            reverse = true
                        )
                    }

                    // Progress arc ring
                    Canvas(modifier = Modifier.size(248.dp)) {
                        val strokeWidth = 10.dp.toPx()
                        drawCircle(
                            color = GoldBright.copy(alpha = 0.16f),
                            style = Stroke(width = strokeWidth)
                        )
                        drawArc(
                            brush = Brush.sweepGradient(listOf(GoldBright, GoldLight, GoldBright)),
                            startAngle = -90f,
                            sweepAngle = 360f * progress,
                            useCenter = false,
                            style = Stroke(width = strokeWidth, cap = StrokeCap.Round)
                        )
                    }

                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(2.dp)
                    ) {
                        AnimatedContent(
                            targetState = settings.tasbeehCount,
                            transitionSpec = {
                                (fadeIn(tween(150)) + slideInVertically { it / 2 }) togetherWith
                                    (fadeOut(tween(120)) + slideOutVertically { -it / 2 })
                            },
                            label = "digitRoll"
                        ) { count ->
                            Text(
                                text = "$count",
                                fontSize = 62.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color.White,
                                modifier = Modifier.testTag("tasbeeh_count_text")
                            )
                        }
                        Text(
                            text = if (isRoundJustCompleted) "ROUND COMPLETE ✨" else "of $target  •  TAP",
                            style = MaterialTheme.typography.labelMedium,
                            color = GoldLight,
                            fontWeight = FontWeight.Bold
                        )
                        if (completedRounds > 0) {
                            Text(
                                text = "Rounds: $completedRounds",
                                style = MaterialTheme.typography.labelSmall,
                                color = Color.White.copy(alpha = 0.82f)
                            )
                        }
                    }
                }
            }
        }

        // Target presets & Reset
        item {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 720.dp)
                    .padding(horizontal = 20.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    listOf(33, 34, 99, 100).forEach { goal ->
                        FilterChip(
                            selected = settings.tasbeehTarget == goal,
                            onClick = { onSetTarget(goal) },
                            label = { Text("$goal") }
                        )
                    }
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Surface(
                        color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.55f),
                        shape = RoundedCornerShape(16.dp),
                        border = androidx.compose.foundation.BorderStroke(
                            1.dp,
                            GoldBright.copy(alpha = 0.3f)
                        ),
                        modifier = Modifier.weight(1f)
                    ) {
                        Column(
                            modifier = Modifier.padding(14.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text(
                                text = "LIFETIME ZIKR",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSecondaryContainer
                            )
                            Text(
                                text = "${settings.tasbeehLifetimeTotal}",
                                style = MaterialTheme.typography.titleLarge,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onSecondaryContainer
                            )
                        }
                    }

                    OutlinedButton(
                        onClick = onReset,
                        shape = RoundedCornerShape(16.dp),
                        modifier = Modifier
                            .height(58.dp)
                            .testTag("tasbeeh_reset_button")
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Refresh,
                            contentDescription = stringResource(R.string.cd_tasbeeh_reset),
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.size(6.dp))
                        Text("Reset")
                    }
                }
            }
        }
    }
}
