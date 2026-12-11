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
 * Japanese release history bundle lazily loaded when opening the changelog screen.
 *
 * Yes, even the historical release notes are translated across 28 languages because
 * half-measures stopped being an option three milestones ago.
 */
val JapaneseChangelog: ChangelogStrings by lazy {
    ChangelogStrings(
        screenTitle = "リリースノート",
        screenSubtitle = "PlantHub の新機能と改善点",
        dialogTitle = "リリース履歴",
        dialogSubtitle = "バージョン履歴とアーキテクチャの進化",
        closeButton = "履歴を閉じる",
        architectureHeader = "アーキテクチャ",
        statusCurrent = "最新",
        statusStable = "安定版",
        statusFoundation = "基盤",
        releases = listOf(
            LocalizedReleaseStrings(
                version = "v2.0.1",
                badgeKind = ReleaseBadgeKind.CURRENT,
                releaseTitle = "タブレット＆折りたたみ自動適応モード・ヒンジ回避ペイン・マルチカラム刷新",
                date = "2026年12月",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "切替スイッチ不要の適応ブレークポイント＆姿勢エンジン",
                        description = "コンテナ対応の共有AdaptiveWindowSpecエンジンとJetpack WindowManager WindowInfoTrackerを統合し、手動設定なしでCompact、Medium (>= 600dp)、Expanded (>= 840dp)、Book、Tabletopレイアウトを自動適用します。"
                    ),
                    LocalizedReleaseHighlight(
                        title = "植物フリートとライブ光量トラッカーの2ペイン並列表示",
                        description = "ExpandedタブレットやBook折りたたみ端末で植物一覧とライブ光量トラッカーを並列配置し、2ペイン時の重複選択チップを非表示化、Mediumでは2列表示、Tabletopでは折り目に沿って上下分割しました。"
                    ),
                    LocalizedReleaseHighlight(
                        title = "写真保管庫・設定・言語グリッドのマルチカラム化",
                        description = "写真保管庫を2列・3列のレスポンシブグリッドと並列Expanded分析へ強化し、設定画面を均衡の取れた2列構成に整理、言語選択グリッドとLightboxの上限幅も拡張しました。"
                    ),
                    LocalizedReleaseHighlight(
                        title = "ヒンジ回避ナビゲーション・RTL反転・ピル折り返し",
                        description = "フローティング下部バーを拡幅して縦折りヒンジを跨ぐタブ分割に対応し、RTL環境での物理Bookペイン自動反転、狭幅ピル群のFlowRowフォールバック、オンボーディングと生体認証ロックの折り目回避を実装しました。"
                    ),
                    LocalizedReleaseHighlight(
                        title = "適応レイアウト修正＆検証テストスイート",
                        description = "AdaptiveWindowSpecの姿勢プロパティ不整合、設定のラムダブロックスコープ、Bookヒンジ時のタブ間隔を修正し、AdaptiveLayoutSpecTestに新しいRobolectricと単体テストを追加しました。"
                    )
                ),
                architecturalSummary = "KMP AdaptiveWindowSpec • WindowInfoTracker Book & Tabletop • 並列フリート＋トラッカー • 多列保管庫＆設定 • RTLヒンジ反転 • バージョン 2.0.1"
            ),
            LocalizedReleaseStrings(
                version = "v2.0.0",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "28言語ローカライズ・完全RTL対応・生体認証ロック・枠なしピルUI刷新",
                date = "2026年12月",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "全28言語の完全ローカライズ",
                        description = "全画面・通知・ライブチップ・ツアー・プライバシー・更新履歴を28言語に翻訳し、端末言語の自動判定や各言語順ソート、0–9表記に対応。"
                    ),
                    LocalizedReleaseHighlight(
                        title = "完全なRTLレイアウトと筆記体保護",
                        description = "アラビア語・ペルシャ語向けのライブRTL同期、光周期ゲージや保管庫グラフの左右反転、Bidi混在制御、再生アイコン方向の統一を実装。"
                    ),
                    LocalizedReleaseHighlight(
                        title = "生体認証によるアプリ＆写真保管庫ロック",
                        description = "指紋・顔認証・端末パスコードで写真保管庫とアプリ全体を保護し、バックグラウンド自動ロックとFLAG_SECURE画面保護を搭載。"
                    ),
                    LocalizedReleaseHighlight(
                        title = "外枠なしのスプリングピル設定UI",
                        description = "テーマ・Monet・通知・ライブチップの選択肢をバネ弾みと色変化を備えたフルピル化し、外側の囲み枠を外してすっきり整理。"
                    ),
                    LocalizedReleaseHighlight(
                        title = "安定版クリーンアップと自動権限要求",
                        description = "ベータ用テスト通知と初期サンプル株を削除してクリーンな空状態から開始でき、通知有効化時に自動で権限をリクエスト。"
                    ),
                    LocalizedReleaseHighlight(
                        title = "不具合修正・解説充実・密かな隠し要素",
                        description = "DB終了時の競合やRTLグラフのタップ判定を修正し、コード解説を充実させつつ、探索者向けにいくつかの秘密をそっと忍ばせました。"
                    )
                ),
                architecturalSummary = "28言語 KMP i18n • 完全RTL & Bidi • 生体認証 & FLAG_SECURE • 外枠なしM3ピル • クリーン初期起動 • バージョン 2.0.0"
            ),
            LocalizedReleaseStrings(
                version = "v1.9.0",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "緊急植物編集、フルスタック高速化および安定性の向上",
                date = "2026年11月",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "トラッカーでの緊急植物編集",
                        description = "トラッカーの共有ボタンをコンパクトな2段階 Material 3 Expressive 確認フローに置き換え、既存のケア記録や写真を消さずに植物名・品種・経過日数を修正可能にしました。"
                    ),
                    LocalizedReleaseHighlight(
                        title = "SQLite WAL と一括復元トランザクション",
                        description = "Room で SQLite Write-Ahead Logging とメモリ一時ストアを有効化し、JSON/CSV/ZIP 復元の一括挿入を単一トランザクション化、自動バックアップも .tmp ステージングに移行しました。"
                    ),
                    LocalizedReleaseHighlight(
                        title = "無駄ゼロの光周期ティッカーと UI 分離",
                        description = "1秒ティッカーを必要時のみ起動するよう最適化して待機時のコルーチン起床をゼロにし、サービス設定同期を修正、LivePhotoperiodSection の再コンポーズを分離しました。"
                    ),
                    LocalizedReleaseHighlight(
                        title = "オフメインスレッド I/O と縮小デコード写真保管庫",
                        description = "写真インポート、ファイル確認、遅延バックアップ、エクスポート/インポートをバックグラウンドへ移し、保管庫サムネイルのデコード解像度を適正化しました。"
                    ),
                    LocalizedReleaseHighlight(
                        title = "キャッシュ済みフォーマッタと描画バッファ再利用",
                        description = "ThreadLocal 日付フォーマッタ (iOS では NSDateFormatter キャッシュ)、表示範囲限定のヒートマップ計算、ゲージ・グラフ用の Canvas Path 再利用を導入しました。"
                    ),
                    LocalizedReleaseHighlight(
                        title = "クラッシュ修正と静かな内部ブラッシュアップ",
                        description = "設定画面の FlowRow NoSuchMethodError クラッシュを修正し、レイアウトを磨き上げ、好奇心旺盛なユーザー向けに OS の状態に連動する小さな視覚的シークレットをひっそり組み込みました。"
                    )
                ),
                architecturalSummary = "トラッカー緊急編集 • SQLite WAL＆一括 Room TX • 需要駆動ティッカー • Coil 縮小デコード • キャッシュ済みフォーマッタ • v1.9.0"
            ),
            LocalizedReleaseStrings(
                version = "v1.8.0",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "技術ロジック設計、セキュリティ監査認証、オープンソースライセンスおよびエンジン最適化",
                date = "2026年10月",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Kotlin Multiplatform (KMP) ＆ Compose Multiplatform コア",
                        description = "Room SQLite データベース (BundledSQLiteDriver)、ドメインモデル、光周期エンジン、ヒートマップ計算、テーマおよび共通UIを Android・Desktop・iOS 向け :shared へ統合しました。"
                    ),
                    LocalizedReleaseHighlight(
                        title = "機能ツアー刷新と重なりゼロの整列",
                        description = "箇条書きカードと余裕あるガイド構成で機能ツアーを刷新し、設定・保管庫ヘッダーに柔軟なレイアウト制約を導入しました。"
                    ),
                    LocalizedReleaseHighlight(
                        title = "包括的な技術ロジック KDoc と設計コメント",
                        description = "Room DAO、AppDatabase、LightCycleEngine、PlantViewModel に24時間循環タイマー、ドリフト補正、カスケード削除、O(1) クエリの技術解説を記述しました。"
                    ),
                    LocalizedReleaseHighlight(
                        title = "100% オフラインセキュリティ検証と MIT ライセンス",
                        description = "ネットワーク権限ゼロ、テレメトリ・漏洩ゼロ、厳格なローカル分離を検証し、正式な MIT オープンソースライセンスを採用しました。"
                    ),
                    LocalizedReleaseHighlight(
                        title = "高コントラスト ダークモードと Monet 視認性保証",
                        description = "保管庫バナーや成長ステージに高コントラストな濃色文字 (#261900 / #00210B) と視認性の高い未選択タブを適用しました。"
                    )
                ),
                architecturalSummary = "Kotlin Multiplatform (:shared) • Room KMP & BundledSQLiteDriver • 機能ツアー刷新 • KDoc 技術文書 • Monet AAA コントラスト • v1.8.0"
            ),
            LocalizedReleaseStrings(
                version = "v1.7",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "対話式ツアー、折りたたみ可能な入出力ハブ、操作性向上＆高コントラスト",
                date = "2026年10月",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "原寸写真付き完全 ZIP バックアップバンドル",
                        description = "無圧縮・原寸大のマイルストーン写真と全データベースをポータブルな .zip として書き出し・復元できます。"
                    ),
                    LocalizedReleaseHighlight(
                        title = "汎用 CSV 自動判定と柔軟な読み込み",
                        description = "セクションタグのない単体 CSV テーブルや多様なヘッダー表記を自動認識して欠損なく取り込みます。"
                    ),
                    LocalizedReleaseHighlight(
                        title = "初回起動時の対話式ガイドカルーセル",
                        description = "光周期、ケア履歴、写真保管庫、バックアップの仕組みをわかりやすく解説。設定からいつでも再生可能です。"
                    ),
                    LocalizedReleaseHighlight(
                        title = "クリーンな初期ガーデン画面",
                        description = "初回起動時のサンプル自動投入を廃止し、すっきりとしたゼロ状態から「最初の植物を追加」できるようにしました。"
                    ),
                    LocalizedReleaseHighlight(
                        title = "折りたたみ可能な エクスポート/インポート カード",
                        description = "手動ファイル書き出し、ZIP バックアップ、復元操作をアニメーション付き1カードに集約しました。"
                    ),
                    LocalizedReleaseHighlight(
                        title = "新規品種プロフィールの UI 改善",
                        description = "アルファベット順の植物アイコン、分割ギャップ付き M3 Expressive 培地選択リスト、コンパクトなステージチップを導入しました。"
                    ),
                    LocalizedReleaseHighlight(
                        title = "ダークモード＆Monet 視認性全面刷新",
                        description = "フローティングメニューバー、保管庫カード、ステージ変更ダイアログのコントラストを大幅に引き上げました。"
                    )
                ),
                architecturalSummary = "原寸 ZIP 写真バンドル • CSV 自動判定 • 機能ツアー • クリーン初期画面 • 折りたたみ入出力ハブ • 高コントラスト"
            ),
            LocalizedReleaseStrings(
                version = "v1.6.1",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "フル JSON ＆ 複数テーブル CSV インポートエンジン",
                date = "2026年10月",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "設定画面に手動インポート行を追加",
                        description = "エクスポート操作の直下に丸型ピルの「JSON 読み込み」「CSV 読み込み」ボタンを配置しました。"
                    ),
                    LocalizedReleaseHighlight(
                        title = "複数テーブル CSV パーサ",
                        description = "# TABLE: PLANTS, CARE_LOGS, PHOTOS, REMINDER_SETTINGS および単一テーブル CSV を自動認識します。"
                    ),
                    LocalizedReleaseHighlight(
                        title = "複数スキーマキー・ラップJSON対応",
                        description = "careLogs/logs、photos/photoEntries、reminderSettings/reminders などの表記揺れを自動吸収します。"
                    ),
                    LocalizedReleaseHighlight(
                        title = "外部キーの自動リンク保護",
                        description = "未紐付けの過去IDを最初の復元品種に自動関連付けし、SQLite 制約によるデータ欠落を防ぎます。"
                    ),
                    LocalizedReleaseHighlight(
                        title = "画像欠損時のプレースホルダーカード",
                        description = "ローカル画像ファイルが見つからない場合でも、日数・ステージ・草丈・メモを綺麗に保持表示します。"
                    ),
                    LocalizedReleaseHighlight(
                        title = "復元前の安全プレビュー",
                        description = "データ置換前に品種数・ログ件数・写真枚数を確認できるモーダルを追加しました。"
                    ),
                    LocalizedReleaseHighlight(
                        title = "復元直後の全履歴展開",
                        description = "インポート直後にタイムラインを自動で全履歴モードへ切り替え、復元内容を確認しやすくしました。"
                    )
                ),
                architecturalSummary = "フル JSON/CSV インポート • SAF ファイル選択 • ID 自動再マッピング • プレースホルダーカード"
            ),
            LocalizedReleaseStrings(
                version = "v1.6",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "M3 Expressive アウトライン連結グループ＆常時稼働バックグラウンドサービス",
                date = "2026年10月",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "M3 Expressive アウトライン連結ボタングループ",
                        description = "外枠・区切り線・押下時の形状変化と選択時のスムーズなモーフィングアニメーションを実装しました。"
                    ),
                    LocalizedReleaseHighlight(
                        title = "継続ライブステータスチップ サービス",
                        description = "LightCycleTickerService によりアプリを閉じてもステータスバーとロック画面のカウントダウンが停止せず更新されます。"
                    ),
                    LocalizedReleaseHighlight(
                        title = "設定画面のボタングループ統一",
                        description = "48時間通知とライブタイマーチップの設定もテーマ選択と同じ連結ボタングループへ統一しました。"
                    ),
                    LocalizedReleaseHighlight(
                        title = "コンパクトな成長ステージ選択ダイアログ",
                        description = "1行ピルレイアウトと光周期バッジで余白を最適化しました。"
                    ),
                    LocalizedReleaseHighlight(
                        title = "洗練されたクイックケアオプション",
                        description = "水やり・散布・施肥タイルを手に馴染む丸型ピルデザインへ調整しました。"
                    ),
                    LocalizedReleaseHighlight(
                        title = "ダイアログとケア入力のフルラウンド化",
                        description = "本日のケア項目や保管庫入力、各操作ボタンを完全な丸型スタイルへ刷新しました。"
                    )
                ),
                architecturalSummary = "M3 Expressive 連結グループ • LightCycleTickerService • 丸型ダイアログ＆ピルボタン"
            ),
            LocalizedReleaseStrings(
                version = "v1.5",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "Android 16 波形プログレス通知＆正確アラームフェーズ遷移",
                date = "2026年10月",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Android 16 波形通知 ProgressStyle",
                        description = "公式 Android 16 Notification.ProgressStyle に対応し、旧バージョン向け標準フォールバックも備えました。"
                    ),
                    LocalizedReleaseHighlight(
                        title = "M3 Expressive 連結ボタングループ",
                        description = "テーマ選択と Monet カラー設定に物理スプリング付きの連結ボタングループを導入しました。"
                    ),
                    LocalizedReleaseHighlight(
                        title = "トラッカー全体のラウンドデザイン",
                        description = "クイックケア、タイマー制御、ヒートマップ切替チップを丸みのあるピル形状に統一しました。"
                    ),
                    LocalizedReleaseHighlight(
                        title = "太陽・月アイコン付きライブチップ",
                        description = "点灯中は太陽、消灯中は月のアイコンとリアルタイム残り時間をステータスバーに表示します。"
                    ),
                    LocalizedReleaseHighlight(
                        title = "AlarmManager による境界自動切替",
                        description = "LightCycleAlarmReceiver がフェーズ境界で正確に発火し、マイナス表示を防ぎます。"
                    ),
                    LocalizedReleaseHighlight(
                        title = "1行コンパクト通知レイアウト",
                        description = "水やりやメンテナンス通知の冗長なテキストを削減し、要点だけを簡潔に表示します。"
                    )
                ),
                architecturalSummary = "Android 16 ProgressStyle • M3 連結グループ • 太陽/月ライブチップ • Exact AlarmManager"
            ),
            LocalizedReleaseStrings(
                version = "v1.4",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "ライブ更新チップ、JSON/CSV 出力、メンテナンス一時停止＆ステージ切替",
                date = "2026年10月",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "ライブ更新ステータスバーチップ",
                        description = "画面ロックを解除せず残り時間と次の切替時刻を確認できる Android 16 ライブ更新通知に対応しました。"
                    ),
                    LocalizedReleaseHighlight(
                        title = "Room DB の JSON / CSV エクスポート",
                        description = "SAF 保存先ピッカーを通じて植物・ログ・写真情報を JSON または CSV へ書き出せます。"
                    ),
                    LocalizedReleaseHighlight(
                        title = "光周期の自動メンテナンス停止＆確認再開",
                        description = "暗期終了時に自動で一時停止し、点検や水やり後に確認ダイアログから次の日を開始できます。"
                    ),
                    LocalizedReleaseHighlight(
                        title = "48時間 水やり・保湿アラート",
                        description = "前回の水やりから48時間経過すると通知を送るオンオフ可能なバックグラウンド監視を搭載しました。"
                    ),
                    LocalizedReleaseHighlight(
                        title = "今日に絞ったケアタイムライン",
                        description = "初期表示を本日の作業のみにしてすっきりさせつつ、ワンタップで全履歴表示へ切り替えられます。"
                    ),
                    LocalizedReleaseHighlight(
                        title = "成長ステージ変更ダイアログ",
                        description = "誤操作防止のため植物カード上の直接チップを廃止し、確認付きダイアログへ移行しました。"
                    ),
                    LocalizedReleaseHighlight(
                        title = "ハイブリッド培地セレクター",
                        description = "標準培地リストからの選択と自由入力の両方に対応しました。"
                    ),
                    LocalizedReleaseHighlight(
                        title = "Material 3 点灯時刻ピッカー",
                        description = "数値入力を洗練された M3 TimePicker ダイアログへアップグレードしました。"
                    ),
                    LocalizedReleaseHighlight(
                        title = "保管庫の経過日数グラフ",
                        description = "初回記録からの経過日数を可視化する折りたたみ可能な分析カードを追加しました。"
                    )
                ),
                architecturalSummary = "Android 16 Live Updates • SAF JSON/CSV 出力 • メンテナンス停止エンジン • 48時間通知"
            ),
            LocalizedReleaseStrings(
                version = "v1.3",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "専用カメラ領域、7日間マイルストーンロック＆M3 Expressive 刷新",
                date = "2026年10月",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "アプリ専用カメラサンドボックス保存",
                        description = "撮影した写真はアプリ内部のプライベート領域にのみ保存され、端末の写真ギャラリーに混ざりません。"
                    ),
                    LocalizedReleaseHighlight(
                        title = "Room への写真自動登録",
                        description = "撮影・取り込み写真を日付・品種・ステージ・日数・草丈付きで自動登録します。"
                    ),
                    LocalizedReleaseHighlight(
                        title = "7日間マイルストーンロック＆比較",
                        description = "最初の7日間は毎日表示し、その後は7日間隔 (1, 7, 14, 21日目...) に絞って比較できます。"
                    ),
                    LocalizedReleaseHighlight(
                        title = "M3 Expressive 設定＆保管庫刷新",
                        description = "トーナルバッジとオフライン指標を整備し、Monet ダイナミックカラーを明確化しました。"
                    ),
                    LocalizedReleaseHighlight(
                        title = "アプリ更新時の植物データ保護",
                        description = "アップデートしても登録済みの品種や履歴がサンプルに上書きされない仕組みを整えました。"
                    ),
                    LocalizedReleaseHighlight(
                        title = "スピードダイヤル型カメラ FAB",
                        description = "1つのカメラボタンから「写真を添付」と「写真を撮影」を滑らかに展開します。"
                    ),
                    LocalizedReleaseHighlight(
                        title = "プライバシー概要とポリシー詳細モーダル",
                        description = "設定内に展開可能なプライバシー方針サマリーと完全開示ダイアログを実装しました。"
                    )
                ),
                architecturalSummary = "隔離カメラ保存領域 • 7日ロックエンジン • 100% オフライン Room SQLite • M3 Expressive"
            ),
            LocalizedReleaseStrings(
                version = "v1.2",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "公式カンナビスアイコン、弾むナビバー＆フォーム改善",
                date = "2026年10月",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "公式 Google Fonts ベクターアイコン",
                        description = "Android 13+ のテーマアイコンに対応した Material Symbols ベクターを採用しました。"
                    ),
                    LocalizedReleaseHighlight(
                        title = "弾むフローティング下部ナビゲーション",
                        description = "軽快なスプリング物理アニメーション付きの4タブ構成へ整理しました。"
                    ),
                    LocalizedReleaseHighlight(
                        title = "下部バーと重ならない FAB 配置",
                        description = "植物追加・写真追加ボタンを下部バーから十分に離して配置しました。"
                    ),
                    LocalizedReleaseHighlight(
                        title = "新規品種フォームの洗練",
                        description = "2x2 の成長ステージ配置と整理されたラベル・ボタンを実現しました。"
                    ),
                    LocalizedReleaseHighlight(
                        title = "設定画面内への変更履歴統合",
                        description = "リリースノートを設定画面からいつでも参照できるようにしました。"
                    ),
                    LocalizedReleaseHighlight(
                        title = "通知エンジンとテーマ永続化",
                        description = "専用通知アイコン、高優先度チャンネル、テーマ設定の保存を実装しました。"
                    )
                ),
                architecturalSummary = "100% オフライン Room SQLite • Material 3 Expressive • 外部依存ゼロ"
            ),
            LocalizedReleaseStrings(
                version = "v1.0",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "正式リリース＆表現力豊かな UI",
                date = "2026年10月",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "対話式成長写真保管庫",
                        description = "日々の写真から7日ごとのビフォー/アフター比較を提供します。"
                    ),
                    LocalizedReleaseHighlight(
                        title = "システム時計連動 光周期 HUD",
                        description = "18/6・12/12・20/4 タイマーの開始・一時停止・リセットに対応しました。"
                    ),
                    LocalizedReleaseHighlight(
                        title = "GitHub 風ケアヒートマップ",
                        description = "16週間・月間・年間のケア密度を色分け表示します。"
                    ),
                    LocalizedReleaseHighlight(
                        title = "オフラインテキスト出力",
                        description = "クラウド不要で読みやすい .txt 栽培レポートを書き出せます。"
                    )
                ),
                architecturalSummary = "100% 端末内 Room DB • ゼロクラウド依存 • Material 3 Expressive"
            ),
            LocalizedReleaseStrings(
                version = "v0.9",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "光周期エンジン＆ローカルアラート",
                date = "2026年10月",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "栽培サイクルプリセット",
                        description = "幼苗期、生長期 (18/6)、開花期 (12/12)、オート (20/4) を標準搭載。"
                    ),
                    LocalizedReleaseHighlight(
                        title = "正確なローカル通知",
                        description = "インターネット接続なしで水やりや光切替を通知します。"
                    )
                ),
                architecturalSummary = "Android システム時計に同期した堅牢なバックグラウンド追跡。"
            ),
            LocalizedReleaseStrings(
                version = "v0.8",
                badgeKind = ReleaseBadgeKind.FOUNDATION,
                releaseTitle = "コア基盤＆Monet テーマ",
                date = "2026年10月",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "フローティング下部メニュー基盤",
                        description = "片手操作しやすいすっきりした浮遊ナビゲーションバー。"
                    ),
                    LocalizedReleaseHighlight(
                        title = "ダイナミックカラー＆ダークモード",
                        description = "ライト/ダーク両対応および Android 12+ 壁紙連動カラーに対応。"
                    )
                ),
                architecturalSummary = "グラデーション排除 • 高コントラスト平面サーフェス • 明快な Material 3 タイポグラフィ。"
            )
        )
    )
}
