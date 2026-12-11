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
 * Norwegian release history bundle lazily loaded when opening the changelog screen.
 *
 * Yes, even the historical release notes are translated across 28 languages because
 * half-measures stopped being an option three milestones ago.
 */
val NorwegianChangelog: ChangelogStrings by lazy {
    ChangelogStrings(
        screenTitle = "Utgivelsesnotater",
        screenSubtitle = "Nytt og forbedret i PlantHub",
        dialogTitle = "Endringslogg",
        dialogSubtitle = "Versjonshistorikk & arkitekturoppgraderinger",
        closeButton = "Lukk Logg",
        architectureHeader = "Arkitektur",
        statusCurrent = "GJELDENDE",
        statusStable = "STABIL",
        statusFoundation = "GRUNNLAG",
        releases = listOf(
            LocalizedReleaseStrings(
                version = "v2.0.1",
                badgeKind = ReleaseBadgeKind.CURRENT,
                releaseTitle = "Automatisk nettbrett- og brettemodus, hengselsikre paneler og flerkolonne-polering",
                date = "Desember 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Adaptiv brytningspunkt- og brettemotor uten bryter",
                        description = "La til en delt beholderbevisst AdaptiveWindowSpec-motor kombinert med Jetpack WindowManager WindowInfoTracker slik at Compact-, Medium- (>= 600dp), Expanded- (>= 840dp), Book- og Tabletop-oppsett aktiveres automatisk uten manuelle valg."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Side-ved-side planteflåte og live lysmåler",
                        description = "Koblet planteflåten side ved side med live lysmåler på Expanded-nettbrett og Book-brettetelefoner, skjulte dupliserte velgerbrikker i topanelmodus, la til 2-kolonners Medium-rader og delte måleren rent over Tabletop-brett."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Flerkolonne bildehvelv, innstillinger og språkrutenett",
                        description = "Oppgraderte bildehvelvet til responsive 2- og 3-kolonners rutenett med side-ved-side Expanded-analyse, ordnet innstillinger i to balanserte kolonner og utvidet språkvelgerrutenettet og Lightbox-rammene."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Hengselsikker navigasjon, RTL-vending og pilleflyt",
                        description = "Utvidet den svevende bunnlinjen med fanedeling over vertikale bretter, speilvendte fysiske Book Start/Slutt-paneler automatisk i RTL, la til FlowRow-reserve for smale pillegrupper og holdt oppstart og biometrisk lås klar av bretten."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Adaptive feilrettinger og testpakke",
                        description = "Rettet egenskapsavvik for AdaptiveWindowSpec-posture, lambda-blokker i innstillinger og faneavstand over Book-hengslet, verifisert med nye Robolectric- og enhetstester i AdaptiveLayoutSpecTest."
                    )
                ),
                architecturalSummary = "KMP AdaptiveWindowSpec • WindowInfoTracker Book & Tabletop • Side-ved-side Flåte + Måler • Flerkolonne Hvelv & Innstillinger • RTL-hengselvending • Appversjon 2.0.1"
            ),
            LocalizedReleaseStrings(
                version = "v2.0.0",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "28-språklig lokalisering, ekte RTL, biometrisk hvelvlås og renere pilleknapper",
                date = "Desember 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Full lokalisering på 28 språk",
                        description = "Alle skjermer, varsler, live-chip, omvisning, personvern og endringslogg oversatt til 28 språk med automatisk enhetsspråk, sortering og 0–9-formatering."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Ekte RTL-støtte og beskyttelse av sammenhengende skrift",
                        description = "Sanntids RTL-synk for arabisk og persisk, speilede lysmålere og hvelvgrafer, Bidi-isolering av blandede verdier og universelt avspillingsikon."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Biometrisk app- og bildehvelvlås",
                        description = "Beskytt bildehvelvet og hele appen med fingeravtrykk, ansiktsgjenkjenning eller enhetskode, automatisk bakgrunnslås og FLAG_SECURE-skjermbeskyttelse."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Sprettende pilleknapper uten ytre ramme",
                        description = "Valgene for tema, Monet, varsler og live-chip har fått fjærende pilleform med fargeovergang uten ytre innramming for et ryddigere uttrykk."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Stabil opprydding og automatiske tillatelser",
                        description = "Beta-testvarsler og startplanter er fjernet for en helt tom start, og varseltillatelse bes om automatisk når varsler aktiveres."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Feilrettinger, dokumentasjon og stille hemmeligheter",
                        description = "Rettet database-nedstengningskappløp og RTL-diagramklikk, utvidet kodekommentarer og gjemt unna et par diskrete hemmeligheter for nysgjerrige."
                    )
                ),
                architecturalSummary = "28-språks KMP i18n • Ekte RTL & Bidi • BiometricPrompt & FLAG_SECURE • Rammefrie M3-piller • Ren oppstart • Appversjon 2.0.0"
            ),
            LocalizedReleaseStrings(
                version = "v1.9.0",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "Nødredigering, Full Ytelse & Stabilitet",
                date = "November 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Nødredigering i Sporing",
                        description = "Erstattet Del-knappen med en to-trinns Material 3 Expressive-bekreftelse for å rette Plantenavn, Sort og Dagteller uten å slette logger eller bilder."
                    ),
                    LocalizedReleaseHighlight(
                        title = "SQLite WAL & Samlet Gjenoppretting",
                        description = "Aktiverte Write-Ahead Logging og minnelager for Room, atomiske JSON/CSV/ZIP-transaksjoner og .tmp-sikrede autobackuper."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Behovsstyrt Ticker & Isolert UI",
                        description = "1-sekunds ticker vekker null coroutines for inaktive hager, og LivePhotoperiodSection isolerer UI-oppdateringer."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Bakgrunns-I/O & Skalerte Hvelvbilder",
                        description = "Flyttet bildeimport, filsjekk og eksport til bakgrunnstråder med skalert miniatyrdekoding."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Bufrede Formateringer & Canvas-Buffere",
                        description = "ThreadLocal datoformateringer (NSDateFormatter på iOS), vindusavgrenset heatmap og gjenbrukte Canvas-buffere."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Krasjfiks & Diskret Finpuss",
                        description = "Rettet FlowRow NoSuchMethodError i Innstillinger, finpusset layout og gjemte stille en liten uanmeldt OS-bevisst visuell hemmelighet under panseret."
                    )
                ),
                architecturalSummary = "Nødredigering • SQLite WAL & Batch-TX • Behovsstyrt Ticker • Skalert Coil • Bufrede Formateringer • v1.9.0"
            ),
            LocalizedReleaseStrings(
                version = "v1.8.0",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "KMP-Arkitektur, Sikkerhetsrevisjon, MIT-Lisens & Finpuss",
                date = "Oktober 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Kotlin Multiplatform (KMP) & Compose Multiplatform Kjerne",
                        description = "Room SQLite (BundledSQLiteDriver), modeller og delt UI flyttet til :shared for Android, Desktop og iOS."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Redesignet Tur & Ren Justering",
                        description = "Guidet tur med tydelige punktkort og adskilte seksjoner for Enkel Guide og Tekniske Detaljer."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Teknisk Dokumentasjon i Koden",
                        description = "Utførlige KDoc-noter om 24t modulo-timere, epokeforskyvning og 48t indeksoppslag."
                    ),
                    LocalizedReleaseHighlight(
                        title = "100% Offline Revisjon & MIT-Lisens",
                        description = "Sikkerhetsgjennomgang bekrefter null nettverkstillatelser, null telemetri og MIT-lisens."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Høy Kontrast i Mørk Modus & Monet",
                        description = "Tydelige beholdere med mørk kontrasttekst (#261900 / #00210B) i Bildehvelvet og vekstfaser."
                    )
                ),
                architecturalSummary = "Kotlin Multiplatform • Room KMP • Redesignet Tur • Teknisk KDoc • AAA Monet Kontrast • v1.8.0"
            ),
            LocalizedReleaseStrings(
                version = "v1.7",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "Interaktiv Tur, Sammenleggbar Eksport-Hub & Kontrast",
                date = "Oktober 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Komplett ZIP-Backup med HD-Bilder",
                        description = "Eksporter og gjenopprett hele databasen med originale bilder."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Universell CSV-Deteksjon",
                        description = "Gjenkjenner frittstående CSV-tabeller og kobler dem automatisk."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Interaktiv Oppstartskarusell",
                        description = "Guidet tur som kan spilles av på nytt fra Innstillinger."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Ren Hage ved Første Oppstart",
                        description = "Ingen forhåndslastede eksempelplanter ved oppstart."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Sammenleggbar Eksport/Import-Hub",
                        description = "All backup og gjenoppretting samlet i ett animert kort."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Forbedret Planteformular",
                        description = "Alfabetiske ikoner, segmentert substratliste og rød Avbryt-pille."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Forbedret Mørk & Monet-Lesbarhet",
                        description = "Sterkere tekstkontrast på tvers av navigasjonslinje og Hvelv."
                    )
                ),
                architecturalSummary = "ZIP med HD-Bilder • Auto-CSV • Tur-Karusell • Sammenleggbar Hub • Høy Kontrast"
            ),
            LocalizedReleaseStrings(
                version = "v1.6.1",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "JSON- & Multi-Tabell CSV-Importmotor",
                date = "Oktober 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Manuell Importrad i Innstillinger",
                        description = "Knapper for Importer JSON og Importer CSV."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Multi-Tabell CSV-Parser",
                        description = "Leser # TABLE-seksjoner og enkle CSV-filer."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Fleksible JSON-Skjemaer",
                        description = "Håndterer alternative nøkler og nøstede objekter."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Automatisk Fremmednøkkel-Kobling",
                        description = "Bevarer 100% av logger og bilder ved gjenoppretting."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Robuste Bilde-Plassholdere",
                        description = "Viser komplette botaniske kort selv uten lokal bildefil."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Sikker Forhåndsvisning før Gjenoppretting",
                        description = "Viser eksakt antall oppføringer før databasen erstattes."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Umiddelbar Full Historikk",
                        description = "Bytter automatisk til all historikk etter import."
                    )
                ),
                architecturalSummary = "JSON & CSV Import • SAF Velger • ID-Kobling • Forhåndsvisning"
            ),
            LocalizedReleaseStrings(
                version = "v1.6",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "M3 Expressive Knappgrupper & Bakgrunns-Ticker",
                date = "Oktober 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Tilkoblede M3 Expressive Knappgrupper",
                        description = "Omrissede segmenter med animert formendring."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Kontinuerlig Live-Chip Tjeneste",
                        description = "LightCycleTickerService holder Android 16-nedtellingen oppdatert."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Enhetlige Innstillingsgrupper",
                        description = "Varsler og live chip samlet i knappgrupper."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Kompakt Fasevelger",
                        description = "Ryddige pillerader med fotoperiode-merker."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Avrundede Pleiefelter",
                        description = "Ergonomiske 24dp/26dp avrundede hurtighandlinger."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Avrundede Dialoger & Knapper",
                        description = "Gjennomført CircleShape i hele appen."
                    )
                ),
                architecturalSummary = "M3 Knappgrupper • LightCycleTickerService • Avrundede Dialoger"
            ),
            LocalizedReleaseStrings(
                version = "v1.5",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "Android 16 ProgressStyle & Nøyaktige Alarmer",
                date = "Oktober 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Bølget Android 16 ProgressStyle",
                        description = "Notification.ProgressStyle (API 36) med fasesegmenter."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Material 3 Knappgrupper",
                        description = "Tema og Monet med interaktiv bevegelsesfysikk."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Avrundet Sporingskontroll",
                        description = "Pilleformede timerknapper og matrisebrikker."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Sol & Måne Live Chip",
                        description = "Tydelige symboler for på/av med nedtelling."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Nøyaktige AlarmManager-Skift",
                        description = "Umiddelbare faseskift uten negative timere."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Kompakte Enlinje Varsler",
                        description = "Klare 48t vannings- og vedlikeholdsvarsler."
                    )
                ),
                architecturalSummary = "Android 16 ProgressStyle • AlarmManager • Sol/Måne Chip"
            ),
            LocalizedReleaseStrings(
                version = "v1.4",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "Live Chip, DB-Eksport, Vedlikeholdspause & Fasevelger",
                date = "Oktober 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Live Update Varsel & Chip",
                        description = "Sanntids nedtelling i statuslinjen og på låseskjerm."
                    ),
                    LocalizedReleaseHighlight(
                        title = "JSON & CSV Database-Eksport",
                        description = "Full lokal backup via Android SAF."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Automatisk Vedlikeholdspause",
                        description = "Pauser etter mørkefasen slik at du kan pleie plantene."
                    ),
                    LocalizedReleaseHighlight(
                        title = "48t Vanningsvarsler",
                        description = "Lokal kontroll av tiden siden siste vanning."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Dagsavgrenset Tidslinje",
                        description = "Fokus på dagens pleie med valg for full historikk."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Sikker Vekstfasedialog",
                        description = "Hindrer utilsiktede endringer på plantekort."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Hybrid Substratvelger",
                        description = "Standardblandinger pluss fri tekstinntasting."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Material 3 Tidsvelger",
                        description = "Moderne TimePicker for påslagstidspunkt."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Interaktiv Vekstkurve",
                        description = "Graf over forløpte dager i Hvelvet."
                    )
                ),
                architecturalSummary = "Android 16 Live Updates • SAF Eksport • Vedlikeholdspause • 48t Varsler"
            ),
            LocalizedReleaseStrings(
                version = "v1.3",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "Privat Kamerasandkasse, 7-Dagers Lås & M3 Expressive",
                date = "Oktober 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Privat Kameralagring",
                        description = "Bilder lagres utelukkende i appens private område."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Automatisk Room-Registrering",
                        description = "Bilder knyttes til dato, sort, fase og høyde."
                    ),
                    LocalizedReleaseHighlight(
                        title = "7-Dagers Milepælslås",
                        description = "Ukentlige sammenligninger etter første uke."
                    ),
                    LocalizedReleaseHighlight(
                        title = "M3 Expressive Redesign",
                        description = "Oppdaterte Innstillinger og Hvelv."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Databevaring ved Oppdateringer",
                        description = "Egne planter bevares alltid."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Utvidbar Kamera-FAB",
                        description = "Én knapp for både kamera og vedlegg."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Personvern-Trekkspill",
                        description = "Utvidbar oversikt direkte i Innstillinger."
                    )
                ),
                architecturalSummary = "Privat Sandkasse • 7-Dagers Lås • Room Offline • M3 Expressive"
            ),
            LocalizedReleaseStrings(
                version = "v1.2",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "Botanisk Ikon, Spenstig Navigasjon & Skjemaer",
                date = "Oktober 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Material Symbols Cannabis-ikon",
                        description = "Klar for Android 13+ temaikoner."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Spenstig Bunnmeny",
                        description = "Myke animasjoner mellom 4 faner."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Hevede FAB-Knapper",
                        description = "Fri fra navigasjonslinjen."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Finpusset Planteskjema",
                        description = "2x2 vekstrutenett og runde knapper."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Innebygd Endringslogg",
                        description = "Direkte tilgang fra Innstillinger."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Varslingsmotor & Temahukommelse",
                        description = "Husker mørk modus og Monet-farger."
                    )
                ),
                architecturalSummary = "Room SQLite • Material 3 Expressive • Null Eksterne Avhengigheter"
            ),
            LocalizedReleaseStrings(
                version = "v1.0",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "Produksjon & Expressive UI",
                date = "Oktober 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Interaktivt Bildehvelv",
                        description = "7-dagers før/etter-sammenligninger."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Systemklokke Lyssyklus-HUD",
                        description = "Live timere for 18/6, 12/12 og 20/4."
                    ),
                    LocalizedReleaseHighlight(
                        title = "GitHub Aktivitetsmatrise",
                        description = "Visuelle pleierutenett."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Offline Tekstrapport",
                        description = "Del logg som .txt uten sky."
                    )
                ),
                architecturalSummary = "100% Lokal • Ingen Sky • Material 3 Expressive"
            ),
            LocalizedReleaseStrings(
                version = "v0.9",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "Fotoperiode-Motor & Varsler",
                date = "Oktober 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Syklusmaler",
                        description = "Klar for Spire, Veg, Blomstring og Auto."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Nøyaktige Lokale Alarmer",
                        description = "Offline varsler for vann og lys."
                    )
                ),
                architecturalSummary = "Synkronisert med Android-systemklokken."
            ),
            LocalizedReleaseStrings(
                version = "v0.8",
                badgeKind = ReleaseBadgeKind.FOUNDATION,
                releaseTitle = "Grunnlag & Monet-Tema",
                date = "Oktober 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Svevende Bunnlinje",
                        description = "Ergonomisk enhåndsbruk."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Dynamiske Farger & Mørkt Tema",
                        description = "Full støtte for Android 12+."
                    )
                ),
                architecturalSummary = "Kontrastflater • Ren Material 3 typografi."
            )
        )
    )
}
