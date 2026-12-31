package com.example.ui.components

import androidx.activity.compose.BackHandler
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AddCircleOutline
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.DeviceThermostat
import androidx.compose.material.icons.rounded.Eco
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material.icons.rounded.FavoriteBorder
import androidx.compose.material.icons.rounded.HealthAndSafety
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.Restaurant
import androidx.compose.material.icons.rounded.Science
import androidx.compose.material.icons.rounded.Verified
import androidx.compose.material.icons.rounded.WaterDrop
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.util.lerp
import com.example.data.local.SpeciesEntity
import com.example.data.local.TankEntity
import com.example.ui.PhotoFetchState
import com.example.ui.theme.CoralAccent
import com.example.ui.theme.LocalReduceAnimations
import com.example.ui.theme.OceanBlue
import com.example.ui.theme.PlantAccent
import com.example.ui.theme.StatusCaution
import com.example.ui.theme.StatusDanger
import com.example.ui.theme.StatusSafe
import com.example.ui.theme.Turquoise
import kotlinx.coroutines.launch
import kotlin.math.roundToInt

/**
 * Origin snapshot captured when the user taps any species card.
 * Morphs softly into a floating rounded sheet over a richly blurred frosted backdrop.
 */
data class SpeciesCardOrigin(
    val species: SpeciesEntity,
    val rect: Rect? = null
)

@Composable
fun SpeciesExpandOverlay(
    origin: SpeciesCardOrigin,
    liveSpecies: SpeciesEntity = origin.species,
    photoState: PhotoFetchState = PhotoFetchState.IDLE,
    onEnsurePhoto: (SpeciesEntity, Boolean) -> Unit = { _, _ -> },
    isFavorite: Boolean,
    tanks: List<TankEntity>,
    onToggleFavorite: (String) -> Unit,
    onAddToTank: (Long, String, Int) -> Unit,
    onProgressChanged: (Float) -> Unit,
    onDismissFinished: () -> Unit
) {
    val density = LocalDensity.current
    val uriHandler = LocalUriHandler.current
    val reduceAnimations = LocalReduceAnimations.current
    val scope = rememberCoroutineScope()
    val progress = remember(origin.species.id) { Animatable(0f) }
    var isClosing by remember { mutableStateOf(false) }
    var showAddTankDialog by remember { mutableStateOf(false) }

    val startClose: () -> Unit = {
        if (!isClosing) {
            isClosing = true
            scope.launch {
                progress.animateTo(
                    targetValue = 0f,
                    animationSpec = tween(durationMillis = if (reduceAnimations) 120 else 280, easing = FastOutSlowInEasing)
                )
                onProgressChanged(0f)
                onDismissFinished()
            }
        }
    }

    LaunchedEffect(origin.species.id) {
        if (reduceAnimations) {
            progress.animateTo(targetValue = 1f, animationSpec = tween(durationMillis = 120))
        } else {
            progress.animateTo(
                targetValue = 1f,
                animationSpec = spring(
                    dampingRatio = 0.88f,
                    stiffness = Spring.StiffnessMediumLow
                )
            )
        }
    }

    LaunchedEffect(progress.value) {
        onProgressChanged(progress.value.coerceIn(0f, 1f))
    }

    BackHandler(enabled = true) { startClose() }

    val sp = liveSpecies
    LaunchedEffect(sp.id) {
        onEnsurePhoto(sp, false)
    }
    val p = progress.value.coerceIn(0f, 1f)
    val contentAlpha = ((p - 0.16f) / 0.56f).coerceIn(0f, 1f)
    val statusTop = WindowInsets.statusBars.asPaddingValues().calculateTopPadding()
    val navBottom = WindowInsets.navigationBars.asPaddingValues().calculateBottomPadding()

    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
        val fullW = constraints.maxWidth.toFloat()
        val fullH = constraints.maxHeight.toFloat()

        // Dreamy soft frosted glass veil (pairs with 32dp Gaussian blur on underlying Scaffold)
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        colors = listOf(
                            Color(0xFF0A1422).copy(alpha = 0.44f * p),
                            Color(0xFF102438).copy(alpha = 0.50f * p),
                            Color(0xFF08101C).copy(alpha = 0.58f * p)
                        )
                    )
                )
                .clickable(
                    interactionSource = remember { MutableInteractionSource() },
                    indication = null,
                    onClick = startClose
                )
        )

        val insetX = with(density) { 10.dp.toPx() }
        val insetTop = with(density) { (statusTop + 8.dp).toPx() }
        val insetBottom = with(density) { (navBottom + 10.dp).toPx() }

        val targetLeft = insetX
        val targetTop = insetTop
        val targetWidth = (fullW - insetX * 2f).coerceAtLeast(180f)
        val targetHeight = (fullH - insetTop - insetBottom).coerceAtLeast(240f)

        val originRect = origin.rect ?: Rect(
            left = fullW * 0.08f,
            top = fullH * 0.30f,
            right = fullW * 0.92f,
            bottom = fullH * 0.52f
        )

        val curLeft = lerp(originRect.left, targetLeft, p)
        val curTop = lerp(originRect.top, targetTop, p)
        val curWidthPx = lerp(originRect.width.coerceAtLeast(120f), targetWidth, p)
        val curHeightPx = lerp(originRect.height.coerceAtLeast(96f), targetHeight, p)
        // Always stay softly rounded — never harsh sharp edges!
        val curCorner = lerp(22f, 30f, p).dp
        val curHeroHeight = lerp(originRect.height.coerceAtLeast(120f) / density.density, 280f, p).dp

        Surface(
            modifier = Modifier
                .offset { IntOffset(curLeft.roundToInt(), curTop.roundToInt()) }
                .width(with(density) { curWidthPx.toDp() })
                .height(with(density) { curHeightPx.toDp() })
                .border(
                    width = 1.dp,
                    brush = Brush.verticalGradient(
                        colors = listOf(
                            Color.White.copy(alpha = 0.42f * p),
                            Color(0xFF1AD6E5).copy(alpha = 0.24f * p),
                            Color.White.copy(alpha = 0.12f * p)
                        )
                    ),
                    shape = RoundedCornerShape(curCorner)
                )
                .graphicsLayer {
                    shadowElevation = (36f * p.coerceAtLeast(0.35f)).dp.toPx()
                },
            shape = RoundedCornerShape(curCorner),
            color = MaterialTheme.colorScheme.background.copy(alpha = 0.94f),
            tonalElevation = 0.dp
        ) {
            Box(modifier = Modifier.fillMaxSize()) {
                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(bottom = 28.dp),
                    verticalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    // Morphing Hero Image Header with soft ambient blurred glow
                    item {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(curHeroHeight)
                        ) {
                            // Subtle blurred ambient photo bloom underneath on Android 12+
                            SpeciesPhotoImage(
                                photoUrl = sp.photoUrl,
                                imageKey = sp.imageKey,
                                contentDescription = sp.nameTr,
                                modifier = Modifier
                                    .fillMaxSize()
                                    .safeBlur(if (reduceAnimations) 0.dp else (16f * (1f - p)).dp)
                            )
                            Box(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .background(
                                        Brush.verticalGradient(
                                            colors = listOf(
                                                Color(0x3806101B),
                                                Color.Transparent,
                                                Color(0x9006101B),
                                                Color(0xE806101B)
                                            )
                                        )
                                    )
                            )
                            Column(
                                modifier = Modifier
                                    .align(Alignment.BottomStart)
                                    .padding(horizontal = 20.dp, vertical = 18.dp)
                            ) {
                                Row(
                                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                                    modifier = Modifier.graphicsLayer { alpha = contentAlpha }
                                ) {
                                    WaterSystemBadge(sp.waterSystem)
                                    DifficultyBadge(sp.difficulty)
                                }
                                Spacer(Modifier.height(6.dp))
                                Text(
                                    text = sp.nameTr,
                                    style = MaterialTheme.typography.displayMedium,
                                    color = Color.White,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    text = "${sp.nameEn} • ${sp.scientificName}",
                                    style = MaterialTheme.typography.bodySmall.copy(fontStyle = FontStyle.Italic),
                                    color = Color.White.copy(alpha = 0.86f),
                                    modifier = Modifier.graphicsLayer { alpha = contentAlpha }
                                )
                            }
                        }
                    }

                    // Smoothly revealed sleek SF-Symbols-style detail body
                    item {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 16.dp)
                                .graphicsLayer {
                                    alpha = contentAlpha
                                    translationY = (1f - contentAlpha) * 36f
                                },
                            verticalArrangement = Arrangement.spacedBy(14.dp)
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                SpecPill(Icons.Rounded.DeviceThermostat, OceanBlue, "Sıcaklık", "${sp.tempIdealMinC.toInt()}–${sp.tempIdealMaxC.toInt()}°C", Modifier.weight(1f))
                                SpecPill(Icons.Rounded.WaterDrop, Turquoise, "pH", "${sp.phIdealMin}–${sp.phIdealMax}", Modifier.weight(1f))
                                SpecPill(Icons.Rounded.Home, PlantAccent, "Min. Hacim", "${sp.minTankLiters} L", Modifier.weight(1f))
                            }

                            if (tanks.isNotEmpty()) {
                                Surface(
                                    shape = RoundedCornerShape(18.dp),
                                    color = MaterialTheme.colorScheme.primaryContainer,
                                    onClick = { showAddTankDialog = true },
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Row(
                                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 13.dp),
                                        horizontalArrangement = Arrangement.Center,
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Icon(
                                            Icons.Rounded.AddCircleOutline,
                                            contentDescription = null,
                                            tint = MaterialTheme.colorScheme.onPrimaryContainer,
                                            modifier = Modifier.size(19.dp)
                                        )
                                        Spacer(Modifier.width(8.dp))
                                        Text(
                                            "Akvaryumuma Ekle",
                                            style = MaterialTheme.typography.labelLarge,
                                            color = MaterialTheme.colorScheme.onPrimaryContainer
                                        )
                                    }
                                }
                            }

                            OverlayCard(Icons.Rounded.Eco, PlantAccent, "Basit Özet & Habitat") {
                                OverlayLine("Doğal Bölge", sp.nativeRegion)
                                OverlayLine("Yaşam Süresi / Boy", "${sp.lifespanYears} • Maks. ${sp.maxSizeCm} cm")
                                OverlayLine("Mizaç", "${sp.temperament} • Sürü: ${if (sp.schoolingMinCount <= 1) "Tek bakılabilir" else "En az ${sp.schoolingMinCount}"}")
                                OverlayLine("İyi Arkadaşlar", sp.goodTankmates)
                                OverlayLine("Uzak Tutulacaklar", sp.badTankmates)
                                OverlayLine("Üretim Notu", sp.breedingNotes)
                            }

                            OverlayCard(Icons.Rounded.Restaurant, StatusCaution, "Beslenme & Yem Düzeni") {
                                OverlayLine("Diyet Tipi", sp.dietType)
                                OverlayLine("Önerilen Yemler", sp.recommendedFoods)
                                OverlayLine("Sıklık", sp.feedingFrequency)
                                OverlayLine("Miktar", sp.portionNote)
                            }

                            OverlayCard(Icons.Rounded.Science, OceanBlue, "Detaylı Su Değerleri (Pro Bilgi)") {
                                OverlayParamRow("Sıcaklık", "${sp.tempIdealMinC}–${sp.tempIdealMaxC}°C", "${sp.tempMinC}–${sp.tempMaxC}°C")
                                HorizontalDivider(Modifier.padding(vertical = 8.dp))
                                OverlayParamRow("pH", "${sp.phIdealMin}–${sp.phIdealMax}", "${sp.phMin}–${sp.phMax}")
                                HorizontalDivider(Modifier.padding(vertical = 8.dp))
                                OverlayLine("GH / KH / TDS", "${sp.ghRange} • ${sp.khRange} • ${sp.tdsRange}")
                                OverlayLine("Tuzluluk", sp.salinityNote)
                                OverlayLine("Haftalık Su Değişimi", "%${sp.waterChangePct}")
                                Spacer(Modifier.height(6.dp))
                                Surface(shape = RoundedCornerShape(12.dp), color = StatusDanger.copy(alpha = 0.10f)) {
                                    Text(
                                        "Ani değişim riski: ${sp.suddenChangeEffect}",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = StatusDanger,
                                        modifier = Modifier.padding(10.dp)
                                    )
                                }
                            }

                            OverlayCard(Icons.Rounded.HealthAndSafety, CoralAccent, "Sağlık & Önleyici Bakım") {
                                OverlayLine("Sık Hastalıklar", sp.commonDiseases)
                                OverlayLine("Stres Belirtileri", sp.stressSymptoms)
                                OverlayLine("Önleyici Bakım", sp.preventiveCare)
                            }

                            Surface(
                                shape = RoundedCornerShape(20.dp),
                                color = MaterialTheme.colorScheme.secondaryContainer,
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Row(Modifier.padding(14.dp), verticalAlignment = Alignment.CenterVertically) {
                                    Icon(Icons.Rounded.Verified, contentDescription = null, tint = StatusSafe, modifier = Modifier.size(22.dp))
                                    Spacer(Modifier.width(10.dp))
                                    Column {
                                        Text("Kaynak: ${sp.sourceName}", style = MaterialTheme.typography.titleSmall)
                                        Text(
                                            "${sp.lastVerifiedDate} • Güven düzeyi: ${sp.confidenceLevel}",
                                            style = MaterialTheme.typography.labelSmall,
                                            color = MaterialTheme.colorScheme.onSecondaryContainer.copy(alpha = 0.8f)
                                        )
                                        Spacer(Modifier.height(4.dp))
                                        Text(
                                            "Yasal durum: ${sp.legalStatus}",
                                            style = MaterialTheme.typography.labelSmall,
                                            color = if (sp.legalStatus.contains("Önerilmez", ignoreCase = true)) StatusDanger else StatusCaution,
                                            fontWeight = FontWeight.Bold
                                        )
                                        Text(
                                            sp.legalNote,
                                            style = MaterialTheme.typography.labelSmall,
                                            color = MaterialTheme.colorScheme.onSecondaryContainer.copy(alpha = 0.82f)
                                        )
                                        Spacer(Modifier.height(4.dp))
                                        Text(
                                            when {
                                                sp.photoAuthor.isNotBlank() && sp.photoUrl.isNotBlank() ->
                                                    "Fotoğraf: ${sp.photoAuthor} • Lisans: ${sp.photoLicense} • Kaynak: Wikimedia Commons"
                                                photoState == PhotoFetchState.LOADING ->
                                                    "Wikimedia Commons'tan açık lisanslı fotoğraf aranıyor..."
                                                else ->
                                                    "Görsel yok (internet yok veya açık lisanslı fotoğraf bulunamadı — temsili habitat görseli)"
                                            },
                                            style = MaterialTheme.typography.labelSmall,
                                            color = MaterialTheme.colorScheme.onSecondaryContainer.copy(alpha = 0.78f)
                                        )
                                        if (sp.photoSourceUrl.startsWith("https://")) {
                                            TextButton(
                                                onClick = { runCatching { uriHandler.openUri(sp.photoSourceUrl) } },
                                                contentPadding = PaddingValues(horizontal = 0.dp, vertical = 2.dp)
                                            ) {
                                                Text("Wikimedia Kaynağını Aç", style = MaterialTheme.typography.labelSmall)
                                            }
                                        } else if (photoState == PhotoFetchState.UNAVAILABLE || (sp.photoUrl.isBlank() && photoState != PhotoFetchState.LOADING)) {
                                            TextButton(
                                                onClick = { onEnsurePhoto(sp, true) },
                                                contentPadding = PaddingValues(horizontal = 0.dp, vertical = 2.dp)
                                            ) {
                                                Text("Fotoğrafı Tekrar Ara", style = MaterialTheme.typography.labelSmall)
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }

                // Floating Frosted Glass Controls (SF-Symbols-style)
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 14.dp, start = 14.dp, end = 14.dp)
                        .graphicsLayer { alpha = contentAlpha },
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Surface(
                        shape = CircleShape,
                        color = Color.Black.copy(alpha = 0.36f),
                        modifier = Modifier
                            .size(48.dp)
                            .border(0.8.dp, Color.White.copy(alpha = 0.28f), CircleShape)
                    ) {
                        IconButton(
                            onClick = startClose,
                            modifier = Modifier.testTag("overlay_close_btn")
                        ) {
                            Icon(Icons.Rounded.Close, contentDescription = "Kapat", tint = Color.White)
                        }
                    }
                    Surface(
                        shape = CircleShape,
                        color = Color.Black.copy(alpha = 0.36f),
                        modifier = Modifier
                            .size(48.dp)
                            .border(0.8.dp, Color.White.copy(alpha = 0.28f), CircleShape)
                    ) {
                        IconButton(
                            onClick = { onToggleFavorite(sp.id) },
                            modifier = Modifier.testTag("overlay_fav_btn")
                        ) {
                            Icon(
                                if (isFavorite) Icons.Rounded.Favorite else Icons.Rounded.FavoriteBorder,
                                contentDescription = "Favori",
                                tint = if (isFavorite) CoralAccent else Color.White
                            )
                        }
                    }
                }
            }
        }
    }

    if (showAddTankDialog) {
        AlertDialog(
            onDismissRequest = { showAddTankDialog = false },
            title = { Text("${sp.nameTr} hangi akvaryuma eklensin?") },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    tanks.forEach { t ->
                        Surface(
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(14.dp),
                            color = MaterialTheme.colorScheme.surfaceContainerHigh,
                            onClick = {
                                onAddToTank(t.id, sp.id, sp.schoolingMinCount.coerceAtLeast(1))
                                showAddTankDialog = false
                            }
                        ) {
                            Column(Modifier.padding(12.dp)) {
                                Text(t.name, style = MaterialTheme.typography.titleSmall)
                                Text("${t.netLiters.toInt()} L net • ${t.subCategory}", style = MaterialTheme.typography.bodySmall)
                            }
                        }
                    }
                }
            },
            confirmButton = {
                TextButton(onClick = { showAddTankDialog = false }) { Text("Kapat") }
            }
        )
    }
}

@Composable
private fun SpecPill(
    icon: ImageVector,
    tint: Color,
    label: String,
    value: String,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(18.dp),
        color = MaterialTheme.colorScheme.surfaceContainer,
        shadowElevation = 1.dp
    ) {
        Column(
            modifier = Modifier.padding(vertical = 12.dp, horizontal = 8.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            GlassIconBadge(icon = icon, tint = tint, badgeSize = 30.dp, iconSize = 16.dp, cornerRadius = 9.dp)
            Text(label, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
            Text(value, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
        }
    }
}

@Composable
private fun OverlayCard(
    icon: ImageVector,
    tint: Color,
    title: String,
    content: @Composable () -> Unit
) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(22.dp),
        color = MaterialTheme.colorScheme.surfaceContainer,
        shadowElevation = 1.dp
    ) {
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                GlassIconBadge(icon = icon, tint = tint, badgeSize = 34.dp, iconSize = 18.dp, cornerRadius = 10.dp)
                Text(title, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
            }
            Spacer(Modifier.height(6.dp))
            content()
        }
    }
}

@Composable
private fun OverlayLine(label: String, value: String) {
    Column(modifier = Modifier.padding(vertical = 2.dp)) {
        Text(label, style = MaterialTheme.typography.labelMedium, color = OceanBlue)
        Text(value, style = MaterialTheme.typography.bodyMedium)
    }
}

@Composable
private fun OverlayParamRow(label: String, ideal: String, tolerable: String) {
    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
        Text(label, style = MaterialTheme.typography.titleSmall)
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Box(
                Modifier.weight(1f).clip(RoundedCornerShape(12.dp)).background(StatusSafe.copy(alpha = 0.12f)).padding(8.dp)
            ) {
                Column {
                    Text("İdeal", style = MaterialTheme.typography.labelSmall, color = StatusSafe)
                    Text(ideal, style = MaterialTheme.typography.bodySmall, fontWeight = FontWeight.SemiBold)
                }
            }
            Box(
                Modifier.weight(1f).clip(RoundedCornerShape(12.dp)).background(StatusCaution.copy(alpha = 0.12f)).padding(8.dp)
            ) {
                Column {
                    Text("Tolere", style = MaterialTheme.typography.labelSmall, color = StatusCaution)
                    Text(tolerable, style = MaterialTheme.typography.bodySmall, fontWeight = FontWeight.SemiBold)
                }
            }
        }
    }
}
