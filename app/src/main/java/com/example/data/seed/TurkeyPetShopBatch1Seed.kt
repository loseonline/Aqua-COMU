package com.example.data.seed

import com.example.data.local.SpeciesEntity

/**
 * Türkiye akvaryum piyasasında yaygın satılan türler — 1. Parti (25 benzersiz, yinelenmemiş tür).
 *
 * YASAL DURUM NOTU:
 * 21 Şubat 2026 tarihli ve 33175 sayılı Resmî Gazete'de yayımlanan
 * "İstilacı Yabancı Türlerin Girişinin ve Yayılmasının Önlenmesi ile Yönetimi Hakkında Yönetmelik"
 * kapsamında Ulusal İstilacı Yabancı Tür Listesi (UİST) yönetmelik ana metni dışında ayrıca
 * Tarım ve Orman Bakanlığı / DKMP tarafından yayımlanmaktadır.
 * Bu nedenle resmî UİST ek listesiyle birebir doğrulanamayan kayıtlar dürüstçe "Doğrulanmadı" olarak işaretlenmiştir.
 */
object TurkeyPetShopBatch1Seed {
    fun getAll(): List<SpeciesEntity> = listOf(
        // === TATLI SU & SOĞUK SU BALIKLARI (9) ===
        fishSpecies(
            "tiger_barb", "Kaplan Barb", "Tiger Barb", "Puntigrus tetrazona", "Cyprinidae", "FRESH", "Barblar",
            "Sumatra & Borneo", "Berrak ve orta akıntılı orman dereleri",
            Triple(22.0, 25.0, 27.5), Triple(6.2, 7.0, 7.6), "5-14 dGH", "2-8 dKH", "100-280 ppm",
            sizeCm = 7.0, lifespan = "5-7 yıl", level = "Orta", temperament = "Yarı agresif", aggression = 3,
            schoolMin = 8, minLiters = 90, recLiters = 130, dietType = "HEPÇİL",
            foods = "Pul yem, mikro granül, spirulina, artemia", difficulty = "KOLAY",
            goodMates = "Kısa yüzgeçli hızlı balıklar, Corydoras, Zebra danio", badMates = "Betta, Melek, Lepistes (yüzgeç ısırma riski)",
            sourceName = "FishBase & SeriouslyFish", sourceUrl = "https://www.fishbase.se"
        ),
        fishSpecies(
            "cherry_barb", "Kiraz Barb", "Cherry Barb", "Puntius titteya", "Cyprinidae", "FRESH", "Barblar",
            "Sri Lanka", "Gölgeli ve yaprak döküntülü sığ dere kıyıları",
            Triple(22.0, 25.0, 27.5), Triple(6.0, 6.8, 7.5), "4-14 dGH", "2-8 dKH", "90-260 ppm",
            sizeCm = 5.0, lifespan = "4-6 yıl", level = "Orta / Alt", temperament = "Barışçıl", aggression = 1,
            schoolMin = 6, minLiters = 60, recLiters = 90, dietType = "HEPÇİL",
            foods = "Mikro granül, pul yem, dondurulmuş dafni, spirulina", difficulty = "KOLAY",
            goodMates = "Tetralar, Rasbora, Corydoras, İnci gurami", badMates = "Büyük avcı cikletler",
            sourceName = "FishBase & SeriouslyFish", sourceUrl = "https://www.fishbase.se"
        ),
        fishSpecies(
            "white_cloud", "Beyaz Bulut Dağı Balığı", "White Cloud Mountain Minnow", "Tanichthys albonubes", "Tanichthyidae", "COLD", "Soğuk su sürü",
            "Güney Çin & Vietnam", "Serin, berrak dağ akıntıları",
            Triple(16.0, 20.0, 23.0), Triple(6.5, 7.2, 7.8), "4-14 dGH", "2-8 dKH", "100-300 ppm",
            sizeCm = 4.0, lifespan = "3-5 yıl", level = "Üst / Orta", temperament = "Barışçıl", aggression = 1,
            schoolMin = 8, minLiters = 45, recLiters = 65, dietType = "HEPÇİL",
            foods = "Mikro pul yem, nano granül, dafni, artemia", difficulty = "KOLAY",
            goodMates = "Zebra danio, Hillstream loach, Neocaridina karides", badMates = "Sıcak tropikal balıklar (26°C+ yorucudur)",
            sourceName = "FishBase & SeriouslyFish", sourceUrl = "https://www.fishbase.se"
        ),
        fishSpecies(
            "corydoras_sterbai", "Sterbai Çöpçü", "Sterbai Corydoras", "Corydoras sterbai", "Callichthyidae", "FRESH", "Dip balıkları",
            "Brezilya & Bolivya (Guaporé)", "Sıcak, yumuşak kumlu tropikal dere tabanları",
            Triple(24.0, 26.5, 29.0), Triple(6.0, 6.8, 7.4), "2-10 dGH", "1-5 dKH", "70-220 ppm",
            sizeCm = 6.5, lifespan = "8-12 yıl", level = "Alt", temperament = "Barışçıl", aggression = 1,
            schoolMin = 6, minLiters = 75, recLiters = 110, dietType = "HEPÇİL",
            foods = "Batan dip tableti, mikro pelet, dondurulmuş kan kurdu", difficulty = "KOLAY",
            substrate = "İnce yuvarlak kum (bıyıkları korur)",
            goodMates = "Discus, Kardinal tetra, Melek, Rasbora", badMates = "Keskin bazalt/çakıl, agresif dip cikletleri",
            sourceName = "FishBase & PlanetCatfish", sourceUrl = "https://www.fishbase.se"
        ),
        fishSpecies(
            "corydoras_panda", "Panda Çöpçü", "Panda Corydoras", "Corydoras panda", "Callichthyidae", "FRESH", "Dip balıkları",
            "Peru (Ucayali Havzası)", "Serin, oksijeni bol kumluk orman nehirleri",
            Triple(20.0, 23.0, 25.5), Triple(6.0, 6.8, 7.4), "2-10 dGH", "1-5 dKH", "70-220 ppm",
            sizeCm = 5.0, lifespan = "6-10 yıl", level = "Alt", temperament = "Barışçıl", aggression = 1,
            schoolMin = 6, minLiters = 60, recLiters = 90, dietType = "HEPÇİL",
            foods = "Batan wafer, mikro granül, artemia", difficulty = "ORTA",
            substrate = "İnce silis/dere kumu",
            goodMates = "Neon tetra, Otocinclus, Ember tetra, Karides", badMates = "Yüksek sıcaklıklı (28°C+) Discus tankları",
            sourceName = "FishBase & SeriouslyFish", sourceUrl = "https://www.fishbase.se"
        ),
        fishSpecies(
            "siamese_algae_eater", "Siyam Alg Yiyici (SAE)", "Siamese Algae Eater", "Crossocheilus oblongus", "Cyprinidae", "FRESH", "Alg yiyiciler",
            "Tayland, Malezya, Endonezya", "Oksijenli, taşlı ve akıntılı nehirler",
            Triple(23.0, 25.5, 28.0), Triple(6.5, 7.0, 7.6), "4-14 dGH", "2-8 dKH", "100-300 ppm",
            sizeCm = 15.0, lifespan = "8-10 yıl", level = "Alt / Orta", temperament = "Barışçıl", aggression = 1,
            schoolMin = 3, minLiters = 150, recLiters = 220, dietType = "OTÇUL",
            foods = "Fırça/saç algi, spirulina tableti, haşlanmış kabak", difficulty = "KOLAY",
            goodMates = "Büyük bitkili topluluk tankları, Rasbora, Gurami", badMates = "Dar nano tanklar (hızlı ve iri büyür)",
            sourceName = "FishBase & SeriouslyFish", sourceUrl = "https://www.fishbase.se"
        ),
        fishSpecies(
            "sailfin_molly", "Yelken Yüzgeçli Molly", "Sailfin Molly", "Poecilia velifera", "Poeciliidae", "FRESH", "Canlı doğuranlar",
            "Meksika (Yucatán)", "Güneşli, mineralli ve hafif acı kıyı göletleri",
            Triple(24.0, 26.5, 28.5), Triple(7.4, 7.9, 8.4), "14-26 dGH", "8-16 dKH", "300-650 ppm",
            salinityRange = 0.0 to 10.0, salinityNote = "Sert tatlı suda veya hafif acı suda (0-10 ppt) sağlıklı yaşar.",
            sizeCm = 14.0, lifespan = "3-5 yıl", level = "Üst / Orta", temperament = "Barışçıl", aggression = 2,
            schoolMin = 3, minLiters = 120, recLiters = 160, dietType = "OTÇUL",
            foods = "Spirulina pul, alg wafer, haşlanmış bezelye", difficulty = "KOLAY",
            goodMates = "Diğer canlı doğuranlar, sert su balıkları", badMates = "Yumuşak asidik su türleri (Discus, Kardinal)",
            sourceName = "FishBase & SeriouslyFish", sourceUrl = "https://www.fishbase.se"
        ),
        fishSpecies(
            "kribensis", "Kribensis Ciklet", "Kribensis Cichlid", "Pelvicachromis pulcher", "Cichlidae", "FRESH", "Cüce cikletler",
            "Nijerya & Kamerun", "Bitkili, mağaralı yavaş akan nehir kıyıları",
            Triple(24.0, 26.0, 28.0), Triple(6.0, 7.0, 7.6), "4-12 dGH", "2-6 dKH", "90-260 ppm",
            sizeCm = 10.0, lifespan = "5-8 yıl", level = "Alt / Orta", temperament = "Bölgeci", aggression = 3,
            schoolMin = 2, minLiters = 80, recLiters = 120, dietType = "HEPÇİL",
            foods = "Batan ciklet granülü, spirulina, artemia, kan kurdu", difficulty = "KOLAY",
            goodMates = "Orta/üst seviye tetralar, Rasbora, Gökkuşağı balıkları", badMates = "Yavrulama döneminde küçük dip balıkları ve karidesler",
            sourceName = "FishBase & SeriouslyFish", sourceUrl = "https://www.fishbase.se"
        ),
        fishSpecies(
            "electric_yellow_lab", "Sarı Prenses", "Electric Yellow Cichlid", "Labidochromis caeruleus", "Cichlidae", "FRESH", "Malawi cikletleri",
            "Malawi Gölü (Doğu Afrika)", "Kayalık, yüksek pH'lı berrak göl kıyıları",
            Triple(24.0, 26.0, 28.0), Triple(7.8, 8.2, 8.6), "10-20 dGH", "8-14 dKH", "250-500 ppm",
            sizeCm = 10.0, lifespan = "7-10 yıl", level = "Orta / Alt", temperament = "Yarı agresif", aggression = 3,
            schoolMin = 5, minLiters = 200, recLiters = 300, dietType = "HEPÇİL",
            foods = "Dengeli spirulina ağırlıklı ciklet peleti, mysis, bezelye", difficulty = "KOLAY",
            substrate = "Aragonit veya mercan kırığı kum + bol kaya mağarası",
            goodMates = "Diğer barışçıl Malawi Mbuna türleri", badMates = "Tetralar, bitkili yumuşak su tankları",
            sourceName = "FishBase & SeriouslyFish", sourceUrl = "https://www.fishbase.se"
        ),

        // === DENİZ BALIKLARI (5) ===
        fishSpecies(
            "six_line_wrasse", "Six-Line Wrasse", "Six-Line Wrasse", "Pseudocheilinus hexataenia", "Labridae", "SALT", "Wrasse türleri",
            "Hint-Pasifik & Kızıldeniz", "Dallanmış mercanlar arası kaya yarıkları",
            Triple(24.0, 25.5, 27.5), Triple(8.0, 8.2, 8.4), "dKH: 8-11", "8-11 dKH", "RO/DI + Deniz Tuzu",
            salinityRange = 33.0 to 36.0, salinityNote = "35 ppt (1.025 SG).",
            sizeCm = 8.0, lifespan = "5-8 yıl", level = "Orta / Kaya", temperament = "Yarı agresif", aggression = 3,
            schoolMin = 1, minLiters = 120, recLiters = 160, dietType = "ETÇİL",
            foods = "Mysis, artemia, mikro deniz granülü (zararlı kurtları da yer)", difficulty = "KOLAY",
            goodMates = "Palyaço, Tang, Chromis", badMates = "Mandarinfish (kopepod rekabeti), yeni eklenen küçük wrasse türleri",
            sourceName = "FishBase & ReefBase", sourceUrl = "https://www.fishbase.se"
        ),
        fishSpecies(
            "royal_dottyback", "Bicolor Dottyback", "Royal / Bicolor Dottyback", "Pictichromis paccagnellae", "Pseudochromidae", "SALT", "Diğer deniz balıkları",
            "Batı Pasifik & Endonezya", "Resif çıkıntıları ve derin kaya mağaraları",
            Triple(24.0, 25.5, 27.5), Triple(8.0, 8.2, 8.4), "dKH: 8-11", "8-11 dKH", "RO/DI + Deniz Tuzu",
            salinityRange = 34.0 to 36.0, salinityNote = "35 ppt (1.025 SG).",
            sizeCm = 7.0, lifespan = "5-7 yıl", level = "Kaya / Alt", temperament = "Bölgeci", aggression = 4,
            schoolMin = 1, minLiters = 110, recLiters = 160, dietType = "ETÇİL",
            foods = "Mysis, zenginleştirilmiş artemia, deniz granülü", difficulty = "KOLAY",
            goodMates = "Palyaço, Tang, dayanıklı deniz balıkları", badMates = "Utangaç Firefish, süs karidesleri, diğer dottyback türleri",
            sourceName = "FishBase & ReefBase", sourceUrl = "https://www.fishbase.se"
        ),
        fishSpecies(
            "yellowtail_damsel", "Sarı Kuyruk Damsel", "Yellowtail Blue Damselfish", "Chrysiptera parasema", "Pomacentridae", "SALT", "Diğer deniz balıkları",
            "Batı Pasifik", "Sığ lagün mercan bahçeleri",
            Triple(24.0, 25.5, 27.5), Triple(8.0, 8.2, 8.4), "dKH: 8-11", "8-11 dKH", "RO/DI + Deniz Tuzu",
            salinityRange = 34.0 to 36.0, salinityNote = "35 ppt (1.025 SG).",
            sizeCm = 7.0, lifespan = "5-10 yıl", level = "Orta", temperament = "Yarı agresif", aggression = 3,
            schoolMin = 1, minLiters = 100, recLiters = 140, dietType = "HEPÇİL",
            foods = "Deniz pul yemi, mikro granül, mysis", difficulty = "KOLAY",
            goodMates = "Dayanıklı resif balıkları (son eklenen balık olması iyi olur)", badMates = "Çok utangaç küçük balıklar",
            sourceName = "FishBase & ReefBase", sourceUrl = "https://www.fishbase.se"
        ),
        fishSpecies(
            "diamond_goby", "Elmas Goby (Kum Eleyen)", "Diamond Watchman Goby", "Valenciennea puellaris", "Gobiidae", "SALT", "Gobiler ve blenniler",
            "Hint-Pasifik", "Mercan kumu tabanlı resif düzlükleri",
            Triple(24.0, 25.5, 27.5), Triple(8.0, 8.2, 8.4), "dKH: 8-11", "8-11 dKH", "RO/DI + Deniz Tuzu",
            salinityRange = 34.0 to 36.0, salinityNote = "35 ppt (1.025 SG).",
            sizeCm = 15.0, lifespan = "4-7 yıl", level = "Alt", temperament = "Barışçıl", aggression = 1,
            schoolMin = 1, minLiters = 120, recLiters = 180, dietType = "ETÇİL",
            foods = "Batan deniz peleti, mysis, artemia (kumu temizler ama file kapak şart!)", difficulty = "ORTA",
            substrate = "İnce aragonit kum (iri kırık mercan solungaçlara zarar verir)",
            goodMates = "Palyaço, Tang, Kardinal", badMates = "Yeni steril kumlu tanklar ve diğer kum eleyen gobiler",
            sourceName = "FishBase & ReefBase", sourceUrl = "https://www.fishbase.se"
        ),
        fishSpecies(
            "chalk_bass", "Tebeşir Bass (Chalk Bass)", "Chalk Bass", "Serranus tortugarum", "Serranidae", "SALT", "Diğer deniz balıkları",
            "Batı Atlantik & Karayipler", "Derin kumlu ve kayalık resif etekleri",
            Triple(23.5, 25.5, 27.0), Triple(8.0, 8.2, 8.4), "dKH: 8-11", "8-11 dKH", "RO/DI + Deniz Tuzu",
            salinityRange = 34.0 to 36.0, salinityNote = "35 ppt (1.025 SG).",
            sizeCm = 8.0, lifespan = "5-8 yıl", level = "Orta", temperament = "Barışçıl", aggression = 2,
            schoolMin = 1, minLiters = 110, recLiters = 160, dietType = "ETÇİL",
            foods = "Mysis, artemia, küçük deniz peleti", difficulty = "KOLAY",
            goodMates = "Ocellaris, Firefish, Tang, Mercanlar", badMates = "Çok küçük yavru karidesler",
            sourceName = "FishBase & ReefBase", sourceUrl = "https://www.fishbase.se"
        ),

        // === ACI SU BALIKLARI (2) ===
        fishSpecies(
            "knight_goby", "Şövalye Goby", "Knight Goby", "Stigmatogobius sadanundio", "Gobiidae", "BRACKISH", "Acı su balıkları",
            "Hindistan & Güneydoğu Asya", "Nehir ağızları ve mangrov kanalları",
            Triple(22.0, 25.0, 28.0), Triple(7.2, 7.8, 8.3), "8-18 dGH", "5-12 dKH", "Hafif acı su",
            salinityRange = 2.0 to 12.0, salinityNote = "Hafif acı su: 1.003-1.010 SG (deniz tuzu ile).",
            sizeCm = 9.0, lifespan = "4-6 yıl", level = "Alt", temperament = "Yarı agresif", aggression = 3,
            schoolMin = 1, minLiters = 60, recLiters = 90, dietType = "ETÇİL",
            foods = "Dondurulmuş kan kurdu, artemia, batan etçil pelet", difficulty = "ORTA",
            goodMates = "Molly, Figure 8 Puffer (gözlemle)", badMates = "Ağzına sığacak çok küçük balıklar",
            sourceName = "FishBase & SeriouslyFish", sourceUrl = "https://www.fishbase.se"
        ),
        fishSpecies(
            "indian_glassy_fish", "Hint Cam Balığı", "Indian Glassy Fish", "Parambassis ranga", "Ambassidae", "BRACKISH", "Acı su balıkları",
            "Hindistan, Bangladeş, Myanmar", "Durgun/yavaş akan nehir ağızları ve göletler",
            Triple(22.0, 25.5, 28.0), Triple(7.0, 7.6, 8.2), "8-16 dGH", "4-10 dKH", "Tatlı/hafif acı",
            salinityRange = 0.0 to 8.0, salinityNote = "Tatlı veya çok hafif acı suda (1.000-1.006 SG) yaşar; boyalı bireylerden kaçının!",
            sizeCm = 8.0, lifespan = "4-6 yıl", level = "Orta", temperament = "Barışçıl", aggression = 1,
            schoolMin = 6, minLiters = 75, recLiters = 110, dietType = "ETÇİL",
            foods = "Canlı/dondurulmuş artemia, dafni, mikro pelet", difficulty = "ORTA",
            goodMates = "Barışçıl hafif acı veya sert tatlı su türleri", badMates = "Çok iri hızlı avcı balıklar",
            sourceName = "FishBase & SeriouslyFish", sourceUrl = "https://www.fishbase.se"
        ),

        // === KARİDES, SALYANGOZ VE OMURGASIZLAR (5) ===
        fishSpecies(
            "blue_bolt_shrimp", "Blue Bolt (Tayvan Arı) Karides", "Blue Bolt Taiwan Bee Shrimp", "Caridina logemanni", "Atyidae", "FRESH", "Karidesler",
            "Seçici üretim (Güney Çin kökenli)", "Yumuşak, serin ve asidik su koşulları",
            Triple(19.0, 21.5, 23.5), Triple(5.8, 6.2, 6.5), "4-6 dGH", "0-1 dKH", "90-140 ppm",
            sizeCm = 2.8, lifespan = "1.5-2 yıl", level = "Alt", temperament = "Barışçıl", aggression = 1,
            schoolMin = 10, minLiters = 20, recLiters = 40, dietType = "HEPÇİL",
            foods = "Özel Caridina yemi, biyofilm tozu, haşlanmış yaprak", difficulty = "UZMAN",
            category = "SHRIMP", substrate = "Aktif karides toprağı (soil) + RO/DI ve GH+ tuzu",
            goodMates = "Sadece benzer Caridina formları", badMates = "Şebeke suyu, pH yükselten taşlar, bakır, balıklar",
            sourceName = "AquaInfo & Karides Yetiştiriciliği Kaynakları", sourceUrl = "https://www.seriouslyfish.com",
            confidence = "ORTA"
        ),
        fishSpecies(
            "assassin_snail", "Katil Salyangoz (Helena)", "Assassin Snail", "Clea helena", "Nassariidae", "FRESH", "Salyangozlar",
            "Güneydoğu Asya", "Kumlu ve yavaş akan nehir tabanları",
            Triple(20.0, 24.5, 28.0), Triple(6.8, 7.5, 8.2), "6-16 dGH", "3-10 dKH", "150-350 ppm",
            sizeCm = 2.5, lifespan = "2-3 yıl", level = "Alt / Kum", temperament = "Yarı agresif", aggression = 2,
            schoolMin = 1, minLiters = 20, recLiters = 40, dietType = "ETÇİL",
            foods = "İstenmeyen küçük salyangozlar, batan proteinli yem artığı", difficulty = "KOLAY",
            category = "SNAIL", substrate = "İnce kum (gömülmeyi sever)",
            goodMates = "Barışçıl balıklar, sağlıklı yetişkin karidesler", badMates = "Nerite, Mystery ve Rabbit gibi süs salyangozları (avlar!)",
            sourceName = "AquaInfo & SeriouslyFish", sourceUrl = "https://www.seriouslyfish.com"
        ),
        fishSpecies(
            "horned_nerite", "Boynuzlu Nerite Salyangoz", "Horned Nerite Snail", "Clithon corona", "Neritidae", "FRESH", "Salyangozlar",
            "Hint-Batı Pasifik", "Kıyı nehirleri ve berrak taşlı akarsular",
            Triple(20.0, 24.0, 27.0), Triple(7.0, 7.6, 8.2), "8-18 dGH", "4-10 dKH", "180-400 ppm",
            sizeCm = 2.0, lifespan = "2-4 yıl", level = "Cam / Kök", temperament = "Barışçıl", aggression = 1,
            schoolMin = 1, minLiters = 15, recLiters = 30, dietType = "OTÇUL",
            foods = "Cam/kaya algi, biyofilm (tatlı suda yumurtadan yavru çıkmaz)", difficulty = "KOLAY",
            category = "SNAIL",
            goodMates = "Karides, Betta, Tetralar, Nano tanklar", badMates = "Botia, Puffer, Katil salyangoz, bakır!",
            sourceName = "WoRMS & Akvaryum Rehberi", sourceUrl = "https://www.marinespecies.org"
        ),
        fishSpecies(
            "trochus_snail", "Trochus Deniz Salyangozu", "Banded Trochus Snail", "Trochus histrio", "Tegulidae", "SALT", "Deniz omurgasızları",
            "Hint-Pasifik", "Mercan kayalıkları ve algli sığ resifler",
            Triple(24.0, 25.5, 27.5), Triple(8.0, 8.2, 8.4), "dKH: 8-11", "8-11 dKH", "RO/DI + Deniz Tuzu",
            salinityRange = 34.0 to 36.0, salinityNote = "35 ppt (1.025 SG) sabit tuzluluk.",
            sizeCm = 5.0, lifespan = "2-4 yıl", level = "Kaya / Cam", temperament = "Barışçıl", aggression = 1,
            schoolMin = 1, minLiters = 40, recLiters = 75, dietType = "OTÇUL",
            foods = "Mikroalg ve diatom tabakası (ters düşerse kendi doğrulabilir)", difficulty = "KOLAY",
            category = "SNAIL",
            goodMates = "Tüm resif güvenli balıklar ve mercanlar", badMates = "Bakır ilaçları, Puffer/Triggerfish",
            sourceName = "WoRMS & ReefBase", sourceUrl = "https://www.marinespecies.org"
        ),
        fishSpecies(
            "fire_shrimp_marine", "Ateş Karidesi (Blood Shrimp)", "Blood Red Fire Shrimp", "Lysmata debelius", "Hippolytidae", "SALT", "Deniz omurgasızları",
            "Hint-Pasifik", "Loş resif mağaraları ve yarıklar",
            Triple(24.0, 25.5, 27.0), Triple(8.1, 8.2, 8.4), "dKH: 8-11", "8-11 dKH", "RO/DI + Deniz Tuzu",
            salinityRange = 34.0 to 36.0, salinityNote = "35 ppt (1.025-1.026 SG).",
            sizeCm = 6.0, lifespan = "2-4 yıl", level = "Kaya / Alt", temperament = "Barışçıl", aggression = 1,
            schoolMin = 1, minLiters = 75, recLiters = 110, dietType = "HEPÇİL",
            foods = "Mysis, artık yem, parazit temizliği", difficulty = "ORTA",
            category = "INVERT",
            goodMates = "Palyaço, Tang, Firefish, Mercanlar", badMates = "Bakır, Lionfish, büyük Hawkfish ve Triggerfish",
            sourceName = "WoRMS & ReefBase", sourceUrl = "https://www.marinespecies.org"
        ),

        // === SU BİTKİLERİ (4) ===
        fishSpecies(
            "plant_vallisneria", "Vallisneria (Saz Bitkisi)", "Tape Grass / Vallisneria", "Vallisneria spiralis", "Hydrocharitaceae", "FRESH", "Su bitkileri",
            "Avrupa, Afrika, Asya", "Güneşli, mineralli ve yavaş akan tatlı sular",
            Triple(18.0, 24.0, 28.0), Triple(6.5, 7.4, 8.2), "4-18 dGH", "2-10 dKH", "120-400 ppm",
            sizeCm = 60.0, lifespan = "Çok yıllık", level = "Arka plan", temperament = "Pasif", aggression = 0,
            schoolMin = 1, minLiters = 40, recLiters = 80, dietType = "FOTOSENTETİK",
            foods = "Kök tableti (sürgünlerle hızla yayılır)", difficulty = "KOLAY", category = "PLANT",
            lighting = "Orta", co2 = "Gerekli değil", nutrients = "Düşük-orta", growthRate = "Hızlı",
            substrate = "İnce kum veya bitki toprağı (rozet kök üstü açık kalsın)",
            sourceName = "Tropica & Kew POWO", sourceUrl = "https://tropica.com"
        ),
        fishSpecies(
            "plant_crypt_wendtii", "Cryptocoryne Wendtii", "Cryptocoryne Wendtii", "Cryptocoryne wendtii", "Araceae", "FRESH", "Su bitkileri",
            "Sri Lanka", "Gölgeli dere kıyıları",
            Triple(20.0, 25.0, 28.0), Triple(6.0, 7.2, 8.0), "3-16 dGH", "2-10 dKH", "100-380 ppm",
            sizeCm = 20.0, lifespan = "Çok yıllık", level = "Ön / Orta plan", temperament = "Pasif", aggression = 0,
            schoolMin = 1, minLiters = 20, recLiters = 45, dietType = "FOTOSENTETİK",
            foods = "Kök tableti (sürgünlerle çoğalır; yeni ortamda eriyip tekrar çıkar)", difficulty = "KOLAY", category = "PLANT",
            lighting = "Düşük-orta", co2 = "Gerekli değil", nutrients = "Kökten mikro ve demir", growthRate = "Yavaş-orta",
            substrate = "Besinli kum veya kök tableti eklenmiş ince kum",
            sourceName = "Tropica & Kew POWO", sourceUrl = "https://tropica.com"
        ),
        fishSpecies(
            "plant_ludwigia_repens", "Ludwigia Repens", "Creeping Primrose-Willow", "Ludwigia repens", "Onagraceae", "FRESH", "Su bitkileri",
            "Kuzey & Orta Amerika", "Güneşli, yavaş akan sığ su kenarları",
            Triple(20.0, 24.5, 28.0), Triple(6.0, 7.2, 7.8), "3-15 dGH", "2-8 dKH", "100-350 ppm",
            sizeCm = 40.0, lifespan = "Çok yıllık", level = "Orta / Arka plan", temperament = "Pasif", aggression = 0,
            schoolMin = 1, minLiters = 30, recLiters = 60, dietType = "FOTOSENTETİK",
            foods = "Sıvı NPK + demir (yüksek ışıkta kızarır)", difficulty = "KOLAY", category = "PLANT",
            lighting = "Orta-yüksek", co2 = "Opsiyonel (kızarma için yararlı)", nutrients = "Orta", growthRate = "Orta-hızlı",
            substrate = "Besinli taban veya ince dere kumu",
            sourceName = "Tropica & Kew POWO", sourceUrl = "https://tropica.com"
        ),
        fishSpecies(
            "plant_bacopa_caroliniana", "Bacopa Caroliniana", "Lemon Bacopa", "Bacopa caroliniana", "Plantaginaceae", "FRESH", "Su bitkileri",
            "Güneydoğu ABD", "Berrak, hafif akıntılı sığ sular",
            Triple(18.0, 24.0, 28.0), Triple(6.0, 7.2, 7.8), "3-14 dGH", "2-8 dKH", "100-320 ppm",
            sizeCm = 35.0, lifespan = "Çok yıllık", level = "Orta / Arka plan", temperament = "Pasif", aggression = 0,
            schoolMin = 1, minLiters = 25, recLiters = 50, dietType = "FOTOSENTETİK",
            foods = "Sıvı mikro + potasyum", difficulty = "KOLAY", category = "PLANT",
            lighting = "Orta", co2 = "Gerekli değil", nutrients = "Düşük-orta", growthRate = "Yavaş-orta",
            substrate = "İnce kum veya aktif bitki toprağı",
            sourceName = "Tropica & Kew POWO", sourceUrl = "https://tropica.com"
        )
    )
}
