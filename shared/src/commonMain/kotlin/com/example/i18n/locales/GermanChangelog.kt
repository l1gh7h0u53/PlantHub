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
 * German release history bundle lazily loaded when opening the changelog screen.
 *
 * Yes, even the historical release notes are translated across 28 languages because
 * half-measures stopped being an option three milestones ago.
 */
val GermanChangelog: ChangelogStrings by lazy {
    ChangelogStrings(
        screenTitle = "Versionshinweise",
        screenSubtitle = "Neuheiten und Verbesserungen in PlantHub",
        dialogTitle = "Änderungsprotokoll",
        dialogSubtitle = "Versionsverlauf & Architektur-Upgrades",
        closeButton = "Protokoll schließen",
        architectureHeader = "Architektur",
        statusCurrent = "AKTUELL",
        statusStable = "STABIL",
        statusFoundation = "BASIS",
        releases = listOf(
            LocalizedReleaseStrings(
                version = "v2.0.1",
                badgeKind = ReleaseBadgeKind.CURRENT,
                releaseTitle = "Automatischer Tablet- & Foldable-Modus, Scharnierschutz & Mehrspalten-Layout",
                date = "Dezember 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Automatische Adaptiv-Engine ohne Schalter",
                        description = "Gemeinsame AdaptiveWindowSpec-Engine mit Jetpack WindowManager WindowInfoTracker integriert, damit Compact-, Medium- (>= 600dp), Expanded- (>= 840dp), Book- und Tabletop-Layouts ganz ohne manuelle Einstellung umschalten."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Pflanzenflotte & Licht-Tracker nebeneinander",
                        description = "Pflanzenliste und Live-Licht-Tracker laufen auf großen Tablets und im Book-Modus parallel, doppelte Auswahlchips entfallen, mittlere Bildschirme zeigen 2 Spalten und der Tabletop-Modus teilt Tracker-Steuerung sauber über das Scharnier."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Mehrspaltiger Fototresor, Einstellungen & Sprachraster",
                        description = "Fototresor auf 2- und 3-Spalten-Raster inklusive paralleler Analyse erweitert, Einstellungen zweispaltig ausbalanciert sowie Sprachauswahl und Lightbox für breite Displays optimiert."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Scharniersichere Leiste, RTL-Spiegelung & Pillen-Umbruch",
                        description = "Schwebende Navigationsleiste verbreitert und um vertikale Faltachsen geteilt, Book-Bereiche für RTL mathematisch gespiegelt, FlowRow-Umbruch für Pillen in schmalen Spalten ergänzt und Onboarding sowie Biometrie vom Knick ferngehalten."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Fehlerbehebungen & Adaptive Test-Suite",
                        description = "Posture-Eigenschaftsfehler, verschachtelte Einstellungsblöcke und Book-Tab-Abstände behoben sowie durch Robolectric- und Unit-Tests in AdaptiveLayoutSpecTest abgesichert."
                    )
                ),
                architecturalSummary = "KMP AdaptiveWindowSpec • WindowInfoTracker Book & Tabletop • Parallele Flotte + Tracker • Mehrspaltiger Tresor & Settings • RTL-Scharnier • App-Version 2.0.1"
            ),
            LocalizedReleaseStrings(
                version = "v2.0.0",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "28-Sprachen-Lokalisierung, echtes RTL, Biometrie-Tresor & rahmenlose Pillen-UI",
                date = "Dezember 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Komplette Lokalisierung in 28 Sprachen",
                        description = "Alle Ansichten, Benachrichtigungen, Live-Chip, Tour, Datenschutz und Release-Notes in 28 Sprachen mit automatischer Gerätesprache, Sortierung und 0–9-Formaten."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Echtes End-to-End-RTL & Schreibschutz",
                        description = "Live-Synchronisation für Arabisch und Persisch, gespiegelte Photoperioden-Anzeigen und Tresor-Diagramme, Bidi-Isolation sowie einheitliches Wiedergabesymbol."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Biometrische App- & Fototresor-Sperre",
                        description = "Schützt Fototresor und gesamte App per Fingerabdruck, Gesichtserkennung oder Gerätecode inklusive Hintergrund-Sperre und FLAG_SECURE-Schutz."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Federnde Pillen-Auswahl ohne Außenrahmen",
                        description = "Die Schalter für Design, Monet, Warnungen und Live-Chip federn wie die untere Leiste und verzichten auf die äußere Kapsel-Umrandung für mehr Ruhe."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Stable-Bereinigung & automatische Berechtigung",
                        description = "Beta-Testalarme und Starter-Pflanzen entfernt für einen komplett leeren Neustart; Benachrichtigungsrechte werden beim Aktivieren automatisch angefragt."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Fehlerbehebungen, Kommentare & leise Extras",
                        description = "Datenbank-Teardown-Races und RTL-Diagramm-Klicks behoben, Code-Dokumentation ausgebaut und klammheimlich ein paar unangekündigte Geheimnisse versteckt."
                    )
                ),
                architecturalSummary = "28-Sprachen KMP i18n • Echtes RTL & Bidi • BiometricPrompt & FLAG_SECURE • Rahmenlose M3-Pillen • Leerer Erststart • App-Version 2.0.0"
            ),
            LocalizedReleaseStrings(
                version = "v1.9.0",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "Notfall-Pflanzenbearbeitung, Full-Stack-Performance & Stabilität",
                date = "November 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Notfall-Bearbeitung im Tracker",
                        description = "Der Teilen-Button wurde durch einen zweistufigen Material-3-Expressive-Dialog ersetzt, um Pflanzenname, Sorte und Tageszähler anzupassen, ohne Pflegeeinträge oder Fotos zu löschen."
                    ),
                    LocalizedReleaseHighlight(
                        title = "SQLite WAL & Gebündelte Wiederherstellung",
                        description = "Write-Ahead-Logging und In-Memory-Tempstore für Room aktiviert, JSON/CSV/ZIP-Importe in atomaren Transaktionen gebündelt und Backups über .tmp-Dateien abgesichert."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Bedarfsgesteuerter Ticker & Isolierte UI",
                        description = "Der 1-Sekunden-Ticker weckt bei ruhenden Gärten keine Coroutinen, Lichtzustände werden direkt berechnet und LivePhotoperiodSection getrennt neu gezeichnet."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Hintergrund-I/O & Skalierte Tresorfotos",
                        description = "Fotoimporte, Dateiprüfungen und Exporte auf Hintergrund-Dispatcher verlagert sowie Bildgrößen im Fototresor begrenzt."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Gecachte Formatierer & Canvas-Puffer",
                        description = "ThreadLocal-Datumsformatierer (NSDateFormatter unter iOS), fensterbegrenzte Heatmap-Berechnungen und wiederverwendete Canvas-Pfade."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Crashfixes & Diskreter Feinschliff",
                        description = "NoSuchMethodError-Absturz in den Einstellungen behoben, Layout verfeinert und still ein unangekündigtes kleines OS-bewusstes visuelles Geheimnis unter der Haube versteckt."
                    )
                ),
                architecturalSummary = "Notfall-Tracker-Edit • SQLite WAL & Batch-TX • Bedarfsgesteuerter Ticker • Skalierte Bilder • Gecachte Formatierer • v1.9.0"
            ),
            LocalizedReleaseStrings(
                version = "v1.8.0",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "KMP-Architektur, Sicherheitsaudit, MIT-Lizenz & Feinschliff",
                date = "Oktober 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Kotlin Multiplatform (KMP) & Compose Multiplatform Kern",
                        description = "Room SQLite (BundledSQLiteDriver), Domänenmodelle, Photoperioden-Engine und UI-Komponenten in :shared für Android, Desktop und iOS vereint."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Überarbeitete Tour & Saubere Ausrichtung",
                        description = "Tour mit klaren Aufzählungskarten und getrennten Bereichen für Kurzguide / Technische Details."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Technische Dokumentation im Code",
                        description = "Ausführliche KDoc-Hinweise zu 24h-Modulo-Timern, Epochenversatz und 48h-Indizes."
                    ),
                    LocalizedReleaseHighlight(
                        title = "100% Offline-Audit & MIT-Lizenz",
                        description = "Sicherheitsprüfung bestätigt null Netzwerkrechte, null Telemetrie und offizielle MIT-Lizenz."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Hoher Kontrast im Dunkelmodus & Monet",
                        description = "Kontraststarke Container (#261900 / #00210B) im Fototresor und bei Wachstumsstadien."
                    )
                ),
                architecturalSummary = "Kotlin Multiplatform • Room KMP • Neue Tour • Technische KDoc • AAA Monet Kontrast • v1.8.0"
            ),
            LocalizedReleaseStrings(
                version = "v1.7",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "Interaktive Tour, Einklappbarer Export-Hub & Kontrast-Upgrade",
                date = "Oktober 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "ZIP-Backup mit Originalfotos",
                        description = "Exportiere und restauriere die gesamte Datenbank samt unkomprimierten Fotos."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Universelle CSV-Erkennung",
                        description = "Erkennt eigenständige CSV-Tabellen und verknüpft sie sicher mit der Hauptpflanze."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Interaktives Start-Karussell",
                        description = "Geführte Einführung in Lichtzyklen, Pflege, Tresor und Backups, jederzeit abspielbar."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Sauberer Leerzustand beim Start",
                        description = "Keine vorab geladenen Beispielpflanzen beim Erststart."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Einklappbarer Export/Import-Hub",
                        description = "Manueller Export, ZIP-Sicherung und Wiederherstellung in einer Karte vereint."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Verfeinertes Pflanzenformular",
                        description = "Alphabetische Icons, segmentierte Substratliste und roter Pillen-Abbrechen-Button."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Dunkelmodus- & Monet-Lesbarkeit",
                        description = "Verbesserte Textkontraste in Navigationsleiste, Tresorkarten und Stadien-Dialog."
                    )
                ),
                architecturalSummary = "ZIP mit Originalfotos • CSV-Auto-Erkennung • Start-Tour • Export/Import-Hub • Hoher Kontrast"
            ),
            LocalizedReleaseStrings(
                version = "v1.6.1",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "JSON- & Multi-Tabellen-CSV-Import-Engine",
                date = "Oktober 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Manuelle Importleiste in Einstellungen",
                        description = "Direkte Pillen-Buttons für JSON- und CSV-Import."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Multi-Tabellen-CSV-Analyse",
                        description = "Erkennt # TABLE-Abschnitte sowie einfache Einzel-CSVs."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Flexible JSON-Schemas",
                        description = "Unterstützt verschiedene Schlüsselnamen und verschachtelte Strukturen."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Automatische Fremdschlüssel-Verknüpfung",
                        description = "Erhält alle Logs und Fotos durch Zuordnung zur ersten Pflanze."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Platzhalter für fehlende Fotos",
                        description = "Zeigt botanische Karten mit allen Metadaten auch ohne lokale Bilddatei."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Sicherheitsvorschau vor Import",
                        description = "Prüft Datensatzanzahlen vor dem Überschreiben der Datenbank."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Sofortige Historienansicht",
                        description = "Schaltet den Verlauf nach Import direkt auf alle Einträge um."
                    )
                ),
                architecturalSummary = "JSON & CSV Import • SAF Picker • ID-Neuzuordnung • Import-Vorschau"
            ),
            LocalizedReleaseStrings(
                version = "v1.6",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "M3 Expressive Button-Gruppen & Hintergrund-Ticker",
                date = "Oktober 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Verbundene M3-Button-Gruppen",
                        description = "Konturierte Segmente mit Form-Morphing beim Drücken und Auswählen."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Durchgehender Live-Chip-Dienst",
                        description = "LightCycleTickerService aktualisiert den Android-16-Countdown zuverlässig im Hintergrund."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Einheitliche Einstellungs-Gruppen",
                        description = "Alarme und Live-Chip als einheitliche Button-Gruppen gestaltet."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Kompakter Wachstumsphasen-Dialog",
                        description = "Einzeilige Pillenreihen mit Photoperioden-Abzeichen."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Ergonomische Pflegekacheln",
                        description = "Abgerundete Schnellaktionen mit kompakten Abständen."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Abgerundete Dialoge & Schaltflächen",
                        description = "Durchgehendes CircleShape-Design für alle Aktionsbuttons."
                    )
                ),
                architecturalSummary = "M3 Button-Gruppen • LightCycleTickerService • Abgerundete Dialoge"
            ),
            LocalizedReleaseStrings(
                version = "v1.5",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "Android 16 ProgressStyle & Exakte Alarm-Übergänge",
                date = "Oktober 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Wellenförmiger Android-16-Fortschritt",
                        description = "Notification.ProgressStyle (API 36) mit Phasensegmenten."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Material 3 Button-Gruppen",
                        description = "Theme und Monet als interaktive Gruppen."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Abgerundete Tracker-Steuerung",
                        description = "Pillenförmige Timer- und Matrix-Chips."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Sonne/Mond-Live-Chip mit Countdown",
                        description = "Klare Symbole für Tag- und Nachtphase in der Statusleiste."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Exakte AlarmManager-Wechsel",
                        description = "Präzise Phasenwechsel ohne negative Restzeiten."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Kompakte Einzeilen-Benachrichtigungen",
                        description = "Übersichtliche 48h-Gieß- und Pflegebenachrichtigungen."
                    )
                ),
                architecturalSummary = "Android 16 ProgressStyle • AlarmManager • Sonne/Mond-Chip"
            ),
            LocalizedReleaseStrings(
                version = "v1.4",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "Live-Chip, DB-Export, Wartungspause & Phasenwechsel",
                date = "Oktober 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Live-Update-Chip in der Statusleiste",
                        description = "Echtzeit-Countdown ohne Entsperren des Geräts."
                    ),
                    LocalizedReleaseHighlight(
                        title = "JSON- & CSV-Datenbankexport",
                        description = "Lokale Sicherung aller Tabellen via Android SAF."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Automatische Wartungspause",
                        description = "Pausiert am Ende der Dunkelphase für sichere Pflanzenpflege."
                    ),
                    LocalizedReleaseHighlight(
                        title = "48-Stunden-Gießerinnerung",
                        description = "Lokale Prüfung des Abstands seit der letzten Bewässerung."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Tagesgefilterter Verlauf",
                        description = "Standardmäßig Fokus auf heutige Pflegeaktionen."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Geschützter Phasen-Dialog",
                        description = "Verhindert versehentliches Umschalten auf Karten."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Hybrid-Substratauswahl",
                        description = "Vordefinierte Substrate plus freie Texteingabe."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Material 3 Zeitauswahl",
                        description = "Moderner TimePicker für die Einschaltzeit."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Wachstums-Kurve im Tresor",
                        description = "Interaktiver Verlauf vergangener Tage."
                    )
                ),
                architecturalSummary = "Android 16 Live Updates • SAF Export • Wartungspause • 48h-Erinnerung"
            ),
            LocalizedReleaseStrings(
                version = "v1.3",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "Private Kamera-Sandbox, 7-Tage-Sperre & M3 Expressive",
                date = "Oktober 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Private Kamera-Speicherung",
                        description = "Fotos bleiben strikt im internen App-Speicher."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Automatische Room-Registrierung",
                        description = "Verknüpft Fotos mit Datum, Sorte, Stadium und Höhe."
                    ),
                    LocalizedReleaseHighlight(
                        title = "7-Tage-Meilensteinsperre",
                        description = "Fokus auf wöchentliche Vergleichspunkte ab Tag 7."
                    ),
                    LocalizedReleaseHighlight(
                        title = "M3 Expressive Redesign",
                        description = "Einstellungen und Tresor komplett modernisiert."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Datenerhalt bei Updates",
                        description = "Benutzerpflanzen bleiben bei Aktualisierungen erhalten."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Schnellwahl-Kamera-FAB",
                        description = "Kombinierter Knopf für Aufnahme und Anhang."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Datenschutz-Akkordeon",
                        description = "Ausklappbare Übersicht direkt in den Einstellungen."
                    )
                ),
                architecturalSummary = "Private Sandbox • 7-Tage-Sperre • Room Offline • M3 Expressive"
            ),
            LocalizedReleaseStrings(
                version = "v1.2",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "Botanisches Icon, Federnde Navigation & Formulare",
                date = "Oktober 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Material-Symbols Cannabis-Icon",
                        description = "Vektoricon optimiert für Android 13+ Themed Icons."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Federnde Navigationsleiste",
                        description = "Flüssige Federphysik über 4 Tabs."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Erhöhte Aktionsbuttons",
                        description = "Kollisionsfreie Platzierung über der Leiste."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Optimiertes Pflanzenformular",
                        description = "Kompaktes 2x2-Raster und abgerundete Felder."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Integriertes Änderungsprotokoll",
                        description = "Direkt über die Einstellungen abrufbar."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Benachrichtigungs- & Theme-Speicherung",
                        description = "Persistente Theme- und Monet-Einstellungen."
                    )
                ),
                architecturalSummary = "Room SQLite • Material 3 Expressive • Null Abhängigkeiten"
            ),
            LocalizedReleaseStrings(
                version = "v1.0",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "Produktionsstart & Expressive UI",
                date = "Oktober 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Interaktiver Fototresor",
                        description = "7-Tage-Vorher/Nachher-Vergleiche."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Systemuhr-Lichtzyklus-HUD",
                        description = "Echtzeit-Anzeige für 18/6, 12/12 und 20/4."
                    ),
                    LocalizedReleaseHighlight(
                        title = "GitHub-Pflegematrix",
                        description = "Visuelle Aktivitätsgitter für tägliche Pflege."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Offline-Textbericht-Export",
                        description = "Berichte ohne Cloud als .txt teilen."
                    )
                ),
                architecturalSummary = "100% Lokal • Keine Cloud • Material 3 Expressive"
            ),
            LocalizedReleaseStrings(
                version = "v0.9",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "Photoperioden-Engine & Alarme",
                date = "Oktober 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Zyklus-Vorlagen",
                        description = "Vorkonfiguriert für Sämling, Wachstum, Blüte und Auto."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Präzise Lokale Alarme",
                        description = "Offline-Erinnerungen für Wasser und Lichtwechsel."
                    )
                ),
                architecturalSummary = "Synchronisiert mit der Android-Systemuhr."
            ),
            LocalizedReleaseStrings(
                version = "v0.8",
                badgeKind = ReleaseBadgeKind.FOUNDATION,
                releaseTitle = "Grundgerüst & Monet-Design",
                date = "Oktober 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Schwebende Navigationsleiste",
                        description = "Ergonomische Einhandbedienung."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Dynamische Farben & Dunkelmodus",
                        description = "Unterstützung für Hell, Dunkel und Android 12+."
                    )
                ),
                architecturalSummary = "Flache kontrastreiche Flächen • Klare Material-3-Typografie."
            )
        )
    )
}
