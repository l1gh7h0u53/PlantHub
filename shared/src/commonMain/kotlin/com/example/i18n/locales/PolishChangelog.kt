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
 * Polish release history bundle lazily loaded when opening the changelog screen.
 *
 * Yes, even the historical release notes are translated across 28 languages because
 * half-measures stopped being an option three milestones ago.
 */
val PolishChangelog: ChangelogStrings by lazy {
    ChangelogStrings(
        screenTitle = "Informacje o Wydaniu",
        screenSubtitle = "Nowości i ulepszenia w PlantHub",
        dialogTitle = "Dziennik Zmian",
        dialogSubtitle = "Historia wersji i zmiany architektoniczne",
        closeButton = "Zamknij Dziennik",
        architectureHeader = "Architektura",
        statusCurrent = "AKTUALNA",
        statusStable = "STABILNA",
        statusFoundation = "BAZA",
        releases = listOf(
            LocalizedReleaseStrings(
                version = "v2.0.1",
                badgeKind = ReleaseBadgeKind.CURRENT,
                releaseTitle = "Automatyczny tryb tabletowy i składany, panele omijające zawias oraz układ wielokolumnowy",
                date = "Grudzień 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Adaptacyjny silnik progów i pozycji bez przełącznika",
                        description = "Dodano współdzielony silnik AdaptiveWindowSpec świadomy kontenera wraz z Jetpack WindowManager WindowInfoTracker, dzięki czemu układy Compact, Medium (>= 600dp), Expanded (>= 840dp), Book i Tabletop włączają się automatycznie bez ręcznych opcji."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Flota roślin i licznik światła obok siebie",
                        description = "Zestawiono flotę roślin obok licznika światła na tabletach Expanded i składakach Book, ukryto zdublowane chipy wyboru w trybie dwupanelowym, dodano 2-kolumnowe wiersze Medium i czysty podział nad zgięciem Tabletop."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Wielokolumnowy skarbiec zdjęć, ustawienia i siatka języków",
                        description = "Rozbudowano skarbiec zdjęć do responsywnych siatek 2- i 3-kolumnowych z boczną analityką Expanded, ułożono ustawienia w dwóch równych kolumnach oraz poszerzono siatkę wyboru języka i granice Lightboxa."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Nawigacja omijająca zawias, odwrócenie RTL i zawijanie pigułek",
                        description = "Poszerzono pływający dolny pasek z podziałem kart nad pionowym zgięciem, fizyczne panele Book Start/End odwracają się automatycznie w RTL, dodano układ FlowRow dla wąskich grup pigułek, a ekran powitalny i blokada biometryczna omijają zagięcie."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Poprawki adaptacyjne i zestaw testów weryfikacyjnych",
                        description = "Naprawiono niezgodności właściwości pozycji AdaptiveWindowSpec, domknięcia bloków lambda w ustawieniach i odstępy kart przy zawiasie Book, poparte nowymi testami Robolectric oraz jednostkowymi w AdaptiveLayoutSpecTest."
                    )
                ),
                architecturalSummary = "KMP AdaptiveWindowSpec • WindowInfoTracker Book & Tabletop • Flota + Licznik obok siebie • Wielokolumnowy Skarbiec & Ustawienia • Odwrócenie zawiasu RTL • Wersja 2.0.1"
            ),
            LocalizedReleaseStrings(
                version = "v2.0.0",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "Lokalizacja w 28 językach, prawdziwe RTL, blokada biometryczna i pigułki bez ramki",
                date = "Grudzień 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Pełna lokalizacja w 28 językach",
                        description = "Wszystkie ekrany, powiadomienia, kafelek na żywo, przewodnik, prywatność i dziennik zmian w 28 językach z autowykrywaniem, sortowaniem lokalnym i cyframi 0–9."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Prawdziwe RTL i ochrona pisma łączonego",
                        description = "Bieżąca synchronizacja RTL dla arabskiego i perskiego, lustrzane wskaźniki i wykresy skarbca, izolacja Bidi oraz uniwersalna ikona odtwarzania."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Biometryczna blokada aplikacji i skarbca",
                        description = "Ochrona skarbca zdjęć i całej aplikacji odciskiem palca, twarzą lub PIN-em urządzenia z auto-blokadą w tle i osłoną ekranu FLAG_SECURE."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Sprężyste pigułki ustawień bez zewnętrznej ramki",
                        description = "Przełączniki motywu, Monet, powiadomień i kafelka zyskały pełny kształt pigułki z animacją sprężynową i usuniętą zewnętrzną obwódką dla czystszego wyglądu."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Porządki przed wydaniem i automatyczne zgody",
                        description = "Usunięto testowe alerty beta oraz rośliny startowe na rzecz pustego startu; zgoda na powiadomienia pojawia się automatycznie przy ich włączeniu."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Poprawki błędów, komentarze i ciche sekrety",
                        description = "Naprawiono wyścigi zamykania bazy oraz trafienia wykresów RTL, rozbudowano komentarze w kodzie i dyskretnie ukryto kilka drobnych tajemnic."
                    )
                ),
                architecturalSummary = "28 języków KMP i18n • Prawdziwe RTL & Bidi • BiometricPrompt & FLAG_SECURE • Pigułki M3 bez ramki • Czysty start • Wersja 2.0.0"
            ),
            LocalizedReleaseStrings(
                version = "v1.9.0",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "Edycja Awaryjna, Pełna Wydajność i Stabilność",
                date = "Listopad 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Edycja Awaryjna w Śledzeniu",
                        description = "Zastąpiono przycisk Udostępnij dwuetapowym potwierdzeniem Material 3 Expressive, umożliwiając poprawę Nazwy, Odmiany i Dnia bez kasowania logów ani zdjęć."
                    ),
                    LocalizedReleaseHighlight(
                        title = "SQLite WAL i Zbiorcze Przywracanie",
                        description = "Włączono Write-Ahead Logging i pamięć tymczasową dla Room, atomowe transakcje przywracania JSON/CSV/ZIP oraz zapis kopii przez pliki .tmp."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Oszczędny Ticker i Izolacja UI",
                        description = "1-sekundowy ticker nie budzi korutyn dla nieaktywnych ogrodów, a LivePhotoperiodSection izoluje odświeżanie widoku."
                    ),
                    LocalizedReleaseHighlight(
                        title = "I/O w Tle i Skalowane Miniatury",
                        description = "Import zdjęć, sprawdzanie plików oraz strumienie eksportu przeniesiono na wątki w tle z ograniczonym dekodowaniem obrazów."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Buforowane Formatery i Ścieżki Canvas",
                        description = "Formatery ThreadLocal (NSDateFormatter na iOS), ograniczone czasowo macierze oraz ponowne użycie buforów Path/PathEffect."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Poprawki Błędów i Ciche Dopracowanie",
                        description = "Naprawiono awarię NoSuchMethodError w FlowRow Ustawień, dopracowano układ i dyskretnie schowano pod maską mały, świadomy systemu wizualny sekret."
                    )
                ),
                architecturalSummary = "Edycja Awaryjna • SQLite WAL & Batch TX • Oszczędny Ticker • Skalowane Dekodowanie • Buforowane Formatery • v1.9.0"
            ),
            LocalizedReleaseStrings(
                version = "v1.8.0",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "Architektura KMP, Audyt Bezpieczeństwa, Licencja MIT i Szlify",
                date = "Październik 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Rdzeń Kotlin Multiplatform (KMP) i Compose Multiplatform",
                        description = "Przeniesiono bazę Room SQLite (BundledSQLiteDriver), modele i wspólne komponenty UI do :shared dla Androida, Desktopu i iOS."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Odnowiony Przewodnik i Równe Wyrównanie",
                        description = "Przepisano przewodnik na przejrzyste karty z punktami oraz sekcje Prosty Przewodnik / Szczegóły Techniczne."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Dokumentacja Techniczna w Kodzie",
                        description = "Szczegółowy opis KDoc dla timerów modulo 24h, kompensacji epoki i zapytań 48h."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Weryfikacja 100% Offline i Licencja MIT",
                        description = "Audyt potwierdził brak uprawnień sieciowych, brak telemetrii oraz otwartą licencję MIT."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Wysoki Kontrast Trybu Ciemnego i Monet",
                        description = "Wyraźne kontenery z ciemnym tekstem (#261900 / #00210B) w Skarbcu i etapach wzrostu."
                    )
                ),
                architecturalSummary = "Kotlin Multiplatform • Room KMP • Odnowiony Przewodnik • KDoc • Kontrast Monet AAA • v1.8.0"
            ),
            LocalizedReleaseStrings(
                version = "v1.7",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "Interaktywny Przewodnik, Centrum Eksportu/Importu i Kontrast",
                date = "Październik 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Pełna Kopia ZIP ze Zdjęciami HD",
                        description = "Eksport i przywracanie całej bazy wraz z nieskompresowanymi zdjęciami w pliku .zip."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Uniwersalne Wykrywanie CSV",
                        description = "Automatycznie rozpoznaje tabele CSV i wiąże je z główną rośliną."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Interaktywna Karuzela Powitalna",
                        description = "Przewodnik po funkcjach dostępny do ponownego odtworzenia w Ustawieniach."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Czysty Ogród na Starcie",
                        description = "Brak startowych roślin testowych i centralny przycisk dodawania pierwszej rośliny."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Zwijana Sekcja Eksport/Import",
                        description = "Wszystkie opcje kopii zapasowych zgrupowane w jednej karcie."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Ulepszony Formularz Rośliny",
                        description = "Alfabetyczne ikony, segmentowana lista podłoży i czerwony przycisk Anuluj."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Poprawa Czytelności Dark i Monet",
                        description = "Wyższy kontrast w pasku nawigacji, Skarbcu i wyborze fazy wzrostu."
                    )
                ),
                architecturalSummary = "Kopia ZIP HD • Auto-CSV • Karuzela Powitalna • Zwijane Centrum • Wysoki Kontrast"
            ),
            LocalizedReleaseStrings(
                version = "v1.6.1",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "Silnik Importu JSON i Wielotabelowego CSV",
                date = "Październik 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Ręczny Import w Ustawieniach",
                        description = "Dedykowane przyciski dla Importu JSON i Importu CSV."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Analizator Wielotabelowego CSV",
                        description = "Wykrywa sekcje # TABLE oraz pojedyncze pliki CSV."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Elastyczne Schematy JSON",
                        description = "Obsługa różnych wariantów kluczy i zagnieżdżonych obiektów."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Automatyczne Łączenie Kluczy Obcych",
                        description = "Zachowuje 100% wpisów i zdjęć przypisując niepowiązane ID."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Odporne Zastępcze Karty Zdjęć",
                        description = "Wyświetla pełne metryki nawet przy braku lokalnego pliku obrazu."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Podgląd Przed Przywróceniem",
                        description = "Pokazuje dokładną liczbę rekordów przed nadpisaniem bazy."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Natychmiastowe Rozwinięcie Historii",
                        description = "Po imporcie automatycznie pokazuje pełną oś czasu."
                    )
                ),
                architecturalSummary = "Import JSON & CSV • SAF Picker • Mapowanie ID • Podgląd Danych"
            ),
            LocalizedReleaseStrings(
                version = "v1.6",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "Połączone Grupy M3 Expressive i Usługa w Tle",
                date = "Październik 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Grupy Przycisków M3 Expressive",
                        description = "Kontury z podziałem segmentów i animowaną zmianą kształtu."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Ciągła Usługa Pigułki na Żywo",
                        description = "LightCycleTickerService aktualizuje odliczanie Androida 16 bez zawieszania."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Ujednolicone Grupy w Ustawieniach",
                        description = "Alerty i chip timera przekształcone w spójne grupy."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Kompaktowy Wybór Fazy",
                        description = "Zgrabne wiersze w kształcie pigułek z godzinami fotoperiodu."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Zaokrąglone Kafelki Opieki",
                        description = "Ergonomiczne szybkie akcje 24dp/26dp."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Zaokrąglone Okna i Przyciski",
                        description = "Jednolity styl CircleShape we wszystkich dialogach."
                    )
                ),
                architecturalSummary = "Grupy M3 Expressive • LightCycleTickerService • Zaokrąglone Okna"
            ),
            LocalizedReleaseStrings(
                version = "v1.5",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "Android 16 ProgressStyle i Dokładne Alarmy",
                date = "Październik 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Falowany ProgressStyle Androida 16",
                        description = "Notification.ProgressStyle (API 36) z segmentami faz."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Grupy Przycisków Material 3",
                        description = "Przełączniki motywu i Monet z fizyką ruchu."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Zaokrąglone Kontrolki Śledzenia",
                        description = "Pigułkowe przyciski timera i filtry macierzy."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Pigułka Słońca i Księżyca",
                        description = "Czytelne ikony fazy dnia i nocy na pasku stanu."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Dokładne Przejścia AlarmManager",
                        description = "Natychmiastowa zmiana fazy bez ujemnych liczników."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Jednowierszowe Powiadomienia",
                        description = "Przejrzyste alerty nawadniania 48h i pielęgnacji."
                    )
                ),
                architecturalSummary = "Android 16 ProgressStyle • AlarmManager • Chip Słońce/Księżyc"
            ),
            LocalizedReleaseStrings(
                version = "v1.4",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "Live Chip, Eksport DB, Pauza Konserwacji i Wybór Fazy",
                date = "Październik 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Powiadomienie Live Update",
                        description = "Odliczanie na żywo na pasku stanu i ekranie blokady."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Eksport JSON i CSV",
                        description = "Pełna kopia bazy przez systemowy wybór plików SAF."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Automatyczna Pauza Pielęgnacyjna",
                        description = "Zatrzymuje cykl po fazie ciemnej dla bezpiecznych prac."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Alerty Nawadniania 48h",
                        description = "Przypomnienia po dwóch dniach od ostatniego podlewania."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Oś Czasu Ograniczona do Dnia",
                        description = "Domyślnie pokazuje dzisiejszą opiekę z opcją pełnej historii."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Bezpieczny Dialog Zmiany Fazy",
                        description = "Chroni przed przypadkowym przełączeniem na karcie."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Hybrydowy Wybór Podłoża",
                        description = "Gotowe podłoża oraz własne receptury tekstowe."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Wybór Godziny Material 3",
                        description = "Nowoczesny TimePicker dla godziny startu lamp."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Krzywa Upływu Dni w Skarbcu",
                        description = "Interaktywny wykres postępów."
                    )
                ),
                architecturalSummary = "Android 16 Live Updates • Eksport SAF • Pauza Konserwacji • Alerty 48h"
            ),
            LocalizedReleaseStrings(
                version = "v1.3",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "Prywatny Aparat, Blokada 7 Dni i M3 Expressive",
                date = "Październik 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Prywatny Zapis Aparatu",
                        description = "Zdjęcia pozostają wyłącznie w piaskownicy aplikacji."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Automatyczny Rejestr w Room",
                        description = "Wiąże zdjęcia z datą, odmianą, fazą i wysokością."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Porównania 7-Dniowych Etapów",
                        description = "Skupienie na cotygodniowych punktach po pierwszym tygodniu."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Odświeżenie M3 Expressive",
                        description = "Nowoczesny układ Ustawień i Skarbca."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Zachowanie Danych przy Aktualizacji",
                        description = "Twoje rośliny przetrwają każdą aktualizację."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Rozwijany Przycisk Aparatu FAB",
                        description = "Jeden przycisk do aparatu i dołączania zdjęć."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Akordeon Prywatności",
                        description = "Rozwijane podsumowanie oraz pełna deklaracja."
                    )
                ),
                architecturalSummary = "Prywatna Piaskownica • Blokada 7 Dni • Room Offline • M3 Expressive"
            ),
            LocalizedReleaseStrings(
                version = "v1.2",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "Ikona Botaniczna, Płynna Nawigacja i Formularze",
                date = "Październik 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Ikona Konopi Material Symbols",
                        description = "Wektor przystosowany do tematycznych ikon Androida 13+."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Sprężysty Dolny Pasek",
                        description = "Płynne przejścia na 4 zakładkach."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Uniesione Przyciski FAB",
                        description = "Czyste ułożenie ponad paskiem nawigacji."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Dopracowany Formularz Rośliny",
                        description = "Siatka 2x2 faz wzrostu i zaokrąglone przyciski."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Dziennik Zmian w Ustawieniach",
                        description = "Dostępny bezpośrednio z poziomu Ustawień."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Silnik Powiadomień i Zapis Motywu",
                        description = "Zapamiętuje tryb ciemny i kolory Monet."
                    )
                ),
                architecturalSummary = "Room SQLite • Material 3 Expressive • Zero Zewnętrznych Zależności"
            ),
            LocalizedReleaseStrings(
                version = "v1.0",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "Premiera Produkcyjna i Expressive UI",
                date = "Październik 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Interaktywny Skarbiec Zdjęć",
                        description = "Porównania tygodniowe przed i po."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Zegar Cyklu Światła",
                        description = "Liczniki 18/6, 12/12 i 20/4 w czasie rzeczywistym."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Macierz Aktywności GitHub",
                        description = "Przejrzyste siatki pielęgnacji."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Eksporter Raportów Tekstowych",
                        description = "Udostępnianie dziennika .txt bez chmury."
                    )
                ),
                architecturalSummary = "100% Lokalnie • Zero Chmury • Material 3 Expressive"
            ),
            LocalizedReleaseStrings(
                version = "v0.9",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "Silnik Fotoperiodu i Alerty",
                date = "Październik 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Presety Cykli",
                        description = "Gotowe profile dla Siewki, Weg, Kwitnienia i Auto."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Lokalne Alarmy",
                        description = "Powiadomienia offline o wodzie i świetle."
                    )
                ),
                architecturalSummary = "Zsynchronizowano z zegarem systemowym Androida."
            ),
            LocalizedReleaseStrings(
                version = "v0.8",
                badgeKind = ReleaseBadgeKind.FOUNDATION,
                releaseTitle = "Podstawy i Motyw Monet",
                date = "Październik 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Pływający Pasek Menu",
                        description = "Wygodna obsługa jedną ręką."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Dynamiczne Kolory i Tryb Ciemny",
                        description = "Pełna obsługa Androida 12+."
                    )
                ),
                architecturalSummary = "Płaskie kontrastowe powierzchnie • Typografia Material 3."
            )
        )
    )
}
