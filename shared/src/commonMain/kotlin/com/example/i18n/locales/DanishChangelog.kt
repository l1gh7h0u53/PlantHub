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
 * Danish release history bundle lazily loaded when opening the changelog screen.
 *
 * Yes, even the historical release notes are translated across 28 languages because
 * half-measures stopped being an option three milestones ago.
 */
val DanishChangelog: ChangelogStrings by lazy {
    ChangelogStrings(
        screenTitle = "Udgivelsesnoter",
        screenSubtitle = "Nyt og forbedret i PlantHub",
        dialogTitle = "Versionslog",
        dialogSubtitle = "Versionshistorik & arkitekturopgraderinger",
        closeButton = "Luk Log",
        architectureHeader = "Arkitektur",
        statusCurrent = "AKTUEL",
        statusStable = "STABIL",
        statusFoundation = "GRUNDLAG",
        releases = listOf(
            LocalizedReleaseStrings(
                version = "v2.0.1",
                badgeKind = ReleaseBadgeKind.CURRENT,
                releaseTitle = "Automatisk tablet- og foldbar adaptiv tilstand, hængselsikre paneler og flerkolonne-layout",
                date = "December 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Nul-skift adaptiv skærm- og foldemotor",
                        description = "Tilføjet en delt containerbevidst AdaptiveWindowSpec-motor kombineret med Jetpack WindowManager WindowInfoTracker, så Compact-, Medium- (>= 600dp), Expanded- (>= 840dp), Book- og Tabletop-layouts aktiveres automatisk uden manuelle indstillinger."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Side-om-side planteflåde og live lysmåler",
                        description = "Placeret planteflåden ved siden af live lysmåleren på Expanded-tablets og Book-foldables, skjult dobbelte vælgerchips i topanelvisning, tilføjet 2-kolonne Medium-rækker og delt måleren rent hen over Tabletop-fold."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Flerkolonne fotoboks, indstillinger og sproggitter",
                        description = "Opgraderet fotoboksen til responsive 2- og 3-kolonne gitter med side-om-side Expanded-analyse, arrangeret indstillinger i to balancerede kolonner og udvidet sprogvælgerens gitter samt Lightbox-grænser."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Hængselsikker navigation, RTL-spejling og pilleombrydning",
                        description = "Udvidet den svævende bundbjælke med fanedeling over lodrette folder, spejlet fysiske Book Start/Slut-paneler automatisk i RTL, tilføjet FlowRow-fallback for smalle pillegrupper og holdt intro og biometrisk lås fri af folden."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Adaptive fejlrettelser og testpakke",
                        description = "Rettet egenskabsfejl for AdaptiveWindowSpec-posture, lambda-afgrænsning i indstillinger og fanemellemrum ved Book-hængslet, understøttet af nye Robolectric- og enhedstests i AdaptiveLayoutSpecTest."
                    )
                ),
                architecturalSummary = "KMP AdaptiveWindowSpec • WindowInfoTracker Book & Tabletop • Side-om-side Flåde + Måler • Flerkolonne Boks & Indstillinger • RTL-hængselspejling • Appversion 2.0.1"
            ),
            LocalizedReleaseStrings(
                version = "v2.0.0",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "28-sprogs lokalisering, ægte RTL, biometrisk boks-lås og rene pilleknapper",
                date = "December 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Fuld lokalisering på 28 sprog",
                        description = "Alle skærme, notifikationer, live-chip, rundvisning, privatliv og udgivelsesnoter oversat med automatisk enhedssprog, lokal sortering og 0–9 dato-/talformatering."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Ægte RTL og beskyttelse af sammenhængende skrift",
                        description = "Live RTL-synkronisering for arabisk og persisk, spejlede lysmålere og boksgrafer, Bidi-isolering af blandet telemetri samt universelt afspilningsikon."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Biometrisk lås til app og fotoboks",
                        description = "Beskyt fotoboksen og hele appen med fingeraftryk, ansigtsgenkendelse eller enhedskode, automatisk baggrundslås og FLAG_SECURE-skærmbeskyttelse."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Fjedrende pilleknapper uden ydre ramme",
                        description = "Valg for tema, Monet, alarmer og live-chip bruger fuldt afrundede piller med fjederanimation og farveskift uden forstyrrende ydre kant."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Stabil oprydning og automatiske tilladelser",
                        description = "Beta-testalarmer og startplanter er fjernet for en helt ren begyndelse, og notifikationstilladelse anmodes automatisk ved aktivering."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Fejlrettelser, noter og stille påskeæg",
                        description = "Rettet nedlukningskapløb i databasen og trykkoordinater i RTL-grafer, udvidet kodekommentarer og gemt et par diskrete hemmeligheder under overfladen."
                    )
                ),
                architecturalSummary = "28-sprogs KMP i18n • Ægte RTL & Bidi • BiometricPrompt & FLAG_SECURE • Rammefri M3-piller • Ren opstart • Appversion 2.0.0"
            ),
            LocalizedReleaseStrings(
                version = "v1.9.0",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "Nødredigering, Fuld Ydeevne & Stabilitet",
                date = "November 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Nødredigering i Sporing",
                        description = "Erstattede Del-knappen med en to-trins Material 3 Expressive-bekræftelse til at rette Plantenavn, Sort og Dagtæller uden at slette logs eller fotos."
                    ),
                    LocalizedReleaseHighlight(
                        title = "SQLite WAL & Samlet Gendannelse",
                        description = "Aktiverede Write-Ahead Logging og hukommelseslager til Room, atomare JSON/CSV/ZIP-transaktioner og .tmp-sikrede autobackups."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Behovsstyret Ticker & Isoleret UI",
                        description = "1-sekunds ticker vækker nul coroutines i inaktive haver, og LivePhotoperiodSection isolerer UI-opdateringer."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Baggrunds-I/O & Skalerede Boksfotos",
                        description = "Flyttede fotoimport, filkontrol og eksport til baggrundstråde med skaleret miniaturedekodning."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Cachede Formateringer & Canvas-Buffere",
                        description = "ThreadLocal datoformateringer (NSDateFormatter på iOS), vinduesbegrænset heatmap og genbrugte Canvas-buffere."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Nedbrudsrettelser & Diskret Finpudsning",
                        description = "Rettet FlowRow NoSuchMethodError i Indstillinger, pudset layout og stille gemt en lille uanmeldt OS-bevidst visuel hemmelighed under motorhjelmen."
                    )
                ),
                architecturalSummary = "Nødredigering • SQLite WAL & Batch-TX • Behovsstyret Ticker • Skaleret Coil • Cachede Formateringer • v1.9.0"
            ),
            LocalizedReleaseStrings(
                version = "v1.8.0",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "KMP-Arkitektur, Sikkerhedsaudit, MIT-Licens & Finpudsning",
                date = "Oktober 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Kotlin Multiplatform (KMP) & Compose Multiplatform Kerne",
                        description = "Room SQLite (BundledSQLiteDriver), modeller og delt UI flyttet til :shared for Android, Desktop og iOS."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Nydesignet Tur & Ren Justering",
                        description = "Guidet tur med tydelige punktkort og adskilte sektioner for Simpel Guide og Tekniske Detaljer."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Teknisk Dokumentation i Koden",
                        description = "Udførlige KDoc-noter om 24t modulo-timere, epokeforskydning og 48t indeksopslag."
                    ),
                    LocalizedReleaseHighlight(
                        title = "100% Offline Audit & MIT-Licens",
                        description = "Sikkerhedsgennemgang bekræfter nul netværkstilladelser, nul telemetri og MIT-licens."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Høj Kontrast i Mørk Tilstand & Monet",
                        description = "Klare containere med mørk kontrasttekst (#261900 / #00210B) i Fotoboks og vækststadier."
                    )
                ),
                architecturalSummary = "Kotlin Multiplatform • Room KMP • Nydesignet Tur • Teknisk KDoc • AAA Monet Kontrast • v1.8.0"
            ),
            LocalizedReleaseStrings(
                version = "v1.7",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "Interaktiv Tur, Sammenklappelig Eksport-Hub & Kontrast",
                date = "Oktober 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Komplet ZIP-Backup med HD-Fotos",
                        description = "Eksporter og gendan hele databasen med originale fotos."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Universel CSV-Detektion",
                        description = "Genkender selvstændige CSV-tabeller og binder dem automatisk."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Interaktiv Opstartskarrusel",
                        description = "Guidet tur der kan genafspilles fra Indstillinger."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Ren Have ved Første Start",
                        description = "Ingen forudindlæste eksempelplanter ved opstart."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Sammenklappelig Eksport/Import-Hub",
                        description = "Al backup og gendannelse samlet i ét animeret kort."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Forbedret Planteformular",
                        description = "Alfabetiske ikoner, segmenteret substratliste og rød Annuller-pille."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Forbedret Mørk & Monet-Læsbarhed",
                        description = "Stærkere tekstkontrast på tværs af navigationsbar og Boks."
                    )
                ),
                architecturalSummary = "ZIP med HD-Fotos • Auto-CSV • Tur-Karrusel • Sammenklappelig Hub • Høj Kontrast"
            ),
            LocalizedReleaseStrings(
                version = "v1.6.1",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "JSON- & Multi-Tabel CSV-Importmotor",
                date = "Oktober 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Manuel Importlinje i Indstillinger",
                        description = "Knapper til Importer JSON og Importer CSV."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Multi-Tabel CSV-Parser",
                        description = "Læser # TABLE-sektioner og enkeltstående CSV'er."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Fleksible JSON-Skemaer",
                        description = "Håndterer alternative nøgler og indlejrede objekter."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Automatisk Fremmednøgle-Kobling",
                        description = "Bevarer 100% af logs og fotos ved gendannelse."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Robuste Foto-Pladsholdere",
                        description = "Viser komplette botaniske kort selv uden lokal billedfil."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Sikker Forhåndsvisning før Gendannelse",
                        description = "Viser præcise postantal før databasen erstattes."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Straks Fuld Historik",
                        description = "Skifter automatisk til al historik efter import."
                    )
                ),
                architecturalSummary = "JSON & CSV Import • SAF Vælger • ID-Kobling • Forhåndsvisning"
            ),
            LocalizedReleaseStrings(
                version = "v1.6",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "M3 Expressive Knapgrupper & Baggrunds-Ticker",
                date = "Oktober 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Forbundne M3 Expressive Knapgrupper",
                        description = "Omridsede segmenter med animeret formskift."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Kontinuerlig Live-Chip Tjeneste",
                        description = "LightCycleTickerService holder Android 16-nedtællingen opdateret."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Ensartede Indstillingsgrupper",
                        description = "Alarmer og live chip forenet som knapgrupper."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Kompakt Fasevælger",
                        description = "Slanke pillerækker med fotoperiode-badges."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Afrundede Plejefelter",
                        description = "Ergonomiske 24dp/26dp afrundede hurtighandlinger."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Afrundede Dialoger & Knapper",
                        description = "Ensartet CircleShape over hele appen."
                    )
                ),
                architecturalSummary = "M3 Knapgrupper • LightCycleTickerService • Afrundede Dialoger"
            ),
            LocalizedReleaseStrings(
                version = "v1.5",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "Android 16 ProgressStyle & Præcise Alarmer",
                date = "Oktober 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Bølget Android 16 ProgressStyle",
                        description = "Notification.ProgressStyle (API 36) med fasesegmenter."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Material 3 Knapgrupper",
                        description = "Tema og Monet med interaktiv bevægelsesfysik."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Afrundet Sporing-Kontrol",
                        description = "Pilleformede timerknapper og matrix-chips."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Sol & Måne Live Chip",
                        description = "Tydelige symboler for tændt/slukket med nedtælling."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Præcise AlarmManager-Skift",
                        description = "Øjeblikkelige faseskift uden negative timere."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Kompakte En-Linje Notifikationer",
                        description = "Klare 48t vandings- og vedligeholdelsesbeskeder."
                    )
                ),
                architecturalSummary = "Android 16 ProgressStyle • AlarmManager • Sol/Måne Chip"
            ),
            LocalizedReleaseStrings(
                version = "v1.4",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "Live Chip, DB-Eksport, Vedligeholdelsespause & Fasevælger",
                date = "Oktober 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Live Update Notifikation & Chip",
                        description = "Nedtælling i statuslinjen og på låseskærmen."
                    ),
                    LocalizedReleaseHighlight(
                        title = "JSON & CSV Database-Eksport",
                        description = "Fuld lokal backup via Android SAF."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Automatisk Vedligeholdelsespause",
                        description = "Pauser efter mørkefasen så du kan pleje planterne."
                    ),
                    LocalizedReleaseHighlight(
                        title = "48t Vandingspåmindelser",
                        description = "Lokal kontrol af tiden siden sidste vanding."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Dagsafgrænset Tidslinje",
                        description = "Fokus på dagens pleje med skift til fuld historik."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Sikker Vækstfasedialog",
                        description = "Forhindrer utilsigtede skift på plantekort."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Hybrid Substratvælger",
                        description = "Standardblandinger plus fri tekstindtastning."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Material 3 Tidsvælger",
                        description = "Moderne TimePicker til tændtidspunkt."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Interaktiv Vækstkurve",
                        description = "Graf over forløbne dage i Boksen."
                    )
                ),
                architecturalSummary = "Android 16 Live Updates • SAF Eksport • Vedligeholdelsespause • 48t Alarmer"
            ),
            LocalizedReleaseStrings(
                version = "v1.3",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "Privat Kamerasandkasse, 7-Dages Lås & M3 Expressive",
                date = "Oktober 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Privat Kamerahukommelse",
                        description = "Fotos gemmes udelukkende i appens private område."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Automatisk Room-Registrering",
                        description = "Fotos knyttes til dato, sort, fase og højde."
                    ),
                    LocalizedReleaseHighlight(
                        title = "7-Dages Milepælslås",
                        description = "Ugentlige sammenligninger efter første uge."
                    ),
                    LocalizedReleaseHighlight(
                        title = "M3 Expressive Redesign",
                        description = "Opdaterede Indstillinger og Boks."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Databevarelse ved Opdateringer",
                        description = "Dine egne planter bevares altid."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Udvidelig Kamera-FAB",
                        description = "Én knap til både kamera og vedhæftning."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Privatlivsharmonika",
                        description = "Foldbar oversigt direkte i Indstillinger."
                    )
                ),
                architecturalSummary = "Privat Sandkasse • 7-Dages Lås • Room Offline • M3 Expressive"
            ),
            LocalizedReleaseStrings(
                version = "v1.2",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "Botanisk Ikon, Fjedrende Navigation & Formularer",
                date = "Oktober 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Material Symbols Cannabis-ikon",
                        description = "Klar til Android 13+ tematikoner."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Fjedrende Bundmenu",
                        description = "Bløde animationer mellem 4 faner."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Hævede FAB-Knapper",
                        description = "Fri af navigationslinjen."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Finpudset Planteformular",
                        description = "2x2 vækstgitter og runde knapper."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Indbygget Ændringslog",
                        description = "Direkte adgang fra Indstillinger."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Notifikationsmotor & Temahukommelse",
                        description = "Husker mørk tilstand og Monet-farver."
                    )
                ),
                architecturalSummary = "Room SQLite • Material 3 Expressive • Nul Eksterne Afhængigheder"
            ),
            LocalizedReleaseStrings(
                version = "v1.0",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "Produktion & Expressive UI",
                date = "Oktober 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Interaktiv Fotoboks",
                        description = "7-dages før/efter-sammenligninger."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Systemur Lyscyklus-HUD",
                        description = "Live timere til 18/6, 12/12 og 20/4."
                    ),
                    LocalizedReleaseHighlight(
                        title = "GitHub Aktivitetsmatrix",
                        description = "Visuelle plejegitre."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Offline Tekstrapport",
                        description = "Del log som .txt uden sky."
                    )
                ),
                architecturalSummary = "100% Lokal • Ingen Sky • Material 3 Expressive"
            ),
            LocalizedReleaseStrings(
                version = "v0.9",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "Fotoperiode-Motor & Alarmer",
                date = "Oktober 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Cyklusskabeloner",
                        description = "Klar til Kimplanter, Veg, Blomstring og Auto."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Præcise Lokale Alarmer",
                        description = "Offline beskeder for vand og lys."
                    )
                ),
                architecturalSummary = "Synkroniseret med Android-systemuret."
            ),
            LocalizedReleaseStrings(
                version = "v0.8",
                badgeKind = ReleaseBadgeKind.FOUNDATION,
                releaseTitle = "Grundlag & Monet-Tema",
                date = "Oktober 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Svævende Bundbar",
                        description = "Ergonomisk enhåndsbetjening."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Dynamiske Farver & Mørkt Tema",
                        description = "Fuld støtte til Android 12+."
                    )
                ),
                architecturalSummary = "Kontrastflader • Ren Material 3 typografi."
            )
        )
    )
}
