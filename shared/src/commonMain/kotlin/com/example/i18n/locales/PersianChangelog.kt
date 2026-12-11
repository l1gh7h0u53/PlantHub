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
 * Persian release history bundle lazily loaded when opening the changelog screen.
 *
 * Yes, even the historical release notes are translated across 28 languages because
 * half-measures stopped being an option three milestones ago.
 */
val PersianChangelog: ChangelogStrings by lazy {
    ChangelogStrings(
        screenTitle = "یادداشت‌های انتشار",
        screenSubtitle = "تازه‌ها و بهبودهای PlantHub",
        dialogTitle = "تاریخچه انتشار",
        dialogSubtitle = "سوابق نسخه‌ها و ارتقای معماری",
        closeButton = "بستن تاریخچه",
        architectureHeader = "معماری",
        statusCurrent = "فعلی",
        statusStable = "پایدار",
        statusFoundation = "پایه",
        releases = listOf(
            LocalizedReleaseStrings(
                version = "v2.0.1",
                badgeKind = ReleaseBadgeKind.CURRENT,
                releaseTitle = "حالت تطبیقی خودکار تبلت و تاشو، پنل‌های ایمن در برابر لولا و چیدمان چندستونی",
                date = "دسامبر ۲۰۲۶",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "موتور تطبیقی ابعاد و وضعیت تاشو بدون نیاز به کلید",
                        description = "افزودن موتور مشترک AdaptiveWindowSpec آگاه از کانتینر همراه با Jetpack WindowManager WindowInfoTracker تا چیدمان‌های Compact، Medium (>= 600dp)، Expanded (>= 840dp)، Book و Tabletop بدون تنظیم دستی به طور خودکار فعال شوند."
                    ),
                    LocalizedReleaseHighlight(
                        title = "ناوگان گیاهان و ردیاب زنده نور در کنار هم",
                        description = "جفت‌سازی ناوگان گیاهان در کنار ردیاب زنده نور در تبلت‌های Expanded و گوشی‌های تاشوی Book، مخفی‌سازی تراشه‌های تکراری در نمای دوپنلی، افزودن ردیف‌های دوستونی Medium و تقسیم تمیز ردیاب در حالت Tabletop."
                    ),
                    LocalizedReleaseHighlight(
                        title = "خزانه تصاویر، تنظیمات و جدول زبان‌های چندستونی",
                        description = "ارتقای خزانه تصاویر به شبکه‌های واکنش‌گرای ۲ و ۳ ستونی همراه با تحلیل جانبی Expanded، چیدمان تنظیمات در دو ستون متوازن و گسترش شبکه انتخاب زبان و مرزهای Lightbox."
                    ),
                    LocalizedReleaseHighlight(
                        title = "ناوبری ایمن لولا، وارونه‌سازی RTL و جریان کپسول‌ها",
                        description = "گسترش نوار شناور پایین با تقسیم زبانه‌ها در دو سوی لولای عمودی، جابه‌جایی خودکار پنل‌های فیزیکی Book در حالت RTL، افزودن FlowRow برای گروه‌های کپسولی باریک و دوری راهنما و قفل بیومتریک از خط تا."
                    ),
                    LocalizedReleaseHighlight(
                        title = "رفع اشکال‌های تطبیقی و مجموعه آزمون‌ها",
                        description = "رفع ناسازگاری ویژگی وضعیت AdaptiveWindowSpec، محدوده بلوک‌های لامبدا در تنظیمات و فاصله زبانه‌ها در لولای Book با پشتیبانی آزمون‌های جدید Robolectric و واحد در AdaptiveLayoutSpecTest."
                    )
                ),
                architecturalSummary = "KMP AdaptiveWindowSpec • WindowInfoTracker Book و Tabletop • ناوگان + ردیاب کنار هم • خزانه و تنظیمات چندستونی • وارونه‌سازی لولای RTL • نسخه 2.0.1"
            ),
            LocalizedReleaseStrings(
                version = "v2.0.0",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "بومی‌سازی ۲۸ زبانه، پشتیبانی واقعی RTL، قفل بیومتریک و طراحی تمیزتر دکمه‌های کپسولی",
                date = "دسامبر ۲۰۲۶",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "بومی‌سازی کامل در ۲۸ زبان",
                        description = "ترجمه تمامی صفحات، اعلان‌ها، تراشه زنده، راهنما، حریم خصوصی و تاریخچه نسخه‌ها به ۲۸ زبان همراه با تشخیص خودکار زبان دستگاه و قالب‌بندی ارقام 0–9."
                    ),
                    LocalizedReleaseHighlight(
                        title = "پشتیبانی واقعی RTL و محافظت از خط شکسته",
                        description = "همگام‌سازی زنده راست‌به‌چپ برای فارسی و عربی، آینه‌سازی سنجه‌ها و نمودارهای خزانه، جداسازی متون ترکیبی Bidi و حفظ جهت یکسان آیکون پخش."
                    ),
                    LocalizedReleaseHighlight(
                        title = "قفل بیومتریک برنامه و خزانه تصاویر",
                        description = "محافظت از خزانه تصاویر و کل برنامه با اثر انگشت، چهره یا رمز دستگاه همراه با قفل خودکار در پس‌زمینه و سپر ضداسکرین‌شات FLAG_SECURE."
                    ),
                    LocalizedReleaseHighlight(
                        title = "دکمه‌های کپسولی فنری بدون قاب بیرونی",
                        description = "گزینه‌های پوسته، Monet، هشدارها و تراشه زنده به کپسول‌های تمام‌گرد با انیمیشن فنری ارتقا یافتند و مرز بیرونی برای ظاهری تمیزتر حذف شد."
                    ),
                    LocalizedReleaseHighlight(
                        title = "پاک‌سازی نسخه پایدار و مجوز خودکار",
                        description = "هشدارهای آزمایشی بتا و گیاهان نمونه اولیه حذف شدند تا نصب تازه کاملاً خالی آغاز شود و مجوز اعلان هنگام فعال‌سازی خودکار درخواست گردد."
                    ),
                    LocalizedReleaseHighlight(
                        title = "رفع خطاها، مستندات و رازهای پنهان",
                        description = "رفع تداخل بسته شدن پایگاه داده و لمس نمودارهای RTL، تکمیل توضیحات کد و پنهان کردن چند راز کوچک در گوشه‌وکنار برنامه برای کنجکاوها."
                    )
                ),
                architecturalSummary = "بومی‌سازی ۲۸ زبانه KMP • RTL واقعی و Bidi • BiometricPrompt و FLAG_SECURE • کپسول M3 بدون مرز • شروع تمیز • نسخه 2.0.0"
            ),
            LocalizedReleaseStrings(
                version = "v1.9.0",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "ویرایش اضطراری گیاه، بهینه‌سازی کارایی سراسری و پایداری",
                date = "نوامبر 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight("ویرایش اضطراری گیاه در ردیاب", "جایگزینی دکمه اشتراک‌گذاری با جریان تأیید دو مرحله‌ای Material 3 Expressive برای اصلاح شناسه، نژاد و شمارنده روز هنگام شروع مجدد بدون حذف سوابق."),
                    LocalizedReleaseHighlight("SQLite WAL و بازیابی دسته‌ای", "فعال‌سازی Write-Ahead Logging در Room، درج دسته‌ای تراکنشی در بازیابی JSON/CSV/ZIP و ذخیره‌سازی اتمیک پشتیبان با .tmp."),
                    LocalizedReleaseHighlight("زمان‌سنج بدون اتلاف و رابط ایزوله", "اجرای تیک 1 ثانیه‌ای تنها هنگام نیاز و ایزوله کردن LivePhotoperiodSection برای جلوگیری از رندرهای اضافی."),
                    LocalizedReleaseHighlight("ورودی/خروجی پس‌زمینه و بهینه‌سازی خزانه عکس", "انتقال پردازش عکس و پشتیبان‌گیری به دیسپچرهای پس‌زمینه و محدود کردن ابعاد رمزگشایی تصاویر."),
                    LocalizedReleaseHighlight("قالب‌بندهای کش‌شده و بافرهای نمودار", "استفاده از قالب‌بندهای ThreadLocal و بافرهای ثابت Path در نمودارها و سنجشگر نور."),
                    LocalizedReleaseHighlight("رفع کرش‌ها و جزئیات پنهان زیر کاپوت", "رفع خطای FlowRow در تنظیمات و افزودن یک راز بصری کوچک هماهنگ با سیستم برای چشمان کنجکاو.")
                ),
                architecturalSummary = "ویرایش اضطراری ردیاب • SQLite WAL و تراکنش دسته‌ای Room • زمان‌سنج بر اساس تقاضا • رمزگشایی بهینه Coil • نسخه 1.9.0"
            ),
            LocalizedReleaseStrings(
                version = "v1.8.0",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "معماری فنی، ممیزی امنیتی، مجوز متن‌باز و بهبود موتور",
                date = "اکتبر 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight("هسته Kotlin Multiplatform و Compose Multiplatform", "انتقال پایگاه داده Room با BundledSQLiteDriver، مدل‌ها و موتور نور به :shared برای Android، Desktop و iOS."),
                    LocalizedReleaseHighlight("بازطراحی تور ویژگی‌ها و ترازبندی بدون تداخل", "تور جدید با راهنمای ساده و جزئیات فنی و چیدمان انعطاف‌پذیر در تنظیمات و خزانه."),
                    LocalizedReleaseHighlight("مستندسازی جامع منطق فنی و معماری", "افزودن KDoc و توضیحات ریاضی برای تایمرهای 24 ساعته، کلیدهای آبشاری و کوئری‌های O(1)."),
                    LocalizedReleaseHighlight("تأیید امنیت 100% آفلاین و مجوز MIT", "ممیزی کامل برای تأیید نبود مجوز شبکه یا ردیابی و انتشار با مجوز MIT."),
                    LocalizedReleaseHighlight("تضمین کنتراست بالا در حالت تیره و Monet", "پس‌زمینه‌های واضح با متن پرکنتراست در خزانه عکس، مراحل رشد و نوار ناوبری.")
                ),
                architecturalSummary = "Kotlin Multiplatform (:shared) • Room KMP • تور بازطراحی‌شده • مستندسازی فنی • کنتراست AAA • 1.8.0"
            ),
            LocalizedReleaseStrings(
                version = "v1.7",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "تور تعاملی، مرکز خروجی/ورودی تاشو، ارگونومی و کنتراست بالا",
                date = "اکتبر 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight("بسته پشتیبان ZIP با عکس‌های تمام‌کیفیت", "خروجی و بازیابی پایگاه داده همراه با عکس‌های اصلی در فایل .zip قابل حمل."),
                    LocalizedReleaseHighlight("تشخیص خودکار جهانی CSV", "تشخیص خودکار جداول مستقل CSV و اتصال ایمن رکوردها به رقم اصلی."),
                    LocalizedReleaseHighlight("تور تعاملی راه‌اندازی اولیه", "راهنمای چندمرحله‌ای قابل پخش مجدد از تنظیمات."),
                    LocalizedReleaseHighlight("شروع تمیز باغ بدون داده نمونه اجباری", "حذف داده‌های پیش‌فرض اولیه و ارائه دکمه افزودن اولین گیاه."),
                    LocalizedReleaseHighlight("مرکز تاشوی خروجی و واردکردن", "یکپارچه‌سازی همه ابزارهای ZIP، JSON و CSV در یک کارت متحرک."),
                    LocalizedReleaseHighlight("بهبود فرم پروفایل رقم جدید", "مرتب‌سازی الفبایی آیکون‌ها، لیست بستر دسته‌بندی‌شده و دکمه لغو قرصی قرمز."),
                    LocalizedReleaseHighlight("اصلاح خوانایی حالت تیره و Monet", "افزایش کنتراست در نوار پایین، کارت‌های خزانه و دیالوگ تغییر مرحله.")
                ),
                architecturalSummary = "بسته‌بندی ZIP • تشخیص CSV • تور تعاملی • باغ تمیز • مرکز خروجی/ورودی • کنتراست بالا"
            ),
            LocalizedReleaseStrings(
                version = "v1.6.1",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "موتور کامل واردکردن JSON و CSV چندجدولی",
                date = "اکتبر 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight("دکمه‌های دوتایی واردکردن دستی", "افزودن دکمه‌های قرصی Import JSON و Import CSV زیر بخش خروجی."),
                    LocalizedReleaseHighlight("تشخیص خودکار بخش‌های CSV", "شناسایی خودکار # TABLE: PLANTS، CARE_LOGS، PHOTOS و REMINDER_SETTINGS."),
                    LocalizedReleaseHighlight("پشتیبانی از کلیدهای متنوع JSON", "خواندن ساختارهای تودرتو و کلیدهای معادل قدیمی."),
                    LocalizedReleaseHighlight("پیوند خودکار کلیدهای خارجی", "اتصال رکوردهای بدون شناسه به اولین گیاه بازیابی‌شده."),
                    LocalizedReleaseHighlight("کارت‌های جایگزین زیبا برای عکس‌های مفقود", "حفظ شماره روز، مرحله، ارتفاع تاج و یادداشت‌ها در نبود فایل تصویر."),
                    LocalizedReleaseHighlight("پیش‌نمایش ایمنی پیش از بازیابی", "نمایش تعداد دقیق رکوردها پیش از جایگزینی داده‌ها."),
                    LocalizedReleaseHighlight("باز شدن خودکار خط زمانی کامل", "نمایش فوری تمام سوابق تاریخی پس از واردکردن.")
                ),
                architecturalSummary = "واردکردن JSON و CSV • انتخابگر SAF • نگاشت خودکار شناسه • پیش‌نمایش ایمن"
            ),
            LocalizedReleaseStrings(
                version = "v1.6",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "گروه دکمه‌های متصل M3، سرویس پس‌زمینه و طراحی قرصی",
                date = "اکتبر 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight("گروه دکمه‌های متصل با حاشیه M3 Expressive", "بازطراحی با کانتینر خط‌دار، جداکننده‌ها و تغییر شکل انیمیشنی."),
                    LocalizedReleaseHighlight("سرویس پس‌زمینه مداوم تراشه زنده", "به‌روزرسانی مداوم زمان‌سنج نوار وضعیت Android 16 بدون توقف."),
                    LocalizedReleaseHighlight("یکپارچه‌سازی دکمه‌های تنظیمات", "تبدیل گزینه‌های هشدار 48 ساعته و تراشه زنده به گروه‌های متصل."),
                    LocalizedReleaseHighlight("دیالوگ فشرده تغییر مرحله رشد", "ردیف‌های تک‌خطی قرصی با نشانگر ساعات نور."),
                    LocalizedReleaseHighlight("بهینه‌سازی کاشی‌های مراقبت", "حاشیه‌های گردتر و فضای فشرده‌تر برای استفاده راحت."),
                    LocalizedReleaseHighlight("دیالوگ‌ها و دکمه‌های کاملاً گرد", "اعمال CircleShape بر تمام ورودی‌ها و دکمه‌های تأیید.")
                ),
                architecturalSummary = "گروه‌های متصل M3 • سرویس پس‌زمینه LightCycleTickerService • دیالوگ‌های گرد"
            ),
            LocalizedReleaseStrings(
                version = "v1.5",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "گروه‌های متصل M3، نوار موج‌دار Android 16 و آلارم پس‌زمینه",
                date = "اکتبر 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight("نوار پیشرفت موج‌دار اعلان در Android 16", "یکپارچه‌سازی Notification.ProgressStyle در API 36."),
                    LocalizedReleaseHighlight("گروه‌های دکمه‌های متصل پوسته و Monet", "انیمیشن فنری تغییر شکل هنگام انتخاب حالت پوسته."),
                    LocalizedReleaseHighlight("انحنای کامل در کنترل‌های ردیاب", "گردسازی کامل دکمه‌های مراقبت، تایمر و فیلترهای هیت‌مپ."),
                    LocalizedReleaseHighlight("تراشه زنده با آیکون خورشید و ماه", "نمایش آیکون خورشید/ماه همراه با شمارش معکوس زنده."),
                    LocalizedReleaseHighlight("تغییر فاز دقیق با AlarmManager", "جلوگیری از شمارنده منفی در تغییر فازهای پس‌زمینه."),
                    LocalizedReleaseHighlight("اعلان‌های تک‌خطی فشرده", "نمایش خلاصه و تمیز هشدارهای آبیاری و نگهداری.")
                ),
                architecturalSummary = "Android 16 ProgressStyle • گروه‌های M3 • تراشه خورشید/ماه • آلارم‌های دقیق"
            ),
            LocalizedReleaseStrings(
                version = "v1.4",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "تراشه زنده، خروجی کامل پایگاه داده، توقف نگهداری و تغییر مرحله",
                date = "اکتبر 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight("اعلان زنده و تراشه نوار وضعیت", "نمایش شمارش معکوس و پیشرفت فاز در نوار وضعیت Android 16."),
                    LocalizedReleaseHighlight("خروجی JSON و CSV از Room", "پشتیبان‌گیری محلی از طریق SAF."),
                    LocalizedReleaseHighlight("توقف خودکار پایان تاریکی برای نگهداری", "مکث خودکار چرخه با دیالوگ تأیید ادامه."),
                    LocalizedReleaseHighlight("هشدار آبیاری 48 ساعته", "یادآوری پس از گذشت دو روز از آخرین آبیاری یا کوددهی."),
                    LocalizedReleaseHighlight("خط زمانی متمرکز بر امروز", "کاهش شلوغی با امکان مشاهده کل تاریخچه با یک لمس."),
                    LocalizedReleaseHighlight("حذف چیپ‌های تصادفی تغییر مرحله", "تغییر مرحله فقط از طریق دیالوگ اختصاصی."),
                    LocalizedReleaseHighlight("انتخابگر ترکیبی بستر کشت", "لیست استانداردها به همراه امکان تایپ بستر دلخواه."),
                    LocalizedReleaseHighlight("انتخابگر زمان Material 3", "انتخاب دقیق ساعت شروع روشنایی به صورت 12 ساعته."),
                    LocalizedReleaseHighlight("نمودار روزهای سپری‌شده در خزانه", "منحنی تعاملی با پیش‌نمایش تصویر هر نقطه عطف.")
                ),
                architecturalSummary = "تراشه زنده Android 16 • خروجی SAF • موتور توقف نگهداری • یادآور 48 ساعته"
            ),
            LocalizedReleaseStrings(
                version = "v1.3",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "دوربین خصوصی ایزوله، قفل 7 روزه و بازطراحی M3 Expressive",
                date = "اکتبر 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight("ذخیره‌سازی خصوصی دوربین", "جلوگیری از ورود عکس‌های کشت به گالری عمومی گوشی."),
                    LocalizedReleaseHighlight("ثبت خودکار عکس‌ها در Room", "ذخیره با تاریخ، شناسه، مرحله رشد، روز و ارتفاع."),
                    LocalizedReleaseHighlight("قفل و مقایسه 7 روزه", "نمایش روزانه در هفته اول و تمرکز بر نقاط هفتگی از روز 7."),
                    LocalizedReleaseHighlight("بازطراحی تنظیمات و خزانه", "تضمین کنتراست و معرفی Monet Dynamic Colors."),
                    LocalizedReleaseHighlight("حفظ داده‌ها هنگام به‌روزرسانی", "نگهداری گیاهان کاربر در به‌روزرسانی‌های بعدی."),
                    LocalizedReleaseHighlight("دکمه شناور چندحالته دوربین", "ادغام دوربین و پیوست عکس در یک FAB انیمیشنی."),
                    LocalizedReleaseHighlight("بخش حریم خصوصی در تنظیمات", "افشاگری کامل عملکرد 100% آفلاین.")
                ),
                architecturalSummary = "فضای خصوصی تصویر • قفل 7 روزه • SQLite Room آفلاین • M3 Expressive"
            ),
            LocalizedReleaseStrings(
                version = "v1.2",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "آیکون رسمی، ناوبری فنری و بهبود فرم‌ها",
                date = "اکتبر 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight("آیکون رسمی Google Fonts", "آیکون برداری هماهنگ با پوسته‌های Android 13+."),
                    LocalizedReleaseHighlight("نوار پایین شناور و فنری", "انیمیشن روان با 4 تب کاربردی."),
                    LocalizedReleaseHighlight("دکمه‌های شناور مرتفع", "قرارگیری بدون تداخل بالای نوار ناوبری."),
                    LocalizedReleaseHighlight("بهبود فرم افزودن گیاه", "شبکه تمیز مراحل رشد و دکمه‌های گرد."),
                    LocalizedReleaseHighlight("ادغام تاریخچه تغییرات در تنظیمات", "دسترسی آسان به یادداشت‌های تمام نسخه‌ها."),
                    LocalizedReleaseHighlight("موتور اعلان و ذخیره پوسته", "حفظ پوسته تیره/روشن و رنگ پویا.")
                ),
                architecturalSummary = "SQLite Room آفلاین • Material 3 Expressive • بدون وابستگی خارجی"
            ),
            LocalizedReleaseStrings(
                version = "v1.0",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "انتشار نهایی و رابط Expressive",
                date = "اکتبر 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight("خزانه تعاملی پیشرفت عکس", "مقایسه 7 روزه پیش و پس از رشد."),
                    LocalizedReleaseHighlight("سنجشگر زنده چرخه نور", "کنترل کامل چرخه‌های 18/6، 12/12 و 20/4."),
                    LocalizedReleaseHighlight("هیت‌مپ مراقبت GitHub", "نمای 16 هفته‌ای، ماهانه و سالانه."),
                    LocalizedReleaseHighlight("خروجی گزارش متنی آفلاین", "تهیه فایل متنی (.txt) بدون حساب ابری.")
                ),
                architecturalSummary = "پایگاه داده Room آفلاین • بدون ابر • Material 3 Expressive"
            ),
            LocalizedReleaseStrings(
                version = "v0.9",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "موتور فتوپریود و هشدارهای هوشمند",
                date = "اکتبر 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight("پیش‌تنظیم‌های چرخه نور", "برنامه‌های آماده برای نشا، رویشی، گل‌دهی و اتوفلاور."),
                    LocalizedReleaseHighlight("زنگ‌های محلی دقیق", "اعلان‌های زمان‌بندی آبیاری و تغییر فاز بدون اینترنت.")
                ),
                architecturalSummary = "همگام‌سازی‌شده با ساعت سیستم اندروید."
            ),
            LocalizedReleaseStrings(
                version = "v0.8",
                badgeKind = ReleaseBadgeKind.FOUNDATION,
                releaseTitle = "بنیان اصلی و پوسته Monet",
                date = "اکتبر 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight("اسکافولد منوی شناور پایین", "ناوبری خلوت و مناسب کار با یک دست."),
                    LocalizedReleaseHighlight("رنگ پویا و حالت تیره", "پشتیبانی کامل از حالت تیره، روشن و Monet اندروید 12+.")
                ),
                architecturalSummary = "بدون گرادیانت • سطوح با کنتراست بالا • تایپوگرافی Material 3."
            )
        )
    )
}
