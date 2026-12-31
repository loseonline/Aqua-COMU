package com.example.data.seed

import com.example.data.local.DiseaseGuideEntity

/**
 * Tatlı su, deniz, karides, bitki ve mercan sorunlarını ayrı kategorilerde toplayan rehber.
 * Kaynaklar: MSD Veterinary Manual (Merck) & UF/IFAS Extension (EDIS).
 * Hiçbir hastalık için yapay zekâ görseli üretilmemiştir; doğrulanmış gerçek fotoğraf
 * eklenene kadar "Görsel yok" gösterilir.
 */
object DiseaseGuideSeed {
    fun getAll(): List<DiseaseGuideEntity> = listOf(
        // ==================== TATLI SU (FRESH) ====================
        DiseaseGuideEntity(
            id = "ich_white_spot",
            symptomTitle = "Tatlı Su Beyaz Benek (Ich)",
            waterSystem = "FRESH",
            visualSigns = "Vücut, yüzgeç ve solungaçlarda küçük tuz tanesi benzeri beyaz noktalar; dekorlara sürtünme ve solungaç hızlanması.",
            checkWaterFirst = "Sıcaklık düşüşü/dalgalanması, amonyak (NH3), nitrit (NO2) ve son eklenen balıkların karantina geçmişini kontrol edin.",
            possibleCauses = "Ichthyophthirius multifiliis kirpikli protozoan paraziti.",
            differentialInfo = "Epistylis daha kabarık/düzensiz kümeler oluşturur ve yüksek ısı Epistylis'i kötüleştirir! Velvet ise daha ince altın/pas rengi toz gibidir.",
            speciesRisks = "Pulsuz balıklar (Kuhli, Botia), karides ve salyangozlar bakır ve ağır ilaçlara son derece hassastır.",
            safeSupportSteps = "Suyu temiz tutun, oksijenlendirmeyi artırın, hasta balıkları mümkünse karantina tankına alın.",
            treatmentInfo = "Parazit yalnızca serbest yüzen aşamada ilaca duyarlıdır. MSD Vet Manual'a göre karantinada uygun ısı yönetimi ve hedef parazit ilacı (bakır/formalin/malaşit yeşili) etiket dozunda birkaç hafta sürdürülür; omurgasız bulunan ana tanka bakır eklemeyin.",
            vetReferralNote = "Yaygın solungaç tutulumu veya hızlı kayıplarda su ürünleri veterinerine başvurun.",
            sourceName = "MSD Veterinary Manual"
        ),
        DiseaseGuideEntity(
            id = "fresh_velvet",
            symptomTitle = "Kadife / Pas Hastalığı (Tatlı Su Velvet)",
            waterSystem = "FRESH",
            visualSigns = "Fener ışığında parlayan çok ince altın/sarımsı toz tabakası; hızlı soluma, iştahsızlık ve sürtünme.",
            checkWaterFirst = "Düşük sıcaklık stresi, NH3/NO2 ve yeni balık/bitki girişi kontrol edilsin.",
            possibleCauses = "Piscinoodinium cinsi kamçılı protozoan parazit.",
            differentialInfo = "Ich noktaları iri ve beyaz tuz tanesi gibidir; Velvet daha mikroskobik, kadifemsi sarı-pas görünümlüdür.",
            speciesRisks = "Betta, Danio, Canlı doğuranlar ve yavru balıklar çok hızlı etkilenebilir.",
            safeSupportSteps = "Işığı kısın veya kapatın (parazitin fotosentetik yönünü baskılar), oksijeni artırın ve karantinaya alın.",
            treatmentInfo = "MSD Vet Manual'a göre karantina tankında uygun ışık karartma eşliğinde bakır sülfat, formalin veya akriflavin temelli protokoller veteriner/etiket rehberliğinde uygulanır.",
            vetReferralNote = "Solunum güçlüğü ilerliyorsa vakit kaybetmeden su ürünleri uzmanına danışın.",
            sourceName = "MSD Veterinary Manual"
        ),
        DiseaseGuideEntity(
            id = "columnaris_cottonmouth",
            symptomTitle = "Columnaris (Ağız/Sırt Mantarı Sanılan Bakteri)",
            waterSystem = "FRESH",
            visualSigns = "Ağız çevresi veya sırtta ('eyer' şeklinde) gri-beyaz, kenarı kızarık pamuksu plakalar; hızlı solungaç yıkımı.",
            checkWaterFirst = "Yüksek sıcaklık, organik kirlilik, aşırı stoklama ve NH3/NO2 değerlerini hemen ölçün.",
            possibleCauses = "Flavobacterium columnare bakterisi (mantar değildir!).",
            differentialInfo = "Saprolegnia mantarı ince uzun pamuk iplikleri şeklindedir; Columnaris ise daha yassı/gri plakalar yapar ve mantar ilacına yanıt vermez.",
            speciesRisks = "Canlı doğuranlar (Lepistes, Molly, Plati) özellikle duyarlıdır.",
            safeSupportSteps = "Isıyı yükseltmeyin (aksine bakteri sıcaklığı sever!), temiz su değişimi yapın ve oksijeni artırın.",
            treatmentInfo = "MSD Vet Manual'a göre erken evrede medikal banyo (potasyum permanganat vb.) veya ileri vakalarda veteriner kontrolünde uygun geniş spektrumlu antibiyotik tedavisi gerekir.",
            vetReferralNote = "Ağız veya solungaç dokusunda hızlı ilerleyen vakalarda acil veteriner görüşü alın.",
            sourceName = "MSD Veterinary Manual"
        ),
        DiseaseGuideEntity(
            id = "fin_rot",
            symptomTitle = "Yüzgeç Erimesi / Yıpranması",
            waterSystem = "FRESH",
            visualSigns = "Yüzgeç uçlarında beyaz/opaklaşma, tiftiklenme veya kısalma.",
            checkWaterFirst = "Amonyak (NH3), Nitrit (NO2), yüksek Nitrat (>40 ppm) ve pH dengesini test edin.",
            possibleCauses = "Kötü su kalitesi kaynaklı bakteriyel stres (Aeromonas, Pseudomonas) veya yüzgeç ısıran tank arkadaşları.",
            differentialInfo = "Mekanik yırtık tek/düzgün çizgi halindedir ve temiz suda hızla kapanır; bakteriyel erimede kenarlar beyaz/kızarık olur.",
            speciesRisks = "Betta ve uzun yüzgeçli Lepistes/Japon balıklarında sık görülür.",
            safeSupportSteps = "Öncelikle %30-40 dinlendirilmiş/uygun sıcaklıklı su değişimi yapın, ısıran türleri ayırın ve oksijeni artırın.",
            treatmentInfo = "Hafif vakalar temiz suyla iyileşir. İlerleyici vakalarda UF/IFAS ve MSD Vet Manual uyarınca altta yatan su sorunu giderildikten sonra karantinada antibakteriyel destek değerlendirilir.",
            vetReferralNote = "Eriyen doku vücut tabanına ilerliyorsa veteriner değerlendirmesi gerekir.",
            sourceName = "MSD Veterinary Manual & UF/IFAS"
        ),
        DiseaseGuideEntity(
            id = "fungal_growth",
            symptomTitle = "Saprolegnia (Pamuksu Mantar Oluşumu)",
            waterSystem = "FRESH",
            visualSigns = "Yara veya yüzgeç üzerinde beyaz/gri uzun pamuk ipliği şeklinde kümeler.",
            checkWaterFirst = "Soğuk şoku, mekanik yaralanma, yüksek organik yük ve nitrat seviyesini kontrol edin.",
            possibleCauses = "Saprolegnia benzeri ikincil su küfleri (oomisetler).",
            differentialInfo = "Columnaris bakterisi daha yassı/sert gri lezyon oluşturur ve antifungal ilaçlara yanıt vermez.",
            speciesRisks = "Karides ve salyangoz bulunan tanklara rastgele antifungal dökmeyin.",
            safeSupportSteps = "Karantina tankında temiz, bol oksijenli su sağlayın; tabandaki organik atıkları sifonlayın.",
            treatmentInfo = "Yaralanma/stres kaynağını kaldırın; MSD Vet Manual'a göre veteriner onayıyla karantinada uygun antifungal/banyo desteği uygulanabilir.",
            vetReferralNote = "Göz veya solungaç çevresine sıçradıysa su ürünleri veterinerine danışın.",
            sourceName = "MSD Veterinary Manual"
        ),
        DiseaseGuideEntity(
            id = "pinecone_scales",
            symptomTitle = "Dropsy (Pulların Kabarması / Çam Kozalağı)",
            waterSystem = "FRESH",
            visualSigns = "Üstten bakıldığında pulların dışa açılması, aşırı karın şişkinliği ve halsizlik.",
            checkWaterFirst = "Uzun süreli yüksek nitrat, NH3/NO2 ve kronik stres etkenlerini inceleyin.",
            possibleCauses = "Tek başına hastalık değil; iç bakteriyel enfeksiyon (Aeromonas) veya böbrek/ozmoregülasyon yetmezliği belirtisi.",
            differentialInfo = "Sadece karın dolgunluğu kabızlık veya gebelik olabilir; pullar kabardıysa tablo iç organ tutulumunu gösterir.",
            speciesRisks = "Betta ve süslü Japon balıklarında prognoz ciddidir.",
            safeSupportSteps = "Balığı sakin bir karantina tankına ayırın, oksijeni artırın ve temiz su sağlayın.",
            treatmentInfo = "MSD Vet Manual'a göre prognoz ihtiyatlı/zayıftır. Karantinada sıvı dengesini destekleyici önlemler (türe uygun banyo) ve yem alıyorsa veterinerin önerdiği iç antibiyotikli yem değerlendirilir.",
            vetReferralNote = "Acil su ürünleri veterineri görüşü önerilir.",
            sourceName = "MSD Veterinary Manual"
        ),
        DiseaseGuideEntity(
            id = "erratic_swimming",
            symptomTitle = "Dengesiz Yüzme / Yüzme Kesesi Sorunu",
            waterSystem = "FRESH",
            visualSigns = "Baş aşağı durma, dönerek yüzme, dipte yatma veya yüzeye istemsiz yükselme.",
            checkWaterFirst = "Sıcaklık şoku, NH3/NO2, yeni ekleme sonrası ozmotik fark ve kuru yem tüketimi kontrol edilsin.",
            possibleCauses = "Kabızlık, aşırı kuru yem şişmesi, yüzme kesesi enfeksiyonu veya nitrit zehirlenmesi.",
            differentialInfo = "Yemden hemen sonra şişkinlik varsa sindirim kaynaklıdır; titreme ve kasılmalar su toksisitesini düşündürür.",
            speciesRisks = "Süslü Japon balıkları anatomik olarak çok yatkındır.",
            safeSupportSteps = "24-48 saat yemlemeyi durdurun; sonrasında otçul/hepçil türlerde haşlanmış kabuksuz bezelye deneyin.",
            treatmentInfo = "Su kalitesi düzeltilip ıslatılmış/batan yemlere geçilmelidir; enfeksiyon şüphesinde veteriner antibiyotik/görüntüleme değerlendirmesi yapar.",
            vetReferralNote = "Sürekli dönme veya yan yatma 3 günden uzun sürerse veteriner muayenesi gerekir.",
            sourceName = "MSD Veterinary Manual"
        ),
        DiseaseGuideEntity(
            id = "gasping_surface",
            symptomTitle = "Sürekli Yüzeyde Soluma (Oksijen / Amonyak Acili)",
            waterSystem = "ALL",
            visualSigns = "Tüm balıkların yüzeyde hava yutması, hızlı solungaç hareketi ve halsizlik.",
            checkWaterFirst = "ACİL: Amonyak (NH3), Nitrit (NO2), sıcaklık yüksekliği ve filtre/hava motoru durmuş mu kontrol edin!",
            possibleCauses = "Düşük çözünmüş oksijen, CO2 fazlalığı veya NH3/NO2 zehirlenmesi.",
            differentialInfo = "Labirent balıklarının (Betta/Gurami) ara sıra nefes alması normaldir; sürü halinde yüzeye toplanma acil durumdur.",
            speciesRisks = "Tüm balık ve omurgasız türleri için hayati risk taşır.",
            safeSupportSteps = "Yüzey dalgalanmasını ve hava taşını hemen artırın, CO2'yi kapatın, NH3/NO2 yüksekse acil %40-50 su değişimi yapın.",
            treatmentInfo = "Çevresel acildir; ilaç eklemek oksijeni daha da düşürür! Yalnızca oksijenlendirme ve temiz su değişimi uygulanır.",
            vetReferralNote = "Değerler normale döndükten sonra sürüyorsa solungaç hasarı için uzmana danışın.",
            sourceName = "UF/IFAS EDIS & MSD Veterinary Manual"
        ),

        // ==================== DENİZ (SALT) ====================
        DiseaseGuideEntity(
            id = "marine_ich_cryptocaryon",
            symptomTitle = "Deniz Beyaz Benek (Cryptocaryon irritans)",
            waterSystem = "SALT",
            visualSigns = "Deri, yüzgeç ve solungaçlarda beyaz nodüller, fazla mukus salgısı, sürtünme ve solunum güçlüğü.",
            checkWaterFirst = "Tuzluluk (SG), sıcaklık stabilitesi, karantina geçmişi ve nitrat/amonyak kontrol edilsin.",
            possibleCauses = "Cryptocaryon irritans kirpikli deniz protozoanı (UF/IFAS: trophont-tomont-theront döngüsü).",
            differentialInfo = "Marine Velvet (Amyloodinium) çok daha ince altın toz gibidir ve solungacı daha hızlı öldürür; Brooklynella kalın beyaz mukus soyulması yapar.",
            speciesRisks = "Blue Tang ve diğer cerrah balıkları (Acanthuridae) son derece hassastır!",
            safeSupportSteps = "Ana resif tankında mercan/omurgasız varsa bakır EKLEMEYİN; etkilenen balıkları ayrı karantina (HT) tankına alın.",
            treatmentInfo = "UF/IFAS'a göre tomont/theront yaşam döngüsü nedeniyle ilaç sadece serbest aşamada etkilidir; karantina tankında düzenli testli bakır protokolü veya hyposalinity yalnızca balık için kontrollü şekilde uygulanır.",
            vetReferralNote = "Toplu resif salgınında deniz ürünleri veterineri desteği alın.",
            sourceName = "UF/IFAS EDIS (FA164)"
        ),
        DiseaseGuideEntity(
            id = "marine_velvet_amyloodinium",
            symptomTitle = "Deniz Velvet / Altın Toz (Amyloodinium)",
            waterSystem = "SALT",
            visualSigns = "Deride ince sarımsı/altın metalik toz tabakası, aşırı hızlı solungaç hareketi, iştahsızlık ve ani ölümler.",
            checkWaterFirst = "Tuzluluk, oksijen, yeni eklenen balıkların karantina durumu acilen incelensin.",
            possibleCauses = "Amyloodinium ocellatum parazitik dinoflagellatı.",
            differentialInfo = "Cryptocaryon'dan çok daha hızlı ilerler; çoğu zaman dışarıda belirgin benek görülmeden önce solungaçları tahrip eder.",
            speciesRisks = "Palyaço, Melek ve Damsel dahil tüm deniz balıkları yüksek risk altındadır.",
            safeSupportSteps = "Çok hızlı hareket edin: oksijenlendirmeyi artırın, ışığı kısın ve balıkları karantina tankına ayırın.",
            treatmentInfo = "MSD Vet Manual'a göre karantinada bakır sülfat (düzeyi düzenli test edilerek) veya gıda dışı süs balıklarında veterinerin belirlediği klorokin protokolü kullanılır; omurgasızlara bakır ölümcüldür!",
            vetReferralNote = "Saatler içinde kayıp yaratabileceği için acil uzman desteği alın.",
            sourceName = "MSD Veterinary Manual & UF/IFAS"
        ),
        DiseaseGuideEntity(
            id = "marine_brooklynella",
            symptomTitle = "Brooklynella (Palyaço Balığı Hastalığı)",
            waterSystem = "SALT",
            visualSigns = "Beyaz/bulanık, soyulan kalın mukus tabakası, hızlı soluma, renk kaybı ve hızla düşen enerji.",
            checkWaterFirst = "Yeni alınan vahşi yakalanmış palyaço balıkları, tuzluluk ve NH3/NO2 kontrol edilmeli.",
            possibleCauses = "Brooklynella hostilis hareketli kirpikli protozoanı.",
            differentialInfo = "Cryptocaryon noktalıdır; Brooklynella ise geniş alanlarda soyulan tüylü/kalın beyaz tabaka yapar.",
            speciesRisks = "Ocellaris, Percula ve Maroon palyaço balıkları başta olmak üzere deniz balıkları.",
            safeSupportSteps = "Etkilenen balığı derhal ayrı karantina tankına alın ve yüksek oksijen sağlayın.",
            treatmentInfo = "MSD Vet Manual'a göre ıslak preparat tanısı sonrası veteriner gözetiminde karantinada formalin banyoları ve uygun protokol uygulanır (ana resif tankına doğrudan uygulanmaz).",
            vetReferralNote = "Hızlı mortalite nedeniyle erken karantina ve veteriner desteği şarttır.",
            sourceName = "MSD Veterinary Manual"
        ),
        DiseaseGuideEntity(
            id = "marine_uronema",
            symptomTitle = "Uronema (Kırmızı Ülserli Deniz Ciliatı)",
            waterSystem = "SALT",
            visualSigns = "Gövdede kırmızı ülseratif lekeler, kas hasarı, göz çıkması (ekzoftalmi) ve dengesiz yüzme.",
            checkWaterFirst = "Yüksek organik yük, çürüyen yem artığı, kötü sanitasyon ve stres etkenleri araştırılmalı.",
            possibleCauses = "Uronema marinum skutikokiliat protozoanı (MSD: organik madde zengini suda çoğalır).",
            differentialInfo = "Bakteriyel yaralara benzer; ancak dokuyu hızla derinleştiren kanlı ülserlerle ilerler.",
            speciesRisks = "Chromis, Anthias, Damsel ve denizatı türleri çok hassastır.",
            safeSupportSteps = "Ana tankta organik atıkları sifonlayın, skimmer/filtrasyon verimini artırın ve hasta balığı izole edin.",
            treatmentInfo = "MSD Vet Manual'a göre ileri sistemik vakalarda tedavi zordur; erken evrede karantinada formalin/banyo ve ikincil bakteriyel kontrol veteriner rehberliğinde yürütülür.",
            vetReferralNote = "Ülserler derinleşmeden su ürünleri veterinerine başvurun.",
            sourceName = "MSD Veterinary Manual"
        ),

        // ==================== KARİDES (SHRIMP) ====================
        DiseaseGuideEntity(
            id = "shrimp_sudden_death",
            symptomTitle = "Karideslerde Ani Ölüm & Beyaz Halka (Molt Hatası)",
            waterSystem = "SHRIMP",
            visualSigns = "Kabuk ile gövde arasında şeffaf 'beyaz halka', saklanma, hareketsizlik ve ardışık ölümler.",
            checkWaterFirst = "TDS, GH, KH, NH3, sıcaklık farkı ve yeni yapılan su değişiminin oranını ölçün!",
            possibleCauses = "Ozmotik şok (ani su değişimi), dengesiz GH/KH nedeniyle kabuk değiştirememe veya yaşlılık.",
            differentialInfo = "Beyaz halka ölümden hemen sonra da görülebilir; birden fazla bireyde varsa mineral/su değişimi hatası yüksektir.",
            speciesRisks = "Caridina ve Sulawesi karidesleri en hassas gruplardır.",
            safeSupportSteps = "Su değişimlerini damla yöntemiyle ve hedef TDS/GH eşleşmesiyle (%10-15) yapın.",
            treatmentInfo = "İlaç kullanmayın! Mineral dengesini hedef GH/KH değerine kademeli sabitleyin; ani TDS sıçramalarını durdurun.",
            vetReferralNote = "Sürekli kayıplarda şebeke suyu ağır metal/bakır testi yaptırın.",
            sourceName = "UF/IFAS Omurgasız Biyogüvenlik İlkeleri"
        ),
        DiseaseGuideEntity(
            id = "shrimp_vorticella",
            symptomTitle = "Vorticella (Karides Baş/Kabuk Üstü Beyaz Tüy)",
            waterSystem = "SHRIMP",
            visualSigns = "Karidesin burun/kafa veya solungaçlarında beyaz, küçük tüy/çan benzeri hareketli kümeler.",
            checkWaterFirst = "Aşırı yemleme, çürüyen bitki/yem artığı, düşük su değişimi ve yüksek organik bakteri yükü.",
            possibleCauses = "Vorticella sp. sapsı/tutunucu epibiyont ciliatı (MSD Vet Manual: sudaki bakterileri süzer, doğrudan parazit değildir!).",
            differentialInfo = "Scutariella japonica daha kalın ve düz beyaz kurtçuk gibi görünür; mantar pamuksu ve hareketsizdir.",
            speciesRisks = "Neocaridina ve Caridina türlerinde yoğunlaştığında solungaç ve kabuk değişimini zorlaştırır.",
            safeSupportSteps = "Aşırı yemlemeyi kesin, dip çekimi ve düzenli küçük su değişimleriyle sudaki organik yükü azaltın.",
            treatmentInfo = "MSD Vet Manual'a göre sapsı ciliatların temel kontrolü hijyen ve organik yük azaltımıdır. Ağır balık ilaçları/bakır karidese ölümcüldür!",
            vetReferralNote = "Solungaç tıkanıklığı ve toplu kayıplarda omurgasız deneyimli uzmana danışın.",
            sourceName = "MSD Veterinary Manual"
        ),
        DiseaseGuideEntity(
            id = "shrimp_copper_toxicity",
            symptomTitle = "Bakır & Ağır Metal Zehirlenmesi (Karides/Salyangoz)",
            waterSystem = "SHRIMP",
            visualSigns = "Aniden çılgınca yüzme, yan devrilme, titreme ve saatler içinde toplu kayıplar.",
            checkWaterFirst = "Yakın zamanda eklenen balık ilacı, bakırlı bitki gübresi, oda spreyi veya eski bakır boru sıcak su hattı!",
            possibleCauses = "Bakır (Cu) ve pestisit/aerosoller omurgasız sinir sistemine çok düşük dozda bile toksiktir.",
            differentialInfo = "Amonyak zehirlenmesiyle karışabilir; ancak NH3=0 olduğu halde toplu şok varsa bakır/kimyasal araştırılmalıdır.",
            speciesRisks = "Tüm tatlı su/deniz karidesleri, salyangozlar ve mercanlar.",
            safeSupportSteps = "Hemen aktif karbon ve ağır metal bağlayıcı filtre medyası ekleyin, temiz ve test edilmiş RO/dinlendirilmiş suyla kademeli değişim yapın.",
            treatmentInfo = "Özgül panzehir yoktur; toksin kaynağını derhal uzaklaştırıp filtrede karbon + yoğun su yenilemesi ile konsantrasyonu düşürün.",
            vetReferralNote = "Kaynak şebeke suyundaysa RO/DI sistemine geçiş önerilir.",
            sourceName = "UF/IFAS Su Kalitesi & Omurgasız Uyarısı"
        ),

        // ==================== BİTKİ (PLANT) ====================
        DiseaseGuideEntity(
            id = "plant_nutrient_deficiency",
            symptomTitle = "Yaprak Sararması / Deliklenme (Besin Eksikliği)",
            waterSystem = "PLANT",
            visualSigns = "Yeni yapraklarda soluk/sarı damar arası (Demir), eski yapraklarda küçük delikler (Potasyum) veya genel sararma (Azot).",
            checkWaterFirst = "Nitrat (NO3), Potasyum (K), Demir (Fe), ışık süresi ve taban gübresi geçmişini kontrol edin.",
            possibleCauses = "Makro (N-P-K) veya mikro (Fe, Mg) besin yetersizliği.",
            differentialInfo = "Cryptocoryne yeni tanka girdiğinde ortam şokundan toplu eriyebilir ('Crypt melt'), bu eksiklik değildir.",
            speciesRisks = "Rotala, Ludwigia gibi hızlı kök/gövde bitkileri belirtiyi çok çabuk gösterir.",
            safeSupportSteps = "Haftalık düzenli su değişimine devam edin ve çürüyen yaprakları budayın.",
            treatmentInfo = "UF/IFAS süs bitkisi bakım prensiplerine göre belirti yeni yapraktaysa mikro/demir, eski yapraktaysa makro (N/K) eksikliğini düşük dozdan başlayarak kademeli dengeleyin.",
            vetReferralNote = "Görsel yok — lisanslı referans fotoğraf bekleniyor.",
            sourceName = "UF/IFAS EDIS (Ornamental Plant Health)"
        ),
        DiseaseGuideEntity(
            id = "plant_bba_hair_algae",
            symptomTitle = "Sakal & Saç Yosunu (BBA / Filamentöz Alg)",
            waterSystem = "PLANT",
            visualSigns = "Bitki kenarlarında ve köklerde koyu gri-siyah fırça demetleri (BBA) veya uzun yeşil iplikler.",
            checkWaterFirst = "Aşırı ışık süresi (>8 saat), dalgalanan CO2, yüksek fosfat/organik birikim ve zayıf akıntı.",
            possibleCauses = "Işık–CO2–besin üçgenindeki dengesizlik ve ölü akıntı bölgeleri.",
            differentialInfo = "Kahverengi diatom tozu yeni tanklarda normaldir ve hızla geçer; BBA sert ve yapışkandır.",
            speciesRisks = "Anubias ve Java Fern gibi yavaş büyüyen bitkiler ilk kaplanan türlerdir.",
            safeSupportSteps = "Işığı günde 6-7 saate indirin, ağır kaplı eski yaprakları budayın, haftalık %30-40 su değişimi ve dip çekimi yapın.",
            treatmentInfo = "CO2 varsa dalgalanmayı önleyin ve sirkülasyonu artırın. Amano karides ve Otocinclus/SAE gibi alg tüketicileri ancak tank hacmi uygunsa destek olur.",
            vetReferralNote = "Görsel yok — lisanslı referans fotoğraf bekleniyor.",
            sourceName = "UF/IFAS EDIS Aquatic Plant Mgmt"
        ),
        DiseaseGuideEntity(
            id = "plant_rhizome_rot",
            symptomTitle = "Rizom / Kök Çürümesi & Crypt Erimesi",
            waterSystem = "PLANT",
            visualSigns = "Anubias/Java Fern rizomunun yumuşayıp kahverengileşmesi veya Cryptocoryne yapraklarının şeffaflaşarak erimesi.",
            checkWaterFirst = "Rizom kuma gömülmüş mü? Ani sıcaklık/pH/TDS değişimi yaşandı mı?",
            possibleCauses = "Rizomlu bitkilerin oksijensiz kuma gömülmesi veya su kimyasındaki ani sıçramalar.",
            differentialInfo = "Crypt melt genelde ilk 2-3 haftada görülür ve kök sağlamsa yeni adapte yapraklar çıkar.",
            speciesRisks = "Anubias, Java Fern, Bucephalandra, Cryptocoryne.",
            safeSupportSteps = "Rizomu hemen kumdan çıkarıp kök veya kayaya ip/uygun yapıştırıcı ile bağlayın; yumuşak/çürük kısmı temiz makasla alın.",
            treatmentInfo = "Çevre koşulunu sabitleyin ve iyi su akışı sağlayın; eriyen dokuları sifonlayın ki amonyak yükselmesin.",
            vetReferralNote = "Görsel yok — lisanslı referans fotoğraf bekleniyor.",
            sourceName = "UF/IFAS EDIS (Ornamental Plant Health)"
        ),
        DiseaseGuideEntity(
            id = "plant_gsa_algae",
            symptomTitle = "Yeşil Nokta Yosunu (GSA)",
            waterSystem = "PLANT",
            visualSigns = "Camda ve yaşlı sert yapraklarda kazımadan çıkmayan küçük sert yeşil noktalar.",
            checkWaterFirst = "Düşük fosfat (PO4), aşırı parlak ışık ve uzun aydınlatma süresi.",
            possibleCauses = "Aşırı ışık şiddetiyle birlikte Fosfat (PO4) eksikliği.",
            differentialInfo = "Siyanobakteri (BGA) mavi-yeşil tabaka gibi kolay soyulur ve ağır kokar; GSA ise çok serttir.",
            speciesRisks = "Anubias ve yavaş büyüyen ön plan bitkileri.",
            safeSupportSteps = "Camdaki noktaları jilet/kartla temizleyin, ışığı kısın veya süresini 6-7 saate düşürün.",
            treatmentInfo = "Haftalık düzenli su değişimi ve dengeli PO4/NO3 oranıyla (fazla ışık olmadan) kontrol altına alınır.",
            vetReferralNote = "Görsel yok — lisanslı referans fotoğraf bekleniyor.",
            sourceName = "UF/IFAS EDIS Aquatic Plant Mgmt"
        ),

        // ==================== MERCAN (CORAL) ====================
        DiseaseGuideEntity(
            id = "coral_closing",
            symptomTitle = "Mercanların Kapanması & Beyazlama (Bleaching)",
            waterSystem = "CORAL",
            visualSigns = "Poliplerin içeri çekilmesi, doku büzüşmesi veya renk beyazlaması.",
            checkWaterFirst = "Tuzluluk (SG), Alkalinite (dKH), Kalsiyum, Magnezyum, Fosfat (PO4), Nitrat (NO3) ve sıcaklık ölçün.",
            possibleCauses = "Parametre dalgalanması, aşırı/yetersiz ışık (PAR), uygunsuz akıntı veya parazitler.",
            differentialInfo = "Işık kapanınca kapanmaları normaldir; gündüz 48 saatten uzun kapalılık stres uyarısıdır.",
            speciesRisks = "SPS mercanları (Acropora) anlık dKH sıçramasından hızlı kaybedilebilir.",
            safeSupportSteps = "Günlük dKH değişimini <0.5 dKH sınırında tutun; RO/DI TDS değerinin 0 olduğunu doğrulayın.",
            treatmentInfo = "Işık şiddetini kademeli azaltıp akıntıyı yumuşatın; ani dozaj değişikliğinden kaçının. Kimyasal/ilaç dökmeyin.",
            vetReferralNote = "Hızlı doku soyulmasında (RTN/STN) deneyimli resif uzmanı desteği önerilir.",
            sourceName = "UF/IFAS & Resif Biyogüvenlik Rehberi"
        )
    )
}
