package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.CloudDownload
import androidx.compose.material.icons.filled.CompareArrows
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.PhotoCamera
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Stop
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.boundsInRoot
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.data.local.SpeciesEntity
import com.example.data.seed.fishSpecies
import com.example.domain.CompatibilityEngine
import com.example.domain.CompatibilityStatus
import com.example.ui.PhotoFetchState
import com.example.ui.components.AuroraCard
import com.example.ui.components.DifficultyBadge
import com.example.ui.components.SpeciesCardOrigin
import com.example.ui.components.SpeciesPhotoImage
import com.example.ui.components.WaterSystemBadge
import com.example.ui.theme.BrackishSand
import com.example.ui.theme.ColdWaterAccent
import com.example.ui.theme.CoralAccent
import com.example.ui.theme.DeepNavy
import com.example.ui.theme.FoamWhite
import com.example.ui.theme.FreshwaterGreen
import com.example.ui.theme.FreshwaterTeal
import com.example.ui.theme.LocalIsDarkTheme
import com.example.ui.theme.MarineBlue
import com.example.ui.theme.MarinePurple
import com.example.ui.theme.OceanBlue
import com.example.ui.theme.StatusCaution
import com.example.ui.theme.StatusDanger
import com.example.ui.theme.StatusSafe
import com.example.ui.theme.Turquoise

@Composable
fun EncyclopediaScreen(
    species: List<SpeciesEntity>,
    allSpecies: List<SpeciesEntity> = species,
    searchQuery: String,
    systemFilter: String,
    categoryFilter: String,
    favoriteIds: Set<String>,
    photoStates: Map<String, PhotoFetchState> = emptyMap(),
    isBatchFetchingPhotos: Boolean = false,
    batchPhotoProgress: Float = 0f,
    batchPhotoStatus: String? = null,
    onPrefetchAllPhotos: () -> Unit = {},
    onCancelPrefetchPhotos: () -> Unit = {},
    onEnsurePhoto: (SpeciesEntity) -> Unit = {},
    onSearchChange: (String) -> Unit,
    onSystemFilterChange: (String) -> Unit,
    onCategoryFilterChange: (String) -> Unit,
    onToggleFavorite: (String) -> Unit,
    onOpenSpecies: (SpeciesCardOrigin) -> Unit,
    onAddCustomSpecies: (SpeciesEntity) -> Unit
) {
    var showAddDialog by remember { mutableStateOf(false) }
    var favoritesOnly by remember { mutableStateOf(false) }
    var compareIds by remember { mutableStateOf<List<String>>(emptyList()) }
    var showCompareDialog by remember { mutableStateOf(false) }
    val isDark = LocalIsDarkTheme.current

    val displayedSpecies = remember(species, favoritesOnly, favoriteIds) {
        if (favoritesOnly) species.filter { it.id in favoriteIds } else species
    }
    val cachedPhotoCount = remember(allSpecies) { allSpecies.count { it.photoUrl.isNotBlank() } }
    val totalCatalogCount = allSpecies.size.coerceAtLeast(species.size)
    val allSpeciesById = remember(allSpecies) { allSpecies.associateBy { it.id } }
    val comparedSpecies = remember(compareIds, allSpeciesById) {
        compareIds.mapNotNull { allSpeciesById[it] }
    }

    val systemOptions = listOf(
        Triple("ALL", "Tümü", OceanBlue),
        Triple("FRESH", "Tatlı Su", FreshwaterTeal),
        Triple("SALT", "Deniz", MarineBlue),
        Triple("BRACKISH", "Acı Su", BrackishSand),
        Triple("COLD", "Soğuk Su", ColdWaterAccent)
    )
    val categoryOptions = listOf(
        "ALL" to "Hepsi",
        "FISH" to "Balıklar",
        "SHRIMP" to "Karidesler",
        "SNAIL" to "Salyangoz",
        "INVERT" to "Omurgasız",
        "CORAL" to "Mercan",
        "PLANT" to "Bitkiler"
    )

    Scaffold(
        containerColor = Color.Transparent,
        floatingActionButton = {
            FloatingActionButton(
                onClick = { showAddDialog = true },
                containerColor = MaterialTheme.colorScheme.primary,
                modifier = Modifier
                    .padding(bottom = 86.dp)
                    .testTag("add_custom_species_fab")
            ) {
                Icon(Icons.Filled.Add, contentDescription = "Yeni tür ekle")
            }
        }
    ) { innerPad ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPad)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 10.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            "Canlı Ansiklopedisi",
                            style = MaterialTheme.typography.headlineLarge
                        )
                        Text(
                            "${displayedSpecies.size} tür • Wikimedia önbellek: $cachedPhotoCount/$totalCatalogCount",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    OutlinedButton(
                        onClick = {
                            if (isBatchFetchingPhotos) onCancelPrefetchPhotos()
                            else onPrefetchAllPhotos()
                        },
                        modifier = Modifier.testTag("prefetch_all_photos_btn")
                    ) {
                        Icon(
                            imageVector = if (isBatchFetchingPhotos) Icons.Filled.Stop else Icons.Filled.CloudDownload,
                            contentDescription = null,
                            modifier = Modifier.size(16.dp)
                        )
                        Spacer(Modifier.width(6.dp))
                        Text(
                            if (isBatchFetchingPhotos) "Durdur" else "Tüm Fotoğrafları Al",
                            style = MaterialTheme.typography.labelMedium
                        )
                    }
                }

                AnimatedVisibility(visible = isBatchFetchingPhotos || !batchPhotoStatus.isNullOrBlank()) {
                    Column(modifier = Modifier.fillMaxWidth().padding(top = 6.dp)) {
                        if (isBatchFetchingPhotos) {
                            LinearProgressIndicator(
                                progress = { batchPhotoProgress },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(5.dp)
                                    .clip(RoundedCornerShape(4.dp)),
                                color = Turquoise
                            )
                            Spacer(Modifier.height(4.dp))
                        }
                        batchPhotoStatus?.let { msg ->
                            Text(
                                msg,
                                style = MaterialTheme.typography.labelSmall,
                                color = Turquoise,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                    }
                }

                Spacer(Modifier.height(8.dp))
                OutlinedTextField(
                    value = searchQuery,
                    onValueChange = onSearchChange,
                    placeholder = { Text("Ör: Lepistes, Prenses, Tang, Anubias...") },
                    leadingIcon = { Icon(Icons.Filled.Search, contentDescription = null) },
                    trailingIcon = {
                        if (searchQuery.isNotEmpty()) {
                            IconButton(onClick = { onSearchChange("") }) {
                                Icon(Icons.Filled.Clear, contentDescription = "Aramayı temizle")
                            }
                        }
                    },
                    singleLine = true,
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("encyclopedia_search_input")
                )
                Spacer(Modifier.height(8.dp))
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    item {
                        FilterChip(
                            selected = favoritesOnly,
                            onClick = { favoritesOnly = !favoritesOnly },
                            leadingIcon = {
                                Icon(
                                    imageVector = if (favoritesOnly) Icons.Filled.Favorite else Icons.Filled.FavoriteBorder,
                                    contentDescription = null,
                                    tint = if (favoritesOnly) CoralAccent else MaterialTheme.colorScheme.onSurfaceVariant,
                                    modifier = Modifier.size(16.dp)
                                )
                            },
                            label = {
                                Text(
                                    "Favoriler (${favoriteIds.size})",
                                    fontWeight = if (favoritesOnly) FontWeight.Bold else FontWeight.Medium
                                )
                            },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = CoralAccent.copy(alpha = if (isDark) 0.30f else 0.18f),
                                selectedLabelColor = if (isDark) FoamWhite else DeepNavy
                            ),
                            modifier = Modifier.testTag("fav_filter_chip")
                        )
                    }
                    items(systemOptions) { (key, label, tint) ->
                        val selected = systemFilter == key
                        FilterChip(
                            selected = selected,
                            onClick = { onSystemFilterChange(key) },
                            label = { Text(label, fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium) },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = tint.copy(alpha = if (isDark) 0.34f else 0.20f),
                                selectedLabelColor = if (isDark) FoamWhite else DeepNavy
                            ),
                            modifier = Modifier.testTag("sys_filter_$key")
                        )
                    }
                }
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(categoryOptions) { (key, label) ->
                        val selected = categoryFilter == key
                        FilterChip(
                            selected = selected,
                            onClick = { onCategoryFilterChange(key) },
                            label = { Text(label) },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = Turquoise.copy(alpha = if (isDark) 0.28f else 0.18f),
                                selectedLabelColor = if (isDark) FoamWhite else DeepNavy
                            ),
                            modifier = Modifier.testTag("cat_filter_$key")
                        )
                    }
                }

                // Compare Tray when 1 or 2 species are pinned for comparison
                AnimatedVisibility(visible = comparedSpecies.isNotEmpty()) {
                    AuroraCard(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 6.dp),
                        containerColor = OceanBlue.copy(alpha = if (isDark) 0.24f else 0.12f)
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 12.dp, vertical = 8.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    "Tür Karşılaştırma (${comparedSpecies.size}/2)",
                                    style = MaterialTheme.typography.labelMedium,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    comparedSpecies.joinToString("  vs  ") { it.nameTr },
                                    style = MaterialTheme.typography.bodySmall,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                            }
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                TextButton(onClick = { compareIds = emptyList() }) {
                                    Text("Temizle")
                                }
                                Button(
                                    enabled = comparedSpecies.size == 2,
                                    onClick = { showCompareDialog = true },
                                    modifier = Modifier.testTag("open_compare_dialog_btn")
                                ) {
                                    Text("Karşılaştır")
                                }
                            }
                        }
                    }
                }
            }

            if (displayedSpecies.isEmpty()) {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(32.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Text(
                        if (favoritesOnly) "Henüz favori tür seçmediniz" else "Sonuç bulunamadı",
                        style = MaterialTheme.typography.titleMedium
                    )
                    Spacer(Modifier.height(4.dp))
                    Text(
                        if (favoritesOnly) "Kartların sağ üstündeki kalp simgesine dokunarak favori ekleyebilirsiniz."
                        else "Farklı bir Türkçe/İngilizce/bilimsel ad deneyin veya + butonu ile yeni tür ekleyin.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            } else {
                LazyColumn(
                    contentPadding = PaddingValues(start = 16.dp, end = 16.dp, bottom = 116.dp, top = 4.dp),
                    verticalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    items(displayedSpecies, key = { it.id }) { sp ->
                        LaunchedEffect(sp.id) {
                            if (sp.photoUrl.isBlank()) {
                                onEnsurePhoto(sp)
                            }
                        }

                        val isFav = favoriteIds.contains(sp.id)
                        val isCompared = compareIds.contains(sp.id)
                        val pState = photoStates[sp.id] ?: PhotoFetchState.IDLE
                        var cardRect by remember { mutableStateOf<Rect?>(null) }

                        val rimColor = when (sp.waterSystem) {
                            "FRESH" -> FreshwaterGreen
                            "SALT" -> MarinePurple
                            "BRACKISH" -> BrackishSand
                            "COLD" -> ColdWaterAccent
                            else -> Turquoise
                        }

                        Surface(
                            modifier = Modifier
                                .fillMaxWidth()
                                .onGloballyPositioned { coords -> cardRect = coords.boundsInRoot() }
                                .border(
                                    width = 1.dp,
                                    brush = Brush.linearGradient(
                                        colors = listOf(
                                            rimColor.copy(alpha = if (isDark) 0.45f else 0.35f),
                                            FoamWhite.copy(alpha = if (isDark) 0.16f else 0.40f)
                                        )
                                    ),
                                    shape = RoundedCornerShape(24.dp)
                                )
                                .testTag("species_card_${sp.id}"),
                            shape = RoundedCornerShape(24.dp),
                            color = MaterialTheme.colorScheme.surfaceContainer,
                            tonalElevation = 0.dp,
                            shadowElevation = 3.dp,
                            onClick = { onOpenSpecies(SpeciesCardOrigin(sp, cardRect)) }
                        ) {
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(210.dp)
                            ) {
                                SpeciesPhotoImage(
                                    photoUrl = sp.photoUrl,
                                    imageKey = sp.imageKey,
                                    contentDescription = sp.nameTr,
                                    modifier = Modifier.fillMaxSize()
                                )

                                Box(
                                    modifier = Modifier
                                        .fillMaxSize()
                                        .background(
                                            Brush.verticalGradient(
                                                colors = listOf(
                                                    Color(0x52041324),
                                                    Color.Transparent,
                                                    Color(0x68041324),
                                                    Color(0xE0041324)
                                                )
                                            )
                                        )
                                )

                                // Top row: Photo license indicator pill + Compare & Favorite buttons
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(10.dp)
                                        .align(Alignment.TopCenter),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Surface(
                                        shape = RoundedCornerShape(10.dp),
                                        color = Color(0x99041324)
                                    ) {
                                        Row(
                                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                                            verticalAlignment = Alignment.CenterVertically,
                                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                                        ) {
                                            Icon(
                                                Icons.Filled.PhotoCamera,
                                                contentDescription = null,
                                                tint = if (sp.photoUrl.isNotBlank()) Turquoise else FoamWhite.copy(alpha = 0.78f),
                                                modifier = Modifier.size(12.dp)
                                            )
                                            Text(
                                                text = when {
                                                    sp.photoUrl.isNotBlank() && sp.photoLicense.isNotBlank() -> sp.photoLicense
                                                    pState == PhotoFetchState.LOADING -> "Yükleniyor..."
                                                    else -> "Temsili"
                                                },
                                                style = MaterialTheme.typography.labelSmall,
                                                color = FoamWhite,
                                                maxLines = 1
                                            )
                                        }
                                    }

                                    Row(
                                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Surface(
                                            shape = CircleShape,
                                            color = if (isCompared) Turquoise.copy(alpha = 0.85f) else Color(0x88041324),
                                            modifier = Modifier.size(48.dp)
                                        ) {
                                            IconButton(
                                                onClick = {
                                                    compareIds = when {
                                                        isCompared -> compareIds - sp.id
                                                        compareIds.size < 2 -> compareIds + sp.id
                                                        else -> listOf(compareIds.last(), sp.id)
                                                    }
                                                },
                                                modifier = Modifier.testTag("compare_btn_${sp.id}")
                                            ) {
                                                Icon(
                                                    imageVector = Icons.Filled.CompareArrows,
                                                    contentDescription = "Karşılaştır",
                                                    tint = if (isCompared) DeepNavy else FoamWhite
                                                )
                                            }
                                        }

                                        Surface(
                                            shape = CircleShape,
                                            color = Color(0x88041324),
                                            modifier = Modifier.size(48.dp)
                                        ) {
                                            IconButton(
                                                onClick = { onToggleFavorite(sp.id) },
                                                modifier = Modifier.testTag("fav_btn_${sp.id}")
                                            ) {
                                                Icon(
                                                    imageVector = if (isFav) Icons.Filled.Favorite else Icons.Filled.FavoriteBorder,
                                                    contentDescription = "Favori",
                                                    tint = if (isFav) CoralAccent else FoamWhite
                                                )
                                            }
                                        }
                                    }
                                }

                                // Bottom overlay: Name, scientific name, habitat badges & tank size
                                Column(
                                    modifier = Modifier
                                        .align(Alignment.BottomStart)
                                        .fillMaxWidth()
                                        .padding(horizontal = 14.dp, vertical = 12.dp),
                                    verticalArrangement = Arrangement.spacedBy(3.dp)
                                ) {
                                    Text(
                                        text = sp.nameTr,
                                        style = MaterialTheme.typography.titleLarge,
                                        fontWeight = FontWeight.ExtraBold,
                                        color = FoamWhite,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                    Text(
                                        text = "${sp.scientificName} • ${sp.family}",
                                        style = MaterialTheme.typography.bodySmall.copy(fontStyle = FontStyle.Italic),
                                        color = FoamWhite.copy(alpha = 0.84f),
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                    Spacer(Modifier.height(3.dp))
                                    Row(
                                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        WaterSystemBadge(sp.waterSystem)
                                        DifficultyBadge(sp.difficulty)
                                        Surface(
                                            shape = RoundedCornerShape(9.dp),
                                            color = Color(0x99061A33)
                                        ) {
                                            Text(
                                                text = "${sp.minTankLiters}L+ • ${sp.tempIdealMinC.toInt()}–${sp.tempIdealMaxC.toInt()}°C",
                                                style = MaterialTheme.typography.labelSmall,
                                                color = FoamWhite,
                                                modifier = Modifier.padding(horizontal = 7.dp, vertical = 3.dp)
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    if (showCompareDialog && comparedSpecies.size == 2) {
        SpeciesComparisonDialog(
            first = comparedSpecies[0],
            second = comparedSpecies[1],
            onDismiss = { showCompareDialog = false }
        )
    }

    if (showAddDialog) {
        AddCustomSpeciesDialog(
            onDismiss = { showAddDialog = false },
            onSave = { sp ->
                onAddCustomSpecies(sp)
                showAddDialog = false
            }
        )
    }
}

@Composable
private fun SpeciesComparisonDialog(
    first: SpeciesEntity,
    second: SpeciesEntity,
    onDismiss: () -> Unit
) {
    val report = remember(first.id, second.id) {
        CompatibilityEngine.evaluateCombination(listOf(first, second))
    }
    val statusColor = when (report.overall) {
        CompatibilityStatus.SUITABLE -> StatusSafe
        CompatibilityStatus.CONDITIONAL -> StatusCaution
        CompatibilityStatus.INCOMPATIBLE -> StatusDanger
    }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Tür Karşılaştırması") },
        text = {
            Column(
                modifier = Modifier.verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = statusColor.copy(alpha = 0.14f),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(Modifier.padding(10.dp), verticalArrangement = Arrangement.spacedBy(3.dp)) {
                        Text(
                            "Uyumluluk: ${report.overall.labelTr}",
                            style = MaterialTheme.typography.titleSmall,
                            color = statusColor,
                            fontWeight = FontWeight.Bold
                        )
                        Text(report.summary, style = MaterialTheme.typography.bodySmall)
                        report.issues.take(3).forEach { issue ->
                            Text("• ${issue.title}: ${issue.detail}", style = MaterialTheme.typography.labelSmall, color = statusColor)
                        }
                    }
                }

                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(
                        first.nameTr,
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold,
                        color = Turquoise,
                        modifier = Modifier.weight(1f)
                    )
                    Text(
                        second.nameTr,
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold,
                        color = CoralAccent,
                        modifier = Modifier.weight(1f)
                    )
                }
                HorizontalDivider()

                CompareRow("Su Sistemi", first.waterSystem, second.waterSystem)
                CompareRow("Min. Hacim", "${first.minTankLiters} L (Önerilen ${first.recommendedTankLiters} L)", "${second.minTankLiters} L (Önerilen ${second.recommendedTankLiters} L)")
                CompareRow("İdeal Sıcaklık", "${first.tempIdealMinC}–${first.tempIdealMaxC} °C", "${second.tempIdealMinC}–${second.tempIdealMaxC} °C")
                CompareRow("İdeal pH", "${first.phIdealMin}–${first.phIdealMax}", "${second.phIdealMin}–${second.phIdealMax}")
                CompareRow("Sertlik / Tuzluluk", "${first.ghRange} / ${first.tdsRange}", "${second.ghRange} / ${second.tdsRange}")
                CompareRow("Yetişkin Boy", "${first.maxSizeCm} cm", "${second.maxSizeCm} cm")
                CompareRow("Mizaç", "${first.temperament} (Agresiflik ${first.aggressionLevel}/5)", "${second.temperament} (Agresiflik ${second.aggressionLevel}/5)")
                CompareRow("Sürü / Adet", "Min. ${first.schoolingMinCount}", "Min. ${second.schoolingMinCount}")
                CompareRow("Beslenme", first.dietType, second.dietType)
                CompareRow("Bakım Zorluğu", first.difficulty, second.difficulty)
            }
        },
        confirmButton = {
            TextButton(onClick = onDismiss) { Text("Kapat") }
        }
    )
}

@Composable
private fun CompareRow(label: String, left: String, right: String) {
    Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
        Text(
            label,
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.primary,
            fontWeight = FontWeight.Bold
        )
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Text(left, style = MaterialTheme.typography.bodySmall, modifier = Modifier.weight(1f))
            Text(right, style = MaterialTheme.typography.bodySmall, modifier = Modifier.weight(1f))
        }
        HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.45f))
    }
}

@Composable
private fun AddCustomSpeciesDialog(
    onDismiss: () -> Unit,
    onSave: (SpeciesEntity) -> Unit
) {
    var nameTr by remember { mutableStateOf("") }
    var nameEn by remember { mutableStateOf("") }
    var scientific by remember { mutableStateOf("") }
    var family by remember { mutableStateOf("Bilinmiyor") }
    var waterSystem by remember { mutableStateOf("FRESH") }
    var minLiters by remember { mutableStateOf("60") }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Kendi Türünü Ekle") },
        text = {
            Column(
                modifier = Modifier.verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    "Bu tür yerel Room veritabanınıza kaydedilir ve çevrimdışı aranabilir.",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                OutlinedTextField(nameTr, { nameTr = it }, label = { Text("Türkçe Ad *") }, singleLine = true)
                OutlinedTextField(nameEn, { nameEn = it }, label = { Text("İngilizce Ad") }, singleLine = true)
                OutlinedTextField(scientific, { scientific = it }, label = { Text("Bilimsel Ad") }, singleLine = true)
                OutlinedTextField(family, { family = it }, label = { Text("Familya") }, singleLine = true)
                OutlinedTextField(minLiters, { minLiters = it }, label = { Text("Min. Litre") }, singleLine = true)
                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    listOf("FRESH" to "Tatlı", "SALT" to "Tuzlu", "BRACKISH" to "Acı").forEach { (k, l) ->
                        FilterChip(selected = waterSystem == k, onClick = { waterSystem = k }, label = { Text(l) })
                    }
                }
            }
        },
        confirmButton = {
            Button(
                enabled = nameTr.trim().isNotEmpty(),
                onClick = {
                    val lit = minLiters.toIntOrNull()?.coerceAtLeast(10) ?: 60
                    val sp = fishSpecies(
                        id = "custom_${System.currentTimeMillis()}",
                        nameTr = nameTr.trim(),
                        nameEn = nameEn.trim().ifEmpty { nameTr.trim() },
                        scientificName = scientific.trim().ifEmpty { "Belirtilmedi" },
                        family = family.trim().ifEmpty { "Belirtilmedi" },
                        waterSystem = waterSystem,
                        subGroup = "Kullanıcı kaydı",
                        region = "Kullanıcı verisi",
                        habitat = "Kullanıcı tarafından girildi",
                        temp = Triple(22.0, 25.0, 28.0),
                        ph = if (waterSystem == "SALT") Triple(8.0, 8.2, 8.4) else Triple(6.5, 7.2, 7.8),
                        gh = if (waterSystem == "SALT") "8-12 dKH" else "5-14 dGH",
                        kh = if (waterSystem == "SALT") "8-12 dKH" else "3-8 dKH",
                        tds = if (waterSystem == "SALT") "33-35 ppt" else "120-300 ppm",
                        sizeCm = 6.0, lifespan = "Belirtilmedi", level = "Orta", temperament = "Barışçıl",
                        aggression = 1, schoolMin = 1, minLiters = lit, recLiters = lit + 20,
                        dietType = "HEPÇİL", foods = "Türe uygun yem", difficulty = "ORTA",
                        sourceName = "Kullanıcı Kaydı", sourceUrl = "-", confidence = "SINIRLI"
                    ).copy(isCustomAdded = true)
                    onSave(sp)
                }
            ) {
                Text("Kaydet")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text("İptal") }
        }
    )
}
