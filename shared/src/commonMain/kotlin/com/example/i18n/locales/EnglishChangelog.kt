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
 * English release history bundle lazily loaded when opening the changelog screen.
 *
 * Yes, even the historical release notes are translated across 28 languages because
 * half-measures stopped being an option three milestones ago.
 */
val EnglishChangelog: ChangelogStrings by lazy {
    ChangelogStrings(
        screenTitle = "Release Notes",
        screenSubtitle = "What's new and improved in PlantHub",
        dialogTitle = "Release Log",
        dialogSubtitle = "Version history & architectural upgrades",
        closeButton = "Close Release Log",
        architectureHeader = "Architecture",
        statusCurrent = "CURRENT",
        statusStable = "STABLE",
        statusFoundation = "FOUNDATION",
        releases = listOf(
            LocalizedReleaseStrings(
                version = "v2.0.1",
                badgeKind = ReleaseBadgeKind.CURRENT,
                releaseTitle = "Automatic Tablet & Foldable Adaptive Mode, Hinge-Safe Panes & Multi-Column Polish",
                date = "December 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Zero-Toggle Adaptive Breakpoint & Posture Engine",
                        description = "Added a shared container-aware AdaptiveWindowSpec engine paired with Jetpack WindowManager WindowInfoTracker so Compact, Medium (>= 600dp), Expanded (>= 840dp), Book, and Tabletop layouts activate automatically without manual toggles."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Side-by-Side Plants Fleet & Live Light Tracker",
                        description = "Paired Plants Fleet alongside the live Light Tracker on Expanded tablets and Book-posture foldables, hid redundant selector chips in dual-pane mode, added 2-column Medium fleet rows, and split Tracker cleanly across Tabletop folds."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Multi-Column Photo Vault, Settings & Language Grid",
                        description = "Upgraded Photo Vault into responsive 2- and 3-column grids with side-by-side Expanded analytics, arranged Settings into two balanced columns, and widened the Language Selector grid and Lightbox bounds."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Hinge-Safe Navigation, RTL Flip & Pill Reflow",
                        description = "Widened the Floating Bottom Bar with tab splitting across vertical folds, flipped physical Book Start/End panes automatically in RTL, added FlowRow fallback for narrow pill groups, and kept Onboarding and Biometric Lock clear of creases."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Adaptive Bug Fixes & Verification Suite",
                        description = "Fixed AdaptiveWindowSpec posture property mismatches, Settings block lambda scoping, and Book hinge tab spacing, backed by new Robolectric and unit tests in AdaptiveLayoutSpecTest."
                    )
                ),
                architecturalSummary = "KMP AdaptiveWindowSpec • WindowInfoTracker Book & Tabletop • Side-by-Side Fleet + Tracker • Multi-Column Vault & Settings • RTL Hinge Flip • App Version 2.0.1"
            ),
            LocalizedReleaseStrings(
                version = "v2.0.0",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "Global 28-Language i18n, True RTL, Biometric Vault Lock & Expressive Pill Polish",
                date = "December 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Full 28-Language Localization Suite",
                        description = "Translated every screen, notification, Live Timer Chip, tour, privacy card, and changelog across 28 languages with device-locale auto-detection, active-locale sorting, and 0–9 native date/time/decimal formatting."
                    ),
                    LocalizedReleaseHighlight(
                        title = "True End-to-End RTL & Cursive Safety",
                        description = "Added live Arabic and Persian layout/OS sync, RTL-mirrored photoperiod gauges and Vault charts, Bidi-isolated mixed telemetry, cursive-safe zero letter spacing, and universal Play icon orientation."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Biometric App & Photo Vault Lock",
                        description = "Protected the Photo Vault and entire app behind fingerprint, face unlock, or device credentials with background auto-lock and FLAG_SECURE screen-capture shielding."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Barrier-Free Bouncy Pill Settings",
                        description = "Upgraded Theme, Monet, Alerts, and Live Chip selectors into full-pill toggles with spring bounce physics and color morphing, removing the outer capsule barrier for a cleaner Settings layout."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Stable Cleanup & Smart Permissions",
                        description = "Removed Beta Test Alerts and starter seed cultivars so fresh installs open cleanly empty with an add-plant prompt, while prompting notification permissions automatically when enabling alerts."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Bug Fixes, Docs & Quiet Easter Eggs",
                        description = "Fixed coroutine/SQLite teardown races and RTL chart hit-testing, expanded codebase commentary, and quietly slipped a few unadvertised secrets into the corners for curious explorers."
                    )
                ),
                architecturalSummary = "28-Language KMP i18n • True RTL & Bidi • BiometricPrompt & FLAG_SECURE • Barrier-Free M3 Pills • Clean Fresh-Install Start • App Version 2.0.0"
            ),
            LocalizedReleaseStrings(
                version = "v1.9.0",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "Emergency Plant Edit, Full-Stack Engine Performance & Stability Polish",
                date = "November 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Emergency Plant Edit in Tracker",
                        description = "Replaced the Tracker Share button with a compact Material 3 Expressive two-step confirmation flow so you can override Plant Identifier, Strain, and Day counter during restarts without wiping existing care logs or photos."
                    ),
                    LocalizedReleaseHighlight(
                        title = "SQLite WAL & Batched Restoration",
                        description = "Enabled SQLite Write-Ahead Logging and memory temp store for Room, batched JSON/CSV/ZIP restore inserts inside atomic transactions, and moved auto-backups to .tmp-staged files."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Zero-Waste Photoperiod Ticker & Isolated UI",
                        description = "Demand-gated the 1-second timer ticker so idle gardens wake zero coroutines, evaluated photoperiod states cleanly in memory, fixed background service preference sync, and isolated LivePhotoperiodSection recompositions."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Off-Main-Thread I/O & Downsampled Photo Vault",
                        description = "Moved photo imports, file availability checks, debounced backups, and export/import streams onto background dispatchers while bounding Photo Vault and analytics thumbnail decoding sizes."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Cached Formatters, Bounded Heatmaps & Chart Buffers",
                        description = "Introduced ThreadLocal date/calendar formatters (cached NSDateFormatter on iOS), window-bounded heatmap calculations with keyed cells, and reused Canvas Path/PathEffect buffers in gauges and charts."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Crash Fixes & Quiet Under-the-Hood Polish",
                        description = "Fixed a Settings FlowRow NoSuchMethodError crash, refined layout polish, and quietly tucked an unadvertised little OS-aware visual secret under the hood for curious eyes."
                    )
                ),
                architecturalSummary = "Emergency Tracker Edit • SQLite WAL & Batched Room TX • Demand-Gated Ticker • Downsampled Coil Decode • Cached Formatters & Canvas Buffers • App Version 1.9.0"
            ),
            LocalizedReleaseStrings(
                version = "v1.8.0",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "Technical Logic Architecture, Security Audit Certification, Open-Source Licensing & Engine Polish",
                date = "October 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Kotlin Multiplatform (KMP) & Compose Multiplatform Core",
                        description = "Migrated the Room SQLite database (with BundledSQLiteDriver), domain models, photoperiod engine, heatmap calculator, theme tokens, and shared CMP UI components into :shared targeting Android, Desktop JVM, and iOS."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Redesigned Feature Tour & Collision-Free Alignment",
                        description = "Rewrote the Feature & Functions Tour with friendly bullet cards and spaced Simple Guide / Technical Details sections, removed obvious tap/unfold hints, and added flexible weight bounds across Settings and Vault headers."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Comprehensive Technical Logic & Inline Architectural Comments",
                        description = "Added extensive KDoc and mathematical notes across all Room DAOs, AppDatabase, LightCycleEngine, and PlantViewModel explaining 24h circular modulo timers, epoch drift compensation, cascade foreign keys, and O(1) dry-back index queries."
                    ),
                    LocalizedReleaseHighlight(
                        title = "100% Offline Air-Gapped Security Verification & MIT License",
                        description = "Conducted rigorous security and manifest audit confirming zero network permissions, zero external telemetry or secret leaks, strict local SQLite/photo sandboxing, and official MIT open-source licensing."
                    ),
                    LocalizedReleaseHighlight(
                        title = "High-Contrast Dark Mode & Monet Dynamic Contrast Guarantee",
                        description = "Solid bright filled containers with high-contrast dark text (#261900 / #00210B) across Photo Vault milestone lock banners and cultivar growth stages, plus 100% luminance unselected navigation tabs."
                    )
                ),
                architecturalSummary = "Kotlin Multiplatform (:shared Android/Desktop/iOS) • Room KMP & BundledSQLiteDriver • Redesigned Bullet Feature Tour • Inline Technical Logic Documentation • Monet AAA Contrast Tokens • App Version 1.8.0"
            ),
            LocalizedReleaseStrings(
                version = "v1.7",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "Interactive Onboarding Tour, Collapsible Export/Import Hub, Cultivar Ergonomics & High-Contrast System",
                date = "October 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Full-Fidelity Photo Vault & Database ZIP Backup Bundle",
                        description = "Export and restore entire cultivation databases bundled with uncompressed, full-resolution milestone photos in portable .zip archives, preserving authentic visual fidelity across device migrations."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Universal CSV Auto-Detection & Resilient Ingestion",
                        description = "Automatically identifies standalone CSV tables without section tags, normalizes camelCase, snake_case, and human-friendly headers, and guarantees zero data drops via automatic primary cultivar linking."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Interactive First-Launch Onboarding Carousel",
                        description = "Guided multi-step tour explaining photoperiod lighting, M3 care ledgers, photo vaults, and backup portability in simple and technical English. Replayable anytime from Settings."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Clean Garden Zero-State with Quick Launch",
                        description = "Removed automated starter plant seeding on fresh launch, providing a clean, uncluttered garden with a centered 'Add First Plant' action."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Collapsible Export/Import Hub in Settings",
                        description = "Unified manual file exports, full ZIP backups, and restore operations under a single, animated collapsible 'Export/Import' card."
                    ),
                    LocalizedReleaseHighlight(
                        title = "New Cultivar Profile UI Refinements",
                        description = "Alphabetized botanical icons, M3 Expressive substrate popup list with segmented gaps and filled items, compact growth stage pills, and a red pill-shaped Cancel button."
                    ),
                    LocalizedReleaseHighlight(
                        title = "High-Contrast Dark Mode & Monet Readability Overhaul",
                        description = "Elevated text contrast across the Floating Bottom Menu Bar, Photo Vault cards, and Change Growth Stage dialog, eliminating dark-on-dark legibility issues across standard dark and dynamic Monet schemes."
                    )
                ),
                architecturalSummary = "Standalone ZIP Photo Bundling • Multi-Table CSV Auto-Detection • Interactive Feature Carousel • Clean Zero-State Garden • Collapsible Export/Import Hub • M3 Segmented Substrate List • Red Pill Cancel Button • High-Contrast Dark/Monet Theming"
            ),
            LocalizedReleaseStrings(
                version = "v1.6.1",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "Full JSON & Multi-Table CSV Cultivation Ledger Import Engine",
                date = "October 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Paired Manual Import Action Row in Settings",
                        description = "Added an ergonomic 'Manual Import / Restore' row directly beneath export controls with fully rounded pill-shaped buttons for 'Import JSON' (tertiaryContainer) and 'Import CSV' (outlined)."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Universal Multi-Table CSV Auto-Detection",
                        description = "Implemented section-aware CSV parsing that automatically detects and extracts # TABLE: PLANTS, CARE_LOGS, PHOTOS, and REMINDER_SETTINGS, while supporting single-table cultivar CSVs."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Multi-Schema Key & Wrapped Object Ingestion",
                        description = "Transparently resolves JSON backup formats supporting both careLogs/logs, photos/photoEntries, and reminderSettings/reminders, as well as wrapped root data structures."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Automatic Primary Cultivar Linking for Foreign Keys",
                        description = "Preserves 100% of care logs and milestone entries by automatically associating unlinked legacy plant IDs to the first restored cultivar, preventing SQLite foreign-key constraint rejections."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Resilient Botanical Photo Placeholders",
                        description = "Milestone entries with missing local image files now render beautiful botanical checkpoint cards preserving full day numbers, growth stage badges, canopy height metrics, and observation logs."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Pre-Import Safety Preview & Confirmation Modal",
                        description = "Inspects and previews exact record counts for cultivars, care logs, photos, and reminder schedules before replacing records, preventing accidental data loss."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Immediate Chronological Timeline Expansion",
                        description = "Automatically toggles the care ledger to full history mode upon import so all restored historical watering, misting, feeding, and LST events are immediately visible."
                    )
                ),
                architecturalSummary = "Full JSON & Multi-Table CSV Import • SAF Document Picker • Multi-Schema Key Ingestion • Automatic Cultivar ID Remapping • Botanical Photo Checkpoint Placeholders • Clean Database Replacement"
            ),
            LocalizedReleaseStrings(
                version = "v1.6",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "M3 Expressive Outlined Connected Groups, Background Ticker Service & Rounded Botanical Aesthetics",
                date = "October 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Material 3 Expressive Outlined Connected Button Groups",
                        description = "Re-architected connected button groups strictly following official M3 Expressive guidelines with an outlined container, interior segment dividers, independent pressed shape compression, and animated selection shape morphing between round and square."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Continuous Live Status Chip Background Service",
                        description = "Implemented LightCycleTickerService to continuously update the Android 16 live status countdown in the status bar and lock screen without freezing when closing the app, combined with zero-delay clock recalculation on resume."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Unified Settings Connected Button Groups",
                        description = "Converted 2-Day Care & Watering Alerts (Alerts / No Alerts) and Live Timer Status Chip (Live Chip / No Chip) into connected button groups matching Theme Mode and Monet Dynamic Colors."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Condensed Growth Stage Switcher Dialog",
                        description = "Redesigned the Change Growth Stage dialog into compact single-line pill rows with adjacent photoperiod hour badges (CircleShape), eliminating redundant horizontal whitespace."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Streamlined Cultivation Care Options",
                        description = "Refined quick cultivation action tiles into compact dimensions with reduced padding and fully rounded pill contours (24dp and 26dp) for an ergonomic, tactile feel."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Fully Rounded Dialogs & Care Action Ledgers",
                        description = "Upgraded Today's Care Action logged entries, Photo Vault Checkpoint inputs (20dp), Observation Notes alignment, and all commit and cancel action buttons to fully rounded CircleShape styling."
                    )
                ),
                architecturalSummary = "M3 Expressive Outlined Connected Groups • LightCycleTickerService Background Sync • Rounded Dialogs & Pill Buttons • Condensed Stage Selector • Zero-Lag System Clock Resume"
            ),
            LocalizedReleaseStrings(
                version = "v1.5",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "M3 Expressive Connected Groups, Android 16 Wavy Notification ProgressStyle & Background Alarm Transitions",
                date = "October 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Android 16 Notification Wavy ProgressStyle",
                        description = "Integrated the official Android 16 (API 36) Notification.ProgressStyle with phase segments and dynamic tracker icon for photoperiod notifications, with graceful standard progress fallback on earlier Android versions."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Material 3 Expressive Connected Button Groups",
                        description = "Upgraded Theme Mode (Dark / Light / System) and Monet Dynamic Colors (Monet vs Standard) into adaptive connected button groups featuring interactive shape-morphing physics on press and selection with compact touch targets."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Fully Rounded Aesthetics across Tracker & Controls",
                        description = "Refined Quick Care actions, Photoperiod timer controls (Start, Pause, Reset, Resume), and Activity Matrix view chips (16 Weeks, Yearly, Month Focus) with fully rounded pill shapes for an inviting, expressive visual feel."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Live Status Chip with Sun & Moon Icons + Live Ticking Countdown",
                        description = "Upgraded the Live Updates Status Chip to display official Material Symbols Light Mode (Sun) for Lights ON and Nightlight (Moon) for Lights OFF, paired with a live ticking countdown timer."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Background AlarmManager Phase Transitions & Sync",
                        description = "Introduced LightCycleAlarmReceiver with exact alarms at the phase boundary, preventing negative timers (-00:01) by instantly transitioning phases, combined with battery-conscious 1-minute progress syncing when the app is closed."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Streamlined Single-Line Compact Alert Notifications",
                        description = "Redesigned 48h watering alerts, photoperiod maintenance alerts, and care reminders into clean, single-line notifications eliminating multi-paragraph text clutter while showing cultivar name and essential care actions."
                    )
                ),
                architecturalSummary = "Android 16 Notification.ProgressStyle • M3 Expressive Connected Button Groups • Fully Rounded Tracker Components • Sun/Moon Live Chip Countdown • Background AlarmManager Exact Transitions"
            ),
            LocalizedReleaseStrings(
                version = "v1.4",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "Live Update Status Chip Notification, Full DB Export, Light Maintenance Pause & Growth Stage Switcher",
                date = "October 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Live Update Notification & Status Bar Chip",
                        description = "Android 16 promoted ongoing live update notification featuring a compact real-time photoperiod status chip in the Android status bar and lock screen. Displays remaining on/off countdown, next switch time, and phase progress without unlocking the phone."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Room Database JSON & CSV Export",
                        description = "Export all local cultivation data—including plants, care logs, photos, and settings—to JSON or multi-table CSV files via Android Storage Access Framework destination picker for safe local backups."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Light Cycle Maintenance Auto-Pause & Resume",
                        description = "Photoperiod lights automatically pause when the dark phase ends so growers can perform plant care and maintenance. Includes a dedicated notification and a 'Resume Light Cycle' confirmation dialog before starting the next day's on-phase."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Bi-Daily 48h Watering & Hydration Alerts",
                        description = "Background monitor tracks the time elapsed since each cultivar's last watering or feeding, dispatching care reminders when 48 hours have passed. Fully toggleable with on-demand test alerts."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Day-Scoped Care Timeline in Tracker",
                        description = "Tracker screen timeline defaults cleanly to today's care actions, keeping daily management uncluttered while preserving complete historical records in the Activity Matrix ledger and allowing an instant toggle to view all history."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Growth Stage Dialog & Quick Chips Removal",
                        description = "Removed accidental quick-selection chips on plant cards so cultivars can only transition growth stages through the dedicated interactive stage dialog with confirmation, protecting grow logs from accidental stage mutations."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Hybrid Substrate Selector in New Cultivar Profile",
                        description = "Cultivar creator features an ExposedDropdownMenuBox populated with standard media (Living Soil, Coco Coir/Perlite, Hydroponic DWC) while maintaining an editable text field for custom grower recipes."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Adaptive Material 3 Light Turn-On Time Picker",
                        description = "Transformed numeric hour input into an expressive Material 3 TimePicker dialog with 12-hour AM/PM formatting and responsive dial/input layout."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Interactive Elapsed Days Progression Curve in Vault",
                        description = "Expandable analytics card in the Vault charting cumulative days elapsed since the first photo checkpoint, featuring interactive node inspection with photo thumbnails and date badges."
                    )
                ),
                architecturalSummary = "Android 16 Live Updates (POST_PROMOTED_NOTIFICATIONS & Status Chip) • SAF JSON/CSV Exporters • Lifecycle Light Pause Engine • 48h Care Alert Scheduler"
            ),
            LocalizedReleaseStrings(
                version = "v1.3",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "Private Camera Sandbox, 7-Day Milestone Lock & M3 Expressive Overhaul",
                date = "October 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Private Camera Sandbox Storage",
                        description = "Direct system camera capture saves photos strictly into private internal app sandbox storage, never cluttering or leaking into the phone's public gallery or Google Photos."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Automated Room Photo Persistence",
                        description = "Daily photos taken via the camera or imported via Photo Picker are automatically registered into the Room database, keyed by date, cultivar ID, growth stage, day number, and canopy height."
                    ),
                    LocalizedReleaseHighlight(
                        title = "7-Day Milestone Locking & Comparison",
                        description = "Vault displays daily progress shots during the first 7 days, then locks intermediate daily photos to focus strictly on locked 7-day milestone comparison checkpoints (Day 1, 7, 14, 21...)."
                    ),
                    LocalizedReleaseHighlight(
                        title = "M3 Expressive Settings & Vault Redesign",
                        description = "Appearance, Local Care Alerts, and Offline Storage re-engineered with tonal badges, live sandboxing indicators, and streamlined switches. Renamed to Monet Dynamic Colors."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Plant Data Update Preservation",
                        description = "User cultivars and custom crops are remembered and preserved in local Room tables across app updates without resetting to standard starter examples."
                    ),
                    LocalizedReleaseHighlight(
                        title = "M3 Expressive Speed Dial Camera FAB",
                        description = "Consolidated dual Vault FABs into a single compact Camera FAB that smoothly morphs shape and color, springs into a close icon on tap, and vertically expands Attach Photo and Take Daily Photo options."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Privacy Highlights Accordion & Disclosure Modal",
                        description = "Inline expandable highlights accordion for Privacy & Philosophy in Settings, paired with a full solo vibecoder terms & offline data sovereignty disclosure dialog."
                    )
                ),
                architecturalSummary = "Hardware-Sandboxed Private Image Storage • 7-Day Milestone Lock Engine • 100% Offline SQLite Room Persistence • M3 Expressive Design"
            ),
            LocalizedReleaseStrings(
                version = "v1.2",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "Official Cannabis Icon, Fluid Bouncy Navigation & Form Polish",
                date = "October 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Official Google Fonts Cannabis Icon",
                        description = "Native Material Symbols Outlined vector cannabis icon validated for Android 13+ Minimal and Themed Icons."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Fluid Bouncy Bottom Menu Bar",
                        description = "Snappy spring bounce physics with subtle scale pulse and smooth indicator slide; streamlined to 4 ergonomic tabs."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Elevated Floating Action Buttons",
                        description = "Add Plant FAB on Plants and Attach Photo FAB on Vault float 96.dp above the bottom navigation bar without collision."
                    ),
                    LocalizedReleaseHighlight(
                        title = "New Cultivar Profile Form Polish",
                        description = "2x2 growth stage grid avoiding text squishing, tactile A.M./P.M. toggle for Light Turn-On Hour, simplified Notes & Strategy label, fully rounded buttons."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Integrated Changelog in Settings",
                        description = "Changelog and release notes moved inside Settings with expandable accordion preview and full historical viewer popup."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Notification Engine & Theme Persistence",
                        description = "Dedicated vector notification icon, high priority channel, and persistent SharedPreferences for Monet dynamic color & Dark/Light theme."
                    )
                ),
                architecturalSummary = "100% Offline SQLite Room Database • Material 3 Expressive Design • Zero External Dependencies"
            ),
            LocalizedReleaseStrings(
                version = "v1.0",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "Production Launch & Expressive UI",
                date = "October 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Interactive Photo Progression Vault",
                        description = "Take or attach canopy photos with mandatory capture protection and unlock 7-day before/after growth reviews."
                    ),
                    LocalizedReleaseHighlight(
                        title = "System-Clock Light Cycle HUD",
                        description = "Real-time countdown gauge for 18/6, 12/12, and 20/4 photoperiods with intuitive Start, Pause, and Reset controls."
                    ),
                    LocalizedReleaseHighlight(
                        title = "GitHub Care Heatmap Matrix",
                        description = "Visual 16-week, monthly, and yearly activity grids capturing daily watering, spraying, and nutrient commits."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Offline Text Report Exporter",
                        description = "Generate and share clean plain-text cultivation logs (.txt) without any cloud accounts or trackers."
                    )
                ),
                architecturalSummary = "100% On-Device Room Database • Zero Cloud Dependencies • Material 3 Expressive Design"
            ),
            LocalizedReleaseStrings(
                version = "v0.9",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "Photoperiod Engine & Smart Alerts",
                date = "October 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Cannabis Cycle Presets",
                        description = "Pre-configured routines for Seedling, Vegetative (18/6), Flowering (12/12), and Autoflower (20/4)."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Precise Local Alarms",
                        description = "On-device notifications for watering schedules and photoperiod transitions without internet connection."
                    )
                ),
                architecturalSummary = "Synchronized with Android system clock for resilient background tracking."
            ),
            LocalizedReleaseStrings(
                version = "v0.8",
                badgeKind = ReleaseBadgeKind.FOUNDATION,
                releaseTitle = "Core Foundation & Monet Theme",
                date = "October 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Floating Bottom Menu Scaffold",
                        description = "Elevated floating navigation bar keeping screens uncluttered and ergonomic for one-handed operation."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Dynamic Color & Dark Mode",
                        description = "Full support for Dark Mode, Light Mode, and Android 12+ wallpaper dynamic color extraction."
                    )
                ),
                architecturalSummary = "Strictly zero gradients • High contrast flat surfaces • Clean Material 3 typography."
            )
        )
    )
}
