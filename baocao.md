# Nhật Ký Thực Hiện Bài Tập Số 2: Vibe Coding Ứng Dụng Android "Neon 2048" Với AI Studio

| Thông tin | Chi tiết |
| :--- | :--- |
| **Học phần** | Phát triển ứng dụng trên thiết bị di động (Android) · Mã `TEE0419` · Lớp `59KMT` |
| **Sinh viên thực hiện** | Mông Chí Thành |
| **Mã số sinh viên** | `K235480106066` |
| **Lớp sinh hoạt** | `K59KTP.K01` |
| **Tên sản phẩm** | **Neon 2048** *(Dark Cyberpunk Edition)* |
| **Kho lưu trữ GitHub** | <https://github.com/k235480106066-bot/neon-2048-android> |
| **Ngày thực hiện** | 30/12/2026 |

---

## 1. Ý tưởng ban đầu và yêu cầu đặt ra

### Ý tưởng sản phẩm
Em lựa chọn xây dựng một tựa game giải đố quen thuộc nhưng được thiết kế lại theo phong cách thị giác nổi bật: **Neon 2048 (Dark Cyberpunk Edition)** chạy trực tiếp (native) trên điện thoại Android bằng **Kotlin + Jetpack Compose + Material 3**.

### Các yêu cầu đặt ra ngay từ đầu
- **Giao diện (UI/UX):** Phong cách tối sâu (`#090A14`) kết hợp viền phát sáng Neon (Cyan `#00F0FF`, Pink `#FF2A85`, Purple `#B026FF`, Yellow `#FFE600`), bàn cờ 4×4 luôn giữ tỉ lệ vuông trên mọi màn hình dọc, cỡ chữ tự co giãn với các ô số lớn (`128`, `2048`, `16384`...).
- **Luật chơi chuẩn 2048:** Vuốt 4 hướng (Lên, Xuống, Trái, Phải), mỗi ô chỉ gộp tối đa 1 lần trong một lượt vuốt (ví dụ `[2, 2, 2, 2]` vuốt trái thành `[4, 4, 0, 0]`); chỉ sinh ô mới (90% số `2`, 10% số `4`) khi bàn cờ thực sự thay đổi.
- **Tính năng hỗ trợ người chơi:**
  - Hiển thị điểm hiện tại (`SCORE`) và tự động lưu kỷ lục cao nhất (`BEST`) lâu dài bằng `SharedPreferences`.
  - Nút **Hoàn tác (Undo) 1 bước** (tự động vô hiệu hóa khi chưa có nước đi hợp lệ).
  - Nút **Chơi mới (New Game)** khởi tạo lại bàn cờ ngay lập tức.
  - Hộp thoại **CHIẾN THẮNG!** khi đạt ô `2048` lần đầu (cho phép chọn *Chơi tiếp* hoặc *Chơi mới*) và hộp thoại **GAME OVER** khi hết nước đi.
- **Yêu cầu kỹ thuật:** Không dùng thư viện bên thứ ba phức tạp để dễ dàng clone từ GitHub về **Android Studio** và biên dịch ngay ra tệp **`.apk`**.

---

## 2. Bước 1. Xây dựng và tinh chỉnh Prompt với AI (Gemini)

Em sử dụng **Google Gemini** (`https://gemini.google.com/app`) để trao đổi qua lại trong 2 lượt nhằm phân tích kỹ luật chơi, cấu trúc file Android Studio, các ràng buộc Gradle (`compileSdk = 35`, `minSdk = 24`) và tránh lỗi phụ thuộc thư viện:

- **Lượt 1 (Đưa ý tưởng thô):** Mô tả ý tưởng game 2048 phong cách Dark Cyberpunk, bàn cờ 4×4, Undo, Best Score, Win/Game Over và nhờ Gemini phân tích các chi tiết cần bổ sung (cơ chế gộp 1 lần/lượt, ngưỡng vuốt `pointerInput`, lưu `SharedPreferences`, tách lớp Engine khỏi UI).
- **Lượt 2 (Tổng hợp prompt hoàn chỉnh):** Yêu cầu Gemini tổng hợp thành một prompt duy nhất, đầy đủ thông tin dự án (`com.tnut.neon2048`), tách riêng 3 file Kotlin (`Game2048Engine.kt`, `NeonTheme.kt`, `MainActivity.kt`), các file Gradle, `AndroidManifest.xml` và `README.md` có đầy đủ thông tin tác giả để dán thẳng vào **Google AI Studio**.

### Ảnh minh chứng Bước 1 (Trao đổi và tinh chỉnh Prompt trên Gemini)

<img src="images/01-y-tuong-prompt.png" width="850" alt="Bước 1 - Xây dựng và tinh chỉnh prompt trên Gemini">

### Prompt cuối cùng sử dụng cho Google AI Studio

```text
Bạn là một chuyên gia lập trình Android (Kotlin + Jetpack Compose + Material 3). Hãy sinh trọn bộ mã nguồn hoàn chỉnh cho ứng dụng game "Neon 2048" (phong cách Dark Cyberpunk) để tôi mở, chạy và build file APK trực tiếp bằng Android Studio mà không cần cài thêm thư viện bên thứ ba.

1. Thông tin dự án & Cấu hình Android Studio:
- Tên ứng dụng: Neon 2048 | Package name: com.tnut.neon2048
- Ngôn ngữ & UI: Kotlin, Jetpack Compose, Material 3
- Cấu hình build: Gradle Kotlin DSL (build.gradle.kts), compileSdk = 35, minSdk = 24, targetSdk = 35
- Lưu trữ Best Score bằng SharedPreferences.

2. Cấu trúc mã nguồn cần xuất đầy đủ (KHÔNG rút gọn):
- settings.gradle.kts, build.gradle.kts, app/build.gradle.kts, app/src/main/AndroidManifest.xml
- app/src/main/java/com/tnut/neon2048/Game2048Engine.kt (logic 4x4, gộp 1 lần/lượt, Undo 1 bước, Win 2048, Game Over)
- app/src/main/java/com/tnut/neon2048/NeonTheme.kt (bảng màu Dark Cyberpunk cho các ô từ 2 đến >2048)
- app/src/main/java/com/tnut/neon2048/MainActivity.kt (Header NEON 2048 + SCORE/BEST, nút Hoàn tác & Chơi mới, bàn cờ 4x4 vuông, detectDragGestures, animation pop nhẹ, Dialog Win & Game Over)
- README.md giới thiệu dự án và thông tin tác giả: Mông Chí Thành - MSSV: K235480106066 - Lớp: K59KTP.K01 (Học phần Lớp 59KMT – TNUT).
```

---

## 3. Bước 2. Sinh mã nguồn bằng Google AI Studio và Push lên GitHub

### 3.1. Sinh mã nguồn trên Google AI Studio
Em mở **Google AI Studio** (`https://aistudio.google.com/prompts/new_chat`), dán nguyên văn prompt đã tinh chỉnh ở Bước 1 và bấm **Run**. Google AI Studio đã sinh trọn bộ 8 tệp dự án hoàn chỉnh (`10,147 tokens`), bao gồm cấu hình Gradle Kotlin DSL, `AndroidManifest.xml`, 3 tệp mã nguồn Kotlin (`Game2048Engine.kt`, `NeonTheme.kt`, `MainActivity.kt`) và tệp `README.md`.

<img src="images/02-aistudio-sinh-code.png" width="850" alt="Bước 2 - Google AI Studio sinh mã nguồn Kotlin Jetpack Compose">

### 3.2. Tạo kho lưu trữ Public và Push mã nguồn lên GitHub
Sau khi lưu toàn bộ tệp mã nguồn vào thư mục dự án `neon-2048-android` kèm bộ Gradle Wrapper chuẩn (`gradlew`, `gradlew.bat`, `gradle-wrapper.properties`), em tạo kho lưu trữ **Public** tại <https://github.com/k235480106066-bot/neon-2048-android> và thực hiện đẩy mã nguồn lên nhánh `main`:

```bash
git init
git branch -M main
git remote add origin https://github.com/k235480106066-bot/neon-2048-android.git
git add .
git commit -m "Initial commit: Neon 2048 Android app generated with Google AI Studio"
git push -u origin main
```

<img src="images/03-push-github.png" width="850" alt="Bước 2.3 - Mã nguồn Neon 2048 đã được push lên GitHub Public">

---

## 4. Bước 3. Mở dự án và biên dịch APK bằng Android Studio

Em mở thư mục dự án `neon-2048-android` bằng **Android Studio 2026.2.3**, tiến hành đồng bộ Gradle và biên dịch tệp cài đặt APK (`.\gradlew.bat assembleDebug` / **Build → Build APK(s)**).

### Các lỗi nhỏ phát hiện khi kiểm tra & biên dịch thực tế (và cách khắc phục)
Trong quá trình kiểm tra mã nguồn do AI sinh ra trước và trong lúc biên dịch, em phát hiện và xử lý thành công **2 lỗi thực tế**:
1. **Lỗi biên dịch Kotlin ở `Game2048Engine.kt` (dòng 44):** AI sinh `val workingBoard = currentState.board.map { it.toMutableList() }` trả về `List<MutableList<Int>>` (bất biến ở danh sách ngoài) nên không gán lại được hàng `workingBoard[r] = ...`. **Khắc phục:** thêm `.toMutableList()` ở cuối dòng → biên dịch thành công ngay lập tức.
2. **Lỗi bắt cử chỉ vuốt trong Jetpack Compose ở `MainActivity.kt`:** `onSwipe` nằm trong `Modifier.pointerInput(Unit)` sẽ giữ closure `gameState` cũ sau lượt vuốt đầu tiên. **Khắc phục:** bọc `val currentOnSwipe by rememberUpdatedState(onSwipe)` trong `GameBoard` giúp mọi lượt vuốt liên tiếp đều mượt mà và chính xác.

Sau khi sửa xong, Gradle biên dịch thành công **`BUILD SUCCESSFUL`** và tạo ra tệp **`app/build/outputs/apk/debug/app-debug.apk`** dung lượng **9,485,073 bytes (~9.05 MB)**.

### Ảnh minh chứng Bước 3 (Android Studio mở dự án và biên dịch thành công `app-debug.apk`)

<img src="images/04-android-studio-build.png" width="850" alt="Bước 3 - Biên dịch thành công app-debug.apk trong Android Studio">

---

## 5. Bước 4. Chạy thử ứng dụng trên Máy ảo Android Emulator

Em khởi tạo máy ảo Android **`medium_phone`** (Android 16 / API 36, Google Play `x86_64`, tăng tốc phần cứng WHPX), cài đặt tệp `app-debug.apk` vừa biên dịch lên máy ảo và thực hiện chơi thử nhiều lượt vuốt theo cả 4 hướng:

- **Kiểm chứng giao diện:** Tiêu đề `NEON 2048` phát sáng Cyan & Pink rõ nét, bàn cờ 4×4 vuông vắn, màu sắc các ô thay đổi nổi bật theo giá trị (`2` Cyan, `4` Xanh dương điện, `8` Chàm, `16` Tím neon...).
- **Kiểm chứng chức năng:**
  - Vuốt 4 hướng gộp ô chuẩn luật, điểm `SCORE` tăng đúng theo giá trị ô vừa gộp (`56`).
  - `BEST` tự động lưu kỷ lục (`208`) qua `SharedPreferences`, giữ nguyên sau khi khởi động lại ứng dụng.
  - Nút **Hoàn tác** sáng lên khi có nước đi hợp lệ và cho phép lùi 1 bước; nút **Chơi mới** đặt lại bàn cờ bình thường.

### Ảnh minh chứng Bước 4 (Toàn màn hình Android Studio + Máy ảo Android Emulator chạy Neon 2048)

<img src="images/05-app-chay-tren-may-ao.png" width="850" alt="Bước 4 - Toàn màn hình Android Studio và Android Emulator chạy game Neon 2048">

### Ảnh chụp cận cảnh màn hình game Neon 2048 đang chơi trên máy ảo

<img src="images/06-choi-thu-neon-2048.png" width="360" alt="Cận cảnh giao diện chơi thử Neon 2048 trên Android Emulator">

---

## 6. Tổng kết & Bài học rút ra

- **Hiệu quả của Vibe Coding:** Khi đầu tư thời gian tinh chỉnh prompt rõ ràng ngay từ Bước 1 (chỉ rõ package, SDK, kiến trúc tách file và không dùng thư viện thừa), **Google AI Studio** có thể sinh tới ~98% mã nguồn chạy ngay chỉ trong một lần tạo.
- **Vai trò không thể thiếu của kiểm thử thực tế:** AI vẫn có thể mắc các lỗi tinh tế như kiểu `List` vs `MutableList` hoặc stale closure trong `pointerInput(Unit)` của Jetpack Compose. Việc trực tiếp biên dịch bằng **Android Studio** và chạy thử tương tác trên **Android Emulator** giúp phát hiện và khắc phục triệt để trước khi bàn giao sản phẩm.
