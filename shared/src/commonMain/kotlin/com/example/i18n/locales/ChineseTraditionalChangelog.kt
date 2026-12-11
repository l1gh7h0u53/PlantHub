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
 * ChineseTraditional release history bundle lazily loaded when opening the changelog screen.
 *
 * Yes, even the historical release notes are translated across 28 languages because
 * half-measures stopped being an option three milestones ago.
 */
val ChineseTraditionalChangelog: ChangelogStrings by lazy {
    ChangelogStrings(
        screenTitle = "版本發行說明",
        screenSubtitle = "PlantHub 的最新功能與改進",
        dialogTitle = "版本日誌",
        dialogSubtitle = "版本歷史與架構升級",
        closeButton = "關閉版本日誌",
        architectureHeader = "架構",
        statusCurrent = "目前版本",
        statusStable = "穩定版",
        statusFoundation = "基礎架構",
        releases = listOf(
            LocalizedReleaseStrings(
                version = "v2.0.1",
                badgeKind = ReleaseBadgeKind.CURRENT,
                releaseTitle = "自動平板與摺疊螢幕自適應模式、鉸鏈安全雙欄與多欄介面打磨",
                date = "2026 年 12 月",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "零開關自適應斷點與摺疊姿態引擎",
                        description = "新增結合 Jetpack WindowManager WindowInfoTracker 的共用容器感知 AdaptiveWindowSpec 引擎，無需任何手動切換即可自動啟用 Compact、Medium (>= 600dp)、Expanded (>= 840dp)、Book 與 Tabletop 版面。"
                    ),
                    LocalizedReleaseHighlight(
                        title = "植栽艦隊與即時光照追蹤器並排雙欄",
                        description = "在 Expanded 平板與 Book 摺疊螢幕上將植栽艦隊與即時光照追蹤器並排呈現，於雙欄模式隱藏重複的選擇膠囊，為 Medium 加入雙欄列並在 Tabletop 摺疊處俐落上下分隔。"
                    ),
                    LocalizedReleaseHighlight(
                        title = "多欄相片保險庫、雙欄設定與語言網格",
                        description = "將相片保險庫升級為附帶 Expanded 側邊分析的響應式 2 欄與 3 欄網格，將設定頁面整理為均衡雙欄，並加寬語言選擇網格與 Lightbox 顯示範圍。"
                    ),
                    LocalizedReleaseHighlight(
                        title = "鉸鏈安全導覽、RTL 鏡像翻轉與膠囊換行",
                        description = "加寬懸浮底欄並支援跨直向摺痕分拆標籤頁，於 RTL 模式自動翻轉實體 Book 起始與結束窗格，為窄寬膠囊群組加入 FlowRow 後備排版，並讓導覽與生物辨識鎖避開摺痕。"
                    ),
                    LocalizedReleaseHighlight(
                        title = "自適應錯誤修復與驗證測試套件",
                        description = "修復 AdaptiveWindowSpec 姿態屬性不相符、設定頁面區塊 Lambda 作用域及 Book 鉸鏈標籤間距問題，並在 AdaptiveLayoutSpecTest 補齊 Robolectric 與單元測試。"
                    )
                ),
                architecturalSummary = "KMP AdaptiveWindowSpec • WindowInfoTracker Book 與 Tabletop • 艦隊與追蹤並排 • 多欄保險庫與設定 • RTL 鉸鏈翻轉 • 版本 2.0.1"
            ),
            LocalizedReleaseStrings(
                version = "v2.0.0",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "28 種語言在地化、真 RTL 排版、生物辨識保險庫鎖與靈動膠囊升級",
                date = "2026 年 12 月",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "完整 28 種語言在地化套件",
                        description = "全介面、通知、即時狀態晶片、導覽、隱私聲明與更新日誌全面支援 28 語言，具備裝置語系自動偵測、依目前語言排序與 0–9 在地日期數字格式。"
                    ),
                    LocalizedReleaseHighlight(
                        title = "端對端真 RTL 與連筆字型防護",
                        description = "提供阿拉伯語與波斯語即時 RTL 排版與系統同步、鏡像光週期儀表與相簿圖表、Bidi 混排隔離、零字距防斷裂與統一播放圖示方向。"
                    ),
                    LocalizedReleaseHighlight(
                        title = "生物辨識應用程式與相片保險庫鎖",
                        description = "透過指紋、臉部解鎖或裝置密碼保護相片保險庫與整個應用程式，支援背景自動上鎖與 FLAG_SECURE 防截圖遮罩。"
                    ),
                    LocalizedReleaseHighlight(
                        title = "無外框彈跳膠囊設定選項",
                        description = "將主題、Monet、提醒與即時晶片升級為具備彈簧回彈與色彩漸變的完整膠囊切換鈕，並移除外層邊框讓設定頁面更俐落。"
                    ),
                    LocalizedReleaseHighlight(
                        title = "穩定版精簡與自動權限提示",
                        description = "移除 Beta 測試提醒與初始範例植栽，全新安裝維持乾淨空白並引導新增首株植物；啟用提醒時自動請求通知權限。"
                    ),
                    LocalizedReleaseHighlight(
                        title = "錯誤修復、文件注釋與低調彩蛋",
                        description = "修復協程與資料庫關閉競態及 RTL 圖表點擊判定，補充完整程式碼說明，並在角落悄悄藏入幾項未公開的小秘密。"
                    )
                ),
                architecturalSummary = "28 語言 KMP 在地化 • 真 RTL 與 Bidi • 生物辨識與 FLAG_SECURE • 無外框 M3 膠囊 • 潔淨初始安裝 • 版本 2.0.0"
            ),
            LocalizedReleaseStrings(
                version = "v1.9.0",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "緊急植物編輯、全堆疊引擎效能優化與穩定性打磨",
                date = "2026年11月",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "追蹤器內緊急植物編輯",
                        description = "將追蹤器中的分享按鈕替換為精簡的兩步式 Material 3 Expressive 確認流程，讓您在不清除現有養護紀錄與照片的情況下修改植物名稱、品系與天數計數器。"
                    ),
                    LocalizedReleaseHighlight(
                        title = "SQLite WAL 與批次還原交易",
                        description = "為 Room 啟用 SQLite Write-Ahead Logging 與記憶體暫存區，將 JSON/CSV/ZIP 還原寫入整合進單一原子交易，並將自動備份改為 .tmp 暫存檔案寫入。"
                    ),
                    LocalizedReleaseHighlight(
                        title = "零浪費光週期計時器與隔離 UI",
                        description = "依需求啟動 1 秒計時器使閒置花園零協程喚醒，清理記憶體相位計算，修正背景服務偏好同步並隔離 LivePhotoperiodSection 重組。"
                    ),
                    LocalizedReleaseHighlight(
                        title = "背景執行緒 I/O 與降採樣照片庫",
                        description = "將照片匯入、檔案可用性檢查、防抖備份與匯出/匯入串流移至背景排程器，同時限制照片庫與分析縮圖的解碼尺寸。"
                    ),
                    LocalizedReleaseHighlight(
                        title = "快取格式化器、有界熱力圖與圖表緩衝區",
                        description = "導入 ThreadLocal 日期/日曆格式化器（iOS 快取 NSDateFormatter）、視窗有界熱力圖計算與鍵控單元格，並在儀表板與圖表中重用 Canvas Path 緩衝區。"
                    ),
                    LocalizedReleaseHighlight(
                        title = "當機修正與低調的底層精修",
                        description = "修正了設定頁 FlowRow NoSuchMethodError 當機問題、優化版面細節，並悄悄在底層藏入一個隨系統狀態而動的小型視覺祕密供細心玩家探索。"
                    )
                ),
                architecturalSummary = "追蹤器緊急編輯 • SQLite WAL 與批次 Room 交易 • 需求驅動計時器 • Coil 降採樣解碼 • 快取格式化器 • 應用程式版本 1.9.0"
            ),
            LocalizedReleaseStrings(
                version = "v1.8.0",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "技術邏輯架構、安全稽核認證、開源授權與引擎最佳化",
                date = "2026年10月",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Kotlin Multiplatform (KMP) 與 Compose Multiplatform 核心",
                        description = "將 Room SQLite 資料庫（含 BundledSQLiteDriver）、領域模型、光週期引擎、熱力圖計算機、主題權杖與共享 CMP UI 元件遷移至面向 Android、Desktop JVM 與 iOS 的 :shared 模組。"
                    ),
                    LocalizedReleaseHighlight(
                        title = "重新設計功能導覽與無衝突對齊",
                        description = "以清晰條列卡片與簡易指南/技術細節區段重寫功能導覽，並在設定與照片庫頁首新增彈性權重邊界。"
                    ),
                    LocalizedReleaseHighlight(
                        title = "完整技術邏輯與內嵌架構註解",
                        description = "在所有 Room DAO、AppDatabase、LightCycleEngine 與 PlantViewModel 補充詳盡 KDoc，說明 24 小時循環模數計時器、飄移補償與 O(1) 查詢。"
                    ),
                    LocalizedReleaseHighlight(
                        title = "100% 離線隔離安全驗證與 MIT 授權",
                        description = "經嚴格安全稽核確認零網路權限、零外部遙測或密鑰外洩、嚴格本機隔離，並正式採用 MIT 開源授權。"
                    ),
                    LocalizedReleaseHighlight(
                        title = "高對比深色模式與 Monet 對比度保障",
                        description = "在照片庫里程碑鎖定橫幅與生長階段採用實心亮容器配深色文字（#261900 / #00210B），並提升未選取分頁的亮度。"
                    )
                ),
                architecturalSummary = "Kotlin Multiplatform (:shared) • Room KMP & BundledSQLiteDriver • 條列導覽 • 技術邏輯文件 • Monet AAA 對比 • 版本 1.8.0"
            ),
            LocalizedReleaseStrings(
                version = "v1.7",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "互動式導覽、可摺疊匯出/匯入中心、操作人體工學與高對比系統",
                date = "2026年10月",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "原圖畫質照片庫與資料庫 ZIP 備份包",
                        description = "將完整栽培資料庫連同未壓縮、原始解析度的里程碑照片匯出並還原為可攜式 .zip 檔案。"
                    ),
                    LocalizedReleaseHighlight(
                        title = "通用 CSV 自動偵測與強韌匯入",
                        description = "自動辨識無區段標記的獨立 CSV 表格，正規化各種欄名並自動連結主品種避免遺漏資料。"
                    ),
                    LocalizedReleaseHighlight(
                        title = "互動式首次啟動導覽輪播",
                        description = "逐步介紹光週期、養護帳本、照片庫與備份可攜性，隨時可從設定重播。"
                    ),
                    LocalizedReleaseHighlight(
                        title = "清爽的空白花園初始狀態",
                        description = "移除首次啟動自動載入範例植物，改以置中的「新增第一株植物」引導開始。"
                    ),
                    LocalizedReleaseHighlight(
                        title = "設定頁可摺疊匯出/匯入中心",
                        description = "將手動匯出、完整 ZIP 備份與還原集中於單一可展開的動畫卡片中。"
                    ),
                    LocalizedReleaseHighlight(
                        title = "新品種檔案介面精修",
                        description = "依字母排列的植物圖示、分段式 M3 Expressive 介質彈出清單與紅色膠囊取消按鈕。"
                    ),
                    LocalizedReleaseHighlight(
                        title = "深色模式與 Monet 可讀性全面升級",
                        description = "提高懸浮底部選單列、照片庫卡片與階段變更對話方塊的文字對比度。"
                    )
                ),
                architecturalSummary = "獨立 ZIP 照片封裝 • 多表 CSV 自動偵測 • 互動導覽 • 空白初始花園 • 可摺疊匯出中心 • 高對比主題"
            ),
            LocalizedReleaseStrings(
                version = "v1.6.1",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "完整 JSON 與多表 CSV 栽培帳本匯入引擎",
                date = "2026年10月",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "設定頁成對手動匯入操作列",
                        description = "在匯出控制項下方加入全圓角膠囊造型的「匯入 JSON」與「匯入 CSV」按鈕。"
                    ),
                    LocalizedReleaseHighlight(
                        title = "通用多表 CSV 自動偵測",
                        description = "自動識別 # TABLE: PLANTS、CARE_LOGS、PHOTOS、REMINDER_SETTINGS 及單一植物 CSV。"
                    ),
                    LocalizedReleaseHighlight(
                        title = "多架構鍵名與包裝物件匯入",
                        description = "透明支援 careLogs/logs、photos/photoEntries 等多種 JSON 備份鍵名結構。"
                    ),
                    LocalizedReleaseHighlight(
                        title = "外鍵自動連結主品種",
                        description = "將未連結的舊植物 ID 自動對應至第一個還原品種，避免 SQLite 外鍵限制失敗。"
                    ),
                    LocalizedReleaseHighlight(
                        title = "具恢復力的植物照片預留卡片",
                        description = "即使本機圖檔遺失，里程碑條目仍能顯示包含天數、階段、株高與觀察備註的植物卡片。"
                    ),
                    LocalizedReleaseHighlight(
                        title = "匯入前安全預覽與確認視窗",
                        description = "在覆蓋目前資料前先檢視精確的品種、紀錄、照片與提醒數量。"
                    ),
                    LocalizedReleaseHighlight(
                        title = "匯入後立即展開完整時間軸",
                        description = "匯入完成後自動切換為完整歷史模式，讓所有歷史紀錄立即可見。"
                    )
                ),
                architecturalSummary = "完整 JSON/CSV 匯入 • SAF 文件選擇器 • 自動 ID 重對應 • 照片預留卡片"
            ),
            LocalizedReleaseStrings(
                version = "v1.6",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "M3 Expressive 描邊連結群組、背景計時服務與圓潤植物美學",
                date = "2026年10月",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "M3 Expressive 描邊連結按鈕群組",
                        description = "遵循官方規範打造含外框、內部分隔線與按壓/選取形變動畫的連結按鈕群組。"
                    ),
                    LocalizedReleaseHighlight(
                        title = "持續運作即時狀態膠囊背景服務",
                        description = "透過 LightCycleTickerService 讓應用程式關閉時狀態列與鎖定畫面倒數仍持續更新。"
                    ),
                    LocalizedReleaseHighlight(
                        title = "統一設定頁連結按鈕群組",
                        description = "將 48 小時養護提醒與即時倒數膠囊開關整合為一致的連結按鈕群組。"
                    ),
                    LocalizedReleaseHighlight(
                        title = "精簡生長階段切換對話方塊",
                        description = "以單行膠囊選項搭配鄰近光週期徽章，消除多餘水平留白。"
                    ),
                    LocalizedReleaseHighlight(
                        title = "簡化栽培養護選項",
                        description = "快速養護磚改用更緊湊的尺寸與全圓角膠囊輪廓，操作更順手。"
                    ),
                    LocalizedReleaseHighlight(
                        title = "全面圓角化對話方塊與紀錄清單",
                        description = "今日養護項目、照片庫輸入框與所有確認/取消按鈕均全面套用 CircleShape 風格。"
                    )
                ),
                architecturalSummary = "M3 Expressive 描邊群組 • LightCycleTickerService • 全圓角視窗與膠囊按鈕"
            ),
            LocalizedReleaseStrings(
                version = "v1.5",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "Android 16 波浪進度通知與背景精準鬧鐘相位切換",
                date = "2026年10月",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Android 16 通知波浪進度樣式",
                        description = "整合官方 Android 16 Notification.ProgressStyle 與分段進度，並為舊版本提供標準進度回退。"
                    ),
                    LocalizedReleaseHighlight(
                        title = "Material 3 Expressive 連結按鈕群組",
                        description = "將主題模式與 Monet 動態色彩升級為具備互動彈簧形變物理效果的連結群組。"
                    ),
                    LocalizedReleaseHighlight(
                        title = "追蹤器與控制項全面圓角美學",
                        description = "快速養護、計時器控制與活動矩陣檢視標籤均採用柔和的膠囊造型。"
                    ),
                    LocalizedReleaseHighlight(
                        title = "日/月圖示與即時倒數狀態膠囊",
                        description = "狀態膠囊以太陽與月亮圖示呈現亮/滅期，搭配即時跳動的倒數計時。"
                    ),
                    LocalizedReleaseHighlight(
                        title = "背景 AlarmManager 精準切換",
                        description = "LightCycleAlarmReceiver 在階段邊界精準觸發切換，避免出現負數計時。"
                    ),
                    LocalizedReleaseHighlight(
                        title = "精簡單行提醒通知",
                        description = "將 48 小時澆水提醒與維護警報精簡為單行清楚版面。"
                    )
                ),
                architecturalSummary = "Android 16 ProgressStyle • M3 連結群組 • 日/月即時膠囊 • Exact AlarmManager"
            ),
            LocalizedReleaseStrings(
                version = "v1.4",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "即時狀態膠囊、完整 DB 匯出、維護自動暫停與階段切換器",
                date = "2026年10月",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "即時更新通知與狀態列膠囊",
                        description = "Android 16 置頂即時通知於鎖定畫面與狀態列顯示剩餘光週期時間與下次切換時刻。"
                    ),
                    LocalizedReleaseHighlight(
                        title = "Room 資料庫 JSON 與 CSV 匯出",
                        description = "透過 Android SAF 選擇資料夾安全匯出所有栽培資料。"
                    ),
                    LocalizedReleaseHighlight(
                        title = "光週期自動維護暫停與恢復",
                        description = "暗期結束自動暫停以利植物照護，並在啟動下一日前顯示確認對話方塊。"
                    ),
                    LocalizedReleaseHighlight(
                        title = "每兩日 48 小時澆水提醒",
                        description = "距離上次澆水或施肥超過 48 小時即發送可自由切換的本地通知。"
                    ),
                    LocalizedReleaseHighlight(
                        title = "追蹤器當日限定時間軸",
                        description = "預設僅顯示今日操作以維持畫面整潔，並可一鍵切換為全部歷史。"
                    ),
                    LocalizedReleaseHighlight(
                        title = "生長階段確認對話方塊",
                        description = "移除卡片上的快捷標籤，改用確認視窗防止誤改植物階段。"
                    ),
                    LocalizedReleaseHighlight(
                        title = "混合式介質選擇器",
                        description = "提供標準介質下拉清單同時支援自訂文字輸入。"
                    ),
                    LocalizedReleaseHighlight(
                        title = "自適應 Material 3 時間選擇器",
                        description = "將亮燈時間輸入升級為響應式 M3 TimePicker 對話方塊。"
                    ),
                    LocalizedReleaseHighlight(
                        title = "照片庫互動式經過天數曲線",
                        description = "可展開的分析卡片繪製自首張照片以來的累計天數並支援節點預覽。"
                    )
                ),
                architecturalSummary = "Android 16 即時更新 • SAF JSON/CSV 匯出 • 維護暫停引擎 • 48小時提醒"
            ),
            LocalizedReleaseStrings(
                version = "v1.3",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "私密相機沙盒、7 天里程碑鎖定與 M3 Expressive 改版",
                date = "2026年10月",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "私密相機沙盒儲存空間",
                        description = "相機拍攝的照片僅儲存在應用程式內部私人空間，不混入手機公開相簿。"
                    ),
                    LocalizedReleaseHighlight(
                        title = "自動 Room 照片登錄",
                        description = "拍照或匯入的照片自動依日期、品種、階段、天數與株高建檔。"
                    ),
                    LocalizedReleaseHighlight(
                        title = "7 天里程碑鎖定與比較",
                        description = "第 1 週顯示每日照片，之後聚焦於每 7 天間隔節點（第 1、7、14、21 天...）。"
                    ),
                    LocalizedReleaseHighlight(
                        title = "M3 Expressive 設定與照片庫重新設計",
                        description = "改進色調徽章、離線狀態標示與 Monet 動態色彩命名。"
                    ),
                    LocalizedReleaseHighlight(
                        title = "更新時保留植物資料",
                        description = "使用者品種在更新版本後持續保存在本機資料表而不被重置。"
                    ),
                    LocalizedReleaseHighlight(
                        title = "快速撥號相機懸浮按鈕",
                        description = "單一相機按鈕點擊後滑順展開附加照片與拍攝選項。"
                    ),
                    LocalizedReleaseHighlight(
                        title = "隱私重點摺疊欄與揭露視窗",
                        description = "設定頁提供可展開的隱私重點與完整開發者聲明。"
                    )
                ),
                architecturalSummary = "硬體沙盒照片儲存 • 7天鎖定引擎 • 100% 離線 Room SQLite • M3 Expressive"
            ),
            LocalizedReleaseStrings(
                version = "v1.2",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "官方大麻圖示、彈跳導覽列與表單精修",
                date = "2026年10月",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "官方 Google Fonts 向量圖示",
                        description = "支援 Android 13+ 主題圖示的原生 Material Symbols 向量圖。"
                    ),
                    LocalizedReleaseHighlight(
                        title = "流暢彈跳底部選單列",
                        description = "具彈簧物理動效的 4 分頁導覽列。"
                    ),
                    LocalizedReleaseHighlight(
                        title = "抬升懸浮操作按鈕",
                        description = "將懸浮按鈕安置於導覽列上方 96.dp 處避免重疊。"
                    ),
                    LocalizedReleaseHighlight(
                        title = "新品種表單細節優化",
                        description = "2x2 階段網格、簡化標籤與全圓角按鈕。"
                    ),
                    LocalizedReleaseHighlight(
                        title = "設定內整合更新日誌",
                        description = "於設定頁面內提供可展開的版本紀錄與完整歷史視窗。"
                    ),
                    LocalizedReleaseHighlight(
                        title = "通知引擎與主題持久化",
                        description = "專用向量通知圖示、高優先權頻道與 SharedPreferences 主題記憶。"
                    )
                ),
                architecturalSummary = "100% 離線 SQLite Room • Material 3 Expressive • 零外部相依"
            ),
            LocalizedReleaseStrings(
                version = "v1.0",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "正式上線與表現力介面",
                date = "2026年10月",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "互動式成長照片庫",
                        description = "拍攝或附加冠層照片並解鎖 7 天前後生長對比。"
                    ),
                    LocalizedReleaseHighlight(
                        title = "系統時鐘光週期儀表板",
                        description = "支援 18/6、12/12 與 20/4 光週期的即時倒數與控制按鈕。"
                    ),
                    LocalizedReleaseHighlight(
                        title = "GitHub 風格養護熱力圖",
                        description = "16 週、月度與年度澆水及施肥紀錄視覺化矩陣。"
                    ),
                    LocalizedReleaseHighlight(
                        title = "離線純文字報告匯出",
                        description = "免帳號即可產生乾淨的 .txt 栽培紀錄。"
                    )
                ),
                architecturalSummary = "100% 裝置本機 Room 資料庫 • 零雲端相依 • Material 3 Expressive"
            ),
            LocalizedReleaseStrings(
                version = "v0.9",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "光週期引擎與智慧提醒",
                date = "2026年10月",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "生長週期預設範本",
                        description = "內建幼苗、生長期 (18/6)、開花期 (12/12) 與自動開花 (20/4) 方案。"
                    ),
                    LocalizedReleaseHighlight(
                        title = "精準本機鬧鐘",
                        description = "無需網際網路即可接收澆水與光照切換通知。"
                    )
                ),
                architecturalSummary = "與 Android 系統時鐘同步，確保穩健的背景追蹤。"
            ),
            LocalizedReleaseStrings(
                version = "v0.8",
                badgeKind = ReleaseBadgeKind.FOUNDATION,
                releaseTitle = "核心基礎與 Monet 主題",
                date = "2026年10月",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "懸浮底部選單框架",
                        description = "適合單手操作的簡潔高舉導覽列。"
                    ),
                    LocalizedReleaseHighlight(
                        title = "動態色彩與深色模式",
                        description = "完整支援深色模式、淺色模式與 Android 12+ 桌布動態取色。"
                    )
                ),
                architecturalSummary = "零漸層設計 • 高對比平面表面 • 簡潔 Material 3 字體排版。"
            )
        )
    )
}
