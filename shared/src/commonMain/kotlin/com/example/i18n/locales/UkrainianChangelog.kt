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
 * Ukrainian release history bundle lazily loaded when opening the changelog screen.
 *
 * Yes, even the historical release notes are translated across 28 languages because
 * half-measures stopped being an option three milestones ago.
 */
val UkrainianChangelog: ChangelogStrings by lazy {
    ChangelogStrings(
        screenTitle = "Примітки до випуску",
        screenSubtitle = "Що нового та покращеного в PlantHub",
        dialogTitle = "Журнал версій",
        dialogSubtitle = "Історія випусків та архітектурні оновлення",
        closeButton = "Закрити журнал",
        architectureHeader = "Архітектура",
        statusCurrent = "ПОТОЧНА",
        statusStable = "СТАБІЛЬНА",
        statusFoundation = "ОСНОВА",
        releases = listOf(
            LocalizedReleaseStrings(
                version = "v2.0.1",
                badgeKind = ReleaseBadgeKind.CURRENT,
                releaseTitle = "Автоматичний режим для планшетів і складаних екранів, безпечні біля згину панелі та багатоколонковість",
                date = "Грудень 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Адаптивний рушій екранів і згинів без перемикача",
                        description = "Додано спільний рушій AdaptiveWindowSpec у поєднанні з Jetpack WindowManager WindowInfoTracker, тому макети Compact, Medium (>= 600dp), Expanded (>= 840dp), Book і Tabletop вмикаються автоматично без ручних опцій."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Колекція рослин і живий трекер світла поруч",
                        description = "Поєднано колекцію рослин поруч із живим трекером світла на планшетах Expanded і складаних Book-екранах, приховано зайві чипи вибору у двопанельному режимі, додано 2-колонкові ряди Medium та охайний поділ на згині Tabletop."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Багатоколонкове фотосховище, налаштування та сітка мов",
                        description = "Фотосховище оновлено до адаптивних сіток на 2 і 3 колонки з бічною аналітикою Expanded, налаштування впорядковано у дві збалансовані колонки, а сітку мов і межі Lightbox розширено."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Навігація в обхід згину, віддзеркалення RTL і перенос капсул",
                        description = "Розширено плаваючу нижню панель із поділом вкладок через вертикальний згин, фізичні панелі Book Start/End автоматично розвертаються в RTL, додано FlowRow для вузьких груп капсул, а вступ і біометрія уникають згину."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Адаптивні виправлення та набір тестів",
                        description = "Виправлено невідповідність властивості положення AdaptiveWindowSpec, межі лямбда-блоків у налаштуваннях і проміжки вкладок біля згину Book, підкріплені новими тестами Robolectric та модульними тестами AdaptiveLayoutSpecTest."
                    )
                ),
                architecturalSummary = "KMP AdaptiveWindowSpec • WindowInfoTracker Book & Tabletop • Колекція + Трекер поруч • Багатоколонкові Сховище й Налаштування • RTL-розворот згину • Версія 2.0.1"
            ),
            LocalizedReleaseStrings(
                version = "v2.0.0",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "Локалізація 28 мовами, справжній RTL, біометричний замок і капсули без рамки",
                date = "Грудень 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Повна локалізація 28 мовами",
                        description = "Усі екрани, сповіщення, живий чип, тур, приватність та історія змін перекладені на 28 мов з автовизначенням, локальним сортуванням і цифрами 0–9."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Справжній RTL та захист курсивного письма",
                        description = "Жива синхронізація RTL для арабської та перської мов, віддзеркалені шкали та графіки сховища, ізоляція Bidi й універсальна іконка відтворення."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Біометричний захист додатку та фотосховища",
                        description = "Захист фотосховища і всього додатку відбитком, обличчям або паролем пристрою з автоблокуванням у фоні та щитом екрана FLAG_SECURE."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Пружні капсули налаштувань без зовнішньої рамки",
                        description = "Перемикачі теми, Monet, сповіщень і живого чипа отримали пружну анімацію капсул зі зміною кольору та позбулися зовнішнього контуру для чистішого вигляду."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Очищення стабільного релізу й автодозволи",
                        description = "Прибрано бета-тести сповіщень і стартові рослини для чистого порожнього запуску, а дозвіл на сповіщення запитується автоматично при ввімкненні."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Виправлення, документація та тихі секрети",
                        description = "Виправлено стани гонитви закриття БД і натискань на RTL-графіках, розширено коментарі коду та непомітно приховано кілька маленьких таємниць."
                    )
                ),
                architecturalSummary = "KMP i18n 28 мов • Справжній RTL & Bidi • BiometricPrompt & FLAG_SECURE • Капсули M3 без рамки • Чистий старт • Версія 2.0.0"
            ),
            LocalizedReleaseStrings(
                version = "v1.9.0",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "Екстрене редагування рослини, продуктивність усього стека та полірування стабільності",
                date = "Листопад 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Екстрене редагування рослини в Трекері",
                        description = "Кнопку Поділитися у Трекері замінено компактним двоетапним підтвердженням Material 3 Expressive, щоб ви могли оновити назву, сорт і лічильник днів без втрати записів і фото."
                    ),
                    LocalizedReleaseHighlight(
                        title = "SQLite WAL та пакетне відновлення",
                        description = "Увімкнено SQLite Write-Ahead Logging і тимчасове сховище в пам'яті для Room, вставки при відновленні JSON/CSV/ZIP згруповано в атомарні транзакції, а автокопії записуються через .tmp."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Економний тікер фотоперіоду й ізольований UI",
                        description = "1-секундний тікер запускається лише за наявності активного таймера, стан фаз чисто обчислюється в пам'яті, синхронізовано налаштування сервісу й ізольовано перемалювання LivePhotoperiodSection."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Фоновий ввід-вивід і масштабоване фотосховище",
                        description = "Імпорт фото, перевірки файлів, відкладені бекапи та потоки експорту/імпорту винесено у фонові диспетчери з обмеженням розміру декодування мініатюр."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Кешовані форматери, обмежені теплові карти та буфери графіків",
                        description = "Додано ThreadLocal-форматери дат (кешований NSDateFormatter на iOS), обчислення теплової карти у межах вікна з ключами комірок і повторне використання Canvas Path."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Виправлення збоїв і тихе допрацювання під капотом",
                        description = "Усунуто збій Settings FlowRow NoSuchMethodError, відшліфовано інтерфейс і непомітно приховано під капотом маленький візуальний секрет, чутливий до налаштувань ОС."
                    )
                ),
                architecturalSummary = "Екстрене редагування в Трекері • SQLite WAL і пакетні транзакції Room • Тікер за запитом • Масштабування Coil • Кеш форматерів • Версія 1.9.0"
            ),
            LocalizedReleaseStrings(
                version = "v1.8.0",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "Архітектура технічної логіки, аудит безпеки, ліцензія MIT і шліфування рушія",
                date = "Жовтень 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Ядро Kotlin Multiplatform (KMP) та Compose Multiplatform",
                        description = "Базу Room SQLite (з BundledSQLiteDriver), моделі, рушій фотоперіоду, теплову карту, тему та спільні CMP-компоненти перенесено до :shared для Android, Desktop JVM та iOS."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Оновлений тур функцій і вирівнювання без накладань",
                        description = "Переписано огляд функцій із зрозумілими картками, прибрано очевидні підказки та додано гнучкі межі заголовків у Налаштуваннях і Сховищі."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Розширена технічна логіка та архітектурні коментарі",
                        description = "Додано докладні коментарі KDoc у Room DAO, AppDatabase, LightCycleEngine і PlantViewModel про 24-годинні таймери та O(1)-запити."
                    ),
                    LocalizedReleaseHighlight(
                        title = "100% автономна перевірка безпеки та ліцензія MIT",
                        description = "Підтверджено відсутність мережевих дозволів, телеметрії та витоків секретів, сувору ізоляцію SQLite/фото та відкриту ліцензію MIT."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Висококонтрастний темний режим і контраст Monet",
                        description = "Яскраві контейнери з висококонтрастним темним текстом (#261900 / #00210B) для банерів Сховища й стадій росту та чіткі вкладки навігації."
                    )
                ),
                architecturalSummary = "Kotlin Multiplatform (:shared) • Room KMP & BundledSQLiteDriver • Оновлений тур • Документація логіки • Контраст Monet AAA • Версія 1.8.0"
            ),
            LocalizedReleaseStrings(
                version = "v1.7",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "Інтерактивний огляд, згортаний центр експорту/імпорту та високий контраст",
                date = "Жовтень 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Повний ZIP-архів бази даних і оригінальних фото",
                        description = "Експортуйте й відновлюйте всю базу з нестисненими фотографіями етапів в одному портативному .zip архіві."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Автовизначення таблиць CSV",
                        description = "Автоматично розпізнає окремі таблиці CSV без міток секцій і нормалізує заголовки."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Інтерактивна карусель першого запуску",
                        description = "Покроковий гід по освітленню, журналу догляду, фотосховищу та резервним копіям із повтором у Налаштуваннях."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Чистий початковий стан саду",
                        description = "Прибрано автоматичне додавання стартових рослин при першому запуску на користь кнопки «Додати першу рослину»."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Згортаний блок Експорт/Імпорт",
                        description = "Ручний експорт, ZIP-бекапи й відновлення об'єднано в одній анімованій картці Налаштувань."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Удосконалення форми нового сорту",
                        description = "Алфавітний список іконок, сегментований список субстратів M3 Expressive та червона кнопка скасування."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Оновлена читабельність темної теми та Monet",
                        description = "Підвищено контраст тексту на плаваючій панелі меню, картках Сховища й діалогах."
                    )
                ),
                architecturalSummary = "ZIP з оригіналами фото • Автовизначення CSV • Інтерактивний тур • Згортаний центр перенесення • Високий контраст"
            ),
            LocalizedReleaseStrings(
                version = "v1.6.1",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "Повноцінний імпорт журналів з JSON і багатотабличного CSV",
                date = "Жовтень 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Парний ряд ручного імпорту в Налаштуваннях",
                        description = "Додано кнопки «Імпорт JSON» та «Імпорт CSV» під елементами експорту."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Багатотабличний розбір CSV",
                        description = "Розпізнавання секцій # TABLE: PLANTS, CARE_LOGS, PHOTOS, REMINDER_SETTINGS та окремих таблиць."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Підтримка різних ключів схеми JSON",
                        description = "Прозоро обробляє варіанти careLogs/logs, photos/photoEntries та обгорнуті структури."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Автоприв'язка зовнішніх ключів до сорту",
                        description = "Зберігає 100% історії догляду шляхом прив'язки незв'язаних старих ID до першого відновленого сорту."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Заповнювачі для відсутніх фото",
                        description = "Картки збережених етапів показують день, стадію, висоту й нотатки, навіть якщо файл фото на іншому пристрої."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Попередній перегляд перед відновленням",
                        description = "Відображає точну кількість сортів, записів і фото до перезапису бази."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Миттєве розкриття повної історії",
                        description = "Після імпорту стрічка догляду одразу перемикається в режим повної історії."
                    )
                ),
                architecturalSummary = "Імпорт JSON та багатотабличного CSV • SAF-вибір файлів • Перепризначення ID • Картки-заповнювачі"
            ),
            LocalizedReleaseStrings(
                version = "v1.6",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "Контурні зв'язані групи M3 Expressive і фоновий сервіс таймера",
                date = "Жовтень 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Контурні зв'язані групи кнопок M3 Expressive",
                        description = "Окреслений контейнер, внутрішні роздільники й плавний морфінг форми при натисканні."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Безперервний сервіс живого чипа",
                        description = "LightCycleTickerService оновлює зворотний відлік у рядку стану та на екрані блокування."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Єдині групи перемикачів у Налаштуваннях",
                        description = "Налаштування 48-годинних сповіщень і живого чипа перетворено на зв'язані групи кнопок."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Компактний перемикач стадії росту",
                        description = "Однорядкові кнопки зі значками фотоперіоду без зайвих відступів."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Оптимізовані картки швидкого догляду",
                        description = "Компактні повністю заокруглені плитки для швидкого поливу, обприскування й підживлення."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Заокруглені діалоги та списки дій",
                        description = "Узгоджений стиль CircleShape для записів догляду, введення етапів і кнопок."
                    )
                ),
                architecturalSummary = "Контурні групи M3 Expressive • Сервіс LightCycleTickerService • Заокруглені діалоги"
            ),
            LocalizedReleaseStrings(
                version = "v1.5",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "Хвильовий стиль сповіщень Android 16 та точні фонові будильники",
                date = "Жовтень 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Хвильовий прогрес сповіщень Android 16",
                        description = "Інтеграція Notification.ProgressStyle із сегментами фаз та стандартним запасом для старіших версій."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Зв'язані групи кнопок M3 Expressive",
                        description = "Режим теми й кольори Monet переведено на інтерактивні зв'язані групи."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Повністю заокруглені контролі в Трекері",
                        description = "Кнопки таймера, швидкого догляду та фільтри матриці набули форми капсул."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Живий чип з іконками Сонця та Місяця",
                        description = "Показує світлу або темну фазу разом із живим зворотним відліком."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Точні переходи AlarmManager",
                        description = "LightCycleAlarmReceiver спрацьовує на межі фаз, запобігаючи від'ємним таймерам."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Компактні однорядкові сповіщення",
                        description = "Спрощені сповіщення про полив та обслуговування без зайвого тексту."
                    )
                ),
                architecturalSummary = "Android 16 ProgressStyle • Зв'язані групи M3 • Чип Сонце/Місяць • Точні переходи AlarmManager"
            ),
            LocalizedReleaseStrings(
                version = "v1.4",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "Живий чип стану, експорт JSON/CSV, пауза догляду та вибір стадії",
                date = "Жовтень 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Живий чип стану в рядку стану",
                        description = "Показує залишок часу та наступне перемикання без розблокування телефону."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Експорт Room у JSON та CSV",
                        description = "Експорт усіх даних через системний вибір теки SAF."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Автоматична пауза на обслуговування",
                        description = "Цикл зупиняється після темної фази та запитує підтвердження перед новим днем."
                    ),
                    LocalizedReleaseHighlight(
                        title = "48-годинні нагадування про полив",
                        description = "Сповіщення, коли минає 48 годин із моменту останнього поливу або підживлення."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Денний фільтр стрічки догляду",
                        description = "Показує дії за сьогодні з перемикачем на повну історію."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Діалог зміни стадії росту",
                        description = "Захищає журнали від випадкових натискань на картках рослин."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Гібридний вибір субстрату",
                        description = "Випадаючий список стандартних сумішей із можливістю ручного введення."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Адаптивний вибір часу Material 3",
                        description = "Виразний діалог TimePicker для налаштування часу ввімкнення світла."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Інтерактивний графік прогресу у Сховищі",
                        description = "Розгортана крива минулих днів із переглядом мініатюр точок."
                    )
                ),
                architecturalSummary = "Android 16 Live Updates • Експорт JSON/CSV • Двигун паузи догляду • Нагадування 48г"
            ),
            LocalizedReleaseStrings(
                version = "v1.3",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "Приватна пісочниця камери, 7-денний фільтр етапів і M3 Expressive",
                date = "Жовтень 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Приватне сховище камери",
                        description = "Знімки зберігаються виключно всередині приватної пам'яті додатка без потрапляння до галереї."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Автозбереження фото у Room",
                        description = "Фото автоматично реєструються з датою, сортом, стадією та висотою."
                    ),
                    LocalizedReleaseHighlight(
                        title = "7-денне блокування етапів",
                        description = "Після 7-го дня показуються лише тижневі контрольні точки (День 1, 7, 14, 21...)."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Оновлення Налаштувань і Сховища в стилі M3 Expressive",
                        description = "Тональні бейджі, індикатори офлайн-роботи та динамічні кольори Monet."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Збереження даних при оновленнях",
                        description = "Власні сорти зберігаються між версіями без скидання до тестових даних."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Кнопка камери з розкривним меню",
                        description = "Єдина кнопка FAB розкриває вибір зйомки чи додавання фото."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Акордеон приватності та вікно умов",
                        description = "Розгортаний огляд приватності та повне розкриття політики даних."
                    )
                ),
                architecturalSummary = "Ізольоване сховище фото • 7-денний фільтр • 100% офлайн Room SQLite • M3 Expressive"
            ),
            LocalizedReleaseStrings(
                version = "v1.2",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "Офіційна іконка канабісу, пружинна навігація та вдосконалення форм",
                date = "Жовтень 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Офіційна векторна іконка Google Fonts",
                        description = "Векторна іконка Material Symbols із підтримкою тематичних значків Android 13+."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Пружинна нижня панель меню",
                        description = "Плавна фізика перемикання між 4 ергономічними вкладками."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Підняті кнопки FAB",
                        description = "Кнопки додавання розташовано над нижньою панеллю навігації без накладання."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Поліпшена форма нового сорту",
                        description = "Сітка стадій 2x2, зручний вибір години й заокруглені кнопки."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Вбудований журнал змін у Налаштуваннях",
                        description = "Історія випусків доступна просто в Налаштуваннях з архівним вікном."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Рушій сповіщень і збереження теми",
                        description = "Окрема векторна іконка сповіщень та збереження теми в SharedPreferences."
                    )
                ),
                architecturalSummary = "100% офлайн Room SQLite • Material 3 Expressive • Нуль зовнішніх залежностей"
            ),
            LocalizedReleaseStrings(
                version = "v1.0",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "Реліз і виразний інтерфейс",
                date = "Жовтень 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Інтерактивне фотосховище",
                        description = "Зйомка та додавання фото крони зі 7-денним порівнянням росту."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Таймер світлового циклу за системним годинником",
                        description = "Відлік для циклів 18/6, 12/12 та 20/4 із керуванням Старт, Пауза та Скидання."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Теплова карта догляду в стилі GitHub",
                        description = "Матриці активності за 16 тижнів, місяць та рік."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Офлайн-експорт текстового звіту",
                        description = "Створення чистого звіту .txt без акаунтів і трекерів."
                    )
                ),
                architecturalSummary = "100% локальна база Room • Нуль хмарних залежностей • Material 3 Expressive"
            ),
            LocalizedReleaseStrings(
                version = "v0.9",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "Рушій фотоперіоду та локальні сигнали",
                date = "Жовтень 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Готові цикли освітлення",
                        description = "Шаблони для розсади, вегетації (18/6), цвітіння (12/12) та автоцвіту (20/4)."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Точні локальні будильники",
                        description = "Сповіщення для поливу та змін світлового циклу без інтернету."
                    )
                ),
                architecturalSummary = "Синхронізовано із системним годинником Android для надійної фонової роботи."
            ),
            LocalizedReleaseStrings(
                version = "v0.8",
                badgeKind = ReleaseBadgeKind.FOUNDATION,
                releaseTitle = "Базова основа й тема Monet",
                date = "Жовтень 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Плаваюча нижня панель",
                        description = "Ергономічна панель навігації для зручного керування однією рукою."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Динамічні кольори й темна тема",
                        description = "Повна підтримка темного, світлого режимів і палітри Android 12+."
                    )
                ),
                architecturalSummary = "Без градієнтів • Контрастні плоскі поверхні • Чиста типографіка Material 3."
            )
        )
    )
}
