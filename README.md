# FastScreenTranslator (Trung -> Việt < 100ms)

Ứng dụng Android biên dịch màn hình thời gian thực từ tiếng Trung sang tiếng Việt hoàn toàn Offline bằng Google ML Kit, tích hợp bộ nhớ đệm 2 tầng (2-Tier Cache) và nút bong bóng nổi dạng mờ.

## Tính năng nổi bật
- **Tốc độ < 100ms**: Giảm tỷ lệ ảnh 1/3, tái sử dụng bộ nhớ Bitmap (Object Pooling), nhận diện khung hình tĩnh (0.05ms) và LRU Cache 2000 câu (< 1ms).
- **Nút bong bóng mờ (Floating Bubble)**:
  - Chạm 1 lần: Bật / Tắt dịch nhanh.
  - Nhấn giữ (> 0.8s): Thoát ứng dụng hoàn toàn.
  - Kéo thả tự do và tự hít vào cạnh màn hình.
- **Tự động build APK trên GitHub**: Tích hợp sẵn `.github/workflows/android.yml` dùng `gradle/actions/setup-gradle` để tự động đóng gói file `app-debug.apk`.

## Cách build file APK trên GitHub
1. Giải nén toàn bộ thư mục này và tải lên repository GitHub của bạn.
2. Vào tab **Actions** trên GitHub -> chọn **Build Android APK** -> bấm **Run workflow** (hoặc tự chạy khi push code).
3. Tải file `FastScreenTranslator-APK.zip` ở mục **Artifacts**, giải nén lấy `app-debug.apk` và cài lên điện thoại Android.
