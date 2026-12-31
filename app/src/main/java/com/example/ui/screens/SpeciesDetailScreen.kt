package com.example.ui.screens

import androidx.compose.foundation.background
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.AddCircleOutline
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.Verified
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.ui.graphics.Color
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.local.SpeciesEntity
import com.example.data.local.TankEntity
import com.example.ui.PhotoFetchState
import com.example.ui.components.DifficultyBadge
import com.example.ui.components.SpeciesPhotoImage
import com.example.ui.components.WaterSystemBadge
import com.example.ui.theme.CoralAccent
import com.example.ui.theme.OceanBlue
import com.example.ui.theme.StatusCaution
import com.example.ui.theme.StatusDanger
import com.example.ui.theme.StatusSafe

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SpeciesDetailScreen(
    species: SpeciesEntity?,
    isFavorite: Boolean,
    tanks: List<TankEntity>,
    photoState: PhotoFetchState = PhotoFetchState.IDLE,
    onEnsurePhoto: (SpeciesEntity, Boolean) -> Unit = { _, _ -> },
    onBack: () -> Unit,
    onToggleFavorite: () -> Unit,
    onAddToTank: (Long, Int) -> Unit
) {
    var showAddTankDialog by remember { mutableStateOf(false) }
    val uriHandler = LocalUriHandler.current
    LaunchedEffect(species?.id) {
        species?.let { onEnsurePhoto(it, false) }
    }

    Scaffold(
        containerColor = Color.Transparent,
        topBar = {
            TopAppBar(
                title = { Text(species?.nameTr ?: "Tür Detayı", maxLines = 1) },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color.Transparent,
                    titleContentColor = MaterialTheme.colorScheme.onBackground,
                    navigationIconContentColor = MaterialTheme.colorScheme.onBackground,
                    actionIconContentColor = MaterialTheme.colorScheme.onBackground
                ),
                navigationIcon = {
                    IconButton(onClick = onBack, modifier = Modifier.testTag("species_back_btn")) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Geri")
                    }
                },
                actions = {
                    if (species != null) {
                        IconButton(onClick = onToggleFavorite) {
                            Icon(
                                if (isFavorite) Icons.Filled.Favorite else Icons.Filled.FavoriteBorder,
                                contentDescription = "Favorilere ekle",
                                tint = if (isFavorite) CoralAccent else MaterialTheme.colorScheme.onSurface
                            )
                        }
                    }
                }
            )
        }
    ) { innerPad ->
        if (species == null) {
            Box(Modifier.fillMaxSize().padding(innerPad), contentAlignment = Alignment.Center) {
                Text("Tür yükleniyor...")
            }
            return@Scaffold
        }

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPad),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            // Hero photo & identity
            item {
                SpeciesPhotoImage(
                    photoUrl = species.photoUrl,
                    imageKey = species.imageKey,
                    contentDescription = species.nameTr,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(220.dp)
                        .clip(RoundedCornerShape(20.dp))
                )
                Spacer(Modifier.height(6.dp))
                Surface(
                    shape = RoundedCornerShape(10.dp),
                    color = MaterialTheme.colorScheme.surfaceContainerHigh.copy(alpha = 0.78f),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)) {
                        Text(
                            text = when {
                                species.photoAuthor.isNotBlank() && species.photoUrl.isNotBlank() ->
                                    "Fotoğraf: ${species.photoAuthor} • Lisans: ${species.photoLicense} • Kaynak: Wikimedia Commons"
                                photoState == PhotoFetchState.LOADING ->
                                    "Wikimedia Commons'tan açık lisanslı fotoğraf aranıyor..."
                                else ->
                                    "Görsel yok — internet yok veya açık lisanslı fotoğraf bulunamadı (üstte temsili habitat görseli)"
                            },
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        if (species.photoSourceUrl.startsWith("https://")) {
                            TextButton(
                                onClick = { runCatching { uriHandler.openUri(species.photoSourceUrl) } },
                                contentPadding = PaddingValues(horizontal = 0.dp, vertical = 2.dp),
                                modifier = Modifier.testTag("species_photo_source_link")
                            ) {
                                Text("Wikimedia Commons Kaynağını Aç", style = MaterialTheme.typography.labelSmall)
                            }
                        } else if (photoState == PhotoFetchState.UNAVAILABLE || (species.photoUrl.isBlank() && photoState != PhotoFetchState.LOADING)) {
                            TextButton(
                                onClick = { onEnsurePhoto(species, true) },
                                contentPadding = PaddingValues(horizontal = 0.dp, vertical = 2.dp),
                                modifier = Modifier.testTag("species_photo_retry_btn")
                            ) {
                                Text("Fotoğrafı Tekrar Ara", style = MaterialTheme.typography.labelSmall)
                            }
                        }
                    }
                }
                Spacer(Modifier.height(10.dp))
                Text(species.nameTr, style = MaterialTheme.typography.headlineLarge)
                Text(
                    "${species.nameEn} • ${species.scientificName}",
                    style = MaterialTheme.typography.bodyMedium.copy(fontStyle = FontStyle.Italic),
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Spacer(Modifier.height(8.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically) {
                    WaterSystemBadge(species.waterSystem)
                    DifficultyBadge(species.difficulty)
                    if (tanks.isNotEmpty()) {
                        Spacer(Modifier.weight(1f))
                        TextButton(onClick = { showAddTankDialog = true }) {
                            Icon(Icons.Filled.AddCircleOutline, contentDescription = null, modifier = Modifier.size(18.dp))
                            Spacer(Modifier.width(4.dp))
                            Text("Tankıma Ekle")
                        }
                    }
                }
                Spacer(Modifier.height(8.dp))
                val isRisky = species.legalStatus.contains("Önerilmez", ignoreCase = true) ||
                    species.legalStatus.contains("Yasak", ignoreCase = true)
                val legalColor = if (isRisky) StatusDanger else StatusCaution
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = legalColor.copy(alpha = 0.14f),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(Modifier.padding(10.dp)) {
                        Text(
                            "Yasal Durum: ${species.legalStatus}",
                            style = MaterialTheme.typography.labelLarge,
                            color = legalColor,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            species.legalNote,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                }
            }

            // 1. Kimlik Bilgileri
            item {
                DetailCard("Kimlik & Doğal Habitat") {
                    InfoLine("Kabul edilen takson", species.acceptedTaxonName)
                    if (species.synonyms.isNotBlank()) InfoLine("Eş anlamlılar", species.synonyms)
                    InfoLine("Familya / Cins", "${species.family} / ${species.genus}")
                    InfoLine("Alt Grup", species.subGroup)
                    InfoLine("Doğal Bölge", species.nativeRegion)
                    InfoLine("Doğal Habitat", species.naturalHabitat)
                    InfoLine("Yetişkin Görünüm", species.adultAppearance)
                    InfoLine("Yavru Görünüm", species.juvenileAppearance)
                    Spacer(Modifier.height(6.dp))
                    Surface(
                        shape = RoundedCornerShape(10.dp),
                        color = OceanBlue.copy(alpha = 0.12f)
                    ) {
                        Text(
                            "Doğal vs. Esaret Ayrımı: ${species.naturalVsCaptiveNote}",
                            style = MaterialTheme.typography.bodySmall,
                            modifier = Modifier.padding(10.dp)
                        )
                    }
                }
            }

            // 2. Su Değerleri (İdeal / Tolere / Riskli / Ani değişim)
            item {
                DetailCard("Su Değerleri (Esaret Altında Bakım)") {
                    ParamRangeBlock(
                        label = "Sıcaklık (°C)",
                        ideal = "${species.tempIdealMinC} - ${species.tempIdealMaxC}°C",
                        tolerable = "${species.tempMinC} - ${species.tempMaxC}°C",
                        risk = species.tempRiskNote
                    )
                    HorizontalDivider(Modifier.padding(vertical = 8.dp))
                    ParamRangeBlock(
                        label = "pH",
                        ideal = "${species.phIdealMin} - ${species.phIdealMax}",
                        tolerable = "${species.phMin} - ${species.phMax}",
                        risk = species.phRiskNote
                    )
                    HorizontalDivider(Modifier.padding(vertical = 8.dp))
                    InfoLine("GH", species.ghRange)
                    InfoLine("KH / Alkalinite", species.khRange)
                    InfoLine("TDS", species.tdsRange)
                    InfoLine("İletkenlik", species.conductivityRange)
                    InfoLine("Tuzluluk", species.salinityNote)
                    InfoLine("Oksijen İhtiyacı", species.oxygenNeed)
                    InfoLine("Akıntı", species.flowNeed)
                    InfoLine("Haftalık Su Değişimi", "%${species.waterChangePct}")
                    Spacer(Modifier.height(6.dp))
                    Surface(
                        shape = RoundedCornerShape(10.dp),
                        color = StatusDanger.copy(alpha = 0.12f)
                    ) {
                        Text(
                            "Ani Değişim Etkisi: ${species.suddenChangeEffect}",
                            style = MaterialTheme.typography.bodySmall,
                            color = StatusDanger,
                            modifier = Modifier.padding(10.dp)
                        )
                    }
                }
            }

            // 3. Fiziksel ve Davranışsal Özellikler
            item {
                DetailCard("Fiziksel ve Davranışsal Özellikler") {
                    InfoLine("Maks. Yetişkin Boyu", "${species.maxSizeCm} cm")
                    InfoLine("Ortalama Yaşam Süresi", species.lifespanYears)
                    InfoLine("Yüzme Seviyesi", species.swimmingLevel)
                    InfoLine("Mizaç / Agresiflik", "${species.temperament} (${species.aggressionLevel}/5)")
                    InfoLine("Bölge Sahiplenme", species.territoriality)
                    InfoLine("Sürü İhtiyacı", if (species.schoolingMinCount <= 1) "Tek bakılabilir" else "Min. ${species.schoolingMinCount} birey")
                    InfoLine("Saklanma İhtiyacı", species.hidingNeed)
                    InfoLine("Aktiflik", species.activityCycle)
                    InfoLine("Sosyal Not", species.socialNotes)
                }
            }

            // 4. Bakım, Bitki & Mercan İhtiyaçları
            item {
                DetailCard("Bakım & Ortam İhtiyaçları") {
                    InfoLine("Min. Akvaryum Hacmi", "${species.minTankLiters} L")
                    InfoLine("Önerilen Hacim", "${species.recommendedTankLiters} L")
                    InfoLine("Uygun Arkadaşlar", species.goodTankmates)
                    InfoLine("Uygun Olmayanlar", species.badTankmates)
                    InfoLine("Filtreleme", species.filtrationNeed)
                    InfoLine("Taban Tercihi", species.substratePreference)
                    InfoLine("Dekor & Bitki", species.decorNeed)
                    InfoLine("Aydınlatma", species.lightingNeed)
                    InfoLine("CO2 İhtiyacı", species.co2Need)
                    InfoLine("Besin / Gübre", species.nutrientNeed)
                    InfoLine("Büyüme Hızı", species.growthRate)
                    InfoLine("Üreme Koşulları", species.breedingNotes)
                }
            }

            // 5. Beslenme
            item {
                DetailCard("Beslenme & Yemleme") {
                    InfoLine("Diyet Tipi", species.dietType)
                    InfoLine("Doğal Beslenme", species.naturalDiet)
                    InfoLine("Önerilen Yemler", species.recommendedFoods)
                    InfoLine("Yemleme Sıklığı", species.feedingFrequency)
                    InfoLine("Öğün Miktarı", species.portionNote)
                    InfoLine("Yavru vs Yetişkin", species.fryVsAdultDiet)
                    InfoLine("Vitamin / Mineral", species.vitaminNotes)
                }
            }

            // 6. Sağlık
            item {
                DetailCard("Sağlık & Hastalık Riskleri") {
                    InfoLine("Sık Hastalıklar", species.commonDiseases)
                    InfoLine("Hastalık Belirtileri", species.diseaseSymptoms)
                    InfoLine("Stres Belirtileri", species.stressSymptoms)
                    InfoLine("Normal Davranış", species.normalBehavior)
                    InfoLine("Anormal Davranış", species.abnormalBehavior)
                    InfoLine("Önleyici Bakım", species.preventiveCare)
                }
            }

            // 7. Bilimsel Kaynak & Güvenilirlik
            item {
                Surface(
                    shape = RoundedCornerShape(16.dp),
                    color = MaterialTheme.colorScheme.secondaryContainer
                ) {
                    Row(
                        modifier = Modifier.padding(14.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            Icons.Filled.Verified,
                            contentDescription = "Kaynak",
                            tint = StatusSafe,
                            modifier = Modifier.size(24.dp)
                        )
                        Spacer(Modifier.width(10.dp))
                        Column {
                            Text("Kaynak: ${species.sourceName}", style = MaterialTheme.typography.titleSmall)
                            Text(species.sourceUrl, style = MaterialTheme.typography.bodySmall)
                            Text(
                                "Son doğrulama: ${species.lastVerifiedDate} • Güven düzeyi: ${species.confidenceLevel}",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSecondaryContainer.copy(alpha = 0.8f)
                            )
                        }
                    }
                }
            }
            item { Spacer(Modifier.height(16.dp)) }
        }
    }

    if (showAddTankDialog && species != null) {
        AlertDialog(
            onDismissRequest = { showAddTankDialog = false },
            title = { Text("${species.nameTr} hangi akvaryuma eklensin?") },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    tanks.forEach { t ->
                        Surface(
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(12.dp),
                            color = MaterialTheme.colorScheme.surfaceContainerHigh,
                            onClick = {
                                onAddToTank(t.id, species.schoolingMinCount.coerceAtLeast(1))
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
private fun DetailCard(title: String, content: @Composable () -> Unit) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(18.dp),
        color = MaterialTheme.colorScheme.surfaceContainer,
        tonalElevation = 1.dp
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(title, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
            Spacer(Modifier.height(10.dp))
            content()
        }
    }
}

@Composable
private fun InfoLine(label: String, value: String) {
    Column(modifier = Modifier.padding(vertical = 3.dp)) {
        Text(label, style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.primary)
        Text(value, style = MaterialTheme.typography.bodyMedium)
    }
}

@Composable
private fun ParamRangeBlock(label: String, ideal: String, tolerable: String, risk: String) {
    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
        Text(label, style = MaterialTheme.typography.titleSmall)
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Box(
                Modifier
                    .weight(1f)
                    .clip(RoundedCornerShape(8.dp))
                    .background(StatusSafe.copy(alpha = 0.14f))
                    .padding(8.dp)
            ) {
                Column {
                    Text("İdeal", style = MaterialTheme.typography.labelSmall, color = StatusSafe)
                    Text(ideal, style = MaterialTheme.typography.bodySmall, fontWeight = FontWeight.SemiBold)
                }
            }
            Box(
                Modifier
                    .weight(1f)
                    .clip(RoundedCornerShape(8.dp))
                    .background(StatusCaution.copy(alpha = 0.14f))
                    .padding(8.dp)
            ) {
                Column {
                    Text("Tolere Edilebilir", style = MaterialTheme.typography.labelSmall, color = StatusCaution)
                    Text(tolerable, style = MaterialTheme.typography.bodySmall, fontWeight = FontWeight.SemiBold)
                }
            }
        }
        Text("Riskli aralık: $risk", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
    }
}
