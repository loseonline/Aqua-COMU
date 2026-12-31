package com.example.ui.theme

import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color

// AquaÇOMÜ Signature Underwater Color System
val DeepNavy = Color(0xFF061A33)            // Gece lacivert (ana derin su tabanı)
val GlassVoid = Color(0xFF041226)           // En derin okyanus tabanı
val OceanBlue = Color(0xFF0A6EBD)           // Okyanus mavisi (beyaz yazı için güvenli)
val OceanBlueDeep = Color(0xFF07599C)       // Derin okyanus mavisi (buton kontrastı ≥ 5:1)
val OceanBlueLight = Color(0xFF56B4FF)      // Koyu zeminde parlak okunaklı mavi vurgu
val Turquoise = Color(0xFF14D9C4)           // Sualtı turkuaz (üzerinde #061A33 lacivert yazı!)
val TurquoiseBright = Color(0xFF5CF2E2)     // Parlak turkuaz parlaması
val CoralAccent = Color(0xFFFF6F61)         // Canlı mercan (üzerinde #061A33 lacivert yazı!)
val CoralTextLight = Color(0xFFB3261E)      // Açık zeminde yüksek kontrast mercan metin
val AuroraPurple = Color(0xFF6A48F0)        // Mor zemin (üzerinde beyaz yazı ≥ 5.4:1!)
val SoftIndigo = Color(0xFF7B5CFF)          // Aurora parlama moru
val FoamWhite = Color(0xFFF2FBFF)           // Köpük beyazı (koyu zeminde ana yazı)

// High-opacity frosted glass surfaces (guarantees ≥ 4.5:1 contrast over flowing aurora)
val NavySurface = Color(0xDC082240)         // ~86% opak koyu lacivert cam kart
val NavySurfaceHigh = Color(0xEC0E3056)     // ~92% opak yükseltilmiş cam katman
val NavySurfaceHighest = Color(0xF5153F70)  // ~96% opak üst düzey cam kontrol / hap

val SeafoamContainer = Color(0xFF0E3A5E)
val SeafoamContainerDark = Color(0xFF0E3A5E)

// High-contrast sunlit surface palette (Light Theme — crisp & opaque enough over aurora)
val CrispWhite = Color(0xFFEAF5FB)          // Güneşli sığ su zemini
val FrostSurface = Color(0xF5FFFFFF)        // ~96% opak beyaz cam kart
val MistSurface = Color(0xFFD8EDF8)         // Yumuşak su sisi
val SlateBorder = Color(0xFFA9CCE0)
val SlateBorderDark = Color(0x40F2FBFF)     // Yumuşak köpük beyazı cam kenar

// Text hierarchy — strict ≥ 4.5:1 contrast on both dark & light themes
val InkDark = Color(0xFF061A33)             // Açık temada koyu gece lacivert yazı
val InkMuted = Color(0xFF284661)            // Açık temada okunaklı ikincil lacivert
val InkLight = FoamWhite                    // Koyu temada köpük beyazı ana yazı
val InkLightMuted = Color(0xFFCDE3F2)       // Koyu temada parlak gümüş-mavi ikincil yazı

// Habitat-specific underwater accents
val FreshwaterTeal = Color(0xFF14D9C4)      // Tatlı su: turkuaz-yeşil
val FreshwaterGreen = Color(0xFF2EE59D)
val MarineBlue = Color(0xFF0A6EBD)          // Deniz: mavi-mor
val MarinePurple = AuroraPurple             // #6A48F0 — beyaz yazı için güvenli
val BrackishTeal = Color(0xFF14D9C4)        // Acı su: turkuaz-kum
val BrackishSand = Color(0xFFE8C07D)
val ColdWaterAccent = Color(0xFF5FC3FF)     // Soğuk su: buzul mavisi

// Backwards-compatible aliases used across screens
val PlantAccent = FreshwaterGreen
val BrackishAccent = BrackishSand

// Semantic status colors (vivid on dark, readable dark-ink companions on light)
val StatusSafe = Color(0xFF2EE59D)
val StatusSafeTextLight = Color(0xFF0B5F3F)
val StatusSafeContainer = Color(0xFFD2F7E7)
val StatusSafeContainerDark = Color(0xFF0A3D31)

val StatusCaution = Color(0xFFFFB547)
val StatusCautionTextLight = Color(0xFF7A4800)
val StatusCautionContainer = Color(0xFFFFEFC7)
val StatusCautionContainerDark = Color(0xFF47300A)

val StatusDanger = CoralAccent
val StatusDangerTextLight = CoralTextLight
val StatusDangerContainer = Color(0xFFFFDDD9)
val StatusDangerContainerDark = Color(0xFF4A1816)

/**
 * Returns the primary habitat accent color for a given waterSystem key.
 * Tatlı su -> turkuaz-yeşil, Deniz -> mavi-mor, Acı su -> turkuaz-kum.
 */
fun habitatPrimaryColor(waterSystem: String): Color = when (waterSystem.uppercase()) {
    "FRESH", "PLANTED" -> FreshwaterTeal
    "SALT", "MARINE", "REEF" -> MarineBlue
    "BRACKISH" -> BrackishSand
    "COLD" -> ColdWaterAccent
    else -> Turquoise
}

/**
 * Returns the signature two-tone habitat gradient brush.
 */
fun habitatGradientBrush(waterSystem: String, alpha: Float = 1f): Brush {
    val pair = when (waterSystem.uppercase()) {
        "FRESH", "PLANTED" -> FreshwaterTeal to FreshwaterGreen
        "SALT", "MARINE", "REEF" -> MarineBlue to MarinePurple
        "BRACKISH" -> BrackishTeal to BrackishSand
        "COLD" -> ColdWaterAccent to OceanBlueLight
        else -> OceanBlue to OceanBlueDeep
    }
    return Brush.horizontalGradient(
        colors = listOf(pair.first.copy(alpha = alpha), pair.second.copy(alpha = alpha))
    )
}
