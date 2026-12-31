package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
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
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Block
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.FilterAlt
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Restaurant
import androidx.compose.material.icons.filled.WaterDrop
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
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
import com.example.data.local.SpeciesEntity
import com.example.ui.components.AuroraCard
import com.example.ui.components.AuroraGradientButton
import com.example.ui.components.AuroraHeaderPill
import com.example.ui.components.DifficultyBadge
import com.example.ui.theme.OceanBlue
import com.example.ui.theme.PlantAccent
import com.example.ui.theme.StatusCaution
import com.example.ui.theme.StatusDanger
import com.example.ui.theme.StatusSafe
import com.example.ui.theme.Turquoise

private data class SurveyOption(
    val key: String,
    val title: String,
    val simpleDesc: String
)

private data class SurveyRecommendation(
    val filterTitle: String,
    val filterBadge: String,
    val filterFlowText: String,
    val filterWhyKidFriendly: String,
    val basketSteps: List<String>,
    val speciesIds: List<String>,
    val feedingMorning: String,
    val feedingEvening: String,
    val feedingExtra: String,
    val bonusTip: String,
    val accentColor: Color
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FishSurveyScreen(
    allSpecies: List<SpeciesEntity>,
    onOpenSpecies: (String) -> Unit,
    onStartWizard: () -> Unit,
    onOpenSimpleGuides: () -> Unit,
    onBack: () -> Unit
) {
    var spaceChoice by remember { mutableStateOf("medium") }
    var experienceChoice by remember { mutableStateOf("beginner") }
    var styleChoice by remember { mutableStateOf("colorful_livebearers") }
    var filterChoice by remember { mutableStateOf("canister") }
    var waterChoice by remember { mutableStateOf("fresh") }
    var showResult by remember { mutableStateOf(false) }

    val answeredCount = listOf(spaceChoice, experienceChoice, styleChoice, filterChoice, waterChoice).count { it.isNotEmpty() }

    val result = remember(spaceChoice, experienceChoice, styleChoice, filterChoice, waterChoice) {
        buildSurveyRecommendation(spaceChoice, experienceChoice, styleChoice, filterChoice, waterChoice)
    }
    val matchedSpecies = remember(result, allSpecies) {
        val byId = allSpecies.associateBy { it.id }
        result.speciesIds.mapNotNull { byId[it] }
    }

    Scaffold(
        containerColor = Color.Transparent,
        topBar = {
            TopAppBar(
                title = { Text("Balık Seçimi & Dış Filtre Anketi") },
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
                    if (showResult) {
                        IconButton(onClick = { showResult = false }) {
                            Icon(Icons.Filled.Refresh, contentDescription = "Anketi düzenle")
                        }
                    }
                }
            )
        }
    ) { innerPad ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPad),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            item {
                AuroraCard(modifier = Modifier.fillMaxWidth()) {
                    Row(
                        modifier = Modifier.padding(14.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .size(44.dp)
                                .clip(RoundedCornerShape(12.dp))
                                .background(OceanBlue.copy(alpha = 0.16f)),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(Icons.Filled.AutoAwesome, contentDescription = null, tint = OceanBlue)
                        }
                        Spacer(Modifier.width(12.dp))
                        Column(Modifier.weight(1f)) {
                            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                Text(
                                    "5 Basit Soru ile Sana Özel Plan",
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                            Text(
                                "Çocukların bile kolayca anlayacağı şekilde en doğru balığı, güçlü dış filtreyi ve sabah–akşam yem menüsünü seçelim.",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            }

            if (!showResult) {
                item {
                    SurveyQuestionBlock(
                        number = "1",
                        question = "Evde akvaryum için ne kadar yerin var?",
                        hint = "Dikdörtgen cam seçmelisin — fanus balıkları mutsuz eder!",
                        options = listOf(
                            SurveyOption("small", "Küçük masaüstü (40–60 L)", "Az yer kaplar, Betta veya küçük Lepistes grubu için ideal."),
                            SurveyOption("medium", "Orta boy (60–100 L)", "Başlangıç için en rahat ve suyu en kolay dengede duran boy!"),
                            SurveyOption("large", "Büyük salon boyu (100–200 L)", "Dış filtreyle cam gibi berrak su ve bol balık keyfi!"),
                            SurveyOption("xlarge", "Çok büyük (200 L+)", "Japon balığı, Melek, Discus veya Ciklet ailesi için süper.")
                        ),
                        selectedKey = spaceChoice,
                        onSelect = { spaceChoice = it }
                    )
                }

                item {
                    SurveyQuestionBlock(
                        number = "2",
                        question = "Daha önce hiç balık baktın mı?",
                        hint = "İlk kez başlıyorsan dayanıklı ve güler yüzlü türler seçeriz.",
                        options = listOf(
                            SurveyOption("beginner", "İlk kez başlıyorum", "Kolay bakılan, dayanıklı ve neşeli balıklar isterim."),
                            SurveyOption("intermediate", "Biraz deneyimim var", "Bitkili tank, sürü balığı veya renkli karides deneyebilirim."),
                            SurveyOption("advanced", "Deneyimliyim", "Özel su değeri isteyen hassas türlere hazırım.")
                        ),
                        selectedKey = experienceChoice,
                        onSelect = { experienceChoice = it }
                    )
                }

                item {
                    SurveyQuestionBlock(
                        number = "3",
                        question = "Nasıl balıklar görmek istersin?",
                        hint = "Hayalindeki akvaryumu tarif et!",
                        options = listOf(
                            SurveyOption("colorful_livebearers", "Rengarenk & yavru verenler", "Lepistes, Plati, Molly — neşeli ve canlı renkler!"),
                            SurveyOption("solo_hero", "Tek başına gösterişli kahraman", "Betta gibi uzun yüzgeçli, sahibini tanıyan özel balık."),
                            SurveyOption("schooling", "Beraber yüzen minik sürü", "Neon Tetra, Rasbora, Zebra Danio — takım halinde yüzerler!"),
                            SurveyOption("bottom_shrimp", "Şirin dip ekibi & karides", "Corydoras, Cüce Vatoz ve kırmızı Kiraz Karidesler."),
                            SurveyOption("big_show", "Büyük ve havalı balıklar", "Japon, Melek, Discus veya Malawi Ciklet.")
                        ),
                        selectedKey = styleChoice,
                        onSelect = { styleChoice = it }
                    )
                }

                item {
                    SurveyQuestionBlock(
                        number = "4",
                        question = "Nasıl bir filtre (temizlik kutusu) istersin?",
                        hint = "Dış filtre, akvaryumun en güçlü ve en sessiz temizlik kahramanıdır!",
                        options = listOf(
                            SurveyOption("canister", "Dış filtre isterim (En Önerilen!)", "Akvaryum dışında durur, içi kocaman sünger ve bakteri evidir."),
                            SurveyOption("recommend", "Sen benim için en iyisini seç", "Tank boyu ve balığa göre dış filtre veya pipo filtre öner."),
                            SurveyOption("gentle", "Küçük ve çok yumuşak akıntı", "Betta, karides veya yavru tankları için pipo/askı filtre.")
                        ),
                        selectedKey = filterChoice,
                        onSelect = { filterChoice = it }
                    )
                }

                item {
                    SurveyQuestionBlock(
                        number = "5",
                        question = "Su sıcaklığı ve türü nasıl olsun?",
                        hint = "Evde çeşme suyunu 24–48 saat kovada dinlendirip kullanırız.",
                        options = listOf(
                            SurveyOption("fresh", "Isıtıcılı tatlı su (En Popüler)", "Lepistes, Tetra, Betta, Vatoz ve canlı bitkiler için."),
                            SurveyOption("cold", "Isıtıcısız serin su", "Japon balığı ve Zebra Danio gibi serin su dostları için."),
                            SurveyOption("salt", "Deniz / Tuzlu su", "Palyaço balığı gibi ileri seviye deniz canlıları için.")
                        ),
                        selectedKey = waterChoice,
                        onSelect = { waterChoice = it }
                    )
                }

                item {
                    Surface(
                        shape = RoundedCornerShape(14.dp),
                        color = StatusDanger.copy(alpha = 0.12f),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(Modifier.padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Filled.Block, contentDescription = null, tint = StatusDanger)
                            Spacer(Modifier.width(8.dp))
                            Text(
                                "Hatırlatma: Hangi seçeneği işaretlersen işaretle, yuvarlak FANUS önerilmez! Her balığın filtreli ve yüzebileceği bir dikdörtgen eve ihtiyacı vardır.",
                                style = MaterialTheme.typography.bodySmall,
                                color = StatusDanger
                            )
                        }
                    }
                }

                item {
                    LinearProgressIndicator(
                        progress = { answeredCount / 5f },
                        modifier = Modifier.fillMaxWidth()
                    )
                    Spacer(Modifier.height(10.dp))
                    AuroraGradientButton(
                        onClick = { showResult = true },
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("survey_show_result_btn")
                    ) {
                        Icon(Icons.Filled.AutoAwesome, contentDescription = null)
                        Spacer(Modifier.width(8.dp))
                        Text("Sonucu ve Dış Filtre Önerimi Göster", fontWeight = FontWeight.Bold)
                    }
                }
            } else {
                // RESULT VIEW
                item {
                    AuroraCard(modifier = Modifier.fillMaxWidth()) {
                        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Icon(Icons.Filled.FilterAlt, contentDescription = null, tint = result.accentColor, modifier = Modifier.size(28.dp))
                                    Spacer(Modifier.width(8.dp))
                                    Text(
                                        result.filterTitle,
                                        style = MaterialTheme.typography.titleMedium,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                                AuroraHeaderPill(text = result.filterBadge)
                            }
                            Surface(
                                shape = RoundedCornerShape(12.dp),
                                color = result.accentColor.copy(alpha = 0.12f),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Text(
                                    result.filterFlowText,
                                    style = MaterialTheme.typography.labelLarge,
                                    color = result.accentColor,
                                    fontWeight = FontWeight.Bold,
                                    modifier = Modifier.padding(10.dp)
                                )
                            }
                            Text(
                                result.filterWhyKidFriendly,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Text(
                                "Temizlik Katmanları (Suyun Geçtiği Sıra):",
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.Bold
                            )
                            result.basketSteps.forEach { step ->
                                Row(verticalAlignment = Alignment.Top) {
                                    Icon(
                                        Icons.Filled.CheckCircle,
                                        contentDescription = null,
                                        tint = StatusSafe,
                                        modifier = Modifier.size(18.dp).padding(top = 2.dp)
                                    )
                                    Spacer(Modifier.width(6.dp))
                                    Text(step, style = MaterialTheme.typography.bodySmall)
                                }
                            }
                        }
                    }
                }

                // Recommended Species List
                item {
                    Text(
                        "Sana En Uygun Balık ve Canlılar",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        "Birine dokunarak detaylı bakım kartını ve su değerlerini görebilirsin.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }

                matchedSpecies.forEach { sp ->
                    item(key = "srv_${sp.id}") {
                        Surface(
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(16.dp),
                            color = MaterialTheme.colorScheme.surfaceContainer,
                            tonalElevation = 1.dp,
                            onClick = { onOpenSpecies(sp.id) }
                        ) {
                            Row(Modifier.padding(14.dp), verticalAlignment = Alignment.CenterVertically) {
                                Box(
                                    modifier = Modifier
                                        .size(44.dp)
                                        .clip(RoundedCornerShape(12.dp))
                                        .background(Turquoise.copy(alpha = 0.16f)),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Icon(Icons.Filled.WaterDrop, contentDescription = null, tint = Turquoise)
                                }
                                Spacer(Modifier.width(12.dp))
                                Column(Modifier.weight(1f)) {
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                                    ) {
                                        Text(sp.nameTr, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                                        DifficultyBadge(sp.difficulty)
                                    }
                                    Text(
                                        "En az ${sp.minTankLiters} L • ${sp.tempIdealMinC.toInt()}–${sp.tempIdealMaxC.toInt()}°C • ${sp.dietType}",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                    Text(
                                        "Yemler: ${sp.recommendedFoods}",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                                Icon(Icons.AutoMirrored.Filled.ArrowForward, contentDescription = "Detay")
                            }
                        }
                    }
                }

                // Sample Varied Feeding Menu (Sabah Proteinli / Akşam Otçul)
                item {
                    Surface(
                        shape = RoundedCornerShape(18.dp),
                        color = StatusCaution.copy(alpha = 0.12f),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(Icons.Filled.Restaurant, contentDescription = null, tint = StatusCaution)
                                Spacer(Modifier.width(8.dp))
                                Text(
                                    "Örnek Çeşitli Yem Menün (Hep Aynı Yem Olmaz!)",
                                    style = MaterialTheme.typography.titleSmall,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                            Text("Sabah (09:00): ${result.feedingMorning}", style = MaterialTheme.typography.bodySmall)
                            Text("Akşam (19:00): ${result.feedingEvening}", style = MaterialTheme.typography.bodySmall)
                            Text("Ekstra / Haftalık: ${result.feedingExtra}", style = MaterialTheme.typography.bodySmall)
                            Text(
                                "Altın Kural: Balığın 2 dakikada bitireceği kadar ver. Dibe düşen yem suyu kirletir!",
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = FontWeight.Bold,
                                color = StatusCaution
                            )
                        }
                    }
                }

                // Kid-friendly Tip
                item {
                    Surface(
                        shape = RoundedCornerShape(16.dp),
                        color = PlantAccent.copy(alpha = 0.12f),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(Modifier.padding(14.dp), verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Filled.Lightbulb, contentDescription = null, tint = PlantAccent)
                            Spacer(Modifier.width(10.dp))
                            Text(result.bonusTip, style = MaterialTheme.typography.bodySmall)
                        }
                    }
                }

                // Next Action Buttons
                item {
                    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        AuroraGradientButton(
                            onClick = onStartWizard,
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("survey_open_wizard_btn")
                        ) {
                            Text("Bu Planla Akvaryum Kurulumuna Başla", fontWeight = FontWeight.Bold)
                            Spacer(Modifier.width(6.dp))
                            Icon(Icons.AutoMirrored.Filled.ArrowForward, contentDescription = null, modifier = Modifier.size(18.dp))
                        }
                        Button(
                            onClick = onOpenSimpleGuides,
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("survey_open_guides_btn")
                        ) {
                            Icon(Icons.Filled.MenuBook, contentDescription = null, modifier = Modifier.size(18.dp))
                            Spacer(Modifier.width(6.dp))
                            Text("Çocuklar İçin Kolay Bakım & Yem Rehberi")
                        }
                        OutlinedButton(
                            onClick = { showResult = false },
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Icon(Icons.Filled.Refresh, contentDescription = null, modifier = Modifier.size(18.dp))
                            Spacer(Modifier.width(6.dp))
                            Text("Anket Cevaplarımı Değiştir")
                        }
                    }
                }
            }

            item { Spacer(Modifier.height(16.dp)) }
        }
    }
}

@Composable
private fun SurveyQuestionBlock(
    number: String,
    question: String,
    hint: String,
    options: List<SurveyOption>,
    selectedKey: String,
    onSelect: (String) -> Unit
) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(18.dp),
        color = MaterialTheme.colorScheme.surfaceContainer,
        tonalElevation = 1.dp
    ) {
        Column(Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier
                        .size(28.dp)
                        .clip(RoundedCornerShape(8.dp))
                        .background(OceanBlue),
                    contentAlignment = Alignment.Center
                ) {
                    Text(number, style = MaterialTheme.typography.labelLarge, color = Color.White, fontWeight = FontWeight.Bold)
                }
                Spacer(Modifier.width(8.dp))
                Text(question, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
            }
            Text(hint, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                options.forEach { opt ->
                    val picked = selectedKey == opt.key
                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp),
                        color = if (picked) MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.surfaceContainerHigh,
                        onClick = { onSelect(opt.key) }
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(Modifier.weight(1f)) {
                                Text(
                                    opt.title,
                                    style = MaterialTheme.typography.bodyMedium,
                                    fontWeight = if (picked) FontWeight.Bold else FontWeight.Medium
                                )
                                Text(
                                    opt.simpleDesc,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                            AnimatedVisibility(visible = picked) {
                                Icon(Icons.Filled.CheckCircle, contentDescription = "Seçildi", tint = StatusSafe)
                            }
                        }
                    }
                }
            }
        }
    }
}

private fun buildSurveyRecommendation(
    space: String,
    experience: String,
    style: String,
    filterPref: String,
    water: String
): SurveyRecommendation {
    val litersHint = when (space) {
        "small" -> 50
        "medium" -> 80
        "large" -> 150
        else -> 250
    }
    val targetFlow = litersHint * if (water == "salt") 10 else 5

    val useGentleFilter = (filterPref == "gentle") ||
        (space == "small" && (style == "solo_hero" || style == "bottom_shrimp") && filterPref != "canister")

    val (filterTitle, filterBadge, filterFlow, filterWhy, baskets, accent) = if (water == "salt") {
        SixTuple(
            "Dış Filtre / Sump + Protein Skimmer",
            "TUZLU SU",
            "Önerilen akış: saatte ~$targetFlow L/saat (hacmin 10 katı)",
            "Deniz suyunda atıklar daha hızlı zarar verir. Bu yüzden güçlü bir dış sistem (veya alt sump) ile canlı kaya ve protein skimmer suyu her zaman tertemiz tutar.",
            listOf(
                "1. Canlı kaya: Denizdeki iyi bakterilerin yaşadığı doğal evdir.",
                "2. Protein Skimmer: Suyun içindeki köpüklü kirleri dışarı atar.",
                "3. Dış filtre/elyaf: Kalan tozları tutar, suyu kristal gibi yapar."
            ),
            Turquoise
        )
    } else if (useGentleFilter) {
        SixTuple(
            "Pipo (Sünger) Filtre (+ İsteğe Bağlı Küçük Askı Filtre)",
            "YAVRU GÜVENLİ",
            "Yumuşak akıntı — Betta, karides ve yavruları yormaz!",
            "Uzun yüzgeçli Betta ve minik karides yavruları güçlü akıntıda zorlanır. Sünger filtre onları içine çekmez ve iyi bakterilere kocaman bir yuva olur.",
            listOf(
                "1. İnce gözenekli sünger: Hem kirleri tutar hem iyi bakterilerin evidir.",
                "2. Hava motoru kabarcıkları: Suya bol oksijen verir.",
                "3. İstersen küçük bir dış filtre kullanıp emiş borusuna sünger kılıf takabilirsin!"
            ),
            PlantAccent
        )
    } else {
        SixTuple(
            "Dış Filtre (Canister) — En Güçlü Öneri!",
            "DIŞ FİLTRE",
            "Önerilen güç: saatte ~$targetFlow L/saat (akvaryum hacminin ~5 katı)",
            "Dış filtreyi akvaryumun altında duran sessiz bir süper temizlik kutusu gibi düşün! İçeride yer kaplamaz, çok uzun süre temizlik gerekmez ve en fazla iyi bakteri burada yaşar.",
            listOf(
                "1. Alt sepet (Kalın sünger): Büyük kir ve yaprak parçalarını yakalar.",
                "2. Orta sepet (Seramik / biyolojik taşlar): İyi bakterilerin oturduğu asıl temizlik şehri!",
                "3. Üst sepet (İnce elyaf): Suyu cam gibi berrak yapan son süzgeç."
            ),
            OceanBlue
        )
    }

    val speciesIds = when {
        water == "salt" -> if (experience == "beginner") {
            listOf("clown_ocellaris", "firefish", "royal_gramma", "banggai_cardinal")
        } else {
            listOf("clown_ocellaris", "yellow_tang", "royal_gramma", "coral_beauty")
        }
        water == "cold" -> when (space) {
            "small" -> listOf("zebra_danio", "paradise_fish")
            else -> listOf("goldfish", "zebra_danio", "paradise_fish")
        }
        style == "solo_hero" -> listOf("betta", "nerite_snail", "amano_shrimp")
        style == "schooling" -> if (space == "small") {
            listOf("ember_tetra", "rasbora_harlequin", "corydoras")
        } else {
            listOf("neon_tetra", "cardinal_tetra", "rasbora_harlequin", "corydoras")
        }
        style == "bottom_shrimp" -> listOf("corydoras", "neocaridina", "amano_shrimp", "ancistrus", "otocinclus")
        style == "big_show" -> when {
            space == "small" -> listOf("dwarf_gourami", "guppy", "platy")
            experience == "advanced" && space == "xlarge" -> listOf("discus", "angelfish", "rummynose_tetra", "corydoras")
            experience == "beginner" -> listOf("angelfish", "molly", "swordtail", "ancistrus")
            else -> listOf("malawi_mbuna", "angelfish", "pearl_gourami", "ancistrus")
        }
        else -> if (space == "small") {
            listOf("guppy", "endler", "neocaridina")
        } else {
            listOf("guppy", "platy", "molly", "corydoras", "ancistrus")
        }
    }

    val (morning, evening, extra, tip) = when {
        water == "salt" -> QuadFeed(
            "Proteinli deniz granülü veya ince dondurulmuş mysis/artemia",
            "Spirulina / alg içeren bitkisel deniz yemi (otçullar için)",
            "Haftada 2 gün vitaminli canlı/dondurulmuş yem",
            "İpucu: Deniz akvaryumunda buharlaşan suyun yerine tuzlu değil, SADECE saf (RO/DI) tatlı su eklenir!"
        )
        water == "cold" -> QuadFeed(
            "Suda hemen batan proteinli soğuk su peleti (hava yutmamaları için!)",
            "Bitkisel/otçul yem veya kabuğu soyulmuş haşlanmış bezelye",
            "Haftada 1 gün açlık günü (sindirim tatili) ve bol oksijen",
            "İpucu: Japon balıkları suyu çok kirletir; onlar için en iyi dost güçlü bir dış filtredir!"
        )
        style == "solo_hero" -> QuadFeed(
            "Proteinli Betta granülü (2–3 minik tane yeterli!)",
            "Dondurulmuş su piresi / artemia (2–3 minik parça) veya akşam hafif proteinli pul",
            "Haftada 1 gün açlık günü — Betta'nın karnı küçük bir göz büyüklüğündedir!",
            "İpucu: Betta suyu sakin sever; dış filtre kullanırsan çıkış suyunu cama doğru yumuşak çevir."
        )
        style == "bottom_shrimp" -> QuadFeed(
            "Batan proteinli dip tableti (Corydoras ve karidesler için)",
            "Işıklar kapanırken alg gofreti veya ince haşlanmış kabak dilimi",
            "Haftada 1 gün haşlanmış ıspanak / bezelye, doğal yapraklar",
            "İpucu: Karides ve vatozlar için bakırlı ilaç ASLA kullanma! Dış filtre girişine sünger kılıf tak."
        )
        else -> QuadFeed(
            "Proteinli ince pul yem veya mikro artemia (büyüme ve parlak renk için!)",
            "Otçul (Spirulina / bitkisel) pul yem veya haşlanmış ezilmiş bezelye (karın sağlığı için!)",
            "Haftada 2–3 gün ekstra canlı/dondurulmuş yem + haftada 1 gün açlık günü",
            "İpucu: Lepistes ve canlı doğuranlar için her zaman 1 erkek + 2–3 dişi oranı kur. Yavrular için canlı moss bitkisi ekle!"
        )
    }

    return SurveyRecommendation(
        filterTitle = filterTitle,
        filterBadge = filterBadge,
        filterFlowText = filterFlow,
        filterWhyKidFriendly = filterWhy,
        basketSteps = baskets,
        speciesIds = speciesIds,
        feedingMorning = morning,
        feedingEvening = evening,
        feedingExtra = extra,
        bonusTip = tip,
        accentColor = accent
    )
}

private data class SixTuple<A, B, C, D, E, F>(val a: A, val b: B, val c: C, val d: D, val e: E, val f: F)
private data class QuadFeed(val morning: String, val evening: String, val extra: String, val tip: String)
