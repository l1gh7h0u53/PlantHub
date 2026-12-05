# Full 28-Language Internationalization & Localization Suite

PlantHub will introduce a complete multiplatform localization architecture supporting 28 languages with instant in-app switching, automatic device-locale detection, locale-collated alphabetical sorting, full right-to-left (RTL) layout adaptation, native date/12h-24h/decimal formatting with standard `0–9` digits, and full translation coverage across every screen, notification, live timer status chip, feature tour, privacy disclosure, and release note history.

---

### User Review & Critical Decisions

> [!IMPORTANT] All four design and scope choices were confirmed during clarification and govern this plan.

- **Confirmed Decision 1 — Full-Screen Searchable Selector**: Tapping the Language pill in Settings opens a dedicated full-screen selector view with a top search bar, live filtering, and back-gesture dismissal.
- **Confirmed Decision 2 — Clean Localized Naming**: Each language item displays its localized name in the currently selected language only, with no flag emojis.
- **Confirmed Decision 3 — Native Formatting Scope**: Dates, 12h/24h time conventions, and decimal separators adapt to the active locale while preserving standard Western `0–9` digits across all scripts (including Arabic, Persian, Bengali, and Hindi).
- **Confirmed Decision 4 — 100% Translation Coverage**: Every user-facing string—including Plants, Tracker, Vault, Settings, Feature Tour, Privacy & Philosophy, Android notifications, Live Timer Status Chip, and all historical `v0.9`–`v1.9.0` Release Notes—is fully translated across all 28 languages.

---

### 1. Overview & Core Concept

- **What It Does**: Transforms PlantHub from an English-only application into a globally localized cultivation tracker across Android and shared Kotlin Multiplatform targets. On first launch, PlantHub automatically selects the language matching the device's system locale (falling back to English if unsupported) and lets growers switch languages anytime without losing state or requiring manual restarts.
- **Target Audience / Persona**: Home cultivators and botanical hobbyists worldwide across Latin, Cyrillic, Arabic/Persian RTL, Indic, Thai, and CJK scripts who want accurate horticultural terminology, native date/time/decimal formatting, and accessible layout mirroring.
- **Key Value**: Growers get consistent, instantaneous localization across both Compose screens and Android system surfaces (notifications, exact alarm broadcasts, and the Android 16 status bar live chip), while keeping database schemas and backup portability completely language-neutral.

---

### 2. User Experience & Visual Design

- **Key User Flows**:
  1. **Automatic First-Launch Selection**: When no manual language preference is stored, PlantHub inspects the OS locale (handling regional script/variant mappings such as Simplified vs. Traditional Chinese, Tagalog/Filipino, and Norwegian Bokmål) and activates the matching language immediately, including RTL mirroring for Arabic and Persian.
  2. **Settings Language Pill**: Inside Settings, directly above the *Local Care Alerts & Photoperiod Alarms* card, a prominent fully rounded pill-shaped selector displays the language icon, localized "Language" label, the currently active language's localized name, and a directional chevron.
  3. **Full-Screen Language Selector**:
     - Tapping the pill transitions smoothly into a full-screen Material 3 Expressive surface with edge-to-edge safe-area insets and system Back button support.
     - A pinned top bar houses a back navigation button, localized screen title, and a rounded pill search bar with instant clear action.
     - Below the search bar, all 28 languages are listed in alphabetical order according to the **currently active language's collation rules**, displaying each language's localized name only (no flag emojis) with minimum 48dp touch targets and an active checkmark pill highlight.
     - Selecting any language immediately persists the choice, updates the entire UI and layout direction, refreshes any active Live Timer Status Chip notification, and returns cleanly to Settings.
- **Visual Identity & Theme**:
  - *Aesthetic Direction*: Material 3 Expressive botanical craft—preserving PlantHub's dark/light emerald-and-amber token system and clean rounded containers.
  - *Typography & Script Support*: Uses system fallback font stacks (`FontFamily.Default`) with `sp` scaling so Latin, Extended Latin (Czech, Polish, Icelandic, Vietnamese), Cyrillic (Russian, Ukrainian), RTL Arabic/Persian, Indic (Bengali, Hindi), Thai, and CJK (Simplified Chinese, Traditional Chinese, Japanese, Korean) glyphs render crisply without clipping.
  - *Component Styling & Layout*: Fully rounded `CircleShape` pill for the Settings trigger and search bar, high-contrast selected-row containers respecting the silent OS-synced accessibility contrast layer, `AutoMirrored` directional icons for RTL parity, and `WindowInsets.safeDrawing` / `navigationBarsPadding()` compliance.
- **Interactive Feedback & Motion**:
  - Spring-based transition between Settings and the full-screen Language Selector, animated list filtering as search queries narrow the 28-item list, friendly empty-search state when no language matches, and immediate toast/visual confirmation when switching locales.

---

### 3. Key Product Decisions & Trade-Offs

- **Decision 1 — Multiplatform Type-Safe Localization Engine vs. Android XML-Only Strings**
  - *Chosen Approach*: Build a centralized, strongly typed localization registry inside the shared KMP layer, paired with a `CompositionLocal` provider (`LocalAppStrings`, `LocalAppLanguage`, `LocalLayoutDirection`) for Compose and synchronous preference-backed lookup for Android services/notifications.
  - *Why*: Shared KMP screens (Feature Tour, Privacy Disclosure, Bottom Bar, Photoperiod Gauge, Heatmap Grid, Quick Care Bar) and Android background components (Live Ticker Service, Alarm Receiver, Notification Helper) cannot share Android `res/values-*` XML resources cleanly across targets or update instantaneously without Activity recreation. A unified Kotlin registry guarantees zero missing keys at compile time and 100% parity everywhere.
  - *Alternatives Considered*: Using Android `values-xx/strings.xml` alone was rejected because it leaves all shared KMP UI and iOS/Desktop targets untranslated and fragments notification/tour copy.
- **Decision 2 — Enum Key Storage vs. Display Translation**
  - *Chosen Approach*: Keep persisted Room enum names (`GrowthStage`, `CareActionType`) and JSON/CSV backup identifiers stable in English/canonical form while mapping all display labels, presets, substrate names, and reports through the active localization strings.
  - *Why*: Switching languages must never corrupt existing SQLite rows, care logs, or ZIP/CSV backups across migrations.
  - *Alternatives Considered*: Persisting translated labels directly in Room was rejected because changing languages would break filtering, history badges, and backup restores.
- **Decision 3 — Locale Collation & Latin-Digit Formatting (`-u-nu-latn`)**
  - *Chosen Approach*: Sort the 28 languages using platform locale collation (`Collator` on JVM/Android, `localizedStandardCompare` on iOS) on their localized names, and configure `SimpleDateFormat` / `DecimalFormat` / `NSDateFormatter` / `NSNumberFormatter` with the active BCP-47 tag plus Latin numbering extension (`-u-nu-latn`).
  - *Why*: Guarantees culturally accurate alphabetical order per language (e.g., German umlauts, Czech diacritics, Swedish `Å/Ä/Ö`, Japanese kana/kanji, Arabic/Persian/Indic collation) and native month/weekday names, 12h/24h clocks, and decimal separators while honoring the requirement to keep Western `0–9` digits everywhere.
  - *Alternatives Considered*: Hardcoding a single English sort order or `Locale.US` date/number patterns would violate alphabetical sorting in the active language and native formatting requirements.
- **Decision 4 — Modular Per-Language Domain Bundles**
  - *Chosen Approach*: Split translations into focused sub-bundles per domain (Core & Navigation, Garden & Tracker, Vault & Analytics, Settings & Backups, Feature Tour & Privacy, Notifications & Live Chip, and Release Notes History) rather than monolithic files.
  - *Why*: Keeps every source file compact, readable, and easy to audit across 28 languages × full historical changelogs without creating unwieldy multi-thousand-line files.
  - *Alternatives Considered*: Single flat files per language would exceed practical maintainability limits once all historical release logs (`v0.9`–`v1.9.0`) are included.

---

### 4. Technical Architecture & Data Strategy *(Technical Reference)*

- **Architecture & Component Diagram**:

```
┌──────────────────────────────────────────────────────────────────────┐
│                       Device OS Locale / Prefs                       │
│         (Auto-match on first launch; persisted override key)         │
└───────────────────────────────────┬──────────────────────────────────┘
                                    ▼
┌──────────────────────────────────────────────────────────────────────┐
│                    Shared KMP Localization Core                      │
│  ┌────────────────────┐  ┌──────────────────┐  ┌──────────────────┐  │
│  │ AppLanguage (28)   │  │ AppStrings Graph │  │ PlatformLocale   │  │
│  │ BCP-47, RTL flag   │  │ Core/UI/Tour/    │  │ Collation Sort,  │  │
│  │ Localized Name Map │  │ Privacy/Changelog│  │ 12/24h & Decimal │  │
│  └─────────┬──────────┘  └────────┬─────────┘  └────────┬─────────┘  │
└────────────┼──────────────────────┼─────────────────────┼────────────┘
             │                      │                     │
   ┌─────────▼──────────────────────▼─────────────────────▼─────────┐
   │        Compose Root (MainActivity & PlantHubSharedHost)        │
   │  CompositionLocalProvider(LocalAppStrings, LocalLayoutDirection│
   │     LocalAppLanguage) + Live RTL Flip (ar, fa)                 │
   └──┬───────────────────────┬─────────────────────────────────┬───┘
      │                       │                                 │
      ▼                       ▼                                 ▼
┌──────────────┐   ┌───────────────────────┐   ┌───────────────────────┐
│ All Screens  │   │ Settings Language     │   │ Android Background    │
│ Home/Tracker │   │ Pill (Above Alerts)   │   │ NotificationHelper,   │
│ Vault/Tour/  │   │   └─► Full-Screen     │   │ TickerService &       │
│ Privacy/Logs │   │       Searchable List │   │ AlarmReceiver         │
└──────────────┘   └───────────────────────┘   └───────────────────────┘
```

- **Data Model & State**:
  - **Language Registry**: Sealed/enum `AppLanguage` defining all 28 supported locales (`ARABIC`, `BENGALI`, `CHINESE_SIMPLIFIED`, `CHINESE_TRADITIONAL`, `CZECH`, `DANISH`, `DUTCH`, `ENGLISH`, `FILIPINO`, `FINNISH`, `FRENCH`, `GERMAN`, `HINDI`, `ICELANDIC`, `ITALIAN`, `JAPANESE`, `KOREAN`, `NORWEGIAN`, `PERSIAN`, `POLISH`, `PORTUGUESE`, `RUSSIAN`, `SPANISH`, `SWEDISH`, `THAI`, `TURKISH`, `UKRAINIAN`, `VIETNAMESE`), each carrying its canonical BCP-47 tag and `isRtl` flag (`true` for Arabic and Persian).
  - **Preference Persistence**: `PlantViewModel` exposes `selectedLanguage: StateFlow<AppLanguage>` backed by `SharedPreferences` (`key_app_language`, defaulting to `null` / auto-detected device locale). Changing language updates the state flow immediately, updates platform default formatting context, and triggers a live refresh of any active photoperiod notification chip.
  - **Localized Language Name Matrix**: Each of the 28 language bundles supplies the localized names of all 28 languages in that target language, enabling exact alphabetical sorting via platform collation when rendered in the active language.
- **Interactive Component & State Mapping**:
  - **Settings Pill Trigger**: Positioned at the top of Settings preferences directly above the Alerts & Alarms group (`CircleShape`, ripple feedback, active language label). Tapping opens the full-screen selector state.
  - **Full-Screen Selector**: Uses `BackHandler` to close on system Back, holds local `searchQuery` state, filters the locale-collated list of 28 languages in real time by localized name (case- and diacritic-insensitive matching plus optional BCP-47 tag match while rendering strictly the localized name without flags), highlights the active language, and invokes `viewModel.setAppLanguage(language)` on tap.
  - **Native Formatting Pipeline**: Multiplatform `PlatformTime` and number/unit formatters resolve localized date strings, 12h/24h switch times, duration units (`h`/`m`/`s` localized), and decimal values (`pH`, `potSizeLiters`, `heightCm`, `growthDelta`) using `-u-nu-latn` (`0–9` digits) across Android, Desktop, and iOS.
  - **RTL & Accessibility Integration**: Root `CompositionLocalProvider` switches `LocalLayoutDirection` between `Ltr` and `Rtl`; directional icons use `Icons.AutoMirrored`, `LightCycleGauge` / `GithubHeatmapGrid` preserve geometric readability and localized TalkBack descriptions, and mixed numeric telemetry (`18/6`, `12.5 cm`, `500 mL`) renders cleanly without bidi scrambling.
- **Background Notifications & Live Chip**:
  - `NotificationHelper`, `LightCycleTickerService`, and `LightCycleAlarmReceiver` resolve `AppStrings` from the persisted `key_app_language` preference (or device locale if unset), translating channel names/descriptions, 48h watering reminders, lights-off maintenance alerts, live shade headers/progress text, and compact status chip tags (`WAIT`, `PAUSE`, `PAUSED`, time units).
