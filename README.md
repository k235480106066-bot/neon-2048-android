# Neon 2048 (Dark Cyberpunk Edition)

Ứng dụng game giải đố **Neon 2048** trên nền tảng Android với giao diện phong cách **Dark Cyberpunk** phát sáng nổi bật, tương phản cao và hiệu ứng mượt mà. Dự án được thực hiện theo quy trình **Vibe Coding** cùng Gemini & Google AI Studio cho **Bài tập số 2** học phần *Phát triển ứng dụng trên thiết bị di động (Android)*.

> Xem báo cáo & nhật ký thực hiện chi tiết kèm ảnh chụp toàn màn hình từng bước tại: **[`baocao.md`](./baocao.md)**

## Hình ảnh sản phẩm chạy thực tế

| Toàn màn hình Android Studio & Máy ảo | Cận cảnh màn hình chơi Neon 2048 |
| :---: | :---: |
| <img src="images/05-app-chay-tren-may-ao.png" width="540" alt="Android Studio và Emulator chạy Neon 2048" /> | <img src="images/06-choi-thu-neon-2048.png" width="210" alt="Cận cảnh Neon 2048" /> |

---

## Tính năng nổi bật
- **Luật chơi chuẩn 2048:** Hỗ trợ vuốt 4 hướng (Lên, Xuống, Trái, Phải), mỗi ô chỉ gộp tối đa 1 lần trong một lượt vuốt.
- **Hoàn tác (Undo) 1 bước:** Cho phép quay lại trạng thái bàn cờ và điểm số ngay trước nước đi hợp lệ gần nhất.
- **Lưu kỷ lục (Best Score):** Tự động lưu và cập nhật điểm cao nhất bằng `SharedPreferences`.
- **Hộp thoại Chiến thắng & Game Over:** Thông báo khi đạt ô `2048` (cho phép chọn *Chơi tiếp* hoặc *Chơi mới*) và khi hết nước đi.
- **Giao diện Neon tối ưu:** Bảng màu Dark Cyberpunk (`#090A14`, viền phát sáng Cyan `#00F0FF`), bàn cờ 4x4 luôn giữ tỉ lệ vuông, cỡ chữ tự động co giãn cho số lớn (`128`, `2048`, `16384`...).

## Công nghệ sử dụng
- **Ngôn ngữ:** Kotlin 2.0.21
- **Giao diện:** Jetpack Compose & Material 3 (Compose BOM `2024.12.01`)
- **Lưu trữ cục bộ:** `SharedPreferences`
- **Build System:** Gradle Kotlin DSL (`compileSdk = 35`, `minSdk = 24`, `targetSdk = 35`)

## Cấu trúc thư mục dự án
```text
neon-2048-android/
├── build.gradle.kts
├── settings.gradle.kts
├── gradle.properties
├── gradlew / gradlew.bat
├── README.md
├── baocao.md
├── images/
│   ├── 01-y-tuong-prompt.png
│   ├── 02-aistudio-sinh-code.png
│   ├── 03-push-github.png
│   ├── 04-android-studio-build.png
│   ├── 05-app-chay-tren-may-ao.png
│   └── 06-choi-thu-neon-2048.png
└── app/
    ├── build.gradle.kts
    └── src/
        └── main/
            ├── AndroidManifest.xml
            └── java/com/tnut/neon2048/
                ├── Game2048Engine.kt
                ├── NeonTheme.kt
                └── MainActivity.kt
```

## Hướng dẫn mở và Build APK trong Android Studio
1. Clone dự án từ GitHub hoặc mở **Android Studio**, chọn **File → Open** và trỏ tới thư mục gốc `neon-2048-android`.
2. Đợi Gradle đồng bộ hoàn tất (**Sync Project with Gradle Files**).
3. Để chạy trực tiếp trên máy ảo (**Android Emulator**) hoặc thiết bị Android thật: nhấn **Run (`Shift + F10`)**.
4. Để xuất tệp APK cài đặt:
   - Chọn **Build → Build Bundle(s) / APK(s) → Build APK(s)**.
   - Sau khi biên dịch xong, nhấn **locate** trên thông báo để mở thư mục chứa tệp `app/build/outputs/apk/debug/app-debug.apk`.

## Thông tin tác giả
- **Họ và tên:** Mông Chí Thành
- **Mã sinh viên:** K235480106066
- **Lớp:** K59KTP.K01
- **Học phần:** Phát triển ứng dụng trên thiết bị di động (Android) · Mã `TEE0419` · Lớp `59KMT`
- **Trường:** Đại học Kỹ thuật Công nghiệp Thái Nguyên (TNUT)
