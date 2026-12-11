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
 * Vietnamese release history bundle lazily loaded when opening the changelog screen.
 *
 * Yes, even the historical release notes are translated across 28 languages because
 * half-measures stopped being an option three milestones ago.
 */
val VietnameseChangelog: ChangelogStrings by lazy {
    ChangelogStrings(
        screenTitle = "Ghi chú phát hành",
        screenSubtitle = "Những tính năng mới và cải tiến trong PlantHub",
        dialogTitle = "Nhật ký phát hành",
        dialogSubtitle = "Lịch sử phiên bản & nâng cấp kiến trúc",
        closeButton = "Đóng nhật ký phát hành",
        architectureHeader = "Kiến trúc",
        statusCurrent = "HIỆN TẠI",
        statusStable = "ỔN ĐỊNH",
        statusFoundation = "NỀN TẢNG",
        releases = listOf(
            LocalizedReleaseStrings(
                version = "v2.0.1",
                badgeKind = ReleaseBadgeKind.CURRENT,
                releaseTitle = "Chế độ thích ứng tự động cho máy tính bảng & màn hình gập, khung tránh bản lề & bố cục đa cột",
                date = "Tháng 12, 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Bộ máy điểm ngắt & tư thế gập tự động không cần công tắc",
                        description = "Bổ sung bộ máy AdaptiveWindowSpec dùng chung nhận biết khung chứa kết hợp với Jetpack WindowManager WindowInfoTracker để tự động kích hoạt bố cục Compact, Medium (>= 600dp), Expanded (>= 840dp), Book và Tabletop mà không cần chỉnh tay."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Danh sách cây & bộ theo dõi ánh sáng trực tiếp song song",
                        description = "Ghép đôi danh sách cây bên cạnh bộ theo dõi ánh sáng trên máy tính bảng Expanded và thiết bị gập Book, ẩn chip chọn trùng lặp ở chế độ hai khung, thêm hàng Medium 2 cột và chia gọn qua nếp gập Tabletop."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Kho ảnh, Cài đặt & Lưới ngôn ngữ nhiều cột",
                        description = "Nâng cấp Kho ảnh lên lưới thích ứng 2 và 3 cột kèm phân tích song song ở Expanded, sắp xếp Cài đặt thành hai cột cân đối, đồng thời mở rộng lưới chọn ngôn ngữ và giới hạn Lightbox."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Điều hướng tránh bản lề, đảo chiều RTL & tự xuống dòng viên thuốc",
                        description = "Mở rộng thanh dưới nổi với chia tab qua nếp gập dọc, tự động đảo hai khung Book Start/End vật lý trong RTL, thêm FlowRow dự phòng cho nhóm viên thuốc hẹp và giữ màn hình mở đầu cùng khóa sinh trắc học khỏi nếp gấp."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Sửa lỗi thích ứng & bộ kiểm thử xác minh",
                        description = "Khắc phục sai lệch thuộc tính tư thế AdaptiveWindowSpec, phạm vi khối lambda trong Cài đặt và khoảng cách tab tại bản lề Book, được kiểm chứng bằng các bài test Robolectric và unit test mới trong AdaptiveLayoutSpecTest."
                    )
                ),
                architecturalSummary = "KMP AdaptiveWindowSpec • WindowInfoTracker Book & Tabletop • Danh sách + Theo dõi song song • Kho ảnh & Cài đặt đa cột • Đảo bản lề RTL • Phiên bản 2.0.1"
            ),
            LocalizedReleaseStrings(
                version = "v2.0.0",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "Đa ngôn ngữ 28 thứ tiếng, RTL thật, Khóa sinh trắc học & Nút viên thuốc không viền ngoài",
                date = "Tháng 12, 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Bộ bản địa hóa đầy đủ 28 ngôn ngữ",
                        description = "Dịch toàn bộ màn hình, thông báo, chip trực tiếp, hướng dẫn, quyền riêng tư và nhật ký thay đổi sang 28 ngôn ngữ với nhận diện tự động và định dạng số 0–9."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Hỗ trợ RTL thực sự & Bảo vệ chữ viết liền nét",
                        description = "Đồng bộ RTL trực tiếp cho tiếng Ả Rập và Ba Tư, đảo chiều đồng hồ ánh sáng và biểu đồ kho ảnh, cách ly chuỗi Bidi và giữ nguyên biểu tượng Play phổ quát."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Khóa sinh trắc học cho Ứng dụng & Kho ảnh",
                        description = "Bảo vệ kho ảnh và toàn bộ ứng dụng bằng vân tay, khuôn mặt hoặc mã máy với tự động khóa nền và lá chắn chống chụp màn hình FLAG_SECURE."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Nút chọn viên thuốc đàn hồi bỏ khung bao ngoài",
                        description = "Các mục Chủ đề, Monet, Cảnh báo và Chip trực tiếp nay dùng nút viên thuốc nảy lò xo đổi màu mượt mà và bỏ đường viền bao ngoài cho giao diện thoáng gọn."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Dọn dẹp bản ổn định & Xin quyền tự động",
                        description = "Gỡ bỏ nút thử nghiệm Beta và cây mẫu khởi tạo để cài mới bắt đầu hoàn toàn trống, đồng thời tự động xin quyền thông báo khi bật cảnh báo."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Sửa lỗi, chú thích mã nguồn & bí mật nho nhỏ",
                        description = "Sửa lỗi tranh chấp đóng CSDL và chạm biểu đồ RTL, bổ sung chú thích chi tiết và lặng lẽ giấu vài điều bí mật nho nhỏ cho người thích khám phá."
                    )
                ),
                architecturalSummary = "KMP i18n 28 ngôn ngữ • RTL Thật & Bidi • BiometricPrompt & FLAG_SECURE • Viên thuốc M3 không viền • Khởi đầu sạch • Phiên bản 2.0.0"
            ),
            LocalizedReleaseStrings(
                version = "v1.9.0",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "Chỉnh sửa cây khẩn cấp, tối ưu hiệu năng toàn diện & đánh bóng ổn định",
                date = "Tháng 11 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Chỉnh sửa cây khẩn cấp trong Theo dõi",
                        description = "Thay thế nút Chia sẻ trong Theo dõi bằng luồng xác nhận hai bước Material 3 Expressive gọn nhẹ để bạn sửa tên định danh, giống cây và bộ đếm ngày khi làm lại mà không mất nhật ký chăm sóc hay ảnh hiện có."
                    ),
                    LocalizedReleaseHighlight(
                        title = "SQLite WAL & Khôi phục theo lô",
                        description = "Bật SQLite Write-Ahead Logging và bộ nhớ tạm trên RAM cho Room, gom các thao tác chèn khi khôi phục JSON/CSV/ZIP vào transaction nguyên tử và chuyển sao lưu tự động sang tệp tạm .tmp."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Bộ đếm quang chu kỳ không lãng phí & Tách biệt UI",
                        description = "Kích hoạt bộ đếm 1 giây theo nhu cầu để vườn nhàn rỗi không đánh thức coroutine nào, tính trạng thái quang chu kỳ gọn trên RAM, sửa đồng bộ dịch vụ nền và cô lập tái kết xuất LivePhotoperiodSection."
                    ),
                    LocalizedReleaseHighlight(
                        title = "I/O ngoài luồng chính & Giảm mẫu ảnh Kho ảnh",
                        description = "Chuyển nhập ảnh, kiểm tra tệp, sao lưu trì hoãn và luồng xuất/nhập sang luồng nền đồng thời giới hạn kích thước giải mã ảnh thu nhỏ trong Kho ảnh và biểu đồ."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Định dạng đệm sẵn, Biểu đồ nhiệt giới hạn & Bộ đệm biểu đồ",
                        description = "Bổ sung bộ định dạng ngày/lịch ThreadLocal (lưu đệm NSDateFormatter trên iOS), tính toán biểu đồ nhiệt giới hạn cửa sổ có khóa ô và tái sử dụng bộ đệm Canvas Path/PathEffect."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Sửa lỗi sập ứng dụng & Hoàn thiện âm thầm bên trong",
                        description = "Khắc phục lỗi sập Settings FlowRow NoSuchMethodError, trau chuốt bố cục và khéo léo giấu một chi tiết hình ảnh nhỏ nhận biết trạng thái OS dưới nắp máy cho những ai tinh mắt."
                    )
                ),
                architecturalSummary = "Chỉnh sửa khẩn cấp • SQLite WAL & Room TX theo lô • Bộ đếm theo nhu cầu • Coil giảm mẫu ảnh • Đệm định dạng & Canvas • Phiên bản 1.9.0"
            ),
            LocalizedReleaseStrings(
                version = "v1.8.0",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "Kiến trúc logic kỹ thuật, Chứng nhận kiểm toán bảo mật, Giấy phép mã nguồn mở & Tinh chỉnh hệ thống",
                date = "Tháng 10 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Lõi Kotlin Multiplatform (KMP) & Compose Multiplatform",
                        description = "Chuyển cơ sở dữ liệu Room SQLite (kèm BundledSQLiteDriver), mô hình miền, bộ máy quang chu kỳ, bộ tính biểu đồ nhiệt, token giao diện và các thành phần CMP UI dùng chung vào :shared cho Android, Desktop JVM và iOS."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Làm mới Hướng dẫn tính năng & Căn chỉnh không va chạm",
                        description = "Viết lại Hướng dẫn tính năng với các thẻ gạch đầu dòng thân thiện, phân tách rõ Hướng dẫn đơn giản / Chi tiết kỹ thuật, bỏ gợi ý chạm thừa và thêm giới hạn co giãn linh hoạt cho tiêu đề Cài đặt và Kho ảnh."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Tài liệu logic kỹ thuật toàn diện & Ghi chú kiến trúc trong mã",
                        description = "Bổ sung KDoc và ghi chú toán học chi tiết cho toàn bộ Room DAO, AppDatabase, LightCycleEngine và PlantViewModel nhằm giải thích bộ đếm modulo 24g, bù trôi epoch, khóa ngoại xếp tầng và truy vấn O(1)."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Xác minh bảo mật cách ly ngoại tuyến 100% & Giấy phép MIT",
                        description = "Hoàn tất kiểm toán bảo mật và manifest nghiêm ngặt xác nhận không quyền mạng, không đo từ xa hay rò rỉ bí mật, hộp cát SQLite/ảnh chặt chẽ và phát hành theo giấy phép mã nguồn mở MIT chính thức."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Chế độ Tối tương phản cao & Đảm bảo độ tương phản Monet",
                        description = "Áp dụng nền đặc tươi sáng với chữ tối tương phản cao (#261900 / #00210B) trên biểu ngữ khóa cột mốc Kho ảnh và giai đoạn phát triển, cùng độ sáng 100% cho các tab điều hướng chưa chọn."
                    )
                ),
                architecturalSummary = "Kotlin Multiplatform (:shared Android/Desktop/iOS) • Room KMP & BundledSQLiteDriver • Hướng dẫn tính năng mới • Tài liệu logic kỹ thuật • Token tương phản Monet AAA • Phiên bản 1.8.0"
            ),
            LocalizedReleaseStrings(
                version = "v1.7",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "Hướng dẫn khởi đầu tương tác, Trung tâm Xuất/Nhập thu gọn, Công thái học giống cây & Hệ thống tương phản cao",
                date = "Tháng 10 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Gói sao lưu ZIP toàn vẹn gồm Kho ảnh & Cơ sở dữ liệu",
                        description = "Xuất và khôi phục toàn bộ cơ sở dữ liệu canh tác cùng ảnh cột mốc độ phân giải gốc không nén trong tệp .zip di động, giữ trọn chất lượng hình ảnh khi chuyển thiết bị."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Tự động nhận diện CSV đa năng & Nạp dữ liệu bền bỉ",
                        description = "Tự động nhận diện các bảng CSV độc lập không cần thẻ phân vùng, chuẩn hóa tiêu đề camelCase, snake_case và văn bản thường, đảm bảo không mất dữ liệu nhờ tự động liên kết giống cây chính."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Vòng xoay giới thiệu lần đầu tương tác",
                        description = "Hướng dẫn nhiều bước giải thích bộ đếm quang chu kỳ, sổ chăm sóc M3, kho ảnh và sao lưu di động bằng ngôn ngữ dễ hiểu lẫn kỹ thuật. Có thể xem lại bất cứ lúc nào từ Cài đặt."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Khu vườn trống gọn gàng với Khởi tạo nhanh",
                        description = "Loại bỏ việc tự tạo cây mẫu khi mới cài đặt, mang lại không gian vườn sạch sẽ với nút 'Thêm cây đầu tiên' đặt ở trung tâm."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Trung tâm Xuất/Nhập thu gọn trong Cài đặt",
                        description = "Hợp nhất xuất tệp thủ công, sao lưu ZIP đầy đủ và thao tác khôi phục vào một thẻ 'Xuất/Nhập dữ liệu' có hiệu ứng đóng mở."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Tinh chỉnh giao diện Hồ sơ giống cây mới",
                        description = "Sắp xếp biểu tượng thực vật theo chữ cái, danh sách chọn giá thể M3 Expressive phân tách rõ ràng, nhãn giai đoạn gọn gàng và nút Hủy hình viên thuốc màu đỏ."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Đại tu khả năng đọc trong Chế độ Tối & Monet",
                        description = "Nâng cao độ tương phản chữ trên Thanh menu nổi phía dưới, thẻ Kho ảnh và hộp thoại Đổi giai đoạn phát triển, loại bỏ lỗi chữ tối trên nền tối."
                    )
                ),
                architecturalSummary = "Đóng gói ảnh ZIP độc lập • Tự nhận diện CSV đa bảng • Vòng xoay tính năng • Vườn trống gọn gàng • Trung tâm Xuất/Nhập thu gọn • Danh sách giá thể M3 • Nút Hủy viên thuốc đỏ • Chủ đề Tối/Monet tương phản cao"
            ),
            LocalizedReleaseStrings(
                version = "v1.6.1",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "Động cơ nhập sổ cái canh tác JSON đầy đủ & CSV đa bảng",
                date = "Tháng 10 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Hàng tác vụ Nhập thủ công ghép đôi trong Cài đặt",
                        description = "Thêm hàng 'Nhập / Khôi phục thủ công' ngay dưới phần xuất dữ liệu với các nút viên thuốc bo tròn cho 'Nhập JSON' (tertiaryContainer) và 'Nhập CSV' (outlined)."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Tự động nhận diện CSV đa bảng phổ quát",
                        description = "Triển khai phân tích CSV nhận biết phân vùng # TABLE: PLANTS, CARE_LOGS, PHOTOS và REMINDER_SETTINGS, đồng thời hỗ trợ CSV một bảng."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Hỗ trợ nhiều lược đồ khóa & Cấu trúc bọc ngoài",
                        description = "Xử lý linh hoạt các định dạng sao lưu JSON hỗ trợ cả careLogs/logs, photos/photoEntries và reminderSettings/reminders cùng cấu trúc dữ liệu bọc ngoài."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Tự động liên kết giống cây chính cho Khóa ngoại",
                        description = "Bảo toàn 100% nhật ký chăm sóc và cột mốc bằng cách tự động gắn ID cây cũ chưa liên kết vào giống cây đầu tiên được khôi phục, tránh lỗi ràng buộc SQLite."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Thẻ thay thế ảnh thực vật bền bỉ",
                        description = "Các mục cột mốc thiếu tệp ảnh cục bộ vẫn hiển thị thẻ thực vật đẹp mắt giữ nguyên số ngày, huy hiệu giai đoạn, chiều cao tán lá và ghi chú quan sát."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Xem trước an toàn & Hộp thoại xác nhận trước khi nhập",
                        description = "Kiểm tra và hiển thị chính xác số lượng giống cây, nhật ký chăm sóc, ảnh và lịch nhắc nhở trước khi thay thế dữ liệu để tránh mất dữ liệu ngoài ý muốn."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Mở rộng ngay dòng thời gian lịch sử",
                        description = "Tự động chuyển sổ chăm sóc sang chế độ toàn bộ lịch sử khi nhập dữ liệu để mọi sự kiện tưới nước, phun sương, bón phân và LST hiển thị ngay lập tức."
                    )
                ),
                architecturalSummary = "Nhập JSON & CSV đa bảng • Trình chọn tệp SAF • Nạp nhiều lược đồ khóa • Ánh xạ lại ID giống cây tự động • Thẻ thay thế điểm kiểm tra ảnh • Thay thế CSDL sạch sẽ"
            ),
            LocalizedReleaseStrings(
                version = "v1.6",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "Nhóm nút viền nối liền M3 Expressive, Dịch vụ đếm giờ nền & Thẩm mỹ bo tròn thực vật",
                date = "Tháng 10 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Nhóm nút kết nối có viền Material 3 Expressive",
                        description = "Thiết kế lại nhóm nút kết nối tuân thủ chặt chẽ hướng dẫn M3 Expressive với khung viền, vạch chia bên trong, nén hình dáng độc lập khi nhấn và biến hình mượt mà giữa tròn và vuông khi chọn."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Dịch vụ nền liên tục cho Thẻ trạng thái trực tiếp",
                        description = "Triển khai LightCycleTickerService giúp đồng hồ đếm ngược trực tiếp Android 16 trên thanh trạng thái và màn hình khóa chạy liên tục không đứng hình khi đóng ứng dụng, đồng bộ lại tức thì khi mở lại."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Đồng nhất nhóm nút kết nối trong Cài đặt",
                        description = "Chuyển đổi mục Cảnh báo chăm sóc 2 ngày và Thẻ đếm giờ trực tiếp thành nhóm nút kết nối đồng bộ với Chế độ giao diện và Màu động Monet."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Hộp thoại chuyển giai đoạn phát triển cô đọng",
                        description = "Thiết kế lại hộp thoại Đổi giai đoạn phát triển thành các hàng viên thuốc một dòng nhỏ gọn kèm huy hiệu giờ quang chu kỳ (CircleShape), loại bỏ khoảng trống thừa."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Tinh gọn Tùy chọn chăm sóc cây trồng",
                        description = "Chỉnh sửa các ô thao tác chăm sóc nhanh gọn hơn với khoảng đệm giảm nhẹ và đường nét viên thuốc bo tròn hoàn toàn (24dp và 26dp) cho cảm giác bấm êm tay."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Hộp thoại & Sổ cái chăm sóc bo tròn toàn phần",
                        description = "Nâng cấp danh sách chăm sóc hôm nay, ô nhập điểm kiểm tra Kho ảnh (20dp), căn chỉnh ghi chú quan sát và mọi nút lưu/hủy sang phong cách CircleShape bo tròn hoàn toàn."
                    )
                ),
                architecturalSummary = "Nhóm nút viền M3 Expressive • Đồng bộ nền LightCycleTickerService • Hộp thoại & nút viên thuốc bo tròn • Bộ chọn giai đoạn gọn • Khôi phục đồng hồ không độ trễ"
            ),
            LocalizedReleaseStrings(
                version = "v1.5",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "Nhóm nút M3 Expressive, Thông báo ProgressStyle gợn sóng Android 16 & Chuyển pha báo thức nền",
                date = "Tháng 10 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Thông báo ProgressStyle gợn sóng trên Android 16",
                        description = "Tích hợp Notification.ProgressStyle chính thức của Android 16 (API 36) với các phân đoạn pha và biểu tượng theo dõi động cho thông báo quang chu kỳ, có thanh tiến trình chuẩn dự phòng cho bản cũ."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Nhóm nút kết nối Material 3 Expressive",
                        description = "Nâng cấp Chế độ giao diện (Tối / Sáng / Hệ thống) và Màu động Monet thành nhóm nút kết nối thích ứng với vật lý biến hình khi nhấn và chọn."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Thẩm mỹ bo tròn toàn diện trên Theo dõi & Điều khiển",
                        description = "Tinh chỉnh thao tác Chăm sóc nhanh, điều khiển bộ đếm quang chu kỳ (Bắt đầu, Tạm dừng, Đặt lại, Tiếp tục) và thẻ Ma trận hoạt động (16 tuần, Theo năm, Theo tháng) với hình viên thuốc bo tròn."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Thẻ trạng thái biểu tượng Mặt trời & Mặt trăng + Đếm ngược trực tiếp",
                        description = "Nâng cấp Thẻ trạng thái trực tiếp hiển thị biểu tượng Material Symbols Mặt trời khi Bật đèn và Mặt trăng khi Tắt đèn, đi kèm đồng hồ đếm ngược chạy theo thời gian thực."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Chuyển pha & Đồng bộ AlarmManager chạy nền",
                        description = "Giới thiệu LightCycleAlarmReceiver với báo thức chính xác tại ranh giới pha, ngăn đồng hồ âm (-00:01) bằng cách chuyển pha ngay lập tức và đồng bộ tiết kiệm pin mỗi 1 phút khi đóng ứng dụng."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Thông báo cảnh báo một dòng gọn gàng",
                        description = "Thiết kế lại thông báo tưới nước 48g, bảo trì quang chu kỳ và nhắc chăm sóc thành một dòng súc tích hiển thị tên giống cây và tác vụ cần làm."
                    )
                ),
                architecturalSummary = "Android 16 Notification.ProgressStyle • Nhóm nút kết nối M3 Expressive • Thành phần Theo dõi bo tròn • Đếm ngược trực tiếp Mặt trời/Mặt trăng • Chuyển pha chính xác AlarmManager"
            ),
            LocalizedReleaseStrings(
                version = "v1.4",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "Thông báo Thẻ trạng thái trực tiếp, Xuất toàn bộ CSDL, Tạm dừng bảo trì đèn & Bộ chuyển giai đoạn",
                date = "Tháng 10 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Thông báo Cập nhật trực tiếp & Thẻ thanh trạng thái",
                        description = "Thông báo cập nhật trực tiếp Android 16 hiển thị thẻ trạng thái quang chu kỳ nhỏ gọn theo thời gian thực trên thanh trạng thái và màn hình khóa mà không cần mở khóa máy."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Xuất cơ sở dữ liệu Room ra JSON & CSV",
                        description = "Xuất toàn bộ dữ liệu canh tác cục bộ gồm cây trồng, nhật ký chăm sóc, ảnh và cài đặt ra tệp JSON hoặc CSV đa bảng qua trình chọn thư mục SAF của Android."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Tự động tạm dừng & tiếp tục bảo trì chu kỳ sáng",
                        description = "Đèn quang chu kỳ tự động tạm dừng khi kết thúc pha tối để người trồng chăm sóc và bảo trì cây, đi kèm thông báo riêng và hộp thoại xác nhận trước khi bắt đầu pha sáng hôm sau."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Cảnh báo tưới nước & cấp ẩm mỗi 48 giờ",
                        description = "Trình theo dõi nền đếm thời gian trôi qua từ lần tưới hoặc bón phân gần nhất của từng giống cây và gửi nhắc nhở khi đủ 48 giờ. Bật/tắt linh hoạt kèm nút thử nghiệm ngay."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Dòng thời gian chăm sóc lọc theo ngày trong Theo dõi",
                        description = "Dòng thời gian mặc định chỉ hiển thị chăm sóc hôm nay để giữ giao diện gọn gàng, trong khi toàn bộ lịch sử vẫn được lưu trong Ma trận hoạt động và có thể mở lại chỉ với một chạm."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Hộp thoại Giai đoạn phát triển & Bỏ thẻ chọn nhanh",
                        description = "Loại bỏ các thẻ chạm nhanh trên thẻ cây để tránh đổi nhầm giai đoạn, chỉ cho phép chuyển giai đoạn qua hộp thoại chuyên dụng có xác nhận."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Bộ chọn giá thể lai trong Hồ sơ giống cây mới",
                        description = "Trình tạo giống kết hợp ExposedDropdownMenuBox chứa các giá thể chuẩn (Đất hữu cơ sống, Xơ dừa/Đá trân châu, Thủy canh DWC) cùng ô nhập liệu tự do cho công thức riêng."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Bộ chọn giờ bật đèn Material 3 thích ứng",
                        description = "Thay thế ô nhập số giờ bằng hộp thoại Material 3 TimePicker trực quan hỗ trợ định dạng 12 giờ SA/CH cùng bố cục mặt đồng hồ hoặc bàn phím."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Đường cong số ngày tiến triển tương tác trong Kho ảnh",
                        description = "Thẻ phân tích có thể mở rộng trong Kho ảnh vẽ biểu đồ số ngày tích lũy từ ảnh gốc đầu tiên, cho phép chạm vào từng điểm để xem ảnh thu nhỏ và ngày chụp."
                    )
                ),
                architecturalSummary = "Android 16 Live Updates (POST_PROMOTED_NOTIFICATIONS & Thẻ trạng thái) • Trình xuất SAF JSON/CSV • Động cơ tạm dừng đèn • Bộ lập lịch cảnh báo 48g"
            ),
            LocalizedReleaseStrings(
                version = "v1.3",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "Hộp cát Camera riêng tư, Khóa cột mốc 7 ngày & Đại tu M3 Expressive",
                date = "Tháng 10 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Lưu trữ Camera riêng tư trong hộp cát",
                        description = "Ảnh chụp trực tiếp từ camera hệ thống được lưu nghiêm ngặt vào bộ nhớ hộp cát nội bộ của ứng dụng, không bao giờ làm rác hay lộ sang thư viện ảnh công khai hoặc Google Photos."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Tự động lưu ảnh vào Room",
                        description = "Ảnh hàng ngày chụp qua camera hoặc nhập qua Photo Picker được tự động ghi nhận vào cơ sở dữ liệu Room theo ngày, ID giống cây, giai đoạn phát triển, số ngày và chiều cao tán lá."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Khóa & So sánh cột mốc 7 ngày",
                        description = "Kho ảnh hiển thị ảnh hàng ngày trong 7 ngày đầu tiên, sau đó khóa các ảnh trung gian để tập trung hoàn toàn vào các cột mốc đối chiếu 7 ngày (Ngày 1, 7, 14, 21...)."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Thiết kế lại Cài đặt & Kho ảnh theo M3 Expressive",
                        description = "Giao diện, Cảnh báo cục bộ và Lưu trữ ngoại tuyến được tái cấu trúc với huy hiệu sắc thái, chỉ báo hộp cát trực tiếp và công tắc gọn gàng. Đổi tên thành Màu động Monet."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Bảo toàn dữ liệu cây khi cập nhật ứng dụng",
                        description = "Các giống cây của người dùng được ghi nhớ và giữ nguyên trong bảng Room cục bộ qua các bản cập nhật ứng dụng mà không bị đặt lại về dữ liệu mẫu."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Nút Camera FAB quay số nhanh M3 Expressive",
                        description = "Gộp hai nút FAB trong Kho ảnh thành một nút Camera nhỏ gọn tự biến đổi hình dáng và màu sắc thành biểu tượng đóng khi chạm, mở rộng hai lựa chọn Đính kèm ảnh và Chụp ảnh hàng ngày."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Hộp xếp Quyền riêng tư & Hộp thoại tuyên bố đầy đủ",
                        description = "Thêm phần tóm tắt Quyền riêng tư & Triết lý mở rộng ngay trong Cài đặt, đi kèm hộp thoại đầy đủ điều khoản Solo Vibecoder và chủ quyền dữ liệu ngoại tuyến."
                    )
                ),
                architecturalSummary = "Lưu trữ ảnh riêng tư hộp cát phần cứng • Động cơ khóa cột mốc 7 ngày • SQLite Room ngoại tuyến 100% • Thiết kế M3 Expressive"
            ),
            LocalizedReleaseStrings(
                version = "v1.2",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "Biểu tượng Cần sa chính thức, Điều hướng nảy mượt mà & Trau chuốt biểu mẫu",
                date = "Tháng 10 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Biểu tượng Cần sa chính thức từ Google Fonts",
                        description = "Biểu tượng vector Material Symbols Outlined nguyên bản được xác thực cho Biểu tượng tối giản và theo chủ đề trên Android 13+."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Thanh menu dưới nảy lò xo mượt mà",
                        description = "Vật lý lò xo nảy nhẹ nhàng với hiệu ứng phóng nhẹ và thanh trượt chỉ báo mượt mà, tinh gọn còn 4 tab tiện dụng."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Nút hành động nổi nâng cao",
                        description = "Nút Thêm cây trên màn hình Cây trồng và Đính kèm ảnh trong Kho ảnh nổi cao 96.dp phía trên thanh điều hướng dưới mà không va chạm."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Hoàn thiện biểu mẫu Hồ sơ giống cây mới",
                        description = "Lưới giai đoạn phát triển 2x2 tránh ép chữ, công tắc SA/CH cho giờ bật đèn, nhãn Ghi chú & chiến lược gọn nhẹ và các nút bo tròn toàn phần."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Tích hợp Nhật ký thay đổi trong Cài đặt",
                        description = "Chuyển nhật ký thay đổi và ghi chú phát hành vào Cài đặt với bản xem trước mở rộng và cửa sổ xem toàn bộ lịch sử."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Động cơ thông báo & Lưu giữ chủ đề",
                        description = "Biểu tượng thông báo vector riêng, kênh ưu tiên cao và SharedPreferences lưu bền vững Màu động Monet cùng Chế độ Sáng/Tối."
                    )
                ),
                architecturalSummary = "Cơ sở dữ liệu SQLite Room ngoại tuyến 100% • Thiết kế Material 3 Expressive • Không phụ thuộc ngoài"
            ),
            LocalizedReleaseStrings(
                version = "v1.0",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "Ra mắt chính thức & Giao diện Expressive",
                date = "Tháng 10 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Kho ảnh tiến trình tương tác",
                        description = "Chụp hoặc đính kèm ảnh tán cây có bảo vệ bắt buộc và mở khóa đối chiếu tăng trưởng trước/sau 7 ngày."
                    ),
                    LocalizedReleaseHighlight(
                        title = "HUD Chu kỳ sáng theo đồng hồ hệ thống",
                        description = "Đồng hồ đếm ngược thời gian thực cho quang chu kỳ 18/6, 12/12 và 20/4 với nút Bắt đầu, Tạm dừng và Đặt lại trực quan."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Ma trận biểu đồ nhiệt chăm sóc kiểu GitHub",
                        description = "Lưới hoạt động 16 tuần, theo tháng và theo năm ghi lại số lần tưới nước, phun sương và bón dinh dưỡng hàng ngày."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Trình xuất báo cáo văn bản ngoại tuyến",
                        description = "Tạo và chia sẻ nhật ký canh tác dạng văn bản thuần túy (.txt) gọn gàng mà không cần tài khoản đám mây hay trình theo dõi."
                    )
                ),
                architecturalSummary = "Cơ sở dữ liệu Room 100% trên thiết bị • Không phụ thuộc đám mây • Thiết kế Material 3 Expressive"
            ),
            LocalizedReleaseStrings(
                version = "v0.9",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "Động cơ quang chu kỳ & Cảnh báo thông minh",
                date = "Tháng 10 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Cấu hình sẵn chu kỳ cần sa",
                        description = "Chu trình thiết lập sẵn cho Cây mầm, Sinh trưởng (18/6), Ra hoa (12/12) và Tự ra hoa (20/4)."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Báo thức cục bộ chính xác",
                        description = "Thông báo ngay trên thiết bị cho lịch tưới nước và thời điểm chuyển pha sáng tối mà không cần Internet."
                    )
                ),
                architecturalSummary = "Đồng bộ với đồng hồ hệ thống Android để theo dõi nền bền bỉ."
            ),
            LocalizedReleaseStrings(
                version = "v0.8",
                badgeKind = ReleaseBadgeKind.FOUNDATION,
                releaseTitle = "Nền tảng cốt lõi & Chủ đề Monet",
                date = "Tháng 10 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Khung thanh menu nổi phía dưới",
                        description = "Thanh điều hướng nổi nâng cao giữ màn hình thoáng đãng và thuận tiện thao tác bằng một tay."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Màu động & Chế độ tối",
                        description = "Hỗ trợ đầy đủ Chế độ tối, Chế độ sáng và trích xuất màu động từ hình nền Android 12+."
                    )
                ),
                architecturalSummary = "Hoàn toàn không dùng chuyển sắc • Bề mặt phẳng tương phản cao • Kiểu chữ Material 3 sạch sẽ."
            )
        )
    )
}
