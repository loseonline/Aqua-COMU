package com.example.domain

import android.content.Context
import android.net.ConnectivityManager
import android.net.NetworkCapabilities
import com.example.data.local.SpeciesEntity

data class ProvinceWaterProfile(
    val plate: Int,
    val name: String,
    val districts: List<String>,
    val authority: String,
    val ph: Double,
    val gh: Double,
    val kh: Double,
    val tds: Int,
    val hardnessLabel: String,
    val note: String
)

enum class TapWaterRisk(val labelTr: String) {
    SUITABLE("Uygun (Doğrudan Uyumlu)"),
    CAUTION("Dikkat (Koşullu / Yumuşatma veya İzleme)"),
    RISKY("Riskli (RO Suyu veya Tampon Önerilir)")
}

data class SpeciesTapWaterMatch(
    val species: SpeciesEntity,
    val risk: TapWaterRisk,
    val reason: String
)

object TurkeyWaterData {
    fun isDeviceOnline(context: Context): Boolean {
        val cm = context.getSystemService(Context.CONNECTIVITY_SERVICE) as? ConnectivityManager ?: return false
        val network = cm.activeNetwork ?: return false
        val caps = cm.getNetworkCapabilities(network) ?: return false
        return caps.hasCapability(NetworkCapabilities.NET_CAPABILITY_INTERNET) &&
            caps.hasCapability(NetworkCapabilities.NET_CAPABILITY_VALIDATED)
    }

    /**
     * Parses a human-readable GH range string like "4-12 dGH" into (min, max).
     */
    private fun parseRange(text: String): Pair<Double, Double>? {
        val regex = Regex("([0-9]+(?:\\.[0-9]+)?)\\s*-\\s*([0-9]+(?:\\.[0-9]+)?)")
        val match = regex.find(text) ?: return null
        val a = match.groupValues[1].toDoubleOrNull() ?: return null
        val b = match.groupValues[2].toDoubleOrNull() ?: return null
        return a to b
    }

    fun evaluateFreshwaterSpecies(
        profile: ProvinceWaterProfile,
        allSpecies: List<SpeciesEntity>
    ): List<SpeciesTapWaterMatch> {
        return allSpecies
            .filter { it.waterSystem == "FRESH" || it.waterSystem == "COLD" }
            .filter { it.category != "PLANT" }
            .map { sp ->
                val phOk = profile.ph in sp.phMin..sp.phMax
                val phIdeal = profile.ph in sp.phIdealMin..sp.phIdealMax
                val ghRange = parseRange(sp.ghRange)
                val ghOk = ghRange == null || (profile.gh in ghRange.first..ghRange.second)
                val ghFar = ghRange != null && (profile.gh < ghRange.first - 3.0 || profile.gh > ghRange.second + 4.0)

                val (risk, reason) = when {
                    (!phOk && (profile.ph < sp.phMin - 0.4 || profile.ph > sp.phMax + 0.4)) || ghFar -> {
                        TapWaterRisk.RISKY to "${profile.name} suyu (pH ${profile.ph}, ${profile.gh.toInt()} dGH) bu türün ideal bandından uzak (${sp.phMin}-${sp.phMax} pH, ${sp.ghRange}). RO suyu veya mineral ayarı gerekir."
                    }
                    !phOk || !ghOk || !phIdeal -> {
                        TapWaterRisk.CAUTION to "Tolere sınırına yakın. Dinlendirme + kademeli alıştırma ve düzenli ölçüm önerilir."
                    }
                    else -> {
                        TapWaterRisk.SUITABLE to "Doğrudan çeşme suyu (klorsuz/dinlendirilmiş) ile uyumlu aralıkta!"
                    }
                }
                SpeciesTapWaterMatch(sp, risk, reason)
            }
            .sortedBy { it.risk.ordinal }
    }

    private fun p(
        plate: Int,
        name: String,
        districts: List<String>,
        authority: String,
        ph: Double,
        gh: Double,
        kh: Double,
        tds: Int,
        note: String = "Bölgesel şebeke referans profili; mevsimsel ve baraj bazlı değişebilir."
    ): ProvinceWaterProfile {
        val hLabel = when {
            gh < 5 -> "Çok Yumuşak"
            gh < 9 -> "Yumuşak"
            gh < 14 -> "Orta Sert"
            gh < 20 -> "Sert"
            else -> "Çok Sert"
        }
        return ProvinceWaterProfile(plate, name, districts, authority, ph, gh, kh, tds, hLabel, note)
    }

    // All 81 provinces of Turkey with representative municipal reference water profiles
    val allProvinces: List<ProvinceWaterProfile> = listOf(
        p(1, "Adana", listOf("Seyhan", "Çukurova", "Yüreğir", "Sarıçam", "Ceyhan"), "ASKİ (Adana)", 7.6, 13.0, 9.0, 265),
        p(2, "Adıyaman", listOf("Merkez", "Kahta", "Besni", "Gölbaşı"), "Adıyaman Belediyesi", 7.8, 15.0, 11.0, 310),
        p(3, "Afyonkarahisar", listOf("Merkez", "Sandıklı", "Bolvadin", "Dinar"), "Afyonkarahisar Belediyesi", 7.9, 17.0, 12.0, 355),
        p(4, "Ağrı", listOf("Merkez", "Doğubayazıt", "Patnos", "Eleşkirt"), "Ağrı Belediyesi", 7.6, 12.0, 8.5, 240),
        p(5, "Amasya", listOf("Merkez", "Merzifon", "Suluova", "Taşova"), "Amasya Belediyesi", 7.7, 13.5, 9.5, 275),
        p(6, "Ankara", listOf("Çankaya", "Keçiören", "Yenimahalle", "Mamak", "Etimesgut", "Sincan"), "ASKİ (Ankara)", 7.6, 11.5, 8.0, 250),
        p(7, "Antalya", listOf("Muratpaşa", "Konyaaltı", "Kepez", "Alanya", "Manavgat"), "ASAT", 7.8, 18.0, 13.0, 370),
        p(8, "Artvin", listOf("Merkez", "Hopa", "Arhavi", "Borçka"), "Artvin Belediyesi", 6.9, 4.5, 3.0, 95),
        p(9, "Aydın", listOf("Efeler", "Kuşadası", "Nazilli", "Söke", "Didim"), "ASKİ (Aydın)", 7.8, 16.0, 11.5, 340),
        p(10, "Balıkesir", listOf("Altıeylül", "Karesi", "Bandırma", "Edremit", "Ayvalık"), "BASKİ", 7.5, 11.0, 7.5, 230),
        p(11, "Bilecik", listOf("Merkez", "Bozüyük", "Osmaneli", "Söğüt"), "Bilecik Belediyesi", 7.6, 12.5, 8.5, 260),
        p(12, "Bingöl", listOf("Merkez", "Genç", "Solhan", "Karlıova"), "Bingöl Belediyesi", 7.4, 9.0, 6.5, 190),
        p(13, "Bitlis", listOf("Merkez", "Tatvan", "Ahlat", "Güroymak"), "Bitlis Belediyesi", 7.5, 10.5, 7.5, 220),
        p(14, "Bolu", listOf("Merkez", "Gerede", "Mudurnu", "Mengen"), "Bolu Belediyesi", 7.3, 8.5, 6.0, 180),
        p(15, "Burdur", listOf("Merkez", "Bucak", "Gölhisar", "Yeşilova"), "Burdur Belediyesi", 7.9, 17.5, 12.5, 360),
        p(16, "Bursa", listOf("Nilüfer", "Osmangazi", "Yıldırım", "İnegöl", "Mudanya"), "BUSKİ", 7.4, 9.5, 6.5, 200),
        p(17, "Çanakkale", listOf("Merkez", "Biga", "Çan", "Gelibolu", "Ayvacık", "Ezine", "Bozcaada", "Gökçeada"), "Çanakkale Belediyesi", 7.4, 9.5, 7.0, 210, "Atikhisar Barajı kaynaklı referans değer; mevsimsel yağışlara göre TDS değişebilir."),
        p(18, "Çankırı", listOf("Merkez", "Çerkeş", "Ilgaz", "Kurşunlu"), "Çankırı Belediyesi", 7.9, 16.5, 11.5, 350),
        p(19, "Çorum", listOf("Merkez", "Sungurlu", "Osmancık", "İskilip"), "Çorum Belediyesi", 7.7, 13.0, 9.0, 275),
        p(20, "Denizli", listOf("Pamukkale", "Merkezefendi", "Çivril", "Acıpayam"), "DESKİ", 7.9, 18.5, 13.0, 390),
        p(21, "Diyarbakır", listOf("Bağlar", "Kayapınar", "Yenişehir", "Sur", "Ergani"), "DİSKİ", 7.6, 12.0, 8.5, 255),
        p(22, "Edirne", listOf("Merkez", "Keşan", "Uzunköprü", "İpsala"), "Edirne Belediyesi", 7.6, 13.0, 9.0, 280),
        p(23, "Elazığ", listOf("Merkez", "Kovancılar", "Karakoçan", "Palu"), "Elazığ Belediyesi", 7.8, 14.5, 10.0, 305),
        p(24, "Erzincan", listOf("Merkez", "Tercan", "Üzümlü", "Refahiye"), "Erzincan Belediyesi", 7.5, 11.5, 8.0, 235),
        p(25, "Erzurum", listOf("Yakutiye", "Palandöken", "Aziziye", "Oltu"), "ESKİ", 7.4, 9.5, 6.5, 195),
        p(26, "Eskişehir", listOf("Odunpazarı", "Tepebaşı", "Sivrihisar", "Çifteler"), "ESKİ (Eskişehir)", 7.7, 14.0, 10.0, 300),
        p(27, "Gaziantep", listOf("Şahinbey", "Şehitkamil", "Nizip", "İslahiye"), "GASKİ", 7.8, 15.5, 11.0, 330),
        p(28, "Giresun", listOf("Merkez", "Bulancak", "Espiye", "Tirebolu"), "Giresun Belediyesi", 7.0, 5.0, 3.5, 110),
        p(29, "Gümüşhane", listOf("Merkez", "Kelkit", "Şiran", "Torul"), "Gümüşhane Belediyesi", 7.3, 8.0, 5.5, 170),
        p(30, "Hakkâri", listOf("Merkez", "Yüksekova", "Şemdinli", "Çukurca"), "Hakkâri Belediyesi", 7.6, 11.5, 8.0, 240),
        p(31, "Hatay", listOf("Antakya", "İskenderun", "Defne", "Samandağ"), "HATSU", 7.7, 14.5, 10.5, 315),
        p(32, "Isparta", listOf("Merkez", "Yalvaç", "Eğirdir", "Şarkikaraağaç"), "Isparta Belediyesi", 7.7, 13.5, 9.5, 285),
        p(33, "Mersin", listOf("Mezitli", "Yenişehir", "Toroslar", "Tarsus", "Silifke"), "MESKİ", 7.8, 16.5, 11.5, 345),
        p(34, "İstanbul", listOf("Kadıköy", "Beşiktaş", "Üsküdar", "Bakırköy", "Fatih", "Pendik", "Beylikdüzü", "Esenyurt"), "İSKİ", 7.5, 11.0, 7.5, 240),
        p(35, "İzmir", listOf("Konak", "Karşıyaka", "Bornova", "Buca", "Çeşme", "Urla", "Torbalı"), "İZSU", 7.8, 16.0, 11.0, 355),
        p(36, "Kars", listOf("Merkez", "Kağızman", "Sarıkamış", "Selim"), "Kars Belediyesi", 7.4, 9.5, 6.5, 200),
        p(37, "Kastamonu", listOf("Merkez", "Tosya", "Taşköprü", "İnebolu"), "Kastamonu Belediyesi", 7.5, 10.5, 7.0, 220),
        p(38, "Kayseri", listOf("Melikgazi", "Kocasinan", "Talas", "Develi"), "KASKİ", 7.6, 12.0, 8.5, 255),
        p(39, "Kırklareli", listOf("Merkez", "Lüleburgaz", "Babaeski", "Vize"), "Kırklareli Belediyesi", 7.6, 12.5, 8.5, 265),
        p(40, "Kırşehir", listOf("Merkez", "Kaman", "Mucur", "Çiçekdağı"), "Kırşehir Belediyesi", 7.9, 17.0, 12.0, 360),
        p(41, "Kocaeli", listOf("İzmit", "Gebze", "Darıca", "Gölcük", "Körfez"), "İSU", 7.3, 8.5, 6.0, 185),
        p(42, "Konya", listOf("Selçuklu", "Meram", "Karatay", "Ereğli", "Akşehir"), "KOSKİ", 8.0, 20.0, 14.0, 420),
        p(43, "Kütahya", listOf("Merkez", "Tavşanlı", "Simav", "Gediz"), "Kütahya Belediyesi", 7.6, 12.0, 8.5, 255),
        p(44, "Malatya", listOf("Battalgazi", "Yeşilyurt", "Doğanşehir", "Darende"), "MASKİ (Malatya)", 7.7, 13.0, 9.0, 275),
        p(45, "Manisa", listOf("Yunusemre", "Şehzadeler", "Akhisar", "Turgutlu", "Salihli"), "MASKİ (Manisa)", 7.8, 16.5, 11.5, 355),
        p(46, "Kahramanmaraş", listOf("Onikişubat", "Dulkadiroğlu", "Elbistan", "Afşin"), "KASKİ (Maraş)", 7.7, 13.5, 9.5, 280),
        p(47, "Mardin", listOf("Artuklu", "Kızıltepe", "Midyat", "Nusaybin"), "MARSU", 7.9, 17.5, 12.5, 370),
        p(48, "Muğla", listOf("Menteşe", "Bodrum", "Fethiye", "Marmaris", "Milas"), "MUSKİ", 7.8, 17.0, 12.0, 365),
        p(49, "Muş", listOf("Merkez", "Bulanık", "Malazgirt", "Varto"), "Muş Belediyesi", 7.5, 10.5, 7.5, 220),
        p(50, "Nevşehir", listOf("Merkez", "Ürgüp", "Avanos", "Kozaklı"), "Nevşehir Belediyesi", 7.8, 15.0, 10.5, 320),
        p(51, "Niğde", listOf("Merkez", "Bor", "Çiftlik", "Ulukışla"), "Niğde Belediyesi", 7.8, 15.5, 11.0, 330),
        p(52, "Ordu", listOf("Altınordu", "Ünye", "Fatsa", "Perşembe"), "OSKİ", 7.0, 5.5, 3.8, 120),
        p(53, "Rize", listOf("Merkez", "Çayeli", "Ardeşen", "Pazar"), "Rize Belediyesi", 6.8, 3.5, 2.5, 80, "Türkiye'nin en yumuşak kaynak sularından biridir; Discus ve Caridina için elverişlidir."),
        p(54, "Sakarya", listOf("Adapazarı", "Serdivan", "Erenler", "Hendek", "Sapanca"), "SASKİ (Sakarya)", 7.3, 8.0, 5.5, 175),
        p(55, "Samsun", listOf("Atakum", "İlkadım", "Canik", "Bafra", "Çarşamba"), "SASKİ (Samsun)", 7.4, 9.5, 6.5, 200),
        p(56, "Siirt", listOf("Merkez", "Kurtalan", "Pervari", "Baykan"), "Siirt Belediyesi", 7.8, 15.0, 10.5, 320),
        p(57, "Sinop", listOf("Merkez", "Boyabat", "Ayancık", "Gerze"), "Sinop Belediyesi", 7.5, 10.0, 7.0, 215),
        p(58, "Sivas", listOf("Merkez", "Şarkışla", "Suşehri", "Zara"), "Sivas Belediyesi", 7.8, 16.0, 11.5, 340),
        p(59, "Tekirdağ", listOf("Süleymanpaşa", "Çorlu", "Çerkezköy", "Kapaklı"), "TESKİ", 7.7, 13.5, 9.5, 290),
        p(60, "Tokat", listOf("Merkez", "Erbaa", "Turhal", "Niksar"), "Tokat Belediyesi", 7.6, 12.5, 8.5, 260),
        p(61, "Trabzon", listOf("Ortahisar", "Akçaabat", "Of", "Araklı"), "TİSKİ", 6.9, 4.5, 3.0, 95),
        p(62, "Tunceli", listOf("Merkez", "Pertek", "Hozat", "Ovacık"), "Tunceli Belediyesi", 7.3, 7.5, 5.0, 155),
        p(63, "Şanlıurfa", listOf("Haliliye", "Eyyübiye", "Karaköprü", "Siverek", "Viranşehir"), "ŞUSKİ", 7.8, 15.5, 11.0, 325),
        p(64, "Uşak", listOf("Merkez", "Banaz", "Eşme", "Sivaslı"), "Uşak Belediyesi", 7.7, 14.0, 10.0, 295),
        p(65, "Van", listOf("İpekyolu", "Tuşba", "Edremit", "Erciş"), "VASKİ", 7.8, 14.5, 10.0, 310),
        p(66, "Yozgat", listOf("Merkez", "Sorgun", "Yerköy", "Akdağmadeni"), "Yozgat Belediyesi", 7.8, 15.0, 10.5, 320),
        p(67, "Zonguldak", listOf("Merkez", "Ereğli", "Çaycuma", "Devrek"), "Zonguldak Belediyesi", 7.4, 9.5, 6.5, 200),
        p(68, "Aksaray", listOf("Merkez", "Ortaköy", "Eskil", "Gülağaç"), "Aksaray Belediyesi", 7.9, 17.5, 12.5, 375),
        p(69, "Bayburt", listOf("Merkez", "Aydıntepe", "Demirözü"), "Bayburt Belediyesi", 7.4, 9.0, 6.0, 185),
        p(70, "Karaman", listOf("Merkez", "Ermenek", "Sarıveliler"), "Karaman Belediyesi", 7.9, 18.0, 13.0, 385),
        p(71, "Kırıkkale", listOf("Merkez", "Yahşihan", "Keskin", "Delice"), "Kırıkkale Belediyesi", 7.7, 13.0, 9.0, 275),
        p(72, "Batman", listOf("Merkez", "Kozluk", "Sason", "Beşiri"), "Batman Belediyesi", 7.8, 15.0, 10.5, 315),
        p(73, "Şırnak", listOf("Merkez", "Cizre", "Silopi", "İdil"), "Şırnak Belediyesi", 7.8, 15.5, 11.0, 330),
        p(74, "Bartın", listOf("Merkez", "Amasra", "Ulus", "Kurucaşile"), "Bartın Belediyesi", 7.3, 8.5, 6.0, 180),
        p(75, "Ardahan", listOf("Merkez", "Göle", "Çıldır", "Hanak"), "Ardahan Belediyesi", 7.3, 8.0, 5.5, 165),
        p(76, "Iğdır", listOf("Merkez", "Tuzluca", "Aralık", "Karakoyunlu"), "Iğdır Belediyesi", 7.7, 13.5, 9.5, 285),
        p(77, "Yalova", listOf("Merkez", "Çınarcık", "Çiftlikköy", "Altınova"), "Yalova Belediyesi", 7.4, 9.0, 6.5, 195),
        p(78, "Karabük", listOf("Merkez", "Safranbolu", "Yenice", "Eskipazar"), "Karabük Belediyesi", 7.6, 12.0, 8.5, 250),
        p(79, "Kilis", listOf("Merkez", "Musabeyli", "Elbeyli", "Polateli"), "Kilis Belediyesi", 7.8, 15.5, 11.0, 325),
        p(80, "Osmaniye", listOf("Merkez", "Kadirli", "Düziçi", "Bahçe"), "Osmaniye Belediyesi", 7.7, 14.0, 9.5, 295),
        p(81, "Düzce", listOf("Merkez", "Akçakoca", "Cumayeri", "Gölyaka"), "Düzce Belediyesi", 7.3, 8.0, 5.5, 175)
    )
}
