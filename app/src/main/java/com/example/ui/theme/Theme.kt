package com.example.ui.theme

import android.app.Activity
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.compositionLocalOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.unit.dp
import androidx.core.view.WindowCompat

/**
 * Global accessibility & battery-saver toggle: when true, ambient bubbles, fish,
 * flowing aurora drift, and spring water ripples simplify to calm static visuals.
 */
val LocalReduceAnimations = compositionLocalOf { false }

/**
 * Provides the active theme polarity cleanly to custom glass components.
 */
val LocalIsDarkTheme = compositionLocalOf { true }

private val AquaTankLightColorScheme = lightColorScheme(
    primary = OceanBlue,                    // #0A6EBD -> beyaz yazı okunaklı (5.3:1)
    onPrimary = FoamWhite,
    primaryContainer = Color(0xFFCDE9FC),
    onPrimaryContainer = DeepNavy,          // #061A33
    secondary = Turquoise,                  // #14D9C4 -> lacivert #061A33 yazı (10.2:1)
    onSecondary = DeepNavy,
    secondaryContainer = Color(0xFFCCF5F1),
    onSecondaryContainer = DeepNavy,
    tertiary = AuroraPurple,                // #6A48F0 -> beyaz yazı (5.4:1)
    onTertiary = FoamWhite,
    tertiaryContainer = Color(0xFFE5DEFF),
    onTertiaryContainer = Color(0xFF1E105E),
    background = CrispWhite,
    onBackground = InkDark,
    surface = FrostSurface,
    onSurface = InkDark,
    surfaceVariant = MistSurface,
    onSurfaceVariant = InkMuted,
    surfaceContainerLowest = Color.White,
    surfaceContainerLow = Color(0xFAFFFFFF),
    surfaceContainer = FrostSurface,
    surfaceContainerHigh = MistSurface,
    surfaceContainerHighest = Color(0xFFC5E1F2),
    outline = SlateBorder,
    outlineVariant = Color(0xFFC8E0EE),
    error = CoralAccent,                    // #FF6F61 -> lacivert #061A33 yazı (6.4:1)
    onError = DeepNavy,
    errorContainer = StatusDangerContainer,
    onErrorContainer = Color(0xFF5A110C)
)

private val AquaTankDarkColorScheme = darkColorScheme(
    primary = Turquoise,                    // #14D9C4 -> lacivert #061A33 yazı (10.2:1)
    onPrimary = DeepNavy,
    primaryContainer = Color(0xFF0E4070),   // Derin mavi -> köpük beyazı yazı
    onPrimaryContainer = FoamWhite,
    secondary = OceanBlue,                  // #0A6EBD -> köpük beyazı yazı
    onSecondary = FoamWhite,
    secondaryContainer = Color(0xFF103F63),
    onSecondaryContainer = FoamWhite,
    tertiary = AuroraPurple,                // #6A48F0 -> beyaz yazı (5.4:1)
    onTertiary = FoamWhite,
    tertiaryContainer = Color(0xFF332375),
    onTertiaryContainer = FoamWhite,
    background = DeepNavy,                  // #061A33 -> köpük beyazı #F2FBFF yazı
    onBackground = FoamWhite,
    surface = NavySurface,
    onSurface = FoamWhite,
    surfaceVariant = NavySurfaceHigh,
    onSurfaceVariant = InkLightMuted,
    surfaceContainerLowest = GlassVoid,
    surfaceContainerLow = Color(0xCE071F3A),
    surfaceContainer = NavySurface,
    surfaceContainerHigh = NavySurfaceHigh,
    surfaceContainerHighest = NavySurfaceHighest,
    outline = SlateBorderDark,
    outlineVariant = Color(0x33F2FBFF),
    error = CoralAccent,                    // #FF6F61 -> lacivert #061A33 yazı (6.4:1)
    onError = DeepNavy,
    errorContainer = StatusDangerContainerDark,
    onErrorContainer = Color(0xFFFFE5E2)
)

val AquaTankShapes = Shapes(
    small = RoundedCornerShape(14.dp),
    medium = RoundedCornerShape(20.dp),
    large = RoundedCornerShape(24.dp),
    extraLarge = RoundedCornerShape(30.dp)
)

@Composable
fun AquaTankTheme(
    darkTheme: Boolean = true,
    reduceAnimations: Boolean = false,
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) AquaTankDarkColorScheme else AquaTankLightColorScheme
    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as? Activity)?.window ?: return@SideEffect
            WindowCompat.getInsetsController(window, view).apply {
                isAppearanceLightStatusBars = !darkTheme
                isAppearanceLightNavigationBars = !darkTheme
            }
        }
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = AquaTankTypography,
        shapes = AquaTankShapes
    ) {
        // Guarantees NO Text/Icon anywhere ever falls back to Color.Black in dark mode
        CompositionLocalProvider(
            LocalReduceAnimations provides reduceAnimations,
            LocalIsDarkTheme provides darkTheme,
            LocalContentColor provides colorScheme.onBackground,
            content = content
        )
    }
}
