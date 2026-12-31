package com.example.ui.components

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.ui.theme.DeepNavy
import com.example.ui.theme.FoamWhite
import com.example.ui.theme.LocalReduceAnimations
import com.example.ui.theme.OceanBlue
import com.example.ui.theme.SoftIndigo
import com.example.ui.theme.Turquoise
import kotlinx.coroutines.delay
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

/**
 * Animated cold-launch splash sequence:
 * 1) A glowing water droplet falls from above
 * 2) On impact, concentric turquoise/blue ripple rings expand outward with micro-bubbles
 * 3) The AquaÇOMÜ circular emblem and title emerge softly, then fade into the app.
 */
@Composable
fun AquaSplashOverlay(
    onFinished: () -> Unit
) {
    val reduce = LocalReduceAnimations.current
    val timeline = remember { Animatable(0f) }
    val exitAlpha = remember { Animatable(1f) }

    LaunchedEffect(reduce) {
        if (reduce) {
            timeline.snapTo(1f)
            delay(500)
            exitAlpha.animateTo(0f, animationSpec = tween(220))
            onFinished()
        } else {
            timeline.animateTo(
                targetValue = 1f,
                animationSpec = tween(durationMillis = 1950, easing = LinearEasing)
            )
            delay(280)
            exitAlpha.animateTo(
                targetValue = 0f,
                animationSpec = tween(durationMillis = 420, easing = FastOutSlowInEasing)
            )
            onFinished()
        }
    }

    val t = timeline.value
    // Phase 1: Drop falls (0.0 -> 0.34)
    val dropProgress = (t / 0.34f).coerceIn(0f, 1f)
    val dropVisible = t < 0.36f
    // Phase 2: Ripples expand outward (0.31 -> 0.88)
    val rippleProgress = ((t - 0.31f) / 0.57f).coerceIn(0f, 1f)
    // Phase 3: Emblem & text emerge (0.42 -> 0.88)
    val logoProgress = ((t - 0.42f) / 0.44f).coerceIn(0f, 1f)
    val easedLogo = FastOutSlowInEasing.transform(logoProgress)
    val textProgress = ((t - 0.56f) / 0.34f).coerceIn(0f, 1f)

    Box(
        modifier = Modifier
            .fillMaxSize()
            .graphicsLayer { alpha = exitAlpha.value }
            .background(
                Brush.verticalGradient(
                    colors = listOf(
                        Color(0xFF031124),
                        DeepNavy,
                        Color(0xFF082447),
                        Color(0xFF041428)
                    )
                )
            )
            .clickable(
                interactionSource = remember { MutableInteractionSource() },
                indication = null,
                onClick = onFinished
            )
            .testTag("splash_overlay"),
        contentAlignment = Alignment.Center
    ) {
        // Animated aurora halo, falling droplet, concentric ripples, and scatter bubbles
        Canvas(modifier = Modifier.fillMaxSize()) {
            val center = Offset(size.width / 2f, size.height * 0.44f)

            // Soft ambient turquoise-blue-purple radial bloom
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(
                        OceanBlue.copy(alpha = 0.36f),
                        SoftIndigo.copy(alpha = 0.16f),
                        Color.Transparent
                    ),
                    center = center,
                    radius = size.minDimension * 0.72f
                ),
                radius = size.minDimension * 0.72f,
                center = center
            )

            // Falling teardrop with vertical stretch & glowing trail
            if (dropVisible && !reduce) {
                val easedFall = dropProgress * dropProgress
                val startY = size.height * 0.12f
                val curY = startY + (center.y - startY) * easedFall
                val dropR = 13.dp.toPx()

                // Falling trail streak
                drawLine(
                    brush = Brush.verticalGradient(
                        colors = listOf(Color.Transparent, Turquoise.copy(alpha = 0.45f)),
                        startY = curY - 54.dp.toPx(),
                        endY = curY
                    ),
                    start = Offset(center.x, curY - 54.dp.toPx()),
                    end = Offset(center.x, curY),
                    strokeWidth = 3.dp.toPx()
                )

                val dropPath = Path().apply {
                    moveTo(center.x, curY - dropR * 2.0f)
                    cubicTo(
                        center.x + dropR * 0.9f, curY - dropR * 0.6f,
                        center.x + dropR * 1.15f, curY + dropR * 0.35f,
                        center.x, curY + dropR
                    )
                    cubicTo(
                        center.x - dropR * 1.15f, curY + dropR * 0.35f,
                        center.x - dropR * 0.9f, curY - dropR * 0.6f,
                        center.x, curY - dropR * 2.0f
                    )
                    close()
                }
                drawPath(
                    path = dropPath,
                    brush = Brush.verticalGradient(
                        colors = listOf(FoamWhite, Turquoise, OceanBlue),
                        startY = curY - dropR * 2f,
                        endY = curY + dropR
                    )
                )
            }

            // Concentric expanding water ripples after drop impact
            if (rippleProgress > 0f && !reduce) {
                val maxR = size.minDimension * 0.56f
                listOf(0f, 0.18f, 0.36f).forEachIndexed { idx, delayFrac ->
                    val local = ((rippleProgress - delayFrac) / (1f - delayFrac)).coerceIn(0f, 1f)
                    if (local > 0f && local < 1f) {
                        val r = 18.dp.toPx() + maxR * FastOutSlowInEasing.transform(local)
                        val alpha = (1f - local) * (0.68f - idx * 0.15f)
                        val color = when (idx) {
                            0 -> Turquoise
                            1 -> FoamWhite
                            else -> SoftIndigo
                        }
                        drawCircle(
                            color = color.copy(alpha = alpha),
                            radius = r,
                            center = center,
                            style = Stroke(width = (3.4f - local * 2.2f).coerceAtLeast(0.8f).dp.toPx())
                        )
                    }
                }

                // Tiny splash bubbles radiating gently upward
                for (i in 0..7) {
                    val angle = (i / 8f) * 2f * PI.toFloat() + 0.25f
                    val dist = 36.dp.toPx() + size.minDimension * 0.30f * rippleProgress
                    val bx = center.x + cos(angle) * dist
                    val by = center.y + sin(angle) * dist - (rippleProgress * 46.dp.toPx())
                    val ba = (sin(rippleProgress * PI).toFloat()).coerceIn(0f, 1f) * 0.58f
                    val br = (2.8f + (i % 3) * 1.4f).dp.toPx()
                    drawCircle(color = FoamWhite.copy(alpha = ba * 0.3f), radius = br, center = Offset(bx, by))
                    drawCircle(
                        color = Turquoise.copy(alpha = ba),
                        radius = br,
                        center = Offset(bx, by),
                        style = Stroke(width = 1.dp.toPx())
                    )
                }
            }
        }

        // Emerging chosen AquaÇOMÜ circular emblem & brand text
        Column(
            modifier = Modifier
                .padding(horizontal = 32.dp)
                .graphicsLayer {
                    translationY = -20.dp.toPx()
                },
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Box(
                modifier = Modifier
                    .size(188.dp)
                    .graphicsLayer {
                        val s = 0.72f + 0.28f * easedLogo
                        scaleX = s
                        scaleY = s
                        alpha = easedLogo
                    }
                    .shadow(
                        elevation = (28f * easedLogo).dp,
                        shape = CircleShape,
                        ambientColor = Turquoise,
                        spotColor = OceanBlue
                    )
                    .clip(CircleShape)
                    .border(
                        width = 2.dp,
                        brush = Brush.linearGradient(
                            colors = listOf(Turquoise, FoamWhite.copy(alpha = 0.8f), SoftIndigo)
                        ),
                        shape = CircleShape
                    ),
                contentAlignment = Alignment.Center
            ) {
                Image(
                    painter = painterResource(id = R.drawable.ic_aquacomu_logo),
                    contentDescription = "AquaÇOMÜ Logo",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                )
            }

            Spacer(Modifier.height(22.dp))

            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.graphicsLayer {
                    alpha = textProgress
                    translationY = (1f - textProgress) * 18.dp.toPx()
                }
            ) {
                Text(
                    text = "AquaÇOMÜ",
                    style = MaterialTheme.typography.displayMedium.copy(letterSpacing = 0.5.sp),
                    color = FoamWhite,
                    fontWeight = FontWeight.ExtraBold,
                    textAlign = TextAlign.Center
                )
                Spacer(Modifier.height(6.dp))
                Text(
                    text = "Sualtı Bakım & Kurulum Rehberi",
                    style = MaterialTheme.typography.bodyMedium,
                    color = Turquoise.copy(alpha = 0.92f),
                    fontWeight = FontWeight.SemiBold,
                    textAlign = TextAlign.Center
                )
            }
        }
    }
}
