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
 * Swedish release history bundle lazily loaded when opening the changelog screen.
 *
 * Yes, even the historical release notes are translated across 28 languages because
 * half-measures stopped being an option three milestones ago.
 */
val SwedishChangelog: ChangelogStrings by lazy {
    ChangelogStrings(
        screenTitle = "Versionsnoter",
        screenSubtitle = "Nytt och förbättrat i PlantHub",
        dialogTitle = "Ändringslogg",
        dialogSubtitle = "Versionshistorik & arkitekturuppgraderingar",
        closeButton = "Stäng Logg",
        architectureHeader = "Arkitektur",
        statusCurrent = "AKTUELL",
        statusStable = "STABIL",
        statusFoundation = "GRUND",
        releases = listOf(
            LocalizedReleaseStrings(
                version = "v2.0.1",
                badgeKind = ReleaseBadgeKind.CURRENT,
                releaseTitle = "Automatiskt surfplatte- och vikbart adaptivt läge, gångjärnssäkra paneler och flerkolumnslyft",
                date = "December 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Brytpunkts- och vikningsmotor utan reglage",
                        description = "Lade till en delad behållarmedveten AdaptiveWindowSpec-motor tillsammans med Jetpack WindowManager WindowInfoTracker så att Compact-, Medium- (>= 600dp), Expanded- (>= 840dp), Book- och Tabletop-layouter aktiveras automatiskt utan manuella växlar."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Plantflotta och live-ljusmätare sida vid sida",
                        description = "Parade ihop plantflottan med live-ljusmätaren på Expanded-surfplattor och vikbara Book-enheter, dolde överflödiga väljarbrickor i tvåpanelsläge, lade till 2-kolumns Medium-rader och delade mätaren rent över Tabletop-vikning."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Flerkolumns fotovalv, inställningar och språkrutnät",
                        description = "Uppgraderade fotovalvet till responsiva 2- och 3-kolumnsrutnät med Expanded-analys sida vid sida, ordnade inställningarna i två balanserade kolumner samt breddade språkväljarens rutnät och Lightbox-gränser."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Gångjärnssäker navigering, RTL-spegling och pillerflöde",
                        description = "Breddade det svävande bottenfältet med flikdelning över vertikala veck, vände fysiska Book Start/Slut-paneler automatiskt i RTL, lade till FlowRow-reserv för smala pillergrupper och höll introduktion och biometriskt lås borta från vecket."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Adaptiva buggfixar och verifieringssvit",
                        description = "Åtgärdade egenskapsfel för AdaptiveWindowSpec-posture, lambdablock i inställningarna och flikmellanrum vid Book-gångjärnet, med stöd av nya Robolectric- och enhetstester i AdaptiveLayoutSpecTest."
                    )
                ),
                architecturalSummary = "KMP AdaptiveWindowSpec • WindowInfoTracker Book & Tabletop • Sida-vid-sida Flotta + Mätare • Flerkolumns Valv & Inställningar • RTL-gångjärnsspegling • Appversion 2.0.1"
            ),
            LocalizedReleaseStrings(
                version = "v2.0.0",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "28-språkslokalisering, äkta RTL, biometriskt valv och renare pillerknappar",
                date = "December 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Full lokalisering på 28 språk",
                        description = "Alla vyer, aviseringar, live-bricka, rundtur, integritet och ändringslogg på 28 språk med automatiskt enhetsspråk, aktiv sortering och 0–9-format."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Äkta RTL och skydd för sammanhängande skrift",
                        description = "Direktsynkad RTL för arabiska och persiska, speglade ljusmätare och valvgrafer, Bidi-isolering samt oförändrad universell uppspelningsikon."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Biometriskt lås för app och fotovalv",
                        description = "Skydda fotovalvet och hela appen med fingeravtryck, ansiktsigenkänning eller enhetskod med automatisk bakgrundslåsning och FLAG_SECURE-skärmskydd."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Fjädrande pillerval utan yttre ram",
                        description = "Reglagen för tema, Monet, aviseringar och live-bricka använder rundade piller med fjäderstuds och färgskift utan störande yttre kantlinje."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Stabil städning och automatiska behörigheter",
                        description = "Beta-testvarningar och startplantor togs bort för en helt tom start, medan aviseringsbehörighet efterfrågas automatiskt vid aktivering."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Buggfixar, kodkommentarer och tysta hemligheter",
                        description = "Rättade avstängningsrace i databasen och RTL-diagramtryck, utökade kodkommentarer och gömde diskret ett par odokumenterade hemligheter för nyfikna."
                    )
                ),
                architecturalSummary = "28-språks KMP i18n • Äkta RTL & Bidi • BiometricPrompt & FLAG_SECURE • Ramfria M3-piller • Tom nystart • Appversion 2.0.0"
            ),
            LocalizedReleaseStrings(
                version = "v1.9.0",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "Nödredigering, Full Prestanda & Stabilitet",
                date = "November 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Nödredigering i Spårning",
                        description = "Ersatte Dela-knappen med en tvåstegs Material 3 Expressive-bekräftelse för att rätta Växtnamn, Sort och Dagräknare utan att radera loggar eller foton."
                    ),
                    LocalizedReleaseHighlight(
                        title = "SQLite WAL & Samlad Återställning",
                        description = "Aktiverade Write-Ahead Logging och minneslagring för Room, atomära JSON/CSV/ZIP-transaktioner och .tmp-säkrade autobackuper."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Behovsstyrd Ticker & Isolerat UI",
                        description = "1-sekunds tickern väcker inga coroutiner i vilande trädgårdar och LivePhotoperiodSection isolerar UI-omritningar."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Bakgrunds-I/O & Skalade Valvfoton",
                        description = "Flyttade fotoimport, filkontroller och export till bakgrundstrådar med skalad miniatyravkodning."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Cachade Formaterare & Canvas-Buffertar",
                        description = "ThreadLocal datumformaterare (NSDateFormatter på iOS), fönsterbegränsad heatmap och återanvända Canvas-buffertar."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Kraschfixar & Diskret Finputs",
                        description = "Fixade FlowRow NoSuchMethodError i Inställningar, finputsade layouten och gömde tyst en liten oannonserad OS-medveten visuell hemlighet under huven."
                    )
                ),
                architecturalSummary = "Nödredigering • SQLite WAL & Batch-TX • Behovsstyrd Ticker • Skalad Coil • Cachade Formaterare • v1.9.0"
            ),
            LocalizedReleaseStrings(
                version = "v1.8.0",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "KMP-Arkitektur, Säkerhetsgranskning, MIT-Licens & Puts",
                date = "Oktober 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Kotlin Multiplatform (KMP) & Compose Multiplatform Kärna",
                        description = "Room SQLite (BundledSQLiteDriver), modeller och delat UI flyttat till :shared för Android, Desktop och iOS."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Omdesignad Tur & Ren Justering",
                        description = "Guidad tur med tydliga punktkort och separata avsnitt för Enkel Guide och Tekniska Detaljer."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Teknisk Dokumentation i Koden",
                        description = "Detaljerad KDoc om 24t modulo-timrar, epokförskjutning och 48t indexfrågor."
                    ),
                    LocalizedReleaseHighlight(
                        title = "100% Offline Granskning & MIT-Licens",
                        description = "Säkerhetsaudit bekräftar noll nätverksbehörigheter, noll telemetri och MIT-licens."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Hög Kontrast i Mörkt Läge & Monet",
                        description = "Tydliga behållare med mörk kontrasttext (#261900 / #00210B) i Fotovalv och tillväxtfaser."
                    )
                ),
                architecturalSummary = "Kotlin Multiplatform • Room KMP • Omdesignad Tur • Teknisk KDoc • AAA Monet Kontrast • v1.8.0"
            ),
            LocalizedReleaseStrings(
                version = "v1.7",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "Interaktiv Tur, Hopvikbar Export-Hub & Kontrast",
                date = "Oktober 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Komplett ZIP-Backup med HD-Foton",
                        description = "Exportera och återställ hela databasen med originalfoton."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Universell CSV-Detektering",
                        description = "Känner igen fristående CSV-tabeller och länkar automatiskt."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Interaktiv Startkarusell",
                        description = "Guidad tur som kan spelas upp igen från Inställningar."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Ren Trädgård vid Första Start",
                        description = "Inga förladdade exempelväxter vid uppstart."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Hopvikbar Export/Import-Hub",
                        description = "All backup och återställning samlad i ett animerat kort."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Förbättrat Växtformulär",
                        description = "Alfabetiska ikoner, segmenterad substratlista och röd Avbryt-pillerknapp."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Förbättrad Mörk & Monet-Läsbarhet",
                        description = "Starkare textkontrast över navigeringsfält och Valv."
                    )
                ),
                architecturalSummary = "ZIP med HD-Foton • Auto-CSV • Tur-Karusell • Hopvikbar Hub • Hög Kontrast"
            ),
            LocalizedReleaseStrings(
                version = "v1.6.1",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "JSON- & Multi-Tabell CSV-Importmotor",
                date = "Oktober 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Manuell Importrad i Inställningar",
                        description = "Knappar för Importera JSON och Importera CSV."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Multi-Tabell CSV-Parser",
                        description = "Läser # TABLE-sektioner och enkla CSV-filer."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Flexibla JSON-Scheman",
                        description = "Hanterar alternativa nycklar och nästlade objekt."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Automatisk Främmande Nyckel-Länkning",
                        description = "Bevarar 100% av loggar och foton vid återställning."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Robusta Foto-Platshållare",
                        description = "Visar kompletta botaniska kort även utan lokal bildfil."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Säker Förhandsvisning före Återställning",
                        description = "Visar exakta postantal innan databasen ersätts."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Direkt Full Historik",
                        description = "Växlar automatiskt till all historik efter import."
                    )
                ),
                architecturalSummary = "JSON & CSV Import • SAF Väljare • ID-Länkning • Förhandsvisning"
            ),
            LocalizedReleaseStrings(
                version = "v1.6",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "M3 Expressive Knappgrupper & Bakgrunds-Ticker",
                date = "Oktober 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Sammankopplade M3 Expressive Knappgrupper",
                        description = "Inramade segment med animerad formförändring."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Kontinuerlig Live-Bricka Tjänst",
                        description = "LightCycleTickerService håller Android 16-nedräkningen uppdaterad."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Enhetliga Inställningsgrupper",
                        description = "Larm och live-bricka förenade som knappgrupper."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Kompakt Fasväljare",
                        description = "Slanka pillerrader med fotoperiod-märken."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Rundade Skötselrutor",
                        description = "Ergonomiska 24dp/26dp rundade snabbåtgärder."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Rundade Dialoger & Knappar",
                        description = "Konsekvent CircleShape i hela appen."
                    )
                ),
                architecturalSummary = "M3 Knappgrupper • LightCycleTickerService • Rundade Dialoger"
            ),
            LocalizedReleaseStrings(
                version = "v1.5",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "Android 16 ProgressStyle & Exakta Larm",
                date = "Oktober 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Vågig Android 16 ProgressStyle",
                        description = "Notification.ProgressStyle (API 36) med fassegment."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Material 3 Knappgrupper",
                        description = "Tema och Monet med interaktiv rörelsefysik."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Rundad Spårningskontroll",
                        description = "Pillerformade timerknappar och matrisbrickor."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Sol & Måne Live Bricka",
                        description = "Tydliga symboler för på/av med nedräkning."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Exakta AlarmManager-Byten",
                        description = "Omedelbara fasbyten utan negativa timrar."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Kompakta Enradsaviseringar",
                        description = "Tydliga 48t vattnings- och underhållsaviseringar."
                    )
                ),
                architecturalSummary = "Android 16 ProgressStyle • AlarmManager • Sol/Måne Bricka"
            ),
            LocalizedReleaseStrings(
                version = "v1.4",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "Live Bricka, DB-Export, Underhållspaus & Fasväljare",
                date = "Oktober 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Live Update Avisering & Bricka",
                        description = "Realtidsnedräkning i statusfält och på låsskärm."
                    ),
                    LocalizedReleaseHighlight(
                        title = "JSON & CSV Databasexport",
                        description = "Full lokal backup via Android SAF."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Automatisk Underhållspaus",
                        description = "Pausar efter mörkerfasen för smidig skötsel."
                    ),
                    LocalizedReleaseHighlight(
                        title = "48t Vattningspåminnelser",
                        description = "Lokal kontroll av tiden sedan senaste vattning."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Dagsavgränsad Tidslinje",
                        description = "Fokus på dagens skötsel med val för full historik."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Säker Tillväxtfasdialog",
                        description = "Hindrar oavsiktliga byten på växtkort."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Hybrid Substratväljare",
                        description = "Standardblandningar plus fri textinmatning."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Material 3 Tidväljare",
                        description = "Modern TimePicker för tändtid."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Interaktiv Tillväxtkurva",
                        description = "Graf över gångna dagar i Valvet."
                    )
                ),
                architecturalSummary = "Android 16 Live Updates • SAF Export • Underhållspaus • 48t Larm"
            ),
            LocalizedReleaseStrings(
                version = "v1.3",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "Privat Kamerasandlåda, 7-Dagars Lås & M3 Expressive",
                date = "Oktober 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Privat Kameralagring",
                        description = "Foton sparas enbart i appens privata område."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Automatisk Room-Registrering",
                        description = "Foton kopplas till datum, sort, fas och höjd."
                    ),
                    LocalizedReleaseHighlight(
                        title = "7-Dagars Milstolpelås",
                        description = "Veckojämförelser efter första veckan."
                    ),
                    LocalizedReleaseHighlight(
                        title = "M3 Expressive Redesign",
                        description = "Uppdaterade Inställningar och Valv."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Databevarande vid Uppdateringar",
                        description = "Dina egna växter bevaras alltid."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Utfällbar Kamera-FAB",
                        description = "En knapp för både kamera och bifogning."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Integritetsdragspel",
                        description = "Utfällbar översikt direkt i Inställningar."
                    )
                ),
                architecturalSummary = "Privat Sandlåda • 7-Dagars Lås • Room Offline • M3 Expressive"
            ),
            LocalizedReleaseStrings(
                version = "v1.2",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "Botanisk Ikon, Spänstig Navigering & Formulär",
                date = "Oktober 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Material Symbols Cannabis-ikon",
                        description = "Redo för Android 13+ temaikoner."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Spänstig Bottenmeny",
                        description = "Mjuka animationer mellan 4 flikar."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Upphöjda FAB-Knappar",
                        description = "Fri från navigeringsfältet."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Finutsat Växtformulär",
                        description = "2x2 tillväxtrutnät och runda knappar."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Inbyggd Ändringslogg",
                        description = "Direktåtkomst från Inställningar."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Aviseringsmotor & Temaminne",
                        description = "Kommer ihåg mörkt läge och Monet-färger."
                    )
                ),
                architecturalSummary = "Room SQLite • Material 3 Expressive • Noll Externa Beroenden"
            ),
            LocalizedReleaseStrings(
                version = "v1.0",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "Produktion & Expressive UI",
                date = "Oktober 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Interaktivt Fotovalv",
                        description = "7-dagars före/efter-jämförelser."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Systemklocka Ljuscykel-HUD",
                        description = "Live-timrar för 18/6, 12/12 och 20/4."
                    ),
                    LocalizedReleaseHighlight(
                        title = "GitHub Aktivitetsmatris",
                        description = "Visuella skötselrutnät."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Offline Textrapport",
                        description = "Dela logg som .txt utan moln."
                    )
                ),
                architecturalSummary = "100% Lokal • Inget Moln • Material 3 Expressive"
            ),
            LocalizedReleaseStrings(
                version = "v0.9",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "Fotoperiod-Motor & Larm",
                date = "Oktober 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Cykelmallar",
                        description = "Redo för Grodd, Veg, Blomning och Auto."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Exakta Lokala Larm",
                        description = "Offline-aviseringar för vatten och ljus."
                    )
                ),
                architecturalSummary = "Synkroniserad med Android-systemklockan."
            ),
            LocalizedReleaseStrings(
                version = "v0.8",
                badgeKind = ReleaseBadgeKind.FOUNDATION,
                releaseTitle = "Grund & Monet-Tema",
                date = "Oktober 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Svävande Bottenrad",
                        description = "Ergonomisk enhandsanvändning."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Dynamiska Färger & Mörkt Tema",
                        description = "Fullt stöd för Android 12+."
                    )
                ),
                architecturalSummary = "Kontrastytor • Ren Material 3 typografi."
            )
        )
    )
}
