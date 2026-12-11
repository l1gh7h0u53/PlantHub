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
 * Korean release history bundle lazily loaded when opening the changelog screen.
 *
 * Yes, even the historical release notes are translated across 28 languages because
 * half-measures stopped being an option three milestones ago.
 */
val KoreanChangelog: ChangelogStrings by lazy {
    ChangelogStrings(
        screenTitle = "릴리스 노트",
        screenSubtitle = "PlantHub의 새로운 기능 및 개선 사항",
        dialogTitle = "릴리스 로그",
        dialogSubtitle = "버전 기록 및 아키텍처 업그레이드",
        closeButton = "릴리스 로그 닫기",
        architectureHeader = "아키텍처",
        statusCurrent = "최신",
        statusStable = "안정화",
        statusFoundation = "기반",
        releases = listOf(
            LocalizedReleaseStrings(
                version = "v2.0.1",
                badgeKind = ReleaseBadgeKind.CURRENT,
                releaseTitle = "자동 태블릿·폴더블 적응형 모드, 힌지 안전 분할 창 및 다중 열 UI 개선",
                date = "2026년 12월",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "별도 스위치 없는 자동 화면 크기·접힘 감지 엔진",
                        description = "컨테이너 인식 공유 AdaptiveWindowSpec 엔진과 Jetpack WindowManager WindowInfoTracker를 결합해 수동 토글 없이도 Compact, Medium (>= 600dp), Expanded (>= 840dp), Book 및 Tabletop 레이아웃이 자동 전환됩니다."
                    ),
                    LocalizedReleaseHighlight(
                        title = "식물 목록과 실시간 광량 트래커 나란히 보기",
                        description = "Expanded 태블릿과 Book 폴더블에서 식물 목록과 실시간 광량 트래커를 나란히 배치하고, 이중 창에서 중복 선택 칩을 숨겼으며, Medium 2열 행과 Tabletop 접힘 상하 분할을 추가했습니다."
                    ),
                    LocalizedReleaseHighlight(
                        title = "다중 열 사진 보관함·설정 및 언어 선택 그리드",
                        description = "사진 보관함을 Expanded 측면 분석이 포함된 반응형 2열·3열 그리드로 업그레이드하고, 설정 화면을 균형 잡힌 2열로 배치했으며 언어 선택 그리드와 Lightbox 최대 폭을 확장했습니다."
                    ),
                    LocalizedReleaseHighlight(
                        title = "힌지 회피 내비게이션, RTL 반전 및 필 자동 줄바꿈",
                        description = "플로팅 하단 바의 폭을 넓혀 세로 힌지를 피해 탭을 분할하고, RTL 모드에서 물리적 Book 시작/끝 창을 자동 반전했으며, 좁은 필 그룹용 FlowRow 폴백과 온보딩·생체 잠금 힌지 회피를 적용했습니다."
                    ),
                    LocalizedReleaseHighlight(
                        title = "적응형 버그 수정 및 검증 테스트 추가",
                        description = "AdaptiveWindowSpec 자세 속성 불일치, 설정 블록 람다 범위, Book 힌지 탭 간격 오류를 수정하고 AdaptiveLayoutSpecTest에 새로운 Robolectric 및 단위 테스트를 추가했습니다."
                    )
                ),
                architecturalSummary = "KMP AdaptiveWindowSpec • WindowInfoTracker Book & Tabletop • 목록+트래커 나란히 보기 • 다중 열 보관함·설정 • RTL 힌지 반전 • 앱 버전 2.0.1"
            ),
            LocalizedReleaseStrings(
                version = "v2.0.0",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "28개 언어 현지화, 완전한 RTL, 생체 인식 잠금 및 테두리 없는 필 UI 개선",
                date = "2026년 12월",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "28개 언어 완전 현지화 패키지",
                        description = "모든 화면, 알림, 라이브 칩, 둘러보기, 개인정보 안내 및 변경 로그를 28개 언어로 번역하고 기기 언어 자동 감지, 정렬 및 0–9 형식을 적용했습니다."
                    ),
                    LocalizedReleaseHighlight(
                        title = "완전한 RTL 지원 및 필기체 보호",
                        description = "아랍어와 페르시아어 실시간 RTL 동기화, 광주기 게이지·보관함 차트 반전, Bidi 혼합 텍스트 격리 및 재생 아이콘 방향 유지를 구현했습니다."
                    ),
                    LocalizedReleaseHighlight(
                        title = "생체 인식 앱 및 사진 보관함 잠금",
                        description = "지문·얼굴 인식·기기 잠금으로 사진 보관함과 앱 전체를 보호하며 백그라운드 자동 잠금과 FLAG_SECURE 화면 캡처 차단을 지원합니다."
                    ),
                    LocalizedReleaseHighlight(
                        title = "외부 테두리 없는 탄성 필 설정 버튼",
                        description = "테마·Monet·알림·라이브 칩 선택기에 스프링 바운스와 색상 전환이 적용된 완전한 필 형태를 도입하고 외부 테두리를 제거해 깔끔하게 다듬었습니다."
                    ),
                    LocalizedReleaseHighlight(
                        title = "안정화 정리 및 자동 알림 권한 요청",
                        description = "베타 테스트 알림과 기본 샘플 식물을 제거해 깨끗한 빈 화면으로 시작하며, 알림이나 라이브 칩을 켤 때 자동으로 알림 권한을 요청합니다."
                    ),
                    LocalizedReleaseHighlight(
                        title = "버그 수정, 코드 주석 및 숨은 비밀 요소",
                        description = "DB 종료 경합과 RTL 차트 터치 좌표를 수정하고 코드 주석을 보강했으며, 호기심 많은 사용자를 위해 눈에 띄지 않는 작은 비밀들을 조용히 숨겨두었습니다."
                    )
                ),
                architecturalSummary = "28개 언어 KMP i18n • 완전 RTL & Bidi • BiometricPrompt & FLAG_SECURE • 테두리 없는 M3 필 • 빈 초기 시작 • 앱 버전 2.0.0"
            ),
            LocalizedReleaseStrings(
                version = "v1.9.0",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "긴급 식물 수정, 전체 스택 성능 향상 및 안정성 다듬기",
                date = "2026년 11월",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "트래커 긴급 식물 정보 수정",
                        description = "트래커의 공유 버튼을 간결한 2단계 Material 3 Expressive 확인 흐름으로 교체하여, 기존 관리 기록이나 사진을 지우지 않고 식물 이름, 품종, 경과 일수를 수정할 수 있습니다."
                    ),
                    LocalizedReleaseHighlight(
                        title = "SQLite WAL 및 일괄 복원 트랜잭션",
                        description = "Room에 SQLite Write-Ahead Logging과 메모리 임시 저장소를 활성화하고 JSON/CSV/ZIP 복원을 원자적 트랜잭션으로 묶었으며, 자동 백업을 .tmp 스테이징 파일 방식으로 전환했습니다."
                    ),
                    LocalizedReleaseHighlight(
                        title = "낭비 없는 광주기 타이머 및 UI 격리",
                        description = "활성 타이머가 있을 때만 1초 티커가 깨어나도록 수요 기반 게이팅을 적용하고 백그라운드 서비스 설정 동기화를 수정했으며 LivePhotoperiodSection 재구성을 격리했습니다."
                    ),
                    LocalizedReleaseHighlight(
                        title = "백그라운드 I/O 및 다운샘플링 사진 보관함",
                        description = "사진 가져오기, 파일 확인, 디바운스 백업 및 입출력 스트림을 백그라운드 디스패처로 옮기고 사진 보관함 썸네일 디코딩 해상도를 최적화했습니다."
                    ),
                    LocalizedReleaseHighlight(
                        title = "캐시된 포매터, 범위 제한 히트맵 및 차트 버퍼",
                        description = "ThreadLocal 날짜 포매터(iOS 캐시 NSDateFormatter), 키가 지정된 셀의 범위 제한 히트맵 연산, 게이지 및 차트용 Canvas Path 재사용을 도입했습니다."
                    ),
                    LocalizedReleaseHighlight(
                        title = "충돌 수정 및 조용한 내부 다듬기",
                        description = "설정 화면의 FlowRow NoSuchMethodError 충돌을 해결하고 레이아웃을 다듬었으며, 호기심 많은 사용자를 위해 OS 상태에 반응하는 작고 은밀한 시각적 시크릿을 내부에 숨겨두었습니다."
                    )
                ),
                architecturalSummary = "트래커 긴급 수정 • SQLite WAL & 일괄 Room TX • 수요 기반 티커 • Coil 다운샘플링 • 캐시된 포매터 • v1.9.0"
            ),
            LocalizedReleaseStrings(
                version = "v1.8.0",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "기술 로직 아키텍처, 보안 감사 인증, 오픈소스 라이선스 및 엔진 개선",
                date = "2026년 10월",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Kotlin Multiplatform (KMP) 및 Compose Multiplatform 코어",
                        description = "Room SQLite 데이터베이스(BundledSQLiteDriver), 도메인 모델, 광주기 엔진, 히트맵 계산기, 테마 및 공통 CMP UI를 Android·Desktop JVM·iOS 대상 :shared 모듈로 이전했습니다."
                    ),
                    LocalizedReleaseHighlight(
                        title = "기능 둘러보기 개편 및 충돌 없는 정렬",
                        description = "친근한 글머리 기호 카드와 간결한 안내로 기능 둘러보기를 재작성하고 설정·보관함 헤더에 유연한 가중치 경계를 추가했습니다."
                    ),
                    LocalizedReleaseHighlight(
                        title = "포괄적 기술 로직 및 인라인 아키텍처 주석",
                        description = "Room DAO, AppDatabase, LightCycleEngine, PlantViewModel 전반에 24시간 순환 타이머, 오차 보정, 연쇄 외래 키 및 O(1) 조회에 대한 KDoc 설명을 추가했습니다."
                    ),
                    LocalizedReleaseHighlight(
                        title = "100% 오프라인 보안 검증 및 MIT 라이선스",
                        description = "네트워크 권한 없음, 텔레메트리 및 비밀 유출 없음, 엄격한 로컬 SQLite/사진 격리를 검증하고 공식 MIT 오픈소스 라이선스를 적용했습니다."
                    ),
                    LocalizedReleaseHighlight(
                        title = "고대비 다크 모드 및 Monet 대비 보장",
                        description = "사진 보관함 잠금 배너와 성장 단계에 고대비 다크 텍스트(#261900 / #00210B)와 선명한 미선택 탐색 탭을 적용했습니다."
                    )
                ),
                architecturalSummary = "Kotlin Multiplatform (:shared) • Room KMP & BundledSQLiteDriver • 둘러보기 개편 • 기술 문서화 • Monet AAA 대비 • v1.8.0"
            ),
            LocalizedReleaseStrings(
                version = "v1.7",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "대화형 온보딩 투어, 접이식 내보내기/가져오기 허브 및 고대비 시스템",
                date = "2026년 10월",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "원본 화질 사진 보관함 + DB ZIP 백업 번들",
                        description = "무압축 원본 해상도 사진과 전체 재배 데이터베이스를 휴대용 .zip 파일로 내보내고 복원할 수 있습니다."
                    ),
                    LocalizedReleaseHighlight(
                        title = "범용 CSV 자동 감지 및 탄력적 수집",
                        description = "섹션 태그가 없는 독립 CSV 테이블과 다양한 헤더 표기를 자동으로 정규화하여 누락 없이 가져옵니다."
                    ),
                    LocalizedReleaseHighlight(
                        title = "대화형 첫 실행 온보딩 캐러셀",
                        description = "광주기, M3 관리 기록부, 사진 보관함, 백업 휴대성을 쉽게 설명하는 다단계 가이드입니다."
                    ),
                    LocalizedReleaseHighlight(
                        title = "깔끔한 빈 가든 시작 화면",
                        description = "첫 실행 시 샘플 식물 자동 생성을 제거하고 중앙의 '첫 식물 추가' 버튼으로 깔끔하게 시작합니다."
                    ),
                    LocalizedReleaseHighlight(
                        title = "설정의 접이식 내보내기/가져오기 허브",
                        description = "수동 파일 내보내기, ZIP 백업 및 복원 작업을 애니메이션이 적용된 단일 카드 아래로 통합했습니다."
                    ),
                    LocalizedReleaseHighlight(
                        title = "새 품종 프로필 UI 개선",
                        description = "가나다순 식물 아이콘, 분할 간격의 M3 Expressive 배지 팝업 및 컴팩트한 성장 단계 칩을 추가했습니다."
                    ),
                    LocalizedReleaseHighlight(
                        title = "다크 모드 및 Monet 가독성 전면 개선",
                        description = "플로팅 하단 메뉴 바, 사진 보관함 카드 및 단계 변경 대화상자의 텍스트 대비를 높였습니다."
                    )
                ),
                architecturalSummary = "독립 ZIP 사진 번들링 • 다중 테이블 CSV 자동 감지 • 대화형 투어 • 깔끔한 초기 화면 • 접이식 허브 • 고대비 테마"
            ),
            LocalizedReleaseStrings(
                version = "v1.6.1",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "전체 JSON 및 다중 테이블 CSV 재배 기록부 가져오기 엔진",
                date = "2026년 10월",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "설정 내 수동 가져오기 작업 행 추가",
                        description = "내보내기 제어 아래에 둥근 알약 모양의 'JSON 가져오기' 및 'CSV 가져오기' 버튼을 배치했습니다."
                    ),
                    LocalizedReleaseHighlight(
                        title = "범용 다중 테이블 CSV 파서",
                        description = "# TABLE: PLANTS, CARE_LOGS, PHOTOS, REMINDER_SETTINGS 및 단일 품종 CSV를 자동 감지합니다."
                    ),
                    LocalizedReleaseHighlight(
                        title = "다중 스키마 키 및 래핑된 JSON 지원",
                        description = "careLogs/logs, photos/photoEntries 등 다양한 백업 키 형식을 투명하게 해석합니다."
                    ),
                    LocalizedReleaseHighlight(
                        title = "외래 키 자동 기본 품종 연결",
                        description = "연결되지 않은 이전 ID를 첫 번째 복원 품종에 자동 연결해 SQLite 외래 키 오류를 방지합니다."
                    ),
                    LocalizedReleaseHighlight(
                        title = "복원력 있는 식물 사진 자리 표시자",
                        description = "로컬 이미지가 없는 기록도 일수, 성장 단계, 높이, 관찰 메모를 유지한 카드로 표시됩니다."
                    ),
                    LocalizedReleaseHighlight(
                        title = "가져오기 전 안전 미리보기 모달",
                        description = "데이터를 교체하기 전 품종, 관리 기록, 사진 및 알림 개수를 먼저 확인합니다."
                    ),
                    LocalizedReleaseHighlight(
                        title = "복원 직후 전체 시간순 기록 자동 확장",
                        description = "가져오기 후 관리 기록부를 자동으로 전체 기록 모드로 전환해 즉시 확인할 수 있습니다."
                    )
                ),
                architecturalSummary = "전체 JSON/CSV 가져오기 • SAF 문서 선택기 • 자동 ID 재매핑 • 사진 자리 표시자 카드"
            ),
            LocalizedReleaseStrings(
                version = "v1.6",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "M3 Expressive 외곽선 연결 그룹, 백그라운드 타이머 서비스 및 둥근 미학",
                date = "2026년 10월",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "M3 Expressive 외곽선 연결 버튼 그룹",
                        description = "외곽선 컨테이너, 내부 구분선, 누름 압축 및 원형·사각형 모핑 애니메이션을 구현했습니다."
                    ),
                    LocalizedReleaseHighlight(
                        title = "지속적 라이브 상태 칩 백그라운드 서비스",
                        description = "LightCycleTickerService로 앱을 닫아도 상태 표시줄과 잠금 화면 카운트다운이 끊기지 않습니다."
                    ),
                    LocalizedReleaseHighlight(
                        title = "설정 내 연결 버튼 그룹 통일",
                        description = "2일 알림 및 라이브 타이머 칩 설정을 테마 선택과 동일한 연결 버튼 그룹으로 통합했습니다."
                    ),
                    LocalizedReleaseHighlight(
                        title = "간결한 성장 단계 전환 대화상자",
                        description = "한 줄 알약형 버튼과 인접 광주기 배지로 불필요한 여백을 제거했습니다."
                    ),
                    LocalizedReleaseHighlight(
                        title = "다듬어진 빠른 재배 관리 타일",
                        description = "물주기·분무·양분 타일을 아담하고 촉각적인 둥근 알약 형태로 다듬었습니다."
                    ),
                    LocalizedReleaseHighlight(
                        title = "완전 둥근 대화상자 및 입력 컨트롤",
                        description = "오늘의 관리 목록과 보관함 입력, 저장/취소 버튼을 CircleShape 스타일로 통일했습니다."
                    )
                ),
                architecturalSummary = "M3 Expressive 외곽선 그룹 • LightCycleTickerService • 둥근 대화상자 및 알약 버튼"
            ),
            LocalizedReleaseStrings(
                version = "v1.5",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "M3 Expressive 연결 그룹, Android 16 물결 알림 ProgressStyle 및 정확한 백그라운드 전환",
                date = "2026년 10월",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Android 16 물결 알림 ProgressStyle",
                        description = "공식 Android 16 Notification.ProgressStyle을 통합하고 이전 버전용 표준 진행률 표시를 제공합니다."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Material 3 Expressive 연결 버튼 그룹",
                        description = "테마 모드와 Monet 색상을 스프링 모핑 물리 효과가 적용된 연결 버튼 그룹으로 업그레이드했습니다."
                    ),
                    LocalizedReleaseHighlight(
                        title = "트래커 전반의 완전 둥근 알약형 미학",
                        description = "빠른 관리, 타이머 제어 및 활동 매트릭스 칩에 둥근 알약 디자인을 적용했습니다."
                    ),
                    LocalizedReleaseHighlight(
                        title = "해/달 아이콘 및 실시간 카운트다운 칩",
                        description = "점등 시 해 아이콘, 소등 시 달 아이콘과 실시간 남은 시간을 상태 칩에 표시합니다."
                    ),
                    LocalizedReleaseHighlight(
                        title = "정확한 AlarmManager 단계 전환",
                        description = "LightCycleAlarmReceiver가 경계 시점에 즉시 전환해 음수 타이머(-00:01)를 방지합니다."
                    ),
                    LocalizedReleaseHighlight(
                        title = "간결한 한 줄 알림 레이아웃",
                        description = "48시간 물주기 및 관리 알림에서 불필요한 장문 텍스트를 제거해 핵심만 전달합니다."
                    )
                ),
                architecturalSummary = "Android 16 ProgressStyle • M3 연결 그룹 • 해/달 라이브 칩 • Exact AlarmManager"
            ),
            LocalizedReleaseStrings(
                version = "v1.4",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "라이브 업데이트 칩, 전체 DB 내보내기, 관리 일시정지 및 성장 단계 전환기",
                date = "2026년 10월",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "라이브 업데이트 알림 및 상태 칩",
                        description = "잠금 해제 없이 남은 시간과 다음 전환 시각을 보여주는 Android 16 상태 표시줄 칩."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Room DB JSON 및 CSV 내보내기",
                        description = "SAF 저장 폴더 선택기를 통해 식물, 기록, 사진, 설정을 JSON 또는 CSV로 내보냅니다."
                    ),
                    LocalizedReleaseHighlight(
                        title = "광주기 유지보수 자동 일시정지",
                        description = "암기 종료 후 자동으로 멈추며 작업 완료 확인 후 다음 날 주기를 시작합니다."
                    ),
                    LocalizedReleaseHighlight(
                        title = "48시간 물주기 알림",
                        description = "마지막 물주기 후 48시간이 지나면 알려주는 전환 가능한 백그라운드 알림."
                    ),
                    LocalizedReleaseHighlight(
                        title = "오늘 기준 관리 타임라인 필터",
                        description = "기본적으로 오늘 기록만 표시해 깔끔하게 유지하며 언제든 전체 기록으로 전환 가능합니다."
                    ),
                    LocalizedReleaseHighlight(
                        title = "성장 단계 확인 대화상자",
                        description = "실수로 단계가 변경되지 않도록 카드 직접 칩을 제거하고 전용 확인 창을 제공합니다."
                    ),
                    LocalizedReleaseHighlight(
                        title = "하이브리드 배지 선택기",
                        description = "표준 배지 드롭다운과 사용자 지정 직접 입력을 모두 지원합니다."
                    ),
                    LocalizedReleaseHighlight(
                        title = "적응형 Material 3 시간 선택기",
                        description = "점등 시간 입력을 반응형 M3 TimePicker 대화상자로 업그레이드했습니다."
                    ),
                    LocalizedReleaseHighlight(
                        title = "보관함 경과 일수 그래프",
                        description = "첫 사진 이후 경과 일수를 확인하는 접이식 분석 카드를 추가했습니다."
                    )
                ),
                architecturalSummary = "Android 16 Live Updates • SAF JSON/CSV 내보내기 • 유지보수 정지 엔진 • 48시간 알림"
            ),
            LocalizedReleaseStrings(
                version = "v1.3",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "비공개 카메라 샌드박스, 7일 마일스톤 잠금 및 M3 Expressive 개편",
                date = "2026년 10월",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "비공개 카메라 샌드박스 저장소",
                        description = "직접 촬영한 사진은 앱 전용 비공개 공간에만 저장되어 공용 갤러리를 어지럽히지 않습니다."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Room 자동 사진 등록",
                        description = "촬영하거나 가져온 사진을 날짜, 품종, 단계, 일수, 높이와 함께 자동 등록합니다."
                    ),
                    LocalizedReleaseHighlight(
                        title = "7일 마일스톤 잠금 및 비교",
                        description = "첫 7일은 매일 표시하고 이후에는 7일 간격 마일스톤(1, 7, 14, 21일차...)만 깔끔하게 비교합니다."
                    ),
                    LocalizedReleaseHighlight(
                        title = "M3 Expressive 설정 및 보관함 개편",
                        description = "토널 배지, 오프라인 지표 및 Monet 동적 색상 명칭을 정리했습니다."
                    ),
                    LocalizedReleaseHighlight(
                        title = "업데이트 간 식물 데이터 보존",
                        description = "앱 업데이트 시에도 사용자 품종이 초기화되지 않고 로컬 Room 테이블에 유지됩니다."
                    ),
                    LocalizedReleaseHighlight(
                        title = "스피드 다이얼 카메라 FAB",
                        description = "하나의 카메라 버튼에서 사진 첨부와 일일 촬영 옵션이 부드럽게 펼쳐집니다."
                    ),
                    LocalizedReleaseHighlight(
                        title = "개인정보 요약 아코디언 및 고지 창",
                        description = "설정에서 확장 가능한 개인정보 핵심 요약과 전체 철학 고지 창을 제공합니다."
                    )
                ),
                architecturalSummary = "격리된 사진 저장소 • 7일 잠금 엔진 • 100% 오프라인 Room SQLite • M3 Expressive"
            ),
            LocalizedReleaseStrings(
                version = "v1.2",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "공식 대마초 아이콘, 탄력적 하단 탐색 및 폼 다듬기",
                date = "2026년 10월",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "공식 Google Fonts 대마초 아이콘",
                        description = "Android 13+ 테마 아이콘을 지원하는 네이티브 Material Symbols 벡터 아이콘."
                    ),
                    LocalizedReleaseHighlight(
                        title = "탄력적인 하단 메뉴 바",
                        description = "경쾌한 스프링 바운스 물리 효과와 4개의 인체공학적 탭."
                    ),
                    LocalizedReleaseHighlight(
                        title = "충돌 없는 FAB 배치",
                        description = "식물 추가 및 사진 추가 버튼을 하단 탐색 바와 겹치지 않도록 96.dp 위로 배치했습니다."
                    ),
                    LocalizedReleaseHighlight(
                        title = "새 품종 입력 폼 다듬기",
                        description = "2x2 성장 단계 그리드, 깔끔한 시간 선택 및 둥근 버튼 적용."
                    ),
                    LocalizedReleaseHighlight(
                        title = "설정에 변경 로그 통합",
                        description = "설정 화면 내부에서 업데이트 이력을 바로 확인할 수 있습니다."
                    ),
                    LocalizedReleaseHighlight(
                        title = "알림 엔진 및 테마 저장",
                        description = "전용 알림 아이콘, 높은 우선순위 채널 및 SharedPreferences 테마 저장."
                    )
                ),
                architecturalSummary = "100% 오프라인 Room SQLite • Material 3 Expressive • 외부 의존성 없음"
            ),
            LocalizedReleaseStrings(
                version = "v1.0",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "정식 출시 및 Expressive UI",
                date = "2026년 10월",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "대화형 성장 사진 보관함",
                        description = "수관 사진을 촬영·첨부하고 7일 전후 비교를 제공합니다."
                    ),
                    LocalizedReleaseHighlight(
                        title = "시스템 시계 기반 광주기 HUD",
                        description = "18/6, 12/12, 20/4 광주기용 시작, 일시정지, 초기화 제어 게이지."
                    ),
                    LocalizedReleaseHighlight(
                        title = "GitHub 스타일 관리 히트맵",
                        description = "16주, 월간, 연간 물주기 및 양분 기록 시각화 그리드."
                    ),
                    LocalizedReleaseHighlight(
                        title = "오프라인 텍스트 보고서 내보내기",
                        description = "클라우드 없이 깔끔한 .txt 재배 기록을 생성하고 공유합니다."
                    )
                ),
                architecturalSummary = "100% 기기 내 Room DB • 클라우드 의존성 없음 • Material 3 Expressive"
            ),
            LocalizedReleaseStrings(
                version = "v0.9",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "광주기 엔진 및 스마트 알림",
                date = "2026년 10월",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "재배 주기 프리셋",
                        description = "유묘기, 생장기 (18/6), 개화기 (12/12), 오토플라워 (20/4) 사전 구성 루틴."
                    ),
                    LocalizedReleaseHighlight(
                        title = "정확한 로컬 알람",
                        description = "인터넷 연결 없이 물주기 일정과 광주기 전환 알림 제공."
                    )
                ),
                architecturalSummary = "안정적인 백그라운드 추적을 위해 Android 시스템 시계와 동기화되었습니다."
            ),
            LocalizedReleaseStrings(
                version = "v0.8",
                badgeKind = ReleaseBadgeKind.FOUNDATION,
                releaseTitle = "핵심 기반 및 Monet 테마",
                date = "2026년 10월",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "플로팅 하단 메뉴 스캐폴드",
                        description = "한 손 조작에 최적화된 깔끔한 부유형 탐색 바."
                    ),
                    LocalizedReleaseHighlight(
                        title = "동적 색상 및 다크 모드",
                        description = "다크/라이트 모드 및 Android 12+ 배경화면 동적 색상 완벽 지원."
                    )
                ),
                architecturalSummary = "그라데이션 배제 • 고대비 평면 서피스 • 깔끔한 Material 3 타이포그래피."
            )
        )
    )
}
