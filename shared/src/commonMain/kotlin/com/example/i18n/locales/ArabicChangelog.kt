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
 * Arabic release history bundle lazily loaded when opening the changelog screen.
 *
 * Yes, even the historical release notes are translated across 28 languages because
 * half-measures stopped being an option three milestones ago.
 */
val ArabicChangelog: ChangelogStrings by lazy {
    ChangelogStrings(
        screenTitle = "ملاحظات الإصدار",
        screenSubtitle = "ما الجديد والمحسّن في PlantHub",
        dialogTitle = "سجل الإصدارات",
        dialogSubtitle = "تاريخ النسخ وترقيات البنية",
        closeButton = "إغلاق سجل الإصدارات",
        architectureHeader = "البنية",
        statusCurrent = "الحالي",
        statusStable = "مستقر",
        statusFoundation = "الأساس",
        releases = listOf(
            LocalizedReleaseStrings(
                version = "v2.0.1",
                badgeKind = ReleaseBadgeKind.CURRENT,
                releaseTitle = "وضع تلقائي للأجهزة اللوحية والقابلة للطي، ألواح آمنة للمفصل وتصميم متعدد الأعمدة",
                date = "ديسمبر 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "محرك تكيف تلقائي للأحجام والطي دون مفاتيح",
                        description = "إضافة محرك AdaptiveWindowSpec المشترك المدرك للحاوية مع Jetpack WindowManager WindowInfoTracker لتفعيل تخطيطات Compact و Medium (>= 600dp) و Expanded (>= 840dp) و Book و Tabletop تلقائياً دون أي إعداد يدوي."
                    ),
                    LocalizedReleaseHighlight(
                        title = "أسطول النباتات ومتتبع الإضاءة الحي جنباً إلى جنب",
                        description = "مقارنة أسطول النباتات بجانب متتبع الإضاءة على الأجهزة اللوحية Expanded والهواتف القابلة للطي Book، إخفاء شرائح الاختيار المكررة في الوضع المزدوج، إضافة صفوف Medium بعمودين وتقسيم المتتبع بنظافة عبر طي Tabletop."
                    ),
                    LocalizedReleaseHighlight(
                        title = "خزنة صور وإعدادات وشبكة لغات متعددة الأعمدة",
                        description = "ترقية خزنة الصور إلى شبكات متجاوبة من عمودين و3 أعمدة مع تحليلات Expanded الجانبية، ترتيب الإعدادات في عمودين متوازنين وتوسيع شبكة اختيار اللغة وحدود العارض Lightbox."
                    ),
                    LocalizedReleaseHighlight(
                        title = "تنقل آمن للمفصل، قلب RTL وتدفق الكبسولات",
                        description = "توسيع الشريط السفلي العائم مع تقسيم التبويبات عبر الطي العمودي، عكس ألواح Book الفيزيائية تلقائياً في RTL، إضافة التفاف FlowRow لمجموعات الكبسولات الضيقة وإبعاد الترحيب والقفل البيومتري عن خط الطي."
                    ),
                    LocalizedReleaseHighlight(
                        title = "إصلاحات التكيف وحزمة الاختبارات",
                        description = "إصلاح عدم تطابق خاصية وضعية AdaptiveWindowSpec ونطاقات الكتل البرمجية في الإعدادات وتباعد التبويبات عند مفصل Book، مدعوماً باختبارات Robolectric ووحدات جديدة في AdaptiveLayoutSpecTest."
                    )
                ),
                architecturalSummary = "KMP AdaptiveWindowSpec • WindowInfoTracker Book & Tabletop • أسطول + متتبع جنباً إلى جنب • خزنة وإعدادات متعددة الأعمدة • قلب مفصل RTL • الإصدار 2.0.1"
            ),
            LocalizedReleaseStrings(
                version = "v2.0.0",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "توطين عالمي لـ 28 لغة، دعم RTL الحقيقي، قفل بصمة الخزنة وتحسينات التصميم",
                date = "ديسمبر 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "حزمة التوطين الكاملة لـ 28 لغة",
                        description = "ترجمة كل الشاشات والإشعارات وشريحة المؤقت والجولة والخصوصية وسجل الإصدارات لـ 28 لغة مع الكشف التلقائي للغة الجهاز والفرز الأبجدي وتنسيق التواريخ والأرقام 0–9."
                    ),
                    LocalizedReleaseHighlight(
                        title = "دعم RTL حقيقي وحماية الخط العربي",
                        description = "مزامنة فورية للغة والاتجاه من اليمين لليسار، عكس المقاييس والرسوم البيانية في الخزنة، عزل النصوص المختلطة Bidi، وتصفير تباعد الحروف المتصلة مع إبقاء أيقونة التشغيل موحدة."
                    ),
                    LocalizedReleaseHighlight(
                        title = "القفل البيومتري للتطبيق وخزنة الصور",
                        description = "تأمين التطبيق وخزنة الصور ببصمة الإصبع أو الوجه أو رمز الجهاز مع القفل التلقائي بالخلفية وحماية FLAG_SECURE ضد لقطات الشاشة."
                    ),
                    LocalizedReleaseHighlight(
                        title = "أزرار كبسولية مرنة بلا حواجز خارجية",
                        description = "ترقية خيارات المظهر والألوان والتنبيهات والشريحة الحية إلى كبسولات مستديرة بقفزة زنبركية وتحول لوني دون إطار خارجي لمظهر أنظف في الإعدادات."
                    ),
                    LocalizedReleaseHighlight(
                        title = "تنظيف الإصدار المستقر والأذونات الذكية",
                        description = "إزالة تنبيهات الاختبار التجريبية والبيانات الأولية لتبدأ الحدائق الجديدة فارغة تماماً، مع طلب إذن الإشعارات تلقائياً عند تفعيل التنبيهات."
                    ),
                    LocalizedReleaseHighlight(
                        title = "إصلاح الأخطاء ولمسات خفية",
                        description = "إصلاح سباقات إغلاق قاعدة البيانات ودقة لمس الرسوم البيانية في RTL، وإثراء التوثيق مع إخفاء بضعة أسرار صغيرة للمستكشفين."
                    )
                ),
                architecturalSummary = "توطين 28 لغة KMP • RTL حقيقي و Bidi • BiometricPrompt و FLAG_SECURE • كبسولات M3 بلا حدود • بداية نظيفة • الإصدار 2.0.0"
            ),
            LocalizedReleaseStrings(
                version = "v1.9.0",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "تعديل النبات الطارئ، أداء المحرك الشامل وتحسينات الاستقرار",
                date = "نوفمبر 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight("تعديل النبات الطارئ في المتابع", "استبدال زر المشاركة في المتابع بتدفق تأكيد موجز من خطوتين بأسلوب Material 3 Expressive لتحديث معرّف النبات والسلالة وعداد الأيام عند إعادة البدء دون حذف السجلات أو الصور."),
                    LocalizedReleaseHighlight("SQLite WAL والاستعادة بالدفعات", "تفعيل Write-Ahead Logging والتخزين المؤقت في الذاكرة لـ Room، وتجميع عمليات استعادة JSON/CSV/ZIP داخل معاملات ذرية مع كتابة النسخ الاحتياطي عبر ملفات .tmp."),
                    LocalizedReleaseHighlight("مؤقت ضوئي بلا هدر وواجهة معزولة", "تقييد نبض المؤقت حسب الحاجة بحيث لا تستهلك الحدائق الخاملة أي خيوط، مع مزامنة إعدادات الخدمة الخلفية وعزل إعادة تركيب قسم LivePhotoperiodSection."),
                    LocalizedReleaseHighlight("إدخال/إخراج خارج الخيط الرئيسي وصور محسّنة", "نقل استيراد الصور وفحص الملفات والنسخ الاحتياطي وتدفقات التصدير/الاستيراد إلى خيوط خلفية مع تحديد أبعاد فك تشفير صور الخزنة."),
                    LocalizedReleaseHighlight("منسقات مخبأة وخرائط محدودة ومخازن رسومية", "إضافة منسقات تاريخ ThreadLocal، وحساب خرائط حرارية محصور بالنافذة الزمنية، وإعادة استخدام مخازن Canvas Path و PathEffect."),
                    LocalizedReleaseHighlight("إصلاح الانهيارات ولمسات خفية", "إصلاح خطأ FlowRow NoSuchMethodError في الإعدادات وإخفاء سر بصري لطيف متزامن مع إعدادات النظام لمن يلاحظه.")
                ),
                architecturalSummary = "تعديل المتابع الطارئ • SQLite WAL ودفعات Room TX • نبض عند الطلب • فك تشفير Coil مصغّر • منسقات ومخازن Canvas مخبأة • الإصدار 1.9.0"
            ),
            LocalizedReleaseStrings(
                version = "v1.8.0",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "البنية المنطقية التقنية، تدقيق الأمان، الترخيص المفتوح وتحسين المحرك",
                date = "أكتوبر 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight("نواة Kotlin Multiplatform و Compose Multiplatform", "ترحيل قاعدة Room مع BundledSQLiteDriver والنماذج ومحرك الإضاءة والخرائط والسمات إلى :shared لأنظمة Android و Desktop JVM و iOS."),
                    LocalizedReleaseHighlight("إعادة تصميم جولة الميزات ومحاذاة دون تداخل", "إعادة كتابة جولة الميزات ببطاقات نقطية واضحة وقسمي الدليل المبسط والتفاصيل التقنية مع حدود أوزان مرنة."),
                    LocalizedReleaseHighlight("توثيق تقني شامل وتعليقات معمارية", "إضافة شروحات KDoc وملاحظات رياضية عبر DAOs و LightCycleEngine و PlantViewModel لشرح دورات 24 ساعة وتصحيح الانحراف."),
                    LocalizedReleaseHighlight("التحقق الأمني 100% دون إنترنت ورخصة MIT", "تدقيق شامل يؤكد انعدام أذونات الشبكة أو التتبع، مع عزل صارم لبيانات SQLite والصور واعتماد رخصة MIT."),
                    LocalizedReleaseHighlight("ضمان التباين العالي في الوضع الداكن و Monet", "ألوان تعبئة واضحة مع نصوص عالية التباين عبر لافتات الخزنة ومراحل النمو وتبويبات التنقل.")
                ),
                architecturalSummary = "Kotlin Multiplatform (:shared) • Room KMP و BundledSQLiteDriver • جولة ميزات معاد تصميمها • توثيق تقني • تباين AAA • 1.8.0"
            ),
            LocalizedReleaseStrings(
                version = "v1.7",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "جولة تفاعلية، مركز تصدير/استيراد قابل للطي، تحسينات الأصناف ونظام التباين العالي",
                date = "أكتوبر 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight("حزمة ZIP كاملة للخزنة وقاعدة البيانات", "تصدير واستعادة قواعد الزراعة مع صور المراحل بالدقة الكاملة غير مضغوطة في أرشيفات .zip محمولة."),
                    LocalizedReleaseHighlight("كشف تلقائي شامل لملفات CSV", "التعرف التلقائي على جداول CSV المنفصلة وتوحيد أسماء الأعمدة وربط السجلات تلقائياً بالصنف الأساسي."),
                    LocalizedReleaseHighlight("جولة تعريفية تفاعلية عند التشغيل الأول", "جولة متعددة الخطوات تشرح الإضاءة وسجلات الرعاية وخزنة الصور والنسخ الاحتياطي، قابلة للإعادة من الإعدادات."),
                    LocalizedReleaseHighlight("بداية نظيفة للحديقة مع إطلاق سريع", "إزالة البيانات المسبقة عند أول تشغيل لتقديم حديقة نظيفة مع زر إضافة أول نبات."),
                    LocalizedReleaseHighlight("مركز التصدير والاستيراد القابل للطي في الإعدادات", "توحيد التصدير اليدوي وحزم ZIP والاستعادة داخل بطاقة قابلة للطي بانسيابية."),
                    LocalizedReleaseHighlight("تحسينات واجهة ملف الصنف الجديد", "ترتيب أبجدي للأيقونات النباتية، قائمة أوساط زراعة متقطعة، شارات مراحل مدمجة وزر إلغاء أحمر دائري."),
                    LocalizedReleaseHighlight("إصلاح مقروئية الوضع الداكن وألوان Monet", "رفع تباين النصوص عبر الشريط السفلي وبطاقات الخزنة ونافذة تغيير مرحلة النمو.")
                ),
                architecturalSummary = "حزم صور ZIP • كشف CSV متعدد الجداول • جولة تفاعلية • حديقة بداية نظيفة • مركز تصدير/استيراد • تباين داكن عالٍ"
            ),
            LocalizedReleaseStrings(
                version = "v1.6.1",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "محرك استيراد JSON الكامل وجداول CSV المتعددة",
                date = "أكتوبر 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight("صف استيراد يدوي مزدوج في الإعدادات", "إضافة أزرار استيراد JSON و CSV دائرية الشكل مباشرة أسفل خيارات التصدير."),
                    LocalizedReleaseHighlight("كشف تلقائي للجداول المتعددة في CSV", "تحليل الأقسام # TABLE: PLANTS و CARE_LOGS و PHOTOS و REMINDER_SETTINGS مع دعم الجداول المفردة."),
                    LocalizedReleaseHighlight("استيعاب مخططات JSON المتعددة", "دعم مفاتيح careLogs/logs و photos/photoEntries و reminderSettings/reminders والهياكل المغلفة."),
                    LocalizedReleaseHighlight("ربط تلقائي للمفاتيح الأجنبية بالصنف الأول", "الحفاظ على 100% من السجلات القديمة بربط المعرّفات غير المرتبطة بأول صنف مستعاد."),
                    LocalizedReleaseHighlight("عناصر نائبة أنيقة لصور المراحل المفقودة", "عرض بطاقات فحص نباتية أنيقة تحفظ رقم اليوم والمرحلة والارتفاع والملاحظات عند غياب الملف."),
                    LocalizedReleaseHighlight("نافذة معاينة وتأكيد قبل الاستيراد", "فحص وعرض أعداد الأصناف والسجلات والصور والجداول قبل استبدال قاعدة البيانات."),
                    LocalizedReleaseHighlight("عرض فوري للجدول الزمني الكامل", "التبديل تلقائياً إلى وضع التاريخ الكامل عند الاستيراد لإظهار كل السجلات المستعادة فوراً.")
                ),
                architecturalSummary = "استيراد JSON و CSV متعدد الجداول • منتقي SAF • ربط تلقائي للمعرّفات • معاينة أمان • استبدال نظيف"
            ),
            LocalizedReleaseStrings(
                version = "v1.6",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "مجموعات أزرار M3 Expressive المؤطرة وخدمة المؤقت الخلفية والجماليات الدائرية",
                date = "أكتوبر 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight("مجموعات أزرار متصلة بإطار M3 Expressive", "إعادة بناء مجموعات الأزرار بإطار خارجي وفواصل داخلية وتغيّر حركي للشكل عند الضغط والاختيار."),
                    LocalizedReleaseHighlight("خدمة خلفية مستمرة لشريحة الحالة الحية", "تطبيق LightCycleTickerService لتحديث العد التنازلي الحي على Android 16 دون تجمد عند إغلاق التطبيق."),
                    LocalizedReleaseHighlight("توحيد مجموعات الأزرار في الإعدادات", "تحويل تنبيهات 48 ساعة وشريحة المؤقت الحية إلى مجموعات متصلة متناسقة مع السمة و Monet."),
                    LocalizedReleaseHighlight("نافذة مدمجة لتبديل مرحلة النمو", "إعادة تصميم صفوف المراحل لتكون مدمجة مع شارات ساعات الإضاءة الدائرية."),
                    LocalizedReleaseHighlight("تبسيط خيارات الرعاية الزراعية", "صقل بلاطات الرعاية السريعة بحواف دائرية 24dp و 26dp لملمس مريح."),
                    LocalizedReleaseHighlight("تدوير كامل للنوافذ وسجلات الرعاية", "ترقية إدخالات اليوم وحقول نقاط الفحص وأزرار الحفظ والإلغاء إلى شكل CircleShape.")
                ),
                architecturalSummary = "مجموعات M3 مؤطرة • خدمة LightCycleTickerService • نوافذ دائرية • محدد مراحل مدمج • تزامن فوري للساعة"
            ),
            LocalizedReleaseStrings(
                version = "v1.5",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "مجموعات M3، مؤشر التقدم المتموج على Android 16 وتحولات المنبه الخلفية",
                date = "أكتوبر 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight("مؤشر تقدم الإشعارات المتموج في Android 16", "دمج Notification.ProgressStyle الرسمي على API 36 مع تراجع سلس على الإصدارات الأقدم."),
                    LocalizedReleaseHighlight("مجموعات أزرار متصلة بنظام M3 Expressive", "ترقية وضع السمة وألوان Monet إلى مجموعات متصلة بفيزياء التحول الحركي."),
                    LocalizedReleaseHighlight("تصميم دائري كامل عبر المتابع وعناصر التحكم", "تحسين أزرار الرعاية ومؤقت الإضاءة ورقاقات عرض مصفوفة النشاط بشكل دائري."),
                    LocalizedReleaseHighlight("شريحة حية بأيقونات الشمس والقمر وعد تنازلي حي", "إظهار أيقونة الشمس للتشغيل والقمر للإطفاء بجانب عد تنازلي مباشر في شريحة الحالة."),
                    LocalizedReleaseHighlight("انتقالات مراحل دقيقة عبر AlarmManager", "إضافة LightCycleAlarmReceiver لمنع العد السالب والانتقال الفوري بين المراحل في الخلفية."),
                    LocalizedReleaseHighlight("إشعارات تنبيه موجزة في سطر واحد", "إعادة تصميم تنبيهات الري 48 ساعة وصيانة الإضاءة لتكون نظيفة ومباشرة.")
                ),
                architecturalSummary = "Android 16 ProgressStyle • مجموعات M3 المتصلة • شريحة الشمس والقمر • منبهات AlarmManager الدقيقة"
            ),
            LocalizedReleaseStrings(
                version = "v1.4",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "إشعار الشريحة الحية، التصدير الكامل، توقف الصيانة التلقائي ومبدّل المراحل",
                date = "أكتوبر 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight("إشعار التحديث الحي وشريحة شريط الحالة", "إشعار دائم مرفّع في Android 16 يعرض العد التنازلي والتحول القادم وتقدم المرحلة في شريط الحالة وشاشة القفل."),
                    LocalizedReleaseHighlight("تصدير قاعدة Room بصيغتي JSON و CSV", "تصدير جميع البيانات والسجلات والصور والإعدادات عبر منتقي ملفات النظام SAF."),
                    LocalizedReleaseHighlight("إيقاف تلقائي للصيانة واستئناف دورة الإضاءة", "تتوقف الإضاءة تلقائياً بعد مرحلة الظلام لإتاحة الصيانة مع إشعار ونافذة تأكيد للاستئناف."),
                    LocalizedReleaseHighlight("تنبيهات الري والترطيب كل 48 ساعة", "مراقب خلفي يتتبع الوقت منذ آخر ري أو تسميد ويرسل تذكيرات عند مرور 48 ساعة."),
                    LocalizedReleaseHighlight("جدول رعاية يومي في المتابع", "يعرض المتابع إجراءات اليوم افتراضياً مع زر فوري لعرض السجل التاريخي الكامل."),
                    LocalizedReleaseHighlight("حوار مرحلة النمو وإزالة الرقاقات السريعة", "منع التغيير العرضي للمرحلة عبر اشتراط التأكيد في نافذة اختيار مرحلة النمو."),
                    LocalizedReleaseHighlight("محدد الركيزة الهجين في ملف الصنف الجديد", "قائمة منسدلة بأوساط الزراعة القياسية مع إمكانية كتابة خلطات مخصصة."),
                    LocalizedReleaseHighlight("منتقي وقت التشغيل المرن Material 3", "منتقي وقت تفاعلي بنظام 12 ساعة لاختيار وقت بدء الإضاءة بدقة."),
                    LocalizedReleaseHighlight("منحنى تفاعلي للأيام المنقضية في الخزنة", "بطاقة تحليلات قابلة للتوسيع ترسم الأيام التراكمية مع معاينة مصغرة عند لمس النقاط.")
                ),
                architecturalSummary = "تحديثات Android 16 الحية • مصدّر SAF JSON/CSV • محرك توقف الصيانة • مجدول تنبيهات 48 ساعة"
            ),
            LocalizedReleaseStrings(
                version = "v1.3",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "عزل الكاميرا الخاص، قفل مراحل 7 أيام وتجديد M3 Expressive",
                date = "أكتوبر 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight("تخزين خاص معزول لصور الكاميرا", "حفظ صور الكاميرا داخل مجلد التطبيق الخاص فقط دون إرسالها إلى المعرض العام."),
                    LocalizedReleaseHighlight("حفظ تلقائي للصور في قاعدة Room", "تسجيل الصور اليومية والمستوردة تلقائياً مع التاريخ والصنف والمرحلة واليوم والارتفاع."),
                    LocalizedReleaseHighlight("قفل ومقارنة المراحل كل 7 أيام", "عرض الصور اليومية في أول 7 أيام ثم قفل الأيام الوسطية للتركيز على نقاط المقارنة الأسبوعية."),
                    LocalizedReleaseHighlight("إعادة تصميم الإعدادات والخزنة بأسلوب M3 Expressive", "شارات لونية ومؤشرات عزل محلية وتحديث اسم Monet Dynamic Colors."),
                    LocalizedReleaseHighlight("حفظ بيانات النباتات عبر التحديثات", "الحفاظ على أصناف المستخدم وسجلاته عند تحديث التطبيق دون إعادة ضبط."),
                    LocalizedReleaseHighlight("زر كاميرا عائم متمدد (Speed Dial)", "دمج أزرار الكاميرا في زر عائم واحد يتحول حركياً لخياري إرفاق صورة والتقاط صورة يومية."),
                    LocalizedReleaseHighlight("ملخص الخصوصية ونافذة الإفصاح الكاملة", "قسم قابل للتوسيع في الإعدادات مع نافذة الشروط الكاملة والعمل دون اتصال.")
                ),
                architecturalSummary = "تخزين صور خاص معزول • محرك قفل 7 أيام • SQLite Room محلي 100% • تصميم M3 Expressive"
            ),
            LocalizedReleaseStrings(
                version = "v1.2",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "الأيقونة الرسمية للقنب، شريط التنقل المرن وتحسين النماذج",
                date = "أكتوبر 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight("أيقونة القنب الرسمية من Google Fonts", "أيقونة متجهية أصلية متوافقة مع الأيقونات ذات السمة في Android 13+."),
                    LocalizedReleaseHighlight("شريط قائمة سفلي عائم بحركة نابضة", "فيزياء ارتداد ناعمة وتبويبات مريحة من 4 وجهات رئيسية."),
                    LocalizedReleaseHighlight("أزرار إجراءات عائمة مرتفعة", "ارتفاع 96dp فوق شريط التنقل لتفادي أي تداخل بصري."),
                    LocalizedReleaseHighlight("تحسين نموذج إضافة صنف جديد", "شبكة مراحل واضحة، اختيار سهل للوقت، وحقول ملاحظات مرتبة مع أزرار دائرية."),
                    LocalizedReleaseHighlight("دمج سجل التغييرات داخل الإعدادات", "معاينة مختصرة قابلة للتوسيع مع نافذة عرض كاملة لتاريخ الإصدارات."),
                    LocalizedReleaseHighlight("محرك الإشعارات وحفظ تفضيلات السمة", "أيقونة إشعارات مخصصة وقناة عالية الأولوية وحفظ اختيار Monet والوضع الداكن/الفاتح.")
                ),
                architecturalSummary = "SQLite Room محلي 100% • Material 3 Expressive • صفر تبعيات خارجية"
            ),
            LocalizedReleaseStrings(
                version = "v1.0",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "الإطلاق الإنتاجي وواجهة Expressive",
                date = "أكتوبر 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight("خزنة تطور الصور التفاعلية", "التقاط أو إرفاق صور المظلة ومراجعات المقارنة كل 7 أيام."),
                    LocalizedReleaseHighlight("مؤشر الدورة الضوئية بساعة النظام", "عد تنازلي فوري لدورات 18/6 و 12/12 و 20/4 مع أزرار بدء وإيقاف وإعادة ضبط."),
                    LocalizedReleaseHighlight("خريطة GitHub الحرارية للرعاية", "شبكات نشاط لـ 16 أسبوعاً وشهرياً وسنوياً توثق التزامات الرعاية اليومية."),
                    LocalizedReleaseHighlight("مصدّر تقارير نصية دون اتصال", "إنشاء ومشاركة تقارير زراعية نصية نظيفة (.txt) دون حسابات سحابية.")
                ),
                architecturalSummary = "Room محلي 100% • صفر اعتماد على السحابة • Material 3 Expressive"
            ),
            LocalizedReleaseStrings(
                version = "v0.9",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "محرك الدورة الضوئية والتنبيهات الذكية",
                date = "أكتوبر 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight("جداول إضاءة مسبقة الإعداد", "روتين جاهز للشتلة والنمو الخضري (18/6) والإزهار (12/12) والإزهار التلقائي (20/4)."),
                    LocalizedReleaseHighlight("منبهات محلية دقيقة", "إشعارات محلية للري وتحولات الإضاءة دون اتصال بالإنترنت.")
                ),
                architecturalSummary = "مزامنة مع ساعة نظام Android لتتبع موثوق في الخلفية."
            ),
            LocalizedReleaseStrings(
                version = "v0.8",
                badgeKind = ReleaseBadgeKind.FOUNDATION,
                releaseTitle = "الأساس الجوهري وسمة Monet",
                date = "أكتوبر 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight("هيكل القائمة السفلية العائمة", "شريط تنقل مرتفع يحافظ على نظافة الشاشات وسهولة الاستخدام بيد واحدة."),
                    LocalizedReleaseHighlight("الألوان الديناميكية والوضع الداكن", "دعم كامل للوضع الداكن والفاتح واستخراج ألوان الخلفية في Android 12+.")
                ),
                architecturalSummary = "دون تدرجات لونية • أسطح عالية التباين • طباعة Material 3 نقية."
            )
        )
    )
}
