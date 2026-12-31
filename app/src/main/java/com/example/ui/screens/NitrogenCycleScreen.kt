package com.example.ui.screens

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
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
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.ui.components.AuroraCard
import com.example.ui.theme.FoamWhite
import com.example.ui.theme.LocalIsDarkTheme
import com.example.ui.theme.LocalReduceAnimations
import com.example.ui.theme.OceanBlue
import com.example.ui.theme.PlantAccent
import com.example.ui.theme.StatusCaution
import com.example.ui.theme.StatusDanger
import com.example.ui.theme.StatusSafe
import com.example.ui.theme.Turquoise
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

private data class CycleStageInfo(
    val shortTitle: String,
    val formula: String,
    val badge: String,
    val color: Color,
    val bacteria: String,
    val detail: String,
    val action: String
)

private val cycleStages = listOf(
    CycleStageInfo(
        "Atık", "Yem/Dışkı", "Başlangıç", Color(0xFFD0A056),
        "Ayrıştırıcı bakteriler",
        "Balık dışkısı, yenmeyen yem ve çürüyen bitki yaprakları akvaryumda parçalanarak amonyak üretir.",
        "Yemlemeyi abartmayın (2 dk kuralı) ve dip çekimini haftalık düzenli yapın."
    ),
    CycleStageInfo(
        "Amonyak", "NH3 / NH4+", "Çok Toksik", StatusDanger,
        "Nitrosomonas spp.",
        "Özellikle yüksek pH ve yüksek sıcaklıkta amonyak solungaçları yakar ve balıkları hızla zehirler.",
        "Hedef: 0 ppm! NH3 > 0 ise acil %30–50 klorsuz ve eş ısılı su değişimi yapın."
    ),
    CycleStageInfo(
        "Nitrit", "NO2−", "Toksik", StatusCaution,
        "Nitrospira / Nitrobacter",
        "Amonyaktan dönüşen nitrit, balık kanının oksijen taşımasını engeller (kahverengi kan hastalığı).",
        "Hedef: 0 ppm! Filtreyi 7/24 açık tutun ve canlı eklemeyi bekletin."
    ),
    CycleStageInfo(
        "Nitrat", "NO3−", "Düşük Risk", PlantAccent,
        "Bitkiler & Su Değişimi",
        "Döngünün son ürünüdür. Bitkiler besin olarak kullanır; fazlası haftalık %20–30 su değişimiyle atılır.",
        "Hedef: tatlı suda < 20–40 ppm, hassas karides/resif tanklarında çok daha düşük."
    )
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NitrogenCycleScreen(onBack: () -> Unit) {
    val reduce = LocalReduceAnimations.current
    val isDark = LocalIsDarkTheme.current
    var selectedStage by remember { mutableIntStateOf(1) }

    val progress = if (reduce) {
        0.35f
    } else {
        val transition = rememberInfiniteTransition(label = "cycle")
        val p by transition.animateFloat(
            initialValue = 0f,
            targetValue = 1f,
            animationSpec = infiniteRepeatable(tween(5200, easing = LinearEasing), RepeatMode.Restart),
            label = "flow"
        )
        p
    }

    var nh3Text by remember { mutableStateOf("0.25") }
    var no2Text by remember { mutableStateOf("0.50") }
    var no3Text by remember { mutableStateOf("10") }

    val nh3 = nh3Text.replace(",", ".").toDoubleOrNull() ?: 0.0
    val no2 = no2Text.replace(",", ".").toDoubleOrNull() ?: 0.0
    val no3 = no3Text.replace(",", ".").toDoubleOrNull() ?: 0.0

    val readyStatus = when {
        nh3 <= 0.0 && no2 <= 0.0 && no3 > 0.0 -> Triple("DÖNGÜ TAMAMLANDI", "NH3=0 ve NO2=0; nitrat oluşumu biyolojik filtrasyonu doğruluyor.", StatusSafe)
        nh3 <= 0.0 && no2 <= 0.0 && no3 == 0.0 -> Triple("DOĞRULAMA GEREKLİ", "NH3 ve NO2 sıfır ama henüz NO3 yok; döngünün başladığından emin olun.", StatusCaution)
        else -> Triple("CANLI EKLEMEYİN!", "Amonyak veya nitrit yüksek — balık/karides için ölümcül toksik seviye.", StatusDanger)
    }

    val activeInfo = cycleStages[selectedStage]

    Scaffold(
        containerColor = Color.Transparent,
        topBar = {
            TopAppBar(
                title = { Text("Azot Döngüsü Eğitimi") },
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
                }
            )
        }
    ) { innerPad ->
        LazyColumn(
            modifier = Modifier.fillMaxSize().padding(innerPad),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Interactive animated orbital Nitrogen Cycle diagram
            item {
                AuroraCard(modifier = Modifier.fillMaxWidth()) {
                    Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Text(
                            "Hareketli Azot Döngüsü Şeması",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.ExtraBold
                        )
                        Text(
                            "Her halkaya veya aşağıdaki aşama düğmelerine dokunarak bakterilerin görevini inceleyin.",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )

                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(220.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Canvas(
                                modifier = Modifier
                                    .size(210.dp)
                                    .clickable { selectedStage = (selectedStage + 1) % cycleStages.size }
                            ) {
                                val cx = size.width / 2f
                                val cy = size.height / 2f
                                val radius = size.minDimension * 0.36f

                                // Glowing outer ring track
                                drawCircle(
                                    brush = Brush.sweepGradient(
                                        colors = listOf(
                                            Color(0xFFD0A056).copy(alpha = 0.45f),
                                            StatusDanger.copy(alpha = 0.45f),
                                            StatusCaution.copy(alpha = 0.45f),
                                            PlantAccent.copy(alpha = 0.45f),
                                            Color(0xFFD0A056).copy(alpha = 0.45f)
                                        )
                                    ),
                                    radius = radius,
                                    center = Offset(cx, cy),
                                    style = Stroke(width = 10.dp.toPx(), cap = StrokeCap.Round)
                                )

                                // Flowing glowing water-droplet beads orbiting the cycle
                                val beadCount = 4
                                for (i in 0 until beadCount) {
                                    val ang = (progress * 2f * PI + i * (PI / 2.0)).toFloat()
                                    val bx = cx + cos(ang) * radius
                                    val by = cy + sin(ang) * radius
                                    drawCircle(
                                        color = Turquoise.copy(alpha = 0.36f),
                                        radius = 10.dp.toPx(),
                                        center = Offset(bx, by)
                                    )
                                    drawCircle(
                                        color = FoamWhite,
                                        radius = 4.5.dp.toPx(),
                                        center = Offset(bx, by)
                                    )
                                }

                                // 4 Cardinal Stage Nodes: Top (Atık), Right (NH3), Bottom (NO2), Left (NO3)
                                val angles = listOf(-90.0, 0.0, 90.0, 180.0)
                                cycleStages.forEachIndexed { idx, stage ->
                                    val rad = Math.toRadians(angles[idx])
                                    val nx = cx + cos(rad).toFloat() * radius
                                    val ny = cy + sin(rad).toFloat() * radius
                                    val isSelected = idx == selectedStage
                                    val nodeR = if (isSelected) 24.dp.toPx() else 18.dp.toPx()

                                    if (isSelected) {
                                        drawCircle(
                                            color = stage.color.copy(alpha = 0.32f),
                                            radius = nodeR + 7.dp.toPx(),
                                            center = Offset(nx, ny)
                                        )
                                    }
                                    drawCircle(
                                        color = stage.color,
                                        radius = nodeR,
                                        center = Offset(nx, ny)
                                    )
                                    drawCircle(
                                        color = if (isDark) Color(0xFF061A33) else Color.White,
                                        radius = nodeR * 0.42f,
                                        center = Offset(nx, ny)
                                    )
                                }
                            }

                            // Center label showing active formula
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                Text(
                                    activeInfo.formula,
                                    style = MaterialTheme.typography.titleMedium,
                                    color = activeInfo.color,
                                    fontWeight = FontWeight.ExtraBold
                                )
                                Text(
                                    activeInfo.badge,
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }

                        // Tappable stage selector chips
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            cycleStages.forEachIndexed { idx, stage ->
                                val selected = idx == selectedStage
                                FilterChip(
                                    selected = selected,
                                    onClick = { selectedStage = idx },
                                    label = {
                                        Text(
                                            stage.shortTitle,
                                            style = MaterialTheme.typography.labelSmall,
                                            maxLines = 1
                                        )
                                    },
                                    colors = FilterChipDefaults.filterChipColors(
                                        selectedContainerColor = stage.color.copy(alpha = 0.25f),
                                        selectedLabelColor = if (isDark) FoamWhite else stage.color
                                    ),
                                    modifier = Modifier
                                        .weight(1f)
                                        .testTag("cycle_stage_$idx")
                                )
                            }
                        }

                        // Animated stage detail card
                        AnimatedContent(targetState = activeInfo, label = "stageDetail") { info ->
                            Surface(
                                shape = RoundedCornerShape(14.dp),
                                color = info.color.copy(alpha = 0.12f),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .border(0.8.dp, info.color.copy(alpha = 0.40f), RoundedCornerShape(14.dp))
                            ) {
                                Column(Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                    Text(
                                        "${info.shortTitle} (${info.formula}) • ${info.badge}",
                                        style = MaterialTheme.typography.titleSmall,
                                        color = info.color,
                                        fontWeight = FontWeight.Bold
                                    )
                                    Text(
                                        "Görevli canlılar: ${info.bacteria}",
                                        style = MaterialTheme.typography.labelSmall,
                                        fontWeight = FontWeight.SemiBold,
                                        color = OceanBlue
                                    )
                                    Text(info.detail, style = MaterialTheme.typography.bodySmall)
                                    Text(
                                        "Ne yapmalı? ${info.action}",
                                        style = MaterialTheme.typography.bodySmall,
                                        fontWeight = FontWeight.SemiBold
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // Live Readiness Checker
            item {
                Surface(
                    shape = RoundedCornerShape(18.dp),
                    color = readyStatus.third.copy(alpha = 0.14f),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text("Test Kitiyle Hazırlık Kontrolü", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            OutlinedTextField(nh3Text, { nh3Text = it }, label = { Text("NH3 ppm") }, keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal), modifier = Modifier.weight(1f), singleLine = true)
                            OutlinedTextField(no2Text, { no2Text = it }, label = { Text("NO2 ppm") }, keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal), modifier = Modifier.weight(1f), singleLine = true)
                            OutlinedTextField(no3Text, { no3Text = it }, label = { Text("NO3 ppm") }, keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal), modifier = Modifier.weight(1f), singleLine = true)
                        }
                        Text(readyStatus.first, style = MaterialTheme.typography.titleSmall, color = readyStatus.third, fontWeight = FontWeight.Bold)
                        Text(readyStatus.second, style = MaterialTheme.typography.bodySmall)
                    }
                }
            }

            val lessons = listOf(
                "Yararlı bakteriler ne yapar?" to "Nitrosomonas amonyağı (NH3) nitrite (NO2), Nitrospira/Nitrobacter ise nitriti daha az zararlı nitrata (NO3) dönüştürür.",
                "Biyolojik filtre nedir ve bakteriler nerede yaşar?" to "Sünger, seramik halka, matriks/lav taşı gibi yüksek yüzey alanlı filtre medyalarında koloni kurarlar. Suda serbest yüzmezler.",
                "Filtre neden 7/24 sürekli çalışmalı?" to "Akış durduğunda oksijen tükenir ve yararlı bakteriler birkaç saat içinde ölmeye başlar.",
                "Balıksız döngü (fishless cycle) nasıl başlatılır?" to "Saf amonyak veya azar azar yem çürütme yöntemiyle bakteri kaynağı beslenir; balıklar zehirli evreye maruz kalmaz.",
                "Filtre medyası neden musluk suyunda yıkanmamalı?" to "Musluk suyundaki klor ve kloramin bakteri kolonilerini anında öldürür. Her zaman akvaryumdan çekilen suda hafifçe çalkalayın.",
                "Döngü bozulursa ne yapılmalı?" to "Yemlemeyi azaltın, acil %30-50 klorsuz/eş ısılı su değişimi yapın, oksijeni artırın ve canlı eklemeyi durdurun."
            )
            lessons.forEach { (title, body) ->
                item {
                    Surface(shape = RoundedCornerShape(14.dp), color = MaterialTheme.colorScheme.surfaceContainer, modifier = Modifier.fillMaxWidth()) {
                        Column(Modifier.padding(14.dp)) {
                            Text(title, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                            Spacer(Modifier.height(4.dp))
                            Text(body, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                    }
                }
            }
            item { Spacer(Modifier.height(24.dp)) }
        }
    }
}
