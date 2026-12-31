package com.example.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Block
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.ui.graphics.Color
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.data.local.FeedingTaskEntity
import com.example.data.local.SpeciesEntity
import com.example.data.local.TankEntity
import com.example.domain.CompatibilityEngine
import com.example.domain.CompatibilityStatus
import com.example.ui.components.AquaWaveProgressBar
import com.example.ui.components.AuroraCard
import com.example.ui.theme.OceanBlue
import com.example.ui.theme.StatusCaution
import com.example.ui.theme.StatusDanger
import com.example.ui.theme.StatusSafe
import kotlin.math.roundToInt

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SetupWizardScreen(
    allSpecies: List<SpeciesEntity>,
    onBack: () -> Unit,
    onComplete: (TankEntity, List<String>, List<FeedingTaskEntity>) -> Unit
) {
    var step by remember { mutableIntStateOf(1) }
    val totalSteps = 8

    var targetSpecies by remember { mutableStateOf<SpeciesEntity?>(null) }
    var tankName by remember { mutableStateOf("AquaÇOMÜ Akvaryumum") }
    var subCategory by remember { mutableStateOf("Bitkili tatlı su") }
    var systemType by remember { mutableStateOf("FRESH") }
    var lengthStr by remember { mutableStateOf("60") }
    var widthStr by remember { mutableStateOf("30") }
    var heightStr by remember { mutableStateOf("35") }
    var isBowlSelected by remember { mutableStateOf(false) }
    var substrate by remember { mutableStateOf("Dere kumu") }
    val selectedIds = remember { mutableStateListOf<String>() }
    var cycleConfirmedZero by remember { mutableStateOf(false) }
    var fishLastConfirmed by remember { mutableStateOf(false) }

    val l = lengthStr.toDoubleOrNull()?.coerceAtLeast(15.0) ?: 60.0
    val w = widthStr.toDoubleOrNull()?.coerceAtLeast(15.0) ?: 30.0
    val h = heightStr.toDoubleOrNull()?.coerceAtLeast(15.0) ?: 35.0
    val grossL = (l * w * h) / 1000.0
    val netL = ((l * w * (h - 5.0).coerceAtLeast(10.0)) / 1000.0) * 0.88
    val recFilterLph = (netL * if (systemType == "SALT") 10 else 5).roundToInt()
    val recHeaterW = (((netL * 1.1) / 25.0).roundToInt() * 25).coerceAtLeast(25)

    val selectedSpecies = allSpecies.filter { it.id in selectedIds }
    val compatReport = remember(selectedSpecies, netL, systemType) {
        CompatibilityEngine.evaluateCombination(selectedSpecies, netL, systemType)
    }

    val tankTypeOptions = listOf(
        Triple("Tatlı su", "FRESH", "Başlangıç için en dengeli sistem"),
        Triple("Bitkili tatlı su", "FRESH", "Doğal filtrasyon ve görsellik"),
        Triple("Karides", "FRESH", "Nano & yumuşak su dostu"),
        Triple("Deniz balığı (FOWLR)", "SALT", "Canlı kaya & tuzlu su balıkları"),
        Triple("Resif", "SALT", "Mercan, yüksek ışık, Ca/dKH/Mg"),
        Triple("Acı su", "BRACKISH", "Değişken tuzluluk (Puffer, Scat)"),
        Triple("Soğuk su", "COLD", "Japon balığı, Zebra danio"),
        Triple("Üretim akvaryumu", "FRESH", "Pipo filtre & yavru güvenli ortam")
    )

    val nextBlockedByBowl = step == 2 && isBowlSelected

    Scaffold(
        containerColor = Color.Transparent,
        topBar = {
            TopAppBar(
                title = { Text("Kurulum Sihirbazı ($step/$totalSteps)") },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color.Transparent,
                    titleContentColor = MaterialTheme.colorScheme.onBackground,
                    navigationIconContentColor = MaterialTheme.colorScheme.onBackground,
                    actionIconContentColor = MaterialTheme.colorScheme.onBackground
                ),
                navigationIcon = {
                    IconButton(onClick = { if (step > 1) step-- else onBack() }) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Geri")
                    }
                }
            )
        },
        bottomBar = {
            Surface(color = MaterialTheme.colorScheme.surface.copy(alpha = 0.80f), tonalElevation = 0.dp) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 12.dp),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    if (step > 1) {
                        OutlinedButton(onClick = { step-- }, modifier = Modifier.weight(1f)) {
                            Text("Geri")
                        }
                    }
                    Button(
                        enabled = !nextBlockedByBowl,
                        onClick = {
                            if (step < totalSteps) {
                                step++
                            } else {
                                val recommendedFilter = when {
                                    systemType == "SALT" -> "Canlı kaya + Protein Skimmer + $recFilterLph L/s"
                                    subCategory.contains("Karides") || subCategory.contains("Üretim") || targetSpecies?.id == "betta" -> "Pipo (sünger) filtre (yavru/karides güvenli)"
                                    netL >= 80 -> "Dış filtre ($recFilterLph L/s biyolojik)"
                                    else -> "Askı/HOB veya dış filtre ($recFilterLph L/s)"
                                }
                                val entity = TankEntity(
                                    name = tankName.trim().ifEmpty { "AquaÇOMÜ Akvaryum" },
                                    systemType = systemType,
                                    subCategory = subCategory,
                                    lengthCm = l,
                                    widthCm = w,
                                    heightCm = h,
                                    grossLiters = grossL,
                                    netLiters = netL,
                                    filterSpec = recommendedFilter,
                                    heaterWatt = if (systemType == "COLD") 0 else recHeaterW,
                                    lightingSpec = if (subCategory.contains("Resif")) "Resif LED (aktinik)" else "Full-spectrum LED (6-8 saat/gün)",
                                    substrate = substrate,
                                    equipmentNotes = "Bakteri kültürü, klorsuzlaştırıcı, test kiti (NH3/NO2/NO3/pH), termometre",
                                    cycleStage = if (cycleConfirmedZero) "TAMAMLANDI" else "KURULUM"
                                )
                                val tasks = listOf(
                                    FeedingTaskEntity(tankId = 0, foodType = targetSpecies?.recommendedFoods?.substringBefore(",") ?: "Ana Yem", timeLabel = "09:00", frequencyLabel = "Her gün", portionNote = "2 dk içinde bitecek kadar"),
                                    FeedingTaskEntity(tankId = 0, foodType = "Takviye / Alg / Canlı Yem", timeLabel = "19:00", frequencyLabel = "Haftada 3 gün", portionNote = "Haftada 1 gün açlık günü bırakın")
                                )
                                onComplete(entity, selectedIds.toList(), tasks)
                            }
                        },
                        modifier = Modifier.weight(1f).testTag("wizard_next_btn")
                    ) {
                        Text(if (step < totalSteps) "İleri" else "Kaydet & Test Ekranı")
                    }
                }
            }
        }
    ) { innerPad ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPad)
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            AquaWaveProgressBar(
                progress = step.toFloat() / totalSteps.toFloat(),
                modifier = Modifier.fillMaxWidth()
            )

            when (step) {
                1 -> {
                    Text("Adım 1: Hedef Türe Göre Kurulum", style = MaterialTheme.typography.headlineMedium)
                    Text(
                        "İsterseniz doğrudan beslemek istediğiniz hedef türü seçin; hacim, filtre ve ısı otomatik ayarlansın!",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    val quickTargets = allSpecies.filter {
                        it.id in listOf("guppy", "betta", "neon_tetra", "neocaridina", "goldfish", "discus", "clown_ocellaris", "malawi_mbuna")
                    }
                    if (quickTargets.isNotEmpty()) {
                        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            items(quickTargets, key = { "tgt_${it.id}" }) { sp ->
                                val picked = targetSpecies?.id == sp.id
                                FilterChip(
                                    selected = picked,
                                    onClick = {
                                        targetSpecies = sp
                                        tankName = "${sp.nameTr} Akvaryumum"
                                        systemType = sp.waterSystem
                                        subCategory = when {
                                            sp.category == "SHRIMP" -> "Karides"
                                            sp.waterSystem == "SALT" -> "Deniz balığı (FOWLR)"
                                            sp.waterSystem == "COLD" -> "Soğuk su"
                                            else -> "Bitkili tatlı su"
                                        }
                                        // Recommend safe tank dimensions automatically
                                        when {
                                            sp.recommendedTankLiters >= 250 -> { lengthStr = "120"; widthStr = "45"; heightStr = "50" }
                                            sp.recommendedTankLiters >= 150 -> { lengthStr = "100"; widthStr = "40"; heightStr = "45" }
                                            sp.recommendedTankLiters >= 80 -> { lengthStr = "70"; widthStr = "35"; heightStr = "40" }
                                            sp.recommendedTankLiters >= 40 -> { lengthStr = "50"; widthStr = "30"; heightStr = "32" }
                                            else -> { lengthStr = "40"; widthStr = "25"; heightStr = "28" }
                                        }
                                        if (sp.id !in selectedIds) {
                                            selectedIds.clear()
                                            selectedIds.add(sp.id)
                                        }
                                    },
                                    label = { Text("${sp.nameTr} (${sp.minTankLiters}L+)") }
                                )
                            }
                        }
                    }
                    OutlinedTextField(
                        value = tankName,
                        onValueChange = { tankName = it },
                        label = { Text("Akvaryum Adı") },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth().testTag("wizard_tank_name")
                    )
                    targetSpecies?.let { sp ->
                        AuroraCard(modifier = Modifier.fillMaxWidth()) {
                            Column(Modifier.padding(12.dp)) {
                                Text("Hedef Tür Özeti: ${sp.nameTr}", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                                Text(
                                    "İdeal ısı: ${sp.tempIdealMinC}-${sp.tempIdealMaxC}°C • pH ${sp.phIdealMin}-${sp.phIdealMax}\nÖnerilen hacim: ${sp.recommendedTankLiters} L • Üretim: ${sp.breedingNotes}",
                                    style = MaterialTheme.typography.bodySmall
                                )
                            }
                        }
                    }
                    tankTypeOptions.forEach { (label, sys, desc) ->
                        val selected = subCategory == label
                        Surface(
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(14.dp),
                            color = if (selected) MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.surfaceContainer,
                            onClick = {
                                subCategory = label
                                systemType = sys
                            }
                        ) {
                            Row(Modifier.padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
                                Column(Modifier.weight(1f)) {
                                    Text(label, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                                    Text(desc, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                }
                                if (selected) Icon(Icons.Filled.CheckCircle, contentDescription = null, tint = StatusSafe)
                            }
                        }
                    }
                }

                2 -> {
                    Text("Adım 2: Tank Şekli, Boyut ve Fanus Kontrolü", style = MaterialTheme.typography.headlineMedium)
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        FilterChip(
                            selected = !isBowlSelected,
                            onClick = { isBowlSelected = false },
                            label = { Text("Dikdörtgen Akvaryum") }
                        )
                        FilterChip(
                            selected = isBowlSelected,
                            onClick = { isBowlSelected = true },
                            label = { Text("Yuvarlak Fanus") },
                            modifier = Modifier.testTag("wizard_bowl_chip")
                        )
                    }
                    if (isBowlSelected) {
                        Surface(
                            shape = RoundedCornerShape(16.dp),
                            color = StatusDanger.copy(alpha = 0.16f),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(Modifier.padding(14.dp), verticalAlignment = Alignment.CenterVertically) {
                                Icon(Icons.Filled.Block, contentDescription = null, tint = StatusDanger)
                                Spacer(Modifier.width(10.dp))
                                Text(
                                    "FANUS YASAKTIR! Fanusta oksijen yüzeyi çok küçüktür, filtre/ısıtıcı takılamaz ve balıklar acı çekerek ölür. Devam etmek için lütfen dikdörtgen akvaryum seçin.",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = StatusDanger,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                    } else {
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            OutlinedTextField(lengthStr, { lengthStr = it }, label = { Text("Uzunluk (cm)") }, keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number), modifier = Modifier.weight(1f))
                            OutlinedTextField(widthStr, { widthStr = it }, label = { Text("Genişlik (cm)") }, keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number), modifier = Modifier.weight(1f))
                            OutlinedTextField(heightStr, { heightStr = it }, label = { Text("Yükseklik (cm)") }, keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number), modifier = Modifier.weight(1f))
                        }
                        Surface(shape = RoundedCornerShape(16.dp), color = MaterialTheme.colorScheme.secondaryContainer, modifier = Modifier.fillMaxWidth()) {
                            Column(Modifier.padding(16.dp)) {
                                Text("Brüt Hacim: ${grossL.roundToInt()} Litre", style = MaterialTheme.typography.titleMedium)
                                Text("Tahmini Net Su Hacmi: ${netL.roundToInt()} Litre", style = MaterialTheme.typography.headlineMedium, color = OceanBlue)
                                Text("Kum, dekor ve üstten boşluk düşülerek hesaplandı.", style = MaterialTheme.typography.bodySmall)
                            }
                        }
                    }
                }

                3 -> {
                    Text("Adım 3: Canlı Seçimi & Uyum Kontrolü", style = MaterialTheme.typography.headlineMedium)
                    if (selectedSpecies.isNotEmpty()) {
                        val color = when (compatReport.overall) {
                            CompatibilityStatus.SUITABLE -> StatusSafe
                            CompatibilityStatus.CONDITIONAL -> StatusCaution
                            CompatibilityStatus.INCOMPATIBLE -> StatusDanger
                        }
                        Surface(shape = RoundedCornerShape(14.dp), color = color.copy(alpha = 0.14f), modifier = Modifier.fillMaxWidth()) {
                            Column(Modifier.padding(12.dp)) {
                                Text("Uyumluluk: ${compatReport.overall.labelTr}", color = color, fontWeight = FontWeight.Bold)
                                Text(compatReport.summary, style = MaterialTheme.typography.bodySmall)
                                compatReport.issues.take(3).forEach {
                                    Text("• ${it.title}", style = MaterialTheme.typography.bodySmall, color = color)
                                }
                            }
                        }
                    }
                    val suggestions = allSpecies.filter { it.waterSystem == systemType || (systemType == "FRESH" && it.waterSystem == "COLD") }.take(20)
                    suggestions.forEach { sp ->
                        val picked = sp.id in selectedIds
                        FilterChip(
                            selected = picked,
                            onClick = { if (picked) selectedIds.remove(sp.id) else selectedIds.add(sp.id) },
                            label = { Text("${sp.nameTr} (${sp.minTankLiters}L+)") }
                        )
                    }
                }

                4 -> {
                    Text("Adım 4: Önerilen Ekipman & Filtre", style = MaterialTheme.typography.headlineMedium)
                    val simpleFilterRec = when {
                        systemType == "SALT" -> "Canlı kaya + Protein skimmer + $recFilterLph L/s dalga/dönüş."
                        subCategory.contains("Karides") || subCategory.contains("Üretim") || targetSpecies?.id == "betta" -> "Pipo (sünger) filtre: yumuşak akıntı, yavru/karides çekmez!"
                        netL >= 80 -> "Dış (canister) filtre ($recFilterLph L/s): en yüksek bakteri kapasitesi."
                        else -> "Askı/HOB şelale filtre ($recFilterLph L/s): pratik, sessiz ve temizlik kolay."
                    }
                    EquipCard("Filtre Önerisi", simpleFilterRec)
                    EquipCard("Bakteri Kültürü", "Güvenilir sıvı bakteri kültürü şişesini klorsuz suya doğrudan filtre süngeri üzerine dökün.")
                    EquipCard("Isıtıcı", if (systemType == "COLD") "Soğuk su sisteminde genelde ısıtıcı gerekmez (oda >15°C)." else "Önerilen: $recHeaterW W termostatlı ısıtıcı.")
                    EquipCard("Test Kitleri", "NH3, NO2, NO3, pH damla test seti — canlı eklemenin tek güvenli yoludur.")
                }

                5 -> {
                    Text("Adım 5: Taban ve Dekorasyon", style = MaterialTheme.typography.headlineMedium)
                    val substrates = listOf("Dere kumu", "Silis kum", "Hagen tarzı inert kum", "Aktif bitki toprağı", "Mercan kırığı", "Aragonit kum")
                    substrates.forEach { s ->
                        FilterChip(selected = substrate == s, onClick = { substrate = s }, label = { Text(s) })
                    }
                    if (substrate == "Mercan kırığı" || substrate == "Aragonit kum") {
                        Surface(shape = RoundedCornerShape(12.dp), color = StatusCaution.copy(alpha = 0.14f)) {
                            Row(Modifier.padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
                                Icon(Icons.Filled.Warning, contentDescription = null, tint = StatusCaution)
                                Spacer(Modifier.width(8.dp))
                                Text(
                                    "Dikkat: $substrate pH ve sertliği yükseltir. Yumuşak su balıkları ve Caridina karides için UYGUN DEĞİLDİR.",
                                    style = MaterialTheme.typography.bodySmall
                                )
                            }
                        }
                    }
                }

                6 -> {
                    Text("Adım 6: Evde Su Dinlendirme & Hazırlık", style = MaterialTheme.typography.headlineMedium)
                    if (systemType == "SALT") {
                        EquipCard("1. RO/DI Saf Su", "0 ppm TDS RO/DI su kullanın.")
                        EquipCard("2. Sentetik Deniz Tuzu", "Sofra tuzu ASLA kullanılmaz! 35 ppt (~1.025 SG) hedefleyin.")
                    } else {
                        EquipCard("1. Deterjansız Kova & 24-48 Saat Dinlendirme", "Kapağı açık bekletin veya kaliteli su düzenleyici (klor/kloramin giderici) ekleyin.")
                        EquipCard("2. Isı Eşitleme", "Yeni su ile tank suyu arasındaki fark ±1°C içinde olmalıdır.")
                        EquipCard("3. Doğru Su Değişimi", "Haftada 1 kez %20-30 dip çekimi yapın; ASLA %100 boşaltmayın.")
                    }
                }

                7 -> {
                    Text("Adım 7: Azot Döngüsü & En Son Balık Kuralı", style = MaterialTheme.typography.headlineMedium)
                    Surface(shape = RoundedCornerShape(16.dp), color = StatusDanger.copy(alpha = 0.14f)) {
                        Text(
                            "ALTIN KURAL: Amonyak (NH3) = 0 ve Nitrit (NO2) = 0 doğrulanmadan CANLI ALINMAZ! Balık her zaman EN SON alınır.",
                            style = MaterialTheme.typography.bodyMedium,
                            color = StatusDanger,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(14.dp)
                        )
                    }
                    EquipCard("Bakteri Kültürü Kullanımı", "Filtre 7/24 çalışmalıdır. Süngeri musluk suyunda yıkamayın; tanktan çektiğiniz suda çalkalayın.")
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Checkbox(checked = cycleConfirmedZero, onCheckedChange = { cycleConfirmedZero = it })
                        Text("Test kiti ile NH3=0 ve NO2=0 doğrulandı.", style = MaterialTheme.typography.bodySmall)
                    }
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Checkbox(checked = fishLastConfirmed, onCheckedChange = { fishLastConfirmed = it })
                        Text("Balığı / canlıyı en son adımda alacağımı onaylıyorum.", style = MaterialTheme.typography.bodySmall)
                    }
                }

                8 -> {
                    Text("Adım 8: Yemleme, Üretim & Son Kontrol", style = MaterialTheme.typography.headlineMedium)
                    EquipCard("Yemleme Saatleri", "Sabah 09:00 ve Akşam 19:00 — 2 dakikada bitecek kadar! Haftada 1 gün açlık günü.")
                    EquipCard("Üretim İçin Kısa Not", targetSpecies?.breedingNotes ?: "Yavru güvenliği için pipo filtre + yoğun moss + mikro/artemia yem hazırlayın.")
                    EquipCard("Kurulum Özetiniz", "$tankName • $subCategory • ${netL.roundToInt()} L net\nTaban: $substrate\nSeçilen canlılar: ${if (selectedSpecies.isEmpty()) "Sonra eklenecek" else selectedSpecies.joinToString { it.nameTr }}")
                    Text("Planı kaydettikten sonra Zorunlu Bakım Testini çözerek balıklarınızın yaşam risk raporunu görebilirsiniz!", style = MaterialTheme.typography.bodySmall, color = OceanBlue, fontWeight = FontWeight.SemiBold)
                }
            }
        }
    }
}

@Composable
private fun EquipCard(title: String, desc: String) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(14.dp),
        color = MaterialTheme.colorScheme.surfaceContainer
    ) {
        Column(Modifier.padding(14.dp)) {
            Text(title, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
            Spacer(Modifier.height(2.dp))
            Text(desc, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}
