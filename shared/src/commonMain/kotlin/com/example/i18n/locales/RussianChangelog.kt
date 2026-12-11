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
 * Russian release history bundle lazily loaded when opening the changelog screen.
 *
 * Yes, even the historical release notes are translated across 28 languages because
 * half-measures stopped being an option three milestones ago.
 */
val RussianChangelog: ChangelogStrings by lazy {
    ChangelogStrings(
        screenTitle = "Примечания к выпуску",
        screenSubtitle = "Что нового и улучшенного в PlantHub",
        dialogTitle = "Журнал версий",
        dialogSubtitle = "История релизов и обновления архитектуры",
        closeButton = "Закрыть журнал",
        architectureHeader = "Архитектура",
        statusCurrent = "ТЕКУЩАЯ",
        statusStable = "СТАБИЛЬНАЯ",
        statusFoundation = "ОСНОВА",
        releases = listOf(
            LocalizedReleaseStrings(
                version = "v2.0.1",
                badgeKind = ReleaseBadgeKind.CURRENT,
                releaseTitle = "Автоматический режим для планшетов и складных экранов, безопасные у сгиба панели и многоколоночный интерфейс",
                date = "Декабрь 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Адаптивный движок экранов и сгибов без переключателя",
                        description = "Добавлен общий движок AdaptiveWindowSpec с поддержкой Jetpack WindowManager WindowInfoTracker, благодаря чему макеты Compact, Medium (>= 600dp), Expanded (>= 840dp), Book и Tabletop включаются автоматически без ручных настроек."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Парк растений и трекер освещения рядом друг с другом",
                        description = "Объединены список растений и живой трекер освещения на планшетах Expanded и складных экранах Book, скрыты дублирующие чипы выбора, добавлены 2-колоночные ряды Medium и аккуратное разделение на сгибе Tabletop."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Многоколоночный фотосейф, настройки и сетка языков",
                        description = "Фотосейф обновлён до адаптивной сетки в 2 и 3 колонки с боковой аналитикой Expanded, настройки разделены на две сбалансированные колонки, а сетка выбора языка и границы Lightbox расширены."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Навигация в обход сгиба, отражение RTL и перенос капсул",
                        description = "Плавающая нижняя панель расширена с разделением вкладок по обе стороны вертикального сгиба, физические панели Book Start/End автоматически инвертируются в RTL, добавлен запасной FlowRow для узких капсул, а онбординг и биометрия не попадают на сгиб."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Исправления адаптивности и набор тестов",
                        description = "Исправлено несовпадение свойства положения AdaptiveWindowSpec, границы лямбда-блоков в настройках и отступы вкладок у сгиба Book, подтверждённые новыми тестами Robolectric и модульными тестами AdaptiveLayoutSpecTest."
                    )
                ),
                architecturalSummary = "KMP AdaptiveWindowSpec • WindowInfoTracker Book и Tabletop • Парк + Трекер рядом • Многоколоночный Сейф и Настройки • Инверсия сгиба RTL • Версия 2.0.1"
            ),
            LocalizedReleaseStrings(
                version = "v2.0.0",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "28 языков, полноценный RTL, биометрический замок и чистые капсулы без внешней рамки",
                date = "Декабрь 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Полная локализация на 28 языков",
                        description = "Все экраны, уведомления, живой чип, тур, политика приватности и список изменений на 28 языках с автоопределением локали, сортировкой и форматами 0–9."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Настоящий RTL и защита курсивного письма",
                        description = "Синхронизация RTL для арабского и персидского языков, зеркальные шкалы и графики хранилища, изоляция Bidi и универсальная иконка воспроизведения."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Биометрическая блокировка приложения и фотосейфа",
                        description = "Защита фотохранилища и всего приложения отпечатком, лицом или кодом устройства с автоблокировкой в фоне и защитой экрана FLAG_SECURE."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Пружинящие капсулы настроек без внешней рамки",
                        description = "Переключатели темы, Monet, уведомлений и живого чипа получили упругую анимацию капсул с плавным цветом и избавились от внешней рамки ради чистоты интерфейса."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Очистка к релизу и авто-запрос разрешений",
                        description = "Удалены бета-тесты уведомлений и стартовые растения для чистого пустого запуска, а разрешение на уведомления запрашивается автоматически при включении."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Исправления ошибок, комментарии и тихие секреты",
                        description = "Устранены гонки закрытия БД и нажатий на RTL-графиках, расширены комментарии в коде и незаметно спрятано несколько маленьких секретов для внимательных."
                    )
                ),
                architecturalSummary = "KMP i18n 28 языков • Настоящий RTL и Bidi • BiometricPrompt и FLAG_SECURE • Капсулы M3 без рамки • Чистый старт • Версия 2.0.0"
            ),
            LocalizedReleaseStrings(
                version = "v1.9.0",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "Экстренная правка растения, оптимизация всего стека и полировка стабильности",
                date = "Ноябрь 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Экстренное редактирование растения в Трекере",
                        description = "Кнопка Поделиться в Трекере заменена компактным двухшаговым подтверждением Material 3 Expressive, позволяющим изменить название, сорт и счётчик дней без удаления логов и фотографий."
                    ),
                    LocalizedReleaseHighlight(
                        title = "SQLite WAL и пакетное восстановление",
                        description = "Включён журнал упреждающей записи SQLite WAL и хранение временных таблиц в памяти, вставки при импорте JSON/CSV/ZIP объединены в атомарные транзакции, а автокопии пишутся через .tmp."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Безотходный тикер фотопериода и изоляция UI",
                        description = "Секундный тикер запускается только при активном таймере, расчёт фаз очищен в памяти, синхронизированы настройки фонового сервиса и изолированы перерисовки LivePhotoperiodSection."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Фоновый ввод-вывод и масштабирование фото",
                        description = "Импорт фото, проверки файлов, отложенные бэкапы и потоки экспорта/импорта вынесены в фоновые диспетчеры с ограничением декодируемого размера миниатюр."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Кэшированные форматтеры, ограниченные тепловые карты и буферы графиков",
                        description = "Добавлены ThreadLocal-форматтеры дат (кэшированный NSDateFormatter на iOS), расчёт тепловой карты в рамках окна с ключами ячеек и переиспользуемые Canvas Path."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Исправления сбоев и тихая внутренняя доработка",
                        description = "Устранён сбой FlowRow NoSuchMethodError в Настройках, улучшена вёрстка, а под капотом незаметно спрятан небольшой визуальный секрет, чувствительный к настройкам ОС."
                    )
                ),
                architecturalSummary = "Экстренная правка в Трекере • SQLite WAL и транзакции Room • Тикер по требованию • Масштабирование Coil • Кэш форматтеров • Версия 1.9.0"
            ),
            LocalizedReleaseStrings(
                version = "v1.8.0",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "Архитектура технической логики, аудит безопасности, лицензия MIT и полировка движка",
                date = "Октябрь 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Ядро Kotlin Multiplatform (KMP) и Compose Multiplatform",
                        description = "База Room SQLite (с BundledSQLiteDriver), модели, движок фотопериода, тепловая карта, тема и общие CMP-экраны перенесены в :shared для Android, Desktop JVM и iOS."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Обновлённый обзор функций и выравнивание без наложений",
                        description = "Переработан тур по функциям с понятными карточками, убраны лишние подсказки нажатий и добавлены гибкие отступы в заголовках Настроек и Хранилища."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Подробные технические комментарии и документация логики",
                        description = "Добавлена подробная документация KDoc в Room DAO, AppDatabase, LightCycleEngine и PlantViewModel о 24-часовых таймерах и O(1)-запросах."
                    ),
                    LocalizedReleaseHighlight(
                        title = "100% автономный аудит безопасности и лицензия MIT",
                        description = "Подтверждено полное отсутствие сетевых разрешений, телеметрии и утечек секретов, строгая изоляция SQLite и фото, а также открытая лицензия MIT."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Высококонтрастная тёмная тема и контраст Monet",
                        description = "Плотные контрастные контейнеры с тёмным текстом (#261900 / #00210B) для баннеров Хранилища и стадий роста, а также чёткие невыбранные вкладки."
                    )
                ),
                architecturalSummary = "Kotlin Multiplatform (:shared) • Room KMP & BundledSQLiteDriver • Обновлённый тур • Документация логики • Контраст Monet AAA • Версия 1.8.0"
            ),
            LocalizedReleaseStrings(
                version = "v1.7",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "Интерактивный обзор, сворачиваемый центр экспорта/импорта и высокий контраст",
                date = "Октябрь 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Полный ZIP-архив базы и оригинальных фотографий",
                        description = "Экспорт и восстановление всей базы с несжатыми фотографиями этапов в одном переносимом .zip файле."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Автоопределение таблиц CSV",
                        description = "Автоматическое распознавание отдельных таблиц CSV и нормализация заголовков в разных регистрах."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Интерактивная карусель при первом запуске",
                        description = "Пошаговый гид по таймерам, журналу ухода, фотохранилищу и резервным копиям с возможностью повтора в Настройках."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Чистое начальное состояние сада",
                        description = "Удалено автоматическое добавление примеров при первом запуске; показана кнопка «Добавить первое растение»."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Сворачиваемый блок Экспорт/Импорт",
                        description = "Ручной экспорт, ZIP-бэкапы и восстановление объединены в одну компактную карточку в Настройках."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Улучшения формы нового сорта",
                        description = "Алфавитный список иконок, сегментированный список субстратов M3 Expressive и красная кнопка отмены."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Улучшенная читаемость тёмной темы и Monet",
                        description = "Повышен контраст текста в плавающей панели навигации, карточках Хранилища и диалогах."
                    )
                ),
                architecturalSummary = "ZIP с оригиналами фото • Автоопределение CSV • Интерактивный тур • Сворачиваемый центр переноса • Высокий контраст"
            ),
            LocalizedReleaseStrings(
                version = "v1.6.1",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "Полноценный импорт журналов из JSON и многотабличного CSV",
                date = "Октябрь 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Парный ряд ручного импорта в Настройках",
                        description = "Добавлены кнопки «Импорт JSON» и «Импорт CSV» под элементами экспорта."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Многотабличный разбор CSV",
                        description = "Распознавание секций # TABLE: PLANTS, CARE_LOGS, PHOTOS, REMINDER_SETTINGS и одиночных таблиц."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Поддержка разных схем ключей JSON",
                        description = "Корректный разбор вариантов careLogs/logs, photos/photoEntries и обёрнутых структур."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Автопривязка внешних ключей к сорту",
                        description = "Исключает потерю исторических записей при несовпадении старых ID растений."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Заглушки для отсутствующих фото",
                        description = "Сохраняет дату, стадию роста, высоту и заметки в красивой карточке, даже если исходный файл фото отсутствует."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Предпросмотр записей перед восстановлением",
                        description = "Показывает точное количество сортов, записей и фото до замены базы данных."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Мгновенное открытие полной истории",
                        description = "После импорта лента ухода сразу переключается на отображение всей истории."
                    )
                ),
                architecturalSummary = "Импорт JSON и многотабличного CSV • SAF-выбор файлов • Переназначение ID • Карточки-заглушки"
            ),
            LocalizedReleaseStrings(
                version = "v1.6",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "Контурные связанные группы M3 Expressive и фоновый сервис таймера",
                date = "Октябрь 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Контурные связанные группы кнопок M3 Expressive",
                        description = "Единый контур, внутренние разделители и плавная морфинг-анимация формы при нажатии."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Фоновый сервис живого чипа",
                        description = "LightCycleTickerService непрерывно обновляет таймер в строке состояния и на экране блокировки."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Унифицированные группы переключателей в Настройках",
                        description = "Настройки 48-часовых уведомлений и живого чипа переведены на стиль связанных групп кнопок."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Компактный выбор стадии роста",
                        description = "Однострочные кнопки со значками фотопериода без лишних отступов."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Оптимизированные карточки быстрого ухода",
                        description = "Компактные скруглённые плитки для мгновенной отметки полива, спрея и подкормки."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Скруглённые диалоги и поля ввода",
                        description = "Единый мягкий стиль скругления для записей ухода, фотоотчётов и кнопок."
                    )
                ),
                architecturalSummary = "Контурные группы M3 Expressive • Сервис LightCycleTickerService • Скруглённые диалоги"
            ),
            LocalizedReleaseStrings(
                version = "v1.5",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "Волновой стиль уведомлений Android 16 и точные фоновые будильники",
                date = "Октябрь 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Волновой прогресс уведомлений Android 16",
                        description = "Интеграция Notification.ProgressStyle с сегментами фаз и запасным режимом для ранних версий Android."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Связанные группы кнопок M3 Expressive",
                        description = "Выбор темы и цветов Monet оформлен в виде интерактивных связанных групп."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Скруглённые элементы в Трекере",
                        description = "Кнопки таймера, быстрого ухода и фильтры матрицы выполнены в форме капсул."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Чип состояния с иконками Солнца и Луны",
                        description = "Отображает светлую или тёмную фазу вместе с обратным отсчётом в строке состояния."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Точные переходы AlarmManager",
                        description = "LightCycleAlarmReceiver переключает фазу на границе цикла, исключая отрицательные значения."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Компактные однострочные оповещения",
                        description = "Убраны лишние абзацы из уведомлений о поливе и обслуживании."
                    )
                ),
                architecturalSummary = "Android 16 ProgressStyle • Связанные группы M3 • Чип Солнце/Луна • Точные переходы AlarmManager"
            ),
            LocalizedReleaseStrings(
                version = "v1.4",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "Живой чип статуса, экспорт JSON/CSV, пауза обслуживания и выбор стадии",
                date = "Октябрь 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Живой чип статуса в строке состояния",
                        description = "Отображает оставшееся время и следующее переключение фазы без разблокировки экрана."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Экспорт Room в JSON и CSV",
                        description = "Выгрузка всех данных выращивания через системный выбор папки SAF."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Автопауза для обслуживания",
                        description = "По завершении тёмной фазы цикл ставится на паузу с подтверждением перед запуском нового дня."
                    ),
                    LocalizedReleaseHighlight(
                        title = "48-часовые напоминания о поливе",
                        description = "Уведомления при прошествии 48 часов с последнего полива или подкормки."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Дневной фильтр ленты ухода",
                        description = "По умолчанию показывает действия за сегодня с переключателем на всю историю."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Диалог смены стадии роста",
                        description = "Защита от случайного переключения стадии при прокрутке списка растений."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Гибридный выбор субстрата",
                        description = "Выпадающий список популярных субстратов с возможностью ручного ввода."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Адаптивный выбор времени Material 3",
                        description = "Удобный диалог TimePicker для настройки времени включения освещения."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Интерактивный график прогресса в Хранилище",
                        description = "Раскрываемая кривая пройденных дней с предпросмотром миниатюр точек."
                    )
                ),
                architecturalSummary = "Android 16 Live Updates • Экспорт JSON/CSV • Движок паузы обслуживания • Напоминания 48ч"
            ),
            LocalizedReleaseStrings(
                version = "v1.3",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "Приватная песочница камеры, 7-дневный фильтр этапов и M3 Expressive",
                date = "Октябрь 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Приватная песочница камеры",
                        description = "Фото сохраняются строго во внутреннем хранилище приложения и не попадают в общую галерею."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Автосохранение фото в Room",
                        description = "Снимки автоматически связываются с датой, сортом, стадией и высотой растения."
                    ),
                    LocalizedReleaseHighlight(
                        title = "7-дневный фильтр контрольных точек",
                        description = "После первой недели отображаются только 7-дневные этапы (День 1, 7, 14, 21...) для наглядного сравнения."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Обновление Настроек и Хранилища в стиле M3 Expressive",
                        description = "Тональные бейджи, индикаторы автономности и переименование динамических цветов Monet."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Сохранение данных при обновлениях",
                        description = "Пользовательские сорта сохраняются между версиями без сброса к тестовым примерам."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Кнопка камеры с раскрывающимся меню",
                        description = "Единая кнопка FAB раскрывает выбор между съёмкой фото и прикреплением из галереи."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Аккордеон приватности и окно условий",
                        description = "Раскрываемый блок ключевых принципов и полное раскрытие политики данных."
                    )
                ),
                architecturalSummary = "Изолированное хранение фото • 7-дневный фильтр • 100% автономная Room SQLite • M3 Expressive"
            ),
            LocalizedReleaseStrings(
                version = "v1.2",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "Официальная иконка каннабиса, пружинная навигация и доработка форм",
                date = "Октябрь 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Официальная векторная иконка Google Fonts",
                        description = "Векторный значок Material Symbols с поддержкой тематических иконок Android 13+."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Пружинная нижняя панель меню",
                        description = "Плавная физика переключения между 4 основными вкладками."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Поднятые кнопки FAB",
                        description = "Кнопки добавления расположены выше нижней панели навигации без перекрытия контента."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Улучшенная форма создания сорта",
                        description = "Сетка стадий 2x2, удобный выбор времени и скруглённые кнопки."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Встроенный журнал изменений в Настройках",
                        description = "История обновлений перенесена в Настройки с полным диалогом версий."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Движок уведомлений и сохранение темы",
                        description = "Выделенная векторная иконка уведомлений и сохранение темы в SharedPreferences."
                    )
                ),
                architecturalSummary = "100% автономная Room SQLite • Material 3 Expressive • Без внешних зависимостей"
            ),
            LocalizedReleaseStrings(
                version = "v1.0",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "Релиз и выразительный интерфейс",
                date = "Октябрь 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Интерактивное фотохранилище",
                        description = "Съёмка и прикрепление фото кроны со сравнением «До и После» каждые 7 дней."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Таймер фотопериода по системным часам",
                        description = "Живой индикатор циклов 18/6, 12/12 и 20/4 с кнопками Старт, Пауза и Сброс."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Тепловая карта ухода в стиле GitHub",
                        description = "Сетка активности за 16 недель, месяц и год с отметками полива и подкормок."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Автономный экспорт текстового отчёта",
                        description = "Формирование чистого отчёта .txt без аккаунтов и интернета."
                    )
                ),
                architecturalSummary = "100% локальная база Room • Ноль облачных зависимостей • Material 3 Expressive"
            ),
            LocalizedReleaseStrings(
                version = "v0.9",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "Движок фотопериода и локальные оповещения",
                date = "Октябрь 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Готовые циклы освещения",
                        description = "Предустановки для рассады, вегетации (18/6), цветения (12/12) и автоцветов (20/4)."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Точные локальные сигналы",
                        description = "Оповещения о поливе и смене фаз света без подключения к сети."
                    )
                ),
                architecturalSummary = "Синхронизация с системными часами Android для надёжной работы в фоне."
            ),
            LocalizedReleaseStrings(
                version = "v0.8",
                badgeKind = ReleaseBadgeKind.FOUNDATION,
                releaseTitle = "Базовая архитектура и тема Monet",
                date = "Октябрь 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Плавающая нижняя панель",
                        description = "Эргономичная навигация для удобного управления одной рукой."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Динамические цвета и тёмная тема",
                        description = "Полная поддержка светлого, тёмного режимов и палитры обоев Android 12+."
                    )
                ),
                architecturalSummary = "Без градиентов • Контрастные плоские поверхности • Чистая типографика Material 3."
            )
        )
    )
}
