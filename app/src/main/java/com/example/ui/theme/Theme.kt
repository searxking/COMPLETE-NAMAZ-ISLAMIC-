package com.example.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.domain.model.ThemeMode

private val LightColorScheme = lightColorScheme(
    primary = EmeraldPrimary,
    onPrimary = Color.White,
    primaryContainer = EmeraldSoft,
    onPrimaryContainer = EmeraldDeep,
    secondary = GoldPrimary,
    onSecondary = EmeraldDeep,
    secondaryContainer = GoldSoft,
    onSecondaryContainer = EmeraldDeep,
    tertiary = EmeraldMid,
    onTertiary = Color.White,
    background = CreamBackground,
    onBackground = InkPrimary,
    surface = CreamSurface,
    onSurface = InkPrimary,
    surfaceVariant = CreamSurfaceAlt,
    onSurfaceVariant = InkSecondary,
    outline = CreamOutline,
    outlineVariant = Color(0xFFEBE2D3)
)

private val DarkColorScheme = darkColorScheme(
    primary = GoldLight,
    onPrimary = EmeraldDeep,
    primaryContainer = Color(0xFF144234),
    onPrimaryContainer = GoldSoft,
    secondary = GoldBright,
    onSecondary = EmeraldDeep,
    secondaryContainer = Color(0xFF2B2512),
    onSecondaryContainer = GoldLight,
    tertiary = Color(0xFF5DC4A1),
    onTertiary = EmeraldDeep,
    background = NightBackground,
    onBackground = NightTextPrimary,
    surface = NightSurface,
    onSurface = NightTextPrimary,
    surfaceVariant = NightSurfaceAlt,
    onSurfaceVariant = NightTextSecondary,
    outline = NightOutline,
    outlineVariant = Color(0xFF1B3C31)
)

val AppShapes = Shapes(
    small = RoundedCornerShape(10.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(24.dp),
    extraLarge = RoundedCornerShape(32.dp)
)

val LocalIsDarkTheme = staticCompositionLocalOf { false }

@Composable
fun CompleteNamazTheme(
    themeMode: ThemeMode = ThemeMode.LIGHT,
    content: @Composable () -> Unit
) {
    val isDark = when (themeMode) {
        ThemeMode.LIGHT -> false
        ThemeMode.DARK -> true
        ThemeMode.SYSTEM -> isSystemInDarkTheme()
    }

    CompositionLocalProvider(LocalIsDarkTheme provides isDark) {
        MaterialTheme(
            colorScheme = if (isDark) DarkColorScheme else LightColorScheme,
            typography = AppTypography,
            shapes = AppShapes,
            content = content
        )
    }
}
