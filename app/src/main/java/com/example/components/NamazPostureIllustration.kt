package com.example.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.domain.model.NamazPosture
import com.example.domain.model.PrayerGender
import com.example.ui.theme.EmeraldDeep
import com.example.ui.theme.EmeraldMid
import com.example.ui.theme.GoldBright
import com.example.ui.theme.LocalIsDarkTheme

/**
 * Dignified, minimalist, faceless vector silhouette illustrations for every Namaz posture.
 * Dynamically adapts between Men's and Women's Hanafi Sunnah postures.
 */
@Composable
fun NamazPostureIllustration(
    posture: NamazPosture,
    gender: PrayerGender,
    modifier: Modifier = Modifier
) {
    val isDark = LocalIsDarkTheme.current
    val bg = if (isDark) Color(0xFF0A211A) else Color(0xFFF1ECE1)
    val matColor = if (isDark) Color(0xFF1B5240) else EmeraldDeep
    val figureColor = if (isDark) Color(0xFFE7D392) else EmeraldMid
    val accentGold = GoldBright
    val qiblahTint = if (isDark) Color(0xFF5DC4A1).copy(alpha = 0.55f) else EmeraldDeep.copy(alpha = 0.35f)

    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(176.dp)
            .clip(RoundedCornerShape(20.dp))
            .background(bg)
            .border(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.6f), RoundedCornerShape(20.dp))
    ) {
        IslamicGeometricOverlay(
            modifier = Modifier.fillMaxSize(),
            color = accentGold.copy(alpha = if (isDark) 0.06f else 0.09f),
            cellSizeDp = 44f
        )

        Canvas(modifier = Modifier.fillMaxSize().padding(horizontal = 24.dp, vertical = 14.dp)) {
            val w = size.width
            val h = size.height
            val floorY = h * 0.88f

            // Prayer mat line
            drawLine(
                color = matColor,
                start = Offset(w * 0.08f, floorY),
                end = Offset(w * 0.92f, floorY),
                strokeWidth = 6.dp.toPx(),
                cap = StrokeCap.Round
            )
            drawLine(
                color = accentGold.copy(alpha = 0.8f),
                start = Offset(w * 0.14f, floorY),
                end = Offset(w * 0.86f, floorY),
                strokeWidth = 1.6.dp.toPx(),
                cap = StrokeCap.Round
            )

            // Subtle Qiblah arrow on left side
            drawQiblahIndicator(Offset(w * 0.12f, h * 0.32f), qiblahTint)

            val isWoman = gender == PrayerGender.WOMEN
            val cx = w * 0.52f
            val bodyStroke = Stroke(width = 11.dp.toPx(), cap = StrokeCap.Round, join = StrokeJoin.Round)
            val armStroke = Stroke(width = 7.dp.toPx(), cap = StrokeCap.Round, join = StrokeJoin.Round)

            when (posture) {
                NamazPosture.NIYYAT, NamazPosture.QAUMAH -> drawStandingFigure(
                    cx, floorY, h, figureColor, accentGold, isWoman, handsRaised = false, folded = false, bodyStroke, armStroke
                )
                NamazPosture.TAKBEER_STAND -> drawStandingFigure(
                    cx, floorY, h, figureColor, accentGold, isWoman, handsRaised = true, folded = false, bodyStroke, armStroke
                )
                NamazPosture.QIYAM_FOLDED -> drawStandingFigure(
                    cx, floorY, h, figureColor, accentGold, isWoman, handsRaised = false, folded = true, bodyStroke, armStroke
                )
                NamazPosture.DUA_RAISE_HANDS -> drawStandingFigure(
                    cx, floorY, h, figureColor, accentGold, isWoman, handsRaised = true, folded = false, bodyStroke, armStroke
                )
                NamazPosture.RUKU -> drawRukuFigure(cx, floorY, h, figureColor, accentGold, isWoman, bodyStroke, armStroke)
                NamazPosture.SAJDAH -> drawSajdahFigure(cx, floorY, h, figureColor, accentGold, isWoman, bodyStroke, armStroke)
                NamazPosture.JALSA -> drawSeatedFigure(cx, floorY, h, figureColor, accentGold, isWoman, pointingFinger = false, bodyStroke, armStroke)
                NamazPosture.TASHAHHUD -> drawSeatedFigure(cx, floorY, h, figureColor, accentGold, isWoman, pointingFinger = true, bodyStroke, armStroke)
                NamazPosture.SALAM -> drawSalamFigure(cx, floorY, h, figureColor, accentGold, isWoman, bodyStroke, armStroke)
            }
        }

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 14.dp, vertical = 10.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "QIBLAH ←",
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                fontWeight = FontWeight.SemiBold
            )
            Column(horizontalAlignment = Alignment.End) {
                Text(
                    text = gender.label.uppercase(),
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.secondary,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}

private fun DrawScope.drawQiblahIndicator(origin: Offset, color: Color) {
    val len = 26.dp.toPx()
    drawLine(color, Offset(origin.x + len, origin.y), origin, strokeWidth = 2.dp.toPx(), cap = StrokeCap.Round)
    drawLine(color, origin, Offset(origin.x + 8.dp.toPx(), origin.y - 6.dp.toPx()), strokeWidth = 2.dp.toPx(), cap = StrokeCap.Round)
    drawLine(color, origin, Offset(origin.x + 8.dp.toPx(), origin.y + 6.dp.toPx()), strokeWidth = 2.dp.toPx(), cap = StrokeCap.Round)
}

private fun DrawScope.drawStandingFigure(
    cx: Float,
    floorY: Float,
    h: Float,
    color: Color,
    accent: Color,
    isWoman: Boolean,
    handsRaised: Boolean,
    folded: Boolean,
    bodyStroke: Stroke,
    armStroke: Stroke
) {
    val headR = h * 0.085f
    val headY = floorY - h * 0.72f
    val shoulderY = headY + headR + h * 0.06f
    val hipY = floorY - h * 0.34f

    // Head (simple modest cap/scarf outline)
    drawCircle(color = color, radius = headR, center = Offset(cx, headY))
    if (isWoman) {
        val veilPath = Path().apply {
            moveTo(cx - headR * 1.15f, headY)
            lineTo(cx + headR * 1.35f, shoulderY + h * 0.14f)
            lineTo(cx - headR * 0.6f, shoulderY + h * 0.14f)
            close()
        }
        drawPath(veilPath, color.copy(alpha = 0.25f))
    }

    // Torso
    val torsoPath = Path().apply {
        moveTo(cx + (if (isWoman) 6f else 0f), shoulderY)
        lineTo(cx + (if (isWoman) 10f else 4f), hipY)
    }
    drawPath(torsoPath, color, style = bodyStroke)

    // Legs
    drawLine(color, Offset(cx + 4f, hipY), Offset(cx + 6f, floorY - 4f), strokeWidth = 10.dp.toPx(), cap = StrokeCap.Round)
    drawLine(color, Offset(cx + 6f, floorY - 4f), Offset(cx - 12.dp.toPx(), floorY - 4f), strokeWidth = 6.dp.toPx(), cap = StrokeCap.Round)

    // Arms
    when {
        handsRaised -> {
            val targetY = if (isWoman) shoulderY - 4f else headY + 2f
            val targetX = cx - 16.dp.toPx()
            drawLine(color, Offset(cx, shoulderY + 4f), Offset(cx - 10.dp.toPx(), shoulderY + 12f), strokeWidth = 7.dp.toPx(), cap = StrokeCap.Round)
            drawLine(color, Offset(cx - 10.dp.toPx(), shoulderY + 12f), Offset(targetX, targetY), strokeWidth = 7.dp.toPx(), cap = StrokeCap.Round)
            // Gold halo accent on raised hand position
            drawCircle(accent, radius = 4.dp.toPx(), center = Offset(targetX, targetY))
        }
        folded -> {
            val foldY = if (isWoman) shoulderY + h * 0.10f else hipY - h * 0.04f
            drawLine(color, Offset(cx, shoulderY + 4f), Offset(cx + 2.dp.toPx(), foldY), strokeWidth = 7.dp.toPx(), cap = StrokeCap.Round)
            drawLine(color, Offset(cx + 2.dp.toPx(), foldY), Offset(cx - 18.dp.toPx(), foldY), strokeWidth = 7.dp.toPx(), cap = StrokeCap.Round)
            drawCircle(accent, radius = 3.5.dp.toPx(), center = Offset(cx - 18.dp.toPx(), foldY))
        }
        else -> {
            drawLine(color, Offset(cx, shoulderY + 6f), Offset(cx - 4.dp.toPx(), hipY + 10f), strokeWidth = 7.dp.toPx(), cap = StrokeCap.Round)
        }
    }
}

private fun DrawScope.drawRukuFigure(
    cx: Float,
    floorY: Float,
    h: Float,
    color: Color,
    accent: Color,
    isWoman: Boolean,
    bodyStroke: Stroke,
    armStroke: Stroke
) {
    val hipX = cx + 28.dp.toPx()
    val hipY = floorY - h * 0.42f
    val shoulderX = if (isWoman) hipX - 38.dp.toPx() else hipX - 52.dp.toPx()
    val shoulderY = if (isWoman) hipY - 18.dp.toPx() else hipY + 2f
    val kneeX = hipX - (if (isWoman) 10.dp.toPx() else 2.dp.toPx())
    val kneeY = floorY - h * 0.20f
    val headR = h * 0.08f
    val headCenter = Offset(shoulderX - headR * 1.4f, shoulderY + (if (isWoman) -4f else 2f))

    // Back
    drawLine(color, Offset(hipX, hipY), Offset(shoulderX, shoulderY), strokeWidth = 11.dp.toPx(), cap = StrokeCap.Round)
    // Head
    drawCircle(color, radius = headR, center = headCenter)
    // Legs
    drawLine(color, Offset(hipX, hipY), Offset(kneeX, kneeY), strokeWidth = 10.dp.toPx(), cap = StrokeCap.Round)
    drawLine(color, Offset(kneeX, kneeY), Offset(hipX, floorY - 4f), strokeWidth = 10.dp.toPx(), cap = StrokeCap.Round)
    drawLine(color, Offset(hipX, floorY - 4f), Offset(hipX - 18.dp.toPx(), floorY - 4f), strokeWidth = 6.dp.toPx(), cap = StrokeCap.Round)
    // Arms to knees
    drawLine(color, Offset(shoulderX + 6f, shoulderY + 4f), Offset(kneeX - 4f, kneeY), strokeWidth = 7.dp.toPx(), cap = StrokeCap.Round)
    drawCircle(accent, radius = 3.5.dp.toPx(), center = Offset(kneeX - 4f, kneeY))
}

private fun DrawScope.drawSajdahFigure(
    cx: Float,
    floorY: Float,
    h: Float,
    color: Color,
    accent: Color,
    isWoman: Boolean,
    bodyStroke: Stroke,
    armStroke: Stroke
) {
    val footX = cx + 52.dp.toPx()
    val kneeX = cx + 22.dp.toPx()
    val hipX = if (isWoman) cx + 26.dp.toPx() else cx + 32.dp.toPx()
    val hipY = if (isWoman) floorY - h * 0.24f else floorY - h * 0.36f
    val shoulderX = cx - 22.dp.toPx()
    val shoulderY = if (isWoman) floorY - h * 0.13f else floorY - h * 0.20f
    val headR = h * 0.075f
    val headCenter = Offset(shoulderX - headR * 1.45f, floorY - headR - 4f)

    // Legs & feet
    drawLine(color, Offset(footX, floorY - 5f), Offset(kneeX, floorY - 5f), strokeWidth = 9.dp.toPx(), cap = StrokeCap.Round)
    drawLine(color, Offset(kneeX, floorY - 5f), Offset(hipX, hipY), strokeWidth = 10.dp.toPx(), cap = StrokeCap.Round)
    // Back slope
    drawLine(color, Offset(hipX, hipY), Offset(shoulderX, shoulderY), strokeWidth = 11.dp.toPx(), cap = StrokeCap.Round)
    // Head touching ground
    drawCircle(color, radius = headR, center = headCenter)
    // Arms (elevated vs resting compactly for woman)
    val elbowPos = if (isWoman) {
        Offset(shoulderX + 16.dp.toPx(), floorY - 6f)
    } else {
        Offset(shoulderX + 10.dp.toPx(), shoulderY + 14.dp.toPx())
    }
    drawLine(color, Offset(shoulderX, shoulderY + 4f), elbowPos, strokeWidth = 6.5.dp.toPx(), cap = StrokeCap.Round)
    drawLine(color, elbowPos, Offset(headCenter.x - 10.dp.toPx(), floorY - 5f), strokeWidth = 6.5.dp.toPx(), cap = StrokeCap.Round)
    drawCircle(accent, radius = 3.5.dp.toPx(), center = Offset(headCenter.x - 2f, floorY - 4f))
}

private fun DrawScope.drawSeatedFigure(
    cx: Float,
    floorY: Float,
    h: Float,
    color: Color,
    accent: Color,
    isWoman: Boolean,
    pointingFinger: Boolean,
    bodyStroke: Stroke,
    armStroke: Stroke
) {
    val headR = h * 0.085f
    val headY = floorY - h * 0.56f
    val shoulderY = headY + headR + 10f
    val hipX = cx + 18.dp.toPx()
    val hipY = floorY - h * 0.14f
    val kneeX = cx - 28.dp.toPx()

    // Head & upright torso
    drawCircle(color, radius = headR, center = Offset(hipX - 2f, headY))
    drawLine(color, Offset(hipX - 2f, shoulderY), Offset(hipX, hipY), strokeWidth = 11.dp.toPx(), cap = StrokeCap.Round)
    // Folded legs on mat
    drawLine(color, Offset(hipX, hipY), Offset(kneeX, floorY - 6f), strokeWidth = 10.dp.toPx(), cap = StrokeCap.Round)
    drawLine(color, Offset(kneeX, floorY - 6f), Offset(hipX + 20.dp.toPx(), floorY - 6f), strokeWidth = 8.dp.toPx(), cap = StrokeCap.Round)
    if (!isWoman) {
        // Right foot upright hint for Men (Iftirash)
        drawLine(color, Offset(hipX + 20.dp.toPx(), floorY - 6f), Offset(hipX + 22.dp.toPx(), floorY - 22.dp.toPx()), strokeWidth = 6.dp.toPx(), cap = StrokeCap.Round)
    }
    // Arm resting on thigh
    drawLine(color, Offset(hipX - 4f, shoulderY + 6f), Offset(cx - 2.dp.toPx(), hipY - 12f), strokeWidth = 7.dp.toPx(), cap = StrokeCap.Round)
    drawLine(color, Offset(cx - 2.dp.toPx(), hipY - 12f), Offset(kneeX + 4.dp.toPx(), hipY - 8f), strokeWidth = 7.dp.toPx(), cap = StrokeCap.Round)
    if (pointingFinger) {
        drawLine(accent, Offset(kneeX + 4.dp.toPx(), hipY - 8f), Offset(kneeX - 10.dp.toPx(), hipY - 18f), strokeWidth = 3.dp.toPx(), cap = StrokeCap.Round)
        drawCircle(accent, radius = 3.5.dp.toPx(), center = Offset(kneeX - 10.dp.toPx(), hipY - 18f))
    }
}

private fun DrawScope.drawSalamFigure(
    cx: Float,
    floorY: Float,
    h: Float,
    color: Color,
    accent: Color,
    isWoman: Boolean,
    bodyStroke: Stroke,
    armStroke: Stroke
) {
    drawSeatedFigure(cx, floorY, h, color, accent, isWoman, pointingFinger = false, bodyStroke, armStroke)
    val headY = floorY - h * 0.56f
    val arcCenterX = cx + 16.dp.toPx()
    // Gentle left/right head turn arcs showing Salam both sides
    drawLine(accent, Offset(arcCenterX - 24.dp.toPx(), headY), Offset(arcCenterX - 38.dp.toPx(), headY), strokeWidth = 2.5.dp.toPx(), cap = StrokeCap.Round)
    drawLine(accent, Offset(arcCenterX + 24.dp.toPx(), headY), Offset(arcCenterX + 38.dp.toPx(), headY), strokeWidth = 2.5.dp.toPx(), cap = StrokeCap.Round)
    drawCircle(accent, radius = 3.dp.toPx(), center = Offset(arcCenterX - 40.dp.toPx(), headY))
    drawCircle(accent, radius = 3.dp.toPx(), center = Offset(arcCenterX + 40.dp.toPx(), headY))
}
