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
 * Hindi release history bundle lazily loaded when opening the changelog screen.
 *
 * Yes, even the historical release notes are translated across 28 languages because
 * half-measures stopped being an option three milestones ago.
 */
val HindiChangelog: ChangelogStrings by lazy {
    ChangelogStrings(
        screenTitle = "रिलीज़ नोट्स",
        screenSubtitle = "PlantHub में नया और बेहतर क्या है",
        dialogTitle = "रिलीज़ लॉग",
        dialogSubtitle = "संस्करण इतिहास और आर्किटेक्चर अपग्रेड",
        closeButton = "रिलीज़ लॉग बंद करें",
        architectureHeader = "आर्किटेक्चर",
        statusCurrent = "वर्तमान",
        statusStable = "स्थिर",
        statusFoundation = "आधारशिला",
        releases = listOf(
            LocalizedReleaseStrings(
                version = "v2.0.1",
                badgeKind = ReleaseBadgeKind.CURRENT,
                releaseTitle = "स्वचालित टैबलेट और फोल्डेबल एडैप्टिव मोड, हिंज-सुरक्षित पैन और मल्टी-कॉलम पॉलिश",
                date = "दिसंबर 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "बिना टॉगल वाला एडैप्टिव ब्रेकपॉइंट और पोस्चर इंजन",
                        description = "साझा कंटेनर-सचेत AdaptiveWindowSpec इंजन को Jetpack WindowManager WindowInfoTracker के साथ जोड़ा गया है ताकि Compact, Medium (>= 600dp), Expanded (>= 840dp), Book और Tabletop लेआउट बिना किसी मैनुअल सेटिंग के स्वतः सक्रिय हों।"
                    ),
                    LocalizedReleaseHighlight(
                        title = "साथ-साथ पौधों का बेड़ा और लाइव लाइट ट्रैकर",
                        description = "Expanded टैबलेट और Book फोल्डेबल पर पौधों के बेड़े को लाइव लाइट ट्रैकर के साथ जोड़ा गया, डुअल-पैन मोड में दोहराए गए चयन चिप्स छिपाए गए, 2-कॉलम Medium पंक्तियां जोड़ी गईं और Tabletop मोड़ पर ट्रैकर को साफ विभाजित किया गया।"
                    ),
                    LocalizedReleaseHighlight(
                        title = "मल्टी-कॉलम फोटो वॉल्ट, सेटिंग्स और भाषा ग्रिड",
                        description = "फोटो वॉल्ट को साथ-साथ Expanded विश्लेषण वाले उत्तरदायी 2- और 3-कॉलम ग्रिड में अपग्रेड किया गया, सेटिंग्स को दो संतुलित कॉलम में व्यवस्थित किया गया और भाषा चयनकर्ता ग्रिड व Lightbox सीमाएं बढ़ाई गईं।"
                    ),
                    LocalizedReleaseHighlight(
                        title = "हिंज-सुरक्षित नेविगेशन, RTL फ़्लिप और पिल रीफ़्लो",
                        description = "ऊर्ध्वाधर मोड़ों पर टैब विभाजन के साथ फ़्लोटिंग बॉटम बार को चौड़ा किया गया, RTL में भौतिक Book Start/End पैन स्वतः पलटे गए, संकीर्ण पिल समूहों के लिए FlowRow फ़ॉलबैक जोड़ा गया और ऑनबोर्डिंग व बायोमेट्रिक लॉक को क्रीज़ से दूर रखा गया।"
                    ),
                    LocalizedReleaseHighlight(
                        title = "एडैप्टिव बग फ़िक्स और सत्यापन सूट",
                        description = "AdaptiveWindowSpec पोस्चर गुण असंगति, सेटिंग्स ब्लॉक लैम्ब्डा स्कोपिंग और Book हिंज टैब रिक्ति को ठीक किया गया, जो AdaptiveLayoutSpecTest में नए Robolectric और यूनिट परीक्षणों द्वारा सत्यापित है।"
                    )
                ),
                architecturalSummary = "KMP AdaptiveWindowSpec • WindowInfoTracker Book व Tabletop • साथ-साथ बेड़ा + ट्रैकर • मल्टी-कॉलम वॉल्ट व सेटिंग्स • RTL हिंज फ़्लिप • संस्करण 2.0.1"
            ),
            LocalizedReleaseStrings(
                version = "v2.0.0",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "28-भाषा स्थानीयकरण, पूर्ण RTL, बायोमेट्रिक वॉल्ट लॉक और स्वच्छ पिल UI",
                date = "दिसंबर 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "28 भाषाओं में पूर्ण स्थानीयकरण",
                        description = "सभी स्क्रीन, सूचनाएं, लाइव चिप, टूर, गोपनीयता और चेंजलॉग 28 भाषाओं में डिवाइस लोकेल पहचान, स्थानीय क्रम और 0–9 दिनांक/अंक स्वरूप के साथ उपलब्ध।"
                    ),
                    LocalizedReleaseHighlight(
                        title = "संपूर्ण RTL समर्थन और लिपि सुरक्षा",
                        description = "अरबी व फ़ारसी के लिए लाइव RTL लेआउट व सिस्टम सिंक, मिरर किए गए गेज व वॉल्ट चार्ट, Bidi टेक्स्ट अलगाव और सार्वभौमिक प्ले आइकन।"
                    ),
                    LocalizedReleaseHighlight(
                        title = "बायोमेट्रिक ऐप और फोटो वॉल्ट सुरक्षा",
                        description = "फ़िंगरप्रिंट, फ़ेस अनलॉक या डिवाइस पिन से फोटो वॉल्ट और पूरे ऐप की सुरक्षा, बैकग्राउंड ऑटो-लॉक और FLAG_SECURE स्क्रीन सुरक्षा।"
                    ),
                    LocalizedReleaseHighlight(
                        title = "बाहरी बॉर्डर रहित बाउंसी पिल सेटिंग्स",
                        description = "थीम, मोनेट, अलर्ट और लाइव चिप विकल्पों को स्प्रिंग बाउंस और रंग बदलाव वाली पूर्ण पिल शैली में बदला गया तथा बाहरी घेरा हटाया गया।"
                    ),
                    LocalizedReleaseHighlight(
                        title = "स्थिर बिल्ड सफ़ाई और स्वतः अनुमति",
                        description = "बीटा टेस्ट अलर्ट और शुरुआती नमूना पौधे हटाए गए ताकि नया इंस्टॉल खाली शुरू हो, और अलर्ट चालू करने पर सूचना अनुमति अपने आप मांगी जाए।"
                    ),
                    LocalizedReleaseHighlight(
                        title = "बग फ़िक्स, दस्तावेज़ीकरण और गुप्त विवरण",
                        description = "डेटाबेस बंद होने की रेस और RTL चार्ट टैप त्रुटियां सुधारी गईं, कोड टिप्पणियां जोड़ी गईं और जिज्ञासुओं के लिए चुपचाप कुछ रहस्य छिपाए गए।"
                    )
                ),
                architecturalSummary = "28-भाषा KMP i18n • वास्तविक RTL व Bidi • BiometricPrompt व FLAG_SECURE • बॉर्डर-मुक्त M3 पिल्स • स्वच्छ शुरुआत • संस्करण 2.0.0"
            ),
            LocalizedReleaseStrings(
                version = "v1.9.0",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "आपातकालीन पौधा संपादन, फुल-स्टैक इंजन प्रदर्शन और स्थिरता सुधार",
                date = "नवंबर 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "ट्रैकर में आपातकालीन पौधा संपादन",
                        description = "ट्रैकर शेयर बटन को एक कॉम्पैक्ट Material 3 Expressive दो-चरणीय पुष्टि प्रवाह से बदला गया है ताकि आप मौजूदा देखभाल लॉग या फ़ोटो मिटाए बिना पुनरारंभ के दौरान पौधा पहचानकर्ता, स्ट्रेन और दिन गणक बदल सकें।"
                    ),
                    LocalizedReleaseHighlight(
                        title = "SQLite WAL और बैच पुनर्स्थापना",
                        description = "Room के लिए SQLite Write-Ahead Logging और मेमोरी टेम्प स्टोर सक्षम किया गया, JSON/CSV/ZIP पुनर्स्थापना को परमाणु लेनदेन में बैच किया गया, और स्वचालित बैकअप को .tmp-स्टेज्ड फ़ाइलों में स्थानांतरित किया गया।"
                    ),
                    LocalizedReleaseHighlight(
                        title = "जीरो-वेस्ट फोटोपीरियड टिकर और पृथक UI",
                        description = "1-सेकंड टाइमर टिकर को मांग-आधारित बनाया गया ताकि निष्क्रिय बगीचे शून्य कोरूटीन जगाएं, मेमोरी में फोटोपीरियड स्थिति की स्पष्ट गणना हो, बैकग्राउंड सेवा सिंक ठीक हुआ और LivePhotoperiodSection पुनर्संयोजन अलग किया गया।"
                    ),
                    LocalizedReleaseHighlight(
                        title = "ऑफ़-मेन-थ्रेड I/O और डाउनसैंपल फ़ोटो वॉल्ट",
                        description = "फ़ोटो आयात, फ़ाइल उपलब्धता जांच, डिबाउंस्ड बैकअप और निर्यात/आयात स्ट्रीम को बैकग्राउंड डिस्पैचर पर ले जाया गया तथा फ़ोटो वॉल्ट और विश्लेषण थंबनेल डिकोडिंग आकार सीमित किए गए।"
                    ),
                    LocalizedReleaseHighlight(
                        title = "कैश्ड फ़ॉर्मेटर, सीमित हीटमैप और चार्ट बफ़र",
                        description = "ThreadLocal तिथि/कैलेंडर फ़ॉर्मेटर (iOS पर कैश्ड NSDateFormatter), कुंजीबद्ध सेल के साथ विंडो-सीमित हीटमैप गणना, तथा गेज और चार्ट में पुन: उपयोग किए गए Canvas Path/PathEffect बफ़र जोड़े गए।"
                    ),
                    LocalizedReleaseHighlight(
                        title = "क्रैश सुधार और शांत आंतरिक पॉलिश",
                        description = "Settings FlowRow NoSuchMethodError क्रैश ठीक किया गया, लेआउट पॉलिश सुधारा गया, और जिज्ञासु आंखों के लिए हुड के नीचे एक अनकहा OS-सचेत छोटा दृश्य रहस्य चुपचाप छिपाया गया।"
                    )
                ),
                architecturalSummary = "आपातकालीन ट्रैकर संपादन • SQLite WAL और बैच Room TX • मांग-आधारित टिकर • डाउनसैंपल Coil डिकोड • कैश्ड फ़ॉर्मेटर और Canvas बफ़र • ऐप संस्करण 1.9.0"
            ),
            LocalizedReleaseStrings(
                version = "v1.8.0",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "तकनीकी लॉजिक आर्किटेक्चर, सुरक्षा ऑडिट प्रमाणन, ओपन-सोर्स लाइसेंसिंग और इंजन सुधार",
                date = "अक्टूबर 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Kotlin Multiplatform (KMP) और Compose Multiplatform कोर",
                        description = "Room SQLite डेटाबेस (BundledSQLiteDriver सहित), डोमेन मॉडल, फोटोपीरियड इंजन, हीटमैप कैलकुलेटर, थीम टोकन और साझा CMP UI घटकों को Android, Desktop JVM और iOS के लिए :shared में माइग्रेट किया गया।"
                    ),
                    LocalizedReleaseHighlight(
                        title = "पुनर्निर्मित फ़ीचर टूर और टकराव-मुक्त संरेखण",
                        description = "मित्रवत बुलेट कार्ड और स्पष्ट सरल गाइड / तकनीकी विवरण अनुभागों के साथ फ़ीचर टूर फिर से लिखा गया, स्पष्ट टैप संकेत हटाए गए और सेटिंग्स तथा वॉल्ट हेडर में लचीली चौड़ाई सीमाएं जोड़ी गईं।"
                    ),
                    LocalizedReleaseHighlight(
                        title = "व्यापक तकनीकी लॉजिक और इनलाइन आर्किटेक्चर टिप्पणियां",
                        description = "सभी Room DAO, AppDatabase, LightCycleEngine और PlantViewModel में 24घं वृत्ताकार मॉड्यूलो टाइमर, एपोक विचलन क्षतिपूर्ति, कैस्केड फॉरेन कीज़ और O(1) ड्राई-बैक इंडेक्स क्वेरी समझाते विस्तृत KDoc और गणितीय नोट्स जोड़े गए।"
                    ),
                    LocalizedReleaseHighlight(
                        title = "100% ऑफ़लाइन एयर-गैप्ड सुरक्षा सत्यापन और MIT लाइसेंस",
                        description = "शून्य नेटवर्क अनुमतियां, शून्य बाहरी टेलीमेट्री या गोपनीय रिसाव, सख्त स्थानीय SQLite/फ़ोटो सैंडबॉक्सिंग और आधिकारिक MIT ओपन-सोर्स लाइसेंसिंग की पुष्टि करते हुए कठोर सुरक्षा व मैनिफ़ेस्ट ऑडिट पूरा किया गया।"
                    ),
                    LocalizedReleaseHighlight(
                        title = "हाई-कंट्रास्ट डार्क मोड और मॉनेट डायनामिक कंट्रास्ट गारंटी",
                        description = "फ़ोटो वॉल्ट माइलस्टोन लॉक बैनर और किस्म वृद्धि चरणों में गहरे टेक्स्ट (#261900 / #00210B) के साथ ठोस उज्ज्वल कंटेनर, तथा अचयनित नेविगेशन टैब के लिए 100% चमक सुनिश्चित की गई।"
                    )
                ),
                architecturalSummary = "Kotlin Multiplatform (:shared Android/Desktop/iOS) • Room KMP और BundledSQLiteDriver • पुनर्निर्मित बुलेट फ़ीचर टूर • इनलाइन तकनीकी लॉजिक दस्तावेज़ीकरण • मॉनेट AAA कंट्रास्ट टोकन • ऐप संस्करण 1.8.0"
            ),
            LocalizedReleaseStrings(
                version = "v1.7",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "इंटरैक्टिव ऑनबोर्डिंग टूर, संकुचन योग्य निर्यात/आयात हब, किस्म एर्गोनॉमिक्स और हाई-कंट्रास्ट सिस्टम",
                date = "अक्टूबर 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "पूर्ण-निष्ठा फ़ोटो वॉल्ट और डेटाबेस ZIP बैकअप बंडल",
                        description = "पोर्टेबल .zip आर्काइव में असंपीड़ित, पूर्ण-रिज़ॉल्यूशन माइलस्टोन फ़ोटो के साथ पूरे खेती डेटाबेस को निर्यात और पुनर्स्थापित करें, जिससे डिवाइस माइग्रेशन में प्रामाणिक दृश्य गुणवत्ता बनी रहे।"
                    ),
                    LocalizedReleaseHighlight(
                        title = "सार्वभौमिक CSV स्वतः-पहचान और लचीला अंतर्ग्रहण",
                        description = "अनुभाग टैग के बिना स्टैंडअलोन CSV तालिकाओं को स्वतः पहचानता है, camelCase, snake_case और पठनीय हेडर को सामान्य करता है, तथा प्राथमिक किस्म लिंकिंग से शून्य डेटा हानि सुनिश्चित करता है।"
                    ),
                    LocalizedReleaseHighlight(
                        title = "इंटरैक्टिव प्रथम-लॉन्च ऑनबोर्डिंग कैरोसेल",
                        description = "फोटोपीरियड लाइटिंग, M3 देखभाल लेजर, फ़ोटो वॉल्ट और बैकअप पोर्टेबिलिटी को सरल व तकनीकी भाषा में समझाने वाला बहु-चरणीय टूर। सेटिंग्स से कभी भी पुनः चलाएं।"
                    ),
                    LocalizedReleaseHighlight(
                        title = "त्वरित लॉन्च के साथ साफ़ बगीचा ज़ीरो-स्टेट",
                        description = "ताज़ा लॉन्च पर स्वचालित स्टार्टर पौधे डालना हटाया गया, जिससे केंद्रित 'पहला पौधा जोड़ें' क्रिया वाला स्वच्छ, व्यवस्थित बगीचा मिलता है।"
                    ),
                    LocalizedReleaseHighlight(
                        title = "सेटिंग्स में संकुचन योग्य निर्यात/आयात हब",
                        description = "मैन्युअल फ़ाइल निर्यात, पूर्ण ZIP बैकअप और पुनर्स्थापना कार्यों को एक एनिमेटेड संकुचन योग्य 'निर्यात/आयात' कार्ड में एकीकृत किया गया।"
                    ),
                    LocalizedReleaseHighlight(
                        title = "नई किस्म प्रोफ़ाइल UI सुधार",
                        description = "वर्णानुक्रमित वानस्पतिक आइकन, खंडित अंतराल और भरी वस्तुओं वाली M3 Expressive सबस्ट्रेट पॉपअप सूची, कॉम्पैक्ट वृद्धि चरण पिल और लाल पिल-आकार का रद्द बटन।"
                    ),
                    LocalizedReleaseHighlight(
                        title = "हाई-कंट्रास्ट डार्क मोड और मॉनेट पठनीयता सुधार",
                        description = "फ़्लोटिंग बॉटम मेनू बार, फ़ोटो वॉल्ट कार्ड और वृद्धि चरण बदलें संवाद में टेक्स्ट कंट्रास्ट बढ़ाया गया, जिससे डार्क और डायनामिक मॉनेट थीम में पढ़ने की समस्याएं समाप्त हुईं।"
                    )
                ),
                architecturalSummary = "स्टैंडअलोन ZIP फ़ोटो बंडलिंग • मल्टी-टेबल CSV स्वतः-पहचान • इंटरैक्टिव फ़ीचर कैरोसेल • स्वच्छ ज़ीरो-स्टेट बगीचा • संकुचन योग्य निर्यात/आयात हब • M3 खंडित सबस्ट्रेट सूची • लाल पिल रद्द बटन • हाई-कंट्रास्ट डार्क/मॉनेट थीमिंग"
            ),
            LocalizedReleaseStrings(
                version = "v1.6.1",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "पूर्ण JSON और मल्टी-टेबल CSV खेती लेजर आयात इंजन",
                date = "अक्टूबर 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "सेटिंग्स में युग्मित मैन्युअल आयात क्रिया पंक्ति",
                        description = "निर्यात नियंत्रणों के ठीक नीचे 'JSON आयात करें' (tertiaryContainer) और 'CSV आयात करें' (outlined) के लिए पूर्ण गोल पिल बटन के साथ एर्गोनॉमिक 'मैन्युअल आयात / पुनर्स्थापना' पंक्ति जोड़ी गई।"
                    ),
                    LocalizedReleaseHighlight(
                        title = "सार्वभौमिक मल्टी-टेबल CSV स्वतः-पहचान",
                        description = "अनुभाग-सचेत CSV पार्सिंग लागू की गई जो एकल-तालिका किस्म CSV का समर्थन करते हुए # TABLE: PLANTS, CARE_LOGS, PHOTOS और REMINDER_SETTINGS को स्वतः पहचानकर निकालती है।"
                    ),
                    LocalizedReleaseHighlight(
                        title = "मल्टी-स्कीमा कुंजी और रैप्ड ऑब्जेक्ट अंतर्ग्रहण",
                        description = "careLogs/logs, photos/photoEntries और reminderSettings/reminders दोनों प्रारूपों के साथ-साथ रैप्ड रूट डेटा संरचनाओं का पारदर्शी रूप से समाधान करता है।"
                    ),
                    LocalizedReleaseHighlight(
                        title = "फॉरेन कीज़ के लिए स्वचालित प्राथमिक किस्म लिंकिंग",
                        description = "असंबद्ध पुराने पौधे ID को पहली पुनर्स्थापित किस्म से स्वतः जोड़कर 100% देखभाल लॉग और माइलस्टोन प्रविष्टियां सुरक्षित रखता है, जिससे SQLite फॉरेन-की त्रुटियां रुकती हैं।"
                    ),
                    LocalizedReleaseHighlight(
                        title = "लचीले वानस्पतिक फ़ोटो प्लेसहोल्डर",
                        description = "गुम स्थानीय छवि फ़ाइलों वाली माइलस्टोन प्रविष्टियां अब दिन संख्या, वृद्धि चरण बैज, कैनोपी ऊंचाई और अवलोकन लॉग सहेजते हुए सुंदर वानस्पतिक चेकपॉइंट कार्ड दिखाती हैं।"
                    ),
                    LocalizedReleaseHighlight(
                        title = "पूर्व-आयात सुरक्षा पूर्वावलोकन और पुष्टि मोडल",
                        description = "रिकॉर्ड बदलने से पहले किस्मों, देखभाल लॉग, फ़ोटो और रिमाइंडर शेड्यूल की सटीक गिनती दिखाकर आकस्मिक डेटा हानि रोकता है।"
                    ),
                    LocalizedReleaseHighlight(
                        title = "तत्काल कालानुक्रमिक टाइमलाइन विस्तार",
                        description = "आयात पर देखभाल लेजर को स्वतः पूर्ण इतिहास मोड में टॉगल करता है ताकि सभी पुनर्स्थापित सिंचाई, छिड़काव, पोषण और LST घटनाएं तुरंत दिखें।"
                    )
                ),
                architecturalSummary = "पूर्ण JSON और मल्टी-टेबल CSV आयात • SAF दस्तावेज़ पिकर • मल्टी-स्कीमा कुंजी अंतर्ग्रहण • स्वचालित किस्म ID रीमैपिंग • वानस्पतिक फ़ोटो चेकपॉइंट प्लेसहोल्डर • स्वच्छ डेटाबेस प्रतिस्थापन"
            ),
            LocalizedReleaseStrings(
                version = "v1.6",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "M3 Expressive आउटलाइन्ड कनेक्टेड समूह, बैकग्राउंड टिकर सेवा और गोल वानस्पतिक सौंदर्यशास्त्र",
                date = "अक्टूबर 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Material 3 Expressive आउटलाइन्ड कनेक्टेड बटन समूह",
                        description = "आधिकारिक M3 Expressive दिशानिर्देशों के अनुरूप आउटलाइन्ड कंटेनर, आंतरिक खंड विभाजक, स्वतंत्र प्रेस आकार संपीड़न और गोल-से-चौकोर एनिमेटेड चयन मॉर्फिंग के साथ कनेक्टेड बटन समूह पुनर्निर्मित किए गए।"
                    ),
                    LocalizedReleaseHighlight(
                        title = "निरंतर लाइव स्टेटस चिप बैकग्राउंड सेवा",
                        description = "ऐप बंद करने पर फ्रीज़ हुए बिना स्टेटस बार और लॉक स्क्रीन में Android 16 लाइव स्टेटस काउंटडाउन अपडेट करने हेतु LightCycleTickerService जोड़ा गया, जिसमें रिज़्यूम पर शून्य-विलंब घड़ी पुनर्गणना शामिल है।"
                    ),
                    LocalizedReleaseHighlight(
                        title = "एकीकृत सेटिंग्स कनेक्टेड बटन समूह",
                        description = "2-दिवसीय देखभाल व सिंचाई अलर्ट (अलर्ट चालू / कोई अलर्ट नहीं) और लाइव टाइमर स्टेटस चिप (लाइव चिप / कोई चिप नहीं) को थीम मोड और मॉनेट रंगों जैसे कनेक्टेड बटन समूहों में बदला गया।"
                    ),
                    LocalizedReleaseHighlight(
                        title = "संक्षिप्त वृद्धि चरण स्विचर संवाद",
                        description = "अनावश्यक क्षैतिज खाली स्थान हटाते हुए सन्निकट फोटोपीरियड घंटे बैज (CircleShape) वाली कॉम्पैक्ट एक-पंक्ति पिल रो के साथ वृद्धि चरण बदलें संवाद को नया रूप दिया गया।"
                    ),
                    LocalizedReleaseHighlight(
                        title = "सुव्यवस्थित खेती देखभाल विकल्प",
                        description = "एर्गोनॉमिक स्पर्शनीय अनुभव के लिए कम पैडिंग और पूर्ण गोल पिल आकृति (24dp और 26dp) के साथ त्वरित देखभाल क्रिया टाइल परिष्कृत की गईं।"
                    ),
                    LocalizedReleaseHighlight(
                        title = "पूर्ण गोल संवाद और देखभाल क्रिया लेजर",
                        description = "आज की देखभाल प्रविष्टियां, फ़ोटो वॉल्ट चेकपॉइंट इनपुट (20dp), अवलोकन नोट्स संरेखण और सभी कमिट व रद्द बटन पूर्ण गोल CircleShape शैली में अपग्रेड किए गए।"
                    )
                ),
                architecturalSummary = "M3 Expressive आउटलाइन्ड कनेक्टेड समूह • LightCycleTickerService बैकग्राउंड सिंक • गोल संवाद और पिल बटन • संक्षिप्त चरण चयनकर्ता • शून्य-विलंब सिस्टम घड़ी रिज़्यूम"
            ),
            LocalizedReleaseStrings(
                version = "v1.5",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "M3 Expressive कनेक्टेड समूह, Android 16 वेवी नोटिफिकेशन ProgressStyle और बैकग्राउंड अलार्म संक्रमण",
                date = "अक्टूबर 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Android 16 नोटिफिकेशन वेवी ProgressStyle",
                        description = "फोटोपीरियड सूचनाओं के लिए चरण खंडों और डायनामिक ट्रैकर आइकन के साथ आधिकारिक Android 16 (API 36) Notification.ProgressStyle एकीकृत किया गया, पुराने Android संस्करणों पर मानक प्रगति फॉलबैक सहित।"
                    ),
                    LocalizedReleaseHighlight(
                        title = "Material 3 Expressive कनेक्टेड बटन समूह",
                        description = "थीम मोड (डार्क / लाइट / सिस्टम) और मॉनेट डायनामिक रंग (मॉनेट बनाम मानक) को दबाने व चुनने पर आकार-मॉर्फिंग भौतिकी वाले अनुकूली कनेक्टेड बटन समूहों में अपग्रेड किया गया।"
                    ),
                    LocalizedReleaseHighlight(
                        title = "ट्रैकर और नियंत्रणों में पूर्ण गोल सौंदर्यशास्त्र",
                        description = "त्वरित देखभाल क्रियाएं, फोटोपीरियड टाइमर नियंत्रण (शुरू करें, रोकें, रीसेट, फिर शुरू करें) और गतिविधि मैट्रिक्स दृश्य चिप्स (16 सप्ताह, वार्षिक, मासिक फ़ोकस) पूर्ण गोल पिल आकार में परिष्कृत किए गए।"
                    ),
                    LocalizedReleaseHighlight(
                        title = "सूर्य और चंद्रमा आइकन + लाइव टिकिंग काउंटडाउन वाला स्टेटस चिप",
                        description = "लाइव अपडेट स्टेटस चिप को लाइट चालू के लिए Material Symbols लाइट मोड (सूर्य) और लाइट बंद के लिए नाइटलाइट (चंद्रमा) आइकन तथा लाइव टिकिंग काउंटडाउन टाइमर के साथ अपग्रेड किया गया।"
                    ),
                    LocalizedReleaseHighlight(
                        title = "बैकग्राउंड AlarmManager चरण संक्रमण और सिंक",
                        description = "चरण सीमा पर सटीक अलार्म के साथ LightCycleAlarmReceiver पेश किया गया, जो तुरंत चरण बदलकर ऋणात्मक टाइमर (-00:01) रोकता है और ऐप बंद होने पर बैटरी-सचेत 1-मिनट सिंक करता है।"
                    ),
                    LocalizedReleaseHighlight(
                        title = "सुव्यवस्थित एक-पंक्ति कॉम्पैक्ट अलर्ट सूचनाएं",
                        description = "48घं सिंचाई अलर्ट, फोटोपीरियड रखरखाव अलर्ट और देखभाल अनुस्मारकों को साफ़ एक-पंक्ति सूचनाओं में नया रूप दिया गया जो किस्म का नाम और आवश्यक क्रियाएं दिखाती हैं।"
                    )
                ),
                architecturalSummary = "Android 16 Notification.ProgressStyle • M3 Expressive कनेक्टेड बटन समूह • पूर्ण गोल ट्रैकर घटक • सूर्य/चंद्रमा लाइव चिप काउंटडाउन • बैकग्राउंड AlarmManager सटीक संक्रमण"
            ),
            LocalizedReleaseStrings(
                version = "v1.4",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "लाइव अपडेट स्टेटस चिप सूचना, पूर्ण DB निर्यात, प्रकाश रखरखाव विराम और वृद्धि चरण स्विचर",
                date = "अक्टूबर 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "लाइव अपडेट सूचना और स्टेटस बार चिप",
                        description = "Android स्टेटस बार और लॉक स्क्रीन में कॉम्पैक्ट रीयल-टाइम फोटोपीरियड स्टेटस चिप दिखाने वाली Android 16 प्रचारित लाइव अपडेट सूचना। फ़ोन अनलॉक किए बिना शेष समय, अगला स्विच और चरण प्रगति दिखाती है।"
                    ),
                    LocalizedReleaseHighlight(
                        title = "Room डेटाबेस JSON और CSV निर्यात",
                        description = "सुरक्षित स्थानीय बैकअप के लिए Android Storage Access Framework गंतव्य पिकर के माध्यम से पौधे, देखभाल लॉग, फ़ोटो और सेटिंग्स सहित सभी स्थानीय खेती डेटा को JSON या मल्टी-टेबल CSV फ़ाइलों में निर्यात करें।"
                    ),
                    LocalizedReleaseHighlight(
                        title = "प्रकाश चक्र रखरखाव स्वतः-विराम और पुनरारंभ",
                        description = "अंधकार चरण समाप्त होने पर फोटोपीरियड लाइट स्वतः रुक जाती हैं ताकि उत्पादक देखभाल व रखरखाव कर सकें। इसमें समर्पित सूचना और अगले दिन का ऑन-चरण शुरू करने से पहले 'प्रकाश चक्र फिर शुरू करें' पुष्टि संवाद शामिल है।"
                    ),
                    LocalizedReleaseHighlight(
                        title = "द्वि-दैनिक 48घं सिंचाई और जलयोजन अलर्ट",
                        description = "बैकग्राउंड मॉनिटर प्रत्येक किस्म की अंतिम सिंचाई या पोषण के बाद बीते समय को ट्रैक करता है और 48 घंटे पूरे होने पर अनुस्मारक भेजता है। ऑन-डिमांड परीक्षण अलर्ट के साथ पूरी तरह टॉगल योग्य।"
                    ),
                    LocalizedReleaseHighlight(
                        title = "ट्रैकर में दिन-सीमित देखभाल टाइमलाइन",
                        description = "ट्रैकर स्क्रीन टाइमलाइन डिफ़ॉल्ट रूप से आज की देखभाल क्रियाएं दिखाती है, जिससे दैनिक प्रबंधन व्यवस्थित रहता है जबकि गतिविधि मैट्रिक्स में पूरा इतिहास सुरक्षित रहता है और एक टैप से पूरा इतिहास दिखता है।"
                    ),
                    LocalizedReleaseHighlight(
                        title = "वृद्धि चरण संवाद और त्वरित चिप्स निष्कासन",
                        description = "आकस्मिक चरण परिवर्तन से ग्रो लॉग बचाने के लिए पौधा कार्ड पर अनचाहे त्वरित-चयन चिप्स हटाए गए ताकि किस्में केवल पुष्टि वाले समर्पित इंटरैक्टिव चरण संवाद से ही बदल सकें।"
                    ),
                    LocalizedReleaseHighlight(
                        title = "नई किस्म प्रोफ़ाइल में हाइब्रिड सबस्ट्रेट चयनकर्ता",
                        description = "किस्म निर्माता में मानक माध्यमों (जीवित जैविक मिट्टी, कोको कॉयर/परलाइट, हाइड्रोपोनिक्स DWC) वाला ExposedDropdownMenuBox और कस्टम उत्पादक व्यंजनों के लिए संपादन योग्य टेक्स्ट फ़ील्ड दोनों हैं।"
                    ),
                    LocalizedReleaseHighlight(
                        title = "अनुकूली Material 3 लाइट चालू समय पिकर",
                        description = "संख्यात्मक घंटे इनपुट को 12-घंटे AM/PM स्वरूपण और उत्तरदायी डायल/इनपुट लेआउट वाले अभिव्यक्तिपूर्ण Material 3 TimePicker संवाद में बदला गया।"
                    ),
                    LocalizedReleaseHighlight(
                        title = "वॉल्ट में इंटरैक्टिव व्यतीत दिन प्रगति वक्र",
                        description = "वॉल्ट में विस्तार योग्य विश्लेषण कार्ड जो पहले फ़ोटो चेकपॉइंट के बाद से संचित व्यतीत दिनों का चार्ट बनाता है, जिसमें फ़ोटो थंबनेल और तिथि बैज के साथ इंटरैक्टिव नोड निरीक्षण शामिल है।"
                    )
                ),
                architecturalSummary = "Android 16 लाइव अपडेट (POST_PROMOTED_NOTIFICATIONS और स्टेटस चिप) • SAF JSON/CSV निर्यातक • जीवनचक्र प्रकाश विराम इंजन • 48घं देखभाल अलर्ट अनुसूचक"
            ),
            LocalizedReleaseStrings(
                version = "v1.3",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "निजी कैमरा सैंडबॉक्स, 7-दिन माइलस्टोन लॉक और M3 Expressive ओवरहॉल",
                date = "अक्टूबर 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "निजी कैमरा सैंडबॉक्स भंडारण",
                        description = "सीधा सिस्टम कैमरा कैप्चर फ़ोटो को सख्ती से निजी आंतरिक ऐप सैंडबॉक्स में सहेजता है, जिससे फ़ोन की सार्वजनिक गैलरी या Google Photos में कभी अव्यवस्था या रिसाव नहीं होता।"
                    ),
                    LocalizedReleaseHighlight(
                        title = "स्वचालित Room फ़ोटो संरक्षण",
                        description = "कैमरे से ली गई या Photo Picker से आयातित दैनिक फ़ोटो स्वतः तिथि, किस्म ID, वृद्धि चरण, दिन संख्या और कैनोपी ऊंचाई के साथ Room डेटाबेस में दर्ज होती हैं।"
                    ),
                    LocalizedReleaseHighlight(
                        title = "7-दिन माइलस्टोन लॉकिंग और तुलना",
                        description = "वॉल्ट पहले 7 दिनों में दैनिक प्रगति शॉट दिखाता है, फिर लॉक किए गए 7-दिन के माइलस्टोन तुलना चेकपॉइंट (दिन 1, 7, 14, 21...) पर सख्ती से ध्यान केंद्रित करने के लिए मध्यवर्ती दैनिक फ़ोटो लॉक करता है।"
                    ),
                    LocalizedReleaseHighlight(
                        title = "M3 Expressive सेटिंग्स और वॉल्ट पुनर्डिज़ाइन",
                        description = "रूप, स्थानीय देखभाल अलर्ट और ऑफ़लाइन भंडारण को टोनल बैज, लाइव सैंडबॉक्सिंग संकेतक और सुव्यवस्थित स्विच के साथ फिर से तैयार किया गया। नाम बदलकर मॉनेट डायनामिक रंग किया गया।"
                    ),
                    LocalizedReleaseHighlight(
                        title = "ऐप अपडेट पर पौधा डेटा संरक्षण",
                        description = "उपयोगकर्ता की किस्में और कस्टम फसलें मानक स्टार्टर उदाहरणों पर रीसेट हुए बिना ऐप अपडेट के दौरान स्थानीय Room तालिकाओं में सुरक्षित रहती हैं।"
                    ),
                    LocalizedReleaseHighlight(
                        title = "M3 Expressive स्पीड डायल कैमरा FAB",
                        description = "दोनों वॉल्ट FAB को एक कॉम्पैक्ट कैमरा FAB में समेकित किया गया जो टैप करने पर आकार व रंग बदलकर बंद आइकन बनता है और फ़ोटो संलग्न करें व दैनिक फ़ोटो लें विकल्प खोलता है।"
                    ),
                    LocalizedReleaseHighlight(
                        title = "गोपनीयता हाइलाइट्स अकॉर्डियन और प्रकटीकरण मोडल",
                        description = "सेटिंग्स में गोपनीयता और दर्शन के लिए इनलाइन विस्तार योग्य हाइलाइट्स अकॉर्डियन, पूर्ण सोलो वाइबकोडर शर्तों और ऑफ़लाइन डेटा संप्रभुता प्रकटीकरण संवाद के साथ।"
                    )
                ),
                architecturalSummary = "हार्डवेयर-सैंडबॉक्स्ड निजी छवि भंडारण • 7-दिन माइलस्टोन लॉक इंजन • 100% ऑफ़लाइन SQLite Room संरक्षण • M3 Expressive डिज़ाइन"
            ),
            LocalizedReleaseStrings(
                version = "v1.2",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "आधिकारिक कैनबिस आइकन, तरल उछाल वाला नेविगेशन और फ़ॉर्म पॉलिश",
                date = "अक्टूबर 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "आधिकारिक Google Fonts कैनबिस आइकन",
                        description = "Android 13+ मिनिमल और थीम्ड आइकन के लिए सत्यापित मूल Material Symbols Outlined वेक्टर कैनबिस आइकन।"
                    ),
                    LocalizedReleaseHighlight(
                        title = "तरल उछाल वाला बॉटम मेनू बार",
                        description = "सूक्ष्म स्केल पल्स और स्मूद इंडिकेटर स्लाइड के साथ स्प्रिंग बाउंस भौतिकी; 4 एर्गोनॉमिक टैब में सुव्यवस्थित।"
                    ),
                    LocalizedReleaseHighlight(
                        title = "उन्नत फ़्लोटिंग एक्शन बटन",
                        description = "पौधे स्क्रीन पर पौधा जोड़ें FAB और वॉल्ट पर फ़ोटो संलग्न करें FAB बिना टकराव के बॉटम नेविगेशन बार से 96.dp ऊपर तैरते हैं।"
                    ),
                    LocalizedReleaseHighlight(
                        title = "नई किस्म प्रोफ़ाइल फ़ॉर्म पॉलिश",
                        description = "टेक्स्ट दबने से बचाने वाला 2x2 वृद्धि चरण ग्रिड, लाइट चालू घंटे के लिए स्पर्शनीय A.M./P.M. टॉगल, सरल नोट्स और रणनीति लेबल, और पूर्ण गोल बटन।"
                    ),
                    LocalizedReleaseHighlight(
                        title = "सेटिंग्स में एकीकृत चेंजलॉग",
                        description = "चेंजलॉग और रिलीज़ नोट्स को विस्तार योग्य अकॉर्डियन पूर्वावलोकन और पूर्ण ऐतिहासिक व्यूअर पॉपअप के साथ सेटिंग्स में स्थानांतरित किया गया।"
                    ),
                    LocalizedReleaseHighlight(
                        title = "नोटिफिकेशन इंजन और थीम संरक्षण",
                        description = "समर्पित वेक्टर नोटिफिकेशन आइकन, उच्च प्राथमिकता चैनल, तथा मॉनेट डायनामिक रंग और डार्क/लाइट थीम के लिए स्थायी SharedPreferences।"
                    )
                ),
                architecturalSummary = "100% ऑफ़लाइन SQLite Room डेटाबेस • Material 3 Expressive डिज़ाइन • शून्य बाहरी निर्भरताएं"
            ),
            LocalizedReleaseStrings(
                version = "v1.0",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "प्रोडक्शन लॉन्च और अभिव्यक्तिपूर्ण UI",
                date = "अक्टूबर 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "इंटरैक्टिव फ़ोटो प्रगति वॉल्ट",
                        description = "अनिवार्य कैप्चर सुरक्षा के साथ कैनोपी फ़ोटो लें या संलग्न करें और 7-दिन की पहले/बाद वृद्धि समीक्षा अनलॉक करें।"
                    ),
                    LocalizedReleaseHighlight(
                        title = "सिस्टम-घड़ी प्रकाश चक्र HUD",
                        description = "सहज शुरू, विराम और रीसेट नियंत्रणों के साथ 18/6, 12/12 और 20/4 फोटोपीरियड के लिए रीयल-टाइम काउंटडाउन गेज।"
                    ),
                    LocalizedReleaseHighlight(
                        title = "GitHub देखभाल हीटमैप मैट्रिक्स",
                        description = "दैनिक सिंचाई, छिड़काव और पोषक तत्व कमिट दर्ज करने वाले दृश्य 16-सप्ताह, मासिक और वार्षिक गतिविधि ग्रिड।"
                    ),
                    LocalizedReleaseHighlight(
                        title = "ऑफ़लाइन टेक्स्ट रिपोर्ट निर्यातक",
                        description = "बिना किसी क्लाउड खाते या ट्रैकर के साफ़ सादा-टेक्स्ट खेती लॉग (.txt) तैयार करें और साझा करें।"
                    )
                ),
                architecturalSummary = "100% ऑन-डिवाइस Room डेटाबेस • शून्य क्लाउड निर्भरताएं • Material 3 Expressive डिज़ाइन"
            ),
            LocalizedReleaseStrings(
                version = "v0.9",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "फोटोपीरियड इंजन और स्मार्ट अलर्ट",
                date = "अक्टूबर 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "कैनबिस चक्र प्रीसेट",
                        description = "अंकुर, वानस्पतिक (18/6), पुष्पन (12/12) और ऑटोफ्लावर (20/4) के लिए पूर्व-कॉन्फ़िगर दिनचर्या।"
                    ),
                    LocalizedReleaseHighlight(
                        title = "सटीक स्थानीय अलार्म",
                        description = "बिना इंटरनेट कनेक्शन के सिंचाई शेड्यूल और फोटोपीरियड संक्रमण के लिए ऑन-डिवाइस सूचनाएं।"
                    )
                ),
                architecturalSummary = "लचीली बैकग्राउंड ट्रैकिंग के लिए Android सिस्टम घड़ी के साथ सिंक्रनाइज़।"
            ),
            LocalizedReleaseStrings(
                version = "v0.8",
                badgeKind = ReleaseBadgeKind.FOUNDATION,
                releaseTitle = "कोर आधारशिला और मॉनेट थीम",
                date = "अक्टूबर 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "फ़्लोटिंग बॉटम मेनू स्कैफ़ोल्ड",
                        description = "एक-हाथ संचालन के लिए स्क्रीन को अव्यवस्था-मुक्त और एर्गोनॉमिक रखने वाला उन्नत फ़्लोटिंग नेविगेशन बार।"
                    ),
                    LocalizedReleaseHighlight(
                        title = "डायनामिक रंग और डार्क मोड",
                        description = "डार्क मोड, लाइट मोड और Android 12+ वॉलपेपर डायनामिक रंग निष्कर्षण के लिए पूर्ण समर्थन।"
                    )
                ),
                architecturalSummary = "सख्ती से शून्य ग्रेडिएंट • उच्च कंट्रास्ट समतल सतहें • स्वच्छ Material 3 टाइपोग्राफी।"
            )
        )
    )
}
