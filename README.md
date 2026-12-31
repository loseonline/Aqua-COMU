# AquaÇOMÜ — Akvaryum Bakım, Kurulum ve Canlı Ansiklopedisi (Android)

**AquaÇOMÜ**, Çanakkale Onsekiz Mart Üniversitesi (ÇOMÜ) öğrenci projesi olarak geliştirilen; tatlı su, tuzlu su, acı su ve soğuk su akvaryumları için **yapay zekâsız, tamamen çevrimdışı çalışan**, sade ve anlaşılır Türkçe bir Android uygulamasıdır.

## Öne Çıkan Özellikler

- **Balık Seçimi & Dış Filtre Anketi:** 5 basit soruyla (alan, deneyim, görünüm tercihi, filtre ve su türü) kullanıcıya en uygun canlıları, dış filtre/pipo filtre önerisini (sepet katmanlarıyla) ve örnek sabah–akşam yem menüsünü önerir.
- **Herkes İçin Kolay Rehber (Çocuk Dostu):** Fanus yasağı, "en son balık alınır" altın kuralı, dış filtre (canister) rehberi, **sabah proteinli / akşam otçul** çeşitli yem menüleri (Lepistes, Betta, Neon Tetra & Rasbora, Japon balığı, Corydoras & Vatoz, Karides), bakteri kültürü kullanımı, evde su dinlendirme/doğru su değişimi, basit hastalık yaklaşımı ve üretim koşulları.
- **Hedef Türe Göre Kurulum Sihirbazı:** Seçilen türe göre hacim, sistem, ekipman ve yem görevlerini otomatik hazırlar; fanus seçildiğinde ilerlemeyi engeller.
- **81 İl Çeşme Suyu & Tür Elemesi:** İl ve ilçe seçerek tatlı su türlerini Uygun / Dikkat / Riskli olarak sınıflandırır. *Not: Türkiye'de 81 il belediyesi için tek bir ortak canlı API olmadığından, uygulama `ConnectivityManager` ile çevrimiçi/çevrimdışı durumu gösterir ve yerel belediye referans su profillerini kullanır.*
- **Zorunlu Bakım Testi & Risk Raporu:** 8 soruluk test sonucunda kullanıcının balıklarının sağlıklı yaşama veya risk altında olma durumunu raporlar ve DataStore'a kaydeder.
- **Kapsamlı Canlı Ansiklopedisi & 20 Hesaplayıcı:** Room veritabanında 88 tür, 13 hastalık belirtisi ve 20 gerçek formüllü akvaryum hesaplayıcısı.

## Mimari & Teknolojiler

- **Dil / UI:** Kotlin, Jetpack Compose, Material 3 — Sade iOS esinli açık/koyu tema (`Color.kt`, `Theme.kt`) ve `Figtree` + `DM Sans` yerel tipografi (`res/font/`)
- **Navigasyon:** Jetpack Navigation Compose (5 ana sekme + sihirbaz, anket, rehber, 81 il suyu, test, detay/uzman ekranları)
- **Durum Yönetimi:** MVVM (`AquaTankViewModel` + `StateFlow` / `collectAsStateWithLifecycle`)
- **Yerel Veritabanı:** Room (`aquatank_local.db`, KSP ile derlenmiş)
- **Kullanıcı Tercihleri:** Jetpack DataStore Preferences (`aquatank_preferences`)
- **Arka Plan Hatırlatmaları:** WorkManager (`MaintenanceReminderWorker`, haftalık su testi/değişim bildirimi)
- **Görsel Yükleme:** Coil (`AsyncImage`)

## Kurulum & Derleme

1. Projeyi Android Studio veya AI Studio Build ortamında açın.
2. Uygulama yapay zekâ veya bulut servisi olmadan tamamen cihaz içinde çalışır.
3. Derleme için: `./gradlew :app:assembleDebug`
