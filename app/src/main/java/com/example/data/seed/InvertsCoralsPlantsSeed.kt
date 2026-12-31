package com.example.data.seed

import com.example.data.local.SpeciesEntity

object InvertsCoralsPlantsSeed {
    fun getAll(): List<SpeciesEntity> = listOf(
        // KARİDESLER
        fishSpecies(
            "neocaridina", "Neocaridina (Kiraz/Mavi)", "Neocaridina Cherry Shrimp", "Neocaridina davidi", "Atyidae", "FRESH", "Karidesler",
            "Tayvan", "Serin, temiz, yosunlu sığ akarsular",
            Triple(18.0, 22.0, 26.0), Triple(6.5, 7.2, 7.8), "6-10 dGH", "2-5 dKH", "150-300 ppm",
            sizeCm = 3.0, lifespan = "1.5-2 yıl", level = "Alt", temperament = "Barışçıl", aggression = 1,
            schoolMin = 10, minLiters = 15, recLiters = 30, dietType = "HEPÇİL",
            foods = "Biyofilm, alg, özel karides peleti, haşlanmış dut yaprağı", difficulty = "KOLAY",
            category = "SHRIMP",
            goodMates = "Otocinclus, Nerite, Ember tetra (yavru saklanması için moss şart)", badMates = "Bakır içeren ilaçlar!, Cikletler, Betta (av riski)",
            diseases = "Vorticella, Scutariella japonica, kabuk değiştirme (molting) sorunu"
        ),
        fishSpecies(
            "caridina", "Caridina (Kristal Kırmızı)", "Crystal Red Shrimp", "Caridina cantonensis", "Atyidae", "FRESH", "Karidesler",
            "Güney Çin / Hong Kong", "Çok yumuşak, asidik ve serin dağ dereleri",
            Triple(19.0, 21.5, 24.0), Triple(5.8, 6.2, 6.6), "4-6 dGH", "0-2 dKH", "90-160 ppm",
            sizeCm = 3.0, lifespan = "1.5-2 yıl", level = "Alt", temperament = "Barışçıl", aggression = 1,
            schoolMin = 10, minLiters = 20, recLiters = 40, dietType = "HEPÇİL",
            foods = "Karides tozu (bakteri/biyofilm), özel Caridina peleti", difficulty = "ZOR",
            category = "SHRIMP", substrate = "Aktif pH düşürücü karides toprağı (soil) + RO su",
            goodMates = "Sadece kendi türü (tür tankı önerilir)", badMates = "Şebeke suyu, pH yükselten taşlar, balıklar"
        ),
        fishSpecies(
            "amano_shrimp", "Amano Karides", "Amano Shrimp", "Caridina multidentata", "Atyidae", "FRESH", "Karidesler",
            "Japonya & Tayvan", "Hızlı ve oksijenli nehirler",
            Triple(18.0, 23.0, 27.0), Triple(6.5, 7.2, 7.6), "6-12 dGH", "2-6 dKH", "150-320 ppm",
            sizeCm = 5.0, lifespan = "3-5 yıl", level = "Alt", temperament = "Barışçıl", aggression = 1,
            schoolMin = 5, minLiters = 30, recLiters = 54, dietType = "OTÇUL",
            foods = "Saç/sakal algleri, biyofilm, dip tableti, sebze", difficulty = "KOLAY",
            category = "SHRIMP",
            breeding = "Larvalar acı/tuzlu suya ihtiyaç duyar; tatlı su tankında çoğalmaz.",
            goodMates = "Tetralar, Rasbora, Betta (çoğu zaman), bitkili tanklar", badMates = "Büyük etçil balıklar, bakırlı gübreler"
        ),
        fishSpecies(
            "bamboo_shrimp", "Bamboo (Vampir Filtre) Karides", "Bamboo Shrimp", "Atyopsis moluccensis", "Atyidae", "FRESH", "Karidesler",
            "Güneydoğu Asya", "Güçlü akıntılı, partikül zengini dereler",
            Triple(22.0, 25.0, 28.0), Triple(6.5, 7.2, 7.6), "5-12 dGH", "2-6 dKH", "140-300 ppm",
            sizeCm = 8.0, lifespan = "2-4 yıl", level = "Orta / Akıntı önü", temperament = "Barışçıl", aggression = 1,
            schoolMin = 2, minLiters = 60, recLiters = 80, dietType = "HEPÇİL",
            foods = "Mikro toz yem, spirulina tozu (su akıntısından yelpaze ile süzer)", difficulty = "ORTA",
            category = "SHRIMP", flowNeed = "Yüksek akıntı bölgesi (yelpaze beslenmesi için şart)",
            goodMates = "Sakin topluluk balıkları", badMates = "Yeni steril tanklar (aç kalır)"
        ),
        fishSpecies(
            "sulawesi_shrimp", "Sulawesi (Kardinal) Karides", "Cardinal Sulawesi Shrimp", "Caridina dennerli", "Atyidae", "FRESH", "Karidesler",
            "Sulawesi (Matano Gölü)", "Çok sıcak, mineralce özel alkali berrak göl",
            Triple(27.0, 28.5, 30.0), Triple(7.6, 8.0, 8.4), "5-8 dGH", "3-6 dKH", "120-200 ppm",
            sizeCm = 2.5, lifespan = "1.5-2 yıl", level = "Alt", temperament = "Barışçıl", aggression = 1,
            schoolMin = 10, minLiters = 30, recLiters = 54, dietType = "OTÇUL",
            foods = "Olgun taş algleri, ince biyofilm tozu", difficulty = "UZMAN",
            category = "SHRIMP", substrate = "İnert lav kırığı / kaya + RO ve Sulawesi tuzu",
            goodMates = "Rabbit salyangozu (aynı göl!)", badMates = "Aktif toprak, balıklar, soğuk su"
        ),
        // SALYANGOZLAR & DİĞER OMURGASIZLAR
        fishSpecies(
            "nerite_snail", "Nerite Salyangoz", "Nerite Snail", "Neritina natalensis", "Neritidae", "FRESH", "Salyangozlar",
            "Doğu Afrika & Hint-Pasifik", "Kıyı ve tatlı nehirler",
            Triple(20.0, 24.0, 27.0), Triple(7.0, 7.6, 8.2), "8-18 dGH", "4-10 dKH", "180-400 ppm",
            sizeCm = 3.0, lifespan = "2-4 yıl", level = "Cam / Dekor", temperament = "Barışçıl", aggression = 1,
            schoolMin = 1, minLiters = 20, recLiters = 30, dietType = "OTÇUL",
            foods = "Cam ve kaya algleri, yumuşak biyofilm (yapay yem yemeyebilir)", difficulty = "KOLAY",
            category = "SNAIL", breeding = "Tatlı suda yumurta bırakır ancak yumurtalar açılmaz (aşırı çoğalmaz!).",
            goodMates = "Hemen tüm tatlı su balıkları ve karidesler", badMates = "Botia, Puffer, asidik yumuşak su (kabuk erir)"
        ),
        fishSpecies(
            "mystery_snail", "Mystery (Elma) Salyangoz", "Mystery Snail", "Pomacea diffusa", "Ampullariidae", "FRESH", "Salyangozlar",
            "Güney Amerika", "Durgun gölet ve nehir kenarları",
            Triple(20.0, 24.0, 27.0), Triple(7.2, 7.8, 8.2), "8-16 dGH", "4-10 dKH", "180-400 ppm",
            sizeCm = 5.0, lifespan = "1-2 yıl", level = "Alt / Cam", temperament = "Barışçıl", aggression = 1,
            schoolMin = 1, minLiters = 30, recLiters = 45, dietType = "HEPÇİL",
            foods = "Alg wafer, kalsiyumlu sebze, batan yem artığı", difficulty = "KOLAY",
            category = "SNAIL",
            goodMates = "Topluluk balıkları, karidesler", badMates = "Cikletler, Puffer, bakırlı ilaçlar"
        ),
        fishSpecies(
            "ramshorn_snail", "Ramshorn Salyangoz", "Ramshorn Snail", "Planorbella duryi", "Planorbidae", "FRESH", "Salyangozlar",
            "Kuzey Amerika", "Bitkili göl ve kanallar",
            Triple(18.0, 23.0, 28.0), Triple(7.0, 7.6, 8.2), "6-16 dGH", "3-10 dKH", "150-400 ppm",
            sizeCm = 2.0, lifespan = "1-2 yıl", level = "Her seviye", temperament = "Barışçıl", aggression = 1,
            schoolMin = 1, minLiters = 10, recLiters = 20, dietType = "HEPÇİL",
            foods = "Artık yem, çürüyen yaprak, alg", difficulty = "KOLAY",
            category = "SNAIL",
            goodMates = "Karides, barışçıl balıklar", badMates = "Aşırı yemleme (hızlı nüfus patlaması)"
        ),
        fishSpecies(
            "rabbit_snail", "Rabbit Salyangoz", "Sulawesi Rabbit Snail", "Tylomelania sp.", "Pachychilidae", "FRESH", "Salyangozlar",
            "Sulawesi (Poso Gölü)", "Sıcak, alkali, odunlu ve kumlu göl kıyısı",
            Triple(26.0, 28.0, 30.0), Triple(7.5, 8.0, 8.4), "6-14 dGH", "4-8 dKH", "150-320 ppm",
            sizeCm = 10.0, lifespan = "3-5 yıl", level = "Alt", temperament = "Barışçıl", aggression = 1,
            schoolMin = 1, minLiters = 60, recLiters = 90, dietType = "OTÇUL",
            foods = "Alg tableti, kabak, ıspanak, batık yaprak", difficulty = "ORTA",
            category = "SNAIL",
            goodMates = "Sulawesi karides, sıcak alkali türler", badMates = "Hassas kök bitkileri (bazen tırtıklar)"
        ),
        fishSpecies(
            "cleaner_shrimp", "Cleaner Shrimp (Temizlikçi)", "Scarlet Skunk Cleaner Shrimp", "Lysmata amboinensis", "Hippolytidae", "SALT", "Deniz omurgasızları",
            "Hint-Pasifik", "Mercan mağara girişleri",
            Triple(24.0, 25.5, 27.0), Triple(8.1, 8.2, 8.4), "dKH: 8-11", "8-11 dKH", "RO/DI + Deniz Tuzu",
            salinityRange = 34.0 to 36.0, salinityNote = "35 ppt (1.025-1.026 SG) sabit tuzluluk şart!",
            sizeCm = 6.0, lifespan = "2-4 yıl", level = "Kaya / Alt", temperament = "Barışçıl", aggression = 1,
            schoolMin = 1, minLiters = 75, recLiters = 110, dietType = "HEPÇİL",
            foods = "Artık mysis, granül, parazit temizliği", difficulty = "ORTA",
            category = "INVERT",
            goodMates = "Palyaço, Tang, Goby, Mercanlar", badMates = "Lionfish, Triggerfish, Hawkfish, bakır!"
        ),
        fishSpecies(
            "hermit_crab", "Hermit Crab (Keşiş Yengeç)", "Dwarf Blue Leg Hermit Crab", "Clibanarius tricolor", "Diogenidae", "SALT", "Deniz omurgasızları",
            "Karayipler", "Sığ algli mercan tabanı",
            Triple(24.0, 25.5, 27.5), Triple(8.0, 8.2, 8.4), "dKH: 8-11", "8-11 dKH", "RO/DI + Deniz Tuzu",
            salinityRange = 34.0 to 36.0, salinityNote = "35 ppt (1.025 SG).",
            sizeCm = 3.0, lifespan = "2-4 yıl", level = "Alt", temperament = "Barışçıl", aggression = 1,
            schoolMin = 3, minLiters = 40, recLiters = 60, dietType = "HEPÇİL",
            foods = "Alg, artık yem, detritus (yedek boş kabuk bırakın!)", difficulty = "KOLAY",
            category = "INVERT",
            goodMates = "Temizlik ekibi (CUC), resif tankı", badMates = "Salyangoz kabuklarını çalabilir"
        ),
        fishSpecies(
            "dwarf_crayfish", "Cüce Kerevit (CPO)", "Mexican Dwarf Crayfish", "Cambarellus patzcuarensis", "Cambaridae", "FRESH", "Diğer omurgasızlar",
            "Meksika (Pátzcuaro Gölü)", "Serin, kayalık ve bitkili kıyı suları",
            Triple(18.0, 22.0, 25.0), Triple(7.0, 7.6, 8.2), "8-18 dGH", "4-10 dKH", "200-400 ppm",
            sizeCm = 4.5, lifespan = "1.5-2 yıl", level = "Alt", temperament = "Bölgeci", aggression = 3,
            schoolMin = 1, minLiters = 40, recLiters = 60, dietType = "HEPÇİL",
            foods = "Kalsiyumlu karides/kerevit peleti, sebze, yaprak", difficulty = "KOLAY",
            category = "INVERT",
            goodMates = "Hızlı üst/orta balıklar", badMates = "Uyuyan yavaş dip balıkları (Corydoras kuyruğunu sıkıştırabilir)"
        ),
        // MERCANLAR & ANEMON
        fishSpecies(
            "coral_zoanthid", "Zoanthid Mercan", "Zoanthid Coral", "Zoanthus sp.", "Zoanthidae", "SALT", "Mercanlar",
            "Hint-Pasifik & Karayipler", "Sığ ve orta derinlikteki resifler",
            Triple(24.0, 25.5, 27.0), Triple(8.0, 8.2, 8.4), "Ca: 400-440 ppm", "8-10 dKH", "Mg: 1280-1350",
            salinityRange = 34.0 to 36.0, salinityNote = "35 ppt (1.025-1.026 SG).",
            sizeCm = 15.0, lifespan = "Süresiz (koloni)", level = "Alt / Orta kaya", temperament = "Barışçıl", aggression = 2,
            schoolMin = 1, minLiters = 40, recLiters = 75, dietType = "FOTOSENTETİK",
            foods = "Resif LED ışık (PAR 75-150) + opsiyonel amino asit/phytoplankton", difficulty = "KOLAY",
            category = "CORAL", flowNeed = "Düşük-orta çalkantılı akıntı",
            lighting = "Düşük-orta aktinik mavi ağırlıklı resif LED (8-10 saat)",
            goodMates = "Tüm resif güvenli balıklar", badMates = "Palytoxin uyarısı: elle eldivensiz ve göz korumasız bölmeyin!"
        ),
        fishSpecies(
            "coral_hammer", "Hammer / Euphyllia (LPS)", "Hammer Coral", "Fimbriaphyllia ancora", "Euphylliidae", "SALT", "Mercanlar",
            "Hint-Pasifik", "Orta akıntılı mercan yamaçları",
            Triple(24.0, 25.5, 26.8), Triple(8.1, 8.2, 8.4), "Ca: 420-450 ppm", "8.5-9.5 dKH", "Mg: 1320-1380",
            salinityRange = 34.0 to 36.0, salinityNote = "35 ppt (1.025 SG), Nitrat 5-15, Fosfat 0.03-0.1 ppm.",
            sizeCm = 20.0, lifespan = "Süresiz (koloni)", level = "Orta kaya", temperament = "Bölgeci", aggression = 4,
            schoolMin = 1, minLiters = 75, recLiters = 120, dietType = "FOTOSENTETİK",
            foods = "Işık (PAR 100-180) + haftada 1 ince mercan yemi/mysis parçası", difficulty = "ORTA",
            category = "CORAL", flowNeed = "Yumuşak dolaylı akıntı (dokular yırtılmamalı)",
            goodMates = "Diğer Euphyllia (ayrı mesafede)", badMates = "Agresif melek/kelebek balıkları, yakın diğer mercanlar (yakıcı tentakül)"
        ),
        fishSpecies(
            "coral_acropora", "Acropora (SPS)", "Acropora Staghorn Coral", "Acropora sp.", "Acroporidae", "SALT", "Mercanlar",
            "Hint-Pasifik", "Güçlü dalgalı, yüksek ışıklı resif üstleri",
            Triple(24.2, 25.3, 26.5), Triple(8.1, 8.3, 8.4), "Ca: 420-450 ppm", "7.8-8.5 dKH", "Mg: 1350-1400",
            salinityRange = 34.5 to 35.5, salinityNote = "35 ppt (1.026 SG), PO4 0.03-0.08, NO3 2-10 ppm. Çok stabil KH şart!",
            sizeCm = 25.0, lifespan = "Süresiz (koloni)", level = "Üst kaya", temperament = "Barışçıl", aggression = 2,
            schoolMin = 1, minLiters = 150, recLiters = 250, dietType = "FOTOSENTETİK",
            foods = "Yüksek PAR (250-450) + düzenli Ca/KH/Mg dozajı", difficulty = "UZMAN",
            category = "CORAL", flowNeed = "Çok güçlü rastgele dalga (30-50x hacim/saat)",
            goodMates = "Olgun resif balıkları (Tangler, Chromis)", badMates = "Yeni kurulmuş dengesiz tanklar, dKH dalgalanması"
        ),
        fishSpecies(
            "bta_anemone", "Bubble-Tip Deniz Anemonu", "Bubble-Tip Anemone", "Entacmaea quadricolor", "Actiniidae", "SALT", "Deniz omurgasızları",
            "Hint-Pasifik", "Güneşli resif yamaçları",
            Triple(24.0, 25.5, 27.0), Triple(8.1, 8.2, 8.4), "Ca: 400-440 ppm", "8-10 dKH", "Mg: 1300-1350",
            salinityRange = 34.0 to 36.0, salinityNote = "35 ppt (1.025-1.026 SG). En az 6 aylık olgun tank önerilir.",
            sizeCm = 30.0, lifespan = "Yıllarca", level = "Kaya", temperament = "Bölgeci", aggression = 4,
            schoolMin = 1, minLiters = 110, recLiters = 160, dietType = "FOTOSENTETİK",
            foods = "Yüksek ışık + 2 haftada 1 küçük mysis/karides parçası", difficulty = "ORTA",
            category = "INVERT",
            goodMates = "Ocellaris/Percula palyaço balıkları", badMates = "Korumasız dalga motoru (çekebilir!), yakın mercanlar"
        ),
        // SU BİTKİLERİ
        fishSpecies(
            "plant_anubias", "Anubias Nana", "Anubias Nana", "Anubias barteri var. nana", "Araceae", "FRESH", "Su bitkileri",
            "Batı Afrika", "Gölgeli, akıntılı orman deresi taşları",
            Triple(20.0, 25.0, 29.0), Triple(6.0, 7.0, 8.0), "2-18 dGH", "2-10 dKH", "100-400 ppm",
            sizeCm = 12.0, lifespan = "Çok yıllık", level = "Kök / Kaya", temperament = "Pasif", aggression = 0,
            schoolMin = 1, minLiters = 10, recLiters = 20, dietType = "FOTOSENTETİK",
            foods = "Sıvı gübre (az doz)", difficulty = "KOLAY", category = "PLANT",
            lighting = "Düşük-orta ışık (yüksek ışıkta alg kaplar)", co2 = "Gerekli değil",
            nutrients = "Sıvı mikro/potasyum desteği yeterli", growthRate = "Çok yavaş",
            substrate = "Kuma GÖMMEYİN! Rizomu kök veya kayaya bağlayın."
        ),
        fishSpecies(
            "plant_java_fern", "Java Fern", "Java Fern", "Microsorum pteropus", "Polypodiaceae", "FRESH", "Su bitkileri",
            "Güneydoğu Asya", "Taş ve kök üzeri nemli gölge alanlar",
            Triple(18.0, 24.0, 28.0), Triple(6.0, 7.0, 7.8), "2-15 dGH", "1-8 dKH", "100-350 ppm",
            sizeCm = 25.0, lifespan = "Çok yıllık", level = "Orta / Arka plan", temperament = "Pasif", aggression = 0,
            schoolMin = 1, minLiters = 20, recLiters = 40, dietType = "FOTOSENTETİK",
            foods = "Sıvı potasyum + mikro gübre", difficulty = "KOLAY", category = "PLANT",
            lighting = "Düşük-orta", co2 = "Gerekli değil", nutrients = "Potasyum sever", growthRate = "Yavaş",
            substrate = "Rizom açıkta kalacak şekilde kök/taşa tutturun."
        ),
        fishSpecies(
            "plant_java_moss", "Java Moss", "Java Moss", "Taxiphyllum barbieri", "Hypnaceae", "FRESH", "Su bitkileri",
            "Güneydoğu Asya", "Nemli taş ve odun yüzeyleri",
            Triple(16.0, 23.0, 28.0), Triple(5.5, 7.0, 8.0), "2-18 dGH", "1-10 dKH", "80-400 ppm",
            sizeCm = 15.0, lifespan = "Çok yıllık", level = "Her alan", temperament = "Pasif", aggression = 0,
            schoolMin = 1, minLiters = 10, recLiters = 20, dietType = "FOTOSENTETİK",
            foods = "Ek gübre olmadan büyür", difficulty = "KOLAY", category = "PLANT",
            lighting = "Düşük-orta", co2 = "Gerekli değil", nutrients = "Düşük ihtiyaç", growthRate = "Orta",
            substrate = "Kök/lav kayasına ip veya yapıştırıcı ile tutturulur (karides cenneti!)."
        ),
        fishSpecies(
            "plant_bucephalandra", "Bucephalandra", "Bucephalandra", "Bucephalandra sp.", "Araceae", "FRESH", "Su bitkileri",
            "Borneo", "Serin şelale çevresi kayalıklar",
            Triple(20.0, 24.0, 27.0), Triple(5.8, 6.8, 7.5), "2-10 dGH", "1-6 dKH", "80-250 ppm",
            sizeCm = 8.0, lifespan = "Çok yıllık", level = "Ön / Orta kaya", temperament = "Pasif", aggression = 0,
            schoolMin = 1, minLiters = 15, recLiters = 30, dietType = "FOTOSENTETİK",
            foods = "Düşük doz sıvı mikro gübre", difficulty = "ORTA", category = "PLANT",
            lighting = "Düşük-orta", co2 = "Opsiyonel (renk ve hızı artırır)", nutrients = "Düşük-orta", growthRate = "Çok yavaş",
            substrate = "Rizom gömülmez; taş veya köke sabitlenir."
        ),
        fishSpecies(
            "plant_rotala", "Rotala Rotundifolia", "Rotala Rotundifolia", "Rotala rotundifolia", "Lythraceae", "FRESH", "Su bitkileri",
            "Asya", "Sığ güneşli bataklık ve su kenarları",
            Triple(20.0, 24.0, 28.0), Triple(5.8, 6.6, 7.4), "2-12 dGH", "1-6 dKH", "80-280 ppm",
            sizeCm = 40.0, lifespan = "Çok yıllık", level = "Arka plan", temperament = "Pasif", aggression = 0,
            schoolMin = 1, minLiters = 30, recLiters = 60, dietType = "FOTOSENTETİK",
            foods = "NPK + demir + CO2 (kırmızı renk için)", difficulty = "ORTA", category = "PLANT",
            lighting = "Orta-yüksek", co2 = "Önerilir (20-30 ppm)", nutrients = "Orta-yüksek (NO3+Fe)", growthRate = "Hızlı",
            substrate = "Aktif bitki toprağı veya besinli kum"
        ),
        fishSpecies(
            "plant_monte_carlo", "Monte Carlo", "Monte Carlo Carpet", "Micranthemum tweediei", "Linderniaceae", "FRESH", "Su bitkileri",
            "Arjantin", "Nemli dere kenarları",
            Triple(20.0, 23.5, 26.0), Triple(6.0, 6.8, 7.3), "2-10 dGH", "1-5 dKH", "80-220 ppm",
            sizeCm = 4.0, lifespan = "Çok yıllık", level = "Ön plan taban halısı", temperament = "Pasif", aggression = 0,
            schoolMin = 1, minLiters = 20, recLiters = 45, dietType = "FOTOSENTETİK",
            foods = "CO2 + NPK + mikro", difficulty = "ORTA", category = "PLANT",
            lighting = "Orta-yüksek", co2 = "Yoğun halı için önerilir", nutrients = "Orta-yüksek", growthRate = "Orta-hızlı",
            substrate = "Aktif bitki toprağı (aqua soil)"
        ),
        fishSpecies(
            "plant_amazon_sword", "Amazon Sword", "Amazon Sword", "Echinodorus grisebachii", "Alismataceae", "FRESH", "Su bitkileri",
            "Amazon Havzası", "Besinli çamurlu dere tabanları",
            Triple(22.0, 25.0, 28.0), Triple(6.2, 7.0, 7.6), "3-14 dGH", "2-8 dKH", "100-320 ppm",
            sizeCm = 45.0, lifespan = "Çok yıllık", level = "Arka plan", temperament = "Pasif", aggression = 0,
            schoolMin = 1, minLiters = 80, recLiters = 120, dietType = "FOTOSENTETİK",
            foods = "Kök tableti (ağır kök besleyicisi)", difficulty = "KOLAY", category = "PLANT",
            lighting = "Orta", co2 = "Gerekli değil", nutrients = "Kökten demir ve NPK", growthRate = "Orta",
            substrate = "Derin (5-6 cm) besinli taban"
        ),
        fishSpecies(
            "plant_salvinia", "Salvinia (Su Üstü)", "Floating Watermoss", "Salvinia natans", "Salviniaceae", "FRESH", "Su bitkileri",
            "Avrupa, Asya", "Durgun göl ve sulak alan yüzeyleri",
            Triple(18.0, 24.0, 28.0), Triple(6.0, 7.2, 8.0), "2-18 dGH", "1-10 dKH", "80-400 ppm",
            sizeCm = 3.0, lifespan = "Sürekli çoğalır", level = "Su yüzeyi", temperament = "Pasif", aggression = 0,
            schoolMin = 1, minLiters = 15, recLiters = 30, dietType = "FOTOSENTETİK",
            foods = "Sudaki fazla nitratı hızla emer!", difficulty = "KOLAY", category = "PLANT",
            lighting = "Orta-yüksek", co2 = "Gerekli değil (havadan alır)", nutrients = "Fazla nitratı tüketir", growthRate = "Çok hızlı",
            substrate = "Serbest yüzer (güçlü yüzey dalgası sevmez)."
        )
    )
}
