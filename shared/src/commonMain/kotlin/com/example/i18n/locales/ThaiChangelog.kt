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
 * Thai release history bundle lazily loaded when opening the changelog screen.
 *
 * Yes, even the historical release notes are translated across 28 languages because
 * half-measures stopped being an option three milestones ago.
 */
val ThaiChangelog: ChangelogStrings by lazy {
    ChangelogStrings(
        screenTitle = "บันทึกประจำรุ่น",
        screenSubtitle = "มีอะไรใหม่และได้รับการปรับปรุงใน PlantHub",
        dialogTitle = "ประวัติรุ่น",
        dialogSubtitle = "ประวัติเวอร์ชันและการอัปเกรดสถาปัตยกรรม",
        closeButton = "ปิดบันทึกประจำรุ่น",
        architectureHeader = "สถาปัตยกรรม",
        statusCurrent = "ปัจจุบัน",
        statusStable = "เสถียร",
        statusFoundation = "รากฐาน",
        releases = listOf(
            LocalizedReleaseStrings(
                version = "v2.0.1",
                badgeKind = ReleaseBadgeKind.CURRENT,
                releaseTitle = "โหมดปรับอัตโนมัติสำหรับแท็บเล็ตและจอพับ พาเนลปลอดภัยจากบานพับ และจัดวางหลายคอลัมน์",
                date = "ธันวาคม 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "เอนจินปรับขนาดและท่าพับอัตโนมัติแบบไม่ต้องสลับปุ่ม",
                        description = "เพิ่มเอนจิน AdaptiveWindowSpec แบบใช้ร่วมกันที่รู้ขอบเขตคอนเทนเนอร์คู่กับ Jetpack WindowManager WindowInfoTracker เพื่อให้เลย์เอาต์ Compact, Medium (>= 600dp), Expanded (>= 840dp), Book และ Tabletop ทำงานอัตโนมัติโดยไม่ต้องตั้งค่าเอง"
                    ),
                    LocalizedReleaseHighlight(
                        title = "รายการต้นไม้และตัวติดตามแสงสดเคียงข้างกัน",
                        description = "จับคู่รายการต้นไม้เคียงข้างตัวติดตามแสงสดบนแท็บเล็ต Expanded และจอพับแบบ Book ซ่อนชิปเลือกที่ซ้ำกันในโหมดสองพาเนล เพิ่มแถว Medium แบบ 2 คอลัมน์ และแบ่งตัวติดตามข้ามรอยพับ Tabletop อย่างสะอาด"
                    ),
                    LocalizedReleaseHighlight(
                        title = "คลังภาพ การตั้งค่า และตารางภาษาหลายคอลัมน์",
                        description = "อัปเกรดคลังภาพเป็นกริดแบบตอบสนอง 2 และ 3 คอลัมน์พร้อมการวิเคราะห์ด้านข้างใน Expanded จัดวางการตั้งค่าเป็นสองคอลัมน์สมดุล และขยายกริดตัวเลือกภาษารวมถึงขอบเขต Lightbox"
                    ),
                    LocalizedReleaseHighlight(
                        title = "แถบนำทางหลบบานพับ การสลับ RTL และการจัดแถวแคปซูล",
                        description = "ขยายแถบด้านล่างแบบลอยพร้อมแยกแท็บข้ามรอยพับแนวตั้ง สลับพาเนล Book Start/End จริงอัตโนมัติในโหมด RTL เพิ่ม FlowRow สำรองสำหรับกลุ่มแคปซูลแคบ และเว้นระยะหน้าจอแนะนำกับล็อกชีวมิติให้พ้นรอยพับ"
                    ),
                    LocalizedReleaseHighlight(
                        title = "การแก้บั๊กโหมดปรับขนาดและชุดทดสอบยืนยัน",
                        description = "แก้ปัญหาคุณสมบัติท่าทางของ AdaptiveWindowSpec ขอบเขตบล็อกแลมบ์ดาในการตั้งค่า และระยะห่างแท็บบริเวณบานพับ Book พร้อมยืนยันด้วยชุดทดสอบ Robolectric และยูนิตเทสต์ใหม่ใน AdaptiveLayoutSpecTest"
                    )
                ),
                architecturalSummary = "KMP AdaptiveWindowSpec • WindowInfoTracker Book & Tabletop • รายการ + ตัวติดตามเคียงข้าง • คลังภาพและตั้งค่าหลายคอลัมน์ • สลับบานพับ RTL • เวอร์ชัน 2.0.1"
            ),
            LocalizedReleaseStrings(
                version = "v2.0.0",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "รองรับ 28 ภาษาเต็มรูปแบบ, RTL แท้, ล็อกชีวมิติ และปุ่มแคปซูลไร้ขอบนอก",
                date = "ธันวาคม 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "ชุดภาษาท้องถิ่นครบ 28 ภาษา",
                        description = "แปลทุกหน้าจอ การแจ้งเตือน ชิปสถานะสด ทัวร์ นโยบายความเป็นส่วนตัว และบันทึกเวอร์ชันเป็น 28 ภาษา พร้อมตรวจจับภาษาเครื่องและเลข 0–9"
                    ),
                    LocalizedReleaseHighlight(
                        title = "RTL แท้ทั้งระบบและปกป้องตัวอักษรเชื่อม",
                        description = "ซิงค์ทิศทางขวาไปซ้ายสำหรับอาหรับและเปอร์เซีย กลับด้านเกจแสงและกราฟคลังภาพ แยกสคริปต์ผสม Bidi และคงทิศไอคอนเล่นแบบสากล"
                    ),
                    LocalizedReleaseHighlight(
                        title = "ล็อกแอปและคลังภาพด้วยชีวมิติ",
                        description = "ปกป้องคลังภาพและทั้งแอปด้วยลายนิ้วมือ ใบหน้า หรือรหัสเครื่อง พร้อมล็อกอัตโนมัติเมื่อย่อแอปและเกราะป้องกันหน้าจอ FLAG_SECURE"
                    ),
                    LocalizedReleaseHighlight(
                        title = "ปุ่มแคปซูลเด้งดึ๋งแบบไร้กรอบนอก",
                        description = "อัปเกรดตัวเลือกธีม Monet การแจ้งเตือน และชิปสดเป็นแคปซูลเด้งแบบสปริงพร้อมเปลี่ยนสี โดยนำกรอบล้อมด้านนอกออกให้ดูสะอาดตายิ่งขึ้น"
                    ),
                    LocalizedReleaseHighlight(
                        title = "เก็บกวาดรุ่นเสถียรและขอสิทธิ์อัตโนมัติ",
                        description = "นำปุ่มทดสอบ Beta และพันธุ์ไม้ตัวอย่างออกเพื่อให้เริ่มต้นแบบว่างสะอาด พร้อมขอสิทธิ์แจ้งเตือนอัตโนมัติเมื่อเปิดใช้งาน"
                    ),
                    LocalizedReleaseHighlight(
                        title = "แก้บั๊ก เพิ่มคำอธิบายโค้ด และความลับเล็กๆ",
                        description = "แก้ปัญหาปิดฐานข้อมูลชนกันและจุดแตะกราฟ RTL เพิ่มคำอธิบายโค้ดทั่วระบบ พร้อมซ่อนความลับเล็กๆ ไว้อย่างแนบเนียนสำหรับนักสำรวจ"
                    )
                ),
                architecturalSummary = "KMP i18n 28 ภาษา • RTL แท้ & Bidi • BiometricPrompt & FLAG_SECURE • แคปซูล M3 ไร้ขอบ • เริ่มต้นสะอาด • เวอร์ชัน 2.0.0"
            ),
            LocalizedReleaseStrings(
                version = "v1.9.0",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "แก้ไขต้นไม้ฉุกเฉิน ประสิทธิภาพเครื่องยนต์เต็มรูปแบบ และความเสถียร",
                date = "พฤศจิกายน 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "แก้ไขต้นไม้ฉุกเฉินในตัวติดตาม",
                        description = "แทนที่ปุ่มแชร์ในตัวติดตามด้วยขั้นตอนยืนยันแบบสองจังหวะ Material 3 Expressive ที่กะทัดรัด ให้คุณเปลี่ยนชื่อต้นไม้ สายพันธุ์ และตัวนับวันเมื่อเริ่มใหม่โดยไม่ลบบันทึกการดูแลหรือภาพถ่ายเดิม"
                    ),
                    LocalizedReleaseHighlight(
                        title = "SQLite WAL และการกู้คืนแบบกลุ่ม",
                        description = "เปิดใช้งาน SQLite Write-Ahead Logging และหน่วยความจำชั่วคราวสำหรับ Room รวมคำสั่งแทรก JSON/CSV/ZIP ไว้ใน Atomic Transaction และย้ายการสำรองอัตโนมัติไปใช้ไฟล์พัก .tmp"
                    ),
                    LocalizedReleaseHighlight(
                        title = "ตัวจับเวลาช่วงแสงไร้การสิ้นเปลืองและ UI ที่แยกส่วน",
                        description = "ปรับตัวจับเวลา 1 วินาทีให้ทำงานตามความต้องการเพื่อไม่ปลุก Coroutine เมื่อสวนว่าง ประเมินสถานะช่วงแสงในหน่วยความจำ แก้ไขการซิงค์บริการพื้นหลัง และแยก LivePhotoperiodSection จากการ Recompose"
                    ),
                    LocalizedReleaseHighlight(
                        title = "I/O นอกเธรดหลักและลดขนาดภาพคลังภาพ",
                        description = "ย้ายการนำเข้าภาพ การตรวจไฟล์ การสำรองแบบ Debounced และสตรีมส่งออก/นำเข้าไปยัง Background Dispatcher พร้อมจำกัดขนาดการถอดรหัสภาพย่อในคลังภาพและกราฟ"
                    ),
                    LocalizedReleaseHighlight(
                        title = "ตัวจัดรูปแบบแบบแคช ฮีตแมปจำกัดช่วง และบัฟเฟอร์กราฟ",
                        description = "เพิ่มตัวจัดรูปแบบวันที่/ปฏิทินแบบ ThreadLocal (แคช NSDateFormatter บน iOS) คำนวณฮีตแมปเฉพาะช่วงเวลาพร้อม Key และนำบัฟเฟอร์ Canvas Path/PathEffect กลับมาใช้ซ้ำ"
                    ),
                    LocalizedReleaseHighlight(
                        title = "แก้แครชและความประณีตเงียบๆ ใต้ฝากระโปรง",
                        description = "แก้ไขข้อผิดพลาด Settings FlowRow NoSuchMethodError ปรับปรุงความเรียบร้อยของเลย์เอาต์ และซ่อนลูกเล่นด้านการแสดงผลที่รับรู้สถานะ OS เล็กๆ ไว้เงียบๆ สำหรับผู้สังเกต"
                    )
                ),
                architecturalSummary = "แก้ไขฉุกเฉินในตัวติดตาม • SQLite WAL และ Room TX แบบกลุ่ม • Ticker ตามความต้องการ • Coil ลดขนาดภาพ • แคชตัวจัดรูปแบบและ Canvas • แอปเวอร์ชัน 1.9.0"
            ),
            LocalizedReleaseStrings(
                version = "v1.8.0",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "สถาปัตยกรรมตรรกะทางเทคนิค ใบรับรองตรวจสอบความปลอดภัย ใบอนุญาตโอเพนซอร์ส และปรับปรุงเครื่องยนต์",
                date = "ตุลาคม 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "แกนหลัก Kotlin Multiplatform (KMP) และ Compose Multiplatform",
                        description = "ย้ายฐานข้อมูล Room SQLite (พร้อม BundledSQLiteDriver) โมเดลโดเมน เครื่องยนต์ช่วงแสง ตัวคำนวณฮีตแมป โทเค็นธีม และ CMP UI ร่วมไปยัง :shared รองรับ Android, Desktop JVM และ iOS"
                    ),
                    LocalizedReleaseHighlight(
                        title = "ทัวร์แนะนำฟีเจอร์โฉมใหม่และการจัดแนวไร้การซ้อนทับ",
                        description = "เขียนทัวร์แนะนำฟีเจอร์ใหม่ด้วยการ์ดข้อย่อยที่อ่านง่าย พร้อมส่วนคู่มือแบบง่าย / รายละเอียดทางเทคนิค ลบคำใบ้การแตะที่ซ้ำซ้อน และเพิ่มขอบเขตความยืดหยุ่นในส่วนหัวตั้งค่าและคลังภาพ"
                    ),
                    LocalizedReleaseHighlight(
                        title = "ตรรกะทางเทคนิคครบถ้วนและคำอธิบายสถาปัตยกรรมในโค้ด",
                        description = "เพิ่ม KDoc และโน้ตคณิตศาสตร์อย่างละเอียดใน Room DAO, AppDatabase, LightCycleEngine และ PlantViewModel เพื่ออธิบายตัวจับเวลาโมดูโล 24 ชม. การชดเชย Epoch Cascade Foreign Key และคิวรี O(1)"
                    ),
                    LocalizedReleaseHighlight(
                        title = "ตรวจสอบความปลอดภัยออฟไลน์ 100% และใบอนุญาต MIT",
                        description = "ผ่านการตรวจสอบสิทธิ์และ Manifest อย่างเข้มงวด ยืนยันว่าไม่มีสิทธิ์เครือข่าย ไม่มีการส่งข้อมูลหรือรั่วไหล มีการจัดเก็บ SQLite/ภาพแบบแซนด์บ็อกซ์ และใช้ใบอนุญาตโอเพนซอร์ส MIT อย่างเป็นทางการ"
                    ),
                    LocalizedReleaseHighlight(
                        title = "โหมดมืดคอนทราสต์สูงและการรับประกันความต่างสี Monet",
                        description = "ใช้พื้นหลังสีสว่างทึบพร้อมข้อความสีเข้มคมชัด (#261900 / #00210B) บนแบนเนอร์ล็อกคลังภาพและป้ายระยะการเติบโต พร้อมความสว่าง 100% บนแท็บนำทางที่ไม่ได้เลือก"
                    )
                ),
                architecturalSummary = "Kotlin Multiplatform (:shared Android/Desktop/iOS) • Room KMP และ BundledSQLiteDriver • ทัวร์ฟีเจอร์โฉมใหม่ • เอกสารตรรกะในโค้ด • โทเค็นคอนทราสต์ Monet AAA • แอปเวอร์ชัน 1.8.0"
            ),
            LocalizedReleaseStrings(
                version = "v1.7",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "ทัวร์เริ่มต้นใช้งานแบบโต้ตอบ ศูนย์ส่งออก/นำเข้าแบบพับเก็บได้ การเลือกสายพันธุ์ และระบบคอนทราสต์สูง",
                date = "ตุลาคม 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "ชุดสำรองข้อมูล ZIP พร้อมคลังภาพและฐานข้อมูลความละเอียดเต็ม",
                        description = "ส่งออกและกู้คืนฐานข้อมูลการปลูกทั้งหมดพร้อมภาพหมุดหมายความละเอียดต้นฉบับแบบไม่บีบอัดในไฟล์ .zip ที่พกพาสะดวก รักษาคุณภาพภาพครบถ้วนเมื่อย้ายอุปกรณ์"
                    ),
                    LocalizedReleaseHighlight(
                        title = "ตรวจจับ CSV อัตโนมัติสากลและการนำเข้าที่ยืดหยุ่น",
                        description = "ระบุตาราง CSV เดี่ยวโดยอัตโนมัติแม้ไม่มีแท็กส่วน แปลงหัวตารางแบบ camelCase, snake_case และข้อความทั่วไป พร้อมเชื่อมโยงสายพันธุ์หลักอัตโนมัติเพื่อไม่ให้ข้อมูลสูญหาย"
                    ),
                    LocalizedReleaseHighlight(
                        title = "คารูเซลแนะนำการใช้งานครั้งแรกแบบโต้ตอบ",
                        description = "ทัวร์แนะนำหลายขั้นตอนอธิบายระบบไฟช่วงแสง สมุดดูแล M3 คลังภาพ และการสำรองข้อมูลทั้งภาษาง่ายและภาษาเทคนิค เล่นซ้ำได้ทุกเมื่อจากการตั้งค่า"
                    ),
                    LocalizedReleaseHighlight(
                        title = "หน้าจอสวนเริ่มต้นที่สะอาดตาพร้อมปุ่มเริ่มด่วน",
                        description = "นำการสร้างต้นไม้ตัวอย่างอัตโนมัติเมื่อเปิดครั้งแรกออก เหลือพื้นที่สวนที่โล่งสบายตาพร้อมปุ่ม 'เพิ่มต้นแรก' ตรงกลาง"
                    ),
                    LocalizedReleaseHighlight(
                        title = "ศูนย์ส่งออก/นำเข้าแบบพับเก็บได้ในการตั้งค่า",
                        description = "รวมการส่งออกไฟล์ด้วยตนเอง การสำรองข้อมูล ZIP เต็มรูปแบบ และการกู้คืนไว้ภายในการ์ด 'ส่งออก/นำเข้า' ที่พับเก็บได้พร้อมแอนิเมชัน"
                    ),
                    LocalizedReleaseHighlight(
                        title = "ปรับปรุง UI โปรไฟล์สายพันธุ์ใหม่",
                        description = "เรียงลำดับไอคอนพฤกษศาสตร์ตามตัวอักษร รายการวัสดุปลูกแบบ M3 Expressive มีช่องแบ่งและพื้นทึบ ป้ายระยะการเติบโตกะทัดรัด และปุ่มยกเลิกทรงแคปซูลสีแดง"
                    ),
                    LocalizedReleaseHighlight(
                        title = "ปรับปรุงความชัดเจนในโหมดมืดและธีม Monet",
                        description = "ยกระดับความคมชัดของข้อความบนแถบเมนูลอย การ์ดคลังภาพ และหน้าต่างเปลี่ยนระยะการเติบโต แก้ปัญหาข้อความมืดกลืนกับพื้นหลัง"
                    )
                ),
                architecturalSummary = "รวมภาพในไฟล์ ZIP เดี่ยว • ตรวจจับ CSV หลายตารางอัตโนมัติ • คารูเซลแนะนำฟีเจอร์ • สวนเริ่มต้นสะอาดตา • ศูนย์ส่งออก/นำเข้าแบบพับเก็บ • รายการวัสดุปลูก M3 • ปุ่มยกเลิกแคปซูลแดง • ธีมมืด/Monet คอนทราสต์สูง"
            ),
            LocalizedReleaseStrings(
                version = "v1.6.1",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "เครื่องมือนำเข้าบันทึกการปลูก JSON เต็มรูปแบบและ CSV หลายตาราง",
                date = "ตุลาคม 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "แถวคำสั่งนำเข้าด้วยตนเองคู่กันในการตั้งค่า",
                        description = "เพิ่มแถว 'นำเข้า / กู้คืนด้วยตนเอง' ใต้ตัวเลือกส่งออก พร้อมปุ่มทรงแคปซูลสำหรับ 'นำเข้า JSON' (tertiaryContainer) และ 'นำเข้า CSV' (outlined)"
                    ),
                    LocalizedReleaseHighlight(
                        title = "ระบบตรวจจับ CSV หลายตารางสากล",
                        description = "อ่านไฟล์ CSV โดยแยกส่วน # TABLE: PLANTS, CARE_LOGS, PHOTOS และ REMINDER_SETTINGS อัตโนมัติ พร้อมรองรับไฟล์ CSV ตารางเดียว"
                    ),
                    LocalizedReleaseHighlight(
                        title = "รองรับคีย์หลายสคีมาและโครงสร้างข้อมูลที่ห่อหุ้ม",
                        description = "รองรับรูปแบบ JSON ทั้ง careLogs/logs, photos/photoEntries และ reminderSettings/reminders รวมถึงโครงสร้างข้อมูลที่มีอ็อบเจกต์ครอบ"
                    ),
                    LocalizedReleaseHighlight(
                        title = "เชื่อมโยงรหัสสายพันธุ์หลักอัตโนมัติสำหรับ Foreign Key",
                        description = "รักษาบันทึกการดูแลและหมุดหมาย 100% โดยเชื่อมโยงรหัสต้นไม้เดิมที่ขาดการเชื่อมต่อเข้ากับสายพันธุ์แรกที่กู้คืนอัตโนมัติ ป้องกันข้อผิดพลาด SQLite"
                    ),
                    LocalizedReleaseHighlight(
                        title = "การ์ดแทนที่ภาพพฤกษศาสตร์เมื่อไฟล์ภาพหายไป",
                        description = "รายการหมุดหมายที่ไม่มีไฟล์ภาพในเครื่องจะแสดงการ์ดจุดตรวจพฤกษศาสตร์ที่ยังคงจำนวนวัน ป้ายระยะการเติบโต ความสูงทรงพุ่ม และบันทึกสังเกตไว้ครบถ้วน"
                    ),
                    LocalizedReleaseHighlight(
                        title = "หน้าต่างพรีวิวและยืนยันความปลอดภัยก่อนนำเข้า",
                        description = "ตรวจสอบและแสดงจำนวนสายพันธุ์ บันทึกการดูแล ภาพถ่าย และตารางเตือนความจำอย่างแม่นยำก่อนเขียนทับ ป้องกันข้อมูลสูญหายโดยไม่ตั้งใจ"
                    ),
                    LocalizedReleaseHighlight(
                        title = "ขยายไทม์ไลน์ประวัติทั้งหมดทันทีหลังนำเข้า",
                        description = "สลับสมุดบันทึกการดูแลเป็นโหมดประวัติทั้งหมดอัตโนมัติเมื่อนำเข้า เพื่อให้เห็นประวัติการรดน้ำ พ่นหมอก และให้ปุ๋ยที่กู้คืนมาทันที"
                    )
                ),
                architecturalSummary = "นำเข้า JSON และ CSV หลายตาราง • ตัวเลือกเอกสาร SAF • รองรับหลายสคีมา • เชื่อมโยงรหัสสายพันธุ์อัตโนมัติ • การ์ดแทนที่จุดตรวจภาพ • แทนที่ฐานข้อมูลอย่างสะอาด"
            ),
            LocalizedReleaseStrings(
                version = "v1.6",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "กลุ่มปุ่มเชื่อมแบบมีเส้นขอบ M3 Expressive บริการนับเวลาเบื้องหลัง และความโค้งมนสไตล์พฤกษศาสตร์",
                date = "ตุลาคม 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "กลุ่มปุ่มเชื่อมต่อแบบมีเส้นขอบ Material 3 Expressive",
                        description = "ออกแบบกลุ่มปุ่มเชื่อมต่อใหม่ตามแนวทาง M3 Expressive อย่างเป็นทางการ ด้วยกรอบเส้นขอบ ตัวแบ่งภายใน การบีบอัดรูปทรงเมื่อกด และแอนิเมชันเปลี่ยนรูปทรงระหว่างกลมกับสี่เหลี่ยมเมื่อเลือก"
                    ),
                    LocalizedReleaseHighlight(
                        title = "บริการพื้นหลังต่อเนื่องสำหรับชิปสถานะสด",
                        description = "เพิ่ม LightCycleTickerService เพื่ออัปเดตตัวนับถอยหลังสถานะสด Android 16 บนแถบสถานะและหน้าจอล็อกอย่างต่อเนื่องโดยไม่ค้างเมื่อปิดแอป พร้อมคำนวณเวลาทันทีเมื่อกลับมาเปิด"
                    ),
                    LocalizedReleaseHighlight(
                        title = "กลุ่มปุ่มเชื่อมต่อที่เป็นหนึ่งเดียวในการตั้งค่า",
                        description = "เปลี่ยนตัวเลือกแจ้งเตือน 2 วันและชิปตัวจับเวลาสดให้เป็นกลุ่มปุ่มเชื่อมต่อแบบเดียวกับโหมดธีมและสีไดนามิก Monet"
                    ),
                    LocalizedReleaseHighlight(
                        title = "หน้าต่างเปลี่ยนระยะการเติบโตแบบกระชับ",
                        description = "ออกแบบหน้าต่างเปลี่ยนระยะการเติบโตใหม่เป็นแถวแคปซูลบรรทัดเดียวพร้อมป้ายชั่วโมงช่วงแสงทรงกลม (CircleShape) ลดพื้นที่ว่างแนวนอนที่เกินจำเป็น"
                    ),
                    LocalizedReleaseHighlight(
                        title = "ตัวเลือกการดูแลที่คล่องตัวยิ่งขึ้น",
                        description = "ปรับขนาดการ์ดคำสั่งดูแลด่วนให้กะทัดรัดขึ้นด้วยระยะขอบที่ลดลงและขอบมนทรงแคปซูล (24dp และ 26dp) เพื่อสัมผัสที่เป็นธรรมชาติ"
                    ),
                    LocalizedReleaseHighlight(
                        title = "หน้าต่างและสมุดบันทึกการดูแลขอบมนเต็มรูปแบบ",
                        description = "ยกระดับรายการดูแลวันนี้ ช่องกรอกจุดตรวจคลังภาพ (20dp) การจัดแนวบันทึกสังเกต และปุ่มยืนยัน/ยกเลิกทั้งหมดให้เป็นทรงแคปซูล CircleShape เต็มรูปแบบ"
                    )
                ),
                architecturalSummary = "กลุ่มปุ่มมีเส้นขอบ M3 Expressive • LightCycleTickerService ซิงค์พื้นหลัง • หน้าต่างและปุ่มทรงแคปซูล • ตัวเลือกระยะแบบกระชับ • กู้คืนนาฬิการะบบไร้ดีเลย์"
            ),
            LocalizedReleaseStrings(
                version = "v1.5",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "กลุ่มปุ่มเชื่อมต่อ M3 Expressive การแจ้งเตือน ProgressStyle แบบคลื่นของ Android 16 และนาฬิกาเปลี่ยนเฟสเบื้องหลัง",
                date = "ตุลาคม 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Notification.ProgressStyle แบบคลื่นของ Android 16",
                        description = "ผสาน Notification.ProgressStyle อย่างเป็นทางการของ Android 16 (API 36) พร้อมช่วงเฟสและไอคอนติดตามแบบไดนามิกสำหรับการแจ้งเตือนช่วงแสง และใช้แถบความคืบหน้ามาตรฐานบนรุ่นเก่า"
                    ),
                    LocalizedReleaseHighlight(
                        title = "กลุ่มปุ่มเชื่อมต่อ Material 3 Expressive",
                        description = "ยกระดับโหมดธีม (มืด / สว่าง / ตามระบบ) และสีไดนามิก Monet เป็นกลุ่มปุ่มเชื่อมต่อที่เปลี่ยนรูปทรงตามการกดและการเลือก"
                    ),
                    LocalizedReleaseHighlight(
                        title = "ดีไซน์ทรงแคปซูลมนทั่วทั้งตัวติดตามและปุ่มควบคุม",
                        description = "ปรับปรุงปุ่มดูแลด่วน ตัวควบคุมตัวจับเวลาช่วงแสง (เริ่ม พัก รีเซ็ต ทำต่อ) และชิปมุมมองเมทริกซ์กิจกรรม (16 สัปดาห์ รายปี โฟกัสเดือน) ด้วยทรงแคปซูลเต็มรูปแบบ"
                    ),
                    LocalizedReleaseHighlight(
                        title = "ชิปสถานะสดพร้อมไอคอนดวงอาทิตย์/ดวงจันทร์และตัวนับถอยหลังสด",
                        description = "อัปเกรดชิปสถานะสดให้แสดงไอคอน Material Symbols Light Mode (ดวงอาทิตย์) เมื่อเปิดไฟ และ Nightlight (ดวงจันทร์) เมื่อปิดไฟ พร้อมตัวนับถอยหลังที่เดินสด"
                    ),
                    LocalizedReleaseHighlight(
                        title = "การเปลี่ยนเฟสและซิงค์ AlarmManager ในพื้นหลัง",
                        description = "เพิ่ม LightCycleAlarmReceiver พร้อมการปลุกที่แม่นยำตรงขอบเฟส ป้องกันเวลาติดลบ (-00:01) ด้วยการสลับเฟสทันที และซิงค์ความคืบหน้าทุก 1 นาทีเมื่อปิดแอปเพื่อประหยัดแบตเตอรี่"
                    ),
                    LocalizedReleaseHighlight(
                        title = "การแจ้งเตือนแบบบรรทัดเดียวที่กระชับสะอาดตา",
                        description = "ออกแบบการแจ้งเตือนรดน้ำ 48 ชม. การบำรุงรักษาช่วงแสง และเตือนการดูแลใหม่ให้เป็นบรรทัดเดียวที่ชัดเจน แสดงชื่อสายพันธุ์และคำสั่งจำเป็น"
                    )
                ),
                architecturalSummary = "Android 16 Notification.ProgressStyle • กลุ่มปุ่มเชื่อมต่อ M3 Expressive • ส่วนประกอบตัวติดตามขอบมน • ชิปนับเวลาสดดวงอาทิตย์/ดวงจันทร์ • AlarmManager เปลี่ยนเฟสแม่นยำ"
            ),
            LocalizedReleaseStrings(
                version = "v1.4",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "การแจ้งเตือนชิปสถานะอัปเดตสด ส่งออกฐานข้อมูลเต็มรูปแบบ หยุดพักดูแลช่วงแสง และตัวเปลี่ยนระยะการเติบโต",
                date = "ตุลาคม 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "การแจ้งเตือนอัปเดตสดและชิปบนแถบสถานะ",
                        description = "การแจ้งเตือนอัปเดตสดที่รองรับ Android 16 พร้อมชิปสถานะช่วงแสงแบบเรียลไทม์บนแถบสถานะและหน้าจอล็อก แสดงเวลาเปิด/ปิดที่เหลือ เวลาสลับถัดไป และความคืบหน้าโดยไม่ต้องปลดล็อกเครื่อง"
                    ),
                    LocalizedReleaseHighlight(
                        title = "ส่งออกฐานข้อมูล Room เป็น JSON และ CSV",
                        description = "ส่งออกข้อมูลการปลูกทั้งหมดทั้งต้นไม้ บันทึกการดูแล ภาพถ่าย และการตั้งค่าเป็นไฟล์ JSON หรือ CSV หลายตารางผ่านตัวเลือกปลายทาง Android SAF"
                    ),
                    LocalizedReleaseHighlight(
                        title = "หยุดพักอัตโนมัติเพื่อดูแลรักษาหลังจบรอบแสง",
                        description = "ไฟช่วงแสงจะหยุดอัตโนมัติเมื่อจบช่วงมืดเพื่อให้ผู้ปลูกตรวจสอบและดูแลต้นไม้ พร้อมการแจ้งเตือนเฉพาะและหน้าต่างยืนยันก่อนเริ่มช่วงเปิดไฟวันถัดไป"
                    ),
                    LocalizedReleaseHighlight(
                        title = "แจ้งเตือนรดน้ำและความชื้นทุก 48 ชั่วโมง",
                        description = "ระบบตรวจสอบพื้นหลังติดตามเวลาที่ผ่านไปตั้งแต่การรดน้ำหรือให้ปุ๋ยครั้งล่าสุด และส่งการแจ้งเตือนเมื่อครบ 48 ชั่วโมง สามารถเปิดปิดและทดสอบได้ทันที"
                    ),
                    LocalizedReleaseHighlight(
                        title = "ไทม์ไลน์การดูแลแบบเจาะจงรายวันในตัวติดตาม",
                        description = "ไทม์ไลน์ในตัวติดตามจะแสดงเฉพาะกิจกรรมของวันนี้เป็นค่าเริ่มต้นเพื่อให้ดูง่าย ขณะที่ประวัติทั้งหมดยังเก็บครบในเมทริกซ์กิจกรรมและสลับดูทั้งหมดได้ทันที"
                    ),
                    LocalizedReleaseHighlight(
                        title = "หน้าต่างเปลี่ยนระยะการเติบโตและนำชิปด่วนออก",
                        description = "นำชิปเลือกด่วนบนการ์ดต้นไม้ออกเพื่อป้องกันการเปลี่ยนระยะโดยไม่ได้ตั้งใจ ให้เปลี่ยนได้ผ่านหน้าต่างโต้ตอบพร้อมการยืนยันเท่านั้น"
                    ),
                    LocalizedReleaseHighlight(
                        title = "ตัวเลือกวัสดุปลูกแบบไฮบริดในโปรไฟล์สายพันธุ์ใหม่",
                        description = "หน้าสร้างสายพันธุ์มี ExposedDropdownMenuBox พร้อมวัสดุปลูกมาตรฐาน (ดินอินทรีย์มีชีวิต, ขุยมะพร้าว/เพอร์ไลต์, ไฮโดรโปนิกส์ DWC) และช่องพิมพ์สูตรผสมเอง"
                    ),
                    LocalizedReleaseHighlight(
                        title = "ตัวเลือกเวลาเปิดไฟ Material 3 แบบปรับตามหน้าจอ",
                        description = "เปลี่ยนช่องกรอกตัวเลขชั่วโมงเป็นหน้าต่าง Material 3 TimePicker ที่รองรับรูปแบบ 12 ชั่วโมง AM/PM และเลย์เอาต์แบบหน้าปัด/กรอกข้อมูล"
                    ),
                    LocalizedReleaseHighlight(
                        title = "กราฟความคืบหน้าจำนวนวันที่ผ่านมาแบบโต้ตอบในคลังภาพ",
                        description = "การ์ดวิเคราะห์แบบขยายได้ในคลังภาพ แสดงกราฟวันสะสมตั้งแต่จุดตรวจภาพแรก พร้อมจุดโต้ตอบที่แสดงภาพย่อและวันที่"
                    )
                ),
                architecturalSummary = "Android 16 Live Updates (POST_PROMOTED_NOTIFICATIONS และชิปสถานะ) • ตัวส่งออก SAF JSON/CSV • เครื่องยนต์หยุดพักช่วงแสง • ตัวตั้งเวลาเตือนดูแล 48 ชม."
            ),
            LocalizedReleaseStrings(
                version = "v1.3",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "แซนด์บ็อกซ์กล้องส่วนตัว ล็อกหมุดหมาย 7 วัน และปรับโฉม M3 Expressive",
                date = "ตุลาคม 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "พื้นที่เก็บภาพกล้องส่วนตัวแบบแซนด์บ็อกซ์",
                        description = "การถ่ายภาพจากกล้องระบบโดยตรงจะบันทึกภาพลงในพื้นที่แซนด์บ็อกซ์ภายในแอปอย่างเคร่งครัด ไม่ปะปนหรือรั่วไหลไปยังแกลเลอรีสาธารณะหรือ Google Photos"
                    ),
                    LocalizedReleaseHighlight(
                        title = "บันทึกภาพลงฐานข้อมูล Room อัตโนมัติ",
                        description = "ภาพประจำวันที่ถ่ายด้วยกล้องหรือนำเข้าผ่าน Photo Picker จะถูกลงทะเบียนเข้าสู่ Room โดยอัตโนมัติพร้อมวันที่ รหัสสายพันธุ์ ระยะการเติบโต จำนวนวัน และความสูงทรงพุ่ม"
                    ),
                    LocalizedReleaseHighlight(
                        title = "การล็อกและเปรียบเทียบหมุดหมาย 7 วัน",
                        description = "คลังภาพแสดงภาพความคืบหน้ารายวันในช่วง 7 วันแรก จากนั้นจะล็อกภาพรายวันระหว่างกลางเพื่อเน้นการเปรียบเทียบหมุดหมายทุก 7 วัน (วันที่ 1, 7, 14, 21...)"
                    ),
                    LocalizedReleaseHighlight(
                        title = "ปรับโฉมการตั้งค่าและคลังภาพแบบ M3 Expressive",
                        description = "ออกแบบส่วนรูปลักษณ์ การแจ้งเตือนในเครื่อง และพื้นที่เก็บข้อมูลออฟไลน์ใหม่ด้วยป้ายโทนสี ตัวบ่งชี้แซนด์บ็อกซ์สด และเปลี่ยนชื่อเป็นสีไดนามิก Monet"
                    ),
                    LocalizedReleaseHighlight(
                        title = "เก็บรักษาข้อมูลต้นไม้ข้ามการอัปเดตแอป",
                        description = "สายพันธุ์และพืชที่ผู้ใช้สร้างจะถูกเก็บรักษาไว้ในตาราง Room ภายในเครื่องข้ามการอัปเดตแอป โดยไม่รีเซ็ตกลับเป็นตัวอย่างเริ่มต้น"
                    ),
                    LocalizedReleaseHighlight(
                        title = "ปุ่มกล้อง FAB แบบ Speed Dial สไตล์ M3 Expressive",
                        description = "รวมปุ่ม FAB คู่ในคลังภาพเป็นปุ่มกล้องขนาดกะทัดรัดปุ่มเดียวที่เปลี่ยนรูปทรงและสีเป็นไอคอนปิดเมื่อแตะ พร้อมกางตัวเลือกแนบรูปภาพและถ่ายภาพประจำวัน"
                    ),
                    LocalizedReleaseHighlight(
                        title = "ส่วนสรุปความเป็นส่วนตัวแบบพับได้และหน้าต่างคำชี้แจง",
                        description = "เพิ่มกล่องสรุปความเป็นส่วนตัวและปรัชญาแบบขยายได้ในการตั้งค่า คู่กับหน้าต่างคำชี้แจงข้อกำหนด Solo Vibecoder และอธิปไตยข้อมูลออฟไลน์ฉบับเต็ม"
                    )
                ),
                architecturalSummary = "พื้นที่เก็บภาพส่วนตัวแซนด์บ็อกซ์ฮาร์ดแวร์ • เครื่องยนต์ล็อกหมุดหมาย 7 วัน • SQLite Room ออฟไลน์ 100% • การออกแบบ M3 Expressive"
            ),
            LocalizedReleaseStrings(
                version = "v1.2",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "ไอคอนกัญชาอย่างเป็นทางการ การนำทางลื่นไหลแบบเด้งสปริง และปรับแต่งแบบฟอร์ม",
                date = "ตุลาคม 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "ไอคอนกัญชาจาก Google Fonts อย่างเป็นทางการ",
                        description = "ไอคอนเวกเตอร์ Material Symbols Outlined แบบเนทีฟที่ผ่านการตรวจสอบสำหรับ Minimal และ Themed Icons บน Android 13+"
                    ),
                    LocalizedReleaseHighlight(
                        title = "แถบเมนูล่างลื่นไหลแบบเด้งสปริง",
                        description = "ฟิสิกส์การเด้งแบบสปริงที่ฉับไวพร้อมแอนิเมชันขยายเล็กน้อยและตัวบ่งชี้เลื่อนเนียนตา จัดระเบียบเป็น 4 แท็บที่จับถนัดมือ"
                    ),
                    LocalizedReleaseHighlight(
                        title = "ปุ่ม Floating Action Button ยกลอย",
                        description = "ปุ่มเพิ่มต้นไม้ในหน้าต้นไม้และปุ่มแนบรูปภาพในคลังภาพลอยสูงจากแถบนำทางด้านล่าง 96.dp โดยไม่ชนกัน"
                    ),
                    LocalizedReleaseHighlight(
                        title = "ปรับแต่งแบบฟอร์มโปรไฟล์สายพันธุ์ใหม่",
                        description = "ตารางระยะการเติบโต 2x2 ป้องกันตัวหนังสือบีบอัด ปุ่มสลับ A.M./P.M. สำหรับเวลาเปิดไฟ ป้ายบันทึกและกลยุทธ์ที่เรียบง่าย และปุ่มขอบมนเต็มรูปแบบ"
                    ),
                    LocalizedReleaseHighlight(
                        title = "รวมประวัติการเปลี่ยนแปลงไว้ในการตั้งค่า",
                        description = "ย้ายบันทึกประจำรุ่นและประวัติการเปลี่ยนแปลงมาไว้ในการตั้งค่าพร้อมตัวอย่างแบบพับได้และหน้าต่างดูประวัติทั้งหมด"
                    ),
                    LocalizedReleaseHighlight(
                        title = "ระบบแจ้งเตือนและการบันทึกธีมถาวร",
                        description = "ไอคอนแจ้งเตือนเวกเตอร์เฉพาะ ช่องแจ้งเตือนความสำคัญสูง และการบันทึกค่าสี Monet รวมถึงโหมดมืด/สว่างใน SharedPreferences"
                    )
                ),
                architecturalSummary = "ฐานข้อมูล SQLite Room ออฟไลน์ 100% • การออกแบบ Material 3 Expressive • ไร้การพึ่งพาภายนอก"
            ),
            LocalizedReleaseStrings(
                version = "v1.0",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "เปิดตัวเวอร์ชันใช้งานจริงและ UI แบบ Expressive",
                date = "ตุลาคม 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "คลังภาพพัฒนาการแบบโต้ตอบ",
                        description = "ถ่ายหรือแนบภาพทรงพุ่มพร้อมระบบป้องกันการบันทึก และปลดล็อกการเปรียบเทียบการเติบโตก่อน/หลังทุก 7 วัน"
                    ),
                    LocalizedReleaseHighlight(
                        title = "HUD รอบแสงซิงค์นาฬิการะบบ",
                        description = "มาตรวัดนับถอยหลังเรียลไทม์สำหรับช่วงแสง 18/6, 12/12 และ 20/4 พร้อมปุ่มเริ่ม พัก และรีเซ็ตที่ใช้งานง่าย"
                    ),
                    LocalizedReleaseHighlight(
                        title = "เมทริกซ์ฮีตแมปการดูแลแบบ GitHub",
                        description = "ตารางกิจกรรม 16 สัปดาห์ รายเดือน และรายปี บันทึกการรดน้ำ พ่นหมอก และให้ปุ๋ยประจำวัน"
                    ),
                    LocalizedReleaseHighlight(
                        title = "ตัวส่งออกรายงานข้อความแบบออฟไลน์",
                        description = "สร้างและแชร์บันทึกการปลูกแบบข้อความธรรมดา (.txt) ที่สะอาดตาโดยไม่ต้องใช้บัญชีคลาวด์หรือตัวติดตาม"
                    )
                ),
                architecturalSummary = "ฐานข้อมูล Room บนอุปกรณ์ 100% • ไร้การพึ่งพาคลาวด์ • การออกแบบ Material 3 Expressive"
            ),
            LocalizedReleaseStrings(
                version = "v0.9",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "เครื่องยนต์ช่วงแสงและการแจ้งเตือนอัจฉริยะ",
                date = "ตุลาคม 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "พรีเซ็ตช่วงแสงสำหรับกัญชา",
                        description = "ตารางตั้งค่าล่วงหน้าสำหรับต้นกล้า ทำใบ (18/6) ออกดอก (12/12) และออโต้ฟลาวเวอร์ (20/4)"
                    ),
                    LocalizedReleaseHighlight(
                        title = "นาฬิกาปลุกในเครื่องที่แม่นยำ",
                        description = "การแจ้งเตือนบนอุปกรณ์สำหรับตารางรดน้ำและการสลับช่วงแสงโดยไม่ต้องเชื่อมต่ออินเทอร์เน็ต"
                    )
                ),
                architecturalSummary = "ซิงโครไนซ์กับนาฬิการะบบ Android เพื่อการติดตามเบื้องหลังที่เสถียร"
            ),
            LocalizedReleaseStrings(
                version = "v0.8",
                badgeKind = ReleaseBadgeKind.FOUNDATION,
                releaseTitle = "โครงสร้างหลักและธีม Monet",
                date = "ตุลาคม 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "โครงร่างแถบเมนูล่างลอยตัว",
                        description = "แถบนำทางลอยตัวยกระดับที่ช่วยให้หน้าจอโปร่งและใช้งานมือเดียวได้สะดวก"
                    ),
                    LocalizedReleaseHighlight(
                        title = "สีไดนามิกและโหมดมืด",
                        description = "รองรับโหมดมืด โหมดสว่าง และการดึงสีไดนามิกจากวอลเปเปอร์ Android 12+ อย่างเต็มรูปแบบ"
                    )
                ),
                architecturalSummary = "ปลอดการไล่เฉดสีโดยสิ้นเชิง • พื้นผิวเรียบคอนทราสต์สูง • ตัวอักษร Material 3 สะอาดตา"
            )
        )
    )
}
