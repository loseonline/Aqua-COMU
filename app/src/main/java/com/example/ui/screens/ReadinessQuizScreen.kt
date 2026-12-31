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
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Error
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.ui.graphics.Color
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.foundation.layout.Box
import androidx.compose.ui.unit.dp
import com.example.ui.components.AquaBubbleCelebration
import com.example.ui.components.AquaGaugeMeter
import com.example.ui.components.AuroraCard
import com.example.ui.components.AuroraGradientButton
import com.example.ui.theme.StatusCaution
import com.example.ui.theme.StatusDanger
import com.example.ui.theme.StatusSafe

private data class QuizQuestion(
    val id: Int,
    val question: String,
    val options: List<String>,
    val correctIndex: Int,
    val wrongAdvice: String
)

private val readinessQuestions = listOf(
    QuizQuestion(
        1, "Yeni başlayan biri balık almadan önce hangisini yapmalıdır?",
        listOf("Önce fanus ve balığı aynı gün almak", "Önce akvaryumu, filtreyi, ısıtıcıyı kurup azot döngüsünü tamamlamak; balığı EN SON almak", "Doğrudan musluk suyu doldurup balığı hemen koymak"),
        1, "Altın kural: Balık her zaman en son alınır. Önce ekipman ve azot döngüsü kurulmalıdır."
    ),
    QuizQuestion(
        2, "Yuvarlak cam fanusta Japon balığı veya Betta beslemek doğru mudur?",
        listOf("Evet, küçük balıklar için idealdir", "Hayır, fanus yetersiz oksijen, filtre eksikliği ve organ stresinden dolayı YASAKTIR", "Sadece renkli taş eklenirse uygundur"),
        1, "Fanusta balık beslemek hayvan refahına aykırıdır; mutlaka filtreli dikdörtgen akvaryum kullanın."
    ),
    QuizQuestion(
        3, "Evde çeşme suyu nasıl hazırlanmalıdır?",
        listOf("Doğrudan buz gibi musluk suyunu dökmek", "Deterjansız kovada 24-48 saat dinlendirmek veya su düzenleyici kullanıp sıcaklığı eşitlemek", "Suyu kaynatıp sıcak dökmek"),
        1, "Klor ve kloramin balıkları zehirler; mutlaka dinlendirme/su düzenleyici ve ısı eşitlemesi yapın."
    ),
    QuizQuestion(
        4, "Doğru haftalık su değişimi nasıl yapılır?",
        listOf("Akvaryumun %100 suyunu boşaltıp yıkamak", "Haftada 1 kez %20-30 dip çekimi yaparak eş ısılı yeni su eklemek", "Su berraksa hiç değiştirmemek"),
        1, "%100 su değişimi yararlı dengeyi çökertir; her hafta %20-30 kısmi değişim yapın."
    ),
    QuizQuestion(
        5, "Filtre süngeri ve biyolojik medya neyle yıkanmalıdır?",
        listOf("Sabun ve sıcak musluk suyuyla", "Akvaryumdan çekilen eski tank suyunda hafifçe sıkılarak", "Çamaşır suyuyla"),
        1, "Musluk suyundaki klor yararlı bakterileri öldürür; filtre medyasını sadece eski akvaryum suyunda temizleyin."
    ),
    QuizQuestion(
        6, "Bakteri kültürü eklerken hangisi doğrudur?",
        listOf("Klorsuz suya ve doğrudan filtre süngeri/medyası üzerine ekleyip filtreyi 7/24 açık tutmak", "Ekledikten sonra filtreyi gece kapatmak", "Klorlu çeşme suyunun üstüne dökmek"),
        0, "Bakteri kültürü klorsuz ortamda filtre medyasına yerleşir ve oksijen için 7/24 akış gerekir."
    ),
    QuizQuestion(
        7, "Doğru yemleme miktarı nedir?",
        listOf("Günde 5 kez dibe birikecek kadar", "Günde 1-2 kez, balıkların 2 dakikada tamamen bitireceği kadar", "Haftada bir avuç dolusu"),
        1, "Aşırı yemleme suyu hızla kirletir ve amonyak/nitrit patlamasına yol açar."
    ),
    QuizQuestion(
        8, "Balıklarda beyaz benek veya hastalık görüldüğünde ilk adım nedir?",
        listOf("Rastgele yüksek doz antibiyotik ve bakır dökmek", "Önce su değerlerini test etmek, oksijeni artırmak ve karantinayı değerlendirmek", "Balıkları başka bir fanusa almak"),
        1, "Hastalıkların çoğu su kalitesi stresinden kaynaklanır; önce suyu test edin ve rastgele ilaç kullanmayın."
    )
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ReadinessQuizScreen(
    lastScore: Int,
    lastRiskLabel: String,
    onSaveResult: (Int, Int, String) -> Unit,
    onBack: () -> Unit
) {
    val answers = remember { mutableStateMapOf<Int, Int>() }
    var submitted by remember { mutableStateOf(false) }

    val score = readinessQuestions.count { answers[it.id] == it.correctIndex }
    val wrongItems = readinessQuestions.filter { answers[it.id] != it.correctIndex }
    val allAnswered = answers.size == readinessQuestions.size

    val (riskTitle, riskMsg, riskColor, riskIcon) = when {
        score >= 7 -> Quad(
            "DÜŞÜK RİSK — Tebrikler! Balıklarınız Sağlıklı Yaşayacak",
            "Teşekkürler! Temel akvaryum etiğini, doğru su değişimini, bakteri kültürünü ve fanus yasağını doğru biliyorsunuz.",
            StatusSafe, Icons.Filled.CheckCircle
        )
        score >= 5 -> Quad(
            "ORTA RİSK — Dikkat, Bazı Hatalarınız Var",
            "Bazı önemli bakım adımlarını gözden kaçırdınız. Aşağıdaki düzeltmeleri okuyup tekrar test çözerseniz balıklarınız çok daha uzun ve sağlıklı yaşar.",
            StatusCaution, Icons.Filled.Warning
        )
        else -> Quad(
            "YÜKSEK RİSK! Bu Hatalarla Balıklarınız Fazla Yaşamaz",
            "Şu anki bilgilerle kurulum yaparsanız amonyak zehirlenmesi, stres ve erken kayıp riski çok yüksek! Lütfen Basit Bakım Rehberini okuyup tekrar deneyin.",
            StatusDanger, Icons.Filled.Error
        )
    }

    Scaffold(
        containerColor = Color.Transparent,
        topBar = {
            TopAppBar(
                title = { Text("Zorunlu Bakım Testi & Risk Raporu") },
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
        Box(modifier = Modifier.fillMaxSize().padding(innerPad)) {
            AquaBubbleCelebration(
                active = submitted && score >= 7,
                modifier = Modifier.fillMaxSize()
            )
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
            if (lastScore >= 0 && !submitted) {
                item {
                    Surface(
                        shape = RoundedCornerShape(14.dp),
                        color = MaterialTheme.colorScheme.secondaryContainer,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            "Önceki Test Sonucunuz: $lastScore/${readinessQuestions.size} ($lastRiskLabel)",
                            style = MaterialTheme.typography.bodySmall,
                            fontWeight = FontWeight.SemiBold,
                            modifier = Modifier.padding(12.dp)
                        )
                    }
                }
            }

            if (submitted) {
                item {
                    AuroraCard(modifier = Modifier.fillMaxWidth()) {
                        Column(
                            Modifier.padding(18.dp),
                            verticalArrangement = Arrangement.spacedBy(10.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            AquaGaugeMeter(
                                fraction = score.toFloat() / readinessQuestions.size.toFloat(),
                                valueLabel = "$score/${readinessQuestions.size}",
                                captionLabel = when {
                                    score >= 7 -> "Düşük Risk"
                                    score >= 5 -> "Orta Risk"
                                    else -> "Yüksek Risk"
                                },
                                size = 160.dp
                            )
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(riskIcon, contentDescription = null, tint = riskColor, modifier = Modifier.size(26.dp))
                                Spacer(Modifier.width(8.dp))
                                Text(riskTitle, style = MaterialTheme.typography.titleMedium, color = riskColor, fontWeight = FontWeight.Bold)
                            }
                            Text(riskMsg, style = MaterialTheme.typography.bodyMedium)
                            if (wrongItems.isNotEmpty()) {
                                Spacer(Modifier.height(4.dp))
                                Text("Düzeltmeniz Gereken Noktalar:", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                                wrongItems.forEach { w ->
                                    Text("• ${w.wrongAdvice}", style = MaterialTheme.typography.bodySmall, color = riskColor)
                                }
                            }
                            Spacer(Modifier.height(8.dp))
                            OutlinedButton(
                                onClick = {
                                    answers.clear()
                                    submitted = false
                                },
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Icon(Icons.Filled.Refresh, contentDescription = null)
                                Spacer(Modifier.width(6.dp))
                                Text("Testi Tekrar Çöz")
                            }
                        }
                    }
                }
            } else {
                itemsIndexed(readinessQuestions, key = { _, q -> "q_${q.id}" }) { idx, q ->
                    Surface(
                        shape = RoundedCornerShape(16.dp),
                        color = MaterialTheme.colorScheme.surfaceContainer,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                            Text("${idx + 1}. ${q.question}", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                            q.options.forEachIndexed { oIdx, opt ->
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    RadioButton(
                                        selected = answers[q.id] == oIdx,
                                        onClick = { answers[q.id] = oIdx }
                                    )
                                    Text(opt, style = MaterialTheme.typography.bodySmall, modifier = Modifier.weight(1f))
                                }
                            }
                        }
                    }
                }
                item {
                    AuroraGradientButton(
                        onClick = {
                            if (allAnswered) {
                                val shortRisk = when {
                                    score >= 7 -> "Düşük Risk - Sağlıklı"
                                    score >= 5 -> "Orta Risk"
                                    else -> "Yüksek Risk"
                                }
                                onSaveResult(score, readinessQuestions.size, shortRisk)
                                submitted = true
                            }
                        },
                        modifier = Modifier.fillMaxWidth().testTag("submit_quiz_btn")
                    ) {
                        Text(
                            if (allAnswered) "Risk Raporunu Oluştur" else "Tüm Soruları Yanıtlayın (${answers.size}/${readinessQuestions.size})",
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
            item { Spacer(Modifier.height(16.dp)) }
            }
        }
    }
}

private data class Quad<A, B, C, D>(val first: A, val second: B, val third: C, val fourth: D)
