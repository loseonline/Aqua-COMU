package com.example.ui.components

import android.os.Build
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.ripple
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.DeepNavy
import com.example.ui.theme.FoamWhite
import com.example.ui.theme.LocalReduceAnimations
import com.example.ui.theme.OceanBlue
import com.example.ui.theme.SoftIndigo
import com.example.ui.theme.Turquoise
import dev.chrisbanes.haze.HazeInput
import dev.chrisbanes.haze.HazeState
import dev.chrisbanes.haze.blur.HazeBlurStyle
import dev.chrisbanes.haze.blur.HazeColorEffect
import dev.chrisbanes.haze.blur.hazeBlur

data class AquaBottomTab(
    val route: String,
    val label: String,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector,
    val tag: String
)

/**
 * Floating frosted-glass bottom navigation bar powered by Chris Banes' Haze 2.3.0.
 * - Android 12+ (API 31+) with animations enabled: real-time blurred backdrop of scrolling content underneath.
 * - Older Android versions or "Animasyonları azalt": crisp semi-opaque glass fallback.
 * - Includes soft top-edge gradient fade, glowing rim, and spring-animated active tab icons.
 */
@Composable
fun AquaHazeBottomBar(
    tabs: List<AquaBottomTab>,
    currentRoute: String?,
    hazeState: HazeState,
    darkTheme: Boolean,
    onSelectTab: (AquaBottomTab) -> Unit,
    modifier: Modifier = Modifier
) {
    val reduceAnimations = LocalReduceAnimations.current
    val supportsHazeBlur = Build.VERSION.SDK_INT >= Build.VERSION_CODES.S && !reduceAnimations

    val shape = RoundedCornerShape(28.dp)
    val baseGlassColor = if (darkTheme) DeepNavy else FoamWhite
    val fallbackTint = if (darkTheme) Color(0xEB061A33) else Color(0xF0F2FBFF)
    val blurTintColor = if (darkTheme) Color(0xB8061A33) else Color(0xCCF2FBFF)

    val borderBrush = Brush.linearGradient(
        colors = listOf(
            (if (darkTheme) FoamWhite else Color.White).copy(alpha = if (darkTheme) 0.36f else 0.90f),
            Turquoise.copy(alpha = if (darkTheme) 0.38f else 0.32f),
            SoftIndigo.copy(alpha = if (darkTheme) 0.24f else 0.20f)
        )
    )

    val hazeStyle = remember(blurTintColor) {
        HazeBlurStyle {
            blurRadius(24.dp)
            colorEffects(listOf(HazeColorEffect.tint(blurTintColor)))
        }
    }

    Box(modifier = modifier.fillMaxWidth()) {
        // Soft gradient transition fading scrolling content cleanly under the floating glass bar
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(106.dp)
                .align(Alignment.BottomCenter)
                .background(
                    Brush.verticalGradient(
                        colors = listOf(
                            Color.Transparent,
                            baseGlassColor.copy(alpha = if (darkTheme) 0.42f else 0.45f),
                            baseGlassColor.copy(alpha = if (darkTheme) 0.80f else 0.84f)
                        )
                    )
                )
        )

        Box(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .navigationBarsPadding()
                .padding(horizontal = 14.dp, vertical = 10.dp)
                .widthIn(max = 580.dp)
                .fillMaxWidth()
                .shadow(
                    elevation = if (darkTheme) 16.dp else 8.dp,
                    shape = shape,
                    ambientColor = OceanBlue,
                    spotColor = DeepNavy
                )
                .clip(shape)
                .then(
                    if (supportsHazeBlur) {
                        Modifier.hazeBlur(
                            input = HazeInput.Sources(hazeState),
                            style = hazeStyle
                        )
                    } else {
                        Modifier.background(fallbackTint)
                    }
                )
                .border(width = 1.dp, brush = borderBrush, shape = shape)
                .padding(horizontal = 6.dp, vertical = 6.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.CenterVertically
            ) {
                tabs.forEach { tab ->
                    val selected = currentRoute == tab.route
                    val iconScale by animateFloatAsState(
                        targetValue = if (selected && !reduceAnimations) 1.15f else 1f,
                        animationSpec = spring(dampingRatio = 0.52f, stiffness = Spring.StiffnessMedium),
                        label = "tabScale_${tab.route}"
                    )
                    val iconOffsetY by animateFloatAsState(
                        targetValue = if (selected && !reduceAnimations) -2f else 0f,
                        animationSpec = spring(dampingRatio = 0.65f, stiffness = Spring.StiffnessMedium),
                        label = "tabLift_${tab.route}"
                    )
                    val contentColor by animateColorAsState(
                        targetValue = when {
                            selected && darkTheme -> FoamWhite
                            selected && !darkTheme -> DeepNavy
                            darkTheme -> Color(0xFFA9C8DE)
                            else -> Color(0xFF476985)
                        },
                        animationSpec = tween(if (reduceAnimations) 0 else 220),
                        label = "tabColor_${tab.route}"
                    )
                    val iconTint by animateColorAsState(
                        targetValue = when {
                            selected && darkTheme -> Turquoise
                            selected && !darkTheme -> OceanBlue
                            else -> contentColor
                        },
                        animationSpec = tween(if (reduceAnimations) 0 else 220),
                        label = "tabIconTint_${tab.route}"
                    )

                    val interactionSource = remember { MutableInteractionSource() }
                    Column(
                        modifier = Modifier
                            .weight(1f)
                            .clip(RoundedCornerShape(20.dp))
                            .clickable(
                                interactionSource = interactionSource,
                                indication = ripple(bounded = true, color = Turquoise),
                                onClick = { onSelectTab(tab) }
                            )
                            .padding(vertical = 6.dp, horizontal = 2.dp)
                            .testTag(tab.tag),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(14.dp))
                                .background(
                                    if (selected) {
                                        Brush.horizontalGradient(
                                            colors = listOf(
                                                OceanBlue.copy(alpha = if (darkTheme) 0.40f else 0.18f),
                                                Turquoise.copy(alpha = if (darkTheme) 0.30f else 0.16f)
                                            )
                                        )
                                    } else {
                                        Brush.horizontalGradient(listOf(Color.Transparent, Color.Transparent))
                                    }
                                )
                                .padding(horizontal = 14.dp, vertical = 5.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = if (selected) tab.selectedIcon else tab.unselectedIcon,
                                contentDescription = tab.label,
                                tint = iconTint,
                                modifier = Modifier
                                    .size(22.dp)
                                    .graphicsLayer {
                                        scaleX = iconScale
                                        scaleY = iconScale
                                        translationY = iconOffsetY
                                    }
                            )
                        }
                        Spacer(Modifier.height(2.dp))
                        Text(
                            text = tab.label,
                            style = MaterialTheme.typography.labelSmall.copy(fontSize = 10.5.sp),
                            color = contentColor,
                            fontWeight = if (selected) FontWeight.ExtraBold else FontWeight.SemiBold,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }
            }
        }
    }
}
