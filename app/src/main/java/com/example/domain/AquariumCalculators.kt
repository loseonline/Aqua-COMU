package com.example.domain

import kotlin.math.pow
import kotlin.math.roundToInt

enum class CalcCategory(val labelTr: String) {
    VOLUME_WATER("Hacim & Su"),
    CHEMISTRY("Kimya & Tuzluluk"),
    EQUIPMENT_COST("Ekipman & Maliyet"),
    CARE_REEF("Bakım & Resif")
}

data class CalcField(
    val key: String,
    val label: String,
    val unit: String,
    val defaultValue: String
)

data class CalcOutput(
    val headlineResult: String,
    val detailText: String,
    val formula: String,
    val assumptions: String
)

data class CalculatorDef(
    val key: String,
    val index: Int,
    val title: String,
    val category: CalcCategory,
    val shortDesc: String,
    val fields: List<CalcField>,
    val compute: (Map<String, Double>) -> CalcOutput
)

object AquariumCalculators {
    private fun fmt(v: Double, dec: Int = 1): String = String.format(java.util.Locale.US, "%.${dec}f", v)

    val all: List<CalculatorDef> = listOf(
        CalculatorDef(
            key = "gross_net_volume", index = 1, title = "Brüt ve Net Litre Hesabı",
            category = CalcCategory.VOLUME_WATER, shortDesc = "Cam ölçüleri ve kum/dekor payı ile gerçek hacim",
            fields = listOf(
                CalcField("length", "Uzunluk", "cm", "60"),
                CalcField("width", "Genişlik", "cm", "30"),
                CalcField("height", "Yükseklik", "cm", "35"),
                CalcField("substrate", "Taban Kalınlığı", "cm", "4"),
                CalcField("decorPct", "Kaya/Kök Hacim Payı", "%", "12")
            ),
            compute = { p ->
                val gross = (p["length"]!! * p["width"]!! * p["height"]!!) / 1000.0
                val usableH = (p["height"]!! - p["substrate"]!! - 2.0).coerceAtLeast(1.0)
                val net = ((p["length"]!! * p["width"]!! * usableH) / 1000.0) * (1.0 - (p["decorPct"]!! / 100.0))
                CalcOutput(
                    "${fmt(net)} L Net (${fmt(gross)} L Brüt)",
                    "İlaçlama, tuz ve su değişimi hesaplarında NET litre (${fmt(net)} L) esas alınmalıdır.",
                    "Brüt = (U×G×Y)/1000 | Net = (U×G×(Y−taban−2))/1000 × (1 − dekor%)",
                    "Üstten 2 cm buharlaşma/taşırma boşluğu bırakıldığı varsayılmıştır."
                )
            }
        ),
        CalculatorDef(
            key = "water_change", index = 2, title = "Su Değişim Miktarı",
            category = CalcCategory.VOLUME_WATER, shortDesc = "Haftalık değişim litresi ve kalan nitrat tahmini",
            fields = listOf(
                CalcField("netLiters", "Net Akvaryum Hacmi", "L", "60"),
                CalcField("percent", "Değişim Yüzdesi", "%", "25"),
                CalcField("currentNo3", "Mevcut Nitrat (NO3)", "ppm", "30"),
                CalcField("sourceNo3", "Yeni Su Nitratı", "ppm", "2")
            ),
            compute = { p ->
                val changeL = p["netLiters"]!! * (p["percent"]!! / 100.0)
                val afterNo3 = p["currentNo3"]!! * (1.0 - p["percent"]!! / 100.0) + p["sourceNo3"]!! * (p["percent"]!! / 100.0)
                CalcOutput(
                    "${fmt(changeL)} L Değişim",
                    "Tahmini değişim sonrası Nitrat: ${fmt(afterNo3)} ppm",
                    "V_değişim = Net × (% / 100) | NO3_yeni = NO3×(1−r) + NO3_kaynak×r",
                    "Homojen karışım ve sabit sıcaklık varsayılmıştır."
                )
            }
        ),
        CalculatorDef(
            key = "salinity_adjust", index = 3, title = "Tuzluluk Ayarlama",
            category = CalcCategory.CHEMISTRY, shortDesc = "Mevcut tuzluluktan hedef ppt değerine geçiş için tatlı su ekleme",
            fields = listOf(
                CalcField("netLiters", "Net Hacim", "L", "100"),
                CalcField("currentPpt", "Mevcut Tuzluluk", "ppt", "37"),
                CalcField("targetPpt", "Hedef Tuzluluk", "ppt", "35")
            ),
            compute = { p ->
                val v = p["netLiters"]!!
                val cur = p["currentPpt"]!!.coerceAtLeast(0.1)
                val tgt = p["targetPpt"]!!.coerceAtLeast(0.1)
                val result = if (cur > tgt) {
                    val replaceL = v * (1.0 - tgt / cur)
                    "${fmt(replaceL)} L RO/DI ile Değiştir" to "Tuzluluğu düşürmek için tanktan ${fmt(replaceL)} L çekip 0 ppm RO/DI suyu ekleyin."
                } else {
                    val addGram = (tgt - cur) * v * 1.12
                    "+${fmt(addGram, 0)} g Deniz Tuzu" to "Bu tuzu ayrı bir kapta çözdürüp yavaşça (günde max 1-2 ppt artış!) ekleyin."
                }
                CalcOutput(
                    result.first, result.second,
                    "Düşürme: V × (1 − Hedef/Mevcut) | Artırma: Δppt × V × ~1.12 g (nem payı)",
                    "Sofra tuzu KESİNLİKLE kullanılmamalı; sadece sentetik deniz akvaryumu tuzu kullanılmalıdır."
                )
            }
        ),
        CalculatorDef(
            key = "sea_salt_mix", index = 4, title = "Deniz Tuzu Miktarı (Başlangıç)",
            category = CalcCategory.CHEMISTRY, shortDesc = "Yeni deniz suyu hazırlığı için yaklaşık tuz gramajı",
            fields = listOf(
                CalcField("waterL", "Hazırlanacak RO/DI Su", "L", "20"),
                CalcField("targetPpt", "Hedef Tuzluluk", "ppt", "35")
            ),
            compute = { p ->
                val grams = p["waterL"]!! * p["targetPpt"]!! * 1.10
                CalcOutput(
                    "~${fmt(grams, 0)} g Deniz Tuzu",
                    "Önce tuzu ekleyin, 24 saat sirkülasyon/ısıtma sonrası kalibreli refraktometre ile doğrulayın.",
                    "Gram ≈ Litre × Hedef ppt × 1.10 (hidrasyon/nem faktörü)",
                    "Markadan markaya nem oranı (%8-15) değişebilir; refraktometre ölçümü esastır."
                )
            }
        ),
        CalculatorDef(
            key = "tds_dilution", index = 5, title = "TDS Seyreltme (RO Oranı)",
            category = CalcCategory.CHEMISTRY, shortDesc = "Şebeke ve RO suyunu karıştırarak hedef TDS elde etme",
            fields = listOf(
                CalcField("totalL", "Toplam Su Miktarı", "L", "20"),
                CalcField("tapTds", "Şebeke TDS", "ppm", "320"),
                CalcField("roTds", "RO TDS", "ppm", "5"),
                CalcField("targetTds", "Hedef TDS", "ppm", "150")
            ),
            compute = { p ->
                val tap = p["tapTds"]!!.coerceAtLeast(1.0)
                val ro = p["roTds"]!!
                val tgt = p["targetTds"]!!.coerceIn(minOf(ro, tap), maxOf(ro, tap))
                val roRatio = if (tap != ro) ((tap - tgt) / (tap - ro)).coerceIn(0.0, 1.0) else 0.0
                val roL = p["totalL"]!! * roRatio
                val tapL = p["totalL"]!! - roL
                CalcOutput(
                    "${fmt(roL)} L RO + ${fmt(tapL)} L Şebeke",
                    "Karışım oranı: %${fmt(roRatio * 100, 0)} RO suyu.",
                    "V_RO = V_toplam × (TDS_şebeke − TDS_hedef) / (TDS_şebeke − TDS_RO)",
                    "Şebeke suyuna mutlaka klor/kloramin giderici ekleyin."
                )
            }
        ),
        CalculatorDef(
            key = "gh_adjust", index = 6, title = "GH Ayarlama",
            category = CalcCategory.CHEMISTRY, shortDesc = "Genel sertlik (GH) yükseltmek için remineralizer tahmini",
            fields = listOf(
                CalcField("liters", "Su Miktarı", "L", "20"),
                CalcField("currentGh", "Mevcut GH", "dGH", "1"),
                CalcField("targetGh", "Hedef GH", "dGH", "6"),
                CalcField("dosePer10L1d", "Ürün Dozu (1 dGH / 10L)", "g", "0.3")
            ),
            compute = { p ->
                val delta = (p["targetGh"]!! - p["currentGh"]!!).coerceAtLeast(0.0)
                val grams = delta * (p["liters"]!! / 10.0) * p["dosePer10L1d"]!!
                CalcOutput(
                    "${fmt(grams, 2)} g Mineral",
                    if (delta == 0.0) "GH düşürmek için RO/saf su ile seyreltme gerekir." else "GH'yi +${fmt(delta)} dGH artırmak için ayrı kapta çözdürün.",
                    "Gram = ΔdGH × (Litre/10) × Ürün Katsayısı",
                    "Varsayılan katsayı tipik GH+ tuzları için ~0.3 g/10L/dGH; kutu etiketini girin."
                )
            }
        ),
        CalculatorDef(
            key = "kh_adjust", index = 7, title = "KH Ayarlama (Karbonat)",
            category = CalcCategory.CHEMISTRY, shortDesc = "KH (Alkalinite) yükseltmek için karbonat tahmini",
            fields = listOf(
                CalcField("liters", "Su Miktarı", "L", "50"),
                CalcField("currentKh", "Mevcut KH", "dKH", "2"),
                CalcField("targetKh", "Hedef KH", "dKH", "5")
            ),
            compute = { p ->
                val delta = (p["targetKh"]!! - p["currentKh"]!!).coerceAtLeast(0.0)
                // ~0.3 g NaHCO3 per 10L raises KH by ~1 dKH
                val grams = delta * (p["liters"]!! / 10.0) * 0.30
                CalcOutput(
                    "${fmt(grams, 2)} g Sodyum Bikarbonat",
                    "Günlük en fazla 1 dKH artış yapın; pH'ı da yükselttiğini unutmayın.",
                    "Gram ≈ ΔdKH × (Litre/10) × 0.30 g NaHCO3",
                    "Bitkili veya aktif topraklı (Caridina) tanklarda KH artışı toprağın ömrünü kısaltır."
                )
            }
        ),
        CalculatorDef(
            key = "co2_estimate", index = 8, title = "CO2 Tahmini (pH–KH)",
            category = CalcCategory.CHEMISTRY, shortDesc = "pH ve KH değerlerinden yaklaşık çözünmüş CO2 (ppm)",
            fields = listOf(
                CalcField("kh", "KH (Karbonat)", "dKH", "4"),
                CalcField("ph", "Mevcut pH", "pH", "6.6")
            ),
            compute = { p ->
                val co2 = 3.0 * p["kh"]!! * 10.0.pow(7.0 - p["ph"]!!)
                val status = when {
                    co2 < 12 -> "Düşük CO2 (bitki gelişimi yavaş)"
                    co2 <= 30 -> "Bitkili tank için İDEAL aralık (15-30 ppm)"
                    else -> "UYARI: Yüksek CO2! Balıklar için boğulma riski!"
                }
                CalcOutput(
                    "${fmt(co2)} ppm CO2", status,
                    "CO2 (ppm) = 3 × KH × 10^(7 − pH)",
                    "Hümik asit/kök/aktif toprak pH'ı düşürüyorsa formül gerçek CO2'den yüksek sonuç verir. Drop checker ile doğrulayın."
                )
            }
        ),
        CalculatorDef(
            key = "filter_flow", index = 9, title = "Filtre Debisi Önerisi",
            category = CalcCategory.EQUIPMENT_COST, shortDesc = "Canlı ve sistem türüne göre ideal saatlik pompa debisi",
            fields = listOf(
                CalcField("netLiters", "Net Hacim", "L", "100"),
                CalcField("multiplier", "Devir Çarpanı (Tatlı:5, Resif:10)", "x", "5")
            ),
            compute = { p ->
                val minLph = p["netLiters"]!! * p["multiplier"]!!
                val realPump = minLph * 1.25 // head loss & media clogging
                CalcOutput(
                    "${fmt(minLph, 0)} L/saat Net (~${fmt(realPump, 0)} L/saat Etiket)",
                    "Betta gibi durgun su türlerinde çıkış ucunu kısın/yayın (3-4x).",
                    "Pompa ≈ Net Litre × Devir × 1.25 (medya/hortum kayıp payı)",
                    "Üretici etiketleri genellikle boş kovada maksimum debiyi gösterir."
                )
            }
        ),
        CalculatorDef(
            key = "heater_watt", index = 10, title = "Isıtıcı Güç Tahmini",
            category = CalcCategory.EQUIPMENT_COST, shortDesc = "Oda sıcaklığı farkı ve hacme göre ısıtıcı Watt seçimi",
            fields = listOf(
                CalcField("netLiters", "Net Hacim", "L", "100"),
                CalcField("targetC", "Hedef Su Sıcaklığı", "°C", "26"),
                CalcField("roomC", "En Düşük Oda Sıcaklığı", "°C", "20")
            ),
            compute = { p ->
                val diff = (p["targetC"]!! - p["roomC"]!!).coerceAtLeast(1.0)
                val watt = p["netLiters"]!! * (diff / 5.0) * 1.0
                val rounded = ((watt / 25.0).roundToInt() * 25).coerceAtLeast(25)
                CalcOutput(
                    "Önerilen: $rounded W (hesap ${fmt(watt, 0)} W)",
                    "Büyük tanklarda (>150L) güvenlik için iki adet ${rounded / 2} W ısıtıcı daha güvenlidir.",
                    "Watt ≈ Net Litre × (ΔT / 5°C)",
                    "Açık üstlü veya serin odadaki akvaryumlarda +%20 güvenlik payı ekleyin."
                )
            }
        ),
        CalculatorDef(
            key = "electric_kwh", index = 11, title = "Elektrik Tüketimi (kWh)",
            category = CalcCategory.EQUIPMENT_COST, shortDesc = "Günlük ve aylık toplam cihaz enerji tüketimi",
            fields = listOf(
                CalcField("filterW", "Filtre/Pompa", "W", "15"),
                CalcField("lightW", "Aydınlatma", "W", "24"),
                CalcField("lightHrs", "Işık Süresi", "saat/gün", "8"),
                CalcField("heaterW", "Isıtıcı Gücü", "W", "100"),
                CalcField("heaterDuty", "Isıtıcı Çalışma %", "%", "30")
            ),
            compute = { p ->
                val dailyWh = p["filterW"]!! * 24.0 + p["lightW"]!! * p["lightHrs"]!! + p["heaterW"]!! * 24.0 * (p["heaterDuty"]!! / 100.0)
                val dailyKwh = dailyWh / 1000.0
                CalcOutput(
                    "${fmt(dailyKwh, 2)} kWh/gün • ${fmt(dailyKwh * 30.0, 1)} kWh/ay",
                    "Filtre 24 saat aktif kabul edilmiştir.",
                    "kWh/gün = (W_filtre×24 + W_ışık×saat + W_ısıtıcı×24×çalışma%) / 1000",
                    "Kışın oda soğuduğunda ısıtıcı çalışma yüzdesi %50-70'e çıkabilir."
                )
            }
        ),
        CalculatorDef(
            key = "electric_cost", index = 12, title = "Aylık Elektrik Maliyeti",
            category = CalcCategory.EQUIPMENT_COST, shortDesc = "Birim kWh fiyatına göre aylık elektrik faturası tahmini",
            fields = listOf(
                CalcField("monthlyKwh", "Aylık Tüketim", "kWh", "38"),
                CalcField("rateTry", "Birim Fiyat", "TL/kWh", "2.60")
            ),
            compute = { p ->
                val cost = p["monthlyKwh"]!! * p["rateTry"]!!
                CalcOutput(
                    "${fmt(cost, 2)} TL / ay",
                    "Yıllık tahmini enerji gideri: ${fmt(cost * 12.0, 0)} TL",
                    "Maliyet = Aylık kWh × Birim Tarife",
                    "Tarife kademelerini güncel faturanızdan Ayarlar bölümünde güncelleyebilirsiniz."
                )
            }
        ),
        CalculatorDef(
            key = "food_amount", index = 13, title = "Yem Miktarı Tahmini",
            category = CalcCategory.CARE_REEF, shortDesc = "Günlük aşırı yemlemeyi önleyen biyokütle rehberi",
            fields = listOf(
                CalcField("totalFishWeightG", "Tahmini Toplam Balık Ağırlığı", "g", "40"),
                CalcField("feedPct", "Günlük Oran (%1-2)", "%", "1.5")
            ),
            compute = { p ->
                val dailyG = p["totalFishWeightG"]!! * (p["feedPct"]!! / 100.0)
                CalcOutput(
                    "${fmt(dailyG, 2)} g / gün",
                    "İki öğüne bölündüğünde öğün başına ~${fmt(dailyG / 2.0, 2)} g. Aşırı yemleme NO3/PO4 ve amonyak yükseltir!",
                    "Günlük Yem = Biyokütle(g) × (% / 100)",
                    "Yetişkin balıklar için 1-2 dakika kuralı her zaman ağırlık tahminini doğrulamalıdır."
                )
            }
        ),
        CalculatorDef(
            key = "stocking_density", index = 14, title = "Stok Yoğunluğu Değerlendirmesi",
            category = CalcCategory.CARE_REEF, shortDesc = "Toplam yetişkin boy ve net litre üzerinden yük tahmini",
            fields = listOf(
                CalcField("netLiters", "Net Hacim", "L", "60"),
                CalcField("totalFishCm", "Toplam Yetişkin Boy", "cm", "32"),
                CalcField("heavyLoad", "Büyük/Ağır Yük mü? (0/1)", "0-1", "0")
            ),
            compute = { p ->
                val capPerCm = if (p["heavyLoad"]!! >= 0.5) 4.0 else 2.0
                val recommendedL = p["totalFishCm"]!! * capPerCm
                val ratio = (recommendedL / p["netLiters"]!!.coerceAtLeast(1.0)) * 100.0
                val label = when {
                    ratio <= 80 -> "Dengeli (%${fmt(ratio, 0)} kapasite)"
                    ratio <= 105 -> "Sınırda (%${fmt(ratio, 0)} kapasite)"
                    else -> "AŞIRI YÜK (%${fmt(ratio, 0)} kapasite!)"
                }
                CalcOutput(
                    label,
                    "Kaba tahmin için gereken hacim: ~${fmt(recommendedL, 0)} L.",
                    "Kapasite% = (Toplam cm × ${fmt(capPerCm, 0)} L/cm) / Net L × 100",
                    "Bu kural sadece hızlı göstergedir; ciklet/japon/deniz balıkları tür bazında daha yüksek hacim ister."
                )
            }
        ),
        CalculatorDef(
            key = "evaporation", index = 15, title = "Günlük Su Kaybı (Buharlaşma)",
            category = CalcCategory.VOLUME_WATER, shortDesc = "Açık/kapalı tanklarda buharlaşma tahmini",
            fields = listOf(
                CalcField("surfaceM2", "Yüzey Alanı (U×G/10000)", "m²", "0.18"),
                CalcField("pctPerDay", "Günlük Oran (%0.5-3)", "%", "1.2"),
                CalcField("netLiters", "Net Hacim", "L", "60")
            ),
            compute = { p ->
                val lossL = p["netLiters"]!! * (p["pctPerDay"]!! / 100.0)
                CalcOutput(
                    "${fmt(lossL, 2)} L / gün (${fmt(lossL * 7.0, 1)} L / hafta)",
                    "Buharlaşan suyu tuzlu/acı su tanklarında ASLA tuzlu suyla değil, 0 ppm RO/DI suyla tamamlayın.",
                    "Kayıp = Net Litre × Günlük Buharlaşma%",
                    "Yüzey fanı ve kuru kış havası buharlaşmayı iki katına çıkarabilir."
                )
            }
        ),
        CalculatorDef(
            key = "rodi_need", index = 16, title = "RO/DI Su İhtiyacı",
            category = CalcCategory.VOLUME_WATER, shortDesc = "Haftalık değişim ve tamamlama için toplam RO su & atık tahmini",
            fields = listOf(
                CalcField("weeklyChangeL", "Haftalık Su Değişimi", "L", "25"),
                CalcField("weeklyTopOffL", "Haftalık Buharlaşma", "L", "7"),
                CalcField("wasteRatio", "Atık Su Oranı (1:X)", "X", "3")
            ),
            compute = { p ->
                val pureL = p["weeklyChangeL"]!! + p["weeklyTopOffL"]!!
                val totalTapL = pureL * (1.0 + p["wasteRatio"]!!)
                CalcOutput(
                    "${fmt(pureL, 1)} L Saf RO/DI / hafta",
                    "Yaklaşık şebeke tüketimi (atık dahil): ${fmt(totalTapL, 0)} L / hafta",
                    "Toplam Şebeke = (Değişim + Buharlaşma) × (1 + AtıkOranı)",
                    "Atık suyu çiçek sulama veya temizlikte yeniden değerlendirebilirsiniz."
                )
            }
        ),
        CalculatorDef(
            key = "fertilizer_dose", index = 17, title = "Bitkili Tank Gübreleme",
            category = CalcCategory.CARE_REEF, shortDesc = "Haftalık düşük/yüksek destekli tank için sıvı gübre dozu",
            fields = listOf(
                CalcField("netLiters", "Net Hacim", "L", "60"),
                CalcField("mlPer100L", "Etiket Dozu (mL / 100L)", "mL", "10"),
                CalcField("intensityPct", "Başlangıç Yoğunluğu", "%", "50")
            ),
            compute = { p ->
                val doseMl = (p["netLiters"]!! / 100.0) * p["mlPer100L"]!! * (p["intensityPct"]!! / 100.0)
                CalcOutput(
                    "${fmt(doseMl, 1)} mL / hafta",
                    "Haftaya bölerek (ör. 3 gün × ${fmt(doseMl / 3.0, 1)} mL) dozlamak alg riskini azaltır.",
                    "Doz = (Net L / 100) × Etiket Dozu × Başlangıç%",
                    "Karidesli tanklarda bakırsız (Cu-free) gübre kullanıldığını doğrulayın."
                )
            }
        ),
        CalculatorDef(
            key = "reef_ca_alk", index = 18, title = "Kalsiyum & Alkalinite Tüketimi",
            category = CalcCategory.CARE_REEF, shortDesc = "Resif akvaryumunda günlük dKH ve Ca düşüş takibi",
            fields = listOf(
                CalcField("netLiters", "Net Resif Hacmi", "L", "150"),
                CalcField("alkStart", "İlk Ölçüm dKH", "dKH", "9.0"),
                CalcField("alkEnd", "Son Ölçüm dKH", "dKH", "8.2"),
                CalcField("days", "Geçen Gün Sayısı", "gün", "4")
            ),
            compute = { p ->
                val days = p["days"]!!.coerceAtLeast(0.5)
                val dailyDkh = ((p["alkStart"]!! - p["alkEnd"]!!) / days).coerceAtLeast(0.0)
                // Biologically linked ~7.1 ppm Ca per 1 dKH
                val dailyCa = dailyDkh * 7.1
                CalcOutput(
                    "${fmt(dailyDkh, 2)} dKH/gün • ~${fmt(dailyCa, 1)} ppm Ca/gün",
                    "Dengeyi korumak için dozaj pompası veya manuel günlük bölünmüş ekleme önerilir.",
                    "Günlük dKH = (İlk−Son)/Gün | Est. Ca = dKH × 7.1 ppm",
                    "0.5 dKH üstü günlük sıçramalar SPS mercanlarında strese/doku kaybına yol açar."
                )
            }
        ),
        CalculatorDef(
            key = "setup_cost", index = 19, title = "Akvaryum Kurulum Maliyeti",
            category = CalcCategory.EQUIPMENT_COST, shortDesc = "İlk kurulum toplam bütçe planlayıcısı",
            fields = listOf(
                CalcField("tankEquip", "Tank + Filtre + Isıtıcı + Işık", "TL", "6500"),
                CalcField("hardscape", "Kum + Kaya + Kök + Bitki", "TL", "1800"),
                CalcField("testsChem", "Test Kitleri + Düzenleyici", "TL", "1400"),
                CalcField("livestock", "İlk Canlı Grubu", "TL", "1200")
            ),
            compute = { p ->
                val total = p["tankEquip"]!! + p["hardscape"]!! + p["testsChem"]!! + p["livestock"]!!
                CalcOutput(
                    "${fmt(total, 0)} TL Toplam Kurulum",
                    "Canlı bütçesi toplamın %${fmt(p["livestock"]!! / total.coerceAtLeast(1.0) * 100, 0)}'ini oluşturuyor; su test kitlerinden kısmayın!",
                    "Toplam = Ekipman + Dekor/Taban + Test/Kimyasal + Canlı",
                    "Fiyatlar kullanıcı tarafından özelleştirilebilir tahminlerdir."
                )
            }
        ),
        CalculatorDef(
            key = "monthly_cost", index = 20, title = "Aylık Bakım Maliyeti",
            category = CalcCategory.EQUIPMENT_COST, shortDesc = "Enerji, su, yem ve tüketim malzemesi aylık özeti",
            fields = listOf(
                CalcField("electric", "Elektrik", "TL", "110"),
                CalcField("foodChem", "Yem + Düzenleyici + Gübre/Tuz", "TL", "190"),
                CalcField("waterFilter", "Su + Filtre Medyası Payı", "TL", "90")
            ),
            compute = { p ->
                val total = p["electric"]!! + p["foodChem"]!! + p["waterFilter"]!!
                CalcOutput(
                    "${fmt(total, 0)} TL / ay",
                    "Yıllık toplam bakım tahmini: ${fmt(total * 12.0, 0)} TL",
                    "Aylık = Elektrik + Yem/Kimyasal + Su/Sarf Payı",
                    "Beklenmedik yedek parça için %15 tampon önerilir."
                )
            }
        )
    )
}
