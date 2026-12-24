package com.example.components

import androidx.annotation.DrawableRes
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.domain.model.NamazRuling
import com.example.ui.theme.GoldBright
import com.example.ui.theme.LocalIsDarkTheme
import com.example.ui.theme.RulingFarzBgDark
import com.example.ui.theme.RulingFarzBgLight
import com.example.ui.theme.RulingFarzFgDark
import com.example.ui.theme.RulingFarzFgLight
import com.example.ui.theme.RulingNaflBgDark
import com.example.ui.theme.RulingNaflBgLight
import com.example.ui.theme.RulingNaflFgDark
import com.example.ui.theme.RulingNaflFgLight
import com.example.ui.theme.RulingSunnahBgDark
import com.example.ui.theme.RulingSunnahBgLight
import com.example.ui.theme.RulingSunnahFgDark
import com.example.ui.theme.RulingSunnahFgLight
import com.example.ui.theme.RulingWajibBgDark
import com.example.ui.theme.RulingWajibBgLight
import com.example.ui.theme.RulingWajibFgDark
import com.example.ui.theme.RulingWajibFgLight

/**
 * Subtle repeating eight-pointed star (Rub el Hizb) Islamic geometric watermark pattern.
 */
@Composable
fun IslamicGeometricOverlay(
    modifier: Modifier = Modifier,
    color: Color = GoldBright.copy(alpha = 0.08f),
    cellSizeDp: Float = 56f
) {
    Canvas(modifier = modifier) {
        val step = cellSizeDp.dp.toPx()
        val half = step * 0.30f
        var y = 0f
        while (y < size.height + step) {
            var x = 0f
            while (x < size.width + step) {
                val center = Offset(x, y)
                val stroke = Stroke(width = 1.dp.toPx())
                drawRect(
                    color = color,
                    topLeft = Offset(x - half, y - half),
                    size = Size(half * 2, half * 2),
                    style = stroke
                )
                rotate(degrees = 45f, pivot = center) {
                    drawRect(
                        color = color,
                        topLeft = Offset(x - half, y - half),
                        size = Size(half * 2, half * 2),
                        style = stroke
                    )
                }
                x += step
            }
            y += step
        }
    }
}

/**
 * Ornamental gold geometric divider featuring a centered diamond star motif.
 */
@Composable
fun OrnamentalGoldDivider(
    modifier: Modifier = Modifier,
    color: Color = MaterialTheme.colorScheme.secondary.copy(alpha = 0.55f)
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        HorizontalDivider(modifier = Modifier.weight(1f), thickness = 0.8.dp, color = color.copy(alpha = 0.45f))
        Canvas(modifier = Modifier.height(14.dp).fillMaxWidth(0.08f)) {
            val cx = size.width / 2f
            val cy = size.height / 2f
            val r = minOf(size.height * 0.42f, 6.dp.toPx())
            val path = Path().apply {
                moveTo(cx, cy - r)
                lineTo(cx + r, cy)
                lineTo(cx, cy + r)
                lineTo(cx - r, cy)
                close()
            }
            drawPath(path, color = color)
        }
        HorizontalDivider(modifier = Modifier.weight(1f), thickness = 0.8.dp, color = color.copy(alpha = 0.45f))
    }
}

/**
 * AsyncImage wrapper for bundled local raster drawables with LocalInspectionMode guard.
 */
@Composable
fun LocalArtBanner(
    @DrawableRes resId: Int,
    contentDescription: String,
    modifier: Modifier = Modifier,
    contentScale: ContentScale = ContentScale.Crop
) {
    val previewPainter = if (LocalInspectionMode.current) painterResource(resId) else null
    AsyncImage(
        model = resId,
        contentDescription = contentDescription,
        placeholder = previewPainter,
        error = previewPainter,
        contentScale = contentScale,
        modifier = modifier
    )
}

/**
 * Semantic ruling badge clearly distinguishing Farz, Wajib, Sunnah, and Nafl acts.
 */
@Composable
fun RulingBadge(
    ruling: NamazRuling,
    modifier: Modifier = Modifier,
    compact: Boolean = false
) {
    val isDark = LocalIsDarkTheme.current
    val (bg, fg) = when (ruling) {
        NamazRuling.FARD -> if (isDark) RulingFarzBgDark to RulingFarzFgDark else RulingFarzBgLight to RulingFarzFgLight
        NamazRuling.WAJIB -> if (isDark) RulingWajibBgDark to RulingWajibFgDark else RulingWajibBgLight to RulingWajibFgLight
        NamazRuling.SUNNAH -> if (isDark) RulingSunnahBgDark to RulingSunnahFgDark else RulingSunnahBgLight to RulingSunnahFgLight
        NamazRuling.NAFL -> if (isDark) RulingNaflBgDark to RulingNaflFgDark else RulingNaflBgLight to RulingNaflFgLight
    }

    Surface(
        color = bg,
        shape = MaterialTheme.shapes.small,
        modifier = modifier
    ) {
        Text(
            text = if (compact) ruling.name.lowercase().replaceFirstChar { it.uppercase() } else ruling.label,
            style = MaterialTheme.typography.labelMedium,
            color = fg,
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
        )
    }
}
