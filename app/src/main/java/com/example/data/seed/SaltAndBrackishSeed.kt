package com.example.data.seed

import com.example.data.local.SpeciesEntity

object SaltAndBrackishSeed {
    fun getAll(): List<SpeciesEntity> = listOf(
        // PALYAÇO BALIKLARI
        fishSpecies(
            "clown_ocellaris", "Ocellaris Palyaço", "Ocellaris Clownfish", "Amphiprion ocellaris", "Pomacentridae", "SALT", "Palyaço balıkları",
            "Hint-Batı Pasifik", "Mercan resifleri ve deniz anemonları",
            Triple(24.0, 25.5, 27.0), Triple(8.0, 8.2, 8.4), "dKH: 8-11", "8-11 dKH", "RO/DI + Deniz Tuzu",
            salinityRange = 33.0 to 36.0, salinityNote = "Tam deniz suyu: 34-35 ppt (1.024-1.026 SG).",
            sizeCm = 9.0, lifespan = "10-15 yıl", level = "Orta", temperament = "Barışçıl", aggression = 2,
            schoolMin = 2, minLiters = 75, recLiters = 110, dietType = "HEPÇİL",
            foods = "Deniz balığı granülü, mysis karides, spirulina", difficulty = "KOLAY",
            sourceName = "ReefBase & FishBase", sourceUrl = "https://www.fishbase.se",
            substrate = "Aragonit mercan kumu", decor = "Canlı kaya, opsiyonel Bubble-tip anemon",
            flowNeed = "Orta dalga akıntısı", lighting = "Resif LED (anemon varsa yüksek PAR)",
            goodMates = "Royal Gramma, Firefish, Banggai Cardinal, Cleaner Shrimp", badMates = "Lionfish, büyük Triggerfish, agresif Maroon palyaço"
        ),
        fishSpecies(
            "clown_percula", "Percula Palyaço", "Percula Clownfish", "Amphiprion percula", "Pomacentridae", "SALT", "Palyaço balıkları",
            "Büyük Set Resifi, Melanezya", "Sığ mercan resifleri",
            Triple(24.0, 25.5, 27.0), Triple(8.0, 8.2, 8.4), "dKH: 8-11", "8-11 dKH", "RO/DI + Deniz Tuzu",
            salinityRange = 33.0 to 36.0, salinityNote = "34-35 ppt (1.025 SG ideal).",
            sizeCm = 8.0, lifespan = "10-14 yıl", level = "Orta", temperament = "Barışçıl", aggression = 2,
            schoolMin = 2, minLiters = 75, recLiters = 110, dietType = "HEPÇİL",
            foods = "Mysis, deniz granülü, zenginleştirilmiş artemia", difficulty = "KOLAY",
            goodMates = "Gobiler, Chromis, mercanlar", badMates = "Aynı tankta farklı tür palyaçolar"
        ),
        fishSpecies(
            "clown_tomato", "Tomato Palyaço", "Tomato Clownfish", "Amphiprion frenatus", "Pomacentridae", "SALT", "Palyaço balıkları",
            "Batı Pasifik", "Lagünler ve dış resif yamaçları",
            Triple(24.0, 25.5, 27.5), Triple(8.0, 8.2, 8.4), "dKH: 8-11", "8-11 dKH", "RO/DI + Deniz Tuzu",
            salinityRange = 33.0 to 36.0, salinityNote = "34-35 ppt (1.024-1.026 SG).",
            sizeCm = 13.0, lifespan = "10-15 yıl", level = "Orta", temperament = "Bölgeci", aggression = 4,
            schoolMin = 2, minLiters = 120, recLiters = 160, dietType = "HEPÇİL",
            foods = "Deniz peleti, mysis, alg bazlı pul", difficulty = "KOLAY",
            goodMates = "Dayanıklı tangler, Wrasse türleri", badMates = "Diğer palyaçolar ve çok utangaç Firefish"
        ),
        fishSpecies(
            "clown_maroon", "Maroon Palyaço", "Maroon Clownfish", "Premnas biaculeatus", "Pomacentridae", "SALT", "Palyaço balıkları",
            "Hint-Avustralya Takımadaları", "Anemonlu kıyı resifleri",
            Triple(24.0, 25.5, 27.5), Triple(8.0, 8.2, 8.4), "dKH: 8-11", "8-11 dKH", "RO/DI + Deniz Tuzu",
            salinityRange = 33.0 to 36.0, salinityNote = "35 ppt (1.025 SG).",
            sizeCm = 16.0, lifespan = "12-18 yıl", level = "Orta", temperament = "Agresif", aggression = 4,
            schoolMin = 1, minLiters = 150, recLiters = 200, dietType = "HEPÇİL",
            foods = "Etçil deniz granülü, mysis, nori alg", difficulty = "ORTA",
            goodMates = "Kendini savunabilen deniz balıkları", badMates = "Küçük utangaç balıklar, diğer palyaçolar"
        ),
        // TANG VE CERRAH BALIKLARI
        fishSpecies(
            "blue_tang", "Blue Tang (Regal)", "Regal Blue Tang", "Paracanthurus hepatus", "Acanthuridae", "SALT", "Tang ve cerrah",
            "Hint-Pasifik", "Akıntılı dış resif yamaçları",
            Triple(24.0, 25.5, 27.0), Triple(8.1, 8.2, 8.4), "dKH: 8-11", "8-11 dKH", "RO/DI + Deniz Tuzu",
            salinityRange = 34.0 to 36.0, salinityNote = "35 ppt (1.025-1.026 SG).",
            sizeCm = 30.0, lifespan = "15-20 yıl", level = "Orta", temperament = "Yarı agresif", aggression = 3,
            schoolMin = 1, minLiters = 450, recLiters = 650, dietType = "OTÇUL",
            foods = "Nori deniz yosunu (günlük), spirulina, mysis", difficulty = "ORTA",
            flowNeed = "Güçlü dalga akıntısı (20-30x hacim/saat)",
            diseases = "Deniz beyaz beneği (Cryptocaryon irritans) konusunda çok hassas!",
            goodMates = "Palyaço, Chromis, Reef-safe wrasse", badMates = "Nano/küçük tanklar, diğer agresif mavi tangler"
        ),
        fishSpecies(
            "yellow_tang", "Yellow Tang", "Yellow Tang", "Zebrasoma flavescens", "Acanthuridae", "SALT", "Tang ve cerrah",
            "Hawaii & Pasifik", "Alg zengini sığ resif düzlükleri",
            Triple(24.0, 25.5, 27.0), Triple(8.1, 8.2, 8.4), "dKH: 8-11", "8-11 dKH", "RO/DI + Deniz Tuzu",
            salinityRange = 34.0 to 36.0, salinityNote = "35 ppt (1.025 SG).",
            sizeCm = 20.0, lifespan = "15-25 yıl", level = "Orta", temperament = "Yarı agresif", aggression = 3,
            schoolMin = 1, minLiters = 350, recLiters = 450, dietType = "OTÇUL",
            foods = "Nori yosunu, spirulina peleti, mysis", difficulty = "ORTA",
            goodMates = "Kardinal, Goby, Palyaço", badMates = "Aynı vücut formundaki Zebrasoma türleri"
        ),
        fishSpecies(
            "kole_tang", "Kole Tang", "Kole Yellow Eye Tang", "Ctenochaetus strigosus", "Acanthuridae", "SALT", "Tang ve cerrah",
            "Hawaii", "Canlı kaya ve alg yüzeyleri",
            Triple(24.0, 25.5, 27.0), Triple(8.1, 8.2, 8.4), "dKH: 8-11", "8-11 dKH", "RO/DI + Deniz Tuzu",
            salinityRange = 34.0 to 36.0, salinityNote = "35 ppt (1.025 SG).",
            sizeCm = 18.0, lifespan = "12-18 yıl", level = "Orta / Alt", temperament = "Barışçıl", aggression = 2,
            schoolMin = 1, minLiters = 260, recLiters = 350, dietType = "OTÇUL",
            foods = "Biyofilm alg, nori, spirulina", difficulty = "ORTA",
            goodMates = "Neredeyse tüm resif balıkları", badMates = "Yeni kurulmuş algsiz sistemler"
        ),
        fishSpecies(
            "sailfin_tang", "Sailfin Tang", "Sailfin Tang", "Zebrasoma velifer", "Acanthuridae", "SALT", "Tang ve cerrah",
            "Hint-Pasifik", "Geniş lagün ve mercan bahçeleri",
            Triple(24.0, 25.5, 27.0), Triple(8.1, 8.2, 8.4), "dKH: 8-11", "8-11 dKH", "RO/DI + Deniz Tuzu",
            salinityRange = 34.0 to 36.0, salinityNote = "35 ppt (1.025 SG).",
            sizeCm = 38.0, lifespan = "15-20 yıl", level = "Orta", temperament = "Yarı agresif", aggression = 3,
            schoolMin = 1, minLiters = 600, recLiters = 800, dietType = "OTÇUL",
            foods = "Nori, yeşil alg peleti, mysis", difficulty = "ORTA",
            goodMates = "Büyük resif balıkları", badMates = "Dar tanklar"
        ),
        // GOBİLER VE BLENNİLER
        fishSpecies(
            "watchman_goby", "Watchman Goby", "Yellow Watchman Goby", "Cryptocentrus cinctus", "Gobiidae", "SALT", "Gobiler ve blenniler",
            "Batı Pasifik", "Kumluk resif tabanı (Pistol karidesle simbiyoz)",
            Triple(24.0, 25.5, 27.5), Triple(8.0, 8.2, 8.4), "dKH: 8-11", "8-11 dKH", "RO/DI + Deniz Tuzu",
            salinityRange = 33.0 to 36.0, salinityNote = "35 ppt (1.025 SG).",
            sizeCm = 10.0, lifespan = "6-10 yıl", level = "Alt", temperament = "Barışçıl", aggression = 1,
            schoolMin = 1, minLiters = 60, recLiters = 90, dietType = "ETÇİL",
            foods = "Mysis, artemia, batan deniz peleti", difficulty = "KOLAY",
            goodMates = "Pistol karides, Palyaço, Firefish", badMates = "Saldırgan dip avcıları (kapak önerilir)"
        ),
        fishSpecies(
            "firefish", "Firefish", "Firefish Goby", "Nemateleotris magnifica", "Microdesmidae", "SALT", "Gobiler ve blenniler",
            "Hint-Pasifik", "Kaya oyukları çevresi açık su",
            Triple(24.0, 25.5, 27.0), Triple(8.0, 8.2, 8.4), "dKH: 8-11", "8-11 dKH", "RO/DI + Deniz Tuzu",
            salinityRange = 34.0 to 36.0, salinityNote = "35 ppt (1.025 SG).",
            sizeCm = 7.5, lifespan = "3-5 yıl", level = "Orta", temperament = "Barışçıl", aggression = 1,
            schoolMin = 1, minLiters = 60, recLiters = 90, dietType = "ETÇİL",
            foods = "Mysis, cyclops, mikro deniz peleti", difficulty = "KOLAY",
            goodMates = "Banggai Cardinal, Ocellaris, Royal Gramma", badMates = "Agresif balıklar (sıçar/zıplar, file kapak şart!)"
        ),
        fishSpecies(
            "clown_goby", "Clown Goby", "Yellow Clown Goby", "Gobiodon okinawae", "Gobiidae", "SALT", "Gobiler ve blenniler",
            "Batı Pasifik", "Acropora dalları arası",
            Triple(24.0, 25.5, 27.0), Triple(8.0, 8.2, 8.4), "dKH: 8-11", "8-11 dKH", "RO/DI + Deniz Tuzu",
            salinityRange = 34.0 to 36.0, salinityNote = "35 ppt (1.025 SG).",
            sizeCm = 3.5, lifespan = "3-5 yıl", level = "Orta", temperament = "Barışçıl", aggression = 1,
            schoolMin = 1, minLiters = 40, recLiters = 60, dietType = "ETÇİL",
            foods = "Cyclops, mikro mysis, nano pelet", difficulty = "KOLAY",
            goodMates = "Nano resif sakinleri", badMates = "Hassas SPS mercanlarını yumurtlama için tahriş edebilir"
        ),
        fishSpecies(
            "lawnmower_blenny", "Blenny (Lawnmower)", "Lawnmower Blenny", "Salarias fasciatus", "Blenniidae", "SALT", "Gobiler ve blenniler",
            "Hint-Pasifik", "Alg zengini sığ kayalık resifler",
            Triple(24.0, 25.5, 27.5), Triple(8.0, 8.2, 8.4), "dKH: 8-11", "8-11 dKH", "RO/DI + Deniz Tuzu",
            salinityRange = 34.0 to 36.0, salinityNote = "35 ppt (1.025 SG).",
            sizeCm = 13.0, lifespan = "5-8 yıl", level = "Alt", temperament = "Barışçıl", aggression = 2,
            schoolMin = 1, minLiters = 110, recLiters = 150, dietType = "OTÇUL",
            foods = "Doğal mikroalg, nori, spirulina wafer", difficulty = "KOLAY",
            goodMates = "Çoğu resif balığı", badMates = "Benzer formlu blenniler"
        ),
        // DENİZ MELEK BALIKLARI & DİĞERLERİ
        fishSpecies(
            "flame_angel", "Flame Angelfish", "Flame Angelfish", "Centropyge loriculus", "Pomacanthidae", "SALT", "Deniz melek balıkları",
            "Orta ve Batı Pasifik", "Mercan zengin lagün ve resif yamaçları",
            Triple(24.0, 25.5, 27.0), Triple(8.1, 8.2, 8.4), "dKH: 8-11", "8-11 dKH", "RO/DI + Deniz Tuzu",
            salinityRange = 34.0 to 36.0, salinityNote = "35 ppt (1.025 SG).",
            sizeCm = 10.0, lifespan = "7-12 yıl", level = "Orta", temperament = "Yarı agresif", aggression = 3,
            schoolMin = 1, minLiters = 200, recLiters = 280, dietType = "HEPÇİL",
            foods = "Spirulina, mysis, sünger içerikli melek yemi", difficulty = "ORTA",
            goodMates = "FOWLR ve dayanıklı balıklar", badMates = "LPS mercan ve midyeleri tırtıklama riski vardır!"
        ),
        fishSpecies(
            "coral_beauty", "Coral Beauty", "Coral Beauty Angelfish", "Centropyge bispinosa", "Pomacanthidae", "SALT", "Deniz melek balıkları",
            "Hint-Pasifik", "Dış resif yamaçları ve mağaralar",
            Triple(24.0, 25.5, 27.0), Triple(8.1, 8.2, 8.4), "dKH: 8-11", "8-11 dKH", "RO/DI + Deniz Tuzu",
            salinityRange = 34.0 to 36.0, salinityNote = "35 ppt (1.025 SG).",
            sizeCm = 10.0, lifespan = "8-12 yıl", level = "Orta", temperament = "Yarı agresif", aggression = 2,
            schoolMin = 1, minLiters = 180, recLiters = 240, dietType = "HEPÇİL",
            foods = "Nori, spirulina, mysis, dondurulmuş melek yemi", difficulty = "ORTA",
            goodMates = "Tangler, Palyaço, Cardinal", badMates = "Diğer cüce melekler (saldırganlık riski)"
        ),
        fishSpecies(
            "royal_gramma", "Royal Gramma", "Royal Gramma", "Gramma loreto", "Grammatidae", "SALT", "Diğer deniz balıkları",
            "Karayipler", "Mercan mağara girişleri",
            Triple(24.0, 25.5, 27.0), Triple(8.0, 8.2, 8.4), "dKH: 8-11", "8-11 dKH", "RO/DI + Deniz Tuzu",
            salinityRange = 34.0 to 36.0, salinityNote = "35 ppt (1.025 SG).",
            sizeCm = 8.0, lifespan = "5-8 yıl", level = "Orta", temperament = "Barışçıl", aggression = 2,
            schoolMin = 1, minLiters = 100, recLiters = 140, dietType = "ETÇİL",
            foods = "Mysis, artemia, deniz granülü", difficulty = "KOLAY",
            goodMates = "Resif güvenli hemen tüm balıklar", badMates = "Agresif dottyback türleri"
        ),
        fishSpecies(
            "banggai_cardinal", "Banggai Cardinalfish", "Banggai Cardinalfish", "Pterapogon kauderni", "Apogonidae", "SALT", "Diğer deniz balıkları",
            "Banggai Adaları (Endonezya)", "Sığ deniz çayırları ve kestane çevresi",
            Triple(24.0, 25.5, 27.0), Triple(8.1, 8.2, 8.4), "dKH: 8-11", "8-11 dKH", "RO/DI + Deniz Tuzu",
            salinityRange = 34.0 to 36.0, salinityNote = "35 ppt (1.025 SG).",
            sizeCm = 8.0, lifespan = "4-6 yıl", level = "Orta", temperament = "Barışçıl", aggression = 1,
            schoolMin = 2, minLiters = 90, recLiters = 120, dietType = "ETÇİL",
            foods = "Mysis, zenginleştirilmiş artemia (çoğu kuru yem almaz)", difficulty = "KOLAY",
            goodMates = "Palyaço, Firefish, Goby, Mercanlar", badMates = "Büyük hızlı avcılar"
        ),
        fishSpecies(
            "chromis_green", "Green Chromis", "Blue-Green Chromis", "Chromis viridis", "Pomacentridae", "SALT", "Diğer deniz balıkları",
            "Hint-Pasifik", "Dallanmış SPS mercanlar çevresi",
            Triple(24.0, 25.5, 27.5), Triple(8.0, 8.2, 8.4), "dKH: 8-11", "8-11 dKH", "RO/DI + Deniz Tuzu",
            salinityRange = 34.0 to 36.0, salinityNote = "35 ppt (1.025 SG).",
            sizeCm = 9.0, lifespan = "5-8 yıl", level = "Üst / Orta", temperament = "Barışçıl", aggression = 1,
            schoolMin = 5, minLiters = 120, recLiters = 200, dietType = "HEPÇİL",
            foods = "Mikro deniz granülü, mysis, pul yem", difficulty = "KOLAY",
            goodMates = "Tüm barışçıl resif sakinleri", badMates = "Büyük avcılar (Lionfish)"
        ),
        fishSpecies(
            "mandarinfish", "Mandarinfish", "Green Mandarin Dragonet", "Synchiropus splendidus", "Callionymidae", "SALT", "Diğer deniz balıkları",
            "Batı Pasifik", "Canlı kaya ve kum tabanlı lagünler",
            Triple(24.0, 25.5, 27.0), Triple(8.1, 8.2, 8.4), "dKH: 8-11", "8-11 dKH", "RO/DI + Deniz Tuzu",
            salinityRange = 34.0 to 36.0, salinityNote = "35 ppt (1.025 SG).",
            sizeCm = 7.0, lifespan = "6-10 yıl", level = "Alt", temperament = "Barışçıl", aggression = 1,
            schoolMin = 1, minLiters = 200, recLiters = 300, dietType = "ETÇİL",
            foods = "Sürekli canlı kopepod popülasyonu (refugium önerilir)", difficulty = "UZMAN",
            goodMates = "Sakin resif balıkları", badMates = "Kopepod yiyen hızlı Wrasse ve yeni tanklar (açlık riski!)"
        ),
        fishSpecies(
            "foxface", "Foxface", "Foxface Rabbitfish", "Siganus vulpinus", "Siganidae", "SALT", "Diğer deniz balıkları",
            "Batı Pasifik", "Mercan zengin sığ resifler",
            Triple(24.0, 25.5, 27.0), Triple(8.0, 8.2, 8.4), "dKH: 8-11", "8-11 dKH", "RO/DI + Deniz Tuzu",
            salinityRange = 34.0 to 36.0, salinityNote = "35 ppt (1.025 SG).",
            sizeCm = 24.0, lifespan = "10-15 yıl", level = "Orta", temperament = "Barışçıl", aggression = 2,
            schoolMin = 1, minLiters = 350, recLiters = 450, dietType = "OTÇUL",
            foods = "Nori yosunu, spirulina peleti, mysis", difficulty = "ORTA",
            goodMates = "Tangler, Palyaço, Wrasse", badMates = "Zehirli sırt dikenleri vardır; elle temas etmeyin!"
        ),
        fishSpecies(
            "lionfish", "Lionfish", "Volitan Lionfish", "Pterois volitans", "Scorpaenidae", "SALT", "Diğer deniz balıkları",
            "Hint-Pasifik", "Kaya oyukları ve resif çıkıntıları",
            Triple(24.0, 25.5, 27.0), Triple(8.0, 8.2, 8.4), "dKH: 8-11", "8-11 dKH", "RO/DI + Deniz Tuzu",
            salinityRange = 33.0 to 36.0, salinityNote = "34-35 ppt (1.024 SG).",
            sizeCm = 35.0, lifespan = "10-15 yıl", level = "Orta", temperament = "Agresif", aggression = 4,
            schoolMin = 1, minLiters = 400, recLiters = 550, dietType = "ETÇİL",
            foods = "Canlı/dondurulmuş karides, balık parçaları", difficulty = "ZOR",
            goodMates = "Sadece kendisinden büyük sakin avcılar (FOWLR)", badMates = "Küçük balıklar ve karidesler (hemen yutar; zehirli diken!)",
            legalStatus = "Yüksek İstilacı Riski — Önerilmez",
            legalNote = "Pterois türleri Türkiye denizlerinde istilacı olarak izlenmektedir; 33175 sayılı Resmî Gazete (21.02.2026) kapsamında güncel UİST ek listesi kontrol edilmeden bulundurulmamalı/önerilmemelidir."
        ),
        // ACI SU BALIKLARI
        fishSpecies(
            "figure8_puffer", "Figure 8 Puffer", "Figure 8 Puffer", "Dichotomyctodon ocellatus", "Tetraodontidae", "BRACKISH", "Acı su balıkları",
            "Güneydoğu Asya", "Nehir ağızları ve mangrov kanalları",
            Triple(24.0, 26.0, 28.0), Triple(7.6, 8.0, 8.4), "8-18 dGH", "6-12 dKH", "Hafif acı su",
            salinityRange = 5.0 to 10.0, salinityNote = "Hafif acı su: 1.005-1.008 SG (5-10 ppt). Deniz tuzu kullanın, sofra tuzu KULLANMAYIN.",
            sizeCm = 8.0, lifespan = "10-15 yıl", level = "Orta", temperament = "Bölgeci", aggression = 4,
            schoolMin = 1, minLiters = 60, recLiters = 90, dietType = "ETÇİL",
            foods = "Kabuklu salyangoz (diş törpüleme), dondurulmuş kan kurdu, karides", difficulty = "ORTA",
            goodMates = "Bumblebee goby (dikkatli gözlemle)", badMates = "Tatlı su canlıları, yüzgeçli balıklar"
        ),
        fishSpecies(
            "gsp_puffer", "Green Spotted Puffer", "Green Spotted Puffer", "Dichotomyctodon nigroviridis", "Tetraodontidae", "BRACKISH", "Acı su balıkları",
            "Güneydoğu Asya", "Yavru: acı su; Yetişkin: yüksek acı/tam deniz",
            Triple(24.0, 26.0, 28.0), Triple(7.8, 8.2, 8.5), "10-25 dGH", "8-14 dKH", "Değişken tuzluluk",
            salinityRange = 10.0 to 32.0, salinityNote = "Büyüdükçe artar: Yavru 1.008-1.012 SG → Yetişkin 1.018-1.024 SG.",
            sizeCm = 17.0, lifespan = "10-15 yıl", level = "Orta", temperament = "Agresif", aggression = 5,
            schoolMin = 1, minLiters = 120, recLiters = 180, dietType = "ETÇİL",
            foods = "Salyangoz, midye, karides (sert kabuk şart)", difficulty = "ZOR",
            goodMates = "Tür akvaryumu (tek birey)", badMates = "Hemen hemen tüm balıklar ve omurgasızlar"
        ),
        fishSpecies(
            "bumblebee_goby", "Bumblebee Goby", "Bumblebee Goby", "Brachygobius doriae", "Gobiidae", "BRACKISH", "Acı su balıkları",
            "Borneo, Malezya, Tayland", "Sakin mangrov ve nehir ağzı dipleri",
            Triple(24.0, 26.0, 28.0), Triple(7.2, 7.8, 8.3), "8-18 dGH", "5-10 dKH", "Hafif acı su",
            salinityRange = 3.0 to 10.0, salinityNote = "Hafif acı su: 1.003-1.008 SG (3-10 ppt).",
            sizeCm = 4.0, lifespan = "3-5 yıl", level = "Alt", temperament = "Barışçıl", aggression = 2,
            schoolMin = 4, minLiters = 40, recLiters = 60, dietType = "ETÇİL",
            foods = "Canlı/dondurulmuş artemia, kan kurdu, su piresi", difficulty = "ORTA",
            goodMates = "Figure 8 Puffer (risk gözlemi ile), Molly", badMates = "Hızlı yem kapan büyük balıklar"
        ),
        fishSpecies(
            "archerfish", "Archerfish (Okçu Balık)", "Banded Archerfish", "Toxotes jaculatrix", "Toxotidae", "BRACKISH", "Acı su balıkları",
            "Hint-Pasifik Mangrovları", "Kıyı nehir ağızları ve bitki sarkan sular",
            Triple(25.0, 27.0, 30.0), Triple(7.5, 8.0, 8.4), "10-20 dGH", "8-12 dKH", "Orta-yüksek acı su",
            salinityRange = 10.0 to 25.0, salinityNote = "Yavru 1.008 SG → Yetişkin 1.015-1.022 SG.",
            sizeCm = 25.0, lifespan = "8-12 yıl", level = "Üst", temperament = "Yarı agresif", aggression = 3,
            schoolMin = 4, minLiters = 300, recLiters = 450, dietType = "ETÇİL",
            foods = "Cırcır böceği, yüzen pelet, karides", difficulty = "ZOR",
            goodMates = "Scat, Mono", badMates = "Küçük balıklar (ağza sığarsa avlar)"
        ),
        fishSpecies(
            "scat", "Scat", "Green Scat", "Scatophagus argus", "Scatophagidae", "BRACKISH", "Acı su balıkları",
            "Hint-Pasifik", "Limanlar ve acı su nehir ağızları",
            Triple(23.0, 26.0, 28.0), Triple(7.5, 8.1, 8.4), "10-25 dGH", "8-14 dKH", "Değişken tuzluluk",
            salinityRange = 10.0 to 30.0, salinityNote = "Yetişkinde 1.015-1.024 SG.",
            sizeCm = 30.0, lifespan = "12-18 yıl", level = "Orta", temperament = "Barışçıl", aggression = 2,
            schoolMin = 3, minLiters = 350, recLiters = 500, dietType = "OTÇUL",
            foods = "Alg, ıspanak, bezelye, spirulina, mysis", difficulty = "ORTA",
            goodMates = "Mono, Archerfish", badMates = "Bitkili akvaryum (hemen yerler)"
        ),
        fishSpecies(
            "mono_argentus", "Mono", "Mono Argentus", "Monodactylus argenteus", "Monodactylidae", "BRACKISH", "Acı su balıkları",
            "Hint-Pasifik", "Geniş nehir ağızları ve resif çevresi",
            Triple(24.0, 26.0, 28.0), Triple(7.8, 8.2, 8.5), "10-25 dGH", "8-14 dKH", "Değişken tuzluluk",
            salinityRange = 12.0 to 34.0, salinityNote = "Büyüdükçe 1.010 SG'den 1.024 SG deniz suyuna geçiş.",
            sizeCm = 24.0, lifespan = "10-15 yıl", level = "Orta", temperament = "Barışçıl", aggression = 2,
            schoolMin = 5, minLiters = 350, recLiters = 500, dietType = "HEPÇİL",
            foods = "Pul yem, spirulina, mysis, krill", difficulty = "ORTA",
            goodMates = "Scat, Archerfish", badMates = "Tatlı su tankı (yetişkinde ömrü kısalır)"
        )
    )
}
