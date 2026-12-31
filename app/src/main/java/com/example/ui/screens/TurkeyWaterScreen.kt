package com.example.ui.screens

import androidx.compose.foundation.layout.Arrangement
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.CloudDone
import androidx.compose.material.icons.filled.CloudOff
import androidx.compose.material.icons.filled.LocationCity
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.WaterDrop
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.ui.graphics.Color
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.local.SpeciesEntity
import com.example.domain.ProvinceWaterProfile
import com.example.domain.TapWaterRisk
import com.example.domain.TurkeyWaterData
import com.example.ui.components.AuroraCard
import com.example.ui.theme.JetBrainsMono
import com.example.ui.theme.OceanBlue
import com.example.ui.theme.StatusCaution
import com.example.ui.theme.StatusDanger
import com.example.ui.theme.StatusSafe

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TurkeyWaterScreen(
    selectedProvinceName: String,
    selectedDistrictName: String,
    allSpecies: List<SpeciesEntity>,
    onLocationSelected: (String, String) -> Unit,
    onOpenSpecies: (String) -> Unit,
    onBack: () -> Unit
) {
    val context = LocalContext.current
    var isOnline by remember { mutableStateOf(TurkeyWaterData.isDeviceOnline(context)) }
    var showProvincePicker by remember { mutableStateOf(false) }
    var riskFilter by remember { mutableStateOf<TapWaterRisk?>(null) }

    val profile = remember(selectedProvinceName) {
        TurkeyWaterData.allProvinces.firstOrNull { it.name == selectedProvinceName }
            ?: TurkeyWaterData.allProvinces.first { it.name == "Çanakkale" }
    }
    val district = if (selectedDistrictName in profile.districts) selectedDistrictName else profile.districts.first()

    val matches = remember(profile, allSpecies) {
        TurkeyWaterData.evaluateFreshwaterSpecies(profile, allSpecies)
    }
    val visibleMatches = remember(matches, riskFilter) {
        if (riskFilter == null) matches else matches.filter { it.risk == riskFilter }
    }
    val suitableCount = matches.count { it.risk == TapWaterRisk.SUITABLE }
    val cautionCount = matches.count { it.risk == TapWaterRisk.CAUTION }
    val riskyCount = matches.count { it.risk == TapWaterRisk.RISKY }

    Scaffold(
        containerColor = Color.Transparent,
        topBar = {
            TopAppBar(
                title = { Text("81 İl Çeşme Suyu & Tür Elemesi") },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color.Transparent,
                    titleContentColor = MaterialTheme.colorScheme.onBackground,
                    navigationIconContentColor = MaterialTheme.colorScheme.onBackground,
                    actionIconContentColor = MaterialTheme.colorScheme.onBackground
                ),
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Geri")
                    }
                },
                actions = {
                    IconButton(onClick = { isOnline = TurkeyWaterData.isDeviceOnline(context) }) {
                        Icon(Icons.Filled.Refresh, contentDescription = "Bağlantıyı kontrol et")
                    }
                }
            )
        }
    ) { innerPad ->
        LazyColumn(
            modifier = Modifier.fillMaxSize().padding(innerPad),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Online / Offline status banner (honest data provenance!)
            item {
                val bannerColor = if (isOnline) OceanBlue else StatusCaution
                Surface(
                    shape = RoundedCornerShape(14.dp),
                    color = bannerColor.copy(alpha = 0.14f),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(Modifier.padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            if (isOnline) Icons.Filled.CloudDone else Icons.Filled.CloudOff,
                            contentDescription = null,
                            tint = bannerColor
                        )
                        Spacer(Modifier.width(10.dp))
                        Column {
                            Text(
                                if (isOnline) "Çevrimiçi Mod (İnternet Aktif)" else "Çevrimdışı Mod (İnternet Yok)",
                                style = MaterialTheme.typography.titleSmall,
                                color = bannerColor,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                if (isOnline)
                                    "81 il belediyesi (${profile.authority}) tek ortak canlı API sunmadığı için yerel referans su profili gösterilir; güncel analiz raporu için belediye su idaresi sayfasını doğrulayın."
                                else
                                    "İnternet gerekmeden 81 il referans çeşme suyu verisiyle tür elemesi yapılır.",
                                style = MaterialTheme.typography.bodySmall
                            )
                        }
                    }
                }
            }

            // Province & District Picker Card with Aurora RGB border
            item {
                AuroraCard(modifier = Modifier.fillMaxWidth()) {
                    Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(Icons.Filled.LocationCity, contentDescription = null, tint = OceanBlue)
                                Spacer(Modifier.width(8.dp))
                                Column {
                                    Text("${profile.plate} • ${profile.name} / $district", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                                    Text("Kaynak: ${profile.authority}", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                }
                            }
                            OutlinedButton(
                                onClick = { showProvincePicker = true },
                                modifier = Modifier.testTag("pick_province_btn")
                            ) {
                                Text("İl Seç")
                            }
                        }
                        LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                            items(profile.districts) { dist ->
                                FilterChip(
                                    selected = dist == district,
                                    onClick = { onLocationSelected(profile.name, dist) },
                                    label = { Text(dist) }
                                )
                            }
                        }
                        // Water metrics row
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            WaterMetricChip("pH", "${profile.ph}", Modifier.weight(1f))
                            WaterMetricChip("GH", "${profile.gh.toInt()} dGH", Modifier.weight(1f))
                            WaterMetricChip("KH", "${profile.kh.toInt()} dKH", Modifier.weight(1f))
                            WaterMetricChip("TDS", "${profile.tds}", Modifier.weight(1f))
                        }
                        Text(
                            "Sertlik Sınıfı: ${profile.hardnessLabel} — ${profile.note}",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }

            // Risk group filter chips
            item {
                Text("Tatlı Su Tür Elemesi & Risk Raporu", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                Spacer(Modifier.height(6.dp))
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    item {
                        FilterChip(
                            selected = riskFilter == null,
                            onClick = { riskFilter = null },
                            label = { Text("Tümü (${matches.size})") }
                        )
                    }
                    item {
                        FilterChip(
                            selected = riskFilter == TapWaterRisk.SUITABLE,
                            onClick = { riskFilter = TapWaterRisk.SUITABLE },
                            label = { Text("Uygun ($suitableCount)") }
                        )
                    }
                    item {
                        FilterChip(
                            selected = riskFilter == TapWaterRisk.CAUTION,
                            onClick = { riskFilter = TapWaterRisk.CAUTION },
                            label = { Text("Dikkat ($cautionCount)") }
                        )
                    }
                    item {
                        FilterChip(
                            selected = riskFilter == TapWaterRisk.RISKY,
                            onClick = { riskFilter = TapWaterRisk.RISKY },
                            label = { Text("Riskli ($riskyCount)") }
                        )
                    }
                }
            }

            items(visibleMatches, key = { "tw_${it.species.id}" }) { m ->
                val color = when (m.risk) {
                    TapWaterRisk.SUITABLE -> StatusSafe
                    TapWaterRisk.CAUTION -> StatusCaution
                    TapWaterRisk.RISKY -> StatusDanger
                }
                Surface(
                    shape = RoundedCornerShape(14.dp),
                    color = MaterialTheme.colorScheme.surfaceContainer,
                    onClick = { onOpenSpecies(m.species.id) },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(Modifier.padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Filled.WaterDrop, contentDescription = null, tint = color, modifier = Modifier.size(24.dp))
                        Spacer(Modifier.width(10.dp))
                        Column(Modifier.weight(1f)) {
                            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                                Text(m.species.nameTr, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                                Text(
                                    when (m.risk) {
                                        TapWaterRisk.SUITABLE -> "UYGUN"
                                        TapWaterRisk.CAUTION -> "DİKKAT"
                                        TapWaterRisk.RISKY -> "RİSKLİ"
                                    },
                                    style = MaterialTheme.typography.labelSmall,
                                    color = color,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                            Text(
                                "Hedef: pH ${m.species.phMin}-${m.species.phMax} • ${m.species.ghRange}",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            Text(m.reason, style = MaterialTheme.typography.bodySmall, color = color.copy(alpha = 0.9f))
                        }
                    }
                }
            }
        }
    }

    if (showProvincePicker) {
        ProvincePickerDialog(
            onDismiss = { showProvincePicker = false },
            onPick = { p ->
                onLocationSelected(p.name, p.districts.first())
                showProvincePicker = false
            }
        )
    }
}

@Composable
private fun WaterMetricChip(label: String, value: String, modifier: Modifier = Modifier) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(10.dp),
        color = OceanBlue.copy(alpha = 0.12f)
    ) {
        Column(
            modifier = Modifier.padding(vertical = 8.dp, horizontal = 4.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(label, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
            Text(
                value,
                style = MaterialTheme.typography.labelLarge.copy(fontFamily = JetBrainsMono),
                fontWeight = FontWeight.Bold
            )
        }
    }
}

@Composable
private fun ProvincePickerDialog(
    onDismiss: () -> Unit,
    onPick: (ProvinceWaterProfile) -> Unit
) {
    var search by remember { mutableStateOf("") }
    val filtered = remember(search) {
        TurkeyWaterData.allProvinces.filter {
            search.isBlank() ||
                it.name.contains(search, ignoreCase = true) ||
                it.plate.toString() == search.trim()
        }
    }
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("İl Seçin (81 İl)") },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedTextField(
                    value = search,
                    onValueChange = { search = it },
                    placeholder = { Text("İl adı veya plaka (ör. 17, Çanakkale)") },
                    leadingIcon = { Icon(Icons.Filled.Search, contentDescription = null) },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
                Column(modifier = Modifier.height(340.dp).verticalScroll(rememberScrollState()), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    filtered.forEach { p ->
                        Surface(
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(10.dp),
                            color = MaterialTheme.colorScheme.surfaceContainerHigh,
                            onClick = { onPick(p) }
                        ) {
                            Row(Modifier.padding(10.dp), horizontalArrangement = Arrangement.SpaceBetween) {
                                Text("${p.plate} - ${p.name}", style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Medium)
                                Text("pH ${p.ph} • ${p.hardnessLabel}", style = MaterialTheme.typography.labelSmall, color = OceanBlue)
                            }
                        }
                    }
                }
            }
        },
        confirmButton = {
            TextButton(onClick = onDismiss) { Text("Kapat") }
        }
    )
}
