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
 * Dutch release history bundle lazily loaded when opening the changelog screen.
 *
 * Yes, even the historical release notes are translated across 28 languages because
 * half-measures stopped being an option three milestones ago.
 */
val DutchChangelog: ChangelogStrings by lazy {
    ChangelogStrings(
        screenTitle = "Releaseopmerkingen",
        screenSubtitle = "Nieuw en verbeterd in PlantHub",
        dialogTitle = "Versielogboek",
        dialogSubtitle = "Versiegeschiedenis & architectuurupgrades",
        closeButton = "Logboek Sluiten",
        architectureHeader = "Architectuur",
        statusCurrent = "HUIDIG",
        statusStable = "STABIEL",
        statusFoundation = "BASIS",
        releases = listOf(
            LocalizedReleaseStrings(
                version = "v2.0.1",
                badgeKind = ReleaseBadgeKind.CURRENT,
                releaseTitle = "Automatische Tablet- & Foldable-Modus, Scharnierveilig & Meerkoloms Indeling",
                date = "December 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Automatische Adaptieve Engine zonder Schakelaar",
                        description = "AdaptiveWindowSpec KMP-engine gekoppeld aan Jetpack WindowManager WindowInfoTracker zodat Compact-, Medium- (>= 600dp), Expanded- (>= 840dp), Book- en Tabletop-indelingen automatisch schakelen."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Plantenvloot & Lichttracker Naast Elkaar",
                        description = "Plaatst plantenlijst en lichttracker naast elkaar op tablets en Book-foldables, verbergt dubbele chips, toont 2 kolommen op Medium-schermen en splitst bediening netjes over Tabletop-vouwen."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Meerkoloms Fotokluis, Instellingen & Taalkiezer",
                        description = "Fotokluis uitgebreid naar 2- en 3-koloms rasters met brede analyseweergave, Instellingen verdeeld over twee kolommen en een meerkoloms taalkiezer."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Scharnierveilige Balk, RTL-Spiegeling & Pill-Terugloop",
                        description = "Zwevende onderbalk verbreed en gesplitst rond verticale scharnieren, Book-panelen wiskundig omgekeerd in RTL, FlowRow voor smalle knoppenrijen en vouwveilige tour en biometrische vergrendeling."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Bugfixes & AdaptiveLayoutSpecTest Suite",
                        description = "Posture-eigenschapsfouten, Instellingen-bloksluitingen en Book-marges hersteld en afgedekt met nieuwe Robolectric- en unit-tests."
                    )
                ),
                architecturalSummary = "KMP AdaptiveWindowSpec • WindowInfoTracker Book & Tabletop • Vloot + Tracker Naast Elkaar • Meerkoloms Kluis & Instellingen • RTL-Scharnier • Versie 2.0.1"
            ),
            LocalizedReleaseStrings(
                version = "v2.0.0",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "28 talen i18n, echte RTL, biometrische kluisvergrendeling & strakkere pill-knoppen",
                date = "December 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Volledige lokalisatie in 28 talen",
                        description = "Elke pagina, melding, Live Chip, rondleiding, privacytekst en changelog vertaald met automatische taaldetectie, actieve taalsortering en 0–9 datum-/decimaalnotatie."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Echte RTL-ondersteuning en cursieve bescherming",
                        description = "Live RTL- en OS-sync voor Arabisch en Perzisch, gespiegelde lichtmeters en kluisgrafieken, Bidi-isolatie en behoud van het universele afspeelicoon."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Biometrische app- en fotokluisbeveiliging",
                        description = "Beveilig de fotokluis en de hele app met vingerafdruk, gezichtsherkenning of pincode met automatische achtergrondvergrendeling en FLAG_SECURE-afscherming."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Verende pill-knoppen zonder buitenrand",
                        description = "Thema-, Monet-, meldings- en Live Chip-keuzes gebruiken ronde pillen met veerkrachtige animatie zonder buitenste kaderrand voor een rustiger ontwerp."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Stabiele opschoning & slimme rechten",
                        description = "Bèta-testmeldingen en startplanten verwijderd zodat nieuwe installaties leeg beginnen; meldingsrechten worden automatisch gevraagd bij inschakelen."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Bugfixes, documentatie & stille extra's",
                        description = "Database-afsluitraces en RTL-grafiektaps opgelost, codecommentaar uitgebreid en stilletjes een paar onbenoemde geheimpjes voor speurneuzen verstopt."
                    )
                ),
                architecturalSummary = "28-talige KMP i18n • Echte RTL & Bidi • BiometricPrompt & FLAG_SECURE • Randloze M3-pillen • Schone start • Appversie 2.0.0"
            ),
            LocalizedReleaseStrings(
                version = "v1.9.0",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "Noodbewerking, Volledige Prestaties & Stabiliteit",
                date = "November 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Noodbewerking in Tracker",
                        description = "Deelknop vervangen door een tweestaps Material 3 Expressive-bevestiging om Plantnaam, Soort en Dagteller aan te passen zonder logs of foto's te wissen."
                    ),
                    LocalizedReleaseHighlight(
                        title = "SQLite WAL & Gebundeld Herstel",
                        description = "Write-Ahead Logging en geheugenopslag voor Room ingeschakeld, JSON/CSV/ZIP-herstel in atomaire transacties verpakt en automatische back-ups via .tmp-bestanden beveiligd."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Zuinige Ticker & Geïsoleerde UI",
                        description = "De 1-seconde ticker wekt geen coroutines bij rustende tuinen en LivePhotoperiodSection isoleert UI-recomposities."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Achtergrond-I/O & Geschaalde Fotokluis",
                        description = "Foto-imports, bestandscontroles en exports naar achtergrond-dispatchers verplaatst met begrensde miniatuurdecodering."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Gecachete Formatters & Canvas-Buffers",
                        description = "ThreadLocal-datumformatters (NSDateFormatter op iOS), vensterbegrensde heatmaps en hergebruikte Canvas-padbuffers."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Crashfixes & Stille Afwerking",
                        description = "FlowRow NoSuchMethodError-crash in Instellingen opgelost, lay-out verfijnd en stil een onaangekondigd klein OS-bewust visueel geheimpje onder de motorkap verstopt."
                    )
                ),
                architecturalSummary = "Noodbewerking • SQLite WAL & Batch-TX • Zuinige Ticker • Geschaalde Decodering • Gecachete Formatters • v1.9.0"
            ),
            LocalizedReleaseStrings(
                version = "v1.8.0",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "KMP-Architectuur, Beveiligingsaudit, MIT-Licentie & Afwerking",
                date = "Oktober 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Kotlin Multiplatform (KMP) & Compose Multiplatform Kern",
                        description = "Room SQLite (BundledSQLiteDriver), modellen en gedeelde UI verplaatst naar :shared voor Android, Desktop en iOS."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Vernieuwde Rondleiding & Strakke Uitlijning",
                        description = "Rondleiding herschreven met heldere opsommingskaarten en gescheiden secties voor Eenvoudige Gids en Technische Details."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Technische Documentatie in Code",
                        description = "Uitgebreide KDoc over 24u-modulo timers, tijdverschuiving en 48u-indexqueries."
                    ),
                    LocalizedReleaseHighlight(
                        title = "100% Offline Audit & MIT-Licentie",
                        description = "Beveiligingsaudit bevestigt nul netwerkrechten, nul telemetrie en officiële MIT-licentie."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Hoog Contrast Donkere Modus & Monet",
                        description = "Heldere containers met donkere tekst (#261900 / #00210B) in Fotokluis en groeifasen."
                    )
                ),
                architecturalSummary = "Kotlin Multiplatform • Room KMP • Vernieuwde Rondleiding • Technische KDoc • Monet AAA Contrast • v1.8.0"
            ),
            LocalizedReleaseStrings(
                version = "v1.7",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "Interactieve Tour, Inklapbare Export-Hub & Contrastverbetering",
                date = "Oktober 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Volledig ZIP-pakket met HD-Foto's",
                        description = "Exporteer en herstel de database inclusief originele foto's in één draagbaar .zip-bestand."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Universele CSV-Detectie",
                        description = "Herkent losse CSV-tabellen en koppelt automatisch aan de hoofdplant."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Interactieve Startcarrousel",
                        description = "Begeleide tour die altijd opnieuw af te spelen is vanuit Instellingen."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Schone Start zonder Voorbeeldplanten",
                        description = "Schone begintoestand met centrale knop om je eerste plant toe te voegen."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Inklapbare Export/Import-Hub",
                        description = "Alle back-upopties gebundeld in één geanimeerde kaart."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Verbeterd Plantprofielformulier",
                        description = "Alfabetische iconen, gesegmenteerde substraatlijst en rode pilvormige Annuleerknop."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Leesbaarheid in Donker Thema & Monet",
                        description = "Verhoogd tekstcontrast in navigatiebalk, Fotokluis en groeifasedialoog."
                    )
                ),
                architecturalSummary = "ZIP met HD-Foto's • CSV Auto-Detectie • Tourcarrousel • Inklapbare Hub • Hoog Contrast"
            ),
            LocalizedReleaseStrings(
                version = "v1.6.1",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "JSON- & Multi-Tabel CSV-Importengine",
                date = "Oktober 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Handmatige Importknoppen",
                        description = "Directe knoppen voor JSON Importeren en CSV Importeren in Instellingen."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Multi-Tabel CSV-Parser",
                        description = "Herkent # TABLE-secties en enkelvoudige CSV-bestanden."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Flexibele JSON-Schema's",
                        description = "Ondersteunt alternatieve sleutelnamen en geneste structuren."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Automatische Plant-ID Koppeling",
                        description = "Behoudt 100% van logs en foto's door koppeling aan de eerste plant."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Veerkrachtige Foto-Placeholders",
                        description = "Toont volledige botanische kaarten als het originele beeldbestand ontbreekt."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Veilige Importvoorvertoning",
                        description = "Toont exacte aantallen vóór het overschrijven van de database."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Directe Historieweergave",
                        description = "Schakelt na import direct naar alle historie."
                    )
                ),
                architecturalSummary = "JSON & CSV Import • SAF Picker • ID-Herkoppeling • Importvoorvertoning"
            ),
            LocalizedReleaseStrings(
                version = "v1.6",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "M3 Expressive Knoppengroepen & Achtergrond-Ticker",
                date = "Oktober 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "M3 Expressive Verbonden Knoppengroepen",
                        description = "Omlijnde segmenten met geanimeerde vormverandering bij selectie."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Continue Live-Chip Service",
                        description = "LightCycleTickerService houdt de Android 16-aftelling op de achtergrond actueel."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Uniforme Instellingen-Groepen",
                        description = "Meldingen en Live Chip omgezet naar verbonden knoppengroepen."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Compacte Groeifasekiezer",
                        description = "Compacte rijen met fotoperiode-badges."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Afgeronde Snelle Verzorging",
                        description = "Ergonomische actiekaarten met 24dp/26dp ronding."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Ronde Dialogen & Knoppen",
                        description = "Consistente CircleShape-stijl door de hele app."
                    )
                ),
                architecturalSummary = "M3 Knoppengroepen • LightCycleTickerService • Ronde Dialogen"
            ),
            LocalizedReleaseStrings(
                version = "v1.5",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "Android 16 ProgressStyle & Exacte Alarmen",
                date = "Oktober 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Android 16 Golf-Voortgangsstijl",
                        description = "Notification.ProgressStyle (API 36) met fasesegmenten."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Material 3 Knoppengroepen",
                        description = "Thema en Monet als interactieve groepen."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Volledig Afgeronde Tracker",
                        description = "Pilvormige timerknoppen en matrixchips."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Zon/Maan Live Chip",
                        description = "Duidelijke symbolen voor licht aan/uit met afteltimer."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Exacte AlarmManager Wissels",
                        description = "Directe fasewissel zonder negatieve tellers."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Compacte Eenregelige Meldingen",
                        description = "Overzichtelijke 48u-water- en onderhoudsmeldingen."
                    )
                ),
                architecturalSummary = "Android 16 ProgressStyle • AlarmManager • Zon/Maan Chip"
            ),
            LocalizedReleaseStrings(
                version = "v1.4",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "Live Chip, DB-Export, Onderhoudspauze & Fasekiezer",
                date = "Oktober 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Live Update Statuschip",
                        description = "Realtime aftelling in statusbalk en vergrendelscherm."
                    ),
                    LocalizedReleaseHighlight(
                        title = "JSON & CSV Database-Export",
                        description = "Lokale back-ups via Android SAF."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Automatische Onderhoudspauze",
                        description = "Pauzeert na donkerfase voor rustige plantverzorging."
                    ),
                    LocalizedReleaseHighlight(
                        title = "48u Watermeldingen",
                        description = "Waarschuwing twee dagen na de laatste watergift."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Dagtijdlijn in Tracker",
                        description = "Fokus op vandaag met schakelaar voor volledige historie."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Veilige Groeifasedialoog",
                        description = "Voorkomt per ongeluk aanpassen op kaartjes."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Hybride Substraatkiezer",
                        description = "Standaardsubstraten plus vrije invoer."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Material 3 Tijdkiezer",
                        description = "Moderne TimePicker voor inschakeltijd."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Interactieve Groeicurve",
                        description = "Grafiek van verstreken dagen in de Kluis."
                    )
                ),
                architecturalSummary = "Android 16 Live Updates • SAF Export • Onderhoudspauze • 48u Meldingen"
            ),
            LocalizedReleaseStrings(
                version = "v1.3",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "Privé Camera Sandbox, 7-Dagen Slot & M3 Expressive",
                date = "Oktober 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Privé Camera-opslag",
                        description = "Foto's blijven strikt binnen de app-sandbox."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Automatische Room-Opslag",
                        description = "Foto's gekoppeld aan datum, soort, fase en hoogte."
                    ),
                    LocalizedReleaseHighlight(
                        title = "7-Dagen Mijlpaalvergelijking",
                        description = "Focus op wekelijkse mijlpalen vanaf dag 7."
                    ),
                    LocalizedReleaseHighlight(
                        title = "M3 Expressive Herontwerp",
                        description = "Vernieuwde Instellingen en Kluis."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Gegevensbehoud bij Updates",
                        description = "Eigen planten blijven altijd bewaard."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Speed-Dial Camera FAB",
                        description = "Één knop voor fotograferen of bijvoegen."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Uitklapbare Privacyverklaring",
                        description = "Compact overzicht in Instellingen plus volledig venster."
                    )
                ),
                architecturalSummary = "Privé Sandbox • 7-Dagen Slot • Room Offline • M3 Expressive"
            ),
            LocalizedReleaseStrings(
                version = "v1.2",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "Botanisch Icoon, Vloeiende Navigatie & Formulieren",
                date = "Oktober 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Material Symbols Cannabis-icoon",
                        description = "Geschikt voor Android 13+ Themed Icons."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Verende Navigatiebalk",
                        description = "Soepele fysica over 4 tabbladen."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Verhoogde FAB-Knoppen",
                        description = "Botsingsvrij boven de navigatiebalk."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Verfijnd Plantformulier",
                        description = "2x2 groeifaseraster en ronde knoppen."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Geïntegreerde Changelog",
                        description = "Direct toegankelijk vanuit Instellingen."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Meldingsengine & Thema-opslag",
                        description = "Donkere modus en Monet worden onthouden."
                    )
                ),
                architecturalSummary = "Room SQLite • Material 3 Expressive • Nul Externe Afhankelijkheden"
            ),
            LocalizedReleaseStrings(
                version = "v1.0",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "Productielancering & Expressive UI",
                date = "Oktober 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Interactieve Fotokluis",
                        description = "7-daagse voor/na-vergelijkingen."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Systeemklok Licht-HUD",
                        description = "Realtime timers voor 18/6, 12/12 en 20/4."
                    ),
                    LocalizedReleaseHighlight(
                        title = "GitHub Activiteitsmatrix",
                        description = "Visuele verzorgingsrasters."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Offline Tekstrapport",
                        description = "Deel logs als .txt zonder cloud."
                    )
                ),
                architecturalSummary = "100% Lokaal • Geen Cloud • Material 3 Expressive"
            ),
            LocalizedReleaseStrings(
                version = "v0.9",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "Fotoperiode-Engine & Alarmen",
                date = "Oktober 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Cycluspresets",
                        description = "Klaar voor Zaailing, Groei, Bloei en Auto."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Nauwkeurige Lokale Alarmen",
                        description = "Offline meldingen voor water en licht."
                    )
                ),
                architecturalSummary = "Gesynchroniseerd met de Android-systeemklok."
            ),
            LocalizedReleaseStrings(
                version = "v0.8",
                badgeKind = ReleaseBadgeKind.FOUNDATION,
                releaseTitle = "Basis & Monet-Thema",
                date = "Oktober 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Zwevende Navigatiebalk",
                        description = "Comfortabel met één hand te bedienen."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Dynamische Kleuren & Donkere Modus",
                        description = "Volledige ondersteuning voor Android 12+."
                    )
                ),
                architecturalSummary = "Contrastrijke vlakken • Schone Material 3-typografie."
            )
        )
    )
}
