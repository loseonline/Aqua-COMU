package com.example.domain

import com.example.data.local.SpeciesEntity

enum class CompatibilityStatus(val labelTr: String) {
    SUITABLE("Uygun"),
    CONDITIONAL("Koşullu Uygun"),
    INCOMPATIBLE("Uygun Değil")
}

data class CompatibilityIssue(
    val title: String,
    val detail: String,
    val severity: CompatibilityStatus
)

data class CompatibilityReport(
    val overall: CompatibilityStatus,
    val issues: List<CompatibilityIssue>,
    val summary: String
)

object CompatibilityEngine {
    /**
     * Evaluates compatibility across an entire group of species and optional tank volume.
     * Never relies solely on temperature & pH — checks system type, salinity, size predation,
     * aggression, territoriality, tank volume, schooling count, flow conflict, and special warnings.
     */
    fun evaluateCombination(
        speciesList: List<SpeciesEntity>,
        tankNetLiters: Double? = null,
        tankSystemType: String? = null
    ): CompatibilityReport {
        if (speciesList.isEmpty()) {
            return CompatibilityReport(
                CompatibilityStatus.SUITABLE,
                emptyList(),
                "Karşılaştırmak için en az bir canlı seçin."
            )
        }
        val issues = mutableListOf<CompatibilityIssue>()

        // 1. Water system compatibility
        val systems = speciesList.map { it.waterSystem }.distinct()
        if (tankSystemType != null) {
            speciesList.forEach { sp ->
                val matches = sp.waterSystem == tankSystemType ||
                    (tankSystemType == "FRESH" && sp.waterSystem == "COLD" && sp.tempMaxC >= 24.0) ||
                    (tankSystemType == "COLD" && sp.waterSystem == "FRESH" && sp.tempMinC <= 20.0)
                if (!matches) {
                    issues.add(
                        CompatibilityIssue(
                            title = "Su Sistemi Uyuşmazlığı: ${sp.nameTr}",
                            detail = "${sp.nameTr} ${systemLabel(sp.waterSystem)} türüdür; seçili akvaryum ${systemLabel(tankSystemType)}.",
                            severity = CompatibilityStatus.INCOMPATIBLE
                        )
                    )
                }
            }
        }
        if (systems.contains("SALT") && (systems.contains("FRESH") || systems.contains("COLD"))) {
            issues.add(
                CompatibilityIssue(
                    title = "Tatlı Su ve Tuzlu Su Karıştırılamaz",
                    detail = "Deniz ve tatlı su canlıları farklı ozmotik basınca ihtiyaç duyar; aynı tankta yaşayamazlar.",
                    severity = CompatibilityStatus.INCOMPATIBLE
                )
            )
        } else if (systems.contains("BRACKISH") && systems.contains("FRESH")) {
            issues.add(
                CompatibilityIssue(
                    title = "Acı Su Tuzluluk Uyarısı",
                    detail = "Acı su türleri zamanla tuzluluk artışı (1.005-1.022 SG) ister; çoğu tatlı su balığı/bitkisi buna dayanamaz.",
                    severity = CompatibilityStatus.CONDITIONAL
                )
            )
        }

        // 2. Tank Volume Check
        if (tankNetLiters != null && tankNetLiters > 0) {
            speciesList.forEach { sp ->
                if (tankNetLiters < sp.minTankLiters) {
                    issues.add(
                        CompatibilityIssue(
                            title = "Yetersiz Hacim: ${sp.nameTr}",
                            detail = "Minimum ${sp.minTankLiters} L gerekir (önerilen ${sp.recommendedTankLiters} L); mevcut net hacim ~${tankNetLiters.toInt()} L.",
                            severity = CompatibilityStatus.INCOMPATIBLE
                        )
                    )
                } else if (tankNetLiters < sp.recommendedTankLiters) {
                    issues.add(
                        CompatibilityIssue(
                            title = "Sınırda Hacim: ${sp.nameTr}",
                            detail = "Minimum şartı sağlıyor ancak rahat gelişim için ${sp.recommendedTankLiters} L önerilir.",
                            severity = CompatibilityStatus.CONDITIONAL
                        )
                    )
                }
            }
        }

        // 3. Pairwise biological comparison
        for (i in speciesList.indices) {
            for (j in i + 1 until speciesList.size) {
                val a = speciesList[i]
                val b = speciesList[j]

                // Temperature overlap
                val tOverlapMin = maxOf(a.tempMinC, b.tempMinC)
                val tOverlapMax = minOf(a.tempMaxC, b.tempMaxC)
                if (tOverlapMin > tOverlapMax) {
                    issues.add(
                        CompatibilityIssue(
                            title = "Sıcaklık Uyuşmazlığı: ${a.nameTr} & ${b.nameTr}",
                            detail = "${a.nameTr} (${a.tempMinC}-${a.tempMaxC}°C) ile ${b.nameTr} (${b.tempMinC}-${b.tempMaxC}°C) ortak sıcaklık aralığına sahip değil.",
                            severity = CompatibilityStatus.INCOMPATIBLE
                        )
                    )
                } else if (maxOf(a.tempIdealMinC, b.tempIdealMinC) > minOf(a.tempIdealMaxC, b.tempIdealMaxC)) {
                    issues.add(
                        CompatibilityIssue(
                            title = "Sıcaklık Orta Nokta Gerekli: ${a.nameTr} & ${b.nameTr}",
                            detail = "Tolere edilebilir ortak aralık dar: ${tOverlapMin}-${tOverlapMax}°C.",
                            severity = CompatibilityStatus.CONDITIONAL
                        )
                    )
                }

                // pH overlap
                if (a.category != "PLANT" && b.category != "PLANT") {
                    val pMin = maxOf(a.phMin, b.phMin)
                    val pMax = minOf(a.phMax, b.phMax)
                    if (pMin > pMax) {
                        issues.add(
                            CompatibilityIssue(
                                title = "pH Uyuşmazlığı: ${a.nameTr} & ${b.nameTr}",
                                detail = "${a.nameTr} (pH ${a.phMin}-${a.phMax}) ve ${b.nameTr} (pH ${b.phMin}-${b.phMax}) çakışmıyor.",
                                severity = CompatibilityStatus.INCOMPATIBLE
                            )
                        )
                    }
                }

                // Salinity overlap
                if (a.salinityPptMax > 0 || b.salinityPptMax > 0) {
                    val sMin = maxOf(a.salinityPptMin, b.salinityPptMin)
                    val sMax = minOf(a.salinityPptMax, b.salinityPptMax)
                    if (sMin > sMax) {
                        issues.add(
                            CompatibilityIssue(
                                title = "Tuzluluk Uyuşmazlığı: ${a.nameTr} & ${b.nameTr}",
                                detail = "${a.salinityNote} / ${b.salinityNote}",
                                severity = CompatibilityStatus.INCOMPATIBLE
                            )
                        )
                    }
                }

                // Predation / Size mismatch (fish vs small fish or shrimp)
                if (a.category == "FISH" && (b.category == "FISH" || b.category == "SHRIMP")) {
                    checkPredation(a, b, issues)
                }
                if (b.category == "FISH" && (a.category == "FISH" || a.category == "SHRIMP")) {
                    checkPredation(b, a, issues)
                }

                // Aggression & territoriality
                val maxAgg = maxOf(a.aggressionLevel, b.aggressionLevel)
                val minAgg = minOf(a.aggressionLevel, b.aggressionLevel)
                if (maxAgg >= 4 && minAgg <= 2 && a.category == "FISH" && b.category == "FISH") {
                    issues.add(
                        CompatibilityIssue(
                            title = "Agresiflik Riski: ${a.nameTr} & ${b.nameTr}",
                            detail = "Bölgeci/agresif tür barışçıl tank arkadaşını strese sokabilir veya yüzgeçlerine zarar verebilir.",
                            severity = if (maxAgg == 5) CompatibilityStatus.INCOMPATIBLE else CompatibilityStatus.CONDITIONAL
                        )
                    )
                }

                // Betta + Guppy / nippers check
                val ids = setOf(a.id, b.id)
                if (ids == setOf("betta", "guppy") || ids == setOf("betta", "serpae_tetra") || ids == setOf("betta", "black_skirt_tetra")) {
                    issues.add(
                        CompatibilityIssue(
                            title = "Yüzgeç Saldırısı / Stres Riski",
                            detail = "Betta renkli kuyruklu balıkları rakip görebilir; tetralar ise Betta yüzgeçlerini tırtıklayabilir.",
                            severity = CompatibilityStatus.INCOMPATIBLE
                        )
                    )
                }

                // Flow conflict (e.g. Betta vs Bamboo shrimp)
                val flowLow = a.flowNeed.contains("Çok düşük", true) || b.flowNeed.contains("Çok düşük", true)
                val flowHigh = a.flowNeed.contains("Yüksek akıntı", true) || a.flowNeed.contains("Güçlü dalga", true) ||
                    b.flowNeed.contains("Yüksek akıntı", true) || b.flowNeed.contains("Güçlü dalga", true)
                if (flowLow && flowHigh) {
                    issues.add(
                        CompatibilityIssue(
                            title = "Akıntı Çelişkisi: ${a.nameTr} & ${b.nameTr}",
                            detail = "Bir tür durgun su isterken diğer tür yüksek akıntıya ihtiyaç duyar.",
                            severity = CompatibilityStatus.CONDITIONAL
                        )
                    )
                }

                // Puffers / Loaches vs Snails
                if ((a.id in listOf("pea_puffer", "figure8_puffer", "gsp_puffer", "botia_clown") && b.category == "SNAIL") ||
                    (b.id in listOf("pea_puffer", "figure8_puffer", "gsp_puffer", "botia_clown") && a.category == "SNAIL")
                ) {
                    issues.add(
                        CompatibilityIssue(
                            title = "Av-Avcı: Salyangoz Tüketim Riski",
                            detail = "Kirpi balıkları ve makrakantalar süs salyangozlarını yem olarak görür.",
                            severity = CompatibilityStatus.INCOMPATIBLE
                        )
                    )
                }
            }
        }

        // 4. Schooling reminder
        speciesList.filter { it.schoolingMinCount >= 5 && it.category == "FISH" }.forEach { sp ->
            issues.add(
                CompatibilityIssue(
                    title = "Sürü İhtiyacı: ${sp.nameTr}",
                    detail = "En az ${sp.schoolingMinCount} birey olarak eklenmesi stres ve agresifliği azaltır.",
                    severity = CompatibilityStatus.CONDITIONAL
                )
            )
        }

        val overall = when {
            issues.any { it.severity == CompatibilityStatus.INCOMPATIBLE } -> CompatibilityStatus.INCOMPATIBLE
            issues.any { it.severity == CompatibilityStatus.CONDITIONAL } -> CompatibilityStatus.CONDITIONAL
            else -> CompatibilityStatus.SUITABLE
        }
        val summary = when (overall) {
            CompatibilityStatus.SUITABLE -> "Seçilen tüm canlılar temel su değerleri, hacim ve mizaç bakımından uyumlu görünüyor."
            CompatibilityStatus.CONDITIONAL -> "Koşullu uyum: Aşağıdaki notları dikkate alarak saklanma alanı, sürü sayısı veya orta parametre ayarlayın."
            CompatibilityStatus.INCOMPATIBLE -> "Uygun değil! Kritik biyolojik veya davranışsal çakışmalar mevcut. Bu kombinasyonu aynı tankta kurmayın."
        }
        return CompatibilityReport(overall, issues, summary)
    }

    private fun checkPredation(
        predatorCandidate: SpeciesEntity,
        preyCandidate: SpeciesEntity,
        issues: MutableList<CompatibilityIssue>
    ) {
        if (predatorCandidate.dietType == "ETÇİL" && predatorCandidate.maxSizeCm >= preyCandidate.maxSizeCm * 2.8) {
            issues.add(
                CompatibilityIssue(
                    title = "Avcı-Av Riski: ${predatorCandidate.nameTr} → ${preyCandidate.nameTr}",
                    detail = "${predatorCandidate.nameTr} (~${predatorCandidate.maxSizeCm} cm) etçildir ve küçük ${preyCandidate.nameTr} (~${preyCandidate.maxSizeCm} cm) bireylerini avlayabilir.",
                    severity = CompatibilityStatus.INCOMPATIBLE
                )
            )
        }
    }

    fun systemLabel(system: String): String = when (system) {
        "FRESH" -> "Tatlı Su"
        "SALT" -> "Tuzlu Su"
        "BRACKISH" -> "Acı Su"
        "COLD" -> "Soğuk Su"
        else -> system
    }
}
