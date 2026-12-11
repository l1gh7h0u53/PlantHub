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
 * Bengali release history bundle lazily loaded when opening the changelog screen.
 *
 * Yes, even the historical release notes are translated across 28 languages because
 * half-measures stopped being an option three milestones ago.
 */
val BengaliChangelog: ChangelogStrings by lazy {
    ChangelogStrings(
        screenTitle = "রিলিজ নোট",
        screenSubtitle = "PlantHub-এ নতুন ও উন্নত কী কী এসেছে",
        dialogTitle = "রিলিজ লগ",
        dialogSubtitle = "সংস্করণ ইতিহাস ও আর্কিটেকচার আপগ্রেড",
        closeButton = "রিলিজ লগ বন্ধ করুন",
        architectureHeader = "আর্কিটেকচার",
        statusCurrent = "বর্তমান",
        statusStable = "স্থিতিশীল",
        statusFoundation = "ভিত্তি",
        releases = listOf(
            LocalizedReleaseStrings(
                version = "v2.0.1",
                badgeKind = ReleaseBadgeKind.CURRENT,
                releaseTitle = "স্বয়ংক্রিয় ট্যাবলেট ও ফোল্ডেবল অ্যাডাপ্টিভ মোড, হিঞ্জ-নিরাপদ প্যান ও মাল্টি-কলাম পলিশ",
                date = "ডিসেম্বর ২০২৬",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "টগল-মুক্ত অ্যাডাপ্টিভ ব্রেকপয়েন্ট ও পশ্চার ইঞ্জিন",
                        description = "যৌথ কন্টেইনার-সচেতন AdaptiveWindowSpec ইঞ্জিন এবং Jetpack WindowManager WindowInfoTracker যুক্ত করা হয়েছে যাতে Compact, Medium (>= 600dp), Expanded (>= 840dp), Book ও Tabletop লেআউট কোনো ম্যানুয়াল সেটিং ছাড়াই স্বয়ংক্রিয়ভাবে সক্রিয় হয়।"
                    ),
                    LocalizedReleaseHighlight(
                        title = "পাশাপাশি প্ল্যান্টস ফ্লিট ও লাইভ লাইট ট্র্যাকার",
                        description = "Expanded ট্যাবলেট এবং Book ফোল্ডেবল ডিভাইসে প্ল্যান্টস ফ্লিটকে লাইভ লাইট ট্র্যাকারের পাশে যুক্ত করা হয়েছে, ডুয়াল-প্যান মোডে ডুপ্লিকেট চিপ লুকানো হয়েছে, ২-কলাম Medium সারি যোগ হয়েছে এবং Tabletop ভাঁজে ট্র্যাকার পরিচ্ছন্নভাবে ভাগ করা হয়েছে।"
                    ),
                    LocalizedReleaseHighlight(
                        title = "মাল্টি-কলাম ফটো ভল্ট, সেটিংস ও ভাষা গ্রিড",
                        description = "পাশাপাশি Expanded অ্যানালিটিক্সসহ ফটো ভল্টকে ২ ও ৩-কলাম রেসপনসিভ গ্রিডে উন্নীত করা হয়েছে, সেটিংসকে দুটি ভারসাম্যপূর্ণ কলামে সাজানো হয়েছে এবং ভাষা নির্বাচক গ্রিড ও Lightbox সীমা বাড়ানো হয়েছে।"
                    ),
                    LocalizedReleaseHighlight(
                        title = "হিঞ্জ-নিরাপদ নেভিগেশন, RTL ফ্লিপ ও পিল রিফ্লো",
                        description = "উল্লম্ব ভাঁজ জুড়ে ট্যাব বিভাজনসহ ফ্লোটিং বটম বার প্রশস্ত করা হয়েছে, RTL-এ ফিজিক্যাল Book Start/End প্যান স্বয়ংক্রিয়ভাবে উল্টে দেওয়া হয়েছে, সরু পিল গ্রুপের জন্য FlowRow ফলব্যাক যোগ হয়েছে এবং অনবোর্ডিং ও বায়োমেট্রিক লক ভাঁজ থেকে দূরে রাখা হয়েছে।"
                    ),
                    LocalizedReleaseHighlight(
                        title = "অ্যাডাপ্টিভ বাগ ফিক্স ও যাচাইকরণ স্যুইট",
                        description = "AdaptiveWindowSpec পশ্চার প্রপার্টি অমিল, সেটিংস ব্লক ল্যাম্বডা স্কোপিং ও Book হিঞ্জ ট্যাব স্পেসিং ঠিক করা হয়েছে, যা AdaptiveLayoutSpecTest-এর নতুন Robolectric ও ইউনিট টেস্ট দ্বারা নিশ্চিত।"
                    )
                ),
                architecturalSummary = "KMP AdaptiveWindowSpec • WindowInfoTracker Book ও Tabletop • পাশাপাশি ফ্লিট + ট্র্যাকার • মাল্টি-কলাম ভল্ট ও সেটিংস • RTL হিঞ্জ ফ্লিপ • সংস্করণ ২.০.১"
            ),
            LocalizedReleaseStrings(
                version = "v2.0.0",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "২৮-ভাষা লোকালাইজেশন, সম্পূর্ণ RTL, বায়োমেট্রিক ভল্ট লক ও পিল UI পলিশ",
                date = "ডিসেম্বর ২০২৬",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "২৮টি ভাষায় সম্পূর্ণ লোকালাইজেশন",
                        description = "ডিভাইসের লোকেল শনাক্তকরণ, সক্রিয় ভাষায় বর্ণানুক্রমিক সাজানো এবং ০–৯ স্থানীয় তারিখ/সময়/দশমিক ফরম্যাটসহ সব স্ক্রিন, বিজ্ঞপ্তি ও চেঞ্জলগ ২৮ ভাষায় অনূদিত।"
                    ),
                    LocalizedReleaseHighlight(
                        title = "প্রকৃত RTL ও কার্সিভ টাইপোগ্রাফি সুরক্ষা",
                        description = "আরবি ও ফার্সির জন্য লাইভ ডান-থেকে-বাম লেআউট ও ওএস সিঙ্ক, মিরর করা লাইট গেজ ও ভল্ট চার্ট, Bidi টেক্সট আইসোলেশন এবং সার্বজনীন প্লে আইকন।"
                    ),
                    LocalizedReleaseHighlight(
                        title = "বায়োমেট্রিক অ্যাপ ও ফটো ভল্ট লক",
                        description = "ফিঙ্গারপ্রিন্ট, ফেস আনলক বা ডিভাইস পিনের মাধ্যমে ফটো ভল্ট ও সম্পূর্ণ অ্যাপ সুরক্ষা, ব্যাকগ্রাউন্ড অটো-লক এবং FLAG_SECURE স্ক্রিন সুরক্ষা।"
                    ),
                    LocalizedReleaseHighlight(
                        title = "আউটার ব্যারিয়ারমুক্ত বাউন্সি পিল সেটিংস",
                        description = "থিম, মনেট, অ্যালার্ট ও লাইভ চিপ বাটনগুলোকে স্প্রিং বাউন্স ও রঙ পরিবর্তনের পূর্ণ পিল আকারে আপগ্রেড করে বাইরের বর্ডার সরানো হয়েছে।"
                    ),
                    LocalizedReleaseHighlight(
                        title = "স্থিতিশীল ক্লিনআপ ও স্বয়ংক্রিয় অনুমতি",
                        description = "বেটা টেস্ট অ্যালার্ট ও স্টার্টার বীজ ডেটা সরিয়ে নতুন ইনস্টল সম্পূর্ণ খালি রাখা হয়েছে এবং অ্যালার্ট চালুর সময় স্বয়ংক্রিয়ভাবে নোটিফিকেশন অনুমতি চাওয়া হয়।"
                    ),
                    LocalizedReleaseHighlight(
                        title = "বাগ ফিক্স, ডকুমেন্টেশন ও গোপন চমক",
                        description = "ডাটাবেস ক্লোজিং রেস ও RTL চার্ট টাচ নির্ভুলতা ঠিক করা হয়েছে, কোড কমেন্ট বাড়ানো হয়েছে এবং অন্বেষকদের জন্য নীরবে কিছু গোপন বিষয় লুকানো হয়েছে।"
                    )
                ),
                architecturalSummary = "২৮-ভাষা KMP i18n • প্রকৃত RTL ও Bidi • BiometricPrompt ও FLAG_SECURE • ব্যারিয়ারমুক্ত M3 পিল • সংস্করণ ২.০.০"
            ),
            LocalizedReleaseStrings(
                version = "v1.9.0",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "জরুরি গাছ সম্পাদনা, ফুল-স্ট্যাক ইঞ্জিন পারফরম্যান্স ও স্থিতিশীলতা উন্নতি",
                date = "নভেম্বর 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "ট্র্যাকারে জরুরি গাছ সম্পাদনা",
                        description = "ট্র্যাকার শেয়ার বোতামটিকে একটি সংক্ষিপ্ত Material 3 Expressive দুই-ধাপের নিশ্চিতকরণ প্রবাহ দিয়ে প্রতিস্থাপন করা হয়েছে যাতে পুনরায় শুরুর সময় বিদ্যমান যত্ন লগ বা ছবি না মুছেই গাছের পরিচিতি, স্ট্রেইন ও দিন গণক পরিবর্তন করা যায়।"
                    ),
                    LocalizedReleaseHighlight(
                        title = "SQLite WAL ও ব্যাচ পুনরুদ্ধার",
                        description = "Room-এর জন্য SQLite Write-Ahead Logging ও মেমরি টেম্প স্টোর সক্রিয় করা হয়েছে, পারমাণবিক লেনদেনের মধ্যে JSON/CSV/ZIP পুনরুদ্ধার ইনসার্ট ব্যাচ করা হয়েছে এবং স্বয়ংক্রিয় ব্যাকআপগুলো .tmp-স্টেজড ফাইলে সরানো হয়েছে।"
                    ),
                    LocalizedReleaseHighlight(
                        title = "জিরো-ওয়েস্ট ফটোপিরিয়ড টিকার ও বিচ্ছিন্ন UI",
                        description = "1-সেকেন্ড টাইমার টিকারটি চাহিদা-ভিত্তিক করা হয়েছে যাতে নিষ্ক্রিয় বাগান শূন্য করুটিন জাগায়, মেমরিতে ফটোপিরিয়ড অবস্থা পরিষ্কারভাবে মূল্যায়ন করা হয়েছে, ব্যাকগ্রাউন্ড পরিষেবার পছন্দ সিঙ্ক ঠিক করা হয়েছে এবং LivePhotoperiodSection পুনর্গঠন বিচ্ছিন্ন করা হয়েছে।"
                    ),
                    LocalizedReleaseHighlight(
                        title = "অফ-মেইন-থ্রেড I/O ও ডাউনস্যাম্পল ছবি ভল্ট",
                        description = "ছবি আমদানি, ফাইলের প্রাপ্যতা পরীক্ষা, ডিবাউন্সড ব্যাকআপ এবং রপ্তানি/আমদানি স্ট্রিমগুলো ব্যাকগ্রাউন্ড ডিসপ্যাচারে সরানো হয়েছে এবং ছবি ভল্ট ও বিশ্লেষণ থাম্বনেইল ডিকোডিং আকার সীমাবদ্ধ করা হয়েছে।"
                    ),
                    LocalizedReleaseHighlight(
                        title = "ক্যাশড ফরম্যাটার, সীমাবদ্ধ হিটম্যাপ ও চার্ট বাফার",
                        description = "ThreadLocal তারিখ/ক্যালেন্ডার ফরম্যাটার (iOS-এ ক্যাশড NSDateFormatter), কীযুক্ত সেলসহ উইন্ডো-সীমাবদ্ধ হিটম্যাপ গণনা এবং গেজ ও চার্টে পুনর্ব্যবহৃত Canvas Path/PathEffect বাফার যোগ করা হয়েছে।"
                    ),
                    LocalizedReleaseHighlight(
                        title = "ক্র্যাশ সমাধান ও নীরব অভ্যন্তরীণ পরিমার্জন",
                        description = "Settings FlowRow NoSuchMethodError ক্র্যাশ সমাধান করা হয়েছে, লেআউট নিখুঁত করা হয়েছে এবং কৌতূহলী চোখের জন্য হুডের নিচে একটি অপ্রকাশিত OS-সচেতন ছোট দৃশ্যমান গোপনীয়তা চুপিসারে রাখা হয়েছে।"
                    )
                ),
                architecturalSummary = "জরুরি ট্র্যাকার সম্পাদনা • SQLite WAL ও ব্যাচ Room TX • চাহিদা-ভিত্তিক টিকার • ডাউনস্যাম্পল Coil ডিকোড • ক্যাশড ফরম্যাটার ও Canvas বাফার • অ্যাপ সংস্করণ 1.9.0"
            ),
            LocalizedReleaseStrings(
                version = "v1.8.0",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "প্রযুক্তিগত লজিক আর্কিটেকচার, নিরাপত্তা নিরীক্ষা সনদ, ওপেন-সোর্স লাইসেন্সিং ও ইঞ্জিন পরিমার্জন",
                date = "অক্টোবর 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Kotlin Multiplatform (KMP) ও Compose Multiplatform কোর",
                        description = "Android, Desktop JVM ও iOS লক্ষ্য করে Room SQLite ডেটাবেস (BundledSQLiteDriver সহ), ডোমেইন মডেল, ফটোপিরিয়ড ইঞ্জিন, হিটম্যাপ ক্যালকুলেটর, থিম টোকেন ও শেয়ার্ড CMP UI উপাদানগুলো :shared-এ স্থানান্তরিত হয়েছে।"
                    ),
                    LocalizedReleaseHighlight(
                        title = "পুনর্গঠিত ফিচার ট্যুর ও সংঘর্ষহীন বিন্যাস",
                        description = "সহজবোধ্য বুলেট কার্ড এবং সুবিন্যস্ত সহজ নির্দেশিকা / প্রযুক্তিগত বিবরণ বিভাগসহ ফিচার ট্যুর পুনরায় লেখা হয়েছে, স্পষ্ট ট্যাপ ইঙ্গিত সরানো হয়েছে এবং সেটিংস ও ভল্ট হেডারে নমনীয় প্রস্থ সীমা যোগ করা হয়েছে।"
                    ),
                    LocalizedReleaseHighlight(
                        title = "বিস্তৃত প্রযুক্তিগত লজিক ও ইনলাইন আর্কিটেকচার মন্তব্য",
                        description = "সকল Room DAO, AppDatabase, LightCycleEngine এবং PlantViewModel-এ 24ঘ বৃত্তাকার মডিউলো টাইমার, ইপোক ড্রিফট ক্ষতিপূরণ, ক্যাসকেড ফরেন কি এবং O(1) ড্রাই-ব্যাক ইনডেক্স কোয়েরি ব্যাখ্যাকারী বিস্তারিত KDoc ও গাণিতিক নোট যোগ করা হয়েছে।"
                    ),
                    LocalizedReleaseHighlight(
                        title = "100% অফলাইন এয়ার-গ্যাপড নিরাপত্তা যাচাই ও MIT লাইসেন্স",
                        description = "শূন্য নেটওয়ার্ক অনুমতি, শূন্য বাহ্যিক টেলিমেট্রি বা গোপন তথ্য ফাঁস, কঠোর স্থানীয় SQLite/ছবি স্যান্ডবক্সিং এবং আনুষ্ঠানিক MIT ওপেন-সোর্স লাইসেন্সিং নিশ্চিত করে কঠোর নিরাপত্তা ও ম্যানিফেস্ট নিরীক্ষা সম্পন্ন হয়েছে।"
                    ),
                    LocalizedReleaseHighlight(
                        title = "হাই-কনট্রাস্ট ডার্ক মোড ও মোনেট ডায়নামিক কনট্রাস্ট নিশ্চয়তা",
                        description = "ছবি ভল্ট মাইলস্টোন লক ব্যানার ও জাত বৃদ্ধির পর্যায়ে গাঢ় টেক্সটসহ (#261900 / #00210B) উজ্জ্বল পূর্ণ কন্টেইনার এবং অনির্বাচিত নেভিগেশন ট্যাবের জন্য 100% উজ্জ্বলতা নিশ্চিত করা হয়েছে।"
                    )
                ),
                architecturalSummary = "Kotlin Multiplatform (:shared Android/Desktop/iOS) • Room KMP ও BundledSQLiteDriver • পুনর্গঠিত বুলেট ফিচার ট্যুর • ইনলাইন প্রযুক্তিগত লজিক ডকুমেন্টেশন • মোনেট AAA কনট্রাস্ট টোকেন • অ্যাপ সংস্করণ 1.8.0"
            ),
            LocalizedReleaseStrings(
                version = "v1.7",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "ইন্টারঅ্যাক্টিভ অনবোর্ডিং ট্যুর, সংকোচনযোগ্য রপ্তানি/আমদানি হাব, জাত এর্গোনমিক্স ও হাই-কনট্রাস্ট সিস্টেম",
                date = "অক্টোবর 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "পূর্ণ-মানের ছবি ভল্ট ও ডেটাবেস ZIP ব্যাকআপ বান্ডেল",
                        description = "ডিভাইস পরিবর্তনের সময় প্রকৃত দৃশ্যমান গুণমান বজায় রেখে বহনযোগ্য .zip আর্কাইভে অসংকুচিত, পূর্ণ-রেজোলিউশন মাইলস্টোন ছবিসহ সম্পূর্ণ চাষাবাদ ডেটাবেস রপ্তানি ও পুনরুদ্ধার করুন।"
                    ),
                    LocalizedReleaseHighlight(
                        title = "সর্বজনীন CSV স্বয়ংক্রিয় শনাক্তকরণ ও সহনশীল গ্রহণ",
                        description = "বিভাগ ট্যাগ ছাড়াই একক CSV সারণি স্বয়ংক্রিয়ভাবে শনাক্ত করে, camelCase, snake_case ও পাঠযোগ্য হেডার স্বাভাবিক করে এবং স্বয়ংক্রিয় প্রাথমিক জাত লিংকিংয়ের মাধ্যমে শূন্য ডেটা ক্ষতি নিশ্চিত করে।"
                    ),
                    LocalizedReleaseHighlight(
                        title = "ইন্টারঅ্যাক্টিভ প্রথম-চালু অনবোর্ডিং ক্যারousel",
                        description = "ফটোপিরিয়ড আলো, M3 যত্ন খাতা, ছবি ভল্ট ও ব্যাকআপ বহনযোগ্যতা সহজ ও প্রযুক্তিগত ভাষায় ব্যাখ্যাকারী ধাপে ধাপে ট্যুর। সেটিংস থেকে যেকোনো সময় পুনরায় চালানো যায়।"
                    ),
                    LocalizedReleaseHighlight(
                        title = "দ্রুত চালুর সুবিধাযুক্ত পরিচ্ছন্ন বাগান শূন্য-অবস্থা",
                        description = "নতুন চালুর সময় স্বয়ংক্রিয় স্টার্টার গাছ যোগ করা সরানো হয়েছে, ফলে কেন্দ্রস্থ 'প্রথম গাছ যোগ করুন' অ্যাকশনসহ পরিচ্ছন্ন ও গোছানো বাগান পাওয়া যায়।"
                    ),
                    LocalizedReleaseHighlight(
                        title = "সেটিংসে সংকোচনযোগ্য রপ্তানি/আমদানি হাব",
                        description = "ম্যানুয়াল ফাইল রপ্তানি, সম্পূর্ণ ZIP ব্যাকআপ এবং পুনরুদ্ধার কার্যক্রমকে একটি অ্যানিমেটেড সংকোচনযোগ্য 'রপ্তানি/আমদানি' কার্ডের অধীনে একত্রিত করা হয়েছে।"
                    ),
                    LocalizedReleaseHighlight(
                        title = "নতুন জাতের প্রোফাইল UI পরিমার্জন",
                        description = "বর্ণানুক্রমিক বোটানিক্যাল আইকন, বিভক্ত ব্যবধান ও পূর্ণ আইটেমসহ M3 Expressive সাবস্ট্রেট পপআপ তালিকা, সংক্ষিপ্ত বৃদ্ধির পর্যায় পিল এবং লাল পিল-আকৃতির বাতিল বোতাম।"
                    ),
                    LocalizedReleaseHighlight(
                        title = "হাই-কনট্রাস্ট ডার্ক মোড ও মোনেট পাঠযোগ্যতা সংস্কার",
                        description = "ফ্লোটিং বটম মেনু বার, ছবি ভল্ট কার্ড এবং বৃদ্ধির পর্যায় পরিবর্তন ডায়ালগে টেক্সট কনট্রাস্ট উন্নত করা হয়েছে, যা ডার্ক ও ডায়নামিক মোনেট থিমে পড়ার অসুবিধা দূর করেছে।"
                    )
                ),
                architecturalSummary = "একক ZIP ছবি বান্ডেলিং • বহু-সারণি CSV স্বয়ংক্রিয় শনাক্তকরণ • ইন্টারঅ্যাক্টিভ ফিচার ক্যারousel • পরিচ্ছন্ন শূন্য-অবস্থা বাগান • সংকোচনযোগ্য রপ্তানি/আমদানি হাব • M3 বিভক্ত সাবস্ট্রেট তালিকা • লাল পিল বাতিল বোতাম • হাই-কনট্রাস্ট ডার্ক/মোনেট থিমিং"
            ),
            LocalizedReleaseStrings(
                version = "v1.6.1",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "সম্পূর্ণ JSON ও বহু-সারণি CSV চাষাবাদ খাতা আমদানি ইঞ্জিন",
                date = "অক্টোবর 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "সেটিংসে যুগল ম্যানুয়াল আমদানি অ্যাকশন সারি",
                        description = "রপ্তানি নিয়ন্ত্রণের ঠিক নিচে 'JSON আমদানি' (tertiaryContainer) ও 'CSV আমদানি' (outlined)-এর জন্য সম্পূর্ণ গোলাকার পিল বোতামসহ এর্গোনॉমিক 'ম্যানুয়াল আমদানি / পুনরুদ্ধার' সারি যোগ করা হয়েছে।"
                    ),
                    LocalizedReleaseHighlight(
                        title = "সর্বজনীন বহু-সারণি CSV স্বয়ংক্রিয় শনাক্তকরণ",
                        description = "বিভাগ-সচেতন CSV পার্সিং যুক্ত করা হয়েছে যা একক-সারণি জাত CSV সমর্থন করার পাশাপাশি # TABLE: PLANTS, CARE_LOGS, PHOTOS এবং REMINDER_SETTINGS স্বয়ংক্রিয়ভাবে শনাক্ত ও নিষ্কাশন করে।"
                    ),
                    LocalizedReleaseHighlight(
                        title = "বহু-স্কিমা কী ও র‍্যাপড অবজেক্ট গ্রহণ",
                        description = "careLogs/logs, photos/photoEntries এবং reminderSettings/reminders উভয় ফরম্যাটের পাশাপাশি র‍্যাপড রুট ডেটা কাঠামো স্বচ্ছভাবে সমাধান করে।"
                    ),
                    LocalizedReleaseHighlight(
                        title = "ফরেন কির জন্য স্বয়ংক্রিয় প্রাথমিক জাত লিংকিং",
                        description = "সংযোগহীন পুরোনো গাছের ID-কে প্রথম পুনরুদ্ধারকৃত জাতের সাথে স্বয়ংক্রিয়ভাবে যুক্ত করে 100% যত্ন লগ ও মাইলস্টোন এন্ট্রি সংরক্ষণ করে, ফলে SQLite ফরেন-কি ত্রুটি রোধ হয়।"
                    ),
                    LocalizedReleaseHighlight(
                        title = "সহনশীল বোটানিক্যাল ছবির প্লেসহোল্ডার",
                        description = "স্থানীয় ছবির ফাইল অনুপস্থিত থাকা মাইলস্টোন এন্ট্রিগুলোতে এখন দিনের সংখ্যা, বৃদ্ধির পর্যায় ব্যাজ, ক্যানোপি উচ্চতা ও পর্যবেক্ষণ লগসহ সুন্দর বোটানিক্যাল চেকপয়েন্ট কার্ড দেখা যায়।"
                    ),
                    LocalizedReleaseHighlight(
                        title = "পূর্ব-আমদানি নিরাপত্তা প্রিভিউ ও নিশ্চিতকরণ মোডাল",
                        description = "রেকর্ড প্রতিস্থাপনের আগে জাত, যত্ন লগ, ছবি ও রিমাইন্ডার সময়সূচীর সঠিক সংখ্যা পরীক্ষা ও প্রদর্শন করে দুর্ঘটনাজনিত ডেটা ক্ষতি রোধ করে।"
                    ),
                    LocalizedReleaseHighlight(
                        title = "তাৎক্ষণিক কালানুক্রমিক সময়রেখা প্রসারণ",
                        description = "আমদানির পরপরই যত্নের খাতাকে স্বয়ংক্রিয়ভাবে সম্পূর্ণ ইতিহাস মোডে নিয়ে যায় যাতে পুনরুদ্ধার করা সকল জল, স্প্রে, পুষ্টি ও LST ঘটনা সাথে সাথে দেখা যায়।"
                    )
                ),
                architecturalSummary = "সম্পূর্ণ JSON ও বহু-সারণি CSV আমদানি • SAF ডকুমেন্ট পিকার • বহু-স্কিমা কী গ্রহণ • স্বয়ংক্রিয় জাত ID রিম্যাপিং • বোটানিক্যাল ছবি চেকপয়েন্ট প্লেসহোল্ডার • পরিচ্ছন্ন ডেটাবেস প্রতিস্থাপন"
            ),
            LocalizedReleaseStrings(
                version = "v1.6",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "M3 Expressive আউটলাইন্ড সংযুক্ত গ্রুপ, ব্যাকগ্রাউন্ড টিকার পরিষেবা ও গোলাকার বোটানিক্যাল নান্দনিকতা",
                date = "অক্টোবর 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Material 3 Expressive আউটলাইন্ড সংযুক্ত বোতাম গ্রুপ",
                        description = "আউটলাইন্ড কন্টেইনার, অভ্যন্তরীণ বিভাজক, স্বতন্ত্র চাপ আকার সংকোচন এবং গোল থেকে বর্গাকারে অ্যানিমেটেড নির্বাচন মরফিংসহ আনুষ্ঠানিক M3 Expressive নির্দেশিকা মেনে সংযুক্ত বোতাম গ্রুপ পুনর্গঠিত হয়েছে।"
                    ),
                    LocalizedReleaseHighlight(
                        title = "নিরবচ্ছিন্ন লাইভ স্ট্যাটাস চিপ ব্যাকগ্রাউন্ড পরিষেবা",
                        description = "অ্যাপ বন্ধ করলেও স্ট্যাটাস বার ও লক স্ক্রিনে Android 16 লাইভ স্ট্যাটাস কাউন্টডাউন স্থির না হয়ে চলমান রাখতে LightCycleTickerService যুক্ত হয়েছে, সাথে পুনরায় চালুর সময় শূন্য-বিলম্ব ঘড়ি পুনর্গণনা।"
                    ),
                    LocalizedReleaseHighlight(
                        title = "সমন্বিত সেটিংস সংযুক্ত বোতাম গ্রুপ",
                        description = "2-দিনের যত্ন ও জল সতর্কতা (সতর্কতা চালু / সতর্কতা বন্ধ) এবং লাইভ টাইমার স্ট্যাটাস চিপ (লাইভ চিপ / চিপ নেই)-কে থিম মোড ও মোনেট রঙের মতো সংযুক্ত বোতাম গ্রুপে রূপান্তর করা হয়েছে।"
                    ),
                    LocalizedReleaseHighlight(
                        title = "সংক্ষিপ্ত বৃদ্ধির পর্যায় সুইচার ডায়ালগ",
                        description = "অপ্রয়োজনীয় অনুভূমিক ফাঁকা জায়গা দূর করে সংলগ্ন ফটোপিরিয়ড ঘণ্টা ব্যাজসহ (CircleShape) সংক্ষিপ্ত এক-লাইনের পিল সারিতে বৃদ্ধির পর্যায় পরিবর্তন ডায়ালগ পুনরায় ডিজাইন করা হয়েছে।"
                    ),
                    LocalizedReleaseHighlight(
                        title = "সুশৃঙ্খল চাষাবাদ যত্ন বিকল্প",
                        description = "এর্গোনমিক ও স্পর্শকাতর অনুভূতির জন্য কম প্যাডিং ও সম্পূর্ণ গোলাকার পিল আকার (24dp ও 26dp) সহ দ্রুত যত্ন অ্যাকশন টাইলগুলো পরিমার্জিত হয়েছে।"
                    ),
                    LocalizedReleaseHighlight(
                        title = "সম্পূর্ণ গোলাকার ডায়ালগ ও যত্ন কার্যক্রম খাতা",
                        description = "আজকের যত্ন এন্ট্রি, ছবি ভল্ট চেকপয়েন্ট ইনপুট (20dp), পর্যবেক্ষণ নোট বিন্যাস এবং সকল সংরক্ষণ ও বাতিল বোতাম সম্পূর্ণ গোলাকার CircleShape শৈলীতে উন্নীত হয়েছে।"
                    )
                ),
                architecturalSummary = "M3 Expressive আউটলাইন্ড সংযুক্ত গ্রুপ • LightCycleTickerService ব্যাকগ্রাউন্ড সিঙ্ক • গোলাকার ডায়ালগ ও পিল বোতাম • সংক্ষিপ্ত পর্যায় নির্বাচক • শূন্য-বিলম্ব সিস্টেম ঘড়ি পুনরারম্ভ"
            ),
            LocalizedReleaseStrings(
                version = "v1.5",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "M3 Expressive সংযুক্ত গ্রুপ, Android 16 তরঙ্গায়িত বিজ্ঞপ্তি ProgressStyle ও ব্যাকগ্রাউন্ড অ্যালার্ম রূপান্তর",
                date = "অক্টোবর 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Android 16 বিজ্ঞপ্তি তরঙ্গায়িত ProgressStyle",
                        description = "ফটোপিরিয়ড বিজ্ঞপ্তির জন্য পর্যায় খণ্ড ও ডায়নামিক ট্র্যাকার আইকনসহ আনুষ্ঠানিক Android 16 (API 36) Notification.ProgressStyle যুক্ত হয়েছে, সাথে পূর্ববর্তী Android সংস্করণে মানক অগ্রগতি ফলব্যাক।"
                    ),
                    LocalizedReleaseHighlight(
                        title = "Material 3 Expressive সংযুক্ত বোতাম গ্রুপ",
                        description = "থিম মোড (ডার্ক / লাইট / সিস্টেম) এবং মোনেট ডায়নামিক রঙ (মোনেট বনাম স্ট্যান্ডার্ড)-কে চাপ ও নির্বাচনে আকার-মরফিং পদার্থবিদ্যাযুক্ত অভিযোজিত সংযুক্ত বোতাম গ্রুপে উন্নীত করা হয়েছে।"
                    ),
                    LocalizedReleaseHighlight(
                        title = "ট্র্যাকার ও নিয়ন্ত্রণজুড়ে সম্পূর্ণ গোলাকার নান্দনিকতা",
                        description = "দ্রুত যত্ন কার্যক্রম, ফটোপিরিয়ড টাইমার নিয়ন্ত্রণ (শুরু, বিরতি, রিসেট, পুনরায় শুরু) এবং কার্যকলাপ ম্যাট্রিক্স ভিউ চিপ (16 সপ্তাহ, বার্ষিক, মাস ফোকাস) সম্পূর্ণ গোলাকার পিল আকারে পরিমার্জিত হয়েছে।"
                    ),
                    LocalizedReleaseHighlight(
                        title = "সূর্য ও চাঁদ আইকন + লাইভ টিকিং কাউন্টডাউনসহ স্ট্যাটাস চিপ",
                        description = "লাইভ আপডেট স্ট্যাটাস চিপে আলো চালুর জন্য Material Symbols লাইট মোড (সূর্য) ও আলো বন্ধের জন্য নাইটলাইট (চাঁদ) আইকন এবং লাইভ টিকিং কাউন্টডাউন টাইমার যোগ করা হয়েছে।"
                    ),
                    LocalizedReleaseHighlight(
                        title = "ব্যাকগ্রাউন্ড AlarmManager পর্যায় রূপান্তর ও সিঙ্ক",
                        description = "পর্যায় সীমানায় নির্ভুল অ্যালার্মসহ LightCycleAlarmReceiver চালু করা হয়েছে, যা তাৎক্ষণিক পর্যায় পরিবর্তন করে ঋণাত্মক টাইমার (-00:01) প্রতিরোধ করে এবং অ্যাপ বন্ধ থাকলে ব্যাটারি-সচেতন 1-মিনিট সিঙ্ক চালায়।"
                    ),
                    LocalizedReleaseHighlight(
                        title = "সুশৃঙ্খল এক-লাইনের সংক্ষিপ্ত সতর্কতা বিজ্ঞপ্তি",
                        description = "48ঘ জল সতর্কতা, ফটোপিরিয়ড রক্ষণাবেক্ষণ সতর্কতা এবং যত্ন অনুস্মারকগুলোকে পরিচ্ছন্ন এক-লাইনের বিজ্ঞপ্তিতে রূপান্তর করা হয়েছে যা জাতের নাম ও প্রয়োজনীয় যত্ন কার্যক্রম দেখায়।"
                    )
                ),
                architecturalSummary = "Android 16 Notification.ProgressStyle • M3 Expressive সংযুক্ত বোতাম গ্রুপ • সম্পূর্ণ গোলাকার ট্র্যাকার উপাদান • সূর্য/চাঁদ লাইভ চিপ কাউন্টডাউন • ব্যাকগ্রাউন্ড AlarmManager নির্ভুল রূপান্তর"
            ),
            LocalizedReleaseStrings(
                version = "v1.4",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "লাইভ আপডেট স্ট্যাটাস চিপ বিজ্ঞপ্তি, সম্পূর্ণ DB রপ্তানি, আলো রক্ষণাবেক্ষণ বিরতি ও বৃদ্ধির পর্যায় সুইচার",
                date = "অক্টোবর 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "লাইভ আপডেট বিজ্ঞপ্তি ও স্ট্যাটাস বার চিপ",
                        description = "Android স্ট্যাটাস বার ও লক স্ক্রিনে সংক্ষিপ্ত রিয়েল-টাইম ফটোপিরিয়ড স্ট্যাটাস চিপ প্রদর্শনকারী Android 16 প্রচারিত লাইভ আপডেট বিজ্ঞপ্তি। ফোন আনলক না করেই বাকি সময়, পরবর্তী পরিবর্তন ও পর্যায় অগ্রগতি দেখায়।"
                    ),
                    LocalizedReleaseHighlight(
                        title = "Room ডেটাবেস JSON ও CSV রপ্তানি",
                        description = "নিরাপদ স্থানীয় ব্যাকআপের জন্য Android Storage Access Framework গন্তব্য পিকার ব্যবহার করে গাছ, যত্ন লগ, ছবি ও সেটিংসসহ সকল স্থানীয় চাষাবাদ ডেটা JSON বা বহু-সারণি CSV ফাইলে রপ্তানি করুন।"
                    ),
                    LocalizedReleaseHighlight(
                        title = "আলো চক্র রক্ষণাবেক্ষণ স্বয়ংক্রিয় বিরতি ও পুনরারম্ভ",
                        description = "অন্ধকার পর্যায় শেষ হলে ফটোপিরিয়ড আলো স্বয়ংক্রিয়ভাবে থেমে যায় যাতে চাষিরা গাছের যত্ন ও রক্ষণাবেক্ষণ করতে পারেন। পরবর্তী দিনের আলো-পর্যায় শুরুর আগে 'আলো চক্র পুনরায় শুরু করুন' নিশ্চিতকরণ ডায়ালগ ও বিজ্ঞপ্তি রয়েছে।"
                    ),
                    LocalizedReleaseHighlight(
                        title = "দ্বি-দৈনিক 48ঘ জল ও আর্দ্রতা সতর্কতা",
                        description = "ব্যাকগ্রাউন্ড মনিটর প্রতিটি জাতের শেষ জল বা পুষ্টি দেওয়ার পর অতিবাহিত সময় ট্র্যাক করে এবং 48 ঘণ্টা পার হলে অনুস্মারক পাঠায়। তাৎক্ষণিক পরীক্ষামূলক সতর্কতাসহ সম্পূর্ণ টগলযোগ্য।"
                    ),
                    LocalizedReleaseHighlight(
                        title = "ট্র্যাকারে দিন-ভিত্তিক যত্নের সময়রেখা",
                        description = "ট্র্যাকার স্ক্রিন সময়রেখা ডিফল্টভাবে আজকের যত্ন কার্যক্রম দেখায়, যা দৈনন্দিন ব্যবস্থাপনাকে পরিচ্ছন্ন রাখে এবং কার্যকলাপ ম্যাট্রিক্সে সম্পূর্ণ ইতিহাস সংরক্ষণ করে।"
                    ),
                    LocalizedReleaseHighlight(
                        title = "বৃদ্ধির পর্যায় ডায়ালগ ও দ্রুত চিপ অপসারণ",
                        description = "অসাবধানতাবশত পর্যায় পরিবর্তন রোধ করতে গাছের কার্ড থেকে দ্রুত-নির্বাচন চিপ সরানো হয়েছে যাতে কেবল নিশ্চিতকরণযুক্ত পর্যায় ডায়ালগের মাধ্যমেই পর্যায় বদলানো যায়।"
                    ),
                    LocalizedReleaseHighlight(
                        title = "নতুন জাতের প্রোফাইলে হাইব্রিড সাবস্ট্রেট নির্বাচক",
                        description = "জাত নির্মাতায় স্ট্যান্ডার্ড মাধ্যম (জীবন্ত জৈব মাটি, কোকো কয়ার/পার্লাইট, হাইড্রোপনিক্স DWC) সমৃদ্ধ ExposedDropdownMenuBox এবং কাস্টম রেসিপির জন্য সম্পাদনাযোগ্য টেক্সট ক্ষেত্র উভয়ই রয়েছে।"
                    ),
                    LocalizedReleaseHighlight(
                        title = "অভিযোজিত Material 3 আলো চালুর সময় পিকার",
                        description = "সংখ্যাভিত্তিক ঘণ্টা ইনপুটকে 12-ঘণ্টার AM/PM বিন্যাস এবং প্রতিক্রিয়াশীল ডায়াল/ইনপুট লেআউটসহ অভিব্যক্তিপূর্ণ Material 3 TimePicker ডায়ালগে রূপান্তর করা হয়েছে।"
                    ),
                    LocalizedReleaseHighlight(
                        title = "ভল্টে ইন্টারঅ্যাক্টিভ অতিবাহিত দিনের অগ্রগতি বক্ররেখা",
                        description = "ভল্টে প্রসারণযোগ্য বিশ্লেষণ কার্ড যা প্রথম ছবির চেকপয়েন্ট থেকে মোট অতিবাহিত দিনের গ্রাফ দেখায় এবং ছবির থাম্বনেইল ও তারিখ ব্যাজসহ ইন্টারঅ্যাক্টিভ নোড পরিদর্শন প্রদান করে।"
                    )
                ),
                architecturalSummary = "Android 16 লাইভ আপডেট (POST_PROMOTED_NOTIFICATIONS ও স্ট্যাটাস চিপ) • SAF JSON/CSV রপ্তানিকারক • জীবনচক্র আলো বিরতি ইঞ্জিন • 48ঘ যত্ন সতর্কতা সময়সূচক"
            ),
            LocalizedReleaseStrings(
                version = "v1.3",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "ব্যক্তিগত ক্যামেরা স্যান্ডবক্স, 7-দিন মাইলস্টোন লক ও M3 Expressive সংস্কার",
                date = "অক্টোবর 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "ব্যক্তিগত ক্যামেরা স্যান্ডবক্স স্টোরেজ",
                        description = "সরাসরি সিস্টেম ক্যামেরা ধারণকৃত ছবি কঠোরভাবে ব্যক্তিগত অভ্যন্তরীণ অ্যাপ স্যান্ডবক্সে সংরক্ষণ করে, ফোনের পাবলিক গ্যালারি বা Google Photos-এ কখনও ছড়িয়ে পড়ে না।"
                    ),
                    LocalizedReleaseHighlight(
                        title = "স্বয়ংক্রিয় Room ছবি সংরক্ষণ",
                        description = "ক্যামেরায় তোলা বা Photo Picker দিয়ে আমদানি করা দৈনিক ছবি তারিখ, জাতের ID, বৃদ্ধির পর্যায়, দিনের সংখ্যা ও ক্যানোপি উচ্চতা অনুসারে স্বয়ংক্রিয়ভাবে Room ডেটাবেসে নিবন্ধিত হয়।"
                    ),
                    LocalizedReleaseHighlight(
                        title = "7-দিন মাইলস্টোন লকিং ও তুলনা",
                        description = "ভল্ট প্রথম 7 দিন দৈনিক অগ্রগতির ছবি দেখায়, তারপর 7-দিনের মাইলস্টোন তুলনা চেকপয়েন্টে (দিন 1, 7, 14, 21...) মনোযোগ সীমাবদ্ধ রাখতে মধ্যবর্তী দৈনিক ছবি লক করে।"
                    ),
                    LocalizedReleaseHighlight(
                        title = "M3 Expressive সেটিংস ও ভল্ট পুনর্নির্মাণ",
                        description = "চেহারা, স্থানীয় যত্ন সতর্কতা ও অফলাইন স্টোরেজকে টোনাল ব্যাজ, লাইভ স্যান্ডবক্সিং সূচক ও সুশৃঙ্খল সুইচসহ পুনরায় তৈরি করা হয়েছে। নাম পরিবর্তন করে মোনেট ডায়নামিক রঙ রাখা হয়েছে।"
                    ),
                    LocalizedReleaseHighlight(
                        title = "অ্যাপ আপডেটে গাছের ডেটা সংরক্ষণ",
                        description = "ব্যবহারকারীর জাত ও কাস্টম ফসল অ্যাপ আপডেটের সময় মানক স্টার্টার উদাহরণে রিসেট না হয়ে স্থানীয় Room সারণিতে সংরক্ষিত থাকে।"
                    ),
                    LocalizedReleaseHighlight(
                        title = "M3 Expressive স্পিড ডায়াল ক্যামেরা FAB",
                        description = "দুটি ভল্ট FAB-কে একটি সংক্ষিপ্ত ক্যামেরা FAB-এ একত্রিত করা হয়েছে যা ট্যাপ করলে আকার ও রঙ বদলে বন্ধ আইকনে রূপান্তরিত হয় এবং ছবি সংযুক্ত ও দৈনিক ছবি তোলার বিকল্প প্রসারিত করে।"
                    ),
                    LocalizedReleaseHighlight(
                        title = "গোপনীয়তা হাইলাইট অ্যাকর্ডিয়ন ও প্রকাশ মোডাল",
                        description = "সেটিংসে গোপনীয়তা ও দর্শনের জন্য ইনলাইন প্রসারণযোগ্য হাইলাইট অ্যাকর্ডিয়ন, সাথে সম্পূর্ণ সোলো ভাইবকোডার শর্তাবলী ও অফলাইন ডেটা সার্বভৌমত্ব প্রকাশ ডায়ালগ।"
                    )
                ),
                architecturalSummary = "হার্ডওয়্যার-স্যান্ডবক্সড ব্যক্তিগত ছবি স্টোরেজ • 7-দিন মাইলস্টোন লক ইঞ্জিন • 100% অফলাইন SQLite Room সংরক্ষণ • M3 Expressive ডিজাইন"
            ),
            LocalizedReleaseStrings(
                version = "v1.2",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "আনুষ্ঠানিক ক্যানাবিস আইকন, মসৃণ বাউন্সি নেভিগেশন ও ফর্ম পরিমার্জন",
                date = "অক্টোবর 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "আনুষ্ঠানিক Google Fonts ক্যানাবিস আইকন",
                        description = "Android 13+ মিনিমাল ও থিমড আইকনের জন্য যাচাইকৃত নেটিভ Material Symbols Outlined ভেক্টর ক্যানাবিস আইকন।"
                    ),
                    LocalizedReleaseHighlight(
                        title = "মসৃণ বাউন্সি বটম মেনু বার",
                        description = "সূক্ষ্ম স্কেল পালস ও মসৃণ সূচক স্লাইডসহ স্প্রিং বাউন্স পদার্থবিদ্যা; 4টি এর্গোনমিক ট্যাবে সুবিন্যস্ত।"
                    ),
                    LocalizedReleaseHighlight(
                        title = "উন্নত ফ্লোটিং অ্যাকশন বোতাম",
                        description = "গাছপালা পর্দায় গাছ যোগ করুন FAB এবং ভল্টে ছবি সংযুক্ত করুন FAB সংঘর্ষ ছাড়াই বটম নেভিগেশন বারের 96.dp উপরে ভাসে।"
                    ),
                    LocalizedReleaseHighlight(
                        title = "নতুন জাতের প্রোফাইল ফর্ম পরিমার্জন",
                        description = "টেক্সট চাপা পড়া রোধে 2x2 বৃদ্ধির পর্যায় গ্রিড, আলো চালু ঘণ্টার জন্য স্পর্শকাতর A.M./P.M. টগল, সহজ নোট ও কৌশল লেবেল এবং সম্পূর্ণ গোলাকার বোতাম।"
                    ),
                    LocalizedReleaseHighlight(
                        title = "সেটিংসে সমন্বিত চেঞ্জলগ",
                        description = "প্রসারণযোগ্য অ্যাকর্ডিয়ন প্রিভিউ ও সম্পূর্ণ ঐতিহাসিক ভিউয়ার পপআপসহ চেঞ্জলগ ও রিলিজ নোট সেটিংসের ভেতরে স্থানান্তরিত হয়েছে।"
                    ),
                    LocalizedReleaseHighlight(
                        title = "বিজ্ঞপ্তি ইঞ্জিন ও থিম সংরক্ষণ",
                        description = "নিবেদিত ভেক্টর বিজ্ঞপ্তি আইকন, উচ্চ অগ্রাধিকার চ্যানেল এবং মোনেট ডায়নামিক রঙ ও ডার্ক/লাইট থিমের জন্য স্থায়ী SharedPreferences।"
                    )
                ),
                architecturalSummary = "100% অফলাইন SQLite Room ডেটাবেস • Material 3 Expressive ডিজাইন • শূন্য বাহ্যিক নির্ভরতা"
            ),
            LocalizedReleaseStrings(
                version = "v1.0",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "প্রোডাকশন লঞ্চ ও অভিব্যক্তিপূর্ণ UI",
                date = "অক্টোবর 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "ইন্টারঅ্যাক্টিভ ছবি অগ্রগতি ভল্ট",
                        description = "বাধ্যতামূলক ক্যাপচার সুরক্ষাসহ ক্যানোপি ছবি তুলুন বা সংযুক্ত করুন এবং 7-দিনের আগে/পরের বৃদ্ধি পর্যালোচনা আনলক করুন।"
                    ),
                    LocalizedReleaseHighlight(
                        title = "সিস্টেম-ঘড়ি আলো চক্র HUD",
                        description = "সহজ শুরু, বিরতি ও রিসেট নিয়ন্ত্রণসহ 18/6, 12/12 এবং 20/4 ফটোপিরিয়ডের জন্য রিয়েল-টাইম কাউন্টডাউন গেজ।"
                    ),
                    LocalizedReleaseHighlight(
                        title = "GitHub যত্ন হিটম্যাপ ম্যাট্রিক্স",
                        description = "দৈনিক জল, স্প্রে ও পুষ্টি কমিট ধারণকারী দৃশ্যমান 16-সপ্তাহ, মাসিক ও বার্ষিক কার্যকলাপ গ্রিড।"
                    ),
                    LocalizedReleaseHighlight(
                        title = "অফলাইন টেক্সট রিপোর্ট রপ্তানিকারক",
                        description = "কোনো ক্লাউড অ্যাকাউন্ট বা ট্র্যাকার ছাড়াই পরিচ্ছন্ন প্লেইন-টেক্সট চাষাবাদ লগ (.txt) তৈরি ও শেয়ার করুন।"
                    )
                ),
                architecturalSummary = "100% অন-ডিভাইস Room ডেটাবেস • শূন্য ক্লাউড নির্ভরতা • Material 3 Expressive ডিজাইন"
            ),
            LocalizedReleaseStrings(
                version = "v0.9",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "ফটোপিরিয়ড ইঞ্জিন ও স্মার্ট সতর্কতা",
                date = "অক্টোবর 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "ক্যানাবিস চক্র প্রিসেট",
                        description = "চারা, অঙ্গজ (18/6), ফুল ধারণ (12/12) ও অটোফ্লাওয়ার (20/4)-এর জন্য পূর্ব-কনফিগার করা রুটিন।"
                    ),
                    LocalizedReleaseHighlight(
                        title = "নির্ভুল স্থানীয় অ্যালার্ম",
                        description = "ইন্টারনেট সংযোগ ছাড়াই জল দেওয়ার সময়সূচী ও ফটোপিরিয়ড পরিবর্তনের জন্য অন-ডিভাইস বিজ্ঞপ্তি।"
                    )
                ),
                architecturalSummary = "নির্ভরযোগ্য ব্যাকগ্রাউন্ড ট্র্যাকিংয়ের জন্য Android সিস্টেম ঘড়ির সাথে সিঙ্ক্রোনাইজড।"
            ),
            LocalizedReleaseStrings(
                version = "v0.8",
                badgeKind = ReleaseBadgeKind.FOUNDATION,
                releaseTitle = "কোর ভিত্তি ও মোনেট থিম",
                date = "অক্টোবর 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "ফ্লোটিং বটম মেনু স্ক্যাফোল্ড",
                        description = "এক-হাতে ব্যবহারের জন্য পর্দাকে ঝামেলামুক্ত ও এর্গোনমিক রাখা উন্নত ফ্লোটিং নেভিগেশন বার।"
                    ),
                    LocalizedReleaseHighlight(
                        title = "ডায়নামিক রঙ ও ডার্ক মোড",
                        description = "ডার্ক মোড, লাইট মোড ও Android 12+ ওয়ালপেপার ডায়নামিক রঙ নিষ্কাশনের জন্য সম্পূর্ণ সমর্থন।"
                    )
                ),
                architecturalSummary = "কঠোরভাবে শূন্য গ্রেডিয়েন্ট • উচ্চ কনট্রাস্ট সমতল পৃষ্ঠ • পরিচ্ছন্ন Material 3 টাইপোগ্রাফি।"
            )
        )
    )
}
