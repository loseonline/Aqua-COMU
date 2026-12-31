package com.example.data.seed

import com.example.data.local.SpeciesEntity

/**
 * Türkiye'de akvaryumcularda sık satılan türlerin 2. partisi (+25 benzersiz tür).
 * Mevcut 113 tür ile ID ve bilimsel ad düzeyinde yinelenen kayıt yoktur (toplam 138).
 * Yasal durum: 21.02.2026 tarihli 33175 sayılı Resmî Gazete yönetmeliğinin ana metninde
 * UİST ek listesi ayrıca DKMP tarafından yayımlandığından kesin teyit olmayan kayıtlar
 * "Doğrulanmadı" olarak bırakılmıştır.
 */
object TurkeyPetShopBatch2Seed {
    fun getAll(): List<SpeciesEntity> = listOf(
        // TATLI SU BALIKLARI (10)
        fishSpecies(
            "rosy_barb", "Pembe Barb (Rosy Barb)", "Rosy Barb", "Pethia conchonius", "Cyprinidae", "FRESH", "Barblar",
            "Hindistan, Bangladeş, Nepal", "Hızlı akan serin-ılıman dere ve göller",
            Triple(18.0, 22.0, 26.0), Triple(6.0, 7.0, 7.8), "5-18 dGH", "3-10 dKH", "120-350 ppm",
            sizeCm = 12.0, lifespan = "4-5 yıl", level = "Orta", temperament = "Barışçıl / Hareketli", aggression = 2,
            schoolMin = 6, minLiters = 100, recLiters = 140, dietType = "HEPÇİL",
            foods = "Spirulina pul, mikro pelet, artemia, haşlanmış bezelye", difficulty = "KOLAY",
            goodMates = "Zebra danio, diğer barblar, Corydoras", badMates = "Uzun yüzgeçli Betta, yavaş Melek",
            breeding = "Yumurta saçan; yoğun ince yapraklı bitkiler arasında kolayca ürer."
        ),
        fishSpecies(
            "odessa_barb", "Odessa Barb", "Odessa Barb", "Pethia padamya", "Cyprinidae", "FRESH", "Barblar",
            "Myanmar", "Sakin ve bitkili nehir kolları",
            Triple(18.0, 22.0, 25.0), Triple(6.5, 7.1, 7.6), "4-15 dGH", "2-8 dKH", "100-300 ppm",
            sizeCm = 7.0, lifespan = "4-5 yıl", level = "Orta", temperament = "Hareketli", aggression = 2,
            schoolMin = 6, minLiters = 80, recLiters = 110, dietType = "HEPÇİL",
            foods = "Renk destekleyici granül, spirulina, dafni", difficulty = "KOLAY",
            goodMates = "Kiraz barb, Zebra danio, SAE, Corydoras", badMates = "Yavaş ve uzun yüzgeçli balıklar"
        ),
        fishSpecies(
            "black_neon_tetra", "Siyah Neon Tetra", "Black Neon Tetra", "Hyphessobrycon herbertaxelrodi", "Characidae", "FRESH", "Tetra ve sürü",
            "Brezilya (Paraguay Havzası)", "Gölgeli, bitkili ve hafif asidik akarsular",
            Triple(22.0, 25.0, 28.0), Triple(5.5, 6.6, 7.5), "2-12 dGH", "1-6 dKH", "60-220 ppm",
            sizeCm = 4.0, lifespan = "4-5 yıl", level = "Orta", temperament = "Barışçıl", aggression = 1,
            schoolMin = 8, minLiters = 60, recLiters = 90, dietType = "HEPÇİL",
            foods = "Mikro pul, nano granül, artemia, dafni", difficulty = "KOLAY",
            goodMates = "Neon, Kardinal, Corydoras, Otocinclus, Amano", badMates = "Büyük/avcı cikletler"
        ),
        fishSpecies(
            "lemon_tetra", "Limon Tetra", "Lemon Tetra", "Hyphessobrycon pulchripinnis", "Characidae", "FRESH", "Tetra ve sürü",
            "Amazon Havzası (Tapajós)", "Yaprak döküntülü ve bitkili yavaş nehirler",
            Triple(23.0, 25.5, 28.0), Triple(5.8, 6.8, 7.5), "3-12 dGH", "1-6 dKH", "80-220 ppm",
            sizeCm = 5.0, lifespan = "5-7 yıl", level = "Orta", temperament = "Barışçıl", aggression = 1,
            schoolMin = 8, minLiters = 70, recLiters = 100, dietType = "HEPÇİL",
            foods = "İnce pul yem, mikro granül, canlı/dondurulmuş artemia", difficulty = "KOLAY",
            goodMates = "Rummy nose, Ember tetra, Corydoras, İnci gurami", badMates = "Oscar ve büyük avcı türler"
        ),
        fishSpecies(
            "congo_tetra", "Kongo Tetra", "Congo Tetra", "Phenacogrammus interruptus", "Alestidae", "FRESH", "Tetra ve sürü",
            "Orta Afrika (Kongo Havzası)", "Bol oksijenli, yumuşak ve gölgeli nehirler",
            Triple(23.0, 25.5, 28.0), Triple(6.0, 6.8, 7.5), "3-12 dGH", "1-6 dKH", "80-240 ppm",
            sizeCm = 8.5, lifespan = "4-6 yıl", level = "Orta", temperament = "Barışçıl", aggression = 1,
            schoolMin = 6, minLiters = 160, recLiters = 220, dietType = "HEPÇİL",
            foods = "Orta boy granül, pul yem, kan kurdu, artemia", difficulty = "ORTA",
            goodMates = "Kribensis, Gökkuşağı balıkları, Corydoras, Ancistrus", badMates = "Çok küçük nano karidesler (yiyebilir)"
        ),
        fishSpecies(
            "celestial_pearl_danio", "Galaxy Rasbora (CPD)", "Celestial Pearl Danio", "Danio margaritatus", "Danionidae", "FRESH", "Nano sürü",
            "Myanmar", "Sığ, serin, yoğun su bitkili göletler",
            Triple(20.0, 23.0, 25.0), Triple(6.5, 7.2, 7.8), "4-12 dGH", "2-8 dKH", "100-260 ppm",
            sizeCm = 2.5, lifespan = "3-4 yıl", level = "Orta", temperament = "Utangaç / Barışçıl", aggression = 1,
            schoolMin = 8, minLiters = 35, recLiters = 55, dietType = "ETÇİL",
            foods = "Toz yem, nano mikro granül, mikro kurt, cyclops", difficulty = "ORTA",
            goodMates = "Neocaridina karides, Şili rasbora, Otocinclus", badMates = "Hızlı ve iri balıklar (yem rekabeti yaratır)"
        ),
        fishSpecies(
            "chili_rasbora", "Şili Rasbora", "Chili Rasbora", "Boraras brigittae", "Danionidae", "FRESH", "Nano sürü",
            "Borneo", "Turbalıklı, yumuşak ve asidik siyah su bataklıkları",
            Triple(23.0, 26.0, 28.0), Triple(4.8, 6.0, 7.0), "1-6 dGH", "0-3 dKH", "30-140 ppm",
            sizeCm = 2.0, lifespan = "4-6 yıl", level = "Orta / Üst", temperament = "Barışçıl", aggression = 1,
            schoolMin = 10, minLiters = 25, recLiters = 40, dietType = "ETÇİL",
            foods = "Mikro toz yem, dafni, mikro kurt, ezilmiş pul", difficulty = "ORTA",
            goodMates = "Caridina/Neocaridina karides, Pygmy cory, Otocinclus", badMates = "Sert alkali su ve tüm büyük balıklar"
        ),
        fishSpecies(
            "blue_gourami", "Mavi Gurami (Üç Noktalı)", "Blue / Three-Spot Gourami", "Trichopodus trichopterus", "Osphronemidae", "FRESH", "Labirent balıkları",
            "Güneydoğu Asya", "Durgun, bitkili ova göletleri ve kanallar",
            Triple(22.0, 25.5, 28.5), Triple(6.0, 7.0, 7.8), "5-18 dGH", "2-10 dKH", "120-350 ppm",
            sizeCm = 13.0, lifespan = "4-6 yıl", level = "Üst / Orta", temperament = "Yarı agresif", aggression = 3,
            schoolMin = 1, minLiters = 100, recLiters = 140, dietType = "HEPÇİL",
            foods = "Granül, pul yem, spirulina, dondurulmuş kan kurdu", difficulty = "KOLAY",
            goodMates = "Büyük tetralar, SAE, Ancistrus, Corydoras", badMates = "Başka erkek guramiler, Betta (çatışma riski)"
        ),
        fishSpecies(
            "black_ghost_knife", "Siyah Hayalet Balığı", "Black Ghost Knifefish", "Apteronotus albifrons", "Apteronotidae", "FRESH", "Özel / Büyük türler",
            "Güney Amerika (Amazon & Paraguay)", "Hızlı akan loş, kumlu ve mağaralı nehirler",
            Triple(23.0, 26.0, 28.5), Triple(6.0, 6.8, 7.5), "2-12 dGH", "1-6 dKH", "80-240 ppm",
            sizeCm = 45.0, lifespan = "10-15 yıl", level = "Alt / Orta", temperament = "Gece aktif / Yarı agresif", aggression = 3,
            schoolMin = 1, minLiters = 380, recLiters = 500, dietType = "ETÇİL",
            foods = "Kan kurdu, solucan, dondurulmuş karides, etçil batıcı pelet", difficulty = "ZOR",
            goodMates = "Sakin orta-büyük Güney Amerika balıkları", badMates = "Küçük sürü balıkları (gece yer), diğer elektrikli balıklar"
        ),
        fishSpecies(
            "bala_shark", "Köpekbalığı Barb (Bala Shark)", "Bala / Silver Shark", "Balantiocheilos melanopterus", "Cyprinidae", "FRESH", "Özel / Büyük türler",
            "Güneydoğu Asya (Sumatra, Borneo)", "Orta-hızlı akan büyük nehirler",
            Triple(22.0, 25.5, 28.0), Triple(6.0, 7.0, 7.8), "4-15 dGH", "2-8 dKH", "100-320 ppm",
            sizeCm = 35.0, lifespan = "8-12 yıl", level = "Orta", temperament = "Barışçıl / Ürkek", aggression = 1,
            schoolMin = 5, minLiters = 450, recLiters = 650, dietType = "HEPÇİL",
            foods = "Pelet, spirulina, sebze, dondurulmuş artemia", difficulty = "ZOR",
            goodMates = "Büyük sakin barblar, gökkuşağı balıkları, pleco", badMates = "Küçük akvaryumlar (sıfır tolerans — zıplama ve stres)"
        ),
        // MALAWI & TANGANYIKA CIKLETLERI (3)
        fishSpecies(
            "yellow_tail_acei", "Sarı Kuyruk Acei", "Yellow-Tail Acei", "Pseudotropheus acei", "Cichlidae", "FRESH", "Malawi cikletleri",
            "Malawi Gölü", "Kumluk kıyı ve batık kök biyotopları",
            Triple(24.0, 26.0, 28.0), Triple(7.6, 8.2, 8.6), "10-20 dGH", "8-16 dKH", "250-450 ppm",
            sizeCm = 14.0, lifespan = "7-10 yıl", level = "Orta / Üst", temperament = "Mbuna'ya göre sakin", aggression = 3,
            schoolMin = 5, minLiters = 240, recLiters = 320, dietType = "OTÇUL",
            foods = "Spirulina pul/pelet, bitkisel granül (yüksek proteinden kaçının)", difficulty = "ORTA",
            goodMates = "Sarı prenses ve diğer otçul Mbuna türleri", badMates = "Yumuşak asidik su balıkları, aşırı etçil diyet"
        ),
        fishSpecies(
            "demasoni", "Demasoni Ciklet", "Demasoni Cichlid", "Chindongo demasoni", "Cichlidae", "FRESH", "Malawi cikletleri",
            "Malawi Gölü (Pombo Rocks)", "Dalga alan kayalık kıyı bölgeleri",
            Triple(24.0, 26.0, 28.0), Triple(7.6, 8.2, 8.6), "10-20 dGH", "8-16 dKH", "250-450 ppm",
            sizeCm = 8.0, lifespan = "6-8 yıl", level = "Alt / Orta", temperament = "Agresif / Bölgeci", aggression = 5,
            schoolMin = 12, minLiters = 200, recLiters = 280, dietType = "OTÇUL",
            foods = "Sadece yüksek kaliteli spirulina/otçul yemler (Bloat riski yüksek)", difficulty = "ZOR",
            goodMates = "Kalabalık kendi sürüsü ve zıt renkli Mbuna türleri", badMates = "Az sayıda birey (ciddi kavga), etçil proteinli yemler"
        ),
        fishSpecies(
            "fairy_cichlid_brichardi", "Prenses Ciklet (Brichardi)", "Fairy Cichlid", "Neolamprologus brichardi", "Cichlidae", "FRESH", "Tanganyika cikletleri",
            "Tanganyika Gölü", "Kayalık kıyı yarıkları ve mağaralar",
            Triple(24.0, 26.0, 28.0), Triple(7.8, 8.5, 9.2), "10-20 dGH", "10-18 dKH", "350-600 ppm",
            sizeCm = 10.0, lifespan = "7-10 yıl", level = "Alt / Orta (kayalık)", temperament = "Bölgeci / Koloni", aggression = 4,
            schoolMin = 2, minLiters = 100, recLiters = 160, dietType = "ETÇİL",
            foods = "Etçil mikro granül, artemia, cyclops, spirulina desteği", difficulty = "ORTA",
            goodMates = "Yalnızca kendi ailesi/kolonisi (geniş tankta sakin kaya türleri)", badMates = "Bitkili yumuşak su tankları ve dar akvaryumda diğer balıklar"
        ),
        // DENİZ BALIKLARI (4)
        fishSpecies(
            "purple_firefish", "Mor Firefish", "Purple Firefish", "Nemateleotris decora", "Gobiidae", "SALT", "Gobiler ve blenniler",
            "Hint-Pasifik resifleri", "Kayalık kum kenarları, güçlü akıntılı mağaralar",
            Triple(23.0, 25.5, 27.5), Triple(8.0, 8.2, 8.4), "8-12 dKH", "8-12 dKH", "33-36 ppt",
            salinityRange = 33.0 to 36.0, salinityNote = "1.023–1.026 SG (resif standardı).",
            sizeCm = 9.0, lifespan = "3-5 yıl", level = "Orta", temperament = "Barışçıl / Utangaç", aggression = 1,
            schoolMin = 1, minLiters = 80, recLiters = 110, dietType = "ETÇİL",
            foods = "Mysis, zenginleştirilmiş artemia, mikro deniz peleti", difficulty = "ORTA",
            goodMates = "Palyaço balığı, Kardinal, sakin Goby türleri", badMates = "Agresif Dottyback/Damsel; üstü açık tank (atlar!)"
        ),
        fishSpecies(
            "pajama_cardinal", "Pijama Kardinal", "Pajama Cardinalfish", "Sphaeramia nematoptera", "Apogonidae", "SALT", "Diğer deniz balıkları",
            "Batı Pasifik mercan resifleri", "Sakin lagünler ve dallı mercan araları",
            Triple(23.5, 25.5, 27.5), Triple(8.0, 8.2, 8.4), "8-12 dKH", "8-12 dKH", "33-36 ppt",
            salinityRange = 33.0 to 36.0, salinityNote = "1.023–1.026 SG (resif uyumlu).",
            sizeCm = 8.5, lifespan = "4-6 yıl", level = "Orta / Gece aktif", temperament = "Çok barışçıl", aggression = 1,
            schoolMin = 3, minLiters = 110, recLiters = 150, dietType = "ETÇİL",
            foods = "Mysis, artemia, doğranmış deniz ürünü, yavaş batan pelet", difficulty = "KOLAY",
            goodMates = "Mercanlar, palyaço, Banggai kardinal, goby", badMates = "Büyük hızlı avcı balıklar"
        ),
        fishSpecies(
            "tailspot_blenny", "Tailspot Blenny", "Tailspot Blenny", "Ecsenius stigmatura", "Blenniidae", "SALT", "Gobiler ve blenniler",
            "Batı Pasifik", "Canlı kaya oyukları ve algli resif kenarları",
            Triple(23.5, 25.5, 27.5), Triple(8.0, 8.2, 8.4), "8-12 dKH", "8-12 dKH", "33-36 ppt",
            salinityRange = 33.0 to 36.0, salinityNote = "1.023–1.026 SG (resif uyumlu).",
            sizeCm = 6.5, lifespan = "3-5 yıl", level = "Kaya / Alt", temperament = "Barışçıl", aggression = 1,
            schoolMin = 1, minLiters = 60, recLiters = 90, dietType = "OTÇUL",
            foods = "Doğal kaya algi, spirulina pul, nori yosunu, mikro pelet", difficulty = "KOLAY",
            goodMates = "Nano resif balıkları ve tüm mercanlar", badMates = "Aynı türden ikinci blenny (küçük tankta)"
        ),
        fishSpecies(
            "powder_blue_tang", "Powder Blue Tang", "Powder Blue Surgeonfish", "Acanthurus leucosternon", "Acanthuridae", "SALT", "Tang ve cerrah",
            "Hint Okyanusu", "Yüksek oksijenli ve güçlü dalgalı resif sırtları",
            Triple(24.0, 25.5, 27.5), Triple(8.1, 8.3, 8.4), "8-11 dKH", "8-11 dKH", "34-36 ppt",
            salinityRange = 34.0 to 36.0, salinityNote = "1.024–1.026 SG (çok stabil tutulmalı).",
            sizeCm = 23.0, lifespan = "10-15 yıl", level = "Orta / Geniş yüzme", temperament = "Agresif / Bölgeci", aggression = 4,
            schoolMin = 1, minLiters = 450, recLiters = 600, dietType = "OTÇUL",
            foods = "Günlük taze nori/spirulina, otçul deniz peleti, ara sıra mysis", difficulty = "UZMAN",
            diseases = "Marine Ich (Cryptocaryon) ve Velvet hassasiyeti çok yüksektir; zorunlu karantina!",
            goodMates = "Farklı vücut formlu dayanıklı resif balıkları", badMates = "Küçük tanklar ve diğer Acanthurus tangler"
        ),
        // ACI SU BALIGI (1)
        fishSpecies(
            "wrestling_halfbeak", "Güreşçi Yarım Gaga", "Wrestling Halfbeak", "Dermogenys pusilla", "Zenarchopteridae", "BRACKISH", "Acı su balıkları",
            "Güneydoğu Asya", "Yüzer bitkili durgun haliç ve nehir ağızları",
            Triple(24.0, 26.5, 29.0), Triple(7.0, 7.6, 8.2), "8-18 dGH", "5-12 dKH", "500-2000 ppm",
            salinityRange = 0.0 to 10.0, salinityNote = "Tatlı veya hafif acı suda (0–10 ppt) yaşar.",
            sizeCm = 7.0, lifespan = "2-3 yıl", level = "Su yüzeyi", temperament = "Üstte bölgeci", aggression = 2,
            schoolMin = 3, minLiters = 60, recLiters = 90, dietType = "ETÇİL",
            foods = "Meyve sineği, küçük yüzey böcekleri, yüzer pul, dondurulmuş artemia", difficulty = "ORTA",
            goodMates = "Şövalye goby, bumblebee goby, molly", badMates = "Üstü açık tank (sıçrar) ve iki baskın erkek"
        ),
        // OMURGASIZ & MERCAN (4)
        fishSpecies(
            "red_claw_crab", "Kırmızı Kıskaçlı Yengeç", "Red Claw Crab", "Perisesarma bidens", "Sesarmidae", "BRACKISH", "Acı su omurgasızları",
            "Hint-Pasifik mangrovları", "Yarı karasal mangrov çamur ve kaya kıyıları",
            Triple(22.0, 25.0, 28.0), Triple(7.5, 8.0, 8.4), "10-20 dGH", "6-12 dKH", "1000-10000 ppm",
            salinityRange = 5.0 to 15.0, salinityNote = "Acı su (1.005–1.012 SG) + mutlaka kuru kara alanı gerekir!",
            sizeCm = 5.0, lifespan = "2-3 yıl", level = "Paludaryum / Kıyı", temperament = "Fırsatçı / Kaçış ustası", aggression = 3,
            schoolMin = 1, minLiters = 40, recLiters = 60, dietType = "HEPÇİL",
            foods = "Batıcı tablet, spirulina, sebze, dondurulmuş karides", difficulty = "ORTA",
            category = "INVERT",
            goodMates = "Kendi büyüklüğünde hızlı acı su balıkları (riskli)", badMates = "Tamamen su dolu kuru alansız tank ve kapaksız akvaryum"
        ),
        fishSpecies(
            "thai_micro_crab", "Tayland Mikro Yengeç", "Thai Micro Crab", "Limnopilos naiyanetri", "Hymenosomatidae", "FRESH", "Diğer omurgasızlar",
            "Tayland (Tha Chin Nehri)", "Tamamen su içi yüzer bitki kökleri",
            Triple(22.0, 25.5, 28.0), Triple(6.5, 7.2, 7.8), "4-12 dGH", "2-8 dKH", "120-300 ppm",
            sizeCm = 1.2, lifespan = "1-2 yıl", level = "Alt / Bitki kökü", temperament = "Çok barışçıl / Utangaç", aggression = 1,
            schoolMin = 5, minLiters = 20, recLiters = 35, dietType = "HEPÇİL",
            foods = "Toz yem, biyofilm, ezilmiş spirulina, mikro artemia", difficulty = "ORTA",
            category = "INVERT",
            goodMates = "Neocaridina karides, Şili rasbora, salyangozlar", badMates = "İri balıklar (kolayca yiyebilir) ve bakır içeren ilaçlar"
        ),
        fishSpecies(
            "coral_duncan", "Duncan Mercan (LPS)", "Duncan / Whisker Coral", "Duncanopsammia axifuga", "Dendrophylliidae", "SALT", "Mercanlar",
            "Avustralya resifleri", "Orta ışıklı ve orta akıntılı kum-kaya geçişleri",
            Triple(23.5, 25.0, 27.0), Triple(8.1, 8.3, 8.4), "8-11 dKH", "8-11 dKH", "34-36 ppt",
            salinityRange = 34.0 to 36.0, salinityNote = "1.024–1.026 SG, Ca 400–450 ppm, Mg 1250–1350 ppm.",
            sizeCm = 15.0, lifespan = "10+ yıl", level = "Alt / Orta kaya", temperament = "Barışçıl LPS", aggression = 1,
            schoolMin = 1, minLiters = 40, recLiters = 80, dietType = "FOTOSENTETİK",
            foods = "Orta PAR ışık + haftada 1-2 kez mysis/LPS peleti hedef besleme", difficulty = "KOLAY",
            category = "CORAL", lighting = "Orta-düşük PAR (80-150)",
            goodMates = "Barışçıl LPS/Soft mercanlar, Palyaço, Goby", badMates = "Mercan tırtıklayan Angelfish/Butterfly"
        ),
        fishSpecies(
            "coral_kenya_tree", "Kenya Tree (Soft Mercan)", "Kenya Tree Coral", "Capnella sp.", "Alcyoniidae", "SALT", "Mercanlar",
            "Hint-Pasifik", "Orta akıntılı kaya yüzeyleri",
            Triple(23.0, 25.5, 27.5), Triple(8.0, 8.3, 8.4), "7-11 dKH", "7-11 dKH", "33-36 ppt",
            salinityRange = 33.0 to 36.0, salinityNote = "1.023–1.026 SG; hafif nitratı tolere eder.",
            sizeCm = 20.0, lifespan = "10+ yıl", level = "Orta / Üst kaya", temperament = "Hızlı büyüyen Soft", aggression = 2,
            schoolMin = 1, minLiters = 40, recLiters = 75, dietType = "FOTOSENTETİK",
            foods = "Işık + sudaki mikro besinler (ekstra yemleme opsiyonel)", difficulty = "KOLAY",
            category = "CORAL", lighting = "Düşük-orta PAR (60-130)",
            goodMates = "Zoanthid, Mushroom, başlangıç resif balıkları", badMates = "Hassas SPS mercanlar (dal bırakarak yayılır)"
        ),
        // SU BİTKİLERİ (3) — düşük istila riskli popüler akvaryum bitkileri
        fishSpecies(
            "plant_staurogyne_repens", "Staurogyne Repens", "Staurogyne Repens", "Staurogyne repens", "Acanthaceae", "FRESH", "Su bitkileri",
            "Brezilya (Rio Cristalino)", "Kayalık ve temiz nehir yatakları",
            Triple(20.0, 24.0, 28.0), Triple(6.0, 6.8, 7.5), "2-12 dGH", "1-6 dKH", "80-280 ppm",
            sizeCm = 8.0, lifespan = "Çok yıllık", level = "Ön plan / Taban", temperament = "Barışçıl bitki", aggression = 1,
            schoolMin = 1, minLiters = 20, recLiters = 40, dietType = "FOTOSENTETİK",
            foods = "Güçlü/orta ışık + potasyum ve mikro element", difficulty = "ORTA",
            category = "PLANT", co2 = "Önerilir (yoksa yavaş büyür)", lighting = "Orta-yüksek (7-8 saat/gün)",
            sourceName = "Tropica & Flowgrow", sourceUrl = "https://tropica.com"
        ),
        fishSpecies(
            "plant_alternanthera_reineckii", "Alternanthera Reineckii", "Scarlet Temple", "Alternanthera reineckii", "Amaranthaceae", "FRESH", "Su bitkileri",
            "Güney Amerika", "Işıklı bataklık ve sığ nehir kıyıları",
            Triple(20.0, 24.5, 28.0), Triple(5.8, 6.7, 7.5), "2-12 dGH", "1-6 dKH", "80-260 ppm",
            sizeCm = 25.0, lifespan = "Çok yıllık", level = "Orta / Arka plan", temperament = "Barışçıl bitki", aggression = 1,
            schoolMin = 1, minLiters = 30, recLiters = 60, dietType = "FOTOSENTETİK",
            foods = "Yüksek ışık + demir (Fe) + nitrat/fosfat dengesi", difficulty = "ORTA",
            category = "PLANT", co2 = "Önerilir (kırmızı renk için)", lighting = "Yüksek (8 saat/gün)",
            sourceName = "Tropica & Flowgrow", sourceUrl = "https://tropica.com"
        ),
        fishSpecies(
            "plant_eleocharis_parvula", "Cüce Saz (Hairgrass)", "Dwarf Hairgrass", "Eleocharis parvula", "Cyperaceae", "FRESH", "Su bitkileri",
            "Kuzey Amerika & Avrupa kıyıları", "Sığ ve güneşli su kenarı tabanları",
            Triple(18.0, 22.5, 27.0), Triple(6.0, 6.9, 7.6), "2-14 dGH", "1-7 dKH", "80-300 ppm",
            sizeCm = 6.0, lifespan = "Çok yıllık", level = "Ön plan (halı)", temperament = "Barışçıl bitki", aggression = 1,
            schoolMin = 1, minLiters = 20, recLiters = 40, dietType = "FOTOSENTETİK",
            foods = "Besinli aktif/ince kum + orta-yüksek ışık", difficulty = "ORTA",
            category = "PLANT", co2 = "Hızlı halı yayılımı için önerilir", lighting = "Orta-yüksek (7-8 saat/gün)",
            sourceName = "Tropica & Flowgrow", sourceUrl = "https://tropica.com"
        )
    )
}
