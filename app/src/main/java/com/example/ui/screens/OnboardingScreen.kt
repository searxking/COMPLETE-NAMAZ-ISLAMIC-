package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.slideInVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.rounded.MenuBook
import androidx.compose.material.icons.rounded.Shield
import androidx.compose.material.icons.rounded.WifiOff
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.components.FloatingAmbientGlow
import com.example.components.LocalArtBanner
import com.example.components.OrnamentalGoldDivider
import com.example.components.RotatingIslamicMandala
import com.example.components.TactilePressBox
import com.example.components.kenBurnsZoom
import com.example.components.rememberGoldShimmerBrush
import com.example.ui.theme.EmeraldDeep
import com.example.ui.theme.GoldBright
import com.example.ui.theme.GoldLight
import com.example.ui.theme.arabicTextStyle

/**
 * Luxury first-launch onboarding experience featuring Ken Burns art motion,
 * slowly rotating Islamic mandala crest, ambient lantern glow, and liquid-gold CTA.
 */
@Composable
fun OnboardingScreen(
    onGetStarted: () -> Unit
) {
    var visible by remember { mutableStateOf(false) }
    LaunchedEffect(Unit) { visible = true }
    val shimmerBrush = rememberGoldShimmerBrush()

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(EmeraldDeep)
    ) {
        LocalArtBanner(
            resId = R.drawable.img_onboarding_prayer_mat,
            contentDescription = stringResource(R.string.cd_onboarding_mat),
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .fillMaxSize()
                .kenBurnsZoom(maxScale = 1.10f, durationMillis = 16_000)
        )

        // Deep emerald gradient scrim
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        0.0f to EmeraldDeep.copy(alpha = 0.56f),
                        0.42f to EmeraldDeep.copy(alpha = 0.62f),
                        0.76f to EmeraldDeep.copy(alpha = 0.92f),
                        1.0f to EmeraldDeep
                    )
                )
        )

        // Soft pulsing ambient lantern glow
        FloatingAmbientGlow(modifier = Modifier.fillMaxSize(), glowColor = GoldLight)

        // Rotating ornate mandala framing upper crest
        RotatingIslamicMandala(
            modifier = Modifier
                .align(Alignment.TopCenter)
                .padding(top = 64.dp)
                .size(210.dp),
            color = GoldLight.copy(alpha = 0.24f),
            durationMillis = 48_000
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .windowInsetsPadding(WindowInsets.statusBars)
                .windowInsetsPadding(WindowInsets.navigationBars)
                .padding(horizontal = 24.dp, vertical = 20.dp)
                .widthIn(max = 560.dp)
                .align(Alignment.Center),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.padding(top = 18.dp)
            ) {
                Surface(
                    color = EmeraldDeep.copy(alpha = 0.55f),
                    shape = RoundedCornerShape(50.dp),
                    modifier = Modifier.border(1.dp, shimmerBrush, RoundedCornerShape(50.dp))
                ) {
                    Text(
                        text = "100% OFFLINE • ZERO PERMISSIONS",
                        style = MaterialTheme.typography.labelMedium,
                        color = GoldLight,
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 7.dp)
                    )
                }

                Spacer(modifier = Modifier.height(62.dp))

                AnimatedVisibility(
                    visible = visible,
                    enter = fadeIn(tween(800)) + slideInVertically { -it / 4 }
                ) {
                    Text(
                        text = "بِسْمِ اللَّهِ الرَّحْمٰنِ الرَّحِيمِ",
                        style = arabicTextStyle(scale = 1.0f, baseSize = 27f),
                        color = GoldLight,
                        textAlign = TextAlign.Center
                    )
                }
            }

            AnimatedVisibility(
                visible = visible,
                enter = fadeIn(tween(650)) + slideInVertically(
                    initialOffsetY = { it / 3 },
                    animationSpec = spring(dampingRatio = 0.8f, stiffness = 280f)
                )
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    Text(
                        text = "Complete Namaz",
                        style = MaterialTheme.typography.displayLarge,
                        color = Color.White,
                        textAlign = TextAlign.Center
                    )
                    OrnamentalGoldDivider(
                        color = GoldLight.copy(alpha = 0.65f),
                        modifier = Modifier.fillMaxWidth(0.55f)
                    )
                    Text(
                        text = "Your serene offline companion for daily prayers, Six Kalmas, Namaz-e-Janaza, Wuzu, Duas, and Tasbeeh — gracefully presented in Arabic, Urdu, Roman Urdu, and English.",
                        style = MaterialTheme.typography.bodyLarge,
                        color = Color.White.copy(alpha = 0.88f),
                        textAlign = TextAlign.Center
                    )

                    Row(
                        modifier = Modifier.fillMaxWidth().padding(vertical = 6.dp),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        OnboardingTrustPill(
                            icon = Icons.Rounded.WifiOff,
                            label = "Offline Always",
                            modifier = Modifier.weight(1f)
                        )
                        OnboardingTrustPill(
                            icon = Icons.Rounded.Shield,
                            label = "No Ads or Tracking",
                            modifier = Modifier.weight(1f)
                        )
                        OnboardingTrustPill(
                            icon = Icons.Rounded.MenuBook,
                            label = "Hanafi Method",
                            modifier = Modifier.weight(1f)
                        )
                    }

                    // Tactile liquid-gold shimmering CTA button
                    TactilePressBox(
                        onClick = onGetStarted,
                        shape = RoundedCornerShape(18.dp),
                        borderWidth = 1.4.dp,
                        shimmerBorder = true,
                        rippleColor = EmeraldDeep,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(58.dp)
                            .testTag("onboarding_get_started_button")
                    ) {
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .background(
                                    Brush.horizontalGradient(
                                        listOf(GoldBright, GoldLight, GoldBright)
                                    )
                                ),
                            contentAlignment = Alignment.Center
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Text(
                                    text = "Begin Reading",
                                    style = MaterialTheme.typography.titleMedium,
                                    color = EmeraldDeep,
                                    fontWeight = FontWeight.Bold
                                )
                                Icon(
                                    imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                                    contentDescription = null,
                                    tint = EmeraldDeep,
                                    modifier = Modifier.size(20.dp)
                                )
                            }
                        }
                    }

                    Text(
                        text = "No sign-in • No internet • Private on-device storage",
                        style = MaterialTheme.typography.bodySmall,
                        color = Color.White.copy(alpha = 0.68f),
                        textAlign = TextAlign.Center
                    )
                }
            }
        }
    }
}

@Composable
private fun OnboardingTrustPill(
    icon: ImageVector,
    label: String,
    modifier: Modifier = Modifier
) {
    Surface(
        color = Color.White.copy(alpha = 0.11f),
        shape = RoundedCornerShape(16.dp),
        border = androidx.compose.foundation.BorderStroke(1.dp, GoldLight.copy(alpha = 0.28f)),
        modifier = modifier
    ) {
        Column(
            modifier = Modifier.padding(vertical = 12.dp, horizontal = 8.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(32.dp)
                    .background(GoldLight.copy(alpha = 0.20f), CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = GoldLight,
                    modifier = Modifier.size(16.dp)
                )
            }
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall,
                color = Color.White,
                textAlign = TextAlign.Center,
                maxLines = 2
            )
        }
    }
}
