package com.example.ui.components

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.clipPath
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.ui.theme.CoralAccent
import com.example.ui.theme.FoamWhite
import com.example.ui.theme.LocalIsDarkTheme
import com.example.ui.theme.LocalReduceAnimations
import com.example.ui.theme.OceanBlue
import com.example.ui.theme.SoftIndigo
import com.example.ui.theme.StatusCaution
import com.example.ui.theme.StatusSafe
import com.example.ui.theme.Turquoise
import kotlin.math.PI
import kotlin.math.sin

/**
 * Animated wave-shaped progress bar designed for the Setup Wizard and guided steps.
 */
@Composable
fun AquaWaveProgressBar(
    progress: Float,
    modifier: Modifier = Modifier,
    barHeight: Dp = 14.dp
) {
    val reduce = LocalReduceAnimations.current
    val isDark = LocalIsDarkTheme.current
    val animatedProgress by animateFloatAsState(
        targetValue = progress.coerceIn(0f, 1f),
        animationSpec = tween(durationMillis = if (reduce) 0 else 480, easing = FastOutSlowInEasing),
        label = "waveProgress"
    )
    val wavePhase = if (reduce) {
        0f
    } else {
        val transition = rememberInfiniteTransition(label = "waveProgressPhase")
        val p by transition.animateFloat(
            initialValue = 0f,
            targetValue = (2f * PI).toFloat(),
            animationSpec = infiniteRepeatable(
                animation = tween(2600, easing = LinearEasing),
                repeatMode = RepeatMode.Restart
            ),
            label = "phase"
        )
        p
    }

    Canvas(
        modifier = modifier
            .fillMaxWidth()
            .height(barHeight)
    ) {
        val trackY = size.height / 2f
        val stroke = (size.height * 0.44f).coerceAtLeast(5.dp.toPx())
        val trackColor = if (isDark) FoamWhite.copy(alpha = 0.14f) else OceanBlue.copy(alpha = 0.14f)

        // Base track
        drawLine(
            color = trackColor,
            start = Offset(stroke / 2f, trackY),
            end = Offset(size.width - stroke / 2f, trackY),
            strokeWidth = stroke,
            cap = StrokeCap.Round
        )

        val fillEnd = (size.width * animatedProgress).coerceAtLeast(stroke)
        val path = Path().apply {
            val steps = 40
            val amp = if (reduce) 0f else size.height * 0.16f
            for (i in 0..steps) {
                val t = i / steps.toFloat()
                val x = (stroke / 2f) + t * (fillEnd - stroke).coerceAtLeast(0f)
                val y = trackY + sin(t * 10f + wavePhase) * amp
                if (i == 0) moveTo(x, y) else lineTo(x, y)
            }
        }
        drawPath(
            path = path,
            brush = Brush.horizontalGradient(
                colors = listOf(OceanBlue, Turquoise, SoftIndigo)
            ),
            style = Stroke(width = stroke, cap = StrokeCap.Round)
        )
        // Bright glowing water crest bead
        if (animatedProgress > 0.02f) {
            val beadX = (fillEnd - stroke / 2f).coerceIn(stroke / 2f, size.width - stroke / 2f)
            drawCircle(
                color = FoamWhite.copy(alpha = 0.85f),
                radius = stroke * 0.36f,
                center = Offset(beadX, trackY + if (reduce) 0f else sin(10f + wavePhase) * size.height * 0.16f)
            )
        }
    }
}

/**
 * Animated filling glass tank graphic for the Aquarium Volume Calculator.
 */
@Composable
fun AquaTankFillVisual(
    fillFraction: Float,
    netLitersLabel: String,
    subtitleLabel: String = "Tahmini Net Su",
    modifier: Modifier = Modifier,
    height: Dp = 156.dp
) {
    val reduce = LocalReduceAnimations.current
    val isDark = LocalIsDarkTheme.current
    val animatedFill by animateFloatAsState(
        targetValue = fillFraction.coerceIn(0.08f, 0.94f),
        animationSpec = tween(durationMillis = if (reduce) 0 else 650, easing = FastOutSlowInEasing),
        label = "tankFill"
    )
    val wavePhase = if (reduce) {
        0f
    } else {
        val transition = rememberInfiniteTransition(label = "tankWave")
        val p by transition.animateFloat(
            initialValue = 0f,
            targetValue = (2f * PI).toFloat(),
            animationSpec = infiniteRepeatable(
                animation = tween(3200, easing = LinearEasing),
                repeatMode = RepeatMode.Restart
            ),
            label = "tankWavePhase"
        )
        p
    }

    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(height),
        contentAlignment = Alignment.Center
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val pad = 6.dp.toPx()
            val tankRectW = size.width - pad * 2f
            val tankRectH = size.height - pad * 2f
            val corner = 18.dp.toPx()
            val clipPath = Path().apply {
                addRoundRect(
                    androidx.compose.ui.geometry.RoundRect(
                        left = pad,
                        top = pad,
                        right = pad + tankRectW,
                        bottom = pad + tankRectH,
                        cornerRadius = CornerRadius(corner, corner)
                    )
                )
            }

            // Glass background
            drawRoundRect(
                color = if (isDark) Color(0xFF041528).copy(alpha = 0.72f) else Color(0xFFDDF1FA),
                topLeft = Offset(pad, pad),
                size = Size(tankRectW, tankRectH),
                cornerRadius = CornerRadius(corner, corner)
            )

            clipPath(clipPath) {
                val waterTopY = pad + tankRectH * (1f - animatedFill)
                val waveAmp = if (reduce) 0f else 6.dp.toPx()
                val waterPath = Path().apply {
                    moveTo(pad, pad + tankRectH)
                    lineTo(pad, waterTopY)
                    val steps = 36
                    for (i in 0..steps) {
                        val t = i / steps.toFloat()
                        val x = pad + t * tankRectW
                        val y = waterTopY + sin(t * 2f * PI.toFloat() * 1.6f + wavePhase) * waveAmp
                        lineTo(x, y)
                    }
                    lineTo(pad + tankRectW, pad + tankRectH)
                    close()
                }
                drawPath(
                    path = waterPath,
                    brush = Brush.verticalGradient(
                        colors = listOf(
                            Turquoise.copy(alpha = 0.65f),
                            OceanBlue.copy(alpha = 0.78f),
                            Color(0xFF062548).copy(alpha = 0.90f)
                        ),
                        startY = waterTopY,
                        endY = pad + tankRectH
                    )
                )

                // Sand/substrate layer at tank bottom
                drawRect(
                    brush = Brush.verticalGradient(
                        colors = listOf(Color(0xFFE0BA79).copy(alpha = 0.72f), Color(0xFFA78249).copy(alpha = 0.85f))
                    ),
                    topLeft = Offset(pad, pad + tankRectH - 16.dp.toPx()),
                    size = Size(tankRectW, 16.dp.toPx())
                )

                // Tiny rising tank bubbles
                val bubbles = listOf(0.18f, 0.36f, 0.62f, 0.81f)
                bubbles.forEachIndexed { idx, xFrac ->
                    val bp = if (reduce) 0.5f else ((wavePhase / (2f * PI.toFloat()) + idx * 0.27f) % 1f)
                    val by = (pad + tankRectH - 18.dp.toPx()) - bp * (tankRectH * animatedFill - 18.dp.toPx()).coerceAtLeast(10f)
                    drawCircle(
                        color = FoamWhite.copy(alpha = 0.42f * sin(bp * PI).toFloat()),
                        radius = (2.5f + idx % 2).dp.toPx(),
                        center = Offset(pad + tankRectW * xFrac, by)
                    )
                }
            }

            // Glass rim stroke
            drawRoundRect(
                brush = Brush.linearGradient(
                    colors = listOf(
                        FoamWhite.copy(alpha = if (isDark) 0.50f else 0.90f),
                        Turquoise.copy(alpha = 0.45f),
                        FoamWhite.copy(alpha = 0.18f)
                    )
                ),
                topLeft = Offset(pad, pad),
                size = Size(tankRectW, tankRectH),
                cornerRadius = CornerRadius(corner, corner),
                style = Stroke(width = 1.6.dp.toPx())
            )
        }

        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(
                text = netLitersLabel,
                style = MaterialTheme.typography.displayMedium,
                color = FoamWhite,
                fontWeight = FontWeight.ExtraBold
            )
            Text(
                text = subtitleLabel,
                style = MaterialTheme.typography.labelMedium,
                color = FoamWhite.copy(alpha = 0.90f)
            )
        }
    }
}

/**
 * Color-coded animated arc gauge for the readiness quiz / water risk report.
 */
@Composable
fun AquaGaugeMeter(
    fraction: Float,
    valueLabel: String,
    captionLabel: String,
    modifier: Modifier = Modifier,
    size: Dp = 156.dp
) {
    val reduce = LocalReduceAnimations.current
    val isDark = LocalIsDarkTheme.current
    val target = fraction.coerceIn(0f, 1f)
    val animated by animateFloatAsState(
        targetValue = target,
        animationSpec = tween(durationMillis = if (reduce) 0 else 800, easing = FastOutSlowInEasing),
        label = "gauge"
    )
    val activeColor = when {
        target >= 0.75f -> StatusSafe
        target >= 0.45f -> StatusCaution
        else -> CoralAccent
    }

    Box(modifier = modifier.size(size), contentAlignment = Alignment.Center) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val stroke = 14.dp.toPx()
            val inset = stroke / 2f + 4.dp.toPx()
            val arcSize = Size(this.size.width - inset * 2f, this.size.height - inset * 2f)
            val startAngle = 140f
            val fullSweep = 260f

            drawArc(
                color = if (isDark) FoamWhite.copy(alpha = 0.14f) else OceanBlue.copy(alpha = 0.14f),
                startAngle = startAngle,
                sweepAngle = fullSweep,
                useCenter = false,
                topLeft = Offset(inset, inset),
                size = arcSize,
                style = Stroke(width = stroke, cap = StrokeCap.Round)
            )
            drawArc(
                brush = Brush.sweepGradient(
                    colors = listOf(CoralAccent, StatusCaution, StatusSafe, Turquoise)
                ),
                startAngle = startAngle,
                sweepAngle = fullSweep * animated,
                useCenter = false,
                topLeft = Offset(inset, inset),
                size = arcSize,
                style = Stroke(width = stroke, cap = StrokeCap.Round)
            )
        }
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(
                text = valueLabel,
                style = MaterialTheme.typography.headlineLarge,
                color = activeColor,
                fontWeight = FontWeight.ExtraBold
            )
            Text(
                text = captionLabel,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

/**
 * Celebratory rising bubble burst overlay for successful quizzes or completed milestones.
 */
@Composable
fun AquaBubbleCelebration(
    active: Boolean,
    modifier: Modifier = Modifier
) {
    val reduce = LocalReduceAnimations.current
    if (!active || reduce) return

    val transition = rememberInfiniteTransition(label = "bubbleCelebration")
    val t by transition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(3600, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "celebrationT"
    )

    Canvas(modifier = modifier.fillMaxSize()) {
        val count = 16
        for (i in 0 until count) {
            val seed = (i * 0.618f) % 1f
            val p = (t + seed) % 1f
            val x = size.width * ((i + 0.5f) / count) + sin((p * 4f * PI + i).toDouble()).toFloat() * 14.dp.toPx()
            val y = size.height * (1.05f - p * 1.15f)
            val r = (3.5f + (i % 4) * 1.8f).dp.toPx()
            val color = when (i % 3) {
                0 -> Turquoise
                1 -> FoamWhite
                else -> StatusSafe
            }
            val a = (sin(p * PI).toFloat()).coerceIn(0f, 1f) * 0.55f
            drawCircle(color = color.copy(alpha = a * 0.4f), radius = r, center = Offset(x, y))
            drawCircle(
                color = color.copy(alpha = a),
                radius = r,
                center = Offset(x, y),
                style = Stroke(width = 1.dp.toPx())
            )
        }
    }
}
