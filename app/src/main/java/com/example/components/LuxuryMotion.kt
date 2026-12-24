package com.example.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.slideInVertically
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ripple
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.ui.theme.GoldBright
import com.example.ui.theme.GoldLight
import com.example.ui.theme.GoldPrimary
import kotlinx.coroutines.delay
import kotlin.math.cos
import kotlin.math.sin

/**
 * Hypnotic slowly rotating eight-pointed Islamic geometric mandala (Rub el Hizb) with concentric gold arcs.
 */
@Composable
fun RotatingIslamicMandala(
    modifier: Modifier = Modifier,
    color: Color = GoldLight.copy(alpha = 0.22f),
    durationMillis: Int = 42_000,
    reverse: Boolean = false
) {
    val transition = rememberInfiniteTransition(label = "mandalaRotation")
    val angle by transition.animateFloat(
        initialValue = if (reverse) 360f else 0f,
        targetValue = if (reverse) 0f else 360f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = durationMillis, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "mandalaAngle"
    )

    Canvas(modifier = modifier) {
        val cx = size.width / 2f
        val cy = size.height / 2f
        val r = minOf(size.width, size.height) / 2f
        val strokeThin = Stroke(width = 1.2.dp.toPx())
        val strokeMed = Stroke(width = 1.8.dp.toPx())

        drawCircle(color = color.copy(alpha = color.alpha * 0.55f), radius = r * 0.96f, style = strokeThin)
        drawCircle(color = color.copy(alpha = color.alpha * 0.8f), radius = r * 0.82f, style = strokeThin)

        rotate(degrees = angle, pivot = Offset(cx, cy)) {
            val side = r * 1.12f
            drawRect(
                color = color,
                topLeft = Offset(cx - side / 2f, cy - side / 2f),
                size = Size(side, side),
                style = strokeMed
            )
            rotate(degrees = 45f, pivot = Offset(cx, cy)) {
                drawRect(
                    color = color,
                    topLeft = Offset(cx - side / 2f, cy - side / 2f),
                    size = Size(side, side),
                    style = strokeMed
                )
            }
            // Delicate outer star tips
            for (i in 0 until 8) {
                val rad = Math.toRadians(i * 45.0)
                val px = cx + (r * 0.96f * cos(rad)).toFloat()
                val py = cy + (r * 0.96f * sin(rad)).toFloat()
                drawCircle(color = color, radius = 2.6.dp.toPx(), center = Offset(px, py))
            }
        }

        // Counter-rotating inner diamond rosette
        rotate(degrees = -angle * 0.7f, pivot = Offset(cx, cy)) {
            val inner = r * 0.50f
            val path = Path().apply {
                for (i in 0 until 16) {
                    val rad = Math.toRadians(i * 22.5)
                    val rr = if (i % 2 == 0) inner else inner * 0.72f
                    val px = cx + (rr * cos(rad)).toFloat()
                    val py = cy + (rr * sin(rad)).toFloat()
                    if (i == 0) moveTo(px, py) else lineTo(px, py)
                }
                close()
            }
            drawPath(path, color = color.copy(alpha = color.alpha * 0.75f), style = strokeThin)
        }
    }
}

/**
 * Soft floating golden lantern/dawn glow orbs drifting gently behind dark emerald heroes.
 */
@Composable
fun FloatingAmbientGlow(
    modifier: Modifier = Modifier,
    glowColor: Color = GoldLight
) {
    val transition = rememberInfiniteTransition(label = "ambientGlow")
    val drift by transition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 7_500, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "glowDrift"
    )
    val pulse by transition.animateFloat(
        initialValue = 0.78f,
        targetValue = 1.15f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 4_800, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "glowPulse"
    )

    Canvas(modifier = modifier) {
        val w = size.width
        val h = size.height

        val orb1Center = Offset(w * (0.18f + 0.08f * drift), h * (0.28f + 0.06f * (1f - drift)))
        val orb1Radius = minOf(w, h) * 0.45f * pulse
        drawCircle(
            brush = Brush.radialGradient(
                colors = listOf(glowColor.copy(alpha = 0.22f), Color.Transparent),
                center = orb1Center,
                radius = orb1Radius
            ),
            radius = orb1Radius,
            center = orb1Center
        )

        val orb2Center = Offset(w * (0.84f - 0.10f * drift), h * (0.55f - 0.12f * drift))
        val orb2Radius = minOf(w, h) * 0.42f * (1.9f - pulse)
        drawCircle(
            brush = Brush.radialGradient(
                colors = listOf(GoldBright.copy(alpha = 0.17f), Color.Transparent),
                center = orb2Center,
                radius = orb2Radius
            ),
            radius = orb2Radius,
            center = orb2Center
        )
    }
}

/**
 * Animated sweeping liquid-gold border shimmer brush for luxury spotlight cards and badges.
 */
@Composable
fun rememberGoldShimmerBrush(): Brush {
    val transition = rememberInfiniteTransition(label = "goldShimmer")
    val shift by transition.animateFloat(
        initialValue = -300f,
        targetValue = 900f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 4_200, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "shimmerOffset"
    )
    return Brush.linearGradient(
        colors = listOf(
            GoldPrimary.copy(alpha = 0.25f),
            GoldLight.copy(alpha = 0.90f),
            Color.White.copy(alpha = 0.80f),
            GoldBright.copy(alpha = 0.65f),
            GoldPrimary.copy(alpha = 0.25f)
        ),
        start = Offset(shift, 0f),
        end = Offset(shift + 280f, 180f)
    )
}

/**
 * Modifier adding a smooth spring-powered staggered entrance animation on first composition.
 */
@Composable
fun StaggeredReveal(
    delayMillis: Int,
    modifier: Modifier = Modifier,
    content: @Composable () -> Unit
) {
    var shown by remember { mutableStateOf(false) }
    LaunchedEffect(Unit) {
        if (delayMillis > 0) delay(delayMillis.toLong())
        shown = true
    }
    AnimatedVisibility(
        visible = shown,
        enter = fadeIn(animationSpec = tween(420)) +
            slideInVertically(
                initialOffsetY = { it / 5 },
                animationSpec = spring(dampingRatio = 0.78f, stiffness = 320f)
            ),
        modifier = modifier
    ) {
        content()
    }
}

/**
 * Luxury spring-bouncing clickable container with subtle ripple and optional shimmering gold border.
 */
@Composable
fun TactilePressBox(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    shape: Shape = RoundedCornerShape(20.dp),
    borderWidth: Dp = 0.dp,
    shimmerBorder: Boolean = false,
    rippleColor: Color = GoldLight,
    content: @Composable BoxScope.() -> Unit
) {
    val interactionSource = remember { MutableInteractionSource() }
    val pressed by interactionSource.collectIsPressedAsState()
    val scale by animateFloatAsState(
        targetValue = if (pressed) 0.96f else 1.0f,
        animationSpec = spring(dampingRatio = 0.58f, stiffness = 500f),
        label = "pressScale"
    )
    val borderBrush = if (shimmerBorder) rememberGoldShimmerBrush() else null

    Box(
        modifier = modifier
            .graphicsLayer {
                scaleX = scale
                scaleY = scale
            }
            .clip(shape)
            .then(
                if (borderBrush != null && borderWidth > 0.dp) {
                    Modifier.border(width = borderWidth, brush = borderBrush, shape = shape)
                } else Modifier
            )
            .clickable(
                interactionSource = interactionSource,
                indication = ripple(color = rippleColor),
                onClick = onClick
            ),
        content = content
    )
}

/**
 * Slow Ken Burns breathing zoom effect for editorial hero artwork.
 */
@Composable
fun Modifier.kenBurnsZoom(maxScale: Float = 1.09f, durationMillis: Int = 14_000): Modifier {
    val transition = rememberInfiniteTransition(label = "kenBurns")
    val scale by transition.animateFloat(
        initialValue = 1.0f,
        targetValue = maxScale,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = durationMillis, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "kbScale"
    )
    val panX by transition.animateFloat(
        initialValue = -10f,
        targetValue = 10f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = durationMillis + 2000, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "kbPanX"
    )
    return this.graphicsLayer {
        scaleX = scale
        scaleY = scale
        translationX = panX
    }
}
