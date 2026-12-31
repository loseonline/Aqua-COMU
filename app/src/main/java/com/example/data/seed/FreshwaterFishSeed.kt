package com.example.data.seed

import com.example.data.local.SpeciesEntity

object FreshwaterFishSeed {
    fun getAll(): List<SpeciesEntity> = listOf(
        // CANLI DOĞURANLAR
        fishSpecies(
            "guppy", "Lepistes", "Guppy", "Poecilia reticulata", "Poeciliidae", "FRESH", "Canlı doğuranlar",
            "Kuzeydoğu Güney Amerika, Trinidad", "Sıcak nehir kıyıları ve bitkili sığ akıntılar",
            Triple(22.0, 25.0, 28.0), Triple(6.8, 7.4, 8.0), "8-18 dGH", "4-10 dKH", "200-450 ppm",
            sizeCm = 5.0, lifespan = "2-3 yıl", level = "Üst / Orta", temperament = "Barışçıl", aggression = 1,
            schoolMin = 3, minLiters = 40, recLiters = 60, dietType = "HEPÇİL",
            foods = "Pul yem, mikro pelet, artemia, spirulina", difficulty = "KOLAY",
            goodMates = "Corydoras, Plati, Molly, Rasbora, Amano karides", badMates = "Yüzgeç ısıran tetralar, agresif cikletler",
            breeding = "Canlı doğuran; 1 erkek için 2-3 dişi oranı önerilir. Yavrular için yoğun moss."
        ),
        fishSpecies(
            "endler", "Endler", "Endler's Livebearer", "Poecilia wingei", "Poeciliidae", "FRESH", "Canlı doğuranlar",
            "Venezuela (Campoma lagünü)", "Sığ, güneşli, alg zengini mineral sular",
            Triple(24.0, 26.0, 29.0), Triple(7.0, 7.6, 8.2), "10-20 dGH", "6-12 dKH", "250-500 ppm",
            sizeCm = 3.5, lifespan = "2-3 yıl", level = "Üst / Orta", temperament = "Barışçıl", aggression = 1,
            schoolMin = 4, minLiters = 30, recLiters = 45, dietType = "HEPÇİL",
            foods = "Mikro granül, ince pul yem, canlı artemia", difficulty = "KOLAY",
            goodMates = "Neocaridina karides, Otocinclus, Ember tetra", badMates = "Lepistes (melezleşme riski), büyük avcı balıklar"
        ),
        fishSpecies(
            "molly", "Molly", "Common Molly", "Poecilia sphenops", "Poeciliidae", "FRESH", "Canlı doğuranlar",
            "Meksika - Kolombiya", "Sert tatlı ve hafif acı kıyı suları",
            Triple(24.0, 26.0, 28.0), Triple(7.2, 7.8, 8.4), "12-25 dGH", "6-15 dKH", "280-600 ppm",
            salinityRange = 0.0 to 5.0, salinityNote = "Tatlı suda yaşar; hafif acı suyu tolere eder (0-5 ppt).",
            sizeCm = 9.0, lifespan = "3-5 yıl", level = "Üst / Orta", temperament = "Barışçıl", aggression = 2,
            schoolMin = 3, minLiters = 80, recLiters = 120, dietType = "OTÇUL",
            foods = "Alg bazlı yem, spirulina, haşlanmış kabak, pul yem", difficulty = "KOLAY",
            goodMates = "Plati, Kılıçkuyruk, büyük Corydoras", badMates = "Yumuşak asidik su balıkları (Discus, Kardinal)"
        ),
        fishSpecies(
            "platy", "Plati", "Platy", "Xiphophorus maculatus", "Poeciliidae", "FRESH", "Canlı doğuranlar",
            "Orta Amerika (Meksika, Guatemala)", "Yavaş akan yoğun bitkili dere ve hendekler",
            Triple(20.0, 24.0, 27.0), Triple(7.0, 7.6, 8.2), "10-20 dGH", "5-12 dKH", "200-450 ppm",
            sizeCm = 6.0, lifespan = "3-4 yıl", level = "Orta", temperament = "Barışçıl", aggression = 1,
            schoolMin = 3, minLiters = 60, recLiters = 80, dietType = "HEPÇİL",
            foods = "Pul yem, spirulina, dondurulmuş kan kurdu", difficulty = "KOLAY",
            goodMates = "Lepistes, Corydoras, Zebra danio, Rasbora", badMates = "Büyük cikletler, Betta (renkli kuyruklu formlar)"
        ),
        fishSpecies(
            "swordtail", "Kılıçkuyruk", "Swordtail", "Xiphophorus hellerii", "Poeciliidae", "FRESH", "Canlı doğuranlar",
            "Orta Amerika", "Bitkili orta akıntılı ırmak ve kaynaklar",
            Triple(22.0, 25.0, 28.0), Triple(7.0, 7.6, 8.2), "12-24 dGH", "6-12 dKH", "220-500 ppm",
            sizeCm = 12.0, lifespan = "3-5 yıl", level = "Orta", temperament = "Barışçıl", aggression = 2,
            schoolMin = 3, minLiters = 100, recLiters = 140, dietType = "HEPÇİL",
            foods = "Spirulina, granül, su piresi, artemia", difficulty = "KOLAY",
            goodMates = "Molly, Plati, Ancistrus, Rainbowfish", badMates = "İki baskın erkek dar tankta çatışabilir"
        ),
        // TETRA VE SÜRÜ BALIKLARI
        fishSpecies(
            "neon_tetra", "Neon Tetra", "Neon Tetra", "Paracheirodon innesi", "Characidae", "FRESH", "Tetra ve sürü",
            "Amazon Havzası (Peru, Kolombiya)", "Karanlık tabanlı, yaprak döken yumuşak akarsular",
            Triple(21.0, 23.5, 26.0), Triple(5.5, 6.6, 7.2), "2-10 dGH", "1-4 dKH", "50-180 ppm",
            sizeCm = 3.5, lifespan = "5-8 yıl", level = "Orta", temperament = "Barışçıl", aggression = 1,
            schoolMin = 8, minLiters = 54, recLiters = 80, dietType = "HEPÇİL",
            foods = "Mikro granül, ezilmiş pul, dafni, artemia", difficulty = "KOLAY",
            goodMates = "Corydoras, Otocinclus, Rasbora, Amano", badMates = "Melek balığı (av riski), Oscar, büyük cikletler",
            diseases = "Neon tetra hastalığı (Pleistophora), beyaz benek"
        ),
        fishSpecies(
            "cardinal_tetra", "Kardinal Tetra", "Cardinal Tetra", "Paracheirodon axelrodi", "Characidae", "FRESH", "Tetra ve sürü",
            "Rio Negro & Orinoco Havzası", "Tannince zengin sıcak siyah su (blackwater) kolları",
            Triple(24.0, 27.0, 30.0), Triple(4.8, 6.0, 7.0), "1-6 dGH", "0-3 dKH", "30-130 ppm",
            sizeCm = 4.5, lifespan = "4-6 yıl", level = "Orta", temperament = "Barışçıl", aggression = 1,
            schoolMin = 8, minLiters = 60, recLiters = 100, dietType = "HEPÇİL",
            foods = "Mikro pelet, artemia, dondurulmuş cyclops", difficulty = "ORTA",
            goodMates = "Discus, Apistogramma, Ramirezi, Rummy nose", badMates = "Sert alkali su cikletleri, agresif avcılar"
        ),
        fishSpecies(
            "ember_tetra", "Ember Tetra", "Ember Tetra", "Hyphessobrycon amandae", "Characidae", "FRESH", "Tetra ve sürü",
            "Brezilya (Araguaia Havzası)", "Sığ, bitkili ve sakin orman suları",
            Triple(23.0, 26.0, 28.0), Triple(5.8, 6.6, 7.2), "3-10 dGH", "1-5 dKH", "70-200 ppm",
            sizeCm = 2.0, lifespan = "3-4 yıl", level = "Orta", temperament = "Barışçıl", aggression = 1,
            schoolMin = 10, minLiters = 30, recLiters = 45, dietType = "HEPÇİL",
            foods = "Nano granül, toz yem, mikro kurt", difficulty = "KOLAY",
            goodMates = "Neocaridina karides, Otocinclus, cüce Corydoras", badMates = "Büyük/hızlı balıklar yem rekabeti yaratır"
        ),
        fishSpecies(
            "rummynose_tetra", "Rummy Nose Tetra", "Rummy-nose Tetra", "Hemigrammus rhodostomus", "Characidae", "FRESH", "Tetra ve sürü",
            "Aşağı Amazon Havzası", "Loş ışıklı, oksijenli yumuşak akarsular",
            Triple(24.0, 26.5, 29.0), Triple(5.5, 6.5, 7.0), "2-8 dGH", "1-4 dKH", "50-160 ppm",
            sizeCm = 5.0, lifespan = "5-7 yıl", level = "Orta", temperament = "Barışçıl", aggression = 1,
            schoolMin = 8, minLiters = 80, recLiters = 120, dietType = "HEPÇİL",
            foods = "Mikro pelet, pul yem, dafni", difficulty = "ORTA",
            goodMates = "Discus, Kardinal tetra, Corydoras", badMates = "Yeni kurulmuş/döngüsü tamamlanmamış tanklar"
        ),
        fishSpecies(
            "black_skirt_tetra", "Black Skirt Tetra", "Black Skirt Tetra", "Gymnocorymbus ternetzi", "Characidae", "FRESH", "Tetra ve sürü",
            "Paraguay & Rio Negro", "Yavaş akan bitkili dere kıyıları",
            Triple(20.0, 24.0, 27.0), Triple(6.0, 7.0, 7.5), "4-14 dGH", "2-8 dKH", "120-300 ppm",
            sizeCm = 6.0, lifespan = "4-6 yıl", level = "Orta", temperament = "Yarı agresif", aggression = 2,
            schoolMin = 6, minLiters = 75, recLiters = 100, dietType = "HEPÇİL",
            foods = "Pul yem, granül, kan kurdu", difficulty = "KOLAY",
            goodMates = "Diğer hızlı tetralar, Corydoras, Zebra danio", badMates = "Uzun yüzgeçli Betta ve Melek (ısırma riski)"
        ),
        fishSpecies(
            "glowlight_tetra", "Glowlight Tetra", "Glowlight Tetra", "Hemigrammus erythrozonus", "Characidae", "FRESH", "Tetra ve sürü",
            "Guyana (Essequibo Nehri)", "Gölgeli orman içi sığ dereler",
            Triple(23.0, 25.5, 28.0), Triple(5.8, 6.7, 7.3), "2-10 dGH", "1-5 dKH", "70-200 ppm",
            sizeCm = 4.0, lifespan = "4-5 yıl", level = "Orta", temperament = "Barışçıl", aggression = 1,
            schoolMin = 8, minLiters = 54, recLiters = 80, dietType = "HEPÇİL",
            foods = "Mikro pul, granül, artemia", difficulty = "KOLAY",
            goodMates = "Neon, Corydoras, İnci gurami", badMates = "Büyük avcı cikletler"
        ),
        fishSpecies(
            "serpae_tetra", "Serpae Tetra", "Serpae Tetra", "Hyphessobrycon eques", "Characidae", "FRESH", "Tetra ve sürü",
            "Amazon ve Paraguay Havzası", "Kök ve yaprak döküntülü yavaş nehirler",
            Triple(22.0, 25.0, 27.5), Triple(5.8, 6.8, 7.5), "4-14 dGH", "2-7 dKH", "120-280 ppm",
            sizeCm = 4.5, lifespan = "5-7 yıl", level = "Orta", temperament = "Yarı agresif", aggression = 3,
            schoolMin = 8, minLiters = 80, recLiters = 110, dietType = "HEPÇİL",
            foods = "Granül, pul yem, dondurulmuş kan kurdu", difficulty = "KOLAY",
            goodMates = "Kısa yüzgeçli hızlı balıklar, Pleco, Corydoras", badMates = "Betta, Lepistes, Melek (yüzgeç tırtıklama)"
        ),
        // LABİRENT BALIKLARI
        fishSpecies(
            "betta", "Betta Splendens", "Siamese Fighting Fish", "Betta splendens", "Osphronemidae", "FRESH", "Labirent balıkları",
            "Tayland, Kamboçya, Vietnam", "Sıcak, durgun pirinç tarlaları ve bitkili bataklıklar",
            Triple(24.0, 26.5, 29.0), Triple(6.2, 6.9, 7.5), "3-12 dGH", "1-6 dKH", "100-280 ppm",
            sizeCm = 6.5, lifespan = "3-5 yıl", level = "Üst / Orta", temperament = "Bölgeci", aggression = 4,
            schoolMin = 1, minLiters = 20, recLiters = 35, dietType = "ETÇİL",
            foods = "Betta peleti, kan kurdu, artemia, dafni", difficulty = "KOLAY",
            flowNeed = "Çok düşük akıntı (büyük yüzgeçler yorulur)",
            goodMates = "Nerite salyangozu, Amano (mizaca bağlı), sakin Corydoras (40L+)", badMates = "Başka erkek Betta, Lepistes, yüzgeç ısıran tetralar"
        ),
        fishSpecies(
            "dwarf_gourami", "Cüce Gurami", "Dwarf Gourami", "Trichogaster lalius", "Osphronemidae", "FRESH", "Labirent balıkları",
            "Hindistan, Bangladeş", "Yoğun su üstü bitkili durgun göletler",
            Triple(22.0, 25.5, 28.0), Triple(6.0, 7.0, 7.5), "4-12 dGH", "2-6 dKH", "100-260 ppm",
            sizeCm = 6.0, lifespan = "3-4 yıl", level = "Üst / Orta", temperament = "Barışçıl", aggression = 2,
            schoolMin = 1, minLiters = 60, recLiters = 80, dietType = "HEPÇİL",
            foods = "Pul yem, mikro granül, spirulina, artemia", difficulty = "ORTA",
            diseases = "Cüce gurami iridovirüsü (DGIV), ülser, beyaz benek",
            goodMates = "Rasbora, Corydoras, Ember tetra", badMates = "Agresif labirent balıkları, hızlı barblar"
        ),
        fishSpecies(
            "pearl_gourami", "İnci Gurami", "Pearl Gourami", "Trichopodus leerii", "Osphronemidae", "FRESH", "Labirent balıkları",
            "Tayland, Malezya, Sumatra", "Asidik, gölgeli ve yüzer bitkili orman suları",
            Triple(24.0, 26.5, 29.0), Triple(5.5, 6.6, 7.5), "3-12 dGH", "1-5 dKH", "80-220 ppm",
            sizeCm = 12.0, lifespan = "5-8 yıl", level = "Üst / Orta", temperament = "Barışçıl", aggression = 1,
            schoolMin = 2, minLiters = 120, recLiters = 160, dietType = "HEPÇİL",
            foods = "Granül, pul yem, canlı artemia, sebze", difficulty = "KOLAY",
            goodMates = "Kardinal tetra, Rasbora, Corydoras, Otocinclus", badMates = "Yüzgeç ısıran barblar, agresif cikletler"
        ),
        fishSpecies(
            "honey_gourami", "Bal Guramisi", "Honey Gourami", "Trichogaster chuna", "Osphronemidae", "FRESH", "Labirent balıkları",
            "Hindistan & Bangladeş", "Durgun, bitkili sığ su kanalları",
            Triple(22.0, 25.5, 28.0), Triple(6.0, 6.8, 7.5), "4-12 dGH", "1-5 dKH", "90-240 ppm",
            sizeCm = 5.0, lifespan = "4-5 yıl", level = "Üst / Orta", temperament = "Barışçıl", aggression = 1,
            schoolMin = 2, minLiters = 45, recLiters = 65, dietType = "HEPÇİL",
            foods = "Mikro pelet, pul yem, dafni, artemia", difficulty = "KOLAY",
            goodMates = "Ember tetra, Kuhli loach, Neocaridina", badMates = "Büyük/gürültülü balıklar"
        ),
        fishSpecies(
            "paradise_fish", "Cennet Balığı", "Paradise Fish", "Macropodus opercularis", "Osphronemidae", "COLD", "Labirent balıkları",
            "Çin, Tayvan, Vietnam", "Serin pirinç tarlaları ve sığ kanallar",
            Triple(16.0, 21.0, 26.0), Triple(6.0, 7.2, 8.0), "5-18 dGH", "2-10 dKH", "120-350 ppm",
            sizeCm = 10.0, lifespan = "5-8 yıl", level = "Üst / Orta", temperament = "Yarı agresif", aggression = 4,
            schoolMin = 1, minLiters = 80, recLiters = 110, dietType = "ETÇİL",
            foods = "Granül, dondurulmuş kan kurdu, artemia", difficulty = "KOLAY",
            goodMates = "Zebra danio, dayanıklı soğuk su balıkları", badMates = "Karides, Lepistes, yavaş Japon balıkları"
        ),
        // CİKLETLER
        fishSpecies(
            "discus", "Discus", "Discus", "Symphysodon aequifasciatus", "Cichlidae", "FRESH", "Cikletler",
            "Amazon Havzası", "Çok sıcak, derin kökler arası yumuşak asidik sular",
            Triple(27.5, 29.0, 31.0), Triple(5.0, 6.2, 7.0), "1-6 dGH", "0-3 dKH", "40-150 ppm",
            sizeCm = 18.0, lifespan = "10-15 yıl", level = "Orta", temperament = "Barışçıl", aggression = 2,
            schoolMin = 5, minLiters = 250, recLiters = 350, dietType = "ETÇİL",
            foods = "Discus granülü, dana yüreği karışımı, dondurulmuş kan kurdu", difficulty = "UZMAN",
            waterChangePct = 40,
            goodMates = "Kardinal tetra, Rummy nose, Sterbai Corydoras", badMates = "Düşük ısı balıkları, hızlı agresif türler",
            diseases = "Hexamita (başta delik hastalığı), solungaç paraziti"
        ),
        fishSpecies(
            "angelfish", "Melek Balığı", "Freshwater Angelfish", "Pterophyllum scalare", "Cichlidae", "FRESH", "Cikletler",
            "Amazon & Orinoco", "Yavaş akan yoğun dikey bitkili nehirler",
            Triple(24.0, 26.5, 29.0), Triple(6.0, 6.8, 7.4), "3-10 dGH", "1-5 dKH", "80-220 ppm",
            sizeCm = 15.0, lifespan = "8-12 yıl", level = "Orta", temperament = "Yarı agresif", aggression = 3,
            schoolMin = 4, minLiters = 180, recLiters = 240, dietType = "HEPÇİL",
            foods = "Granül, pul yem, artemia, bezelye", difficulty = "ORTA",
            goodMates = "Büyük tetralar, Corydoras, Ancistrus", badMates = "Yetişkinde Neon tetra (yutabilir), yüzgeç ısıran barblar"
        ),
        fishSpecies(
            "ramirezi", "Ramirezi", "German Blue Ram", "Mikrogeophagus ramirezi", "Cichlidae", "FRESH", "Cikletler",
            "Orinoco Havzası", "Sıcak, açık kumlu ve yaprak döküntülü sığ akıntılar",
            Triple(26.0, 28.0, 30.0), Triple(5.2, 6.4, 7.0), "1-6 dGH", "0-3 dKH", "50-160 ppm",
            sizeCm = 6.5, lifespan = "2-4 yıl", level = "Alt / Orta", temperament = "Barışçıl", aggression = 2,
            schoolMin = 2, minLiters = 60, recLiters = 90, dietType = "HEPÇİL",
            foods = "Yüksek kaliteli mikro granül, artemia, kan kurdu", difficulty = "ZOR",
            goodMates = "Kardinal tetra, Otocinclus, Rummy nose", badMates = "Sert/soğuk su balıkları, iri bölgeci cikletler"
        ),
        fishSpecies(
            "apistogramma", "Apistogramma (Kakadu)", "Cockatoo Dwarf Cichlid", "Apistogramma cacatuoides", "Cichlidae", "FRESH", "Cikletler",
            "Peru, Amazon kolları", "Yaprak tabakalı sığ orman suları",
            Triple(24.0, 26.5, 29.0), Triple(5.5, 6.6, 7.4), "2-10 dGH", "1-5 dKH", "60-220 ppm",
            sizeCm = 8.0, lifespan = "3-5 yıl", level = "Alt / Orta", temperament = "Bölgeci", aggression = 3,
            schoolMin = 2, minLiters = 80, recLiters = 120, dietType = "ETÇİL",
            foods = "Batan granül, artemia, dondurulmuş kan kurdu", difficulty = "ORTA",
            goodMates = "Kalem balığı, Kardinal tetra, Otocinclus", badMates = "Dar tabanda başka Apistogramma veya Corydoras sürüsü"
        ),
        fishSpecies(
            "malawi_mbuna", "Malawi Mbuna Cikletleri", "Malawi Mbuna Cichlid", "Pseudotropheus demasoni", "Cichlidae", "FRESH", "Cikletler",
            "Malawi Gölü (Doğu Afrika)", "Yüksek pH'lı, berrak kayalık kıyı bölgeleri",
            Triple(24.0, 26.0, 28.0), Triple(7.8, 8.2, 8.6), "10-20 dGH", "8-14 dKH", "250-500 ppm",
            sizeCm = 10.0, lifespan = "7-10 yıl", level = "Orta / Alt", temperament = "Agresif", aggression = 5,
            schoolMin = 8, minLiters = 200, recLiters = 300, dietType = "OTÇUL",
            foods = "Spirulina pul/pelet, alg wafer, haşlanmış ıspanak", difficulty = "ORTA",
            substrate = "Aragonit veya mercan kırığı (pH tamponlar)",
            goodMates = "Diğer Malawi Mbuna türleri", badMates = "Tetralar, bitkiler, yumuşak su türleri"
        ),
        fishSpecies(
            "tanganyika_cichlid", "Tanganyika Cikletleri", "Tanganyika Shell Dweller", "Neolamprologus multifasciatus", "Cichlidae", "FRESH", "Cikletler",
            "Tanganyika Gölü", "Salyangoz kabuklarıyla kaplı çok alkali kumluk tabanlar",
            Triple(24.0, 26.0, 28.0), Triple(8.2, 8.8, 9.2), "10-20 dGH", "12-18 dKH", "350-600 ppm",
            sizeCm = 5.0, lifespan = "6-8 yıl", level = "Alt", temperament = "Bölgeci", aggression = 3,
            schoolMin = 4, minLiters = 60, recLiters = 100, dietType = "ETÇİL",
            foods = "Mikro granül, artemia, dondurulmuş dafni", difficulty = "ORTA",
            substrate = "İnce silis/aragonit kum + çok sayıda boş escargot kabuğu",
            goodMates = "Yüzeyde Cyprichromis (büyük tanklarda)", badMates = "Asidik su türleri, dip balıkları"
        ),
        fishSpecies(
            "oscar", "Oscar (Astronot)", "Oscar Cichlid", "Astronotus ocellatus", "Cichlidae", "FRESH", "Cikletler",
            "Amazon, Orinoco, Paraná", "Yavaş akan geniş nehir ve göl kıyıları",
            Triple(23.0, 26.0, 29.0), Triple(6.0, 7.0, 7.6), "5-15 dGH", "2-8 dKH", "150-350 ppm",
            sizeCm = 35.0, lifespan = "12-18 yıl", level = "Orta", temperament = "Agresif", aggression = 4,
            schoolMin = 1, minLiters = 350, recLiters = 500, dietType = "ETÇİL",
            foods = "Büyük ciklet peleti, karides parçası, dondurulmuş balık", difficulty = "ORTA",
            waterChangePct = 35,
            goodMates = "Büyük Pleco, Severum (500L+)", badMates = "Ağzına sığacak her balık, bitkili tanklar"
        ),
        fishSpecies(
            "flowerhorn", "Flowerhorn", "Flowerhorn Cichlid", "Amphilophus hybrid", "Cichlidae", "FRESH", "Cikletler",
            "Esaret melezi (Güneydoğu Asya)", "Doğal habitatı yok (kültür hibriti)",
            Triple(26.0, 28.5, 31.0), Triple(6.8, 7.5, 8.0), "6-16 dGH", "3-8 dKH", "180-400 ppm",
            sizeCm = 30.0, lifespan = "8-12 yıl", level = "Orta", temperament = "Agresif", aggression = 5,
            schoolMin = 1, minLiters = 300, recLiters = 400, dietType = "ETÇİL",
            foods = "Özel Flowerhorn peleti, karides, kan kurdu", difficulty = "ORTA",
            goodMates = "Tek bakılması şiddetle önerilir", badMates = "Hemen hemen tüm balık türleri",
            naturalVsCaptiveNote = "Flowerhorn yapay hibrit olduğundan doğal FishBase habitat kaydı bulunmaz."
        ),
        // DİP BALIKLARI
        fishSpecies(
            "corydoras", "Corydoras (Panda/Bronz)", "Corydoras Catfish", "Corydoras paleatus", "Callichthyidae", "FRESH", "Dip balıkları",
            "Güney Amerika", "Yumuşak kumlu, serin ve oksijenli nehir tabanları",
            Triple(20.0, 23.5, 26.0), Triple(6.0, 7.0, 7.6), "2-12 dGH", "1-6 dKH", "80-250 ppm",
            sizeCm = 6.5, lifespan = "6-10 yıl", level = "Alt", temperament = "Barışçıl", aggression = 1,
            schoolMin = 6, minLiters = 60, recLiters = 90, dietType = "HEPÇİL",
            foods = "Batan dip tableti, mikro pelet, kan kurdu", difficulty = "KOLAY",
            substrate = "Yuvarlak ince kum (bıyık aşınmasını önler)",
            goodMates = "Tetralar, Canlı doğuranlar, Rasbora, Karides", badMates = "Agresif dip cikletleri, keskin çakıl"
        ),
        fishSpecies(
            "ancistrus", "Ancistrus (Cüce Vatoz)", "Bristlenose Pleco", "Ancistrus cirrhosus", "Loricariidae", "FRESH", "Dip balıkları",
            "Arjantin, Amazon kolları", "Taşlı ve odunsu orta akıntılı dereler",
            Triple(22.0, 25.0, 28.0), Triple(6.2, 7.0, 7.8), "4-16 dGH", "2-8 dKH", "100-320 ppm",
            sizeCm = 13.0, lifespan = "8-12 yıl", level = "Alt", temperament = "Barışçıl", aggression = 1,
            schoolMin = 1, minLiters = 80, recLiters = 120, dietType = "OTÇUL",
            foods = "Alg tableti, haşlanmış kabak, salatalık, driftwood (selüloz)", difficulty = "KOLAY",
            goodMates = "Çoğu topluluk balığı, Discus, Melek", badMates = "İri agresif etçil balıklar"
        ),
        fishSpecies(
            "otocinclus", "Otocinclus", "Otocinclus Catfish", "Otocinclus vittatus", "Loricariidae", "FRESH", "Dip balıkları",
            "Orinoco & Amazon Havzası", "Oksijenli, alg kaplı bitkili sığ dereler",
            Triple(22.0, 25.0, 27.5), Triple(6.0, 6.8, 7.4), "2-12 dGH", "1-5 dKH", "80-240 ppm",
            sizeCm = 4.5, lifespan = "3-5 yıl", level = "Alt / Orta", temperament = "Barışçıl", aggression = 1,
            schoolMin = 6, minLiters = 54, recLiters = 80, dietType = "OTÇUL",
            foods = "Doğal biyofilm/yumuşak alg, haşlanmış kabak, spirulina tablet", difficulty = "ORTA",
            goodMates = "Karides, Tetralar, Rasbora, Betta", badMates = "Yeni kurulmuş algsiz tanklar, büyük avcılar"
        ),
        fishSpecies(
            "pleco_common", "Pleco (Leopar Vatoz)", "Common Pleco", "Pterygoplichthys pardalis", "Loricariidae", "FRESH", "Dip balıkları",
            "Amazon Havzası", "Geniş, yavaş-orta akıntılı nehirler",
            Triple(22.0, 26.0, 29.0), Triple(6.5, 7.2, 7.8), "4-16 dGH", "2-8 dKH", "120-350 ppm",
            sizeCm = 45.0, lifespan = "12-20 yıl", level = "Alt", temperament = "Barışçıl", aggression = 2,
            schoolMin = 1, minLiters = 400, recLiters = 600, dietType = "OTÇUL",
            foods = "Büyük alg wafer, sebze, driftwood", difficulty = "ORTA",
            goodMates = "Büyük Amerikan cikletleri, Oscar", badMates = "Küçük başlangıç akvaryumları (hızla büyür!)"
        ),
        fishSpecies(
            "kuhli_loach", "Kuhli Loach", "Kuhli Loach", "Pangio kuhlii", "Cobitidae", "FRESH", "Dip balıkları",
            "Endonezya, Malezya, Tayland", "Gölgeli, yumuşak yaprak tabanlı dere kıyıları",
            Triple(24.0, 26.5, 29.0), Triple(5.5, 6.6, 7.2), "2-10 dGH", "1-4 dKH", "60-200 ppm",
            sizeCm = 10.0, lifespan = "8-12 yıl", level = "Alt", temperament = "Barışçıl", aggression = 1,
            schoolMin = 6, minLiters = 60, recLiters = 90, dietType = "HEPÇİL",
            foods = "Dip tableti, dondurulmuş kan kurdu, artemia", difficulty = "KOLAY",
            substrate = "Çok ince kum (kazmayı sever)",
            goodMates = "Rasbora, Gurami, Ember tetra, Amano", badMates = "İri cikletler, sert/keskin taban çakılı"
        ),
        fishSpecies(
            "botia_clown", "Botia (Makrakanta)", "Clown Loach", "Chromobotia macracanthus", "Botiidae", "FRESH", "Dip balıkları",
            "Sumatra & Borneo", "Hızlı ve oksijenli nehirler",
            Triple(25.0, 27.5, 30.0), Triple(6.0, 6.8, 7.5), "2-12 dGH", "1-6 dKH", "80-240 ppm",
            sizeCm = 30.0, lifespan = "15-25 yıl", level = "Alt", temperament = "Barışçıl", aggression = 2,
            schoolMin = 5, minLiters = 400, recLiters = 600, dietType = "HEPÇİL",
            foods = "Dip tableti, salyangozlar, karides eti, sebze", difficulty = "ORTA",
            goodMates = "Büyük barblar, gökkuşağı balıkları", badMates = "Süs salyangozları (yer), küçük tanklar"
        ),
        // DİĞER & SOĞUK SU TÜRLERİ
        fishSpecies(
            "zebra_danio", "Zebra Danio", "Zebra Danio", "Danio rerio", "Cyprinidae", "COLD", "Diğer türler",
            "Hindistan & Bangladeş", "Serin, hızlı akan sığ nehir ve pirinç tarlaları",
            Triple(18.0, 22.0, 26.0), Triple(6.5, 7.2, 7.8), "5-15 dGH", "2-8 dKH", "120-320 ppm",
            sizeCm = 5.0, lifespan = "3-5 yıl", level = "Üst", temperament = "Barışçıl", aggression = 1,
            schoolMin = 8, minLiters = 60, recLiters = 90, dietType = "HEPÇİL",
            foods = "Pul yem, mikro granül, dafni", difficulty = "KOLAY",
            goodMates = "Beyaz bulut dağı balığı, Plati, Corydoras", badMates = "Ağır hareketli Betta (fazla hareketli)"
        ),
        fishSpecies(
            "rasbora_harlequin", "Rasbora (Harlequin)", "Harlequin Rasbora", "Trigonostigma heteromorpha", "Danionidae", "FRESH", "Diğer türler",
            "Malezya, Sumatra, Tayland", "Asidik, bitkili orman içi siyah sular",
            Triple(23.0, 25.5, 28.0), Triple(5.8, 6.7, 7.5), "2-12 dGH", "1-5 dKH", "60-220 ppm",
            sizeCm = 4.5, lifespan = "5-8 yıl", level = "Orta", temperament = "Barışçıl", aggression = 1,
            schoolMin = 8, minLiters = 54, recLiters = 80, dietType = "HEPÇİL",
            foods = "Mikro granül, pul yem, artemia", difficulty = "KOLAY",
            goodMates = "İnci gurami, Kardinal tetra, Kuhli, Karides", badMates = "Büyük avcı balıklar"
        ),
        fishSpecies(
            "rainbowfish", "Gökkuşağı Balığı (Boesemani)", "Boesemani Rainbowfish", "Melanotaenia boesemani", "Melanotaeniidae", "FRESH", "Diğer türler",
            "Batı Papua (Ayamaru Gölleri)", "Berrak, bitkili ve mineralli göl kıyıları",
            Triple(24.0, 26.5, 29.0), Triple(7.0, 7.6, 8.2), "8-18 dGH", "4-10 dKH", "200-420 ppm",
            sizeCm = 11.0, lifespan = "5-8 yıl", level = "Orta / Üst", temperament = "Barışçıl", aggression = 1,
            schoolMin = 6, minLiters = 160, recLiters = 220, dietType = "HEPÇİL",
            foods = "Pul yem, granül, spirulina, artemia", difficulty = "KOLAY",
            goodMates = "Diğer gökkuşağı türleri, Corydoras, Ancistrus", badMates = "Durgun/asidik küçük tanklar"
        ),
        fishSpecies(
            "killifish", "Killifish (Gardner)", "Golden Wonder / Gardneri Killifish", "Fundulopanchax gardneri", "Nothobranchiidae", "FRESH", "Diğer türler",
            "Nijerya & Kamerun", "Sığ orman su birikintileri ve bitkili dereler",
            Triple(21.0, 24.0, 27.0), Triple(6.0, 6.9, 7.4), "4-12 dGH", "1-5 dKH", "80-240 ppm",
            sizeCm = 6.5, lifespan = "2-4 yıl", level = "Üst / Orta", temperament = "Yarı agresif", aggression = 3,
            schoolMin = 2, minLiters = 54, recLiters = 80, dietType = "ETÇİL",
            foods = "Dondurulmuş kan kurdu, artemia, yüzen pelet", difficulty = "ORTA",
            goodMates = "Zırhlı dip balıkları, benzer boy hızlı türler", badMates = "Küçük karidesler, üst yüzgeçli çok sakin türler (kapak şart!)"
        ),
        fishSpecies(
            "goldfish", "Japon Balığı (Fantail/Oranda)", "Fancy Goldfish", "Carassius auratus", "Cyprinidae", "COLD", "Diğer türler",
            "Doğu Asya (kültür formları)", "Serin, oksijenli gölet ve yavaş nehirler",
            Triple(16.0, 20.0, 24.0), Triple(7.0, 7.5, 8.2), "8-18 dGH", "4-10 dKH", "180-450 ppm",
            sizeCm = 20.0, lifespan = "10-20 yıl", level = "Orta", temperament = "Barışçıl", aggression = 1,
            schoolMin = 2, minLiters = 120, recLiters = 180, dietType = "HEPÇİL",
            foods = "Batan Japon peleti, haşlanmış bezelye, spirulina", difficulty = "KOLAY",
            waterChangePct = 35,
            goodMates = "Diğer yavaş süslü Japon balıkları", badMates = "Tropikal balıklar, Pleco (vücut mukozasını emebilir)"
        ),
        fishSpecies(
            "koi", "Koi", "Koi Carp", "Cyprinus rubrofuscus", "Cyprinidae", "COLD", "Diğer türler",
            "Japonya / Doğu Asya", "Geniş, serin ve güçlü filtreli havuzlar",
            Triple(8.0, 19.0, 26.0), Triple(7.0, 7.6, 8.4), "8-18 dGH", "5-12 dKH", "200-450 ppm",
            sizeCm = 70.0, lifespan = "25-40 yıl", level = "Orta / Alt", temperament = "Barışçıl", aggression = 1,
            schoolMin = 3, minLiters = 2000, recLiters = 4000, dietType = "HEPÇİL",
            foods = "Koi peleti, buğday özlü serin su yemi, sebze", difficulty = "ORTA",
            goodMates = "Diğer Koi ve büyük havuz balıkları", badMates = "Ev tipi küçük akvaryumlar için kesinlikle uygun değildir"
        ),
        fishSpecies(
            "pea_puffer", "Cüce Kirpi Balığı", "Pea Puffer", "Carinotetraodon travancoricus", "Tetraodontidae", "FRESH", "Diğer türler",
            "Hindistan (Kerala)", "Bitkili ve salyangoz zengini nehirler",
            Triple(23.0, 25.5, 28.0), Triple(6.5, 7.2, 7.8), "4-12 dGH", "2-6 dKH", "100-260 ppm",
            sizeCm = 3.0, lifespan = "4-6 yıl", level = "Orta", temperament = "Bölgeci", aggression = 4,
            schoolMin = 6, minLiters = 60, recLiters = 80, dietType = "ETÇİL",
            foods = "Canlı salyangoz, dondurulmuş kan kurdu, artemia", difficulty = "ORTA",
            goodMates = "Tür akvaryumu (Otocinclus risklidir)", badMates = "Uzun yüzgeçli balıklar, süs karidesleri"
        ),
        fishSpecies(
            "freshwater_stingray", "Tatlı Su Vatozu (Motoroi)", "Ocellate River Stingray", "Potamotrygon motoro", "Potamotrygonidae", "FRESH", "Diğer türler",
            "Amazon, Orinoco, Paraná", "Yumuşak kumlu geniş tropikal nehirler",
            Triple(25.0, 27.5, 30.0), Triple(6.0, 6.8, 7.4), "2-8 dGH", "1-4 dKH", "60-180 ppm",
            sizeCm = 60.0, lifespan = "15-20 yıl", level = "Alt", temperament = "Yarı agresif", aggression = 3,
            schoolMin = 1, minLiters = 1000, recLiters = 1500, dietType = "ETÇİL",
            foods = "Karides, midye, balık parçaları, özel batan pelet", difficulty = "UZMAN",
            substrate = "İnce silis kum (disk yanığı/kesiği önlenir; zehirli diken uyarısı!)",
            goodMates = "Arowana, büyük sakin Güney Amerika türleri", badMates = "Vatozlar/Pleco (mukoza emebilir), küçük balıklar"
        )
    )
}
