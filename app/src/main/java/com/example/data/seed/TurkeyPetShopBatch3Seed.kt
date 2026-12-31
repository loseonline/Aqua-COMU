package com.example.data.seed

import com.example.data.local.SpeciesEntity

/**
 * Türkiye'de akvaryumcularda sık satılan türlerin 3. partisi (+25 benzersiz tür).
 * Mevcut 139 tür ile ID ve bilimsel ad düzeyinde yinelenen kayıt yoktur (toplam 164).
 * Daha detaylı bakım notları (dekor, zemin, akıntı, hastalık, üretim, doğal vs. esaret) eklendi.
 * Yasal durum: 21.02.2026 tarihli 33175 sayılı Resmî Gazete UİST ek listesi henüz elde
 * olmadığından "Doğrulanmadı" olarak işaretlenmiş olup yalnızca detay ekranında gösterilir.
 */
object TurkeyPetShopBatch3Seed {
    fun getAll(): List<SpeciesEntity> = listOf(
        // TATLI SU, SÜRÜ, CİKLET & DİP (13)
        fishSpecies(
            "corydoras_julii", "Julii Çöpçü", "Julii Corydoras", "Corydoras julii", "Callichthyidae", "FRESH", "Dip balıkları",
            "Brezilya (Parnaíba kıyıları)", "İnce kum tabanlı, serin ve hafif akıntılı dereler",
            Triple(22.0, 24.5, 27.0), Triple(6.0, 6.8, 7.5), "2-12 dGH", "1-6 dKH", "80-250 ppm",
            sizeCm = 6.0, lifespan = "5-8 yıl", level = "Alt", temperament = "Çok barışçıl", aggression = 1,
            schoolMin = 6, minLiters = 60, recLiters = 90, dietType = "HEPÇİL",
            foods = "Batan wafer, mikro granül, kan kurdu, artemia", difficulty = "KOLAY",
            substrate = "Bıyık aşınmasını önleyen çok ince yuvarlak dere kumu",
            decor = "Kök altı gölgeleri ve kuru yapraklar (catappa)",
            flowNeed = "Hafif-orta dip akıntısı",
            goodMates = "Tetralar, Rasbora, Gurami, Karides", badMates = "Keskin bazalt/kuvars kırıntılı tabanlar ve iri agresif cikletler",
            breeding = "Serin su değişimi tetikler; yumurtaları cama veya geniş yapraklara yapıştırır.",
            diseases = "Bıyık erimesi (kirli dip kumu kaynaklı bakteriyel enfeksiyon), beyaz benek",
            naturalVsCaptiveNote = "Piyasada çoğunlukla benzer desenli C. trilineatus satılır; bakım şartları aynıdır."
        ),
        fishSpecies(
            "corydoras_pygmy", "Cüce (Pygmy) Çöpçü", "Pygmy Corydoras", "Corydoras pygmaeus", "Callichthyidae", "FRESH", "Nano sürü",
            "Brezilya (Madeira Nehri)", "Bitkili ve yavaş akan küçük orman kolları",
            Triple(22.0, 24.5, 27.0), Triple(6.0, 6.8, 7.5), "2-10 dGH", "1-5 dKH", "60-220 ppm",
            sizeCm = 2.8, lifespan = "3-5 yıl", level = "Alt / Orta", temperament = "Çok barışçıl", aggression = 1,
            schoolMin = 8, minLiters = 30, recLiters = 45, dietType = "HEPÇİL",
            foods = "Toz yem, ezilmiş wafer, mikro kurt, dafni", difficulty = "KOLAY",
            substrate = "İnce kum ve yer örtücü bitkiler",
            decor = "Moss kümeleri, küçük kökler",
            goodMates = "Ember tetra, Şili rasbora, Neocaridina karides", badMates = "Büyük/hızlı balıklar (stres ve saklanma)"
        ),
        fishSpecies(
            "cory_habrosus", "Tuz-Biber Cüce Çöpçü", "Salt & Pepper Cory", "Corydoras habrosus", "Callichthyidae", "FRESH", "Nano sürü",
            "Venezuela & Kolombiya", "Kumluk sığ savan dereleri",
            Triple(22.0, 25.0, 27.5), Triple(6.0, 6.9, 7.5), "2-12 dGH", "1-6 dKH", "70-240 ppm",
            sizeCm = 3.5, lifespan = "4-6 yıl", level = "Alt", temperament = "Çok barışçıl", aggression = 1,
            schoolMin = 6, minLiters = 35, recLiters = 55, dietType = "HEPÇİL",
            foods = "Mikro batan pelet, kırılmış tablet, cyclops", difficulty = "KOLAY",
            substrate = "İnce açık renk dere kumu",
            goodMates = "Nano tetralar, Karides, Otocinclus", badMates = "Sivri çakıllı dip zeminleri"
        ),
        fishSpecies(
            "hillstream_loach", "Vatoz Çizgili Hillstream Loach", "Reticulated Hillstream Loach", "Sewellia lineolata", "Gastromyzontidae", "COLD", "Soğuk su / Akıntılı",
            "Vietnam & Kamboçya", "Çok hızlı akan, oksijen zengini ve yassı taşlı dereler",
            Triple(18.0, 21.5, 24.5), Triple(6.5, 7.2, 7.8), "4-12 dGH", "2-6 dKH", "100-260 ppm",
            sizeCm = 6.5, lifespan = "5-8 yıl", level = "Alt / Kaya yüzeyi", temperament = "Barışçıl", aggression = 2,
            schoolMin = 3, minLiters = 75, recLiters = 110, dietType = "OTÇUL",
            foods = "Doğal biyofilm/alg, spirulina wafer, haşlanmış kabak, repashy soilent", difficulty = "ORTA",
            flowNeed = "Çok yüksek akıntı ve güçlü yüzey havalandırması (saatte 8-12x!)",
            decor = "Yosunlanmaya elverişli yassı nehir taşları",
            goodMates = "Beyaz bulut dağı balığı, Zebra danio", badMates = "Düşük oksijenli durgun sıcak akvaryumlar",
            naturalVsCaptiveNote = "Doğada sıcaklığı düşük yüksek oksijenli akıntılarda yaşar; 26°C üstü uzun vadede ölümcüldür."
        ),
        fishSpecies(
            "denison_barb", "Denison Barb (Roseline)", "Denison Barb", "Sahyadria denisonii", "Cyprinidae", "FRESH", "Barblar",
            "Güney Hindistan (Batı Ghat Dağları)", "Bol oksijenli, serin ve kayalık dağ nehirleri",
            Triple(18.0, 22.0, 25.0), Triple(6.5, 7.2, 7.8), "5-15 dGH", "2-8 dKH", "100-280 ppm",
            sizeCm = 15.0, lifespan = "6-8 yıl", level = "Orta", temperament = "Barışçıl / Çok hızlı", aggression = 1,
            schoolMin = 6, minLiters = 260, recLiters = 360, dietType = "HEPÇİL",
            foods = "Batan granül, spirulina, sebze, artemia", difficulty = "ORTA",
            flowNeed = "Yüksek akıntı ve oksijen",
            goodMates = "Diğer serin-ılıman sürü balıkları, Gökkuşağı balıkları", badMates = "Kısa ve sıcak 28°C+ akvaryumlar (sağlam kapak şart, sıçrar!)",
            naturalVsCaptiveNote = "Doğal popülasyonu nesli tehdit altında olduğundan esaret üretimi bireyleri tercih edin."
        ),
        fishSpecies(
            "espei_rasbora", "Espei Rasbora", "Lambchop Rasbora", "Trigonostigma espei", "Danionidae", "FRESH", "Tetra ve sürü",
            "Tayland & Kamboçya", "Turbalıklı, yumuşak ve bitkili sığ orman suları",
            Triple(23.0, 25.5, 28.0), Triple(5.5, 6.5, 7.2), "2-10 dGH", "1-5 dKH", "60-180 ppm",
            sizeCm = 4.0, lifespan = "5-7 yıl", level = "Orta / Üst", temperament = "Barışçıl", aggression = 1,
            schoolMin = 8, minLiters = 45, recLiters = 70, dietType = "HEPÇİL",
            foods = "Mikro granül, ince pul yem, dafni, artemia", difficulty = "KOLAY",
            goodMates = "Bal guramisi, Corydoras, Neocaridina karides", badMates = "Büyük/agresif cikletler"
        ),
        fishSpecies(
            "emerald_eye_rasbora", "Zümrüt Göz Rasbora", "Emerald Eye Rasbora", "Brevibora dorsiocellata", "Danionidae", "FRESH", "Tetra ve sürü",
            "Malezya & Sumatra", "Gölgeli, asidik siyah su orman akarsuları",
            Triple(21.0, 24.0, 26.5), Triple(5.5, 6.5, 7.2), "2-8 dGH", "1-4 dKH", "50-160 ppm",
            sizeCm = 3.5, lifespan = "4-5 yıl", level = "Orta", temperament = "Barışçıl", aggression = 1,
            schoolMin = 10, minLiters = 54, recLiters = 80, dietType = "HEPÇİL",
            foods = "Mikro pelet, ezilmiş pul, cyclops, artemia", difficulty = "KOLAY",
            goodMates = "Neon, Kardinal, Ember tetra, Corydoras", badMates = "Sert alkali su ve iri balıklar"
        ),
        fishSpecies(
            "penguin_tetra", "Penguen Tetra", "Penguin Tetra", "Thayeria boehlkei", "Characidae", "FRESH", "Tetra ve sürü",
            "Amazon Havzası (Peru)", "Yüzer bitkili yavaş orman suları",
            Triple(22.5, 25.5, 28.0), Triple(5.8, 6.8, 7.4), "3-12 dGH", "1-6 dKH", "80-220 ppm",
            sizeCm = 6.0, lifespan = "5-7 yıl", level = "Üst / Orta", temperament = "Barışçıl (dar tankta tırtıklayıcı)", aggression = 2,
            schoolMin = 8, minLiters = 80, recLiters = 110, dietType = "HEPÇİL",
            foods = "Pul yem, mikro granül, artemia, dafni", difficulty = "KOLAY",
            goodMates = "Kısa yüzgeçli sürü balıkları, Corydoras, Pleco", badMates = "Tek/az sayıda beslemek ve uzun yüzgeçli Betta"
        ),
        fishSpecies(
            "diamond_tetra", "Elmas Tetra", "Diamond Tetra", "Moenkhausia pittieri", "Characidae", "FRESH", "Tetra ve sürü",
            "Venezuela (Valencia Gölü)", "Gölgeli bitkili ve yaprak döküntülü kıyılar",
            Triple(24.0, 26.0, 28.0), Triple(6.0, 6.8, 7.4), "3-12 dGH", "1-6 dKH", "80-240 ppm",
            sizeCm = 6.0, lifespan = "5-6 yıl", level = "Orta", temperament = "Barışçıl", aggression = 1,
            schoolMin = 6, minLiters = 90, recLiters = 120, dietType = "HEPÇİL",
            foods = "Pul, granül, kan kurdu, artemia", difficulty = "KOLAY",
            goodMates = "Melek balığı, Rummy nose, Corydoras, Apistogramma", badMates = "Aşırı parlak ışıksız çıplak tanklar (rengi soluk kalır)"
        ),
        fishSpecies(
            "golden_pencilfish", "Kalem Balığı (Beckfordi)", "Golden Pencilfish", "Nannostomus beckfordi", "Lebiasinidae", "FRESH", "Tetra ve sürü",
            "Guyana & Amazon", "Yoğun bitkili yavaş nehir kolları",
            Triple(24.0, 26.5, 28.5), Triple(5.5, 6.6, 7.4), "2-12 dGH", "1-5 dKH", "60-200 ppm",
            sizeCm = 6.5, lifespan = "4-5 yıl", level = "Üst / Orta", temperament = "Barışçıl / Sakin", aggression = 1,
            schoolMin = 6, minLiters = 54, recLiters = 80, dietType = "HEPÇİL",
            foods = "Yüzen mikro pul, cyclops, dafni, mikro kurt", difficulty = "KOLAY",
            goodMates = "Apistogramma, Ramirezi, Ember tetra, Karides", badMates = "Aşırı hızlı ve iri yem rakipleri"
        ),
        fishSpecies(
            "electric_blue_acara", "Mavi Acara", "Electric Blue Acara", "Andinoacara pulcher", "Cichlidae", "FRESH", "Güney Amerika cikletleri",
            "Kolombiya & Trinidad", "Yumuşak tabanlı bitkili ve köklü sakin sular",
            Triple(22.0, 25.5, 28.0), Triple(6.5, 7.2, 7.8), "4-15 dGH", "2-8 dKH", "120-320 ppm",
            sizeCm = 16.0, lifespan = "7-10 yıl", level = "Orta / Alt", temperament = "Ciklete göre barışçıl", aggression = 2,
            schoolMin = 1, minLiters = 160, recLiters = 220, dietType = "HEPÇİL",
            foods = "Orta boy ciklet peleti, artemia, kan kurdu, spirulina", difficulty = "KOLAY",
            decor = "Kökler, kayalar ve dayanıklı bitkiler (Anubias/Java fern)",
            goodMates = "Kongo tetra, Gökkuşağı balığı, büyük Corydoras, Ancistrus", badMates = "Çok küçük neon tetra/karidesler (avlayabilir)"
        ),
        fishSpecies(
            "aulonocara_peacock", "Malawi İmparator (Peacock)", "Eureka Peacock Cichlid", "Aulonocara jacobfreibergi", "Cichlidae", "FRESH", "Malawi cikletleri",
            "Malawi Gölü", "Kumluk kıyı ve kaya mağarası geçişleri",
            Triple(24.0, 26.0, 28.0), Triple(7.6, 8.2, 8.6), "10-20 dGH", "8-16 dKH", "250-450 ppm",
            sizeCm = 15.0, lifespan = "7-10 yıl", level = "Orta / Alt", temperament = "Yarı agresif", aggression = 3,
            schoolMin = 1, minLiters = 220, recLiters = 300, dietType = "ETÇİL",
            foods = "Dengeli ciklet granülü, mysis, artemia (aşırı protein vermeyin)", difficulty = "ORTA",
            goodMates = "Diğer barışçıl Hap/Peacock ve Yunus ciklet", badMates = "Aşırı agresif Mbuna (Demasoni vb.) ve yumuşak su balıkları"
        ),
        fishSpecies(
            "electric_blue_hap", "Yunus Ciklet (Mavi Hap)", "Blue Dolphin Cichlid", "Cyrtocara moorii", "Cichlidae", "FRESH", "Malawi cikletleri",
            "Malawi Gölü", "Geniş kumluk açık su tabanları",
            Triple(24.0, 26.0, 28.0), Triple(7.6, 8.2, 8.6), "10-20 dGH", "8-16 dKH", "250-450 ppm",
            sizeCm = 22.0, lifespan = "10-12 yıl", level = "Orta / Alt", temperament = "Barışçıl Hap ciklet", aggression = 2,
            schoolMin = 1, minLiters = 320, recLiters = 450, dietType = "HEPÇİL",
            foods = "Yüksek kaliteli batıcı pelet, spirulina, dondurulmuş mysis", difficulty = "ORTA",
            substrate = "Kazma davranışı için bol ince aragonit veya mercan/silis kum",
            goodMates = "Peacock cikletleri, Sarı prenses", badMates = "Küçük tanklar ve çok agresif Mbuna türleri"
        ),
        fishSpecies(
            "julidochromis_transcriptus", "Cüce Julidochromis", "Masked Julie", "Julidochromis transcriptus", "Cichlidae", "FRESH", "Tanganyika cikletleri",
            "Tanganyika Gölü", "Karanlık kaya yarıkları ve duvarları",
            Triple(24.0, 26.0, 28.0), Triple(7.8, 8.6, 9.2), "10-20 dGH", "10-18 dKH", "350-600 ppm",
            sizeCm = 7.0, lifespan = "6-8 yıl", level = "Kaya içi / Alt", temperament = "Bölgeci", aggression = 3,
            schoolMin = 2, minLiters = 80, recLiters = 120, dietType = "ETÇİL",
            foods = "Küçük etçil granül, artemia, cyclops, dafni", difficulty = "ORTA",
            goodMates = "Açık kumda yaşayan Tanganyika türleri (uyumlu çift halinde)", badMates = "Aynı kaya bölgesini paylaşan ikinci çift"
        ),
        // DENİZ BALIKLARI (5)
        fishSpecies(
            "copperband_butterfly", "Copperband Kelebek", "Copperband Butterflyfish", "Chelmon rostratus", "Chaetodontidae", "SALT", "Diğer deniz balıkları",
            "Hint-Pasifik", "Mercan resifleri ve çamurlu haliç kenarları",
            Triple(24.0, 25.5, 27.5), Triple(8.1, 8.3, 8.4), "8-11 dKH", "8-11 dKH", "34-36 ppt",
            salinityRange = 34.0 to 36.0, salinityNote = "1.024–1.026 SG (stabil olgun resif).",
            sizeCm = 20.0, lifespan = "5-10 yıl", level = "Orta", temperament = "Barışçıl / Seçici yiyici", aggression = 1,
            schoolMin = 1, minLiters = 450, recLiters = 600, dietType = "ETÇİL",
            foods = "Canlı/dondurulmuş istiridye, midye, mysis, siyah kurt (pelet zordur!)", difficulty = "UZMAN",
            diseases = "Beslenmeme stresi ve Marine Ich hassasiyeti yüksektir.",
            goodMates = "Sakin resif balıkları (Aiptasia temizliğinde de yardımcı)", badMates = "Agresif tang/trigger; yumuşak tüylü tüp kurtları ve bazı LPS mercanlar"
        ),
        fishSpecies(
            "midas_blenny", "Midas Blenny", "Midas Blenny", "Ecsenius midas", "Blenniidae", "SALT", "Gobiler ve blenniler",
            "Hint Okyanusu & Kızıldeniz", "Resif yamaçları ve mercan duvarları",
            Triple(23.5, 25.5, 27.5), Triple(8.0, 8.2, 8.4), "8-12 dKH", "8-12 dKH", "33-36 ppt",
            salinityRange = 33.0 to 36.0, salinityNote = "1.023–1.026 SG (resif uyumlu).",
            sizeCm = 13.0, lifespan = "4-7 yıl", level = "Orta / Kaya", temperament = "Barışçıl / Sosyal", aggression = 2,
            schoolMin = 1, minLiters = 120, recLiters = 180, dietType = "HEPÇİL",
            foods = "Mysis, deniz peleti, spirulina pul, artemia", difficulty = "KOLAY",
            goodMates = "Mercanlar, Palyaço, Kardinal, Wrasse", badMates = "Üstü açık tank (sıçrar) ve küçük utangaç Firefish (nadiren kovalar)"
        ),
        fishSpecies(
            "canary_wrasse", "Sarı Canary Wrasse", "Yellow Coris Wrasse", "Halichoeres chrysus", "Labridae", "SALT", "Wrasse türleri",
            "Hint-Pasifik", "İnce kumluk tabanlı resif lagünleri",
            Triple(24.0, 25.5, 27.5), Triple(8.0, 8.2, 8.4), "8-12 dKH", "8-12 dKH", "33-36 ppt",
            salinityRange = 33.0 to 36.0, salinityNote = "1.023–1.026 SG (resif uyumlu).",
            sizeCm = 12.0, lifespan = "4-6 yıl", level = "Orta / Gece kumda uyur", temperament = "Barışçıl / Zararlı avcısı", aggression = 1,
            schoolMin = 1, minLiters = 180, recLiters = 250, dietType = "ETÇİL",
            foods = "Mysis, artemia, deniz granülü, mercan zararlıları (düz kurt vb.)", difficulty = "KOLAY",
            substrate = "Gece gömülüp uyuduğu için en az 4-5 cm ince aragonit kum şart!",
            goodMates = "Tüm barışçıl resif balıkları ve mercanlar", badMates = "Kumsal tabansız bare-bottom tank ve kapaksız akvaryum"
        ),
        fishSpecies(
            "longnose_hawkfish", "Uzun Burunlu Hawkfish", "Longnose Hawkfish", "Oxycirrhites typus", "Cirrhitidae", "SALT", "Diğer deniz balıkları",
            "Hint-Pasifik & Kızıldeniz", "Gorgonian dalları ve derin resif duvarları",
            Triple(23.5, 25.5, 27.5), Triple(8.0, 8.2, 8.4), "8-12 dKH", "8-12 dKH", "33-36 ppt",
            salinityRange = 33.0 to 36.0, salinityNote = "1.023–1.026 SG (mercan uyumlu).",
            sizeCm = 13.0, lifespan = "5-8 yıl", level = "Kaya tünekleri", temperament = "Yarı agresif", aggression = 2,
            schoolMin = 1, minLiters = 120, recLiters = 180, dietType = "ETÇİL",
            foods = "Mysis, küçük deniz ürünü, etçil pelet", difficulty = "KOLAY",
            goodMates = "Orta boy dayanıklı resif balıkları ve mercanlar", badMates = "Küçük süs karidesleri (Sexy/Cleaner karides yiyebilir!)"
        ),
        fishSpecies(
            "tomini_tang", "Tomini Tang", "Tomini Bristletooth Tang", "Ctenochaetus tominiensis", "Acanthuridae", "SALT", "Tang ve cerrah",
            "Batı Pasifik", "Sığ alg zengini mercan resifleri",
            Triple(24.0, 25.5, 27.5), Triple(8.1, 8.3, 8.4), "8-11 dKH", "8-11 dKH", "34-36 ppt",
            salinityRange = 34.0 to 36.0, salinityNote = "1.024–1.026 SG (stabil olgun resif).",
            sizeCm = 15.0, lifespan = "8-12 yıl", level = "Orta / Geniş yüzme", temperament = "Tanglere göre sakin", aggression = 3,
            schoolMin = 1, minLiters = 260, recLiters = 360, dietType = "OTÇUL",
            foods = "Günlük nori yosunu, spirulina pelet, kaya üzerindeki film algler", difficulty = "ORTA",
            goodMates = "Farklı vücut formlu resif balıkları ve mercanlar", badMates = "Diğer bristletooth tangler ve küçük nano tanklar"
        ),
        // ACI SU (1)
        fishSpecies(
            "orange_chromide", "Turuncu Chromide", "Orange Chromide", "Pseudetroplus maculatus", "Cichlidae", "BRACKISH", "Acı su balıkları",
            "Hindistan & Sri Lanka", "Kıyı lagünleri ve hafif acı haliçler",
            Triple(22.0, 25.5, 28.0), Triple(7.0, 7.6, 8.2), "8-20 dGH", "5-12 dKH", "500-5000 ppm",
            salinityRange = 0.0 to 8.0, salinityNote = "Hafif acı suda (1.002–1.006 SG) en sağlıklı ve dayanıklıdır.",
            sizeCm = 8.0, lifespan = "4-6 yıl", level = "Orta", temperament = "Barışçıl / Üremede bölgeci", aggression = 2,
            schoolMin = 4, minLiters = 100, recLiters = 140, dietType = "HEPÇİL",
            foods = "Spirulina pul, artemia, mikro pelet, sebze", difficulty = "KOLAY",
            goodMates = "Molly, Şövalye goby, Bumblebee goby", badMates = "Çok yumuşak asidik su balıkları"
        ),
        // OMURGASIZ & MERCAN (3)
        fishSpecies(
            "sexy_shrimp", "Sexy Anemone Karidesi", "Sexy Shrimp", "Thor amboinensis", "Thoridae", "SALT", "Deniz omurgasızları",
            "Hint-Pasifik & Karayipler", "Anemon ve büyük LPS mercan dokunaçları",
            Triple(23.5, 25.5, 27.5), Triple(8.1, 8.3, 8.4), "8-11 dKH", "8-11 dKH", "34-36 ppt",
            salinityRange = 34.0 to 36.0, salinityNote = "1.024–1.026 SG (ani değişime duyarlı).",
            sizeCm = 2.0, lifespan = "2-3 yıl", level = "Anemon / Mercan", temperament = "Sosyal (açsa polip tırtıklar)", aggression = 1,
            schoolMin = 3, minLiters = 20, recLiters = 40, dietType = "HEPÇİL",
            foods = "Küçük pelet, mysis parçası, hedef yemleme", difficulty = "KOLAY",
            category = "SHRIMP",
            goodMates = "Nano resif, barışçıl goby, anemon/soft mercan", badMates = "Hawkfish, Wrasse, büyük avcı balıklar"
        ),
        fishSpecies(
            "coral_torch", "Torch Mercan (LPS)", "Torch Coral", "Euphyllia glabrescens", "Euphylliidae", "SALT", "Mercanlar",
            "Hint-Pasifik", "Orta-güçlü dalgalı ve parlak resif yamaçları",
            Triple(24.0, 25.5, 27.0), Triple(8.1, 8.3, 8.4), "8-10 dKH", "8-10 dKH", "34-36 ppt",
            salinityRange = 34.0 to 36.0, salinityNote = "1.025 SG, Ca 420–450 ppm, Mg 1300–1380 ppm.",
            sizeCm = 25.0, lifespan = "10+ yıl", level = "Orta kaya", temperament = "Uzun süpürücü kollar (agresif)", aggression = 4,
            schoolMin = 1, minLiters = 80, recLiters = 140, dietType = "FOTOSENTETİK",
            foods = "Orta-yüksek PAR ışık + haftada 1 kez ince mysis/LPS yemi", difficulty = "ORTA",
            category = "CORAL", lighting = "Orta-yüksek PAR (120-220)",
            diseases = "Brown Jelly enfeksiyonu (akıntı şoku/yaralanma kaynaklı)",
            goodMates = "Ayrı mesafede LPS/SPS ve resif balıkları", badMates = "Bitişiğindeki diğer mercanlar (yakar!)"
        ),
        fishSpecies(
            "coral_leather_toadstool", "Toadstool Mantar Mercan", "Toadstool Leather Coral", "Sarcophyton sp.", "Sarcophytidae", "SALT", "Mercanlar",
            "Hint-Pasifik", "Orta akıntılı kaya üstleri",
            Triple(23.5, 25.5, 27.5), Triple(8.0, 8.3, 8.4), "7-11 dKH", "7-11 dKH", "33-36 ppt",
            salinityRange = 33.0 to 36.0, salinityNote = "1.023–1.026 SG (başlangıç için dayanıklı soft mercan).",
            sizeCm = 30.0, lifespan = "15+ yıl", level = "Orta / Üst kaya", temperament = "Barışçıl Soft", aggression = 2,
            schoolMin = 1, minLiters = 60, recLiters = 120, dietType = "FOTOSENTETİK",
            foods = "Işık + eser element ve düşük/orta nitrat", difficulty = "KOLAY",
            category = "CORAL", lighting = "Orta PAR (80-160)",
            goodMates = "Zoanthid, Kenya Tree, Palyaço (ev sahibi olabilir)", badMates = "Çok yakın SPS mercanlar (kimyasal salınım — aktif karbon önerilir)"
        ),
        // SU BİTKİLERİ (2) — düşük istila riskli seçkin bitkiler
        fishSpecies(
            "plant_hygrophila_pinnatifida", "Hygrophila Pinnatifida", "Pinnatifida", "Hygrophila pinnatifida", "Acanthaceae", "FRESH", "Su bitkileri",
            "Hindistan", "Kayalık ve hızlı akan orman dereleri",
            Triple(20.0, 24.0, 28.0), Triple(6.0, 6.8, 7.5), "2-14 dGH", "1-7 dKH", "80-280 ppm",
            sizeCm = 25.0, lifespan = "Çok yıllık", level = "Kaya/Kök epifit veya arka plan", temperament = "Barışçıl bitki", aggression = 1,
            schoolMin = 1, minLiters = 30, recLiters = 60, dietType = "FOTOSENTETİK",
            foods = "Orta-yüksek ışık + potasyum ve demir desteği", difficulty = "ORTA",
            category = "PLANT", co2 = "Önerilir (renk ve form için)", lighting = "Orta-yüksek (7-8 saat/gün)",
            sourceName = "Tropica & Flowgrow", sourceUrl = "https://tropica.com"
        ),
        fishSpecies(
            "plant_pogostemon_helferi", "Pogostemon Helferi (Daonoi)", "Downoi", "Pogostemon helferi", "Lamiaceae", "FRESH", "Su bitkileri",
            "Tayland & Myanmar", "Kireçli, temiz ve ışıklı sığ nehir yatakları",
            Triple(20.0, 24.5, 28.0), Triple(6.2, 7.0, 7.6), "4-14 dGH", "2-8 dKH", "100-300 ppm",
            sizeCm = 10.0, lifespan = "Çok yıllık", level = "Ön / Orta plan", temperament = "Barışçıl bitki", aggression = 1,
            schoolMin = 1, minLiters = 20, recLiters = 45, dietType = "FOTOSENTETİK",
            foods = "Besinli kum + orta-yüksek ışık + dengeli makro/mikro", difficulty = "ORTA",
            category = "PLANT", co2 = "Kompakt yayılım için önerilir", lighting = "Orta-yüksek (7-8 saat/gün)",
            sourceName = "Tropica & Flowgrow", sourceUrl = "https://tropica.com"
        )
    )
}
