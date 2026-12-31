package com.example.ui.components

import android.os.Build
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.ripple
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.BlurredEdgeTreatment
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.withTransform
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.ui.theme.BrackishSand
import com.example.ui.theme.ColdWaterAccent
import com.example.ui.theme.DeepNavy
import com.example.ui.theme.FoamWhite
import com.example.ui.theme.FreshwaterGreen
import com.example.ui.theme.LocalIsDarkTheme
import com.example.ui.theme.LocalReduceAnimations
import com.example.ui.theme.MarineBlue
import com.example.ui.theme.OceanBlue
import com.example.ui.theme.SoftIndigo
import com.example.ui.theme.Turquoise
import com.example.ui.theme.habitatPrimaryColor
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

// Signature underwater aurora accents
val AuroraBlue = OceanBlue
val AuroraCyan = Turquoise
val AuroraIndigo = SoftIndigo

/**
 * Applies RenderEffect blur only on Android 12+ (API 31+).
 * Older Android versions keep a clean, crisp, lag-free fallback.
 */
fun Modifier.safeBlur(
    radius: Dp,
    edgeTreatment: BlurredEdgeTreatment = BlurredEdgeTreatment.Rectangle
): Modifier = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S && radius > 0.dp) {
    this.blur(radiusX = radius, radiusY = radius, edgeTreatment = edgeTreatment)
} else {
    this
}

@Composable
fun rememberAuroraBrush(alpha: Float = 1f, durationMs: Int = 8000): Brush {
    val reduce = LocalReduceAnimations.current
    val shift = if (reduce) {
        0f
    } else {
        val transition = rememberInfiniteTransition(label = "auroraBrush")
        val value by transition.animateFloat(
            initialValue = 0f,
            targetValue = 1f,
            animationSpec = infiniteRepeatable(
                animation = tween(durationMs, easing = LinearEasing),
                repeatMode = RepeatMode.Reverse
            ),
            label = "auroraShift"
        )
        value
    }
    return Brush.linearGradient(
        colors = listOf(
            AuroraCyan.copy(alpha = alpha),
            AuroraBlue.copy(alpha = alpha),
            AuroraIndigo.copy(alpha = alpha * 0.92f)
        ),
        start = Offset(x = shift * 320f, y = 0f),
        end = Offset(x = 680f - shift * 220f, y = 420f)
    )
}

private data class AmbientBubbleSeed(
    val xFrac: Float,
    val phase: Float,
    val radiusDp: Float,
    val speed: Float,
    val swayAmp: Float
)

private data class AmbientFishSeed(
    val yFrac: Float,
    val phase: Float,
    val scale: Float,
    val dir: Float,   // 1f = left->right, -1f = right->left
    val speed: Float,
    val tintIndex: Int
)

private val ambientBubbles = listOf(
    AmbientBubbleSeed(0.08f, 0.12f, 3.2f, 1.0f, 8f),
    AmbientBubbleSeed(0.19f, 0.64f, 5.4f, 0.72f, 14f),
    AmbientBubbleSeed(0.31f, 0.38f, 2.8f, 1.18f, 10f),
    AmbientBubbleSeed(0.46f, 0.85f, 4.4f, 0.82f, 12f),
    AmbientBubbleSeed(0.60f, 0.27f, 6.0f, 0.65f, 16f),
    AmbientBubbleSeed(0.74f, 0.52f, 3.5f, 1.05f, 9f),
    AmbientBubbleSeed(0.84f, 0.05f, 4.8f, 0.78f, 13f),
    AmbientBubbleSeed(0.93f, 0.71f, 2.9f, 1.12f, 7f),
    AmbientBubbleSeed(0.24f, 0.91f, 3.0f, 0.95f, 11f),
    AmbientBubbleSeed(0.68f, 0.18f, 4.1f, 0.88f, 10f)
)

private val ambientFish = listOf(
    AmbientFishSeed(yFrac = 0.22f, phase = 0.10f, scale = 0.85f, dir = 1f, speed = 0.58f, tintIndex = 0),
    AmbientFishSeed(yFrac = 0.57f, phase = 0.55f, scale = 1.05f, dir = -1f, speed = 0.44f, tintIndex = 1),
    AmbientFishSeed(yFrac = 0.80f, phase = 0.32f, scale = 0.68f, dir = 1f, speed = 0.70f, tintIndex = 2)
)

/**
 * Calm, living underwater aurora canvas:
 * - Deep navy (#061A33) base with drifting turquoise (#14D9C4), ocean (#0A6EBD), purple (#7B5CFF) glow
 * - Subtle rising bubbles & slow swimming minimalist fish silhouettes drawn on one lightweight Canvas
 * - Respects LocalReduceAnimations (pauses motion cleanly) and keeps high readability on light & dark themes.
 */
@Composable
fun SoftAmbientBackdrop(
    darkMode: Boolean = true,
    modifier: Modifier = Modifier
) {
    val reduceAnimations = LocalReduceAnimations.current
    val supportsRichDepth = Build.VERSION.SDK_INT >= Build.VERSION_CODES.S

    val bgBrush = if (darkMode) {
        Brush.verticalGradient(
            colors = listOf(
                Color(0xFF041428),
                DeepNavy,
                Color(0xFF082240),
                Color(0xFF05172E)
            )
        )
    } else {
        Brush.verticalGradient(
            colors = listOf(
                Color(0xFFE4F4FB),
                Color(0xFFEDF7FC),
                Color(0xFFE2F0F9)
            )
        )
    }

    val phase = if (reduceAnimations) {
        0.25f
    } else {
        val transition = rememberInfiniteTransition(label = "underwaterBackdrop")
        val p by transition.animateFloat(
            initialValue = 0f,
            targetValue = 1f,
            animationSpec = infiniteRepeatable(
                animation = tween(durationMillis = 28000, easing = LinearEasing),
                repeatMode = RepeatMode.Restart
            ),
            label = "phase"
        )
        p
    }

    val orbStrength = if (darkMode) (if (supportsRichDepth) 0.34f else 0.24f) else 0.16f
    val bubbleColor = if (darkMode) FoamWhite else OceanBlue
    val fishColors = if (darkMode) {
        listOf(
            Turquoise.copy(alpha = 0.085f),
            OceanBlue.copy(alpha = 0.11f),
            SoftIndigo.copy(alpha = 0.085f)
        )
    } else {
        listOf(
            OceanBlue.copy(alpha = 0.06f),
            Turquoise.copy(alpha = 0.08f),
            SoftIndigo.copy(alpha = 0.05f)
        )
    }

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(bgBrush)
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val w = size.width
            val h = size.height
            val rad = phase * 2f * PI.toFloat()

            // 1. Slow drifting aurora glows (turkuaz, okyanus, mor) — pure radial gradients (zero blur cost!)
            val cyanCenter = Offset(
                x = w * (0.18f + 0.16f * sin(rad)),
                y = h * (0.12f + 0.06f * cos(rad))
            )
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(Turquoise.copy(alpha = orbStrength), Color.Transparent),
                    center = cyanCenter,
                    radius = w * 0.85f
                ),
                radius = w * 0.85f,
                center = cyanCenter
            )

            val oceanCenter = Offset(
                x = w * (0.85f - 0.18f * cos(rad)),
                y = h * (0.36f + 0.10f * sin(rad * 0.9f))
            )
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(OceanBlue.copy(alpha = orbStrength * 1.1f), Color.Transparent),
                    center = oceanCenter,
                    radius = w * 0.92f
                ),
                radius = w * 0.92f,
                center = oceanCenter
            )

            val purpleCenter = Offset(
                x = w * (0.42f + 0.22f * cos(rad + 1.4f)),
                y = h * (0.88f - 0.08f * sin(rad))
            )
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(SoftIndigo.copy(alpha = orbStrength * 0.82f), Color.Transparent),
                    center = purpleCenter,
                    radius = w * 0.88f
                ),
                radius = w * 0.88f,
                center = purpleCenter
            )

            // Soft diagonal water-surface caustic light rays near the top
            if (darkMode && supportsRichDepth) {
                val rayShift = 0.05f * sin(rad)
                drawLine(
                    brush = Brush.linearGradient(
                        colors = listOf(FoamWhite.copy(alpha = 0.06f), Color.Transparent),
                        start = Offset(w * (0.28f + rayShift), 0f),
                        end = Offset(w * (0.08f + rayShift), h * 0.42f)
                    ),
                    start = Offset(w * (0.28f + rayShift), 0f),
                    end = Offset(w * (0.08f + rayShift), h * 0.42f),
                    strokeWidth = w * 0.14f
                )
                drawLine(
                    brush = Brush.linearGradient(
                        colors = listOf(Turquoise.copy(alpha = 0.05f), Color.Transparent),
                        start = Offset(w * (0.72f - rayShift), 0f),
                        end = Offset(w * (0.50f - rayShift), h * 0.38f)
                    ),
                    start = Offset(w * (0.72f - rayShift), 0f),
                    end = Offset(w * (0.50f - rayShift), h * 0.38f),
                    strokeWidth = w * 0.11f
                )
            }

            // Skip ambient moving life on reduced-motion mode or keep ultra calm static dots
            val fishLimit = if (reduceAnimations) 0 else if (supportsRichDepth) ambientFish.size else 2
            for (i in 0 until fishLimit) {
                val f = ambientFish[i]
                val progress = (phase * f.speed + f.phase) % 1f
                val x = if (f.dir > 0f) {
                    -60.dp.toPx() + progress * (w + 120.dp.toPx())
                } else {
                    w + 60.dp.toPx() - progress * (w + 120.dp.toPx())
                }
                val bobY = h * f.yFrac + sin((progress * 4f * PI).toFloat()) * 14.dp.toPx()
                val fishLen = 34.dp.toPx() * f.scale
                val fishH = 14.dp.toPx() * f.scale
                val color = fishColors[f.tintIndex % fishColors.size]
                val path = Path().apply {
                    // Sleek minimalist fish silhouette pointing +X
                    moveTo(fishLen * 0.55f, 0f)
                    cubicTo(fishLen * 0.25f, -fishH * 0.9f, -fishLen * 0.25f, -fishH * 0.65f, -fishLen * 0.48f, -fishH * 0.08f)
                    lineTo(-fishLen * 0.85f, -fishH * 0.55f)
                    lineTo(-fishLen * 0.72f, 0f)
                    lineTo(-fishLen * 0.85f, fishH * 0.55f)
                    lineTo(-fishLen * 0.48f, fishH * 0.08f)
                    cubicTo(-fishLen * 0.25f, fishH * 0.65f, fishLen * 0.25f, fishH * 0.9f, fishLen * 0.55f, 0f)
                    close()
                }
                withTransform({
                    translate(left = x, top = bobY)
                    scale(scaleX = f.dir, scaleY = 1f, pivot = Offset.Zero)
                }) {
                    drawPath(path = path, color = color)
                }
            }

            // 3. Rising delicate bubbles
            val bubbleLimit = if (supportsRichDepth) ambientBubbles.size else 5
            for (i in 0 until bubbleLimit) {
                val b = ambientBubbles[i]
                val p = if (reduceAnimations) b.phase else (phase * b.speed * 1.8f + b.phase) % 1f
                val y = h * (1.06f - p * 1.16f)
                val x = w * b.xFrac + sin((p * 3f * PI + b.phase * 6f).toDouble()).toFloat() * b.swayAmp.dp.toPx()
                val r = b.radiusDp.dp.toPx()
                val alphaFade = (sin(p * PI).toFloat()).coerceIn(0f, 1f)
                val fillA = (if (darkMode) 0.14f else 0.10f) * alphaFade
                val strokeA = (if (darkMode) 0.30f else 0.20f) * alphaFade
                drawCircle(
                    color = bubbleColor.copy(alpha = fillA),
                    radius = r,
                    center = Offset(x, y)
                )
                drawCircle(
                    color = bubbleColor.copy(alpha = strokeA),
                    radius = r,
                    center = Offset(x, y),
                    style = Stroke(width = 0.8.dp.toPx())
                )
                // Tiny bubble specular highlight
                drawCircle(
                    color = FoamWhite.copy(alpha = (if (darkMode) 0.45f else 0.55f) * alphaFade),
                    radius = r * 0.28f,
                    center = Offset(x - r * 0.32f, y - r * 0.32f)
                )
            }
        }
    }
}

/**
 * Adds tactile underwater press feedback: gentle spring scale-down, expanding water ripple ring,
 * and subtle haptic tap. Automatically softens when LocalReduceAnimations is enabled.
 */
@Composable
fun Modifier.aquaTapFeedback(
    enabled: Boolean = true,
    interactionSource: MutableInteractionSource = remember { MutableInteractionSource() },
    rippleColor: Color = Turquoise
): Modifier {
    val reduce = LocalReduceAnimations.current
    val haptic = LocalHapticFeedback.current
    val scope = rememberCoroutineScope()
    val pressed by interactionSource.collectIsPressedAsState()
    val scale by animateFloatAsState(
        targetValue = if (enabled && pressed && !reduce) 0.968f else 1f,
        animationSpec = spring(dampingRatio = 0.65f, stiffness = Spring.StiffnessMedium),
        label = "aquaTapScale"
    )
    var rippleCenter by remember { mutableStateOf<Offset?>(null) }
    val rippleProgress by animateFloatAsState(
        targetValue = if (rippleCenter != null) 1f else 0f,
        animationSpec = tween(durationMillis = if (reduce) 0 else 420, easing = LinearEasing),
        label = "aquaRipple"
    )

    return this
        .graphicsLayer {
            scaleX = scale
            scaleY = scale
        }
        .pointerInput(enabled, reduce) {
            if (!enabled) return@pointerInput
            awaitPointerEventScope {
                while (true) {
                    val event = awaitPointerEvent()
                    val change = event.changes.firstOrNull() ?: continue
                    if (change.pressed && !change.previousPressed) {
                        haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                        if (!reduce) {
                            rippleCenter = change.position
                            scope.launch {
                                delay(430)
                                rippleCenter = null
                            }
                        }
                    }
                }
            }
        }
        .drawWithContent {
            drawContent()
            val center = rippleCenter
            if (center != null && rippleProgress > 0f && rippleProgress < 1f && !reduce) {
                val maxR = size.maxDimension * 0.55f
                val r = 12.dp.toPx() + maxR * rippleProgress
                val a = (1f - rippleProgress) * 0.34f
                drawCircle(
                    color = rippleColor.copy(alpha = a),
                    radius = r,
                    center = center,
                    style = Stroke(width = (2.5f * (1f - rippleProgress) + 0.6f).dp.toPx())
                )
            }
        }
}

/**
 * Rounded glowing underwater vector badge (clean replacement for emoji badges).
 */
@Composable
fun GlassIconBadge(
    icon: ImageVector,
    tint: Color,
    modifier: Modifier = Modifier,
    badgeSize: Dp = 36.dp,
    iconSize: Dp = 19.dp,
    cornerRadius: Dp = 11.dp
) {
    val isDark = LocalIsDarkTheme.current
    val bgAlpha = if (isDark) 0.22f else 0.14f
    val borderAlpha = if (isDark) 0.48f else 0.30f
    Box(
        modifier = modifier
            .size(badgeSize)
            .clip(RoundedCornerShape(cornerRadius))
            .background(tint.copy(alpha = bgAlpha))
            .border(0.9.dp, tint.copy(alpha = borderAlpha), RoundedCornerShape(cornerRadius)),
        contentAlignment = Alignment.Center
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = tint,
            modifier = Modifier.size(iconSize)
        )
    }
}

/**
 * Translucent underwater glass card with soft specular glow rim and optional habitat accent tint:
 * - "FRESH" -> turkuaz-yeşil
 * - "SALT" -> mavi-mor
 * - "BRACKISH" -> turkuaz-kum
 */
@Composable
fun AuroraCard(
    modifier: Modifier = Modifier,
    shape: Shape = RoundedCornerShape(24.dp),
    borderWidth: Dp = 1.dp,
    containerColor: Color = MaterialTheme.colorScheme.surfaceContainer,
    waterSystem: String? = null,
    onClick: (() -> Unit)? = null,
    content: @Composable BoxScope.() -> Unit
) {
    val isDark = LocalIsDarkTheme.current
    val rimColor = when (waterSystem?.uppercase()) {
        "FRESH", "PLANTED" -> FreshwaterGreen
        "SALT", "MARINE", "REEF" -> MarineBlue
        "BRACKISH" -> BrackishSand
        "COLD" -> ColdWaterAccent
        else -> Turquoise
    }
    val secondaryRim = when (waterSystem?.uppercase()) {
        "FRESH", "PLANTED" -> Turquoise
        "SALT", "MARINE", "REEF" -> SoftIndigo
        "BRACKISH" -> Turquoise
        else -> if (isDark) SoftIndigo else OceanBlue
    }
    val borderBrush = Brush.linearGradient(
        colors = listOf(
            (if (isDark) FoamWhite else Color.White).copy(alpha = if (isDark) 0.34f else 0.85f),
            rimColor.copy(alpha = if (isDark) 0.36f else 0.28f),
            secondaryRim.copy(alpha = if (isDark) 0.18f else 0.16f)
        )
    )
    val interactionSource = remember { MutableInteractionSource() }
    val tapModifier = if (onClick != null) {
        Modifier.aquaTapFeedback(enabled = true, interactionSource = interactionSource, rippleColor = rimColor)
    } else {
        Modifier
    }

    Surface(
        modifier = modifier
            .then(tapModifier)
            .border(width = borderWidth, brush = borderBrush, shape = shape),
        shape = shape,
        color = containerColor,
        tonalElevation = 0.dp,
        shadowElevation = if (isDark) 8.dp else 3.dp,
        interactionSource = interactionSource,
        onClick = { onClick?.invoke() },
        enabled = onClick != null
    ) {
        Box(content = content)
    }
}

@Composable
fun AuroraGradientButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    shape: Shape = RoundedCornerShape(18.dp),
    contentPadding: PaddingValues = PaddingValues(horizontal = 20.dp, vertical = 14.dp),
    waterSystem: String? = null,
    content: @Composable RowScope.() -> Unit
) {
    val brush = if (waterSystem != null) {
        Brush.horizontalGradient(
            colors = listOf(habitatPrimaryColor(waterSystem), OceanBlue)
        )
    } else {
        Brush.horizontalGradient(
            colors = listOf(OceanBlue, Turquoise)
        )
    }
    val interactionSource = remember { MutableInteractionSource() }
    Box(
        modifier = modifier
            .aquaTapFeedback(enabled = true, interactionSource = interactionSource, rippleColor = FoamWhite)
            .clip(shape)
            .background(brush)
            .border(0.9.dp, FoamWhite.copy(alpha = 0.42f), shape)
            .clickable(
                interactionSource = interactionSource,
                indication = ripple(color = FoamWhite),
                onClick = onClick
            )
            .padding(contentPadding),
        contentAlignment = Alignment.Center
    ) {
        CompositionLocalProvider(LocalContentColor provides FoamWhite) {
            Row(verticalAlignment = Alignment.CenterVertically, content = content)
        }
    }
}

@Composable
fun AuroraHeaderPill(
    text: String,
    modifier: Modifier = Modifier,
    accent: Color = Turquoise
) {
    val isDark = LocalIsDarkTheme.current
    val bg = if (isDark) Color(0xFF0A3354).copy(alpha = 0.82f) else accent.copy(alpha = 0.14f)
    val textColor = if (isDark) FoamWhite else Color(0xFF06253E)
    Box(
        modifier = modifier
            .clip(RoundedCornerShape(99.dp))
            .background(bg)
            .border(0.85.dp, accent.copy(alpha = if (isDark) 0.55f else 0.40f), RoundedCornerShape(99.dp))
            .padding(horizontal = 12.dp, vertical = 5.dp)
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.labelSmall,
            color = textColor,
            fontWeight = FontWeight.Bold
        )
    }
}
