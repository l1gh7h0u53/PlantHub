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
 * Italian release history bundle lazily loaded when opening the changelog screen.
 *
 * Yes, even the historical release notes are translated across 28 languages because
 * half-measures stopped being an option three milestones ago.
 */
val ItalianChangelog: ChangelogStrings by lazy {
    ChangelogStrings(
        screenTitle = "Note di Rilascio",
        screenSubtitle = "Novità e miglioramenti in PlantHub",
        dialogTitle = "Registro Versioni",
        dialogSubtitle = "Cronologia & aggiornamenti architetturali",
        closeButton = "Chiudi Registro",
        architectureHeader = "Architettura",
        statusCurrent = "ATTUALE",
        statusStable = "STABILE",
        statusFoundation = "BASE",
        releases = listOf(
            LocalizedReleaseStrings(
                version = "v2.0.1",
                badgeKind = ReleaseBadgeKind.CURRENT,
                releaseTitle = "Modalità Adattiva Automatica Tablet & Pieghevoli, Cerniera Sicura & Multicolonna",
                date = "Dicembre 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Motore Adattivo Automatico senza Selettori",
                        description = "Aggiunto il motore KMP AdaptiveWindowSpec integrato con Jetpack WindowManager WindowInfoTracker per attivare automaticamente layout Compact, Medium (>= 600dp), Expanded (>= 840dp), Book e Tabletop."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Flotta Piante e Tracker Luce Affiancati",
                        description = "Affianca l'elenco piante e il tracker su tablet ed estesi Book, nasconde i chip ridondanti in doppia vista, porta la Home Medium a 2 colonne e divide il tracker sulla piega Tabletop."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Vault Foto, Impostazioni e Lingue Multicolonna",
                        description = "Griglie reattive a 2 e 3 colonne nel Vault con statistiche affiancate, Impostazioni a due colonne bilanciate, selettore lingue esteso e Lightbox limitato per schermi ampi."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Barra Flottante Sicura, Specchio RTL e Pillole Adattive",
                        description = "Allargata e divisa la barra inferiore attorno alle cerniere verticali, invertiti i pannelli Book in RTL, aggiunto il supporto FlowRow alle pillole strette e isolati tour e blocco biometrico."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Correzioni Bug & Test AdaptiveLayoutSpecTest",
                        description = "Risolti errori di proprietà postura, blocchi di Impostazioni e margini Book con nuova suite unitaria e Robolectric dedicata."
                    )
                ),
                architecturalSummary = "KMP AdaptiveWindowSpec • WindowInfoTracker Book & Tabletop • Flotta + Tracker Affiancati • Vault & Impostazioni Multicolonna • RTL Pieghevole • Versione 2.0.1"
            ),
            LocalizedReleaseStrings(
                version = "v2.0.0",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "Localizzazione in 28 lingue, vero RTL, blocco biometrico e pillole senza bordi",
                date = "Dicembre 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Suite completa in 28 lingue",
                        description = "Ogni schermata, notifica, chip live, tour, privacy e changelog tradotti in 28 lingue con rilevamento lingua, ordinamento locale e formati 0–9."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Vero RTL end-to-end e protezione corsiva",
                        description = "Sincronizzazione RTL per arabo e persiano, indicatori e grafici specchiati, isolamento Bidi e conservazione dell'icona Play universale."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Blocco biometrico App e Cassaforte Foto",
                        description = "Protezione con impronta, volto o PIN di sistema per l'app e la cassaforte con blocco in background e schermatura FLAG_SECURE."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Selettori a pillola elastici senza cornice esterna",
                        description = "Tema, Monet, Avvisi e Chip Live usano pillole arrotondate con rimbalzo elastico e cambio colore senza barriera esterna per impostazioni più pulite."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Pulizia stabile e permessi automatici",
                        description = "Rimossi avvisi di test Beta e piante iniziali per un avvio vuoto e ordinato; richiesta automatica del permesso notifiche all'attivazione."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Correzioni, commenti e piccoli segreti",
                        description = "Risolte race condition di chiusura DB e tocchi su grafici RTL, ampliati i commenti nel codice e nascosti in silenzio alcuni piccoli segreti."
                    )
                ),
                architecturalSummary = "i18n KMP 28 lingue • Vero RTL & Bidi • BiometricPrompt & FLAG_SECURE • Pillole M3 senza bordi • Avvio pulito • Versione 2.0.0"
            ),
            LocalizedReleaseStrings(
                version = "v1.9.0",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "Modifica Emergenza, Prestazioni Complete & Stabilità",
                date = "Novembre 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Modifica di Emergenza nel Tracker",
                        description = "Sostituito il pulsante Condividi con un flusso a doppia conferma Material 3 Expressive per aggiornare Nome, Varietà e Giorni senza cancellare log o foto."
                    ),
                    LocalizedReleaseHighlight(
                        title = "SQLite WAL & Ripristino a Lotti",
                        description = "Attivato Write-Ahead Logging e memoria temporanea per Room, transazioni atomiche per JSON/CSV/ZIP e backup tramite file .tmp."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Ticker su Richiesta & UI Isolata",
                        description = "Il ticker da 1 secondo non avvia coroutine a vuoto, calcola gli stati in memoria e isola LivePhotoperiodSection dalle ricomposizioni."
                    ),
                    LocalizedReleaseHighlight(
                        title = "I/O in Background & Foto Ottimizzate",
                        description = "Spostati importazioni foto, verifiche file ed export su dispatcher secondari limitando la decodifica delle miniature."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Formattatori in Cache & Buffer Canvas",
                        description = "Formattatori data ThreadLocal (NSDateFormatter su iOS), matrici limitate alla finestra e riutilizzo dei buffer Path/PathEffect."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Correzioni & Rifiniture Silenziose",
                        description = "Risolto un crash NoSuchMethodError in Impostazioni FlowRow, rifinito il layout e nascosto discretamente sotto il cofano un piccolo segreto visivo sensibile al sistema."
                    )
                ),
                architecturalSummary = "Modifica Emergenza • SQLite WAL & Batch TX • Ticker su Richiesta • Decodifica Coil Ottimizzata • Formattatori in Cache • v1.9.0"
            ),
            LocalizedReleaseStrings(
                version = "v1.8.0",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "Architettura KMP, Audit Sicurezza, Licenza MIT & Rifiniture",
                date = "Ottobre 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Core Kotlin Multiplatform (KMP) & Compose Multiplatform",
                        description = "Database Room SQLite (BundledSQLiteDriver), modelli e UI condivisa migrati in :shared per Android, Desktop e iOS."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Tour Rinnovato & Allineamento Pulito",
                        description = "Tour guidato con schede chiare e sezioni separate Guida Semplice / Dettagli Tecnici."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Documentazione Tecnica nel Codice",
                        description = "Commenti KDoc dettagliati su timer modulo 24h, compensazione epoca e indici 48h."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Verifica 100% Offline & Licenza MIT",
                        description = "Audit di sicurezza confermante zero permessi di rete, zero telemetria e licenza open-source MIT."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Modalità Scura ad Alto Contrasto & Monet",
                        description = "Contenitori vividi con testo scuro ad alto contrasto (#261900 / #00210B) nell'Archivio Foto."
                    )
                ),
                architecturalSummary = "Kotlin Multiplatform • Room KMP • Tour Rinnovato • KDoc Tecnico • Contrasto Monet AAA • v1.8.0"
            ),
            LocalizedReleaseStrings(
                version = "v1.7",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "Tour Interattivo, Hub Esporta/Importa & Contrasto Migliorato",
                date = "Ottobre 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Backup ZIP Completo con Foto HD",
                        description = "Esporta e ripristina database completo e foto originali in un archivio .zip portatile."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Rilevamento Universale CSV",
                        description = "Identifica tabelle CSV autonome normalizzando intestazioni e ID pianta."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Carosello Iniziale Interattivo",
                        description = "Tour guidato ripetibile in qualsiasi momento dalle Impostazioni."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Stato Iniziale Pulito",
                        description = "Nessuna pianta preimpostata al primo avvio con invito diretto ad aggiungere la prima pianta."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Hub Esporta/Importa Comprimibile",
                        description = "Tutti gli strumenti di backup manuale raccolti in una scheda animata."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Modulo Nuovo Profilo Migliorato",
                        description = "Icone ordinate alfabeticamente, lista substrati segmentata e pulsante Annulla a pillola rossa."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Contrasto Migliorato Dark & Monet",
                        description = "Leggibilità elevata su barra di navigazione, Archivio Foto e dialogo fasi."
                    )
                ),
                architecturalSummary = "ZIP con Foto HD • Auto-Rilevamento CSV • Carosello Funzioni • Hub Comprimibile • Contrasto Elevato"
            ),
            LocalizedReleaseStrings(
                version = "v1.6.1",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "Motore Importazione JSON & CSV Multi-Tabella",
                date = "Ottobre 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Pulsanti Importazione Manuale",
                        description = "Riga dedicata con pulsanti a pillola per Importa JSON e Importa CSV."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Parser CSV Multi-Tabella",
                        description = "Rileva automaticamente sezioni # TABLE e CSV singoli."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Supporto Multi-Schema JSON",
                        description = "Gestisce chiavi varianti e strutture radice incapsulate."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Collegamento Automatico Chiavi Esterne",
                        description = "Preserva il 100% di log e foto associando ID orfani alla prima cultivar."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Segnaposto Foto Resilienti",
                        description = "Mostra schede botaniche complete anche se il file immagine manca."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Anteprima Sicura Pre-Ripristino",
                        description = "Mostra il conteggio esatto dei record prima di sostituire il database."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Espansione Immediata Cronologia",
                        description = "Passa automaticamente alla vista completa dopo il ripristino."
                    )
                ),
                architecturalSummary = "Import JSON & CSV Multi-Tabella • SAF Picker • Rimappatura ID • Anteprima Dati"
            ),
            LocalizedReleaseStrings(
                version = "v1.6",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "Gruppi M3 Expressive & Servizio Ticker in Background",
                date = "Ottobre 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Gruppi di Pulsanti M3 Expressive",
                        description = "Contenitori con bordo, divisori interni e morphing della forma al tocco."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Servizio Live Status Chip Continuo",
                        description = "LightCycleTickerService aggiorna il countdown Android 16 senza bloccarsi."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Gruppi Uniformati nelle Impostazioni",
                        description = "Avvisi e chip live convertiti in gruppi connessi coerenti."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Selettore Fase Compatto",
                        description = "Righe a pillola compatte con badge orari adiacenti."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Opzioni Cura Compatte",
                        description = "Riquadri ergonomici arrotondati a 24dp/26dp."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Dialoghi e Pulsanti Arrotondati",
                        description = "Design coerente a pillola CircleShape su tutti i moduli."
                    )
                ),
                architecturalSummary = "Gruppi M3 Expressive • LightCycleTickerService • Dialoghi Arrotondati"
            ),
            LocalizedReleaseStrings(
                version = "v1.5",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "Android 16 ProgressStyle & Allarmi Esatti",
                date = "Ottobre 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Notifica ProgressStyle Android 16",
                        description = "Notification.ProgressStyle (API 36) con segmenti di fase."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Gruppi Pulsanti Material 3",
                        description = "Selettori Tema e Monet aggiornati con fisica dinamica."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Controlli Tracker Arrotondati",
                        description = "Pulsanti timer e chip matrice a pillola."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Chip Sole/Luna con Countdown Live",
                        description = "Icone chiare per giorno e notte nella barra di stato."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Transizioni Esatte AlarmManager",
                        description = "Cambio fase puntuale senza timer negativi."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Notifiche Compatte su Una Riga",
                        description = "Avvisi essenziali e leggibili a colpo d'occhio."
                    )
                ),
                architecturalSummary = "Android 16 ProgressStyle • AlarmManager Esatto • Chip Sole/Luna"
            ),
            LocalizedReleaseStrings(
                version = "v1.4",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "Live Chip, Export DB, Pausa Manutenzione & Cambio Fase",
                date = "Ottobre 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Notifica Live Update & Chip",
                        description = "Countdown in tempo reale sulla barra di stato."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Esportazione JSON & CSV",
                        description = "Backup locale completo tramite Storage Access Framework."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Pausa Automatica Manutenzione",
                        description = "Sospende il ciclo a fine fase buia per permettere le cure."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Avvisi Idratazione 48h",
                        description = "Promemoria automatici trascorsi 2 giorni dall'ultima acqua."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Cronologia Odierna Predefinita",
                        description = "Vista giornaliera pulita nel Tracker con storico completo attivabile."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Dialogo Sicuro Cambio Fase",
                        description = "Evita cambi accidentali sulle schede."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Selettore Substrato Ibrido",
                        description = "Elenco predefinito più campo personalizzabile."
                    ),
                    LocalizedReleaseHighlight(
                        title = "TimePicker Material 3",
                        description = "Scelta intuitiva dell'orario di accensione luci."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Curva Interattiva Giorni Trascorsi",
                        description = "Grafico espandibile nell'Archivio Foto."
                    )
                ),
                architecturalSummary = "Android 16 Live Updates • Export SAF • Pausa Manutenzione • Avvisi 48h"
            ),
            LocalizedReleaseStrings(
                version = "v1.3",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "Sandbox Fotocamera, Blocco 7 Giorni & M3 Expressive",
                date = "Ottobre 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Archiviazione Fotocamera Privata",
                        description = "Le foto restano isolate nella sandbox dell'app."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Registrazione Automatica Room",
                        description = "Foto collegate a pianta, fase, giorno e altezza."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Blocco Tappe a 7 Giorni",
                        description = "Confronti settimanali puliti dopo la prima settimana."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Redesign M3 Expressive",
                        description = "Impostazioni e Archivio rinnovati."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Conservazione Dati agli Aggiornamenti",
                        description = "Le piante personalizzate restano intatte."
                    ),
                    LocalizedReleaseHighlight(
                        title = "FAB Fotocamera Speed Dial",
                        description = "Pulsante unico per allegare o scattare foto."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Fisarmonica Privacy",
                        description = "Riepilogo espandibile e informativa completa."
                    )
                ),
                architecturalSummary = "Sandbox Privata • Blocco 7 Giorni • Room Offline • M3 Expressive"
            ),
            LocalizedReleaseStrings(
                version = "v1.2",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "Icona Ufficiale, Navigazione Fluida & Moduli",
                date = "Ottobre 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Icona Cannabis Material Symbols",
                        description = "Vettoriale nativo pronto per icone a tema Android 13+."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Barra Flottante con Molle",
                        description = "Animazioni fluide su 4 schede principali."
                    ),
                    LocalizedReleaseHighlight(
                        title = "FAB Sollevati",
                        description = "Posizionamento pulito sopra la barra inferiore."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Modulo Cultivar Rifinito",
                        description = "Griglia 2x2 delle fasi e pulsanti arrotondati."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Changelog Integrato",
                        description = "Accessibile direttamente dalle Impostazioni."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Motore Notifiche & Persistenza Tema",
                        description = "Preferenze salvate per tema scuro e Monet."
                    )
                ),
                architecturalSummary = "Room SQLite • Material 3 Expressive • Zero Dipendenze Esterne"
            ),
            LocalizedReleaseStrings(
                version = "v1.0",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "Lancio Produzione & UI Expressive",
                date = "Ottobre 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Archivio Foto Interattivo",
                        description = "Confronti settimanali prima e dopo."
                    ),
                    LocalizedReleaseHighlight(
                        title = "HUD Ciclo Luce su Orologio",
                        description = "Timer 18/6, 12/12 e 20/4 in tempo reale."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Matrice Attività GitHub",
                        description = "Griglie visive a 16 settimane, mensili e annuali."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Esportazione Report Testo",
                        description = "Condivisione offline in formato .txt."
                    )
                ),
                architecturalSummary = "100% Locale • Zero Cloud • Material 3 Expressive"
            ),
            LocalizedReleaseStrings(
                version = "v0.9",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "Motore Fotoperiodo & Avvisi",
                date = "Ottobre 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Preset Cicli",
                        description = "Routine pronte per Germoglio, Veg, Fioritura e Auto."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Allarmi Locali Precisi",
                        description = "Notifiche offline per acqua e cambio luce."
                    )
                ),
                architecturalSummary = "Sincronizzato con l'orologio di sistema Android."
            ),
            LocalizedReleaseStrings(
                version = "v0.8",
                badgeKind = ReleaseBadgeKind.FOUNDATION,
                releaseTitle = "Fondamenta & Tema Monet",
                date = "Ottobre 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Barra di Navigazione Flottante",
                        description = "Ergonomica per uso con una sola mano."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Colori Dinamici & Tema Scuro",
                        description = "Supporto completo per Android 12+."
                    )
                ),
                architecturalSummary = "Superfici piatte ad alto contrasto • Tipografia Material 3."
            )
        )
    )
}
