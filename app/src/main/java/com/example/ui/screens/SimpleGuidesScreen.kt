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
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Bedtime
import androidx.compose.material.icons.filled.Block
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.ChildFriendly
import androidx.compose.material.icons.filled.CleaningServices
import androidx.compose.material.icons.filled.FilterAlt
import androidx.compose.material.icons.filled.Healing
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.filled.Quiz
import androidx.compose.material.icons.filled.Restaurant
import androidx.compose.material.icons.filled.Science
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.WaterDrop
import androidx.compose.material.icons.filled.WbSunny
import androidx.compose.material3.Checkbox
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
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
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.ui.components.AuroraCard
import com.example.ui.components.AuroraGradientButton
import com.example.ui.components.AuroraHeaderPill
import com.example.ui.theme.OceanBlue
import com.example.ui.theme.PlantAccent
import com.example.ui.theme.StatusCaution
import com.example.ui.theme.StatusDanger
import com.example.ui.theme.StatusSafe
import com.example.ui.theme.Turquoise

private data class DailyFeedingMenu(
    val id: String,
    val label: String,
    val tagline: String,
    val morningTitle: String,
    val morningFood: String,
    val morningWhy: String,
    val eveningTitle: String,
    val eveningFood: String,
    val eveningWhy: String,
    val treatAndFastDay: String,
    val amountRule: String
)

private val fishFeedingMenus = listOf(
    DailyFeedingMenu(
        id = "lepistes",
        label = "Lepistes",
        tagline = "Sabah Proteinli • Akşam Otçul (En Sağlıklı Düzen)",
        morningTitle = "Sabah (09:00) — Güç & Renk Öğünü (Proteinli)",
        morningFood = "Kaliteli proteinli ince pul yem, mikro granül veya çok az artemia.",
        morningWhy = "Sabah enerjik yüzerler; protein kuyruk renklerini parlatır ve yavruların sağlıklı büyümesini sağlar.",
        eveningTitle = "Akşam (19:00) — Karın Dostu Öğün (Otçul / Bitkisel)",
        eveningFood = "Spirulina / alg içeren bitkisel pul yem veya kabuğu soyulmuş ezilmiş haşlanmış bezelye.",
        eveningWhy = "Midesini yormaz, kabız olmasını önler ve gece rahat uyumasını sağlar!",
        treatAndFastDay = "Haftada 2–3 gün ekstra: Dondurulmuş su piresi / artemia. Haftada 1 gün (ör. Pazar): Mide tatili (açlık günü).",
        amountRule = "Gözü kadar / 2 Dakika Kuralı: Hepsinin 2 dakikada tamamen bitireceği kadar küçük bir tutam!"
    ),
    DailyFeedingMenu(
        id = "betta",
        label = "Betta",
        tagline = "Etçil Kahraman • Az ama Kaliteli Protein",
        morningTitle = "Sabah (09:00) — Protein Öğünü",
        morningFood = "Betta için özel yüzen mikro granül (2–3 minik tane).",
        morningWhy = "Betta avcı/etçil bir balıktır; karbonhidratlı ucuz yemler yerine protein sever.",
        eveningTitle = "Akşam (19:00) — Hafif Canlı/Dondurulmuş",
        eveningFood = "2–3 parça dondurulmuş/kuru artemia veya kan kurdu (haftada 2–3 kez; diğer günler 2 tane granül).",
        eveningWhy = "Doğadaki gibi avlanıyormuş gibi mutlu olur ve yüzgeçleri canlı kalır.",
        treatAndFastDay = "Haftada 1 gün mutlaka açlık günü bırak! (Betta'nın midesi küçüktür, hemen şişebilir.)",
        amountRule = "Betta'nın midesi kendi gözü kadardır — günde toplam 4–6 minik tane yeter!"
    ),
    DailyFeedingMenu(
        id = "tetra",
        label = "Neon Tetra & Rasbora",
        tagline = "Sürü Balıkları • Minik Ağız, İnce Yem",
        morningTitle = "Sabah (09:00) — Renk & Protein",
        morningFood = "Çok ince kırılmış proteinli pul yem veya mikro granül (yavaşça batan).",
        morningWhy = "Orta suda yüzdükleri için yüzeyde kalan kocaman yemlere yetişemezler.",
        eveningTitle = "Akşam (19:00) — Bitkisel & Hafif Öğün",
        eveningFood = "İnce ufalanmış spirulina / otçul pul yem.",
        eveningWhy = "Çeşitli beslenme sürü balıklarını hastalıktan korur ve mavi-kırmızı çizgilerini parlatır!",
        treatAndFastDay = "Haftada 2 kez: İnce su piresi / mikro artemia. Haftada 1 gün açlık günü.",
        amountRule = "Sürünün tamamının 2 dakikada bitireceği kadar; dipten yem birikmesin!"
    ),
    DailyFeedingMenu(
        id = "goldfish",
        label = "Japon Balığı",
        tagline = "Batan Yem + Bol Sebze (Hava Yutmasın)",
        morningTitle = "Sabah (09:00) — Batan Pelet (Protein Dengeli)",
        morningFood = "Suda hemen batan kaliteli Japon balığı peleti (su yüzeyinden hava yutmaması için!).",
        morningWhy = "Yüzeyde yüzen yemler hava kesesi sorununa ve ters yüzmeye sebep olabilir.",
        eveningTitle = "Akşam (19:00) — Sebze & Otçul Öğün",
        eveningFood = "Spirulina içeren bitkisel yem veya haşlanmış, kabuğu soyulmuş bezelye.",
        eveningWhy = "Japon balıklarının bağırsağı çok hassastır; sebze ve lif kabızlığı önler.",
        treatAndFastDay = "Haftada 1 gün açlık günü şarttır! (Su temizliği ve sindirim için.)",
        amountRule = "Küçük bir tutam — 2 dakika kuralı. Güçlü dış filtre olmadan çabuk suyu kirletir!"
    ),
    DailyFeedingMenu(
        id = "cory_pleco",
        label = "Corydoras & Vatoz",
        tagline = "Dip Ekibi • Işıklar Kapanırken Beslenir",
        morningTitle = "Sabah (09:00) — Batan Protein Tablet",
        morningFood = "Corydoras için hızla batan etçil/hepçil dip tableti.",
        morningWhy = "Üstteki balıklar yemi bitirdiği için dip ekibinin kendi batan yemine ihtiyacı vardır.",
        eveningTitle = "Akşam (Işık Kapanınca) — Alg & Sebze Ziyafeti",
        eveningFood = "Spirulina alg gofreti veya çatal/taşa tutturulmuş ince haşlanmış kabak dilimi.",
        eveningWhy = "Vatozlar gece aktiftir; karanlıkta huzurla kemirirler. Artan sebzeyi sabah al!",
        treatAndFastDay = "Vatoz için tankta doğal mangrow/yati kökü bulundur (sindirimine yardımcı olur).",
        amountRule = "Her dip balığı için yarım veya 1 minik tablet yeter; dibi bozma!"
    ),
    DailyFeedingMenu(
        id = "shrimp",
        label = "Karidesler",
        tagline = "Minik Bahçıvanlar • Doğal Alg & Sebze",
        morningTitle = "Gün İçinde — Doğal Biyofilm & Moss",
        morningFood = "Bitkiler, camlar ve kökler üzerindeki görünmez doğal algleri yerler.",
        morningWhy = "En doğal ve sağlıklı besinleri tankın kendi ekosistemidir.",
        eveningTitle = "Haftada 3 Kez Akşam — Özel Yem & Sebze",
        eveningFood = "Karides stick yemi veya çok küçük haşlanmış ıspanak / ısırgan yaprağı.",
        eveningWhy = "Kabuk değişimi ve canlı renkler için mineral ve bitkisel lif şarttır!",
        treatAndFastDay = "2 saat içinde yenmeyen artığı çıkar ki su bozulmasın! (Bakırlı ilaç ASLA kullanma.)",
        amountRule = "10 karides için bir pirinç tanesi kadar yem bile çoğu zaman yeterlidir."
    )
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SimpleGuidesScreen(
    guidesReadConfirmed: Boolean,
    onConfirmRead: (Boolean) -> Unit,
    onOpenSurvey: () -> Unit,
    onStartQuiz: () -> Unit,
    onBack: () -> Unit
) {
    var selectedMenuId by remember { mutableStateOf("lepistes") }
    val activeMenu = fishFeedingMenus.firstOrNull { it.id == selectedMenuId } ?: fishFeedingMenus.first()

    Scaffold(
        containerColor = Color.Transparent,
        topBar = {
            TopAppBar(
                title = { Text("Herkes İçin Kolay Akvaryum Rehberi") },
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
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPad),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            // Kid-friendly Welcome Card
            item {
                AuroraCard(modifier = Modifier.fillMaxWidth()) {
                    Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            AuroraHeaderPill(text = "ÇOCUK DOSTU")
                            Text(
                                "Herkesin Anlayacağı Basit Dil!",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold
                            )
                        }
                        Text(
                            "Bu rehberi karmaşık kelimeler olmadan yazdık. Bir çocuk bile okuyup balığını nasıl mutlu ve sağlıklı yaşatacağını hemen öğrenebilir!",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = OceanBlue.copy(alpha = 0.12f),
                            onClick = onOpenSurvey,
                            modifier = Modifier.fillMaxWidth().testTag("guides_open_survey_btn")
                        ) {
                            Row(
                                Modifier.padding(12.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(Icons.Filled.AutoAwesome, contentDescription = null, tint = OceanBlue)
                                Spacer(Modifier.width(8.dp))
                                Text(
                                    "Hangi balık bana uygun? 5 soruluk dış filtre anketini çöz!",
                                    style = MaterialTheme.typography.labelLarge,
                                    color = OceanBlue,
                                    modifier = Modifier.weight(1f)
                                )
                                Icon(Icons.AutoMirrored.Filled.ArrowForward, contentDescription = "Aç", tint = OceanBlue, modifier = Modifier.size(18.dp))
                            }
                        }
                    }
                }
            }

            // 1. FANUS YASAĞI
            item {
                Surface(
                    shape = RoundedCornerShape(20.dp),
                    color = StatusDanger.copy(alpha = 0.14f),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Filled.Block, contentDescription = null, tint = StatusDanger)
                            Spacer(Modifier.width(8.dp))
                        Text(
                            "1. FANUS KESİNLİKLE YASAKTIR",
                            style = MaterialTheme.typography.titleMedium,
                            color = StatusDanger,
                            fontWeight = FontWeight.Bold
                        )
                        }
                        Text(
                            "Yuvarlak cam fanusu, hiç penceresi olmayan minik bir odada yaşamak gibi düşün!\n" +
                                "• Nefes alacak oksijen çok çabuk biter.\n" +
                                "• İçine temizlik makinesi (filtre) ve ısıtıcı sığmaz; su birkaç günde zehirlenir.\n" +
                                "• Yuvarlak cam balığın gözünü yorar ve büyümesini durdurur.\n" +
                                "• Doğrusu: Her zaman dikdörtgen, filtreli ve rahatça yüzebileceği bir akvaryum seç!",
                            style = MaterialTheme.typography.bodySmall
                        )
                    }
                }
            }

            // 2. EN SON BALIK ALINIR
            item {
                SimpleGuideCard(
                    title = "2. Altın Kural: EN SON BALIK ALINIR",
                    analogy = "Önce evimizi hazırlar, mobilyaları kurar ve temizleriz; sonra içine taşınırız!",
                    icon = Icons.Filled.WaterDrop,
                    accent = Turquoise,
                    bullets = listOf(
                        "1. Gün: Dikdörtgen akvaryumu, kumu, bitkileri, ısıtıcıyı ve filtreyi yerleştir.",
                        "2. Gün: Dinlendirilmiş (klorsuz) suyu doldur, filtreyi 7/24 çalıştır ve bakteri kültürünü ekle.",
                        "Bekleme Zamanı: Suyun içindeki görünmez iyi bakteriler evlerini kursun (NH3=0 ve NO2=0 gör).",
                        "En Son Adım: Her şey hazır olunca balığını veya karidesini sevgiyle al!"
                    )
                )
            }

            // 3. DIŞ FİLTRE (CANISTER) — ÖZEL ÖNERİLEN SÜPER KAHRAMAN REHBERİ
            item {
                AuroraCard(modifier = Modifier.fillMaxWidth()) {
                    Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.weight(1f)) {
                                Icon(Icons.Filled.FilterAlt, contentDescription = null, tint = OceanBlue)
                                Spacer(Modifier.width(8.dp))
                                Text(
                                    "3. Dış Filtre Nedir? (En Çok Önerilen)",
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                            AuroraHeaderPill(text = "SÜPER TAVSİYE")
                        }
                        Text(
                            "Dış filtreyi akvaryumun altında sessizce çalışan bir 'süper temizlik kutusu' gibi düşün! Suyu hortumla alır, tertemiz yapar ve geri verir.",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = OceanBlue.copy(alpha = 0.10f),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                Text("Dış Filtre İçindeki 3 Temizlik Katı:", style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.Bold, color = OceanBlue)
                                Text("1) Kalın Sünger: Elektrik süpürgesi gibi büyük kirleri ve yaprakları yakalar.", style = MaterialTheme.typography.bodySmall)
                                Text("2) Seramik / Biyolojik Taşlar: İyi temizlikçi bakterilerin yaşadığı kocaman şehir!", style = MaterialTheme.typography.bodySmall)
                                Text("3) İnce Elyaf: Suyu kristal gibi berrak yapan son süzgeç.", style = MaterialTheme.typography.bodySmall)
                            }
                        }
                        Text("• Hangi güçte alınmalı? Akvaryum litresinin yaklaşık 5 katı! (Örnek: 100 L akvaryum için saatte 500 L/saat çeviren dış filtre.)", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        Text("• Pipo (Sünger) Filtre ne zaman? Minik karides, yavru balık ve Betta için (çok yumuşak akıntı!).", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        Text("• Askı (Şelale) Filtre ne zaman? 30–70 L küçük masaüstü akvaryumlarda pratik seçenek.", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        Text("• Temizlik sırrı: Filtreyi 7/24 açık tut! Süngeri musluk suyunda DEĞİL, kovaya aldığın eski akvaryum suyunda hafifçe sık.", style = MaterialTheme.typography.bodySmall, fontWeight = FontWeight.SemiBold, color = StatusSafe)
                    }
                }
            }

            // 4. ÇEŞİTLİ YEM KULLANIMI — SABAH PROTEİNLİ, AKŞAM OTÇUL İNTERAKTİF MENÜ!
            item {
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(20.dp),
                    color = MaterialTheme.colorScheme.surfaceContainer,
                    tonalElevation = 2.dp
                ) {
                    Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Filled.Restaurant, contentDescription = null, tint = StatusCaution)
                            Spacer(Modifier.width(8.dp))
                            Text(
                                "4. Çeşitli Yem Kullanımı & Günlük Menü",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold
                            )
                        }
                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = StatusCaution.copy(alpha = 0.14f),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(Modifier.padding(10.dp), verticalAlignment = Alignment.CenterVertically) {
                                Icon(Icons.Filled.Lightbulb, contentDescription = null, tint = StatusCaution, modifier = Modifier.size(20.dp))
                                Spacer(Modifier.width(8.dp))
                                Text(
                                    "Biz her gün sadece makarna yersek güçsüz kalırız değil mi? Balıklar da öyle! Sabah proteinli, akşam otçul (bitkisel) gibi çeşitli yemler verirsek rengarenk ve çok mutlu olurlar!",
                                    style = MaterialTheme.typography.bodySmall
                                )
                            }
                        }
                        Text(
                            "Aşağıdan balığını seç ve günlük menüsünü gör:",
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = FontWeight.SemiBold
                        )
                        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            items(fishFeedingMenus, key = { "menu_${it.id}" }) { menu ->
                                FilterChip(
                                    selected = menu.id == activeMenu.id,
                                    onClick = { selectedMenuId = menu.id },
                                    label = { Text(menu.label) },
                                    modifier = Modifier.testTag("feeding_chip_${menu.id}")
                                )
                            }
                        }
                        // Selected Fish Daily Menu Card
                        Surface(
                            shape = RoundedCornerShape(16.dp),
                            color = MaterialTheme.colorScheme.surfaceContainerHigh,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                                Text(
                                    "${activeMenu.label} — ${activeMenu.tagline}",
                                    style = MaterialTheme.typography.titleSmall,
                                    color = OceanBlue,
                                    fontWeight = FontWeight.Bold
                                )
                                MealRow(
                                    icon = Icons.Filled.WbSunny,
                                    iconTint = StatusCaution,
                                    title = activeMenu.morningTitle,
                                    food = activeMenu.morningFood,
                                    why = activeMenu.morningWhy
                                )
                                MealRow(
                                    icon = Icons.Filled.Bedtime,
                                    iconTint = PlantAccent,
                                    title = activeMenu.eveningTitle,
                                    food = activeMenu.eveningFood,
                                    why = activeMenu.eveningWhy
                                )
                                MealRow(
                                    icon = Icons.Filled.Star,
                                    iconTint = Turquoise,
                                    title = "Ekstra Lezzet & Açlık Günü",
                                    food = activeMenu.treatAndFastDay,
                                    why = activeMenu.amountRule
                                )
                            }
                        }
                    }
                }
            }

            // 5. BAKTERİ KÜLTÜRÜ NASIL ALINIR & EKLENİR?
            item {
                SimpleGuideCard(
                    title = "5. Bakteri Kültürü (Görünmez İyi Temizlikçiler)",
                    analogy = "Gözle görünmeyen minik yardımcı dostlardır; balıkların pisliğini temizler ve suyu zehirden korurlar!",
                    icon = Icons.Filled.Science,
                    accent = PlantAccent,
                    bullets = listOf(
                        "Nereden & nasıl alınır? Güvenilir markalı, son kullanma tarihi geçmemiş 'sıvı canlı bakteri kültürü' al.",
                        "Önce kloru yok et: Klor bu iyi dostları anında öldürür; mutlaka klorsuz suya dök.",
                        "Nereye dökülür? Şişeyi çalkala ve etiketindeki ölçü kadar doğrudan dış/pipo filtre süngerinin üstüne ekle.",
                        "Unutma: UV lamba varsa 48 saat kapat, filtreyi ise HİÇ kapatma!"
                    )
                )
            }

            // 6. EVDE SU DİNLENDİRME & DOĞRU SU DEĞİŞİMİ
            item {
                SimpleGuideCard(
                    title = "6. Evde Su Dinlendirme ve Doğru Su Değişimi",
                    analogy = "Çeşmeden akan suyu bir gece kapağı açık kovada dinlendirmek, içindeki klor gazının uçup gitmesini sağlar!",
                    icon = Icons.Filled.CleaningServices,
                    accent = OceanBlue,
                    bullets = listOf(
                        "Özel kova: Deterjan ve sabun ASLA değmemiş sadece akvaryuma ait bir kova kullan.",
                        "Dinlendirme: Kapağı açık 24–48 saat beklet. (Şebekede kloramin varsa mutlaka su düzenleyici damlat.)",
                        "Aynı sıcaklık: Yeni su ile akvaryum suyuna parmağınla değil termometreyle bak — fark en fazla ±1°C olsun!",
                        "Haftada %20–30 değişim: Dibindeki pislikleri çekip aynı kadar temiz su ekle. ASLA tüm suyu boşaltıp yıkama!"
                    )
                )
            }

            // 7. HASTALIK TEDAVİSİ (BASİT ANLATIM)
            item {
                SimpleGuideCard(
                    title = "7. Balık Hastalanırsa Ne Yapılır?",
                    analogy = "Önce odayı havalandırıp ateşi ölçmek gibi: balıklarda da ilk iş SUYU kontrol etmektir!",
                    icon = Icons.Filled.Healing,
                    accent = StatusDanger,
                    bullets = listOf(
                        "1. Panik yok, önce suyu test et: Hastalıkların çoğu kirli su veya soğuk-sıcak şokundan olur.",
                        "2. Taze su & bol oksijen: %30 dinlendirilmiş su değişimi yap ve hava taşını çalıştır.",
                        "3. Ayrı hasta tankı (karantina): Hasta balığı mümkünse ayrı kaba al. Karides/salyangoz olan tanka bakırlı ilaç DÖKME!",
                        "4. Rastgele ilaç verme: Ne olduğunu bilmeden antibiyotik dökme; geçmezse su ürünleri uzmanına/veterinere sor."
                    )
                )
            }

            // 8. ÜRETİM İÇİN GEREKLİ KOŞULLAR
            item {
                SimpleGuideCard(
                    title = "8. Yavru & Üretim İçin Gerekli Koşullar",
                    analogy = "Bebekler için sessiz, güvenli ve saklanabilecekleri yumuşak bir oyun köşesi hazırlamak gibi!",
                    icon = Icons.Filled.ChildFriendly,
                    accent = PlantAccent,
                    bullets = listOf(
                        "Doğru eş oranı: Örneğin Lepistes ve Platide 1 erkek için 2–3 dişi (dişiler yorulmaz!).",
                        "Yavru güvenliği: Pipo filtre (veya dış filtre emişine sünger kılıf!) + sık Java moss bitkisi saklanma yeri.",
                        "Yumurtlayan balıklar: Anne-baba yumurtayı yemesin diye ayrı üretim tankı kullanmak en güvenlisidir.",
                        "Bebek maması: Yavrulara ilk haftalarda toz mikro yem veya yeni çıkmış artemia ver (günde 3–4 kez çok az)."
                    )
                )
            }

            // Mandatory confirmation & Quiz launch
            item {
                AuroraCard(modifier = Modifier.fillMaxWidth()) {
                    Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Text(
                            "Zorunlu Bakım Onayı & Test",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Checkbox(
                                checked = guidesReadConfirmed,
                                onCheckedChange = onConfirmRead,
                                modifier = Modifier.testTag("confirm_guides_checkbox")
                            )
                            Text(
                                "Fanus yasağı, dış filtre, sabah proteinli–akşam otçul çeşitli yem, su dinlendirme, bakteri kültürü ve en son balık alma kurallarını okudum.",
                                style = MaterialTheme.typography.bodySmall
                            )
                        }
                        AuroraGradientButton(
                            onClick = onStartQuiz,
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("open_quiz_from_guides")
                        ) {
                            Icon(Icons.Filled.Quiz, contentDescription = null)
                            Spacer(Modifier.width(8.dp))
                            Text(
                                if (guidesReadConfirmed) "Zorunlu Testi Çöz ve Risk Raporunu Al" else "Teste Geç (Önce Onaylamanız Önerilir)",
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }
            }
            item { Spacer(Modifier.height(16.dp)) }
        }
    }
}

@Composable
private fun MealRow(
    icon: ImageVector,
    iconTint: Color,
    title: String,
    food: String,
    why: String
) {
    Row(verticalAlignment = Alignment.Top) {
        Box(
            modifier = Modifier
                .size(34.dp)
                .clip(RoundedCornerShape(10.dp))
                .background(iconTint.copy(alpha = 0.16f)),
            contentAlignment = Alignment.Center
        ) {
            Icon(icon, contentDescription = null, tint = iconTint, modifier = Modifier.size(18.dp))
        }
        Spacer(Modifier.width(10.dp))
        Column(Modifier.weight(1f)) {
            Text(title, style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.Bold)
            Text(food, style = MaterialTheme.typography.bodySmall)
            Text(why, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}

@Composable
private fun SimpleGuideCard(
    title: String,
    analogy: String,
    icon: ImageVector,
    accent: Color,
    bullets: List<String>
) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(18.dp),
        color = MaterialTheme.colorScheme.surfaceContainer,
        tonalElevation = 1.dp
    ) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(icon, contentDescription = null, tint = accent)
                Spacer(Modifier.width(8.dp))
                Text(title, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
            }
            Surface(
                shape = RoundedCornerShape(10.dp),
                color = accent.copy(alpha = 0.11f),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    analogy,
                    style = MaterialTheme.typography.bodySmall,
                    color = accent,
                    fontWeight = FontWeight.Medium,
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                )
            }
            bullets.forEach { b ->
                Row(verticalAlignment = Alignment.Top) {
                    Icon(
                        Icons.Filled.CheckCircle,
                        contentDescription = null,
                        tint = accent,
                        modifier = Modifier
                            .size(16.dp)
                            .padding(top = 2.dp)
                    )
                    Spacer(Modifier.width(6.dp))
                    Text(b, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
            }
        }
    }
}
