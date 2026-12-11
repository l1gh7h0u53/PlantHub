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
 * Icelandic release history bundle lazily loaded when opening the changelog screen.
 *
 * Yes, even the historical release notes are translated across 28 languages because
 * half-measures stopped being an option three milestones ago.
 */
val IcelandicChangelog: ChangelogStrings by lazy {
    ChangelogStrings(
        screenTitle = "Útgáfupunktar",
        screenSubtitle = "Nýjungar og endurbætur í PlantHub",
        dialogTitle = "Breytingaskrá",
        dialogSubtitle = "Útgáfusaga & breytingar á innviðum",
        closeButton = "Loka Skrá",
        architectureHeader = "Innviðir",
        statusCurrent = "NÚVERANDI",
        statusStable = "STÖÐUG",
        statusFoundation = "GRUNNUR",
        releases = listOf(
            LocalizedReleaseStrings(
                version = "v2.0.1",
                badgeKind = ReleaseBadgeKind.CURRENT,
                releaseTitle = "Sjálfvirkur spjaldtölvu- og samanbrjótanlegur hamur, hjörvarnir rímar og fjöldálka útlit",
                date = "Desember 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Sjálfvirk skjástærðar- og brotavél án rofa",
                        description = "Bætt við sameiginlegri AdaptiveWindowSpec-vél ásamt Jetpack WindowManager WindowInfoTracker svo Compact-, Medium- (>= 600dp), Expanded- (>= 840dp), Book- og Tabletop-útlit virkjast sjálfkrafa án handvirkra stillinga."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Plöntufloti og lifandi ljósmælir hlið við hlið",
                        description = "Paraði plöntuflotann hlið við hlið við lifandi ljósmælinn á Expanded-spjaldtölvum og Book-samanbrjótanlegum tækjum, faldi tvöfalda valhnappa í tvískjáham, bætti við 2-dálka Medium-röðum og skipti mælinum hreint yfir Tabletop-brot."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Fjöldálka myndahvelfing, stillingar og tungumálanetskjár",
                        description = "Uppfærði myndahvelfinguna í sveigjanlegt 2- og 3-dálka net með hlið-við-hlið Expanded-greiningu, raðaði stillingum í tvo jafna dálka og víkkaði tungumálaveljarann og Lightbox-mörk."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Hjörvarin leiðsögn, RTL-speglun og pilluflæði",
                        description = "Breikkaði fljótandi botnstikuna með flipaskiptingu yfir lóðrétt brot, sneri raunverulegum Book Upphaf/Endi-svæðum sjálfkrafa við í RTL, bætti við FlowRow-varaleið fyrir þrönga pilluhópa og hélt kynningu og líffræðilegri læsingu frá brotinu."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Aðlögunarlagfæringar og prófunarpakki",
                        description = "Lagaði eiginleikamisræmi í AdaptiveWindowSpec-stellingu, lambda-afmörkun í stillingum og flipabil við Book-hjör, stutt af nýjum Robolectric- og einingaprófum í AdaptiveLayoutSpecTest."
                    )
                ),
                architecturalSummary = "KMP AdaptiveWindowSpec • WindowInfoTracker Book & Tabletop • Hlið-við-hlið Floti + Mælir • Fjöldálka Hvelfing & Stillingar • RTL-hjörspeglun • Útgáfa 2.0.1"
            ),
            LocalizedReleaseStrings(
                version = "v2.0.0",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "28 tungumála staðfærsla, raunverulegt RTL, líffræðileg læsing og hreinir hnappar",
                date = "Desember 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Full staðfærsla á 28 tungumálum",
                        description = "Allir skjáir, tilkynningar, lifandi kubbur, kynning, persónuvernd og útgáfusaga á 28 tungumálum með sjálfvirkri tungumálagreiningu og 0–9 sniði."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Raunverulegt RTL og vernd tengdrar skriftar",
                        description = "Lifandi RTL-samstilling fyrir arabísku og persnesku, speglaðir ljósmælar og línurit, Bidi-einangrun og samræmt spilunartákn."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Líffræðileg læsing fyrir app og myndahvelfingu",
                        description = "Verndar myndahvelfingu og allt appið með fingrafari, andliti eða PIN með sjálfvirkri bakgrunnslæsingu og FLAG_SECURE skjávarnarlagi."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Fjöðrandi pilluvalmyndir án ytri ramma",
                        description = "Þema-, Monet-, viðvörunar- og kubbavalmyndir hoppa mjúklega í fullum pillum án ytri ramma fyrir hreinna útlit í stillingum."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Stöðugleikahreinsun og sjálfvirkar heimildir",
                        description = "Beta-prófunarviðvaranir og byrjunarplöntur fjarlægðar fyrir hreina byrjun og tilkynningarheimild beðin sjálfkrafa við virkjun."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Villuleiðréttingar, skjölun og hljóðlát leyndarmál",
                        description = "Lagaðar lokunarrásir gagnagrunns og snertihnit í RTL-gröfum, kóðaskýringar auknar og nokkrum ókynntum leyndarmálum laumað undir yfirborðið."
                    )
                ),
                architecturalSummary = "28 tungumála KMP i18n • Raunverulegt RTL & Bidi • BiometricPrompt & FLAG_SECURE • Rammalausar M3-pillur • Hreint upphaf • Útgáfa 2.0.0"
            ),
            LocalizedReleaseStrings(
                version = "v1.9.0",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "Neyðarbreyting Plöntu, Full Afköst & Stöðugleiki",
                date = "Nóvember 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Neyðarbreyting í Mæli",
                        description = "Deila-hnappnum skipt út fyrir tveggja þrepa Material 3 Expressive staðfestingu til að leiðrétta Plöntuheiti, Afbrigði og Dagateljara án þess að eyða skrám eða myndum."
                    ),
                    LocalizedReleaseHighlight(
                        title = "SQLite WAL & Hópendurheimt",
                        description = "Write-Ahead Logging og minnisgeymsla virkjuð fyrir Room, atómískar JSON/CSV/ZIP færslur og .tmp-tryggð sjálfvirk afrit."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Eftirspurnarstýrður Tikkari & Einangrað Viðmót",
                        description = "1 sekúndu tikkarinn vekur engar korútínur í aðgerðalausum görðum og LivePhotoperiodSection einangrar endurteikningar."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Bakgrunns-I/O & Skalaðar Geymslumyndir",
                        description = "Myndainnflutningur, skráaathuganir og útflutningsstraumar færðir í bakgrunnsþræði með sköluðum smámyndum."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Skyndiminni Sniða & Canvas-Biðminni",
                        description = "ThreadLocal dagsetningarsnið (NSDateFormatter í iOS), gluggatakmörkuð hitakort og endurnýtt Canvas-biðminni."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Hrunlagfæringar & Hljóðlát Fágun",
                        description = "Lagað FlowRow NoSuchMethodError hrun í Stillingum, útlit fágað og hljóðlátlega falið lítið ókynnt kerfislæst sjónrænt leyndarmál undir vélarhlífinni."
                    )
                ),
                architecturalSummary = "Neyðarbreyting • SQLite WAL & Batch-TX • Eftirspurnartikkari • Sköluð Coil • Skyndiminni Sniða • v1.9.0"
            ),
            LocalizedReleaseStrings(
                version = "v1.8.0",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "KMP-Arkitektúr, Öryggisúttekt, MIT-Leyfi & Fágun",
                date = "Október 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Kotlin Multiplatform (KMP) & Compose Multiplatform Kjarni",
                        description = "Room SQLite (BundledSQLiteDriver), líkön og sameiginlegt viðmót flutt í :shared fyrir Android, Desktop og iOS."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Endurhönnuð Kynning & Hrein Röðun",
                        description = "Leiðsögn endurskrifuð með skýrum punktakortum og aðskildum hlutum fyrir Einfalda Leiðsögn / Tæknilegar Upplýsingar."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Tæknileg Skjölun í Kóða",
                        description = "Ítarlegar KDoc athugasemdir um 24 klst modulo tímastilla, epokuhliðrun og 48 klst fyrirspurnir."
                    ),
                    LocalizedReleaseHighlight(
                        title = "100% Ótengd Úttekt & MIT-Leyfi",
                        description = "Öryggisúttekt staðfestir engar netheimildir, enga fjarmælingu og opinbert MIT-leyfi."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Há Birtuskil í Dökkum Ham & Monet",
                        description = "Skýr ílát með dökkum texta (#261900 / #00210B) í Myndageymslu og vaxtarstigum."
                    )
                ),
                architecturalSummary = "Kotlin Multiplatform • Room KMP • Endurhönnuð Kynning • Tæknilegt KDoc • AAA Monet Birtuskil • v1.8.0"
            ),
            LocalizedReleaseStrings(
                version = "v1.7",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "Gagnvirk Kynning, Samfellanleg Útflutningsmiðstöð & Birtuskil",
                date = "Október 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Fullkomið ZIP-Afrit með HD-Myndum",
                        description = "Flyttu út og endurheimtu allan grunninn með óþjöppuðum myndum."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Alhliða CSV-Greining",
                        description = "Þekkir sjálfstæðar CSV-töflur og tengir þær sjálfkrafa."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Gagnvirk Upphafshringekja",
                        description = "Endurspilanleg hvenær sem er úr Stillingum."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Hreinn Garður við Fyrstu Opnun",
                        description = "Engar forhlaðnar sýniplöntur við ræsingu."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Samfellanleg Útflutnings/Innflutningsmiðstöð",
                        description = "Allur afritunar- og endurheimtarbúnaður í einu korti."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Fágað Plöntuform",
                        description = "Stafrófsröðuð tákn, skipt jarðvegsval og rauður Hætta við hnappur."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Bætt Dökk & Monet-Lesanleiki",
                        description = "Meiri birtuskil í flakkstiku, Geymslu og stigaglugga."
                    )
                ),
                architecturalSummary = "ZIP með HD-Myndum • Auto-CSV • Kynningarhringekja • Samfellanleg Miðstöð • Há Birtuskil"
            ),
            LocalizedReleaseStrings(
                version = "v1.6.1",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "JSON- & Fjöltaflu CSV-Innflutningsvél",
                date = "Október 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Handvirk Innflutningsröð í Stillingum",
                        description = "Hnappar fyrir JSON og CSV innflutning."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Fjöltaflu CSV-Þáttari",
                        description = "Les # TABLE hluta og stakar CSV-skrár."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Sveigjanleg JSON-Skemu",
                        description = "Styður mismunandi lyklanöfn og innfellda hluti."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Sjálfvirk Lyklatenging",
                        description = "Varðveitir 100% skráa og mynda við endurheimt."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Sterkir Myndastaðgenglar",
                        description = "Sýnir full plöntukort þó myndaskrá vanti."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Örugg Forskoðun fyrir Endurheimt",
                        description = "Sýnir nákvæman fjölda færslna áður en grunni er skipt út."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Tafarlaus Full Saga",
                        description = "Skiptir sjálfkrafa í alla sögu eftir innflutning."
                    )
                ),
                architecturalSummary = "JSON & CSV Innflutningur • SAF Veljari • ID-Tenging • Forskoðun"
            ),
            LocalizedReleaseStrings(
                version = "v1.6",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "M3 Expressive Hnappahópar & Bakgrunnstikkari",
                date = "Október 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Tengdir M3 Expressive Hnappahópar",
                        description = "Útlínur með skiptingu og kvikri formbreytingu."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Stöðug Live-Búta Þjónusta",
                        description = "LightCycleTickerService heldur Android 16 niðurtalningu uppfærðri."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Samræmdir Stillingahópar",
                        description = "Viðvaranir og bútur sameinaðir í hnappahópa."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Þéttur Stiga-Veljari",
                        description = "Hrein pillubönd með ljóstímamerkjum."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Rúnaðir Umhirðureitir",
                        description = "Þægilegar 24dp/26dp flýtiaðgerðir."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Alrúnaðir Gluggar & Hnappar",
                        description = "Samræmd CircleShape hönnun."
                    )
                ),
                architecturalSummary = "M3 Hnappahópar • LightCycleTickerService • Rúnaðir Gluggar"
            ),
            LocalizedReleaseStrings(
                version = "v1.5",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "Android 16 ProgressStyle & Nákvæmar Viðvaranir",
                date = "Október 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Bylgjukenndur Android 16 ProgressStyle",
                        description = "Notification.ProgressStyle (API 36) með skeiðshlutum."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Material 3 Hnappahópar",
                        description = "Þema og Monet með kvikri hreyfieðlisfræði."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Rúnaðar Mælistillingar",
                        description = "Pillulaga tímastillar og töflumerki."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Sól & Tungl Live Bútur",
                        description = "Skýr tákn fyrir kveikt/slökkt með niðurtalningu."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Nákvæm AlarmManager Skipti",
                        description = "Tafarlaust skeiðaskipti án mínustalna."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Einlínu Tilkynningar",
                        description = "Skýrar 48 klst vökvunar- og viðhaldstilkynningar."
                    )
                ),
                architecturalSummary = "Android 16 ProgressStyle • AlarmManager • Sól/Tungl Bútur"
            ),
            LocalizedReleaseStrings(
                version = "v1.4",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "Live Bútur, DB-Útflutningur, Viðhaldshlé & Stigaveljari",
                date = "Október 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Live Update Tilkynning & Bútur",
                        description = "Rauntíma niðurtalning í stöðustiku og á læsiskjá."
                    ),
                    LocalizedReleaseHighlight(
                        title = "JSON & CSV Útflutningur",
                        description = "Fullt staðbundið afrit í gegnum Android SAF."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Sjálfvirkt Viðhaldshlé",
                        description = "Stöðvast eftir myrkraskeið fyrir plöntuumhirðu."
                    ),
                    LocalizedReleaseHighlight(
                        title = "48 klst Vökvunaráminningar",
                        description = "Staðbundin vöktun frá síðustu vökvun."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Dagbundin Tímalína",
                        description = "Einblínir á daginn í dag með valkosti fyrir alla sögu."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Öruggur Vaxtarstigagluggi",
                        description = "Kemur í veg fyrir óvart breytingar á kortum."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Blendings Jarðvegsveljari",
                        description = "Staðlaðar blöndur og frjáls innsláttur."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Material 3 Tímaveljari",
                        description = "Nútímalegur TimePicker fyrir ljósatíma."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Gagnvirk Vaxtarkúrfa",
                        description = "Graf liðinna daga í Geymslunni."
                    )
                ),
                architecturalSummary = "Android 16 Live Updates • SAF Útflutningur • Viðhaldshlé • 48 klst Viðvaranir"
            ),
            LocalizedReleaseStrings(
                version = "v1.3",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "Einkamyndavél, 7 Daga Lás & M3 Expressive",
                date = "Október 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Einkageymsla Myndavélar",
                        description = "Myndir geymast eingöngu í einkasvæði appsins."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Sjálfvirk Room Skráning",
                        description = "Tengir myndir við dagsetningu, afbrigði, stig og hæð."
                    ),
                    LocalizedReleaseHighlight(
                        title = "7 Daga Áfangalás",
                        description = "Vikulegur samanburður eftir fyrstu viku."
                    ),
                    LocalizedReleaseHighlight(
                        title = "M3 Expressive Endurhönnun",
                        description = "Uppfærðar Stillingar og Geymsla."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Gagnavarðveisla við Uppfærslur",
                        description = "Þínar eigin plöntur haldast alltaf."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Útvíkkanlegur Myndavéla-FAB",
                        description = "Einn hnappur fyrir bæði myndavél og viðhengi."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Persónuverndarharmónikka",
                        description = "Útvíkkanlegt yfirlit í Stillingum."
                    )
                ),
                architecturalSummary = "Einkasandkassi • 7 Daga Lás • Room Ótengt • M3 Expressive"
            ),
            LocalizedReleaseStrings(
                version = "v1.2",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "Grasatákn, Fjaðrandi Flakk & Form",
                date = "Október 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Material Symbols Kannabistákn",
                        description = "Tilbúið fyrir þematákn Android 13+."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Fjaðrandi Botnstika",
                        description = "Mjúkar hreyfingar milli 4 flipa."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Upphækkaðir FAB-Hnappar",
                        description = "Engir árekstrar við flakkstikuna."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Fágað Plöntuform",
                        description = "2x2 vaxtarnet og rúnir hnappar."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Innbyggð Breytingaskrá",
                        description = "Aðgengileg beint úr Stillingum."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Tilkynningavél & Þemaminni",
                        description = "Man dökkan ham og Monet-liti."
                    )
                ),
                architecturalSummary = "Room SQLite • Material 3 Expressive • Engar Ytri Hæðir"
            ),
            LocalizedReleaseStrings(
                version = "v1.0",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "Framleiðsluútgáfa & Expressive Viðmót",
                date = "Október 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Gagnvirk Myndageymsla",
                        description = "7 daga fyrir/eftir samanburður."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Kerfisklukku Ljósa-HUD",
                        description = "Rauntíma teljarar fyrir 18/6, 12/12 og 20/4."
                    ),
                    LocalizedReleaseHighlight(
                        title = "GitHub Virknitafla",
                        description = "Sjónræn umhirðunet."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Ótengd Textaskýrsla",
                        description = "Deildu skrá sem .txt án skýs."
                    )
                ),
                architecturalSummary = "100% Staðbundið • Ekkert Ský • Material 3 Expressive"
            ),
            LocalizedReleaseStrings(
                version = "v0.9",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "Ljósatímavél & Viðvaranir",
                date = "Október 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Ferlasnið",
                        description = "Tilbúið fyrir Græðling, Vöxt, Blóm og Sjálfv."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Nákvæmar Staðbundnar Viðvaranir",
                        description = "Ótengdar áminningar um vatn og ljós."
                    )
                ),
                architecturalSummary = "Samstillt við kerfisklukku Android."
            ),
            LocalizedReleaseStrings(
                version = "v0.8",
                badgeKind = ReleaseBadgeKind.FOUNDATION,
                releaseTitle = "Grunnur & Monet-Þema",
                date = "Október 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Fljótandi Botnstika",
                        description = "Þægileg notkun með einni hendi."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Kvikir Litir & Dökkur Hamur",
                        description = "Fullur stuðningur við Android 12+."
                    )
                ),
                architecturalSummary = "Birtumiklir fletir • Hrein Material 3 leturgerð."
            )
        )
    )
}
