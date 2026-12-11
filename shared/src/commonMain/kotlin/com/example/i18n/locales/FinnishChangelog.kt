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
 * Finnish release history bundle lazily loaded when opening the changelog screen.
 *
 * Yes, even the historical release notes are translated across 28 languages because
 * half-measures stopped being an option three milestones ago.
 */
val FinnishChangelog: ChangelogStrings by lazy {
    ChangelogStrings(
        screenTitle = "Julkaisutiedot",
        screenSubtitle = "Uutta ja parannettua PlantHubissa",
        dialogTitle = "Muutosloki",
        dialogSubtitle = "Versiohistoria & arkkitehtuuripäivitykset",
        closeButton = "Sulje Loki",
        architectureHeader = "Arkkitehtuuri",
        statusCurrent = "NYKYINEN",
        statusStable = "VAKAA",
        statusFoundation = "PERUSTA",
        releases = listOf(
            LocalizedReleaseStrings(
                version = "v2.0.1",
                badgeKind = ReleaseBadgeKind.CURRENT,
                releaseTitle = "Automaattinen tabletti- ja taittuvan näytön tila, saranaturvalliset ruudut ja monisarakkeisuus",
                date = "Joulukuu 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Kytkimetön mukautuva näyttö- ja taittumoottori",
                        description = "Lisättiin jaettu säilötietoinen AdaptiveWindowSpec-moottori yhdessä Jetpack WindowManager WindowInfoTrackerin kanssa, jotta Compact-, Medium- (>= 600dp), Expanded- (>= 840dp), Book- ja Tabletop-asettelut aktivoituvat automaattisesti."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Rinnakkainen kasvilaivasto ja reaaliaikainen valomittari",
                        description = "Yhdistettiin kasvilaivasto ja live-valomittari rinnakkain Expanded-tableteilla ja Book-taittolaitteilla, piilotettiin ylimääräiset valintamerkit kaksoisruudussa, lisättiin 2-sarakkeiset Medium-rivit ja jaettiin mittari siististi Tabletop-taitoksen yli."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Monisarakkeinen kuvaholvi, asetukset ja kieliruudukko",
                        description = "Päivitettiin kuvaholvi mukautuviin 2- ja 3-sarakkeisiin ruudukoihin rinnakkaisella Expanded-analytiikalla, jaettiin asetukset kahteen tasapainoiseen sarakkeeseen ja laajennettiin kielivalitsinta sekä Lightbox-rajoja."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Saranaturvallinen navigointi, RTL-kääntö ja pilleririvitys",
                        description = "Levennettiin kelluvaa alapalkkia välilehtijaolla pystytaitoksen yli, käännettiin fyysiset Book-alku/loppu-ruudut automaattisesti RTL-tilassa, lisättiin FlowRow-vararivitys kapeille pilleriryhmille ja pidettiin perehdytys sekä biometrinen lukko pois taitteelta."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Mukautuvat virheenkorjaukset ja testikokonaisuus",
                        description = "Korjattiin AdaptiveWindowSpec-asento-ominaisuuksien yhteensopimattomuudet, asetusten lambda-sulkeet ja Book-saranan välilehtivälit uusien AdaptiveLayoutSpecTest- ja Robolectric-testien tukemana."
                    )
                ),
                architecturalSummary = "KMP AdaptiveWindowSpec • WindowInfoTracker Book & Tabletop • Rinnakkainen Laivasto + Mittari • Monisarakkeinen Holvi & Asetukset • RTL-saranakääntö • Versio 2.0.1"
            ),
            LocalizedReleaseStrings(
                version = "v2.0.0",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "28 kielen lokalisointi, aito RTL, biometrinen holvilukko ja selkeät pillerivalitsimet",
                date = "Joulukuu 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Täysi 28 kielen lokalisointi",
                        description = "Kaikki näkymät, ilmoitukset, live-siru, kierros, tietosuoja ja muutosloki käännetty 28 kielelle laitekohtaisella tunnistuksella, aakkostuksella ja 0–9-muotoiluilla."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Aito RTL-tuki ja kursiivisuojaus",
                        description = "Reaaliaikainen RTL-synkronointi arabialle ja persialle, peilatut valojaksomittarit ja holvikaaviot, Bidi-eristys sekä yleinen toistokuvake."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Biometrinen sovellus- ja kuvaholvilukko",
                        description = "Suojaa kuvaholvi ja koko sovellus sormenjäljellä, kasvojentunnistuksella tai pääsykoodilla taustalukituksella ja FLAG_SECURE-suojauksella."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Kehyksettömät joustavat pilleripainikkeet",
                        description = "Teema-, Monet-, hälytys- ja live-siruvalinnat toimivat pyöristettyinä jousianimoituina pillereinä ilman ulkoreunaa selkeämmän ilmeen vuoksi."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Vakaan julkaisun siivous ja automaattiset luvat",
                        description = "Beta-testihälytykset ja aloituskasvit poistettu puhtaan alun takaamiseksi; ilmoituslupaa pyydetään automaattisesti hälytyksiä otettaessa käyttöön."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Virheenkorjaukset, dokumentointi ja hiljaiset yllätykset",
                        description = "Korjattu tietokannan sulkukilpailut ja RTL-kaavioiden kosketusosumat, laajennettu koodikommentteja ja piilotettu muutama salaisuus tarkkasilmäisille."
                    )
                ),
                architecturalSummary = "28 kielen KMP i18n • Aito RTL & Bidi • BiometricPrompt & FLAG_SECURE • Kehyksettömät M3-pillerit • Puhdas alku • Versio 2.0.0"
            ),
            LocalizedReleaseStrings(
                version = "v1.9.0",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "Hätämuokkaus, Koko Pinon Suorituskyky & Vakaus",
                date = "Marraskuu 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Kasvin Hätämuokkaus Seurannassa",
                        description = "Jaa-painike korvattiin kaksivaiheisella Material 3 Expressive -vahvistuksella, jotta Kasvin nimen, Lajikkeen ja Päivälaskurin voi korjata menettämättä lokia tai kuvia."
                    ),
                    LocalizedReleaseHighlight(
                        title = "SQLite WAL & Eräpalautus",
                        description = "Write-Ahead Logging ja muistipuskurointi käyttöön Roomissa, atomiset JSON/CSV/ZIP-palautukset ja .tmp-varmistetut varmuuskopiot."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Tarveperusteinen Tikkeri & Eristetty UI",
                        description = "1 sekunnin tikkeri ei herätä korutiineja tyhjäkäynnillä ja LivePhotoperiodSection eristää näkymän päivitykset."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Tausta-I/O & Skaalatut Holvikuvat",
                        description = "Kuvien tuonti, tiedostotarkistukset ja vientivirrat siirrettiin taustasäikeisiin skaalatuilla esikatseluilla."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Välimuistitetut Muotoilijat & Canvas-Puskurit",
                        description = "ThreadLocal-päiväysmuotoilijat (NSDateFormatter iOS:ssä), ikkunarajatut lämpökartat ja uudelleenkäytetyt Canvas-polut."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Kaatumiskorjaukset & Huomaamaton Viimeistely",
                        description = "Korjattiin Asetusten FlowRow NoSuchMethodError -kaatuminen, hiottiin asettelua ja kätkettiin konepellin alle hiljainen pieni järjestelmätietoinen visuaalinen salaisuus."
                    )
                ),
                architecturalSummary = "Hätämuokkaus • SQLite WAL & Erä-TX • Tarveperusteinen Tikkeri • Skaalattu Coil • Välimuistimuotoilijat • v1.9.0"
            ),
            LocalizedReleaseStrings(
                version = "v1.8.0",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "KMP-Arkkitehtuuri, Turvallisuusauditointi, MIT-Lisenssi & Hionta",
                date = "Lokakuu 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Kotlin Multiplatform (KMP) & Compose Multiplatform Ydin",
                        description = "Room SQLite (BundledSQLiteDriver), mallit ja jaettu käyttöliittymä siirrettiin :shared-moduuliin Androidille, Desktopille ja iOS:lle."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Uudistettu Kierros & Siisti Tasaus",
                        description = "Opastettu kierros selkeillä luettelokorteilla ja erillisillä Yksinkertainen Opas / Tekniset Tiedot -osioilla."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Tekninen Dokumentaatio Koodissa",
                        description = "Kattava KDoc 24t modulo-ajastimista, epokkisiirrosta ja 48t indeksoiduista kyselyistä."
                    ),
                    LocalizedReleaseHighlight(
                        title = "100% Offline-Auditointi & MIT-Lisenssi",
                        description = "Tarkastus varmistaa nolla verkkolupaa, nolla telemetriaa ja virallisen MIT-lisenssin."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Korkea Kontrasti Tummassa Tilassa & Monet",
                        description = "Erottuvat säiliöt tummalla kontrastitekstillä (#261900 / #00210B) Kuvaholvissa ja kasvuvaiheissa."
                    )
                ),
                architecturalSummary = "Kotlin Multiplatform • Room KMP • Uusi Kierros • Tekninen KDoc • AAA Monet Kontrasti • v1.8.0"
            ),
            LocalizedReleaseStrings(
                version = "v1.7",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "Interaktiivinen Kierros, Supistettava Vienti-Hub & Kontrasti",
                date = "Lokakuu 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Täysi ZIP-Varmistus HD-Kuvilla",
                        description = "Vie ja palauta koko tietokanta pakkaamattomien kuvien kera."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Yleinen CSV-Tunnistus",
                        description = "Tunnistaa erilliset CSV-taulukot ja liittää ne pääkasviin."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Interaktiivinen Aloituskaruselli",
                        description = "Toistettavissa milloin tahansa Asetuksista."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Siisti Tyhjä Puutarha Aloituksessa",
                        description = "Ei esiladattuja mallikasveja ensimmäisellä avauksella."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Supistettava Vienti/Tuonti-Keskitin",
                        description = "Kaikki varmistus- ja palautustyökalut yhdessä kortissa."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Hiottu Lajikeprofiilin Lomake",
                        description = "Aakkoselliset kuvakkeet, segmentoidut alustat ja punainen Peruuta-pilleri."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Parannettu Tumma & Monet-Luettavuus",
                        description = "Korkeampi tekstikontrasti alapalkissa, Holvissa ja vaihevalikossa."
                    )
                ),
                architecturalSummary = "ZIP HD-Kuvilla • Auto-CSV • Kierroskaruselli • Supistettava Hub • Korkea Kontrasti"
            ),
            LocalizedReleaseStrings(
                version = "v1.6.1",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "JSON- & Monitaulukko-CSV-Tuontimoottori",
                date = "Lokakuu 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Manuaalinen Tuontirivi Asetuksissa",
                        description = "Painikkeet JSON- ja CSV-tuonnille."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Monitaulukko-CSV-Jäsennin",
                        description = "Lukee # TABLE -osiot ja yksittäiset CSV-tiedostot."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Joustavat JSON-Skeemat",
                        description = "Tukee vaihtoehtoisia avainnimiä ja sisäkkäisiä rakenteita."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Automaattinen Viiteavainten Liitos",
                        description = "Säilyttää 100% lokeista ja kuvista palautuksessa."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Kestävät Kuvapaikkamerkit",
                        description = "Näyttää täydet kasvikortit myös ilman paikallista kuvatiedostoa."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Turvallinen Esikatselu Ennen Palautusta",
                        description = "Näyttää tarkat määrät ennen kannan korvaamista."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Välitön Koko Historianäkymä",
                        description = "Avaa tuonnin jälkeen koko hoitohistorian."
                    )
                ),
                architecturalSummary = "JSON & CSV Tuonti • SAF Valitsin • ID-Linkitys • Esikatselu"
            ),
            LocalizedReleaseStrings(
                version = "v1.6",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "M3 Expressive Painikeryhmät & Tausta-Tikkeripalvelu",
                date = "Lokakuu 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Yhdistetyt M3 Expressive Painikeryhmät",
                        description = "Reunustetut lohkot animoidulla muodonmuutoksella."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Jatkuva Live-Siru Taustapalvelu",
                        description = "LightCycleTickerService pitää Android 16 -laskurin ajan tasalla."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Yhtenäiset Asetusryhmät",
                        description = "Hälytykset ja live-siru koottu yhtenäisiksi ryhmiksi."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Tiivis Kasvuvaihevalitsin",
                        description = "Pilleririvit viereisillä valojaksotunneilla."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Pyöristetyt Hoitolaatat",
                        description = "Ergonomiset 24dp/26dp pyöristetyt pikatoiminnot."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Pyöristetyt Dialogit & Painikkeet",
                        description = "Yhdenmukainen CircleShape-muotokieli."
                    )
                ),
                architecturalSummary = "M3 Painikeryhmät • LightCycleTickerService • Pyöristetyt Dialogit"
            ),
            LocalizedReleaseStrings(
                version = "v1.5",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "Android 16 ProgressStyle & Tarkat Hälytykset",
                date = "Lokakuu 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Aaltoileva Android 16 ProgressStyle",
                        description = "Notification.ProgressStyle (API 36) vaihelohkoilla."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Material 3 Painikeryhmät",
                        description = "Teema ja Monet sulavalla liikefysiikalla."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Pyöristetyt Seurannan Ohjaimet",
                        description = "Pillerimäiset ajastimet ja matriisivalinnat."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Aurinko & Kuu Live-Siru",
                        description = "Selkeät symbolit valoille ja lähtölaskennalle."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Tarkat AlarmManager-Vaihdot",
                        description = "Välittömät vaihevaihdot ilman miinuslukuja."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Tiiviit Yksiriviset Ilmoitukset",
                        description = "Selkeät 48t kastelu- ja huoltoilmoitukset."
                    )
                ),
                architecturalSummary = "Android 16 ProgressStyle • AlarmManager • Aurinko/Kuu Siru"
            ),
            LocalizedReleaseStrings(
                version = "v1.4",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "Live-Siru, DB-Vienti, Huoltotauko & Vaihevalitsin",
                date = "Lokakuu 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Live Update Ilmoitus & Siru",
                        description = "Reaaliaikainen laskuri tilapalkissa ja lukitusnäytössä."
                    ),
                    LocalizedReleaseHighlight(
                        title = "JSON & CSV Tietokantavienti",
                        description = "Täysi varmistus Android SAF -valitsimella."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Automaattinen Huoltotauko",
                        description = "Taukoaa pimeän jakson loputtua hoitotöitä varten."
                    ),
                    LocalizedReleaseHighlight(
                        title = "48t Kastelumuistutukset",
                        description = "Paikallinen seuranta edellisestä kastelusta."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Päiväkohtainen Aikajana",
                        description = "Keskittyy tämän päivän hoitoon ja sallii koko historian."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Suojattu Vaihedialogi",
                        description = "Estää vahinkovaihdot korteilla."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Hybridi Alustavalitsin",
                        description = "Valmiit seokset ja oma tekstikenttä."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Material 3 Aikavalitsin",
                        description = "Moderni TimePicker sytytysajalle."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Interaktiivinen Kasvukäyrä",
                        description = "Kuluneiden päivien kaavio Holvissa."
                    )
                ),
                architecturalSummary = "Android 16 Live Updates • SAF Vienti • Huoltotauko • 48t Hälytykset"
            ),
            LocalizedReleaseStrings(
                version = "v1.3",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "Yksityinen Kamerahiekkalaatikko, 7 Päivän Lukko & M3 Expressive",
                date = "Lokakuu 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Yksityinen Kameratallennus",
                        description = "Kuvat pysyvät sovelluksen omassa suojatussa tilassa."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Automaattinen Room-Kirjaus",
                        description = "Kuvat liitetään päivämäärään, lajikkeeseen ja korkeuteen."
                    ),
                    LocalizedReleaseHighlight(
                        title = "7 Päivän Virstanpylväslukko",
                        description = "Viikoittaiset vertailut ensimmäisen viikon jälkeen."
                    ),
                    LocalizedReleaseHighlight(
                        title = "M3 Expressive Uudistus",
                        description = "Päivitetyt Asetukset ja Holvi."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Tietojen Säilytys Päivityksissä",
                        description = "Omat kasvit säilyvät aina päivitysten yli."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Laajeneva Kamera-FAB",
                        description = "Yksi painike kuvaamiseen ja liittämiseen."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Tietosuojahaitari",
                        description = "Avattava tiivistelmä Asetuksissa."
                    )
                ),
                architecturalSummary = "Yksityinen Hiekkalaatikko • 7 Päivän Lukko • Room Offline • M3 Expressive"
            ),
            LocalizedReleaseStrings(
                version = "v1.2",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "Kasvikuvake, Joustava Navigaatio & Lomakkeet",
                date = "Lokakuu 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Material Symbols Kannabiskuvake",
                        description = "Valmis Android 13+ teemakuvakkeille."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Jousifysiikalla Varustettu Alapalkki",
                        description = "Sujuva liike 4 välilehden välillä."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Korotetut FAB-Painikkeet",
                        description = "Ei törmää alapalkkiin."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Hiottu Kasvilomake",
                        description = "2x2 vaiheruudukko ja pyöreät painikkeet."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Sisäänrakennettu Muutosloki",
                        description = "Avattavissa suoraan Asetuksista."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Ilmoitusmoottori & Teemamuisti",
                        description = "Muistaa tumman tilan ja Monet-värit."
                    )
                ),
                architecturalSummary = "Room SQLite • Material 3 Expressive • Nolla Ulkoista Riippuvuutta"
            ),
            LocalizedReleaseStrings(
                version = "v1.0",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "Tuotantojulkaisu & Expressive UI",
                date = "Lokakuu 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Interaktiivinen Kuvaholvi",
                        description = "7 päivän ennen/jälkeen-vertailut."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Järjestelmäkellon Valo-HUD",
                        description = "Live-ajastimet 18/6, 12/12 ja 20/4 -sykleille."
                    ),
                    LocalizedReleaseHighlight(
                        title = "GitHub Aktiivisuusmatriisi",
                        description = "Visuaaliset hoitoruudukot."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Offline Tekstiraportti",
                        description = "Jaa loki .txt-tiedostona ilman pilveä."
                    )
                ),
                architecturalSummary = "100% Paikallinen • Ei Pilveä • Material 3 Expressive"
            ),
            LocalizedReleaseStrings(
                version = "v0.9",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "Valojaksomoottori & Hälytykset",
                date = "Lokakuu 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Valojaksoesiasetukset",
                        description = "Valmis Taimi-, Kasvu-, Kukinta- ja Auto-tiloihin."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Tarkat Paikalliset Hälytykset",
                        description = "Offline-muistutukset vedestä ja valoista."
                    )
                ),
                architecturalSummary = "Synkronoitu Androidin järjestelmäkellon kanssa."
            ),
            LocalizedReleaseStrings(
                version = "v0.8",
                badgeKind = ReleaseBadgeKind.FOUNDATION,
                releaseTitle = "Perusta & Monet-Teema",
                date = "Lokakuu 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Kelluva Alapalkki",
                        description = "Ergonominen yhden käden käyttö."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Dynaamiset Värit & Tumma Tila",
                        description = "Täysi tuki Android 12+ -laitteille."
                    )
                ),
                architecturalSummary = "Kontrastipinnat • Selkeä Material 3 typografia."
            )
        )
    )
}
