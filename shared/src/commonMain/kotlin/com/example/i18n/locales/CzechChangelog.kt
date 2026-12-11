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
 * Czech release history bundle lazily loaded when opening the changelog screen.
 *
 * Yes, even the historical release notes are translated across 28 languages because
 * half-measures stopped being an option three milestones ago.
 */
val CzechChangelog: ChangelogStrings by lazy {
    ChangelogStrings(
        screenTitle = "Poznámky k vydání",
        screenSubtitle = "Novinky a vylepšení v PlantHub",
        dialogTitle = "Historie verzí",
        dialogSubtitle = "Přehled verzí a změn architektury",
        closeButton = "Zavřít přehled",
        architectureHeader = "Architektura",
        statusCurrent = "AKTUÁLNÍ",
        statusStable = "STABILNÍ",
        statusFoundation = "ZÁKLAD",
        releases = listOf(
            LocalizedReleaseStrings(
                version = "v2.0.1",
                badgeKind = ReleaseBadgeKind.CURRENT,
                releaseTitle = "Automatický režim pro tablety a skládačky, panely mimo pant a vícesloupcové rozložení",
                date = "Prosinec 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Adaptivní engine rozlišení a polohy bez přepínače",
                        description = "Přidán sdílený kontejnerový engine AdaptiveWindowSpec s Jetpack WindowManager WindowInfoTracker, takže rozložení Compact, Medium (>= 600dp), Expanded (>= 840dp), Book a Tabletop se aktivují automaticky bez ručního nastavení."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Přehled rostlin a živý měřič světla vedle sebe",
                        description = "Spárován přehled rostlin vedle živého měřiče světla na tabletech Expanded a skládačkách Book, skryty duplicitní výběrové čipy ve dvousloupcovém režimu, přidány 2sloupcové řádky Medium a čisté rozdělení přes ohyb Tabletop."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Vícesloupcový fototrezor, nastavení a mřížka jazyků",
                        description = "Fototrezor povýšen na responzivní 2- a 3sloupcové mřížky s vedlejší analytikou Expanded, nastavení uspořádáno do dvou vyvážených sloupců a rozšířena mřížka výběru jazyka i meze Lightboxu."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Navigace bezpečná vůči pantu, RTL zrcadlení a zalamování kapslí",
                        description = "Rozšířena plovoucí spodní lišta s dělením karet přes svislý ohyb, fyzické panely Book Start/End se automaticky obracejí v RTL, přidán záložní FlowRow pro úzké skupiny kapslí a úvod i biometrický zámek respektují mezeru pantu."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Opravy adaptivity a ověřovací sada testů",
                        description = "Opraveny nesoulady vlastností polohy AdaptiveWindowSpec, uzavření bloků lambda v nastavení a rozestupy karet u pantu Book, podloženo novými testy Robolectric a jednotkovými testy v AdaptiveLayoutSpecTest."
                    )
                ),
                architecturalSummary = "KMP AdaptiveWindowSpec • WindowInfoTracker Book & Tabletop • Přehled + Měřič vedle sebe • Vícesloupcový Trezor & Nastavení • RTL zrcadlení pantu • Verze 2.0.1"
            ),
            LocalizedReleaseStrings(
                version = "v2.0.0",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "Globální lokalizace do 28 jazyků, pravé RTL, biometrický trezor a čisté kapsle",
                date = "Prosinec 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Kompletní lokalizace do 28 jazyků",
                        description = "Překlad všech obrazovek, oznámení, živého čipu, prohlídky, soukromí i historie verzí s autodetekcí jazyka zařízení, lokálním řazením a formáty s číslicemi 0–9."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Skutečné RTL a ochrana psaného písma",
                        description = "Živá synchronizace RTL pro arabštinu a perštinu, zrcadlené měřiče fotoperiody a grafy trezoru, Bidi izolace smíšených hodnot a univerzální ikona přehrávání."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Biometrický zámek aplikace a trezoru",
                        description = "Ochrana fototrezoru i celé aplikace otiskem prstu, obličejem či PINem se zamykáním na pozadí a ochranou obrazovky FLAG_SECURE."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Pružné kapsle nastavení bez vnějšího rámu",
                        description = "Přepínače vzhledu, Monet, upozornění a živého čipu získaly pružinový odskok a plynulou změnu barev bez vnějšího ohraničení."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Úklid beta funkcí a automatická oprávnění",
                        description = "Odstraněna testovací upozornění i ukázkové rostliny pro čistý prázdný start; oprávnění k oznámením se vyžádá automaticky při zapnutí alertů."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Opravy chyb, dokumentace a tiché drobnosti",
                        description = "Opraveny souběhy při zavírání databáze i dotykové body RTL grafů, rozšířeny komentáře a do zákoutí aplikace tiše přibyly drobné utajené detaily."
                    )
                ),
                architecturalSummary = "28 jazyků KMP i18n • Pravé RTL a Bidi • BiometricPrompt & FLAG_SECURE • M3 kapsle bez rámu • Čistý start • Verze 2.0.0"
            ),
            LocalizedReleaseStrings(
                version = "v1.9.0",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "Nouzová úprava rostliny, celkový výkon a stabilita",
                date = "Listopad 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Nouzová úprava ve Sledování",
                        description = "Tlačítko Sdílet nahrazeno dvoukrokovým potvrzením Material 3 Expressive pro opravu názvu, odrůdy a dne bez smazání záznamů či fotek."
                    ),
                    LocalizedReleaseHighlight(
                        title = "SQLite WAL & Dávková obnova",
                        description = "Zapnutý Write-Ahead Logging a dočasné úložiště v paměti pro Room, atomické transakce JSON/CSV/ZIP a ukládání záloh přes .tmp soubory."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Úsporný časovač & Izolované UI",
                        description = "1sekundový časovač probouzí korutiny jen při aktivních cyklech a LivePhotoperiodSection izoluje překreslování."
                    ),
                    LocalizedReleaseHighlight(
                        title = "I/O na pozadí & Zmenšené miniatury",
                        description = "Import fotek, kontrola souborů a exportní proudy přesunuty na vlákna na pozadí s omezenou velikostí dekódování."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Formátovače v mezipaměti & Canvas buffery",
                        description = "ThreadLocal formátovače (NSDateFormatter na iOS), ohraničený výpočet heatmapy a znovupoužité buffery Canvas."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Opravy pádů & Tiché doladění",
                        description = "Opraven pád NoSuchMethodError v FlowRow Nastavení, doladěno rozvržení a pod kapotu tiše schováno malé vizuální tajemství reagující na systém."
                    )
                ),
                architecturalSummary = "Nouzová úprava • SQLite WAL & Dávkové TX • Úsporný časovač • Coil dekódování • Cache formátovače • v1.9.0"
            ),
            LocalizedReleaseStrings(
                version = "v1.8.0",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "Architektura KMP, bezpečnostní audit, licence MIT a leštění",
                date = "Říjen 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Jádro Kotlin Multiplatform (KMP) & Compose Multiplatform",
                        description = "Room SQLite (BundledSQLiteDriver), modely a sdílené UI přesunuty do :shared pro Android, Desktop i iOS."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Přepracovaný průvodce & čisté zarovnání",
                        description = "Nové přehledné karty s odrážkami a oddělenými sekcemi Jednoduchý průvodce / Technické detaily."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Technická dokumentace v kódu",
                        description = "Podrobné KDoc komentáře k 24h modulo časovačům, posunu epochy a 48h dotazům."
                    ),
                    LocalizedReleaseHighlight(
                        title = "100% Offline audit & licence MIT",
                        description = "Audit potvrdil nulová síťová oprávnění, žádnou telemetrii a otevřenou licenci MIT."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Vysoký kontrast tmavého režimu & Monet",
                        description = "Jasné kontejnery s kontrastním textem (#261900 / #00210B) v Trezoru a růstových fázích."
                    )
                ),
                architecturalSummary = "Kotlin Multiplatform • Room KMP • Nový průvodce • KDoc • AAA Monet kontrast • v1.8.0"
            ),
            LocalizedReleaseStrings(
                version = "v1.7",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "Interaktivní průvodce, Export/Import centrum & Kontrast",
                date = "Říjen 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Kompletní ZIP záloha s HD fotkami",
                        description = "Export a obnova celé databáze včetně nekomprimovaných fotografií."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Univerzální detekce CSV",
                        description = "Automaticky rozpozná CSV tabulky a propojí je s hlavní rostlinou."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Interaktivní uvítací kolotoč",
                        description = "Průvodce funkcemi dostupný kdykoli znovu z Nastavení."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Čistá zahrada po prvním spuštění",
                        description = "Bez ukázkových dat při startu, s tlačítkem Přidat první rostlinu."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Sbalitelné centrum Export/Import",
                        description = "Všechny ruční exporty a obnovy v jedné animované kartě."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Vylepšený formulář odrůdy",
                        description = "Abecední ikony, segmentovaný seznam substrátů a červené tlačítko Zrušit."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Vylepšený kontrast Dark & Monet",
                        description = "Vyšší čitelnost v liště, Trezoru a dialogu fází."
                    )
                ),
                architecturalSummary = "ZIP s HD fotkami • Auto-CSV • Uvítací kolotoč • Sbalitelné centrum • Vysoký kontrast"
            ),
            LocalizedReleaseStrings(
                version = "v1.6.1",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "Engine pro import JSON & vícetabulkových CSV",
                date = "Říjen 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Tlačítka ručního importu",
                        description = "Přímé volby Import JSON a Import CSV v Nastavení."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Vícetabulkový CSV parser",
                        description = "Rozpozná sekce # TABLE i samostatné CSV soubory."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Flexibilní JSON schémata",
                        description = "Podpora různých názvů klíčů i vnořených struktur."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Automatické párování cizích klíčů",
                        description = "Zachová 100 % záznamů přiřazením k první rostlině."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Odolné zástupné karty fotek",
                        description = "Zachová veškerá metadata i při chybějícím obrázku."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Bezpečný náhled před obnovou",
                        description = "Ukáže přesné počty záznamů před přepsáním databáze."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Okamžité zobrazení celé historie",
                        description = "Po importu automaticky přepne na kompletní přehled."
                    )
                ),
                architecturalSummary = "Import JSON & CSV • SAF Picker • Mapování ID • Bezpečný náhled"
            ),
            LocalizedReleaseStrings(
                version = "v1.6",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "Propojené skupiny M3 Expressive & Služba na pozadí",
                date = "Říjen 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Propojené skupiny tlačítek M3 Expressive",
                        description = "Ohraničené kontejnery s animovanou změnou tvaru."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Nepřetržitá služba živého čipu",
                        description = "LightCycleTickerService plynule aktualizuje odpočet Androidu 16."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Jednotné skupiny v Nastavení",
                        description = "Upozornění i živý čip sjednoceny do skupin tlačítek."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Kompaktní výběr fáze růstu",
                        description = "Přehledné pilulkové řádky s odznaky hodin."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Ergonomické dlaždice péče",
                        description = "Kompaktní zaoblené tvary 24dp/26dp."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Plně zaoblené dialogy a tlačítka",
                        description = "Konzistentní styl CircleShape v celé aplikaci."
                    )
                ),
                architecturalSummary = "Skupiny M3 Expressive • LightCycleTickerService • Zaoblené dialogy"
            ),
            LocalizedReleaseStrings(
                version = "v1.5",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "Android 16 ProgressStyle & Přesné alarmy",
                date = "Říjen 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Vlnitý ProgressStyle Androidu 16",
                        description = "Notification.ProgressStyle (API 36) se segmenty fází."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Skupiny tlačítek Material 3",
                        description = "Motiv i Monet s pružnou fyzikou výběru."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Zaoblené ovládání ve Sledování",
                        description = "Pilulkové ovládání časovače a čipy matice."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Živý čip Slunce a Měsíce",
                        description = "Ikony dne a noci s odpočtem ve stavovém řádku."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Přesné přechody AlarmManager",
                        description = "Okamžitá změna fáze bez záporných hodnot."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Kompaktní jednořádková oznámení",
                        description = "Přehledná upozornění na 48h zálivku a údržbu."
                    )
                ),
                architecturalSummary = "Android 16 ProgressStyle • AlarmManager • Čip Slunce/Měsíc"
            ),
            LocalizedReleaseStrings(
                version = "v1.4",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "Živý čip, Export DB, Pauza údržby & Přepínač fází",
                date = "Říjen 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Živý čip a oznámení Live Update",
                        description = "Odpočet v reálném čase na stavovém řádku."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Export databáze JSON & CSV",
                        description = "Místní zálohy přes systémový výběr SAF."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Automatická pauza údržby",
                        description = "Zastaví cyklus po tmavé fázi pro klidnou péči."
                    ),
                    LocalizedReleaseHighlight(
                        title = "48h upozornění na zálivku",
                        description = "Připomenutí po dvou dnech bez zálivky."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Denní časová osa ve Sledování",
                        description = "Výchozí fokus na dnešek s možností plné historie."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Bezpečný dialog fáze růstu",
                        description = "Brání nechtěným změnám na kartách."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Hybridní výběr substrátu",
                        description = "Standardní směsi i vlastní recepty."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Material 3 výběr času",
                        description = "Moderní TimePicker pro čas zapnutí světel."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Křivka uplynulých dní",
                        description = "Interaktivní graf v Trezoru."
                    )
                ),
                architecturalSummary = "Android 16 Live Updates • SAF Export • Pauza údržby • 48h upozornění"
            ),
            LocalizedReleaseStrings(
                version = "v1.3",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "Soukromý fotoaparát, 7denní zámek & M3 Expressive",
                date = "Říjen 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Soukromé úložiště fotoaparátu",
                        description = "Fotky zůstávají izolované v pískovišti aplikace."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Automatická registrace Room",
                        description = "Ukládá snímky s datem, odrůdou, fází a výškou."
                    ),
                    LocalizedReleaseHighlight(
                        title = "7denní zamykání milníků",
                        description = "Čistá týdenní srovnání od 7. dne."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Redesign M3 Expressive",
                        description = "Modernizované Nastavení a Trezor."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Zachování dat při aktualizaci",
                        description = "Vlastní rostliny se nikdy nesmažou."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Rozbalovací tlačítko fotoaparátu FAB",
                        description = "Jedno tlačítko pro pořízení i připojení fotky."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Rozbalovací přehled soukromí",
                        description = "Přehledné karty a úplné prohlášení."
                    )
                ),
                architecturalSummary = "Soukromá sandbox • 7denní zámek • Room Offline • M3 Expressive"
            ),
            LocalizedReleaseStrings(
                version = "v1.2",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "Botanická ikona, pružná navigace & formuláře",
                date = "Říjen 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Ikona konopí Material Symbols",
                        description = "Nativní vektor připravený pro tematické ikony."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Plovoucí navigační lišta",
                        description = "Plynulá pružinová fyzika ve 4 záložkách."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Zvýšená tlačítka FAB",
                        description = "Bez kolize s dolní lištou."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Vylepšený formulář rostliny",
                        description = "Mřížka 2x2 a zaoblená tlačítka."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Changelog v Nastavení",
                        description = "Dostupný přímo v Nastavení."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Notifikace & uložení motivu",
                        description = "Pamatuje si tmavý režim i barvy Monet."
                    )
                ),
                architecturalSummary = "Room SQLite • Material 3 Expressive • Nulové externí závislosti"
            ),
            LocalizedReleaseStrings(
                version = "v1.0",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "Produkční vydání & Expressive UI",
                date = "Říjen 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Interaktivní fototrezor",
                        description = "Týdenní srovnání před a po."
                    ),
                    LocalizedReleaseHighlight(
                        title = "HUD světelného cyklu",
                        description = "Živé odpočty 18/6, 12/12 a 20/4."
                    ),
                    LocalizedReleaseHighlight(
                        title = "GitHub matice péče",
                        description = "Přehledné mřížky každodenní aktivity."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Offline export textových zpráv",
                        description = "Sdílejte .txt deník bez cloudu."
                    )
                ),
                architecturalSummary = "100% lokální • Žádný cloud • Material 3 Expressive"
            ),
            LocalizedReleaseStrings(
                version = "v0.9",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "Engine fotoperiody & chytrá upozornění",
                date = "Říjen 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Předvolby cyklů",
                        description = "Režimy pro Sazenici, Růst, Kvetení a Auto."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Přesné místní alarmy",
                        description = "Offline upozornění na zálivku a světla."
                    )
                ),
                architecturalSummary = "Synchronizováno se systémovými hodinami Androidu."
            ),
            LocalizedReleaseStrings(
                version = "v0.8",
                badgeKind = ReleaseBadgeKind.FOUNDATION,
                releaseTitle = "Základ & motiv Monet",
                date = "Říjen 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Plovoucí spodní lišta",
                        description = "Pohodlné ovládání jednou rukou."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Dynamické barvy & Tmavý režim",
                        description = "Plná podpora Androidu 12+."
                    )
                ),
                architecturalSummary = "Kontrastní ploché povrchy • Čistá typografie Material 3."
            )
        )
    )
}
