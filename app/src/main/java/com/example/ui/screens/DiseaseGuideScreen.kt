package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.Biotech
import androidx.compose.material.icons.rounded.Clear
import androidx.compose.material.icons.rounded.HideImage
import androidx.compose.material.icons.rounded.MedicalServices
import androidx.compose.material.icons.rounded.Schedule
import androidx.compose.material.icons.rounded.Verified
import androidx.compose.material.icons.rounded.Warning
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.local.DiseaseGuideEntity
import com.example.ui.components.AuroraCard
import com.example.ui.components.GlassIconBadge
import com.example.ui.theme.CoralAccent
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

private enum class UrgencyLevel(val label: String, val priority: Int, val color: Color) {
    EMERGENCY("ACİL", 3, StatusDanger),
    MODERATE("ORTA", 2, StatusCaution),
    LOW("DÜŞÜK", 1, StatusSafe)
}

private data class DiseaseClinicalMeta(
    val urgency: UrgencyLevel,
    val duration: String,
    val symptomKeys: Set<String>
)

private val symptomTriageOptions = listOf(
    "white_spots" to "Beyaz nokta / benek",
    "gold_dust" to "Altın / pas tozu",
    "cotton_mucus" to "Pamuksu / kalın mukus",
    "fin_rot" to "Yüzgeç erimesi",
    "surface_gasping" to "Yüzeyde soluma",
    "bloating_scales" to "Karın / pul kabarması",
    "erratic_swim" to "Dengesiz yüzme",
    "ulcers_red" to "Kırmızı yara / ülser",
    "shrimp_molt" to "Karides kabuk / ani ölüm",
    "leaf_yellow" to "Yaprak sararma / delik",
    "algae" to "Yosun (sakal / nokta)",
    "coral_closed" to "Mercan kapanma / beyazlama"
)

private fun clinicalMetaFor(guide: DiseaseGuideEntity): DiseaseClinicalMeta {
    val mapped = when (guide.id) {
        "gasping_surface" -> DiseaseClinicalMeta(
            UrgencyLevel.EMERGENCY, "Acil müdahale (1–6 saat)",
            setOf("surface_gasping")
        )
        "marine_velvet_amyloodinium" -> DiseaseClinicalMeta(
            UrgencyLevel.EMERGENCY, "14–21 gün karantina",
            setOf("gold_dust", "surface_gasping")
        )
        "marine_brooklynella" -> DiseaseClinicalMeta(
            UrgencyLevel.EMERGENCY, "10–14 gün karantina",
            setOf("cotton_mucus", "surface_gasping")
        )
        "marine_uronema" -> DiseaseClinicalMeta(
            UrgencyLevel.EMERGENCY, "14–21 gün (erken evre)",
            setOf("ulcers_red", "erratic_swim")
        )
        "columnaris_cottonmouth" -> DiseaseClinicalMeta(
            UrgencyLevel.EMERGENCY, "7–14 gün",
            setOf("cotton_mucus", "ulcers_red", "fin_rot")
        )
        "pinecone_scales" -> DiseaseClinicalMeta(
            UrgencyLevel.EMERGENCY, "7–14 gün (ihtiyatlı)",
            setOf("bloating_scales")
        )
        "shrimp_copper_toxicity" -> DiseaseClinicalMeta(
            UrgencyLevel.EMERGENCY, "Acil 24–72 saat",
            setOf("shrimp_molt", "erratic_swim")
        )
        "ich_white_spot" -> DiseaseClinicalMeta(
            UrgencyLevel.MODERATE, "14–21 gün",
            setOf("white_spots", "surface_gasping")
        )
        "fresh_velvet" -> DiseaseClinicalMeta(
            UrgencyLevel.MODERATE, "10–14 gün",
            setOf("gold_dust", "surface_gasping")
        )
        "marine_ich_cryptocaryon" -> DiseaseClinicalMeta(
            UrgencyLevel.MODERATE, "4–6 hafta karantina",
            setOf("white_spots", "cotton_mucus", "surface_gasping")
        )
        "fin_rot" -> DiseaseClinicalMeta(
            UrgencyLevel.MODERATE, "7–14 gün",
            setOf("fin_rot", "cotton_mucus")
        )
        "fungal_growth" -> DiseaseClinicalMeta(
            UrgencyLevel.MODERATE, "7–10 gün",
            setOf("cotton_mucus", "fin_rot")
        )
        "erratic_swimming" -> DiseaseClinicalMeta(
            UrgencyLevel.MODERATE, "3–7 gün",
            setOf("erratic_swim", "bloating_scales")
        )
        "shrimp_sudden_death" -> DiseaseClinicalMeta(
            UrgencyLevel.EMERGENCY, "1–2 hafta mineral dengesi",
            setOf("shrimp_molt")
        )
        "shrimp_vorticella" -> DiseaseClinicalMeta(
            UrgencyLevel.MODERATE, "7–14 gün hijyen",
            setOf("cotton_mucus", "shrimp_molt")
        )
        "coral_closing" -> DiseaseClinicalMeta(
            UrgencyLevel.MODERATE, "1–3 hafta stabilizasyon",
            setOf("coral_closed")
        )
        "plant_rhizome_rot" -> DiseaseClinicalMeta(
            UrgencyLevel.MODERATE, "2–4 hafta toparlanma",
            setOf("leaf_yellow")
        )
        "plant_nutrient_deficiency" -> DiseaseClinicalMeta(
            UrgencyLevel.LOW, "2–4 hafta gübre dengesi",
            setOf("leaf_yellow")
        )
        "plant_bba_hair_algae" -> DiseaseClinicalMeta(
            UrgencyLevel.LOW, "2–6 hafta ışık/CO2 dengesi",
            setOf("algae")
        )
        "plant_gsa_algae" -> DiseaseClinicalMeta(
            UrgencyLevel.LOW, "2–4 hafta PO4/ışık ayarı",
            setOf("algae")
        )
        else -> null
    }
    if (mapped != null) return mapped

    val text = "${guide.symptomTitle} ${guide.visualSigns} ${guide.possibleCauses}".lowercase()
    val inferredKeys = buildSet {
        if ("benek" in text || "nokta" in text) add("white_spots")
        if ("altın" in text || "velvet" in text || "pas" in text) add("gold_dust")
        if ("pamuk" in text || "mukus" in text) add("cotton_mucus")
        if ("yüzgeç" in text) add("fin_rot")
        if ("yüzey" in text || "solu" in text) add("surface_gasping")
        if ("karın" in text || "pul" in text) add("bloating_scales")
        if ("dengesiz" in text || "yüzme" in text) add("erratic_swim")
        if ("ülser" in text || "kırmızı" in text) add("ulcers_red")
        if ("karides" in text || "kabuk" in text) add("shrimp_molt")
        if ("yaprak" in text || "rizom" in text) add("leaf_yellow")
        if ("yosun" in text || "alg" in text) add("algae")
        if ("mercan" in text || "polip" in text) add("coral_closed")
    }
    return DiseaseClinicalMeta(UrgencyLevel.MODERATE, "7–14 gün", inferredKeys)
}

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun DiseaseGuideScreen(
    guides: List<DiseaseGuideEntity>,
    onBack: () -> Unit
) {
    val isDark = LocalIsDarkTheme.current
    var filter by remember { mutableStateOf("ALL") }
    var selectedSymptoms by remember { mutableStateOf<Set<String>>(emptySet()) }
    var triageExpanded by remember { mutableStateOf(true) }

    val tabs = listOf(
        "ALL" to "Tümü",
        "FRESH" to "Tatlı Su",
        "SALT" to "Deniz",
        "SHRIMP" to "Karides",
        "PLANT" to "Bitki",
        "CORAL" to "Mercan"
    )

    val rankedGuides = remember(guides, filter, selectedSymptoms) {
        val systemFiltered = if (filter == "ALL") {
            guides
        } else {
            guides.filter { it.waterSystem == filter || it.waterSystem == "ALL" }
        }
        val withMeta = systemFiltered.map { g ->
            val meta = clinicalMetaFor(g)
            val matchCount = if (selectedSymptoms.isEmpty()) 0 else meta.symptomKeys.count { it in selectedSymptoms }
            Triple(g, meta, matchCount)
        }
        if (selectedSymptoms.isEmpty()) {
            withMeta
        } else {
            withMeta
                .filter { it.third > 0 }
                .sortedWith(
                    compareByDescending<Triple<DiseaseGuideEntity, DiseaseClinicalMeta, Int>> { it.third }
                        .thenByDescending { it.second.urgency.priority }
                )
        }
    }

    Scaffold(
        containerColor = Color.Transparent,
        topBar = {
            TopAppBar(
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color.Transparent,
                    titleContentColor = MaterialTheme.colorScheme.onBackground,
                    navigationIconContentColor = MaterialTheme.colorScheme.onBackground
                ),
                title = { Text("Hastalık & Sorun Rehberi", style = MaterialTheme.typography.titleLarge) },
                navigationIcon = {
                    IconButton(onClick = onBack, modifier = Modifier.testTag("disease_back_btn")) {
                        Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Geri")
                    }
                }
            )
        }
    ) { innerPad ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPad),
            contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 8.dp, bottom = 36.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                AuroraCard(
                    modifier = Modifier.fillMaxWidth(),
                    containerColor = StatusDanger.copy(alpha = if (isDark) 0.16f else 0.10f)
                ) {
                    Row(
                        modifier = Modifier.padding(14.dp),
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                        verticalAlignment = Alignment.Top
                    ) {
                        GlassIconBadge(Icons.Rounded.Warning, StatusDanger, badgeSize = 36.dp, iconSize = 18.dp)
                        Text(
                            "Bu rehber kesin teşhis koymaz. Kaynaklar: MSD Veterinary Manual ve UF/IFAS EDIS. Yapay zekâ ile hastalık görseli üretilmez; doğrulanmış gerçek fotoğrafı olmayan kayıtlarda 'Görsel yok' yazılır.",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                }
            }

            // Symptom-based quick triage card
            item {
                AuroraCard(modifier = Modifier.fillMaxWidth()) {
                    Column(
                        modifier = Modifier.padding(14.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Row(
                                modifier = Modifier.weight(1f),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                GlassIconBadge(Icons.Rounded.Biotech, Turquoise, badgeSize = 32.dp, iconSize = 17.dp)
                                Column {
                                    Text(
                                        "Belirti Seçerek Hızlı Ön Tanı",
                                        style = MaterialTheme.typography.titleSmall,
                                        fontWeight = FontWeight.Bold
                                    )
                                    Text(
                                        if (selectedSymptoms.isEmpty()) "Gördüğünüz belirtileri seçin, olası sorunları sıralayalım"
                                        else "${selectedSymptoms.size} belirti seçili • ${rankedGuides.size} eşleşen kayıt",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                            }
                            if (selectedSymptoms.isNotEmpty()) {
                                TextButton(
                                    onClick = { selectedSymptoms = emptySet() },
                                    modifier = Modifier.testTag("clear_symptom_triage_btn")
                                ) {
                                    Icon(Icons.Rounded.Clear, contentDescription = null, modifier = Modifier.size(16.dp))
                                    Spacer(Modifier.width(4.dp))
                                    Text("Temizle")
                                }
                            } else {
                                TextButton(onClick = { triageExpanded = !triageExpanded }) {
                                    Text(if (triageExpanded) "Gizle" else "Aç")
                                }
                            }
                        }

                        AnimatedVisibility(visible = triageExpanded || selectedSymptoms.isNotEmpty()) {
                            FlowRow(
                                horizontalArrangement = Arrangement.spacedBy(6.dp),
                                verticalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                symptomTriageOptions.forEach { (key, label) ->
                                    val selected = key in selectedSymptoms
                                    FilterChip(
                                        selected = selected,
                                        onClick = {
                                            selectedSymptoms = if (selected) selectedSymptoms - key else selectedSymptoms + key
                                        },
                                        label = { Text(label, style = MaterialTheme.typography.labelSmall) },
                                        colors = FilterChipDefaults.filterChipColors(
                                            selectedContainerColor = Turquoise.copy(alpha = if (isDark) 0.30f else 0.20f),
                                            selectedLabelColor = if (isDark) FoamWhite else MaterialTheme.colorScheme.onBackground
                                        ),
                                        modifier = Modifier.testTag("symptom_chip_$key")
                                    )
                                }
                            }
                        }
                    }
                }
            }

            item {
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(tabs, key = { it.first }) { (key, label) ->
                        val chipAccent = categoryAccent(key)
                        FilterChip(
                            selected = filter == key,
                            onClick = { filter = key },
                            label = { Text(label, fontWeight = FontWeight.SemiBold) },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = chipAccent.copy(alpha = if (isDark) 0.28f else 0.18f),
                                selectedLabelColor = if (isDark) FoamWhite else MaterialTheme.colorScheme.onBackground
                            ),
                            modifier = Modifier.testTag("disease_filter_$key")
                        )
                    }
                }
            }

            if (rankedGuides.isEmpty()) {
                item {
                    AuroraCard(modifier = Modifier.fillMaxWidth()) {
                        Column(
                            modifier = Modifier.padding(20.dp),
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Text(
                                "Seçili belirti ve su sistemi için eşleşme bulunamadı",
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                "Su sistemi filtresini 'Tümü' yapabilir veya seçili belirtilerden bazılarını kaldırabilirsiniz.",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            }

            items(rankedGuides, key = { it.first.id }) { (g, meta, matchCount) ->
                val accent = categoryAccent(g.waterSystem)
                val categoryLabel = when (g.waterSystem) {
                    "FRESH" -> "Tatlı Su"
                    "SALT" -> "Deniz"
                    "SHRIMP" -> "Karides"
                    "PLANT" -> "Bitki"
                    "CORAL" -> "Mercan"
                    else -> "Genel"
                }

                AuroraCard(
                    modifier = Modifier.fillMaxWidth(),
                    waterSystem = when (g.waterSystem) {
                        "FRESH", "PLANT" -> "FRESH"
                        "SALT", "CORAL" -> "SALT"
                        else -> null
                    }
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Row(
                                modifier = Modifier.weight(1f),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                GlassIconBadge(Icons.Rounded.MedicalServices, accent, badgeSize = 34.dp, iconSize = 18.dp)
                                Text(
                                    g.symptomTitle,
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                            Spacer(Modifier.width(8.dp))
                            Box(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(9.dp))
                                    .background(accent.copy(alpha = 0.20f))
                                    .border(0.75.dp, accent.copy(alpha = 0.50f), RoundedCornerShape(9.dp))
                                    .padding(horizontal = 8.dp, vertical = 3.dp)
                            ) {
                                Text(
                                    categoryLabel,
                                    style = MaterialTheme.typography.labelSmall,
                                    color = if (isDark) FoamWhite else accent,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }

                        // Urgency badge + treatment duration pill + triage match score
                        FlowRow(
                            horizontalArrangement = Arrangement.spacedBy(6.dp),
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Box(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(9.dp))
                                    .background(meta.urgency.color.copy(alpha = 0.20f))
                                    .border(0.75.dp, meta.urgency.color.copy(alpha = 0.55f), RoundedCornerShape(9.dp))
                                    .padding(horizontal = 8.dp, vertical = 4.dp)
                            ) {
                                Text(
                                    "Aciliyet: ${meta.urgency.label}",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = if (isDark) FoamWhite else meta.urgency.color,
                                    fontWeight = FontWeight.Bold
                                )
                            }

                            Row(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(9.dp))
                                    .background(OceanBlue.copy(alpha = 0.16f))
                                    .border(0.75.dp, OceanBlue.copy(alpha = 0.42f), RoundedCornerShape(9.dp))
                                    .padding(horizontal = 8.dp, vertical = 4.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                Icon(
                                    Icons.Rounded.Schedule,
                                    contentDescription = null,
                                    tint = if (isDark) FoamWhite else OceanBlue,
                                    modifier = Modifier.size(13.dp)
                                )
                                Text(
                                    "Süre: ${meta.duration}",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = if (isDark) FoamWhite else OceanBlue,
                                    fontWeight = FontWeight.SemiBold
                                )
                            }

                            if (matchCount > 0) {
                                Box(
                                    modifier = Modifier
                                        .clip(RoundedCornerShape(9.dp))
                                        .background(Turquoise.copy(alpha = 0.22f))
                                        .border(0.75.dp, Turquoise.copy(alpha = 0.55f), RoundedCornerShape(9.dp))
                                        .padding(horizontal = 8.dp, vertical = 4.dp)
                                ) {
                                    Text(
                                        "$matchCount/${selectedSymptoms.size} belirti uyumu",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = if (isDark) FoamWhite else Turquoise,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                            }
                        }

                        // Honest photo credit or "Görsel yok" box (NO AI disease pictures!)
                        if (g.photoAuthor.isNotBlank()) {
                            Surface(
                                shape = RoundedCornerShape(10.dp),
                                color = MaterialTheme.colorScheme.surfaceContainerHigh
                            ) {
                                Text(
                                    "Fotoğraf: ${g.photoAuthor} • Lisans: ${g.photoLicense} • Kaynak: ${g.photoSourceUrl}",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                                )
                            }
                        } else {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clip(RoundedCornerShape(10.dp))
                                    .background(MaterialTheme.colorScheme.surfaceContainerHigh.copy(alpha = 0.72f))
                                    .padding(horizontal = 10.dp, vertical = 6.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Icon(
                                    Icons.Rounded.HideImage,
                                    contentDescription = "Görsel yok",
                                    tint = MaterialTheme.colorScheme.onSurfaceVariant,
                                    modifier = Modifier.size(16.dp)
                                )
                                Text(
                                    "Görsel yok (yapay zekâ ile hastalık görseli üretilmez)",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }

                        GuideRow("Belirti", g.visualSigns, accent)
                        GuideRow("1. Önce Suyu Kontrol Et", g.checkWaterFirst, StatusCaution)
                        GuideRow("Benzer Hastalıklar (Ayırıcı Bilgi)", g.differentialInfo, MarineBlue)
                        GuideRow("İlk Yapılacaklar", g.safeSupportSteps, StatusSafe)
                        GuideRow("Tedavi Yaklaşımı", g.treatmentInfo, Turquoise)
                        GuideRow("Riskli Türler & İlaç Uyarıları", g.speciesRisks, CoralAccent)

                        Spacer(Modifier.height(2.dp))
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Icon(Icons.Rounded.Verified, contentDescription = null, tint = StatusSafe, modifier = Modifier.size(16.dp))
                            Text(
                                "Kaynak: ${g.sourceName} • ${g.vetReferralNote}",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            }
        }
    }
}

private fun categoryAccent(key: String): Color = when (key) {
    "FRESH" -> FreshwaterTeal
    "SALT" -> MarineBlue
    "SHRIMP" -> CoralAccent
    "PLANT" -> FreshwaterGreen
    "CORAL" -> MarinePurple
    else -> OceanBlue
}

@Composable
private fun GuideRow(label: String, text: String, accent: Color) {
    Column(verticalArrangement = Arrangement.spacedBy(1.dp)) {
        Text(
            label,
            style = MaterialTheme.typography.labelMedium,
            color = accent,
            fontWeight = FontWeight.Bold
        )
        Text(text, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurface)
    }
}
