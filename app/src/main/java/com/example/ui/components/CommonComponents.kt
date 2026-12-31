package com.example.ui.components

import androidx.annotation.DrawableRes
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.ErrorOutline
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.Water
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.R
import com.example.ui.theme.BrackishSand
import com.example.ui.theme.ColdWaterAccent
import com.example.ui.theme.CoralAccent
import com.example.ui.theme.DeepNavy
import com.example.ui.theme.FoamWhite
import com.example.ui.theme.FreshwaterGreen
import com.example.ui.theme.FreshwaterTeal
import com.example.ui.theme.LocalIsDarkTheme
import com.example.ui.theme.LocalReduceAnimations
import com.example.ui.theme.MarineBlue
import com.example.ui.theme.MarinePurple
import com.example.ui.theme.OceanBlue
import com.example.ui.theme.StatusCaution
import com.example.ui.theme.StatusDanger
import com.example.ui.theme.StatusSafe
import com.example.ui.theme.Turquoise
import com.example.ui.theme.habitatPrimaryColor
import kotlin.math.cos
import kotlin.math.sin

@DrawableRes
fun speciesImageRes(imageKey: String): Int = when (imageKey) {
    "reef" -> R.drawable.img_hero_reef
    "shrimp" -> R.drawable.img_hero_shrimp
    "wizard" -> R.drawable.img_wizard_setup
    else -> R.drawable.img_hero_freshwater
}

@Composable
fun LocalAsyncImage(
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
 * Displays a verified Wikimedia Commons photograph via Coil (with disk cache + crossfade)
 * when available; otherwise displays the bundled habitat illustration honestly as fallback.
 */
@Composable
fun SpeciesPhotoImage(
    photoUrl: String,
    imageKey: String,
    contentDescription: String,
    modifier: Modifier = Modifier,
    contentScale: ContentScale = ContentScale.Crop
) {
    val fallbackRes = speciesImageRes(imageKey)
    val fallbackPainter = painterResource(fallbackRes)
    if (photoUrl.isNotBlank() && !LocalInspectionMode.current) {
        val context = androidx.compose.ui.platform.LocalContext.current
        val request = remember(photoUrl, context) {
            coil.request.ImageRequest.Builder(context)
                .data(photoUrl)
                .addHeader("User-Agent", "AquaCOMU/1.0 (https://comu.edu.tr; educational aquarium guide)")
                .crossfade(true)
                .build()
        }
        AsyncImage(
            model = request,
            contentDescription = contentDescription,
            placeholder = fallbackPainter,
            error = fallbackPainter,
            contentScale = contentScale,
            modifier = modifier
        )
    } else {
        LocalAsyncImage(
            resId = fallbackRes,
            contentDescription = contentDescription,
            contentScale = contentScale,
            modifier = modifier
        )
    }
}

/**
 * Habitat-tinted badge:
 * Tatlı su -> turkuaz-yeşil, Deniz -> mavi-mor, Acı su -> turkuaz-kum, Soğuk su -> buzul mavisi.
 */
@Composable
fun WaterSystemBadge(system: String, modifier: Modifier = Modifier) {
    val isDark = LocalIsDarkTheme.current
    val (label, startColor, endColor) = when (system.uppercase()) {
        "FRESH" -> Triple("Tatlı Su", FreshwaterTeal, FreshwaterGreen)
        "SALT" -> Triple("Deniz", MarineBlue, MarinePurple)
        "BRACKISH" -> Triple("Acı Su", FreshwaterTeal, BrackishSand)
        "COLD" -> Triple("Soğuk Su", ColdWaterAccent, OceanBlue)
        else -> Triple(system, Turquoise, OceanBlue)
    }
    val textColor = if (isDark) FoamWhite else Color(0xFF06253E)
    Box(
        modifier = modifier
            .clip(RoundedCornerShape(9.dp))
            .background(
                Brush.horizontalGradient(
                    colors = listOf(
                        startColor.copy(alpha = if (isDark) 0.28f else 0.20f),
                        endColor.copy(alpha = if (isDark) 0.26f else 0.18f)
                    )
                )
            )
            .border(
                width = 0.75.dp,
                brush = Brush.horizontalGradient(
                    colors = listOf(startColor.copy(alpha = 0.65f), endColor.copy(alpha = 0.55f))
                ),
                shape = RoundedCornerShape(9.dp)
            )
            .padding(horizontal = 8.dp, vertical = 3.5.dp)
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall,
            color = textColor,
            fontWeight = FontWeight.Bold,
            maxLines = 1
        )
    }
}

@Composable
fun DifficultyBadge(difficulty: String, modifier: Modifier = Modifier) {
    val isDark = LocalIsDarkTheme.current
    val color = when (difficulty.uppercase()) {
        "KOLAY" -> StatusSafe
        "ORTA" -> OceanBlue
        "ZOR" -> StatusCaution
        else -> StatusDanger
    }
    Box(
        modifier = modifier
            .clip(RoundedCornerShape(9.dp))
            .background(color.copy(alpha = if (isDark) 0.22f else 0.14f))
            .border(0.75.dp, color.copy(alpha = if (isDark) 0.52f else 0.35f), RoundedCornerShape(9.dp))
            .padding(horizontal = 8.dp, vertical = 3.5.dp)
    ) {
        Text(
            text = difficulty,
            style = MaterialTheme.typography.labelSmall,
            color = if (isDark) FoamWhite else color,
            fontWeight = FontWeight.Bold,
            maxLines = 1
        )
    }
}

@Composable
fun GradientBannerCard(
    @DrawableRes imageRes: Int,
    title: String,
    subtitle: String,
    modifier: Modifier = Modifier,
    height: Dp = 180.dp,
    badge: String? = null,
    waterSystem: String? = null,
    onClick: (() -> Unit)? = null,
    footerContent: (@Composable () -> Unit)? = null
) {
    val interactionSource = remember { MutableInteractionSource() }
    val accent = waterSystem?.let { habitatPrimaryColor(it) } ?: Turquoise
    val rimBrush = Brush.linearGradient(
        colors = listOf(
            FoamWhite.copy(alpha = 0.42f),
            accent.copy(alpha = 0.45f),
            MarinePurple.copy(alpha = 0.28f)
        )
    )

    Surface(
        modifier = modifier
            .fillMaxWidth()
            .height(height)
            .then(
                if (onClick != null) {
                    Modifier.aquaTapFeedback(enabled = true, interactionSource = interactionSource, rippleColor = accent)
                } else {
                    Modifier
                }
            )
            .border(1.dp, rimBrush, RoundedCornerShape(24.dp)),
        shape = RoundedCornerShape(24.dp),
        tonalElevation = 0.dp,
        shadowElevation = 10.dp,
        interactionSource = interactionSource,
        onClick = { onClick?.invoke() },
        enabled = onClick != null
    ) {
        Box(modifier = Modifier.fillMaxSize()) {
            LocalAsyncImage(
                resId = imageRes,
                contentDescription = title,
                modifier = Modifier.fillMaxSize()
            )
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        Brush.verticalGradient(
                            colors = listOf(
                                DeepNavy.copy(alpha = 0.20f),
                                DeepNavy.copy(alpha = 0.68f),
                                DeepNavy.copy(alpha = 0.92f)
                            )
                        )
                    )
            )
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(18.dp),
                verticalArrangement = Arrangement.SpaceBetween
            ) {
                if (badge != null) {
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(99.dp))
                            .background(
                                Brush.horizontalGradient(
                                    colors = listOf(OceanBlue.copy(alpha = 0.92f), accent.copy(alpha = 0.92f))
                                )
                            )
                            .border(0.75.dp, FoamWhite.copy(alpha = 0.45f), RoundedCornerShape(99.dp))
                            .padding(horizontal = 11.dp, vertical = 4.dp)
                    ) {
                        Text(
                            text = badge,
                            style = MaterialTheme.typography.labelSmall,
                            color = FoamWhite,
                            fontWeight = FontWeight.Bold
                        )
                    }
                } else {
                    Spacer(Modifier.height(4.dp))
                }
                Column {
                    Text(
                        text = title,
                        style = MaterialTheme.typography.headlineMedium,
                        color = FoamWhite,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis
                    )
                    Spacer(Modifier.height(4.dp))
                    Text(
                        text = subtitle,
                        style = MaterialTheme.typography.bodyMedium,
                        color = FoamWhite.copy(alpha = 0.88f),
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis
                    )
                    if (footerContent != null) {
                        Spacer(Modifier.height(10.dp))
                        footerContent()
                    }
                }
            }
        }
    }
}

@Composable
fun SectionHeader(
    title: String,
    subtitle: String? = null,
    modifier: Modifier = Modifier,
    accent: Color = Turquoise
) {
    Column(modifier = modifier.fillMaxWidth()) {
        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Box(
                modifier = Modifier
                    .width(4.dp)
                    .height(20.dp)
                    .clip(RoundedCornerShape(99.dp))
                    .background(
                        Brush.verticalGradient(colors = listOf(accent, OceanBlue))
                    )
            )
            Text(
                text = title,
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.onBackground
            )
        }
        if (!subtitle.isNullOrBlank()) {
            Spacer(Modifier.height(3.dp))
            Text(
                text = subtitle,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(start = 12.dp)
            )
        }
    }
}

@Composable
fun QuickMetricTile(
    icon: ImageVector,
    value: String,
    label: String,
    accent: Color,
    modifier: Modifier = Modifier
) {
    val isDark = LocalIsDarkTheme.current
    Surface(
        modifier = modifier.border(
            width = 0.9.dp,
            brush = Brush.linearGradient(
                colors = listOf(
                    (if (isDark) FoamWhite else Color.White).copy(alpha = if (isDark) 0.28f else 0.78f),
                    accent.copy(alpha = if (isDark) 0.34f else 0.22f)
                )
            ),
            shape = RoundedCornerShape(22.dp)
        ),
        shape = RoundedCornerShape(22.dp),
        color = MaterialTheme.colorScheme.surfaceContainer,
        tonalElevation = 0.dp,
        shadowElevation = if (isDark) 6.dp else 2.dp
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                GlassIconBadge(icon = icon, tint = accent, badgeSize = 28.dp, iconSize = 15.dp, cornerRadius = 8.dp)
                Spacer(Modifier.width(8.dp))
                Text(
                    text = label,
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
            Spacer(Modifier.height(8.dp))
            Text(
                text = value,
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.onSurface,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

/**
 * Designed underwater loading state with calm orbiting bubble indicator.
 */
@Composable
fun AquaLoadingState(
    message: String = "Sualtı verileri hazırlanıyor...",
    modifier: Modifier = Modifier
) {
    val reduce = LocalReduceAnimations.current
    val angle = if (reduce) {
        0f
    } else {
        val transition = rememberInfiniteTransition(label = "aquaLoader")
        val a by transition.animateFloat(
            initialValue = 0f,
            targetValue = 360f,
            animationSpec = infiniteRepeatable(
                animation = tween(1800, easing = LinearEasing),
                repeatMode = RepeatMode.Restart
            ),
            label = "loaderAngle"
        )
        a
    }

    AuroraCard(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(26.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 32.dp, horizontal = 24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Canvas(modifier = Modifier.size(56.dp)) {
                val r = size.minDimension * 0.36f
                val center = Offset(size.width / 2f, size.height / 2f)
                drawCircle(
                    color = OceanBlue.copy(alpha = 0.25f),
                    radius = r,
                    center = center,
                    style = Stroke(width = 3.dp.toPx())
                )
                for (i in 0..2) {
                    val deg = (angle + i * 120f) * (Math.PI / 180.0)
                    val bx = center.x + (r * cos(deg)).toFloat()
                    val by = center.y + (r * sin(deg)).toFloat()
                    val dotColor = when (i) {
                        0 -> Turquoise
                        1 -> OceanBlue
                        else -> MarinePurple
                    }
                    drawCircle(color = dotColor, radius = (5.5f - i * 0.9f).dp.toPx(), center = Offset(bx, by))
                }
            }
            Text(
                text = message,
                style = MaterialTheme.typography.titleSmall,
                color = MaterialTheme.colorScheme.onSurface,
                textAlign = TextAlign.Center
            )
        }
    }
}

/**
 * Designed empty state with soft underwater badge, friendly guidance, and optional action button.
 */
@Composable
fun AquaEmptyState(
    title: String,
    description: String,
    modifier: Modifier = Modifier,
    icon: ImageVector = Icons.Rounded.Water,
    accent: Color = Turquoise,
    actionLabel: String? = null,
    onAction: (() -> Unit)? = null
) {
    AuroraCard(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(26.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 30.dp, horizontal = 24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            GlassIconBadge(icon = icon, tint = accent, badgeSize = 62.dp, iconSize = 30.dp, cornerRadius = 18.dp)
            Text(
                text = title,
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.onSurface,
                textAlign = TextAlign.Center
            )
            Text(
                text = description,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                textAlign = TextAlign.Center
            )
            if (actionLabel != null && onAction != null) {
                Spacer(Modifier.height(4.dp))
                AuroraGradientButton(onClick = onAction) {
                    Text(actionLabel, style = MaterialTheme.typography.labelLarge)
                }
            }
        }
    }
}

/**
 * Designed coral error state with retry action.
 */
@Composable
fun AquaErrorState(
    title: String = "Bir sorun oluştu",
    description: String,
    modifier: Modifier = Modifier,
    retryLabel: String = "Tekrar Dene",
    onRetry: (() -> Unit)? = null
) {
    AuroraCard(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(26.dp),
        containerColor = MaterialTheme.colorScheme.errorContainer.copy(alpha = 0.78f)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 26.dp, horizontal = 22.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            GlassIconBadge(
                icon = Icons.Rounded.ErrorOutline,
                tint = CoralAccent,
                badgeSize = 54.dp,
                iconSize = 28.dp,
                cornerRadius = 16.dp
            )
            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onErrorContainer,
                textAlign = TextAlign.Center
            )
            Text(
                text = description,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onErrorContainer.copy(alpha = 0.9f),
                textAlign = TextAlign.Center
            )
            if (onRetry != null) {
                Spacer(Modifier.height(4.dp))
                AuroraGradientButton(onClick = onRetry) {
                    Icon(Icons.Rounded.Refresh, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(Modifier.width(8.dp))
                    Text(retryLabel, style = MaterialTheme.typography.labelLarge)
                }
            }
        }
    }
}
