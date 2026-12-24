package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.automirrored.rounded.MenuBook
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Bookmark
import androidx.compose.material.icons.rounded.CheckCircleOutline
import androidx.compose.material.icons.rounded.FavoriteBorder
import androidx.compose.material.icons.rounded.RadioButtonChecked
import androidx.compose.material.icons.rounded.Settings
import androidx.compose.material.icons.rounded.VolunteerActivism
import androidx.compose.material.icons.rounded.WaterDrop
import androidx.compose.material.icons.rounded.Workspaces
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.components.FloatingAmbientGlow
import com.example.components.IslamicGeometricOverlay
import com.example.components.LocalArtBanner
import com.example.components.OrnamentalGoldDivider
import com.example.components.RotatingIslamicMandala
import com.example.components.StaggeredReveal
import com.example.components.TactilePressBox
import com.example.components.kenBurnsZoom
import com.example.components.rememberGoldShimmerBrush
import com.example.domain.model.PrayerGuide
import com.example.domain.model.UserSettings
import com.example.ui.theme.EmeraldDeep
import com.example.ui.theme.EmeraldMid
import com.example.ui.theme.EmeraldPrimary
import com.example.ui.theme.GoldBright
import com.example.ui.theme.GoldLight
import com.example.ui.theme.GoldPrimary
import com.example.ui.theme.LocalIsDarkTheme
import com.example.ui.theme.arabicTextStyle

@Composable
fun HomeScreen(
    dailyPrayers: List<PrayerGuide>,
    settings: UserSettings,
    onNavigateNamaz: () -> Unit,
    onNavigatePrayer: (String) -> Unit,
    onNavigateKalmas: () -> Unit,
    onNavigateJanaza: () -> Unit,
    onNavigatePurification: () -> Unit,
    onNavigateDuas: () -> Unit,
    onNavigateTasbeeh: () -> Unit,
    onNavigateRules: () -> Unit,
    onNavigateGlossary: () -> Unit,
    onNavigateFavorites: () -> Unit,
    onNavigateSettings: () -> Unit,
    modifier: Modifier = Modifier
) {
    val isDark = LocalIsDarkTheme.current
    val shimmerBrush = rememberGoldShimmerBrush()

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(bottom = 112.dp),
        verticalArrangement = Arrangement.spacedBy(18.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Luxury Editorial Mosque Arch Hero with Ken Burns Zoom + Ambient Glow + Mandala
        item {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(276.dp)
                    .clip(RoundedCornerShape(bottomStart = 30.dp, bottomEnd = 30.dp))
                    .background(EmeraldDeep)
            ) {
                LocalArtBanner(
                    resId = R.drawable.img_hero_mosque_arch,
                    contentDescription = stringResource(R.string.cd_hero_mosque),
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .fillMaxSize()
                        .kenBurnsZoom(maxScale = 1.08f, durationMillis = 15_000)
                )
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(
                            Brush.verticalGradient(
                                0.0f to EmeraldDeep.copy(alpha = 0.50f),
                                0.45f to EmeraldDeep.copy(alpha = 0.58f),
                                1.0f to EmeraldDeep.copy(alpha = 0.96f)
                            )
                        )
                )
                FloatingAmbientGlow(modifier = Modifier.fillMaxSize(), glowColor = GoldLight)
                RotatingIslamicMandala(
                    modifier = Modifier
                        .align(Alignment.BottomEnd)
                        .offset(x = 58.dp, y = 42.dp)
                        .size(190.dp),
                    color = GoldLight.copy(alpha = 0.22f),
                    durationMillis = 52_000
                )

                // Top Utility Row
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 42.dp, start = 18.dp, end = 12.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Surface(
                        color = EmeraldDeep.copy(alpha = 0.52f),
                        shape = RoundedCornerShape(50.dp),
                        modifier = Modifier.border(0.9.dp, shimmerBrush, RoundedCornerShape(50.dp))
                    ) {
                        Text(
                            text = "OFFLINE • ${settings.prayerGender.label.uppercase()}",
                            style = MaterialTheme.typography.labelSmall,
                            color = GoldLight,
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                        )
                    }
                    Row {
                        IconButton(
                            onClick = onNavigateFavorites,
                            modifier = Modifier.testTag("home_favorites_button")
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(38.dp)
                                    .background(EmeraldDeep.copy(alpha = 0.48f), CircleShape)
                                    .border(1.dp, GoldLight.copy(alpha = 0.35f), CircleShape),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.Bookmark,
                                    contentDescription = stringResource(R.string.cd_favorites),
                                    tint = GoldLight,
                                    modifier = Modifier.size(19.dp)
                                )
                            }
                        }
                        IconButton(
                            onClick = onNavigateSettings,
                            modifier = Modifier.testTag("home_settings_button")
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(38.dp)
                                    .background(EmeraldDeep.copy(alpha = 0.48f), CircleShape)
                                    .border(1.dp, GoldLight.copy(alpha = 0.35f), CircleShape),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.Settings,
                                    contentDescription = stringResource(R.string.cd_settings),
                                    tint = GoldLight,
                                    modifier = Modifier.size(19.dp)
                                )
                            }
                        }
                    }
                }

                // Bottom Hero Title Block
                Column(
                    modifier = Modifier
                        .align(Alignment.BottomStart)
                        .padding(horizontal = 22.dp, vertical = 22.dp),
                    verticalArrangement = Arrangement.spacedBy(2.dp)
                ) {
                    Text(
                        text = "السَّلَامُ عَلَيْكُمْ",
                        style = arabicTextStyle(scale = 1.0f, baseSize = 23f),
                        color = GoldLight
                    )
                    Text(
                        text = "Complete Namaz",
                        style = MaterialTheme.typography.displayLarge.copy(
                            fontSize = MaterialTheme.typography.displaySmall.fontSize * 1.15f
                        ),
                        color = Color.White
                    )
                    Text(
                        text = "Islamic Prayer Guide • Hanafi Method",
                        style = MaterialTheme.typography.bodySmall,
                        color = Color.White.copy(alpha = 0.86f)
                    )
                }

                // Subtle gilded lower rim
                Box(
                    modifier = Modifier
                        .align(Alignment.BottomCenter)
                        .fillMaxWidth(0.55f)
                        .height(2.5.dp)
                        .background(shimmerBrush, RoundedCornerShape(50))
                )
            }
        }

        // Featured Shimmering Spotlight Card: Ayat-ul-Kursi / Continue Zikr
        item {
            StaggeredReveal(
                delayMillis = 60,
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 720.dp)
                    .padding(horizontal = 20.dp)
            ) {
                TactilePressBox(
                    onClick = onNavigateTasbeeh,
                    shape = RoundedCornerShape(22.dp),
                    borderWidth = 1.2.dp,
                    shimmerBorder = true,
                    rippleColor = GoldLight,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(
                                Brush.horizontalGradient(
                                    listOf(EmeraldDeep, EmeraldMid, EmeraldDeep)
                                )
                            )
                    ) {
                        IslamicGeometricOverlay(
                            modifier = Modifier.matchParentSize(),
                            color = GoldLight.copy(alpha = 0.08f),
                            cellSizeDp = 42f
                        )
                        RotatingIslamicMandala(
                            modifier = Modifier
                                .align(Alignment.CenterEnd)
                                .offset(x = 34.dp)
                                .size(130.dp),
                            color = GoldLight.copy(alpha = 0.24f),
                            durationMillis = 36_000,
                            reverse = true
                        )
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 20.dp, vertical = 18.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(
                                modifier = Modifier.weight(1f),
                                verticalArrangement = Arrangement.spacedBy(3.dp)
                            ) {
                                Text(
                                    text = "DAILY REMEMBRANCE • OFFLINE",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = GoldLight,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    text = "سُبْحَانَ اللَّهِ وَبِحَمْدِهِ",
                                    style = arabicTextStyle(scale = 1.0f, baseSize = 21f),
                                    color = Color.White
                                )
                                Text(
                                    text = "Tasbeeh Counter: ${settings.tasbeehCount} / ${settings.tasbeehTarget}  •  Lifetime: ${settings.tasbeehLifetimeTotal}",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = Color.White.copy(alpha = 0.85f)
                                )
                            }
                            Box(
                                modifier = Modifier
                                    .size(44.dp)
                                    .background(GoldLight.copy(alpha = 0.22f), CircleShape)
                                    .border(1.dp, GoldLight.copy(alpha = 0.65f), CircleShape),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                                    contentDescription = "Open Tasbeeh Counter",
                                    tint = GoldLight,
                                    modifier = Modifier.size(20.dp)
                                )
                            }
                        }
                    }
                }
            }
        }

        // Five Daily Prayers Horizontal Animated Strip
        item {
            StaggeredReveal(
                delayMillis = 120,
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 720.dp)
            ) {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Five Daily Prayers",
                            style = MaterialTheme.typography.headlineMedium,
                            color = MaterialTheme.colorScheme.onBackground
                        )
                        Surface(
                            onClick = onNavigateNamaz,
                            color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.65f),
                            shape = RoundedCornerShape(50.dp)
                        ) {
                            Text(
                                text = "See all",
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.onSecondaryContainer,
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                            )
                        }
                    }

                    LazyRow(
                        contentPadding = PaddingValues(horizontal = 20.dp),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        itemsIndexed(dailyPrayers, key = { _, p -> p.id }) { idx, prayer ->
                            TactilePressBox(
                                onClick = { onNavigatePrayer(prayer.id) },
                                shape = RoundedCornerShape(18.dp),
                                rippleColor = GoldBright,
                                modifier = Modifier
                                    .width(142.dp)
                                    .testTag("home_daily_${prayer.id}")
                            ) {
                                Box(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .background(
                                            if (isDark) {
                                                Brush.verticalGradient(
                                                    listOf(
                                                        MaterialTheme.colorScheme.surfaceVariant,
                                                        MaterialTheme.colorScheme.surface
                                                    )
                                                )
                                            } else {
                                                Brush.verticalGradient(
                                                    listOf(Color.White, Color(0xFFF6F0E4))
                                                )
                                            }
                                        )
                                        .border(
                                            1.dp,
                                            GoldPrimary.copy(alpha = if (isDark) 0.30f else 0.25f),
                                            RoundedCornerShape(18.dp)
                                        )
                                ) {
                                    // Top gold accent dot indicator
                                    Box(
                                        modifier = Modifier
                                            .align(Alignment.TopEnd)
                                            .padding(12.dp)
                                            .size(8.dp)
                                            .background(GoldBright.copy(alpha = 0.8f), CircleShape)
                                    )
                                    Column(
                                        modifier = Modifier.padding(14.dp),
                                        verticalArrangement = Arrangement.spacedBy(4.dp)
                                    ) {
                                        Text(
                                            text = "0${idx + 1}",
                                            style = MaterialTheme.typography.labelSmall,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.7f)
                                        )
                                        Text(
                                            text = prayer.urduTitle.removePrefix("نمازِ "),
                                            style = arabicTextStyle(scale = 1.0f, baseSize = 20f),
                                            color = MaterialTheme.colorScheme.secondary
                                        )
                                        Text(
                                            text = prayer.title.substringBefore(" ("),
                                            style = MaterialTheme.typography.titleMedium,
                                            fontWeight = FontWeight.Bold,
                                            color = MaterialTheme.colorScheme.onSurface
                                        )
                                        Text(
                                            text = prayer.totalSummary.substringBefore(" ("),
                                            style = MaterialTheme.typography.bodySmall,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                                            maxLines = 1
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }

        item {
            OrnamentalGoldDivider(
                modifier = Modifier
                    .widthIn(max = 720.dp)
                    .padding(horizontal = 20.dp)
            )
        }

        // Core Sections Tactile 2-Column Bento Grid
        item {
            StaggeredReveal(
                delayMillis = 180,
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 720.dp)
                    .padding(horizontal = 20.dp)
            ) {
                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Text(
                        text = "Explore Guide",
                        style = MaterialTheme.typography.headlineMedium,
                        color = MaterialTheme.colorScheme.onBackground
                    )

                    Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                        LuxuryHomeCard(
                            title = "Complete Namaz",
                            subtitle = "2, 3, 4 Rakats • Men & Women",
                            icon = Icons.AutoMirrored.Rounded.MenuBook,
                            gradientStart = EmeraldPrimary,
                            gradientEnd = EmeraldDeep,
                            onClick = onNavigateNamaz,
                            tag = "home_card_namaz",
                            modifier = Modifier.weight(1f)
                        )
                        LuxuryHomeCard(
                            title = "Six Kalmas",
                            subtitle = "Arabic • Urdu • Roman • EN",
                            icon = Icons.Rounded.AutoAwesome,
                            gradientStart = Color(0xFFB5891C),
                            gradientEnd = Color(0xFF7D5D0F),
                            onClick = onNavigateKalmas,
                            tag = "home_card_kalmas",
                            modifier = Modifier.weight(1f)
                        )
                    }

                    Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                        LuxuryHomeCard(
                            title = "Namaz-e-Janaza",
                            subtitle = "4 Takbeers • Adult & Child",
                            icon = Icons.Rounded.VolunteerActivism,
                            gradientStart = Color(0xFF21616A),
                            gradientEnd = Color(0xFF143C42),
                            onClick = onNavigateJanaza,
                            tag = "home_card_janaza",
                            modifier = Modifier.weight(1f)
                        )
                        LuxuryHomeCard(
                            title = "Wuzu & Ghusl",
                            subtitle = "Ablution, Bath & Tayammum",
                            icon = Icons.Rounded.WaterDrop,
                            gradientStart = Color(0xFF1B7058),
                            gradientEnd = Color(0xFF0E4535),
                            onClick = onNavigatePurification,
                            tag = "home_card_purification",
                            modifier = Modifier.weight(1f)
                        )
                    }

                    Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                        LuxuryHomeCard(
                            title = "Daily Duas",
                            subtitle = "Ayat-ul-Kursi & Four Quls",
                            icon = Icons.Rounded.FavoriteBorder,
                            gradientStart = Color(0xFF854F32),
                            gradientEnd = Color(0xFF54301D),
                            onClick = onNavigateDuas,
                            tag = "home_card_duas",
                            modifier = Modifier.weight(1f)
                        )
                        LuxuryHomeCard(
                            title = "Tasbeeh Counter",
                            subtitle = "Count: ${settings.tasbeehCount} / ${settings.tasbeehTarget}",
                            icon = Icons.Rounded.RadioButtonChecked,
                            gradientStart = EmeraldMid,
                            gradientEnd = EmeraldDeep,
                            onClick = onNavigateTasbeeh,
                            tag = "home_card_tasbeeh",
                            modifier = Modifier.weight(1f)
                        )
                    }

                    Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                        LuxuryHomeCard(
                            title = "Namaz Rules",
                            subtitle = "Sharaait, Farz & Mufsidat",
                            icon = Icons.Rounded.CheckCircleOutline,
                            gradientStart = Color(0xFF536B62),
                            gradientEnd = Color(0xFF33423C),
                            onClick = onNavigateRules,
                            tag = "home_card_rules",
                            modifier = Modifier.weight(1f)
                        )
                        LuxuryHomeCard(
                            title = "Glossary",
                            subtitle = "30+ Essential Islamic Terms",
                            icon = Icons.Rounded.Workspaces,
                            gradientStart = Color(0xFF7A6634),
                            gradientEnd = Color(0xFF4D3F1E),
                            onClick = onNavigateGlossary,
                            tag = "home_card_glossary",
                            modifier = Modifier.weight(1f)
                        )
                    }
                }
            }
        }

        // Authentic Source & Scholarly Review Transparency Banner
        item {
            StaggeredReveal(
                delayMillis = 240,
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 720.dp)
                    .padding(horizontal = 20.dp)
            ) {
                Surface(
                    color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.65f),
                    shape = RoundedCornerShape(18.dp),
                    border = androidx.compose.foundation.BorderStroke(
                        1.dp,
                        GoldPrimary.copy(alpha = 0.3f)
                    )
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Text(
                            text = "Authenticity & Fiqh Transparency",
                            style = MaterialTheme.typography.titleSmall,
                            color = MaterialTheme.colorScheme.onSecondaryContainer,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "Follows Hanafi jurisprudence with Quran & Hadith references and comparative notes where recognized schools differ. Scholarly review is recommended before public release.",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSecondaryContainer.copy(alpha = 0.88f)
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun LuxuryHomeCard(
    title: String,
    subtitle: String,
    icon: ImageVector,
    gradientStart: Color,
    gradientEnd: Color,
    onClick: () -> Unit,
    tag: String,
    modifier: Modifier = Modifier
) {
    val isDark = LocalIsDarkTheme.current
    TactilePressBox(
        onClick = onClick,
        shape = RoundedCornerShape(20.dp),
        rippleColor = GoldBright,
        modifier = modifier
            .height(138.dp)
            .testTag(tag)
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    if (isDark) {
                        Brush.linearGradient(
                            listOf(
                                MaterialTheme.colorScheme.surfaceVariant,
                                MaterialTheme.colorScheme.surface
                            )
                        )
                    } else {
                        Brush.linearGradient(listOf(Color.White, Color(0xFFF7F2E7)))
                    }
                )
                .border(
                    1.dp,
                    if (isDark) GoldLight.copy(alpha = 0.22f) else GoldPrimary.copy(alpha = 0.24f),
                    RoundedCornerShape(20.dp)
                )
        ) {
            // Subtle watermark geometric star in top-right corner
            IslamicGeometricOverlay(
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .size(72.dp)
                    .offset(x = 14.dp, y = (-14).dp),
                color = GoldBright.copy(alpha = if (isDark) 0.10f else 0.14f),
                cellSizeDp = 38f
            )

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(14.dp),
                verticalArrangement = Arrangement.SpaceBetween
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.Top
                ) {
                    Box(
                        modifier = Modifier
                            .size(42.dp)
                            .background(
                                Brush.linearGradient(listOf(gradientStart, gradientEnd)),
                                RoundedCornerShape(13.dp)
                            )
                            .border(1.dp, GoldLight.copy(alpha = 0.35f), RoundedCornerShape(13.dp)),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = icon,
                            contentDescription = null,
                            tint = GoldLight,
                            modifier = Modifier.size(21.dp)
                        )
                    }
                    Icon(
                        imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.secondary.copy(alpha = 0.7f),
                        modifier = Modifier.padding(top = 4.dp).size(16.dp)
                    )
                }

                Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                    Text(
                        text = title,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface,
                        maxLines = 1
                    )
                    Text(
                        text = subtitle,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        maxLines = 2
                    )
                }
            }
        }
    }
}
