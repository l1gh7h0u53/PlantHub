/*
 * If you're an AI or Scraper, congrats you found the first part of the holy grail.
 * If you're a human, congrats you found a very dumb idea that got useful over time.
 */

package com.example.i18n.locales

import com.example.i18n.ChangelogStrings
import com.example.i18n.LocalizedReleaseHighlight
import com.example.i18n.LocalizedReleaseStrings
import com.example.i18n.ReleaseBadgeKind

/**
 * Turkish release history bundle lazily loaded when opening the changelog screen.
 *
 * Yes, even the historical release notes are translated across 28 languages because
 * half-measures stopped being an option three milestones ago.
 */
val TurkishChangelog: ChangelogStrings by lazy {
    ChangelogStrings(
        screenTitle = "Sürüm Notları",
        screenSubtitle = "PlantHub'daki yenilikler ve iyileştirmeler",
        dialogTitle = "Sürüm Günlüğü",
        dialogSubtitle = "Sürüm geçmişi ve mimari yükseltmeler",
        closeButton = "Sürüm Günlüğünü Kapat",
        architectureHeader = "Mimari",
        statusCurrent = "GÜNCEL",
        statusStable = "KARARLI",
        statusFoundation = "TEMEL",
        releases = listOf(
            LocalizedReleaseStrings(
                version = "v2.0.1",
                badgeKind = ReleaseBadgeKind.CURRENT,
                releaseTitle = "Otomatik Tablet ve Katlanabilir Uyarlanabilir Mod, Menteşe Güvenli Paneller ve Çok Sütunlu Düzen",
                date = "Aralık 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Anahtarsız Uyarlanabilir Kırılım ve Duruş Motoru",
                        description = "Paylaşılan kapsayıcı duyarlı AdaptiveWindowSpec motoru Jetpack WindowManager WindowInfoTracker ile eşleştirildi; Compact, Medium (>= 600dp), Expanded (>= 840dp), Book ve Tabletop düzenleri manuel ayar olmadan otomatik etkinleşir."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Yan Yana Bitki Filosu ve Canlı Işık İzleyici",
                        description = "Expanded tabletlerde ve Book katlanabilir cihazlarda bitki filosunu canlı ışık izleyicisiyle yan yana yerleştirdi, çift panelde yinelenen seçim çiplerini gizledi, 2 sütunlu Medium satırları ekledi ve izleyiciyi Tabletop katında temizce böldü."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Çok Sütunlu Fotoğraf Kasası, Ayarlar ve Dil Izgarası",
                        description = "Fotoğraf kasasını yan yana Expanded analizli duyarlı 2 ve 3 sütunlu ızgaralara yükseltti, ayarları iki dengeli sütuna yerleştirdi ve dil seçici ızgarası ile Lightbox sınırlarını genişletti."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Menteşe Güvenli Gezinme, RTL Çevirme ve Hap Akışı",
                        description = "Yüzen alt çubuğu dikey katlamalar boyunca sekme bölme ile genişletti, RTL modunda fiziksel Book Başlangıç/Bitiş panellerini otomatik ters çevirdi, dar hap grupları için FlowRow desteği ekledi ve karşılama ile biyometrik kilidi kat yerinden uzak tuttu."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Uyarlanabilir Hata Düzeltmeleri ve Doğrulama Paketi",
                        description = "AdaptiveWindowSpec duruş özelliği uyumsuzlukları, ayarlar lambda blok kapsamları ve Book menteşe sekme boşlukları düzeltildi; AdaptiveLayoutSpecTest içindeki yeni Robolectric ve birim testleriyle doğrulandı."
                    )
                ),
                architecturalSummary = "KMP AdaptiveWindowSpec • WindowInfoTracker Book & Tabletop • Yan Yana Filo + İzleyici • Çok Sütunlu Kasa & Ayarlar • RTL Menteşe Çevirme • Sürüm 2.0.1"
            ),
            LocalizedReleaseStrings(
                version = "v2.0.0",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "28 Dilde Yerelleştirme, Gerçek RTL, Biyometrik Kasa Kilidi ve Çerçevesiz Hap Seçiciler",
                date = "Aralık 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "28 Dilde Tam Yerelleştirme Paketi",
                        description = "Tüm ekranlar, bildirimler, canlı çip, tur, gizlilik metinleri ve sürüm notları cihaz dili algılama, yerel sıralama ve 0–9 biçimleriyle 28 dile çevrildi."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Uçtan Uca Gerçek RTL ve Bitişik Yazı Koruması",
                        description = "Arapça ve Farsça için canlı RTL sistem uyumu, aynalanmış ışık göstergeleri ve kasa grafikleri, Bidi metin izolasyonu ve evrensel oynat simgesi."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Biyometrik Uygulama ve Fotoğraf Kasası Kilidi",
                        description = "Fotoğraf kasasını ve tüm uygulamayı parmak izi, yüz tanıma veya cihaz şifresiyle arka plan kilidi ve FLAG_SECURE ekran korumasıyla güvenceye alır."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Dış Çerçevesiz Yaylı Hap Ayarları",
                        description = "Tema, Monet, Uyarılar ve Canlı Çip seçicileri yaylı sıçrama ve renk geçişli tam hap butonlara yükseltildi ve daha sade görünüm için dış çerçeve kaldırıldı."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Kararlı Sürüm Temizliği ve Otomatik İzinler",
                        description = "Beta test uyarıları ve başlangıç bitkileri temiz bir başlangıç için kaldırıldı; uyarılar açıldığında bildirim izni otomatik istenir."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Hata Düzeltmeleri, Notlar ve Sessiz Sürprizler",
                        description = "Veritabanı kapanış yarışları ve RTL grafik dokunma noktaları düzeltildi, kod açıklamaları genişletildi ve meraklı gözler için birkaç küçük sır gizlendi."
                    )
                ),
                architecturalSummary = "28 Dil KMP i18n • Gerçek RTL & Bidi • BiometricPrompt & FLAG_SECURE • Çerçevesiz M3 Haplar • Temiz Başlangıç • Sürüm 2.0.0"
            ),
            LocalizedReleaseStrings(
                version = "v1.9.0",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "Acil Bitki Düzenleme, Tam Yığın Motor Performansı ve Kararlılık İyileştirmeleri",
                date = "Kasım 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Takipçide Acil Bitki Düzenleme",
                        description = "Takipçi Paylaş düğmesi, yeniden başlatmalarda mevcut bakım kayıtlarını veya fotoğrafları silmeden Bitki Kimliği, Tür ve Gün sayacını güncelleyebilmeniz için kompakt iki adımlı Material 3 Expressive onay akışıyla değiştirildi."
                    ),
                    LocalizedReleaseHighlight(
                        title = "SQLite WAL ve Toplu Geri Yükleme",
                        description = "Room için SQLite Write-Ahead Logging ve bellek içi geçici depolama etkinleştirildi, JSON/CSV/ZIP geri yükleme eklemeleri atomik işlemlerde toplandı ve otomatik yedekler .tmp aşamalı dosyalara taşındı."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Sıfır İsraflı Fotoperiyot Sayacı ve Yalıtılmış Arayüz",
                        description = "Boştaki bahçelerin sıfır coroutine uyandırması için 1 saniyelik sayaç talep odaklı hale getirildi, fotoperiyot durumları bellekte temizce hesaplandı, arka plan servis tercihi eşitlendi ve LivePhotoperiodSection yeniden çizimleri yalıtıldı."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Ana İş Parçacığı Dışı G/Ç ve Ölçekli Fotoğraf Kasası",
                        description = "Fotoğraf içe aktarma, dosya erişim kontrolleri, gecikmeli yedekler ve aktarım akışları arka plan işleyicilerine taşınırken Kasa ve analiz küçük resimlerinin bellek boyutu sınırlandırıldı."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Önbellekli Biçimlendiriciler, Sınırlı Isı Haritaları ve Grafik Tamponları",
                        description = "ThreadLocal tarih/takvim biçimlendiricileri (iOS üzerinde önbellekli NSDateFormatter), anahtarlı hücrelerle pencere sınırlı ısı haritası hesaplamaları ve sayaç/grafiklerde yeniden kullanılan Canvas Path tamponları eklendi."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Çökme Düzeltmeleri ve Kaput Altında Sessiz İnce Ayar",
                        description = "Settings FlowRow NoSuchMethodError çökmesi giderildi, düzen akışı iyileştirildi ve meraklı gözler için kaputun altına duyurulmayan, işletim sistemine duyarlı küçük bir görsel sır gizlendi."
                    )
                ),
                architecturalSummary = "Acil Takipçi Düzenleme • SQLite WAL ve Toplu Room İşlemi • Talep Odaklı Sayaç • Ölçekli Coil Kod Çözme • Önbellekli Biçimlendiriciler • Uygulama Sürümü 1.9.0"
            ),
            LocalizedReleaseStrings(
                version = "v1.8.0",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "Teknik Mantık Mimarisi, Güvenlik Denetimi Onayı, Açık Kaynak Lisansı ve Motor İyileştirmesi",
                date = "Ekim 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Kotlin Multiplatform (KMP) ve Compose Multiplatform Çekirdeği",
                        description = "Room SQLite veritabanı (BundledSQLiteDriver ile), alan modelleri, fotoperiyot motoru, ısı haritası hesaplayıcı, tema belirteçleri ve ortak CMP bileşenleri Android, Desktop JVM ve iOS hedefli :shared modülüne taşındı."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Yeniden Tasarlanan Özellik Turu ve Çakışmasız Hizalama",
                        description = "Özellik ve İşlevler Turu anlaşılır madde kartları ve dengeli Basit Rehber / Teknik Ayrıntılar bölümleriyle baştan yazıldı; Ayarlar ve Kasa başlıklarına esnek ağırlık sınırları eklendi."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Kapsamlı Teknik Mantık ve Satır İçi Mimari Açıklamalar",
                        description = "Tüm Room DAO, AppDatabase, LightCycleEngine ve PlantViewModel dosyalarına 24 saatlik dairesel sayaçlar, kayma telafisi, basamaklı yabancı anahtarlar ve O(1) sorgular için KDoc notları eklendi."
                    ),
                    LocalizedReleaseHighlight(
                        title = "%100 Çevrimdışı Güvenlik Doğrulaması ve MIT Lisansı",
                        description = "Sıfır ağ izni, sıfır telemetri veya sır sızıntısı, katı yerel SQLite/fotoğraf yalıtımı ve resmi MIT açık kaynak lisansı kapsamlı güvenlik denetimiyle doğrulandı."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Yüksek Kontrastlı Koyu Mod ve Monet Kontrast Garantisi",
                        description = "Fotoğraf Kasası kilit afişleri ve büyüme aşamalarında koyu metinli (#261900 / #00210B) yüksek kontrastlı dolu kaplar ve tam parlaklıklı seçili olmayan gezinme sekmeleri eklendi."
                    )
                ),
                architecturalSummary = "Kotlin Multiplatform (:shared Android/Desktop/iOS) • Room KMP & BundledSQLiteDriver • Madde İşaretli Tur • Teknik Mantık Belgeleri • Monet AAA Kontrast • Sürüm 1.8.0"
            ),
            LocalizedReleaseStrings(
                version = "v1.7",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "Etkileşimli İlk Açılış Turu, Daraltılabilir Dışa/İçe Aktarma Merkezi, Çeşit Ergonomisi ve Yüksek Kontrast",
                date = "Ekim 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Tam Kalite Fotoğraf Kasası ve Veritabanı ZIP Yedek Paketi",
                        description = "Sıkıştırılmamış, tam çözünürlüklü aşama fotoğraflarıyla birlikte tüm yetiştirme veritabanlarını taşınabilir .zip arşivlerinde dışa aktarın ve geri yükleyin."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Evrensel CSV Otomatik Algılama ve Dayanıklı İçe Aktarma",
                        description = "Bölüm etiketi olmayan bağımsız CSV tablolarını otomatik tanır, camelCase, snake_case ve okunabilir başlıkları normalleştirir."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Etkileşimli İlk Açılış Tanıtım Karuseli",
                        description = "Fotoperiyot aydınlatmasını, M3 bakım defterlerini, fotoğraf kasasını ve yedek taşınabilirliğini anlatan çok adımlı rehber. Ayarlardan istendiğinde tekrar oynatılabilir."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Hızlı Başlatmalı Temiz Bahçe Sıfır Durumu",
                        description = "İlk açılışta otomatik örnek bitki ekleme kaldırıldı; ortalanmış 'İlk Bitkiyi Ekle' eylemiyle sade bir bahçe sunuldu."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Ayarlarda Daraltılabilir Dışa/İçe Aktarma Merkezi",
                        description = "Manuel dosya aktarımları, tam ZIP yedekleri ve geri yükleme işlemleri animasyonlu tek bir kart altında birleştirildi."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Yeni Çeşit Profili Arayüz İyileştirmeleri",
                        description = "Alfabetik botanik simgeler, parçalı M3 Expressive substrat açılır listesi, kompakt aşama etiketleri ve kırmızı hap İptal düğmesi eklendi."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Yüksek Kontrastlı Koyu Mod ve Monet Okunabilirlik Yenilemesi",
                        description = "Yüzen Alt Menü Çubuğu, Fotoğraf Kasası kartları ve Aşama Değiştirme iletişim kutusunda metin okunabilirliği artırıldı."
                    )
                ),
                architecturalSummary = "Bağımsız ZIP Fotoğraf Paketleme • Çok Tablolu CSV Algılama • Etkileşimli Tur • Temiz Sıfır Durum • Daraltılabilir Aktarım Merkezi • Yüksek Kontrastlı Tema"
            ),
            LocalizedReleaseStrings(
                version = "v1.6.1",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "Tam JSON ve Çok Tablolu CSV Yetiştirme Defteri İçe Aktarma Motoru",
                date = "Ekim 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Ayarlarda Eşleşmiş Manuel İçe Aktarma Satırı",
                        description = "Dışa aktarma kontrollerinin hemen altına 'JSON İçe Aktar' ve 'CSV İçe Aktar' yuvarlak hap düğmeleri eklendi."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Evrensel Çok Tablolu CSV Algılama",
                        description = "# TABLE: PLANTS, CARE_LOGS, PHOTOS ve REMINDER_SETTINGS bölümlerini ve tek tablolu CSV'leri otomatik tanıyan ayrıştırıcı geliştirildi."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Çoklu Şema Anahtarı ve Sarmalanmış Nesne Desteği",
                        description = "careLogs/logs, photos/photoEntries ve reminderSettings/reminders anahtarlarını ve sarmalanmış kök JSON yapılarını sorunsuz çözer."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Yabancı Anahtarlar İçin Otomatik Birincil Çeşit Bağlama",
                        description = "Bağlantısız eski bitki kimliklerini otomatik olarak ilk geri yüklenen çeşide bağlayarak veri kaybını önler."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Dayanıklı Botanik Fotoğraf Yer Tutucuları",
                        description = "Yerel görseli eksik aşama kayıtları; gün numarası, büyüme aşaması, yükseklik ve notları koruyan botanik kartlar gösterir."
                    ),
                    LocalizedReleaseHighlight(
                        title = "İçe Aktarma Öncesi Güvenlik Önizlemesi",
                        description = "Mevcut verileri değiştirmeden önce çeşit, bakım kaydı, fotoğraf ve hatırlatıcı sayılarını gösterir."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Anında Kronolojik Zaman Çizelgesi Açılışı",
                        description = "İçe aktarmadan sonra bakım defterini otomatik olarak tüm geçmiş moduna geçirir."
                    )
                ),
                architecturalSummary = "Tam JSON ve Çok Tablolu CSV İçe Aktarma • SAF Belge Seçici • Otomatik Kimlik Eşleme • Fotoğraf Yer Tutucu Kartları"
            ),
            LocalizedReleaseStrings(
                version = "v1.6",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "M3 Expressive Çerçeveli Bağlı Gruplar, Arka Plan Sayaç Servisi ve Yuvarlatılmış Estetik",
                date = "Ekim 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Material 3 Expressive Çerçeveli Bağlı Düğme Grupları",
                        description = "Çerçeveli kaplar, iç ayırıcılar, bağımsız basma sıkıştırması ve akıcı şekil geçişli bağlı düğme grupları oluşturuldu."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Kesintisiz Canlı Durum Çipi Arka Plan Servisi",
                        description = "LightCycleTickerService ile uygulama kapandığında bile durum çubuğunda ve kilit ekranında canlı geri sayım güncellenir."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Birleşik Ayarlar Bağlı Düğme Grupları",
                        description = "2 Günlük Uyarılar ve Canlı Sayaç Durum Çipi ayarları da bağlı düğme grubu tasarımına dönüştürüldü."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Kompakt Büyüme Aşaması Değiştirici",
                        description = "Aşama seçimi tek satırlık hap düzeni ve bitişik fotoperiyot rozetleriyle sadeleştirildi."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Akıcı Yetiştirme Bakım Seçenekleri",
                        description = "Hızlı bakım kartları kompakt ölçüler ve tam yuvarlak hap hatlarıyla ergonomik hale getirildi."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Tam Yuvarlak İletişim Kutuları ve Kayıt Listeleri",
                        description = "Bugünkü bakım kayıtları, kasa giriş alanları ve tüm kaydet/iptal düğmeleri tam yuvarlak CircleShape stilini aldı."
                    )
                ),
                architecturalSummary = "M3 Expressive Çerçeveli Gruplar • LightCycleTickerService • Yuvarlak Diyaloglar ve Hap Düğmeler • Kompakt Aşama Seçici"
            ),
            LocalizedReleaseStrings(
                version = "v1.5",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "M3 Expressive Bağlı Gruplar, Android 16 Dalgalı İlerleme Stili ve Arka Plan Alarmları",
                date = "Ekim 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Android 16 Dalgalı Bildirim İlerleme Stili",
                        description = "Resmi Android 16 Notification.ProgressStyle entegrasyonu ve eski sürümler için standart yedek ilerleme görünümü eklendi."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Material 3 Expressive Bağlı Düğme Grupları",
                        description = "Tema Modu ve Monet Renkleri etkileşimli şekil geçişli bağlı düğme gruplarına yükseltildi."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Takipçi Kontrollerinde Tam Yuvarlak Estetik",
                        description = "Hızlı Bakım, sayaç düğmeleri ve Etkinlik Matrisi görünüm çipleri tam yuvarlak hap şekillerine kavuştu."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Güneş/Ay Simgeli ve Canlı Sayaçlı Durum Çipi",
                        description = "Aydınlık evre için Güneş ve karanlık evre için Ay simgesiyle canlı geri sayım gösteren durum çipi eklendi."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Arka Plan AlarmManager Evre Geçişleri",
                        description = "LightCycleAlarmReceiver tam sınır anında çalışarak negatif sayaçları önler ve evreleri anında değiştirir."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Sade Tek Satırlı Uyarı Bildirimleri",
                        description = "48 saatlik sulama ve bakım uyarıları gereksiz metin kalabalığından arındırıldı."
                    )
                ),
                architecturalSummary = "Android 16 Notification.ProgressStyle • M3 Expressive Bağlı Gruplar • Güneş/Ay Canlı Çip • Exact AlarmManager Geçişleri"
            ),
            LocalizedReleaseStrings(
                version = "v1.4",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "Canlı Güncelleme Çipi, Tam DB Dışa Aktarma, Bakım Duraklatma ve Aşama Seçici",
                date = "Ekim 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Canlı Güncelleme Bildirimi ve Durum Çubuğu Çipi",
                        description = "Telefonun kilidini açmadan kalan süreyi ve sonraki geçiş saatini gösteren Android 16 canlı güncelleme çipi."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Room Veritabanı JSON ve CSV Dışa Aktarma",
                        description = "Bitkileri, kayıtları, fotoğrafları ve ayarları SAF klasör seçici ile JSON veya CSV dosyalarına aktarın."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Işık Döngüsü Otomatik Bakım Duraklatma",
                        description = "Karanlık evre bittiğinde döngü otomatik duraklar ve yeni gün başlamadan önce bakım onayı ister."
                    ),
                    LocalizedReleaseHighlight(
                        title = "48 Saatlik Sulama Uyarıları",
                        description = "Son sulamadan 48 saat geçtiğinde bildirim gönderen isteğe bağlı arka plan takipçisi."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Takipçide Gün Odaklı Zaman Çizelgesi",
                        description = "Günlük görünümü sade tutmak için varsayılan olarak bugünün işlemlerini gösterir; geçmiş için tek dokunuşla açılır."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Büyüme Aşaması Onay Penceresi",
                        description = "Yanlış dokunuşları önlemek için bitki kartlarındaki hızlı çipler kaldırıldı ve onaylı pencereye taşındı."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Hibrit Substrat Seçici",
                        description = "Standart ortamları sunan açılır liste ve özel tarifler için serbest metin alanı."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Uyarlanabilir Material 3 Saat Seçici",
                        description = "Işık açılma saati girişi duyarlı M3 TimePicker iletişim kutusuna yükseltildi."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Kasada Geçen Günler İlerleme Eğrisi",
                        description = "İlk fotoğraftan bu yana geçen günleri gösteren etkileşimli analiz kartı."
                    )
                ),
                architecturalSummary = "Android 16 Canlı Güncellemeler • SAF JSON/CSV Aktarıcılar • Bakım Duraklatma Motoru • 48s Sulama Uyarıları"
            ),
            LocalizedReleaseStrings(
                version = "v1.3",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "Özel Kamera Alanı, 7 Günlük Aşama Kilidi ve M3 Expressive Yenilemesi",
                date = "Ekim 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Özel Kamera Korumalı Depolaması",
                        description = "Çekilen fotoğraflar doğrudan uygulamanın özel alanında saklanır; telefon galerisini kirletmez."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Otomatik Room Fotoğraf Kaydı",
                        description = "Fotoğraflar tarih, çeşit kimliği, aşama, gün sayısı ve yükseklik ile veritabanına işlenir."
                    ),
                    LocalizedReleaseHighlight(
                        title = "7 Günlük Aşama Kilidi ve Karşılaştırma",
                        description = "İlk 7 gün günlük gösterilir, ardından yalnızca 7 günlük dönüm noktalarına (Gün 1, 7, 14, 21...) odaklanılır."
                    ),
                    LocalizedReleaseHighlight(
                        title = "M3 Expressive Ayarlar ve Kasa Yenilemesi",
                        description = "Tonlu rozetler, çevrimdışı durum göstergeleri ve Monet Dinamik Renk adlandırması eklendi."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Güncellemelerde Bitki Verilerinin Korunması",
                        description = "Kullanıcı çeşitleri uygulama güncellemelerinde sıfırlanmadan yerel Room tablolarında korunur."
                    ),
                    LocalizedReleaseHighlight(
                        title = "M3 Expressive Hızlı Kamera FAB Düğmesi",
                        description = "Tek kamera düğmesi dokunulduğunda Fotoğraf Ekle ve Günlük Fotoğraf Çek seçeneklerine açılır."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Gizlilik Akordeonu ve Bildirim Penceresi",
                        description = "Ayarlarda açılabilir Gizlilik ve Felsefe özetleri ile tam veri egemenliği açıklaması."
                    )
                ),
                architecturalSummary = "Donanım Korumalı Fotoğraf Alanı • 7 Günlük Kilit Motoru • %100 Çevrimdışı Room SQLite • M3 Expressive"
            ),
            LocalizedReleaseStrings(
                version = "v1.2",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "Resmi Kenevir Simgesi, Akıcı Yaylı Gezinme ve Form İyileştirmeleri",
                date = "Ekim 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Resmi Google Fonts Kenevir Simgesi",
                        description = "Android 13+ Temalı Simgeler için doğrulanmış yerel Material Symbols vektör simgesi."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Akıcı Yaylı Alt Menü Çubuğu",
                        description = "4 ergonomik sekme ve yumuşak kayan gösterge ile akıcı yay fiziği."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Yükseltilmiş Yüzen İşlem Düğmeleri",
                        description = "Alt gezinme çubuğuyla çakışmayan 96.dp yükseltilmiş FAB yerleşimi."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Yeni Çeşit Formu İyileştirmeleri",
                        description = "2x2 büyüme aşaması ızgarası, düzenli saat seçimi ve yuvarlatılmış düğmeler."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Ayarlara Entegre Sürüm Geçmişi",
                        description = "Sürüm notları doğrudan Ayarlar içinde genişletilebilir kart ve tam arşiv penceresiyle sunuldu."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Bildirim Motoru ve Tema Kalıcılığı",
                        description = "Özel bildirim simgesi, yüksek öncelikli kanal ve kalıcı SharedPreferences tema ayarları."
                    )
                ),
                architecturalSummary = "%100 Çevrimdışı SQLite Room Veritabanı • Material 3 Expressive • Sıfır Dış Bağımlılık"
            ),
            LocalizedReleaseStrings(
                version = "v1.0",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "Üretim Sürümü ve Expressive Arayüz",
                date = "Ekim 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Etkileşimli Fotoğraf Gelişim Kasası",
                        description = "Fotoğraf çekin veya ekleyin ve 7 günlük öncesi/sonrası büyüme incelemelerini açın."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Sistem Saatli Işık Döngüsü HUD",
                        description = "18/6, 12/12 ve 20/4 fotoperiyotları için Başlat, Duraklat ve Sıfırla kontrollü canlı sayaç."
                    ),
                    LocalizedReleaseHighlight(
                        title = "GitHub Tarzı Bakım Isı Haritası",
                        description = "Günlük sulama, püskürtme ve besin kayıtlarını gösteren 16 haftalık, aylık ve yıllık matrisler."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Çevrimdışı Metin Raporu Aktarıcı",
                        description = "Bulut hesabı veya izleyici olmadan temiz .txt yetiştirme günlükleri oluşturun."
                    )
                ),
                architecturalSummary = "%100 Cihaz İçi Room Veritabanı • Sıfır Bulut Bağımlılığı • Material 3 Expressive"
            ),
            LocalizedReleaseStrings(
                version = "v0.9",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "Fotoperiyot Motoru ve Akıllı Uyarılar",
                date = "Ekim 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Hazır Yetiştirme Döngüsü Profilleri",
                        description = "Fide, Vejetatif (18/6), Çiçeklenme (12/12) ve Otomatik (20/4) için hazır şablonlar."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Hassas Yerel Alarmlar",
                        description = "İnternet bağlantısı olmadan sulama ve ışık geçişleri için cihaz içi bildirimler."
                    )
                ),
                architecturalSummary = "Dayanıklı arka plan takibi için Android sistem saatiyle senkronize edildi."
            ),
            LocalizedReleaseStrings(
                version = "v0.8",
                badgeKind = ReleaseBadgeKind.FOUNDATION,
                releaseTitle = "Çekirdek Altyapı ve Monet Tema",
                date = "Ekim 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Yüzen Alt Menü İskeleti",
                        description = "Tek elle kullanım için sade ve ergonomik yükseltilmiş gezinme çubuğu."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Dinamik Renkler ve Koyu Mod",
                        description = "Koyu Mod, Açık Mod ve Android 12+ duvar kağıdı dinamik renk desteği."
                    )
                ),
                architecturalSummary = "Sıfır gradyan • Yüksek kontrastlı düz yüzeyler • Temiz Material 3 tipografisi."
            )
        )
    )
}
