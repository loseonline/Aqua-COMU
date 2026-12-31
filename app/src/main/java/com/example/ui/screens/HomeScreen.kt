package com.example.ui.screens

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.animation.togetherWith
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
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Biotech
import androidx.compose.material.icons.rounded.Block
import androidx.compose.material.icons.rounded.Calculate
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.CompareArrows
import androidx.compose.material.icons.rounded.DeviceThermostat
import androidx.compose.material.icons.rounded.Eco
import androidx.compose.material.icons.rounded.EmojiEvents
import androidx.compose.material.icons.rounded.FilterAlt
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.LocationOn
import androidx.compose.material.icons.rounded.MedicalServices
import androidx.compose.material.icons.rounded.MenuBook
import androidx.compose.material.icons.rounded.Quiz
import androidx.compose.material.icons.rounded.Restaurant
import androidx.compose.material.icons.rounded.RocketLaunch
import androidx.compose.material.icons.rounded.School
import androidx.compose.material.icons.rounded.Science
import androidx.compose.material.icons.rounded.SetMeal
import androidx.compose.material.icons.rounded.WaterDrop
import androidx.compose.material.icons.rounded.WbSunny
import androidx.compose.material.icons.rounded.Bedtime
import androidx.compose.material.icons.rounded.Timer
import androidx.compose.material.icons.rounded.Landscape
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.boundsInRoot
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.local.SpeciesEntity
import com.example.data.local.TankEntity
import com.example.data.local.UserPreferences
import com.example.domain.CompatibilityEngine
import com.example.ui.components.AuroraCard
import com.example.ui.components.AuroraGradientButton
import com.example.ui.components.AuroraHeaderPill
import com.example.ui.components.DifficultyBadge
import com.example.ui.components.GlassIconBadge
import com.example.ui.components.GradientBannerCard
import com.example.ui.components.LocalAsyncImage
import com.example.ui.components.QuickMetricTile
import com.example.ui.components.SectionHeader
import com.example.ui.components.SpeciesCardOrigin
import com.example.ui.components.WaterSystemBadge
import com.example.ui.components.speciesImageRes
import com.example.ui.theme.CoralAccent
import com.example.ui.theme.OceanBlue
import com.example.ui.theme.PlantAccent
import com.example.ui.theme.StatusCaution
import com.example.ui.theme.StatusDanger
import com.example.ui.theme.StatusSafe
import com.example.ui.theme.Turquoise

@Composable
fun HomeScreen(
    speciesList: List<SpeciesEntity>,
    tanks: List<TankEntity>,
    prefs: UserPreferences,
    favoriteCount: Int,
    onSetProMode: (Boolean) -> Unit,
    onSetSimplePlanted: (Boolean) -> Unit,
    onSetSimpleStep: (Int) -> Unit,
    onStartWizard: () -> Unit,
    onOpenTank: (Long) -> Unit,
    onOpenEncyclopedia: () -> Unit,
    onExpandSpecies: (SpeciesCardOrigin) -> Unit,
    onOpenCalculators: () -> Unit,
    onOpenNitrogenCycle: () -> Unit,
    onOpenDiseaseGuide: () -> Unit,
    onOpenCompatibility: () -> Unit,
    onOpenTurkeyWater: () -> Unit,
    onOpenSimpleGuides: () -> Unit,
    onOpenFishSurvey: () -> Unit,
    onOpenQuiz: () -> Unit
) {
    val isPro = prefs.isProMode

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 14.dp, bottom = 116.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Branded AquaÇOMÜ Header
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    LocalAsyncImage(
                        resId = R.drawable.ic_aquacomu_logo,
                        contentDescription = "AquaÇOMÜ Logo",
                        modifier = Modifier
                            .size(46.dp)
                            .clip(CircleShape)
                    )
                    Spacer(Modifier.width(12.dp))
                    Column {
                        Text(
                            text = "AquaÇOMÜ",
                            style = MaterialTheme.typography.headlineLarge,
                            color = MaterialTheme.colorScheme.onBackground,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "ÇOMÜ Öğrenci Projesi",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
                AuroraHeaderPill(text = if (isPro) "PRO" else "BASİT")
            }
        }

        // Sleek iOS Segmented Control with Rounded Vector Icons (no clunky Android emojis)
        item {
            ModeSegmentedControl(
                isProMode = isPro,
                onSelect = onSetProMode
            )
        }

        // Smooth Cross-Fading Two Panels
        item {
            AnimatedContent(
                targetState = isPro,
                transitionSpec = {
                    (fadeIn(tween(240)) + expandVertically(tween(260))) togetherWith
                        (fadeOut(tween(180)) + shrinkVertically(tween(220)))
                },
                label = "panelSwitch"
            ) { proMode ->
                if (proMode) {
                    ProModePanel(
                        speciesList = speciesList,
                        tanks = tanks,
                        prefs = prefs,
                        onStartWizard = onStartWizard,
                        onOpenTank = onOpenTank,
                        onOpenEncyclopedia = onOpenEncyclopedia,
                        onExpandSpecies = onExpandSpecies,
                        onOpenCalculators = onOpenCalculators,
                        onOpenNitrogenCycle = onOpenNitrogenCycle,
                        onOpenDiseaseGuide = onOpenDiseaseGuide,
                        onOpenCompatibility = onOpenCompatibility,
                        onOpenTurkeyWater = onOpenTurkeyWater,
                        onOpenQuiz = onOpenQuiz
                    )
                } else {
                    SimpleModePanel(
                        speciesList = speciesList,
                        prefs = prefs,
                        onSetSimplePlanted = onSetSimplePlanted,
                        onSetSimpleStep = onSetSimpleStep,
                        onExpandSpecies = onExpandSpecies,
                        onOpenFishSurvey = onOpenFishSurvey,
                        onOpenSimpleGuides = onOpenSimpleGuides,
                        onStartWizard = onStartWizard,
                        onOpenQuiz = onOpenQuiz
                    )
                }
            }
        }

        // Clean Student Footer
        item {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    Icons.Rounded.School,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.size(16.dp)
                )
                Spacer(Modifier.width(6.dp))
                Text(
                    "Çanakkale Onsekiz Mart Üniversitesi • Öğrenci Projesi",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

@Composable
private fun ModeSegmentedControl(
    isProMode: Boolean,
    onSelect: (Boolean) -> Unit
) {
    BoxWithConstraints(
        modifier = Modifier
            .fillMaxWidth()
            .height(50.dp)
            .clip(RoundedCornerShape(18.dp))
            .background(MaterialTheme.colorScheme.surfaceContainerHigh.copy(alpha = 0.85f))
            .padding(4.dp)
    ) {
        val tabWidth = maxWidth / 2
        val indicatorOffset by animateDpAsState(
            targetValue = if (isProMode) tabWidth else 0.dp,
            animationSpec = spring(dampingRatio = 0.84f, stiffness = Spring.StiffnessMediumLow),
            label = "modeIndicator"
        )
        Box(
            modifier = Modifier
                .offset(x = indicatorOffset)
                .width(tabWidth)
                .fillMaxHeight()
                .shadow(4.dp, RoundedCornerShape(14.dp))
                .clip(RoundedCornerShape(14.dp))
                .background(MaterialTheme.colorScheme.primaryContainer)
                .border(0.9.dp, Color.White.copy(alpha = 0.28f), RoundedCornerShape(14.dp))
        )
        Row(modifier = Modifier.fillMaxSize()) {
            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight()
                    .testTag("mode_simple_tab")
                    .clickable(
                        interactionSource = remember { MutableInteractionSource() },
                        indication = null
                    ) { onSelect(false) },
                contentAlignment = Alignment.Center
            ) {
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    Icon(
                        Icons.Rounded.Eco,
                        contentDescription = null,
                        tint = if (!isProMode) PlantAccent else MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.size(18.dp)
                    )
                    Text(
                        text = "Basit Mod",
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = if (!isProMode) FontWeight.Bold else FontWeight.SemiBold,
                        color = if (!isProMode) MaterialTheme.colorScheme.onPrimaryContainer else MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight()
                    .testTag("mode_pro_tab")
                    .clickable(
                        interactionSource = remember { MutableInteractionSource() },
                        indication = null
                    ) { onSelect(true) },
                contentAlignment = Alignment.Center
            ) {
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    Icon(
                        Icons.Rounded.Science,
                        contentDescription = null,
                        tint = if (isProMode) Turquoise else MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.size(18.dp)
                    )
                    Text(
                        text = "Profesyonel",
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = if (isProMode) FontWeight.Bold else FontWeight.SemiBold,
                        color = if (isProMode) MaterialTheme.colorScheme.onPrimaryContainer else MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }
    }
}

// ==========================================
// PANEL 1: BASİT MOD (Yeni Başlayanlar — Cihazsız & Sıralı)
// ==========================================
@Composable
private fun SimpleModePanel(
    speciesList: List<SpeciesEntity>,
    prefs: UserPreferences,
    onSetSimplePlanted: (Boolean) -> Unit,
    onSetSimpleStep: (Int) -> Unit,
    onExpandSpecies: (SpeciesCardOrigin) -> Unit,
    onOpenFishSurvey: () -> Unit,
    onOpenSimpleGuides: () -> Unit,
    onStartWizard: () -> Unit,
    onOpenQuiz: () -> Unit
) {
    val completed = prefs.simpleCompletedStep.coerceIn(0, 7)
    val starterFish = remember(speciesList) {
        speciesList.filter { it.id in listOf("guppy", "betta", "neon_tetra", "platy", "goldfish", "neocaridina") }
    }
    val easyPlants = remember(speciesList) {
        speciesList.filter { it.id in listOf("plant_anubias", "plant_java_fern", "plant_java_moss") }
    }

    Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
        AuroraCard(modifier = Modifier.fillMaxWidth()) {
            Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        GlassIconBadge(Icons.Rounded.RocketLaunch, OceanBlue)
                        Text("Sıralı Başlangıç Rehberi", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                    }
                    Text("$completed / 7", style = MaterialTheme.typography.labelLarge, color = OceanBlue, fontWeight = FontWeight.Bold)
                }
                Text(
                    "Cihaz veya test kiti şart değil. Bu 7 kolay adımı sırayla tamamla; balığın sağlıklı ve mutlu yaşasın.",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                LinearProgressIndicator(
                    progress = { completed / 7f },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(8.dp)
                        .clip(RoundedCornerShape(99.dp))
                )
            }
        }

        SequentialStepCard(
            number = 1,
            icon = Icons.Rounded.SetMeal,
            accent = Turquoise,
            title = "İlk Besleyeceğin Balığı Seç",
            summary = "Kolay bakılan dayanıklı bir türle başla. Kartlara dokunarak büyüterek incele.",
            isDone = completed >= 1,
            onToggleDone = { onSetSimpleStep(if (completed >= 1) 0 else 1) }
        ) {
            if (starterFish.isNotEmpty()) {
                LazyRow(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    items(starterFish, key = { "sf_${it.id}" }) { sp ->
                        SpeciesMiniCard(sp) { origin -> onExpandSpecies(origin) }
                    }
                }
            }
            Spacer(Modifier.height(10.dp))
            AuroraGradientButton(
                onClick = onOpenFishSurvey,
                modifier = Modifier.fillMaxWidth().testTag("simple_survey_btn")
            ) {
                Icon(Icons.Rounded.AutoAwesome, contentDescription = null, modifier = Modifier.size(18.dp))
                Spacer(Modifier.width(8.dp))
                Text("Karar Veremedim: 5 Soruluk Anketi Çöz", fontWeight = FontWeight.Bold)
            }
        }

        SequentialStepCard(
            number = 2,
            icon = Icons.Rounded.Home,
            accent = OceanBlue,
            title = "Bir Akvaryumda Neler Olmalı?",
            summary = "Yeni bir ev kurarken neleri almalıyız? Sade ve eksiksiz liste:",
            isDone = completed >= 2,
            onToggleDone = { onSetSimpleStep(if (completed >= 2) 1 else 2) }
        ) {
            IconBullet(Icons.Rounded.Block, StatusDanger, "Dikdörtgen cam akvaryum (yuvarlak fanus yasaktır)")
            IconBullet(Icons.Rounded.FilterAlt, OceanBlue, "Dış filtre veya küçük tanklar için pipo filtre (7/24 açık)")
            IconBullet(Icons.Rounded.DeviceThermostat, CoralAccent, "Termostatlı ısıtıcı (tropikal türler için 24–26°C)")
            IconBullet(Icons.Rounded.Landscape, PlantAccent, "Doğal kum, saklanma mağarası ve LED aydınlatma")
        }

        SequentialStepCard(
            number = 3,
            icon = Icons.Rounded.Eco,
            accent = PlantAccent,
            title = "Bitkili Mi Olacak?",
            summary = "Canlı bitki suyu doğal temizler ve balıklara saklanma alanı sağlar.",
            isDone = completed >= 3,
            onToggleDone = { onSetSimpleStep(if (completed >= 3) 2 else 3) }
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    if (prefs.simplePlantedSelected) "Evet, kolay bitkili olsun" else "Hayır, şimdilik sade olsun",
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.SemiBold,
                    color = if (prefs.simplePlantedSelected) PlantAccent else MaterialTheme.colorScheme.onSurface
                )
                Switch(
                    checked = prefs.simplePlantedSelected,
                    onCheckedChange = onSetSimplePlanted,
                    modifier = Modifier.testTag("simple_planted_switch")
                )
            }
            AnimatedVisibility(visible = prefs.simplePlantedSelected) {
                Column(
                    modifier = Modifier.padding(top = 10.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Surface(
                        shape = RoundedCornerShape(14.dp),
                        color = PlantAccent.copy(alpha = 0.10f),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            "CO2 tüpü veya pahalı cihaz gerekmez. Bu 3 dayanıklı bitkiyi toprağa gömmeden taşa/kütüğe bağla, günde 6–7 saat ışık ver yeter:",
                            style = MaterialTheme.typography.bodySmall,
                            modifier = Modifier.padding(12.dp)
                        )
                    }
                    if (easyPlants.isNotEmpty()) {
                        LazyRow(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                            items(easyPlants, key = { "ep_${it.id}" }) { sp ->
                                SpeciesMiniCard(sp) { origin -> onExpandSpecies(origin) }
                            }
                        }
                    }
                }
            }
        }

        SequentialStepCard(
            number = 4,
            icon = Icons.Rounded.WaterDrop,
            accent = OceanBlue,
            title = "Evde Cihazsız Su Dinlendirme",
            summary = "Çeşme suyundaki klor balıkları yakar. Şu 3 adımı uygula:",
            isDone = completed >= 4,
            onToggleDone = { onSetSimpleStep(if (completed >= 4) 3 else 4) }
        ) {
            IconBullet(Icons.Rounded.CheckCircle, StatusSafe, "Deterjansız, sadece akvaryuma ait temiz bir kova al.")
            IconBullet(Icons.Rounded.Timer, OceanBlue, "Kapağı açık şekilde 24–48 saat beklet (klor havaya uçar).")
            IconBullet(Icons.Rounded.DeviceThermostat, CoralAccent, "Yeni suyun sıcaklığını tankla aynı yap (±1°C fark).")
        }

        SequentialStepCard(
            number = 5,
            icon = Icons.Rounded.Biotech,
            accent = PlantAccent,
            title = "Bakteri Kültürü Ekle & Bekle",
            summary = "Görünmez iyi temizlikçi bakteriler suyu güvenli hale getirir.",
            isDone = completed >= 5,
            onToggleDone = { onSetSimpleStep(if (completed >= 5) 4 else 5) }
        ) {
            IconBullet(Icons.Rounded.Science, PlantAccent, "Güvenilir sıvı bakteri kültürü şişesini çalkala.")
            IconBullet(Icons.Rounded.FilterAlt, OceanBlue, "Klorsuz suyla çalışan filtre süngerinin üstüne dök.")
            IconBullet(Icons.Rounded.WaterDrop, Turquoise, "Filtreyi 7/24 açık tut ve balığı her zaman en son al.")
        }

        SequentialStepCard(
            number = 6,
            icon = Icons.Rounded.Restaurant,
            accent = StatusCaution,
            title = "Çeşitli Yemleme (Sabah–Akşam)",
            summary = "Örnek Lepistes menüsü — hep aynı yem olmaz.",
            isDone = completed >= 6,
            onToggleDone = { onSetSimpleStep(if (completed >= 6) 5 else 6) }
        ) {
            IconBullet(Icons.Rounded.WbSunny, StatusCaution, "Sabah (09:00): Proteinli yem (renk ve büyüme için)")
            IconBullet(Icons.Rounded.Bedtime, OceanBlue, "Akşam (19:00): Otçul / bitkisel yem (karın dostu)")
            IconBullet(Icons.Rounded.Timer, PlantAccent, "2 Dakika Kuralı ve haftada 1 gün açlık günü")
            Spacer(Modifier.height(6.dp))
            Surface(
                shape = RoundedCornerShape(14.dp),
                color = MaterialTheme.colorScheme.primaryContainer,
                onClick = onOpenSimpleGuides,
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    Modifier.padding(12.dp),
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(Icons.Rounded.MenuBook, contentDescription = null, tint = MaterialTheme.colorScheme.onPrimaryContainer, modifier = Modifier.size(18.dp))
                    Spacer(Modifier.width(8.dp))
                    Text(
                        "Tüm Basit Rehberi ve Diğer Balık Menülerini Aç",
                        style = MaterialTheme.typography.labelLarge,
                        color = MaterialTheme.colorScheme.onPrimaryContainer
                    )
                }
            }
        }

        SequentialStepCard(
            number = 7,
            icon = Icons.Rounded.EmojiEvents,
            accent = StatusCaution,
            title = "Hazır Mısın? Testi Çöz & Kur",
            summary = if (prefs.lastQuizScore < 0) "Kısa testi çöz ve balıkların için risk raporunu al."
            else "Son skorun: ${prefs.lastQuizScore}/${prefs.lastQuizTotal} • ${prefs.lastQuizRiskLabel}",
            isDone = completed >= 7 || prefs.lastQuizScore >= 7,
            onToggleDone = { onSetSimpleStep(7) }
        ) {
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                AuroraGradientButton(
                    onClick = onOpenQuiz,
                    modifier = Modifier.weight(1f).testTag("simple_quiz_btn")
                ) {
                    Icon(Icons.Rounded.Quiz, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(Modifier.width(6.dp))
                    Text("Testi Çöz", fontWeight = FontWeight.Bold)
                }
                Surface(
                    shape = RoundedCornerShape(18.dp),
                    color = MaterialTheme.colorScheme.secondaryContainer,
                    onClick = onStartWizard,
                    modifier = Modifier.weight(1f).height(48.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Text(
                            "Kurulum Yap",
                            style = MaterialTheme.typography.labelLarge,
                            color = MaterialTheme.colorScheme.onSecondaryContainer
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun SequentialStepCard(
    number: Int,
    icon: ImageVector,
    accent: Color,
    title: String,
    summary: String,
    isDone: Boolean,
    onToggleDone: () -> Unit,
    content: @Composable () -> Unit
) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .border(0.9.dp, Color.White.copy(alpha = 0.16f), RoundedCornerShape(24.dp)),
        shape = RoundedCornerShape(24.dp),
        color = MaterialTheme.colorScheme.surfaceContainer,
        tonalElevation = 0.dp,
        shadowElevation = 4.dp
    ) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(34.dp)
                        .clip(RoundedCornerShape(11.dp))
                        .background(if (isDone) StatusSafe else accent.copy(alpha = 0.14f)),
                    contentAlignment = Alignment.Center
                ) {
                    if (isDone) {
                        Icon(Icons.Rounded.CheckCircle, contentDescription = "Tamamlandı", tint = Color.White, modifier = Modifier.size(20.dp))
                    } else {
                        Icon(icon, contentDescription = null, tint = accent, modifier = Modifier.size(19.dp))
                    }
                }
                Spacer(Modifier.width(10.dp))
                Column(Modifier.weight(1f)) {
                    Text("$number. $title", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                    Text(summary, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
                FilterChip(
                    selected = isDone,
                    onClick = onToggleDone,
                    label = { Text(if (isDone) "Tamam" else "Yapıldı?") }
                )
            }
            content()
        }
    }
}

@Composable
private fun IconBullet(icon: ImageVector, tint: Color, text: String) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        modifier = Modifier.padding(vertical = 2.dp)
    ) {
        Icon(icon, contentDescription = null, tint = tint, modifier = Modifier.size(17.dp))
        Text(text, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurface)
    }
}

// ==========================================
// PANEL 2: PROFESYONEL MOD (Test Kiti, Kimya, CO2, Resif & İleri Takip)
// ==========================================
@Composable
private fun ProModePanel(
    speciesList: List<SpeciesEntity>,
    tanks: List<TankEntity>,
    prefs: UserPreferences,
    onStartWizard: () -> Unit,
    onOpenTank: (Long) -> Unit,
    onOpenEncyclopedia: () -> Unit,
    onExpandSpecies: (SpeciesCardOrigin) -> Unit,
    onOpenCalculators: () -> Unit,
    onOpenNitrogenCycle: () -> Unit,
    onOpenDiseaseGuide: () -> Unit,
    onOpenCompatibility: () -> Unit,
    onOpenTurkeyWater: () -> Unit,
    onOpenQuiz: () -> Unit
) {
    val featuredFresh = remember(speciesList) { speciesList.filter { it.waterSystem == "FRESH" }.take(6) }
    val featuredSalt = remember(speciesList) { speciesList.filter { it.waterSystem == "SALT" }.take(6) }

    Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
        GradientBannerCard(
            imageRes = R.drawable.img_hero_reef,
            title = "Profesyonel Kontrol Paneli",
            subtitle = "Test kiti ölçümleri (NH3/NO2/NO3, GH/KH/TDS, dKH/Ca/Mg), 81 il su analizi ve bilimsel hesaplamalar.",
            badge = "İLERİ SEVİYE & TEST KİTİ",
            height = 196.dp,
            onClick = onStartWizard,
            footerContent = {
                AuroraGradientButton(
                    onClick = onStartWizard,
                    modifier = Modifier.testTag("start_wizard_button")
                ) {
                    Text("Yeni Sistem Planla", fontWeight = FontWeight.Bold)
                    Spacer(Modifier.width(6.dp))
                    Icon(Icons.AutoMirrored.Rounded.ArrowForward, contentDescription = null, modifier = Modifier.size(18.dp))
                }
            }
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            QuickMetricTile(Icons.Rounded.MenuBook, "${speciesList.size}", "Tür", OceanBlue, Modifier.weight(1f))
            QuickMetricTile(Icons.Rounded.WaterDrop, "${tanks.size}", "Tank", Turquoise, Modifier.weight(1f))
            QuickMetricTile(Icons.Rounded.Calculate, "20", "Hesap", CoralAccent, Modifier.weight(1f))
        }

        AuroraCard(
            modifier = Modifier.fillMaxWidth(),
            onClick = onOpenNitrogenCycle
        ) {
            Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    GlassIconBadge(Icons.Rounded.Science, OceanBlue)
                    Text("Test Kiti Hedef Referansları", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                }
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    ProMetricBadge("Tatlı Su", "NH3 0 • NO2 0\nNO3 <25 ppm", StatusSafe, Modifier.weight(1f))
                    ProMetricBadge("Deniz / Resif", "35 ppt • 1.025 SG\ndKH 8–9 • Ca 420", OceanBlue, Modifier.weight(1f))
                }
                Text(
                    "Detaylı azot döngüsü grafiği ve damla test takibi için dokunun",
                    style = MaterialTheme.typography.labelSmall,
                    color = OceanBlue
                )
            }
        }

        Surface(
            modifier = Modifier.fillMaxWidth().testTag("home_turkey_water_card"),
            shape = RoundedCornerShape(22.dp),
            color = MaterialTheme.colorScheme.secondaryContainer,
            onClick = onOpenTurkeyWater
        ) {
            Row(Modifier.padding(14.dp), verticalAlignment = Alignment.CenterVertically) {
                GlassIconBadge(Icons.Rounded.LocationOn, OceanBlue, badgeSize = 40.dp, iconSize = 21.dp)
                Spacer(Modifier.width(12.dp))
                Column(Modifier.weight(1f)) {
                    Text(
                        "81 İl Çeşme Suyu: ${prefs.selectedProvince} / ${prefs.selectedDistrict}",
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSecondaryContainer
                    )
                    Text(
                        "pH/GH/KH/TDS profiline göre tatlı su türlerini Uygun/Dikkat/Riskli olarak filtrele.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSecondaryContainer.copy(alpha = 0.85f)
                    )
                }
                Icon(Icons.AutoMirrored.Rounded.ArrowForward, contentDescription = "Aç")
            }
        }

        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            SectionHeader("Bilimsel Araçlar", "Tamamen çevrimdışı analiz ve hesaplama")
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                ToolTile("Azot Döngüsü", "NH3 → NO2 → NO3", Icons.Rounded.Biotech, PlantAccent, Modifier.weight(1f).testTag("tool_nitrogen_cycle"), onOpenNitrogenCycle)
                ToolTile("Uyumluluk", "Çok kriterli analiz", Icons.Rounded.CompareArrows, OceanBlue, Modifier.weight(1f).testTag("tool_compatibility"), onOpenCompatibility)
            }
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                ToolTile("Hastalık Tanı", "13 belirti rehberi", Icons.Rounded.MedicalServices, CoralAccent, Modifier.weight(1f).testTag("tool_disease_guide"), onOpenDiseaseGuide)
                ToolTile("20 Hesaplayıcı", "CO2, Tuz, Watt", Icons.Rounded.Calculate, Turquoise, Modifier.weight(1f).testTag("home_calculators_card"), onOpenCalculators)
            }
        }

        if (tanks.isNotEmpty()) {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                SectionHeader("Aktif Akvaryumlarım", "Su günlükleri ve stok yönetimi")
                tanks.take(3).forEach { tank ->
                    Surface(
                        modifier = Modifier.fillMaxWidth().testTag("home_tank_card_${tank.id}"),
                        shape = RoundedCornerShape(22.dp),
                        color = MaterialTheme.colorScheme.surfaceContainer.copy(alpha = 0.92f),
                        shadowElevation = 2.dp,
                        onClick = { onOpenTank(tank.id) }
                    ) {
                        Row(Modifier.padding(14.dp), verticalAlignment = Alignment.CenterVertically) {
                            GlassIconBadge(Icons.Rounded.WaterDrop, OceanBlue, badgeSize = 42.dp, iconSize = 22.dp)
                            Spacer(Modifier.width(12.dp))
                            Column(Modifier.weight(1f)) {
                                Text(tank.name, style = MaterialTheme.typography.titleMedium)
                                Text(
                                    "${CompatibilityEngine.systemLabel(tank.systemType)} • ${tank.netLiters.toInt()} L net • Döngü: ${tank.cycleStage}",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                            Icon(Icons.AutoMirrored.Rounded.ArrowForward, contentDescription = "Aç", tint = OceanBlue)
                        }
                    }
                }
            }
        }

        if (featuredFresh.isNotEmpty()) {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                SectionHeader("Tatlı Su Kataloğu", "Karta dokunun — bulanık arka plan üzerinde büyüsün")
                LazyRow(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    items(featuredFresh, key = { "hf_${it.id}" }) { sp ->
                        SpeciesMiniCard(sp) { origin -> onExpandSpecies(origin) }
                    }
                }
            }
        }

        if (featuredSalt.isNotEmpty()) {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                SectionHeader("Deniz & Resif Kataloğu", "Tuzluluk, dKH, Ca ve Mg rehberiyle")
                LazyRow(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    items(featuredSalt, key = { "hs_${it.id}" }) { sp ->
                        SpeciesMiniCard(sp) { origin -> onExpandSpecies(origin) }
                    }
                }
            }
        }

        Surface(
            modifier = Modifier.fillMaxWidth().testTag("home_quiz_banner"),
            shape = RoundedCornerShape(22.dp),
            color = MaterialTheme.colorScheme.surfaceContainer.copy(alpha = 0.92f),
            shadowElevation = 2.dp,
            onClick = onOpenQuiz
        ) {
            Row(Modifier.padding(14.dp), verticalAlignment = Alignment.CenterVertically) {
                GlassIconBadge(Icons.Rounded.EmojiEvents, StatusCaution)
                Spacer(Modifier.width(12.dp))
                Column(Modifier.weight(1f)) {
                    Text("Etik & Bakım Yeterlilik Testi", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                    Text(
                        if (prefs.lastQuizScore < 0) "Henüz çözülmedi" else "Son Skor: ${prefs.lastQuizScore}/${prefs.lastQuizTotal} (${prefs.lastQuizRiskLabel})",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                Icon(Icons.AutoMirrored.Rounded.ArrowForward, contentDescription = "Aç")
            }
        }
    }
}

@Composable
private fun ProMetricBadge(title: String, body: String, accent: Color, modifier: Modifier = Modifier) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(16.dp),
        color = accent.copy(alpha = 0.10f)
    ) {
        Column(Modifier.padding(12.dp)) {
            Text(title, style = MaterialTheme.typography.labelLarge, color = accent, fontWeight = FontWeight.Bold)
            Spacer(Modifier.height(2.dp))
            Text(body, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurface)
        }
    }
}

@Composable
private fun ToolTile(
    title: String,
    subtitle: String,
    icon: ImageVector,
    accent: Color,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(22.dp),
        color = MaterialTheme.colorScheme.surfaceContainer.copy(alpha = 0.92f),
        tonalElevation = 0.dp,
        shadowElevation = 2.dp,
        onClick = onClick
    ) {
        Column(Modifier.padding(14.dp)) {
            GlassIconBadge(icon = icon, tint = accent, badgeSize = 40.dp, iconSize = 21.dp, cornerRadius = 13.dp)
            Spacer(Modifier.height(10.dp))
            Text(title, style = MaterialTheme.typography.titleSmall, maxLines = 1, overflow = TextOverflow.Ellipsis)
            Spacer(Modifier.height(2.dp))
            Text(subtitle, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant, maxLines = 2, overflow = TextOverflow.Ellipsis)
        }
    }
}

@Composable
private fun SpeciesMiniCard(
    sp: SpeciesEntity,
    onExpand: (SpeciesCardOrigin) -> Unit
) {
    var cardRect by remember { mutableStateOf<Rect?>(null) }
    Surface(
        modifier = Modifier
            .width(172.dp)
            .onGloballyPositioned { coords ->
                cardRect = coords.boundsInRoot()
            },
        shape = RoundedCornerShape(22.dp),
        color = MaterialTheme.colorScheme.surfaceContainer.copy(alpha = 0.94f),
        tonalElevation = 0.dp,
        shadowElevation = 3.dp,
        onClick = { onExpand(SpeciesCardOrigin(sp, cardRect)) }
    ) {
        Column {
            LocalAsyncImage(
                resId = speciesImageRes(sp.imageKey),
                contentDescription = sp.nameTr,
                modifier = Modifier.fillMaxWidth().height(106.dp)
            )
            Column(Modifier.padding(11.dp)) {
                Text(sp.nameTr, style = MaterialTheme.typography.titleSmall, maxLines = 1, overflow = TextOverflow.Ellipsis)
                Text(sp.scientificName, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant, maxLines = 1, overflow = TextOverflow.Ellipsis)
                Spacer(Modifier.height(6.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    WaterSystemBadge(sp.waterSystem)
                    DifficultyBadge(sp.difficulty)
                }
            }
        }
    }
}
