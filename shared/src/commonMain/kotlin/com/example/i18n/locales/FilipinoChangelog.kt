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
 * Filipino release history bundle lazily loaded when opening the changelog screen.
 *
 * Yes, even the historical release notes are translated across 28 languages because
 * half-measures stopped being an option three milestones ago.
 */
val FilipinoChangelog: ChangelogStrings by lazy {
    ChangelogStrings(
        screenTitle = "Mga Tala ng Paglabas",
        screenSubtitle = "Mga bago at pinahusay sa PlantHub",
        dialogTitle = "Talaan ng Paglabas",
        dialogSubtitle = "Kasaysayan ng bersyon at mga pag-upgrade sa arkitektura",
        closeButton = "Isara ang Talaan ng Paglabas",
        architectureHeader = "Arkitektura",
        statusCurrent = "KASALUKUYAN",
        statusStable = "MATATAG",
        statusFoundation = "PUNDASYON",
        releases = listOf(
            LocalizedReleaseStrings(
                version = "v2.0.1",
                badgeKind = ReleaseBadgeKind.CURRENT,
                releaseTitle = "Kusang Tablet at Foldable Adaptive Mode, Hinge-Safe na Pane at Multi-Column na Ayos",
                date = "Disyembre 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Walang-Toggle na Adaptive Breakpoint at Posture Engine",
                        description = "Nagdagdag ng shared na container-aware AdaptiveWindowSpec engine kasama ng Jetpack WindowManager WindowInfoTracker upang kusang gumana ang Compact, Medium (>= 600dp), Expanded (>= 840dp), Book, at Tabletop layout nang walang manual na switch."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Magkatabing Plants Fleet at Live Light Tracker",
                        description = "Pinagsama ang Plants Fleet katabi ng live Light Tracker sa Expanded tablet at Book foldable, itinago ang dobleng selector chip sa dual-pane mode, nagdagdag ng 2-column Medium row, at maayos na hinati ang Tracker sa Tabletop fold."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Multi-Column Photo Vault, Settings at Grid ng Wika",
                        description = "Pinaangat ang Photo Vault sa tumutugong 2- at 3-column grid na may magkatabing Expanded analytics, inayos ang Settings sa dalawang balanseng kolum, at pinalawak ang Language Selector grid at mga hangganan ng Lightbox."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Hinge-Safe Navigation, RTL Flip at Pill Reflow",
                        description = "Pinalawak ang Floating Bottom Bar na may tab splitting sa patayong tupi, kusang ibinaligtad ang pisikal na Book Start/End pane sa RTL, nagdagdag ng FlowRow fallback para sa makikipot na pill group, at iniwas sa tupi ang Onboarding at Biometric Lock."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Mga Adaptive Bug Fix at Verification Suite",
                        description = "Inayos ang hindi tugmang AdaptiveWindowSpec posture property, block lambda scoping sa Settings, at espasyo ng tab sa Book hinge, na may bagong Robolectric at unit tests sa AdaptiveLayoutSpecTest."
                    )
                ),
                architecturalSummary = "KMP AdaptiveWindowSpec • WindowInfoTracker Book & Tabletop • Magkatabing Fleet + Tracker • Multi-Column Vault & Settings • RTL Hinge Flip • Bersyon 2.0.1"
            ),
            LocalizedReleaseStrings(
                version = "v2.0.0",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "28-Wikang Lokal, Totoong RTL, Biometric Vault Lock at Mas Malinis na Pill UI",
                date = "Disyembre 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Kumpletong 28-Wikang Lokalisasyon",
                        description = "Isinalin ang lahat ng screen, notification, Live Timer Chip, tour, privacy at changelog sa 28 wika na may awtomatikong pagtukoy ng wika at 0–9 na petsa/numero."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Totoong RTL Layout at Proteksyon sa Kurso",
                        description = "Live na RTL sync para sa Arabic at Persian, salamin na gauge at chart ng Vault, Bidi telemetry isolation, at unibersal na Play icon."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Biometric App at Photo Vault Lock",
                        description = "Protektado ang Photo Vault at buong app gamit ang fingerprint, face unlock, o device PIN na may auto-lock sa background at FLAG_SECURE shield."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Malayang Bouncy Pill Settings na Walang Panlabas na Balangkas",
                        description = "Ginawang full-pill na may spring bounce at kulay ang Theme, Monet, Alerts, at Live Chip habang inalis ang panlabas na border para sa mas malinis na Settings."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Malinis na Bersyon at Kusang Pahintulot",
                        description = "Inalis ang Beta Test Alerts at paunang halimbawang halaman para magsimula nang blangko, at kusang humihingi ng notification permission kapag binuksan ang alerts."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Mga Pag-aayos, Komento at Tahimik na Sikreto",
                        description = "Inayos ang coroutine/SQLite teardown race at RTL chart tap, dinagdagan ang dokumentasyon ng code, at tahimik na nagtago ng ilang lihim sa ilalim ng sistema."
                    )
                ),
                architecturalSummary = "28-Wika KMP i18n • Totoong RTL & Bidi • BiometricPrompt & FLAG_SECURE • Barrier-Free M3 Pills • Malinis na Simula • Bersyon 2.0.0"
            ),
            LocalizedReleaseStrings(
                version = "v1.9.0",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "Pang-emerhensiyang Pag-edit ng Halaman, Bilis ng Engine at Katatagan",
                date = "Nobyembre 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Pang-emerhensiyang Pag-edit ng Halaman sa Tagasubaybay",
                        description = "Pinalitan ang pindutan ng Share sa Tagasubaybay ng siksik na dalawang-hakbang na kumpirmasyon ng Material 3 Expressive upang mabago ang Pangalan ng Halaman, Lahi, at bilang ng Araw kapag nagsimula muli nang hindi nabubura ang mga tala at larawan."
                    ),
                    LocalizedReleaseHighlight(
                        title = "SQLite WAL at Maramihang Pagbalik",
                        description = "Pinagana ang SQLite Write-Ahead Logging at memory temp store para sa Room, pinagsama-sama ang mga JSON/CSV/ZIP restore insert sa loob ng atomic transaction, at inilipat ang awtomatikong backup sa mga .tmp-staged na file."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Walang-Sayang na Photoperiod Ticker at Nakahiwalay na UI",
                        description = "Ginawang ayon sa pangangailangan ang 1-segundong timer ticker upang walang coroutine ang gumising kapag walang aktibo, nilinis ang kalkulasyon ng photoperiod sa memorya, inayos ang sync ng background service, at ibinukod ang LivePhotoperiodSection."
                    ),
                    LocalizedReleaseHighlight(
                        title = "I/O sa Labas ng Main Thread at Pinaliit na Larawan sa Baul",
                        description = "Inilipat ang pag-import ng larawan, pagsuri ng file, debounced backup, at mga stream ng pag-export/import sa background dispatcher habang nililimitahan ang laki ng pag-decode ng thumbnail sa Baul."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Mga Naka-cache na Formatter, Limitadong Heatmap at Chart Buffer",
                        description = "Nagdagdag ng ThreadLocal na formatter ng petsa/kalendaryo (naka-cache na NSDateFormatter sa iOS), heatmap calculation na may limitasyon at susi bawat cell, at muling ginamit na Canvas Path/PathEffect buffer."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Mga Pag-aayos ng Crash at Tahimik na Pagpapakinis",
                        description = "Inayos ang crash na Settings FlowRow NoSuchMethodError, pinaganda ang layout, at tahimik na nagtago ng isang maliit na lihim na biswal na nakakaalam sa estado ng OS para sa mga mapagmasid."
                    )
                ),
                architecturalSummary = "Pang-emerhensiyang Edit sa Tagasubaybay • SQLite WAL at Batch Room TX • Demand-Gated Ticker • Downsampled Coil Decode • Naka-cache na Formatter at Canvas Buffer • Bersyon 1.9.0"
            ),
            LocalizedReleaseStrings(
                version = "v1.8.0",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "Arkitekturang Teknikal na Lohika, Sertipikasyon sa Security Audit, Open-Source Licensing at Pagpapakinis ng Engine",
                date = "Oktubre 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Kotlin Multiplatform (KMP) at Compose Multiplatform Core",
                        description = "Inilipat ang Room SQLite database (na may BundledSQLiteDriver), mga domain model, photoperiod engine, heatmap calculator, theme token, at mga nakabahaging CMP UI component sa :shared para sa Android, Desktop JVM, at iOS."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Muling Idinisenyong Gabay sa Tampok at Walang-Bunggoang Pagkakaayos",
                        description = "Muling isinulat ang Gabay sa mga Tampok gamit ang malilinaw na bullet card at maayos na Simpleng Gabay / Teknikal na Detalye, tinanggal ang mga halatang pahiwatig sa pag-tap, at nagdagdag ng flexible na lapad sa Settings at Baul."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Komprehensibong Teknikal na Lohika at Inline na Komento sa Arkitektura",
                        description = "Nagdagdag ng detalyadong KDoc at tala sa matematika sa lahat ng Room DAO, AppDatabase, LightCycleEngine, at PlantViewModel na nagpapaliwanag ng 24o circular modulo timer, epoch drift compensation, cascade foreign key, at O(1) dry-back query."
                    ),
                    LocalizedReleaseHighlight(
                        title = "100% Offline Air-Gapped Security Verification at MIT License",
                        description = "Nagsagawa ng mahigpit na audit sa seguridad at manifest na nagpapatunay na walang pahintulot sa network, walang telemetry o tagas ng lihim, mahigpit na lokal na SQLite/photo sandbox, at opisyal na lisensyang MIT open-source."
                    ),
                    LocalizedReleaseHighlight(
                        title = "High-Contrast Dark Mode at Garantiya ng Monet Dynamic Contrast",
                        description = "Maliliwanag at solidong lalagyan na may matingkad na madilim na teksto (#261900 / #00210B) sa mga banner ng Baul at yugto ng paglaki, kasama ang 100% liwanag sa mga hindi napiling tab ng nabigasyon."
                    )
                ),
                architecturalSummary = "Kotlin Multiplatform (:shared Android/Desktop/iOS) • Room KMP at BundledSQLiteDriver • Muling Idinisenyong Bullet Tour • Inline Teknikal na Dokumentasyon • Monet AAA Contrast Tokens • Bersyon 1.8.0"
            ),
            LocalizedReleaseStrings(
                version = "v1.7",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "Interactive na Onboarding Tour, Natitiklop na Export/Import Hub, Ergonomiya ng Barayti at High-Contrast System",
                date = "Oktubre 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Buong-Kalidad na Baul ng Larawan at ZIP Backup Bundle",
                        description = "I-export at ibalik ang buong database ng pagtatanim kasama ang mga hindi naka-compress at buong-resolusyon na larawan sa nabibitbit na .zip archive, na pinapanatili ang tunay na kalidad kapag lumipat ng device."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Pangkalahatang CSV Auto-Detection at Matatag na Pag-ingest",
                        description = "Awtomatikong nakikilala ang mga nakahiwalay na talahanayan ng CSV nang walang tag ng seksyon, inaayos ang camelCase, snake_case, at karaniwang header, at tinitiyak na walang datos ang mawawala."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Interactive na Onboarding Carousel sa Unang Bukas",
                        description = "May gabay na hakbang-hakbang na tour na nagpapaliwanag ng ilaw ng photoperiod, M3 care ledger, baul ng larawan, at portable backup sa simple at teknikal na paraan. Maaaring ulitin anumang oras sa Mga Setting."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Malinis na Panimulang Hardin na may Mabilisang Simula",
                        description = "Tinanggal ang awtomatikong starter na halaman sa unang bukas upang magbigay ng malinis at maayos na hardin na may nakasentrong aksyon na 'Idagdag ang Unang Halaman'."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Natitiklop na Export/Import Hub sa Mga Setting",
                        description = "Pinagsama ang manwal na pag-export, buong ZIP backup, at pagbalik ng datos sa ilalim ng iisang animated at natitiklop na kard na 'I-export/I-import'."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Mga Pagpapakinis sa UI ng Bagong Profile ng Barayti",
                        description = "Nakaayos sa alpabeto na mga botanikal na icon, listahan ng substrate na M3 Expressive na may mga agwat, siksik na pill ng yugto ng paglaki, at pulang pill na pindutan ng Kanselahin."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Pagpapabuti ng Pagiging Nababasa sa Dark Mode at Monet",
                        description = "Itinaas ang contrast ng teksto sa Floating Bottom Menu Bar, mga kard sa Baul, at dialog ng Pagpalit ng Yugto upang mawala ang problema ng madilim na teksto sa madilim na likuran."
                    )
                ),
                architecturalSummary = "Nakahiwalay na ZIP Photo Bundling • Multi-Table CSV Auto-Detection • Interactive Feature Carousel • Malinis na Zero-State Hardin • Natitiklop na Export/Import Hub • M3 Segmented Substrate List • Pulang Pill na Cancel • High-Contrast Dark/Monet"
            ),
            LocalizedReleaseStrings(
                version = "v1.6.1",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "Buong JSON at Multi-Table CSV na Engine sa Pag-import ng Talaan",
                date = "Oktubre 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Magkatambal na Manwal na Pag-import sa Mga Setting",
                        description = "Nagdagdag ng maayos na hilera ng 'Manwal na Pag-import / Pagbalik' sa ilalim ng pag-export na may bilugang pindutan para sa 'Mag-import ng JSON' (tertiaryContainer) at 'Mag-import ng CSV' (outlined)."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Pangkalahatang Multi-Table CSV Auto-Detection",
                        description = "Nagpatupad ng CSV parsing na awtomatikong kumikilala ng # TABLE: PLANTS, CARE_LOGS, PHOTOS, at REMINDER_SETTINGS, habang sinusuportahan din ang iisang talahanayan ng CSV."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Suporta sa Maraming Schema Key at Nakabalot na Bagay",
                        description = "Malinaw na binabasa ang mga backup ng JSON na gumagamit ng careLogs/logs, photos/photoEntries, at reminderSettings/reminders pati na ang mga nakabalot na istruktura."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Awtomatikong Pag-uugnay sa Pangunahing Barayti para sa mga Foreign Key",
                        description = "Pinapanatili ang 100% ng mga tala at milestone sa pamamagitan ng awtomatikong pag-uugnay ng lumang ID ng halaman sa unang naibalik na barayti upang maiwasan ang error ng SQLite."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Matatag na Botanikal na Placeholder ng Larawan",
                        description = "Ang mga milestone na kulang ng lokal na file ng larawan ay nagpapakita na ngayon ng magandang botanikal na kard na nagpapanatili ng bilang ng araw, yugto, taas, at mga obserbasyon."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Ligtas na Preview at Kumpirmasyon Bago Mag-import",
                        description = "Sinusuri at ipinapakita ang eksaktong bilang ng mga barayti, tala, larawan, at paalala bago palitan ang database upang maiwasan ang aksidenteng pagkawala ng datos."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Agarang Pagpapalawak ng Kronolohikal na Timeline",
                        description = "Awtomatikong binubuksan ang buong kasaysayan sa talaan ng pangangalaga pagkatapos mag-import upang makita agad ang lahat ng naibalik na pangyayari."
                    )
                ),
                architecturalSummary = "Buong JSON at Multi-Table CSV Import • SAF Document Picker • Multi-Schema Key Ingestion • Awtomatikong Pag-remap ng Cultivar ID • Botanikal na Photo Placeholders • Malinis na Pagpalit ng Database"
            ),
            LocalizedReleaseStrings(
                version = "v1.6",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "Mga Magkakadugtong na Grupo ng M3 Expressive, Serbisyong Ticker sa Background at Bilugang Estetika",
                date = "Oktubre 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Material 3 Expressive Outlined Connected Button Groups",
                        description = "Muling idinisenyo ang mga magkakadugtong na pindutan alinsunod sa opisyal na gabay ng M3 Expressive na may balangkas, panloob na hati, pagpisil kapag pinindot, at animated na pagbabago ng hugis."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Tuloy-tuloy na Serbisyo sa Background para sa Live Status Chip",
                        description = "Ipinatupad ang LightCycleTickerService upang tuloy-tuloy na i-update ang Android 16 live countdown sa status bar at lock screen nang hindi humihinto kahit isara ang app."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Pinag-isang Connected Button Groups sa Mga Setting",
                        description = "Ginawang connected button group ang 2-Araw na Alerto at Live Timer Status Chip upang tumugma sa Theme Mode at Mga Dynamic na Kulay ng Monet."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Pinaikling Dialog ng Pagpalit ng Yugto ng Paglaki",
                        description = "Inayos ang dialog ng Pagpalit ng Yugto sa siksik na isang-linyang pill na may katabing badge ng oras ng photoperiod (CircleShape) upang alisin ang sobrang puwang."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Pinadaling Mga Opsyon sa Pangangalaga",
                        description = "Pinaganda ang mga mabilisang aksyon ng pangangalaga na may mas siksik na padding at bilugang hugis-pill (24dp at 26dp) para sa komportableng paggamit."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Ganap na Bilugang mga Dialog at Talaan",
                        description = "In-upgrade ang mga nakatalang pangangalaga ngayon, input sa Baul ng Larawan (20dp), pagkakaayos ng obserbasyon, at lahat ng pindutan ng pag-save at pagkansela sa CircleShape."
                    )
                ),
                architecturalSummary = "M3 Expressive Outlined Connected Groups • LightCycleTickerService Background Sync • Bilugang mga Dialog at Pill Button • Siksik na Tagapili ng Yugto • Zero-Lag System Clock Resume"
            ),
            LocalizedReleaseStrings(
                version = "v1.5",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "Mga Connected Group ng M3 Expressive, Alon ng Notification ProgressStyle sa Android 16 at mga Alarma sa Background",
                date = "Oktubre 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Maalong Notification ProgressStyle sa Android 16",
                        description = "Isinama ang opisyal na Android 16 (API 36) Notification.ProgressStyle na may mga bahagi ng yugto at dynamic na tracker icon para sa mga abiso ng photoperiod, at karaniwang fallback para sa mas lumang Android."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Material 3 Expressive Connected Button Groups",
                        description = "In-upgrade ang Theme Mode (Madilim / Maliwanag / System) at Mga Dynamic na Kulay ng Monet sa mga magkakadugtong na pindutang nagbabago ang hugis kapag pinindot at pinili."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Ganap na Bilugang Estetika sa Tagasubaybay at mga Kontrol",
                        description = "Pinaganda ang Mabilisang Pangangalaga, mga kontrol ng Photoperiod timer (Simulan, I-pause, I-reset, Ipagpatuloy), at mga view chip ng Matrix ng Aktibidad gamit ang hugis-pill."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Live Status Chip na may Icon ng Araw at Buwan + Live Countdown",
                        description = "Pinahusay ang Live Updates Status Chip upang magpakita ng icon ng Material Symbols Light Mode (Araw) kapag Bukas ang Ilaw at Nightlight (Buwan) kapag Patay ang Ilaw."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Mga Paglipat ng Yugto at Sync ng AlarmManager sa Background",
                        description = "Ipinakilala ang LightCycleAlarmReceiver na may eksaktong alarma sa dulo ng yugto upang maiwasan ang negatibong oras (-00:01) at makatipid sa baterya gamit ang 1-minutong sync habang sarado ang app."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Pinaikling Isang-Linyang Abiso ng Alerto",
                        description = "Inayos ang mga 48o alerto sa pagdidilig at mantenimiento sa malinis na isang-linyang abiso na nagpapakita ng pangalan ng barayti at mahalagang aksyon."
                    )
                ),
                architecturalSummary = "Android 16 Notification.ProgressStyle • M3 Expressive Connected Button Groups • Bilugang mga Bahagi ng Tagasubaybay • Araw/Buwan Live Chip Countdown • Eksaktong Paglipat ng AlarmManager"
            ),
            LocalizedReleaseStrings(
                version = "v1.4",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "Abiso ng Live Update Status Chip, Buong Pag-export ng DB, Pag-pause sa Mantenimiento ng Ilaw at Tagapili ng Yugto",
                date = "Oktubre 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Abiso ng Live Update at Status Bar Chip",
                        description = "Ang Android 16 live update notification ay nagpapakita ng real-time na photoperiod status chip sa status bar at lock screen upang makita ang natitirang oras kahit hindi i-unlock ang telepono."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Pag-export ng Room Database sa JSON at CSV",
                        description = "I-export ang lahat ng lokal na datos—kabilang ang mga halaman, tala ng pangangalaga, larawan, at setting—sa JSON o multi-table CSV gamit ang Android Storage Access Framework."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Awtomatikong Pag-pause para sa Mantenimiento at Pagpatuloy ng Siklo ng Ilaw",
                        description = "Awtomatikong humihinto ang ilaw kapag natapos ang yugto ng dilim upang makapag-alaga ng halaman, at may abiso pati kumpirmasyon bago simulan ang susunod na yugto ng ilaw."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Mga Alerto sa Pagdidilig Tuwing 48 Oras",
                        description = "Binabantayan sa background ang lumipas na oras mula sa huling pagdidilig ng bawat barayti at nagpapadala ng paalala pagkatapos ng 48 oras. Maaaring i-on/off at subukan agad."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Timeline ng Pangangalaga Ngayong Araw sa Tagasubaybay",
                        description = "Bilang default ay mga aksyon ngayong araw ang ipinapakita upang manatiling malinis ang listahan habang buong naka-save ang nakaraan sa Matrix ng Aktibidad."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Dialog ng Yugto ng Paglaki at Pagtanggal ng Quick Chips",
                        description = "Tinanggal ang mga mabilisang chip sa kard ng halaman upang maiwasan ang hindi sinasadyang pagbabago ng yugto nang walang kumpirmasyon."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Hybrid na Tagapili ng Substrate sa Bagong Profile ng Barayti",
                        description = "May ExposedDropdownMenuBox para sa mga karaniwang midyum (Buhay na Lupa, Coco Coir/Perlite, Hydroponic DWC) at tekstong puwedeng i-edit para sa sariling timpla."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Adaptive Material 3 Time Picker para sa Pagbukas ng Ilaw",
                        description = "Pinalitan ang pag-type ng numero ng Material 3 TimePicker dialog na may 12-oras na AM/PM format at maayos na layout."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Interactive na Kurba ng Lumipas na Araw sa Baul",
                        description = "Napapalawak na kard ng analytics sa Baul na gumuguhit ng lumipas na mga araw mula sa unang larawan, na may pagsusuri ng bawat punto."
                    )
                ),
                architecturalSummary = "Android 16 Live Updates (POST_PROMOTED_NOTIFICATIONS at Status Chip) • SAF JSON/CSV Exporters • Lifecycle Light Pause Engine • 48h Care Alert Scheduler"
            ),
            LocalizedReleaseStrings(
                version = "v1.3",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "Pribadong Sandbox ng Kamera, 7-Araw na Kandado ng Milestone at Pagbabago ng M3 Expressive",
                date = "Oktubre 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Pribadong Imbakan ng Sandbox ng Kamera",
                        description = "Ang direktang kuha ng kamera ay mahigpit na sine-save sa pribadong panloob na imbakan ng app, kaya hindi kailanman nakakagulo o naliligaw sa pampublikong gallery o Google Photos."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Awtomatikong Pag-save ng Larawan sa Room",
                        description = "Ang mga larawang kuha sa kamera o Photo Picker ay awtomatikong inililista sa Room database na may petsa, ID ng barayti, yugto, bilang ng araw, at taas ng halaman."
                    ),
                    LocalizedReleaseHighlight(
                        title = "7-Araw na Kandado ng Milestone at Paghahambing",
                        description = "Ipinapakita ng Baul ang pang-araw-araw na kuha sa unang 7 araw, pagkatapos ay ikinakandado ang mga araw sa pagitan upang magpokus sa lingguhang paghahambing (Araw 1, 7, 14, 21...)."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Muling Pagdisenyo ng Mga Setting at Baul sa M3 Expressive",
                        description = "Inayos ang Hitsura, Mga Lokal na Alerto, at Offline na Imbakan gamit ang tonal badges at mga live sandbox indicator. Pinalitan ng pangalan patungong Mga Dynamic na Kulay ng Monet."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Pag-iingat ng Datos ng Halaman sa mga Update",
                        description = "Nananatili sa lokal na talahanayan ng Room ang mga barayti ng user sa pagitan ng mga update ng app nang hindi bumabalik sa halimbawang datos."
                    ),
                    LocalizedReleaseHighlight(
                        title = "M3 Expressive Speed Dial Camera FAB",
                        description = "Pinagsama ang dalawang FAB ng Baul sa iisang siksik na Camera FAB na nagbabago ang hugis at kulay kapag pinindot upang ipakita ang Maglakip ng Larawan at Kumuha ng Pang-araw-araw na Larawan."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Accordion ng Privacy Highlights at Modal ng Pahayag",
                        description = "May napapalawak na seksyon ng mga highlight para sa Privacy at Pilosopiya sa Mga Setting kasama ang buong dialog ng pahayag ng Solo Vibecoder."
                    )
                ),
                architecturalSummary = "Hardware-Sandboxed Pribadong Imbakan ng Larawan • 7-Araw na Milestone Lock Engine • 100% Offline SQLite Room • Disenyo ng M3 Expressive"
            ),
            LocalizedReleaseStrings(
                version = "v1.2",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "Opisyal na Icon ng Cannabis, Malambot na Nabigasyon at Pagpapakinis ng Form",
                date = "Oktubre 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Opisyal na Icon ng Cannabis mula sa Google Fonts",
                        description = "Katutubong Material Symbols Outlined vector icon na sinuri para sa Android 13+ Minimal at Themed Icons."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Malambot at Tumatalbog na Bottom Menu Bar",
                        description = "Mabilis na spring bounce physics na may banayad na scale pulse at maayos na pagdulas ng indicator sa 4 na tab."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Nakaangat na mga Floating Action Button",
                        description = "Ang Add Plant FAB at Attach Photo FAB ay lumulutang nang 96.dp sa itaas ng navigation bar nang walang banggaan."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Pagpapakinis ng Form ng Bagong Barayti",
                        description = "2x2 grid ng yugto ng paglaki upang hindi maipit ang teksto, A.M./P.M. toggle para sa oras ng ilaw, at ganap na bilugang mga pindutan."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Nakapaloob na Changelog sa Mga Setting",
                        description = "Inilipat ang mga tala ng paglabas sa loob ng Mga Setting na may napapalawak na preview at buong popup ng kasaysayan."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Engine ng Abiso at Pag-save ng Tema",
                        description = "Nakalaang vector notification icon, high priority channel, at matatag na SharedPreferences para sa Monet at Dark/Light theme."
                    )
                ),
                architecturalSummary = "100% Offline SQLite Room Database • Disenyo ng Material 3 Expressive • Walang Panlabas na Dependency"
            ),
            LocalizedReleaseStrings(
                version = "v1.0",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "Paglunsad sa Produksyon at Expressive UI",
                date = "Oktubre 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Interactive na Baul ng Larawan ng Pag-unlad",
                        description = "Kumuha o maglakip ng mga larawan ng halaman na may proteksyon at buksan ang 7-araw na paghahambing bago at pagkatapos."
                    ),
                    LocalizedReleaseHighlight(
                        title = "HUD ng Siklo ng Ilaw Base sa Orasan ng System",
                        description = "Real-time na countdown gauge para sa 18/6, 12/12, at 20/4 na photoperiod na may madaling Start, Pause, at Reset."
                    ),
                    LocalizedReleaseHighlight(
                        title = "GitHub Care Heatmap Matrix",
                        description = "Biswal na 16-linggo, buwanan, at taunang grid na nagtatala ng araw-araw na pagdidilig, pag-spray, at pagpapakain."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Offline na Tagapag-export ng Ulat na Teksto",
                        description = "Gumawa at magbahagi ng malinis na talaan ng pagtatanim (.txt) nang walang anumang cloud account o tracker."
                    )
                ),
                architecturalSummary = "100% Nasa Device na Room Database • Walang Cloud Dependency • Disenyo ng Material 3 Expressive"
            ),
            LocalizedReleaseStrings(
                version = "v0.9",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "Photoperiod Engine at Mga Matalinong Alerto",
                date = "Oktubre 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Mga Preset ng Siklo ng Cannabis",
                        description = "Mga paunang nakatakdang gawain para sa Punla, Paglaki (18/6), Pamumulaklak (12/12), at Autoflower (20/4)."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Mga Eksaktong Lokal na Alarma",
                        description = "Mga abiso sa mismong device para sa iskedyul ng pagdidilig at paglipat ng photoperiod kahit walang internet."
                    )
                ),
                architecturalSummary = "Naka-sync sa orasan ng system ng Android para sa matatag na pagsubaybay sa background."
            ),
            LocalizedReleaseStrings(
                version = "v0.8",
                badgeKind = ReleaseBadgeKind.FOUNDATION,
                releaseTitle = "Pangunahing Pundasyon at Temang Monet",
                date = "Oktubre 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Lumulutang na Bottom Menu Scaffold",
                        description = "Nakaangat na navigation bar na pinapanatiling malinis ang screen at madaling abutin ng isang kamay."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Dynamic na Kulay at Dark Mode",
                        description = "Buong suporta para sa Dark Mode, Light Mode, at pagkuha ng dynamic na kulay mula sa wallpaper ng Android 12+."
                    )
                ),
                architecturalSummary = "Ganap na walang gradient • Mataas na contrast na patag na ibabaw • Malinis na tipograpiya ng Material 3."
            )
        )
    )
}
