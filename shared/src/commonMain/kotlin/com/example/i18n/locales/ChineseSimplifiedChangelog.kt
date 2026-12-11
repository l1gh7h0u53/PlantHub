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
 * ChineseSimplified release history bundle lazily loaded when opening the changelog screen.
 *
 * Yes, even the historical release notes are translated across 28 languages because
 * half-measures stopped being an option three milestones ago.
 */
val ChineseSimplifiedChangelog: ChangelogStrings by lazy {
    ChangelogStrings(
        screenTitle = "发行说明",
        screenSubtitle = "PlantHub 的新增功能与改进",
        dialogTitle = "版本更新日志",
        dialogSubtitle = "版本历史与架构升级",
        closeButton = "关闭日志",
        architectureHeader = "架构",
        statusCurrent = "当前版本",
        statusStable = "稳定版",
        statusFoundation = "基础架构",
        releases = listOf(
            LocalizedReleaseStrings(
                version = "v2.0.1",
                badgeKind = ReleaseBadgeKind.CURRENT,
                releaseTitle = "自动平板与折叠屏自适应模式、铰链安全分栏及多列界面打磨",
                date = "2026 年 12 月",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "零开关自适应断点与折叠姿态引擎",
                        description = "新增结合 Jetpack WindowManager WindowInfoTracker 的共享容器感知 AdaptiveWindowSpec 引擎，无需任何手动开关即可自动启用 Compact、Medium (>= 600dp)、Expanded (>= 840dp)、Book 与 Tabletop 布局。"
                    ),
                    LocalizedReleaseHighlight(
                        title = "植株舰队与实时光照追踪器并排分屏",
                        description = "在 Expanded 平板与 Book 折叠屏上实现植株舰队与实时光照追踪器并排联动，在双栏模式下隐藏重复选择胶囊，为 Medium 增加双列卡片并在 Tabletop 悬停折痕处上下自然拆分。"
                    ),
                    LocalizedReleaseHighlight(
                        title = "多列照片保险库、双列设置与语言网格",
                        description = "将照片保险库升级为带 Expanded 侧边分析的响应式 2 列与 3 列网格，将设置页排布为平衡双列，并加宽语言选择网格与 Lightbox 预览上限。"
                    ),
                    LocalizedReleaseHighlight(
                        title = "铰链安全导航、RTL 镜像翻转与胶囊换行",
                        description = "加宽悬浮底栏并支持跨纵向折痕分拆标签页，在 RTL 模式下自动翻转物理 Book 起始与结束分栏，为窄屏胶囊组提供 FlowRow 回退，并让引导页与生物识别锁避开折痕。"
                    ),
                    LocalizedReleaseHighlight(
                        title = "自适应修复与验证测试套件",
                        description = "修复 AdaptiveWindowSpec 姿态属性不匹配、设置页块级 Lambda 作用域及 Book 铰链标签间距问题，并在 AdaptiveLayoutSpecTest 中补充了 Robolectric 与单元测试。"
                    )
                ),
                architecturalSummary = "KMP AdaptiveWindowSpec • WindowInfoTracker Book 与 Tabletop • 舰队与追踪并排 • 多列保险库与设置 • RTL 铰链翻转 • 应用版本 2.0.1"
            ),
            LocalizedReleaseStrings(
                version = "v2.0.0",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "28 种语言全球化、真 RTL 布局、生物识别保险库锁与灵动胶囊升级",
                date = "2026 年 12 月",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "全套 28 种语言本地化",
                        description = "覆盖全部界面、通知、实时状态芯片、导览、隐私声明与更新日志，支持系统语言自动匹配、按当前语言排序及 0–9 本地化日期数字格式。"
                    ),
                    LocalizedReleaseHighlight(
                        title = "端到端真 RTL 与连笔字体保护",
                        description = "为阿拉伯语与波斯语实现实时 RTL 布局与系统同步、镜像光周期仪表与相册曲线、Bidi 混排隔离、零字距连笔保护及统一播放图标方向。"
                    ),
                    LocalizedReleaseHighlight(
                        title = "生物识别应用锁与照片保险库保护",
                        description = "通过指纹、面部解锁或设备凭据锁定照片保险库与整个应用，支持后台自动锁定及 FLAG_SECURE 防截屏保护。"
                    ),
                    LocalizedReleaseHighlight(
                        title = "无外框弹跳胶囊设置控件",
                        description = "将主题、Monet、提醒与实时芯片选项升级为具备弹簧回弹与色彩渐变的完整胶囊按钮，并移除外层边框使设置页更清爽。"
                    ),
                    LocalizedReleaseHighlight(
                        title = "正式版精简与自动权限请求",
                        description = "移除 Beta 测试提醒与预设示例植株，全新安装保持空白并引导添加第一株植物；开启提醒或实时芯片时自动申请通知权限。"
                    ),
                    LocalizedReleaseHighlight(
                        title = "缺陷修复、源码注释与隐藏彩蛋",
                        description = "修复协程与数据库关闭竞态及 RTL 图表点击定位问题，完善全库工程注释，并在角落悄悄藏入了几处未公开的小秘密。"
                    )
                ),
                architecturalSummary = "28 语言 KMP 本地化 • 真 RTL 与 Bidi • 生物识别与 FLAG_SECURE • 无边框 M3 胶囊 • 空白初始状态 • 应用版本 2.0.0"
            ),
            LocalizedReleaseStrings(
                version = "v1.9.0",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "紧急植物编辑、全栈引擎性能优化与稳定性打磨",
                date = "2026年11月",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "追踪器内紧急编辑植物",
                        description = "将追踪器的分享按钮替换为紧凑的两步式 Material 3 Expressive 确认流程，支持在不清空现有养护日志和照片的前提下修改植物名称、品系与天数计数器。"
                    ),
                    LocalizedReleaseHighlight(
                        title = "SQLite WAL 与批量恢复事务",
                        description = "为 Room 启用 SQLite Write-Ahead Logging 与内存临时存储，将 JSON/CSV/ZIP 恢复写入合入原子事务，并将自动备份升级为 .tmp 暂存写入。"
                    ),
                    LocalizedReleaseHighlight(
                        title = "零浪费光周期计时器与 UI 隔离",
                        description = "按需驱动 1 秒计时器，闲置花园零协程唤醒；清理内存相位计算，修复后台服务偏好同步并隔离 LivePhotoperiodSection 重组。"
                    ),
                    LocalizedReleaseHighlight(
                        title = "后台线程 I/O 与照片降采样解码",
                        description = "将照片导入、文件可用性检查、防抖备份及导出/导入流移至后台调度器，同时限制照片库与分析缩略图的解码尺寸。"
                    ),
                    LocalizedReleaseHighlight(
                        title = "缓存格式化器、有界热力图与图表缓冲",
                        description = "引入 ThreadLocal 日期/日历格式化器（iOS 缓存 NSDateFormatter）、窗口有界热力图计算与带键单元格，以及仪表盘和图表复用 Canvas Path 缓冲。"
                    ),
                    LocalizedReleaseHighlight(
                        title = "崩溃修复与低调的底层打磨",
                        description = "修复了设置页 FlowRow NoSuchMethodError 崩溃，优化了页面排版细节，并悄悄在底层藏入了一个随系统状态悄然触发的小视觉彩蛋。"
                    )
                ),
                architecturalSummary = "追踪器紧急编辑 • SQLite WAL 与批量 Room 事务 • 按需计时器 • Coil 降采样解码 • 缓存格式化器 • 应用版本 1.9.0"
            ),
            LocalizedReleaseStrings(
                version = "v1.8.0",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "技术逻辑架构、安全审计认证、开源许可与引擎优化",
                date = "2026年10月",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Kotlin Multiplatform (KMP) 与 Compose Multiplatform 核心",
                        description = "将 Room SQLite 数据库（含 BundledSQLiteDriver）、领域模型、光周期引擎、热力图计算器、主题令牌及共享 CMP UI 组件迁入面向 Android、Desktop JVM 与 iOS 的 :shared 模块。"
                    ),
                    LocalizedReleaseHighlight(
                        title = "重塑功能导览与无冲突对齐",
                        description = "使用直观条目卡片与简明指南/技术细节分页重写功能导览，并在设置与照片库页头添加弹性权重边界。"
                    ),
                    LocalizedReleaseHighlight(
                        title = "完整技术逻辑与内联架构注释",
                        description = "在全部 Room DAO、AppDatabase、LightCycleEngine 与 PlantViewModel 中补充详尽 KDoc，说明 24 小时循环模计时器、漂移补偿与 O(1) 查询。"
                    ),
                    LocalizedReleaseHighlight(
                        title = "100% 离线隔离安全验证与 MIT 协议",
                        description = "经严格清单与安全审计确认零网络权限、零外部遥测或密钥泄漏，并正式采用 MIT 开源许可证。"
                    ),
                    LocalizedReleaseHighlight(
                        title = "高对比深色模式与 Monet 对比度保障",
                        description = "为照片库里程碑锁定横幅与生长阶段配备高亮容器和深色文字（#261900 / #00210B），并提升未选中标签页亮度。"
                    )
                ),
                architecturalSummary = "Kotlin Multiplatform (:shared) • Room KMP & BundledSQLiteDriver • 条目式导览 • 技术逻辑文档 • Monet AAA 对比度 • 版本 1.8.0"
            ),
            LocalizedReleaseStrings(
                version = "v1.7",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "交互式引导、可折叠导出/导入中心、表单体验与高对比度体系",
                date = "2026年10月",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "原图画质照片库与数据库 ZIP 备份包",
                        description = "将完整栽培数据库与未压缩的原图里程碑照片打包导出为便携式 .zip 归档并随时恢复。"
                    ),
                    LocalizedReleaseHighlight(
                        title = "通用 CSV 自动检测与强韧导入",
                        description = "自动识别无分段标记的独立 CSV 表格，规范化各种命名的表头并自动关联主品种。"
                    ),
                    LocalizedReleaseHighlight(
                        title = "首次启动交互式导览轮播",
                        description = "分步介绍光周期、养护台账、照片库与备份便携性，可随时在设置中重播。"
                    ),
                    LocalizedReleaseHighlight(
                        title = "清爽的空白花园初始状态",
                        description = "移除首次启动自动填充示例植物，改为居中的“添加第一株植物”引导。"
                    ),
                    LocalizedReleaseHighlight(
                        title = "设置中可折叠的导出/导入中心",
                        description = "将手动导出、ZIP 备份与恢复统一收纳入单个带动画的折叠卡片。"
                    ),
                    LocalizedReleaseHighlight(
                        title = "新建品种档案界面优化",
                        description = "按字母排序的植物图标、分段式 M3 Expressive 基质列表与红色胶囊取消按钮。"
                    ),
                    LocalizedReleaseHighlight(
                        title = "深色模式与 Monet 可读性全面增强",
                        description = "显著提高浮动底栏、照片库卡片和阶段切换弹窗的文字对比度。"
                    )
                ),
                architecturalSummary = "独立 ZIP 照片打包 • 多表 CSV 自动检测 • 交互式导览 • 清爽零状态 • 折叠导出中心 • 高对比主题"
            ),
            LocalizedReleaseStrings(
                version = "v1.6.1",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "完整 JSON 与多表 CSV 栽培台账导入引擎",
                date = "2026年10月",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "设置页成对手动导入操作行",
                        description = "在导出控件下方新增圆角胶囊样式的“导入 JSON”和“导入 CSV”按钮。"
                    ),
                    LocalizedReleaseHighlight(
                        title = "通用多表 CSV 解析器",
                        description = "自动识别 # TABLE: PLANTS、CARE_LOGS、PHOTOS、REMINDER_SETTINGS 及单表品种 CSV。"
                    ),
                    LocalizedReleaseHighlight(
                        title = "多架构键名与包装对象兼容",
                        description = "兼容 careLogs/logs、photos/photoEntries 等多种 JSON 备份结构。"
                    ),
                    LocalizedReleaseHighlight(
                        title = "外键自动关联主品种",
                        description = "将未关联的历史 ID 自动绑定至首个恢复的品种，避免 SQLite 外键冲突丢失记录。"
                    ),
                    LocalizedReleaseHighlight(
                        title = "缺失照片时的植物卡片占位",
                        description = "即使原图文件位于旧设备，里程碑卡片仍完整展示天数、生长阶段、株高和观察记录。"
                    ),
                    LocalizedReleaseHighlight(
                        title = "导入前安全预览确认弹窗",
                        description = "覆盖数据库前准确预览品种、日志、照片与提醒数量。"
                    ),
                    LocalizedReleaseHighlight(
                        title = "导入后立即展开完整时间线",
                        description = "导入完成后自动切换至全部历史视图，便于即时核对历史记录。"
                    )
                ),
                architecturalSummary = "完整 JSON/CSV 导入 • SAF 文件选择 • 自动 ID 重映射 • 植物卡片占位"
            ),
            LocalizedReleaseStrings(
                version = "v1.6",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "M3 Expressive 描边连体按钮组、后台计时服务与圆润植物美学",
                date = "2026年10月",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "M3 Expressive 描边连体按钮组",
                        description = "严格遵循规范的描边容器、内部分割线以及按压与选中时的形状变形动画。"
                    ),
                    LocalizedReleaseHighlight(
                        title = "持续更新的实时状态胶囊后台服务",
                        description = "通过 LightCycleTickerService 确保关闭应用后状态栏和锁屏倒计时仍持续刷新。"
                    ),
                    LocalizedReleaseHighlight(
                        title = "统一设置页连体按钮组",
                        description = "将 48 小时提醒与实时计时胶囊开关统一为连体按钮组样式。"
                    ),
                    LocalizedReleaseHighlight(
                        title = "紧凑生长阶段切换弹窗",
                        description = "单行胶囊选项搭配光周期小时徽章，消除多余空白。"
                    ),
                    LocalizedReleaseHighlight(
                        title = "精简栽培养护快捷选项",
                        description = "优化浇水、喷雾与施肥操作卡片尺寸，采用全圆角胶囊轮廓。"
                    ),
                    LocalizedReleaseHighlight(
                        title = "全面圆角化弹窗与记录列表",
                        description = "统一今日养护条目、照片库输入框与提交/取消按钮的 CircleShape 外观。"
                    )
                ),
                architecturalSummary = "M3 Expressive 描边组 • LightCycleTickerService • 全圆角弹窗与胶囊按钮"
            ),
            LocalizedReleaseStrings(
                version = "v1.5",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "Android 16 波浪进度通知与后台精确闹钟切换",
                date = "2026年10月",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Android 16 通知波浪进度样式",
                        description = "集成官方 Android 16 Notification.ProgressStyle，并为旧版 Android 提供标准进度回退。"
                    ),
                    LocalizedReleaseHighlight(
                        title = "Material 3 Expressive 连体按钮组",
                        description = "主题模式与 Monet 色彩升级为带弹簧形变物理效果的连体按钮组。"
                    ),
                    LocalizedReleaseHighlight(
                        title = "追踪器与控件全面圆角化",
                        description = "快捷养护、计时控制与热力图视图标签全部采用全圆角胶囊设计。"
                    ),
                    LocalizedReleaseHighlight(
                        title = "日/月图标与实时倒计时胶囊",
                        description = "状态胶囊分别使用太阳与月亮图标表示亮灭期，并附带实时倒计时。"
                    ),
                    LocalizedReleaseHighlight(
                        title = "后台 AlarmManager 相位切换",
                        description = "LightCycleAlarmReceiver 在边界精确触发切换，防止出现负数计时。"
                    ),
                    LocalizedReleaseHighlight(
                        title = "紧凑单行提醒通知",
                        description = "精简 48 小时浇水与维护通知，去除冗长文本，直达关键操作。"
                    )
                ),
                architecturalSummary = "Android 16 ProgressStyle • M3 连体组 • 日/月实时胶囊 • Exact AlarmManager"
            ),
            LocalizedReleaseStrings(
                version = "v1.4",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "实时状态胶囊、完整数据库导出、维护自动暂停与阶段切换器",
                date = "2026年10月",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "实时更新通知与状态栏胶囊",
                        description = "Android 16 置顶实时通知在锁屏与状态栏展示剩余光照倒计时。"
                    ),
                    LocalizedReleaseHighlight(
                        title = "Room 数据库 JSON 与 CSV 导出",
                        description = "通过系统 SAF 文件选择器安全导出植物、记录、照片及设置。"
                    ),
                    LocalizedReleaseHighlight(
                        title = "光照维护自动暂停与恢复确认",
                        description = "暗期结束后自动暂停周期以便养护，并弹出确认窗开启下一日。"
                    ),
                    LocalizedReleaseHighlight(
                        title = "每两日 48 小时浇水提醒",
                        description = "超过 48 小时未浇水或施肥时发出可自由开关的本地通知。"
                    ),
                    LocalizedReleaseHighlight(
                        title = "追踪器当日过滤时间线",
                        description = "默认仅展示今日养护操作以保持清爽，可一键切换查看全部历史。"
                    ),
                    LocalizedReleaseHighlight(
                        title = "成长阶段弹窗确认",
                        description = "移除卡片误触标签，改用交互式弹窗修改生长阶段。"
                    ),
                    LocalizedReleaseHighlight(
                        title = "混合式基质选择器",
                        description = "既支持从标准基质下拉选取，也支持自由输入自定义配方。"
                    ),
                    LocalizedReleaseHighlight(
                        title = "自适应 Material 3 时间选择器",
                        description = "升级亮灯时间输入为响应式 M3 TimePicker 对话框。"
                    ),
                    LocalizedReleaseHighlight(
                        title = "照片库交互式经过天数曲线",
                        description = "可展开的分析卡片以曲线图和缩略图气泡展示生长历程。"
                    )
                ),
                architecturalSummary = "Android 16 实时更新 • SAF JSON/CSV 导出 • 维护暂停引擎 • 48小时提醒"
            ),
            LocalizedReleaseStrings(
                version = "v1.3",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "私密相机沙盒、7 天里程碑锁定与 M3 Expressive 重构",
                date = "2026年10月",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "私密相机沙盒存储",
                        description = "拍摄照片仅保存于应用私有存储，绝不污染手机公共相册。"
                    ),
                    LocalizedReleaseHighlight(
                        title = "自动 Room 照片登记",
                        description = "拍照或选图自动绑定日期、品种 ID、阶段、天数与株高。"
                    ),
                    LocalizedReleaseHighlight(
                        title = "7 天里程碑锁定与对比",
                        description = "前 7 天每日展示，之后锁定中间天只聚焦第 1、7、14、21 天对比。"
                    ),
                    LocalizedReleaseHighlight(
                        title = "M3 Expressive 设置与照片库改版",
                        description = "重构色调徽章、离线状态指示并规范 Monet 动态取色命名。"
                    ),
                    LocalizedReleaseHighlight(
                        title = "应用更新数据保留",
                        description = "更新版本时完整保留用户自定义植物数据。"
                    ),
                    LocalizedReleaseHighlight(
                        title = "M3 Expressive 速拨相机悬浮按钮",
                        description = "单个相机按钮点击后平滑展开附加照片和每日拍照选项。"
                    ),
                    LocalizedReleaseHighlight(
                        title = "隐私要点折叠栏与完整声明弹窗",
                        description = "内置可展开的隐私哲学要点与完整数据主权宣言。"
                    )
                ),
                architecturalSummary = "硬件沙盒图片存储 • 7天锁定引擎 • 100% 离线 Room SQLite • M3 Expressive"
            ),
            LocalizedReleaseStrings(
                version = "v1.2",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "官方大麻叶图标、弹性底部导航与表单优化",
                date = "2026年10月",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "官方 Google Fonts 矢量图标",
                        description = "适配 Android 13+ 主题图标的原生 Material Symbols 矢量。"
                    ),
                    LocalizedReleaseHighlight(
                        title = "弹性浮动底部菜单栏",
                        description = "带有轻快弹簧物理手感的 4 标签导航栏。"
                    ),
                    LocalizedReleaseHighlight(
                        title = "抬升悬浮操作按钮",
                        description = "悬浮按钮定位在底栏上方 96.dp，互不遮挡。"
                    ),
                    LocalizedReleaseHighlight(
                        title = "新建品种表单打磨",
                        description = "2x2 生长阶段网格、简洁标签与全圆角按钮。"
                    ),
                    LocalizedReleaseHighlight(
                        title = "设置内集成更新日志",
                        description = "可在设置内直接预览和查阅完整版本历史。"
                    ),
                    LocalizedReleaseHighlight(
                        title = "通知引擎与主题持久化",
                        description = "专用通知图标、高优先级通道与 SharedPreferences 主题保存。"
                    )
                ),
                architecturalSummary = "100% 离线 SQLite Room • Material 3 Expressive • 零外部依赖"
            ),
            LocalizedReleaseStrings(
                version = "v1.0",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "正式发布与表现力界面",
                date = "2026年10月",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "交互式成长照片库",
                        description = "记录株型照片并解锁每 7 天前后生长对比。"
                    ),
                    LocalizedReleaseHighlight(
                        title = "系统时钟同步光周期仪表盘",
                        description = "为 18/6、12/12 与 20/4 光周期提供实时倒计时与控制按钮。"
                    ),
                    LocalizedReleaseHighlight(
                        title = "GitHub 风格养护热力图",
                        description = "16 周、月度及年度视图呈现每日浇水与施肥密度。"
                    ),
                    LocalizedReleaseHighlight(
                        title = "离线文本报告导出器",
                        description = "无需账号或追踪即可生成干净的 .txt 栽培日志。"
                    )
                ),
                architecturalSummary = "100% 本地 Room 数据库 • 零云端依赖 • Material 3 Expressive"
            ),
            LocalizedReleaseStrings(
                version = "v0.9",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "光周期引擎与智能本地提醒",
                date = "2026年10月",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "栽培周期预设",
                        description = "内置幼苗、生长期 (18/6)、开花期 (12/12) 与自动开花 (20/4) 方案。"
                    ),
                    LocalizedReleaseHighlight(
                        title = "精准本地闹钟",
                        description = "无需互联网即可触发浇水与灯光切换提醒。"
                    )
                ),
                architecturalSummary = "与 Android 系统时钟同步，实现稳健的后台周期追踪。"
            ),
            LocalizedReleaseStrings(
                version = "v0.8",
                badgeKind = ReleaseBadgeKind.FOUNDATION,
                releaseTitle = "核心基础架构与 Monet 主题",
                date = "2026年10月",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "浮动底部菜单框架",
                        description = "简洁且适合单手操作的悬浮式导航栏。"
                    ),
                    LocalizedReleaseHighlight(
                        title = "动态取色与深色模式",
                        description = "全面支持深色、浅色模式与 Android 12+ 壁纸动态色彩。"
                    )
                ),
                architecturalSummary = "纯粹无渐变 • 高对比扁平表面 • 清晰 Material 3 排版。"
            )
        )
    )
}
