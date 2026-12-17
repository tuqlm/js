package com.example.fastscreentranslator

import android.graphics.Bitmap
import android.util.LruCache

class TranslationCache(maxEntries: Int = 2000) {

    // Tầng 1: Cache câu đã dịch (Key: Câu tiếng Trung đã chuẩn hóa -> Value: Câu tiếng Việt)
    private val textCache = LruCache<String, String>(maxEntries)

    // Tầng 2: Lưu chữ ký (hash) của khung hình trước để phát hiện màn hình đứng yên
    private var lastFrameSignature: Long = 0L

    fun get(chineseText: String): String? {
        return textCache.get(normalize(chineseText))
    }

    fun put(chineseText: String, vietnameseText: String) {
        textCache.put(normalize(chineseText), vietnameseText)
    }

    private fun normalize(text: String): String {
        return text.replace("\\s+".toRegex(), "").trim()
    }

    /**
     * Lấy mẫu 64 điểm ảnh trên màn hình để kiểm tra xem nội dung có thay đổi không.
     * Thời gian chạy: ~0.05ms. Nếu giống hệt khung trước -> trả về false để bỏ qua OCR.
     */
    fun hasFrameChanged(bitmap: Bitmap): Boolean {
        var signature = 1125899906842597L
        val stepX = (bitmap.width / 8).coerceAtLeast(1)
        val stepY = (bitmap.height / 8).coerceAtLeast(1)

        var x = stepX / 2
        while (x < bitmap.width) {
            var y = stepY / 2
            while (y < bitmap.height) {
                signature = 31L * signature + bitmap.getPixel(x, y)
                y += stepY
            }
            x += stepX
        }

        if (signature == lastFrameSignature) {
            return false
        }
        lastFrameSignature = signature
        return true
    }

    fun resetFrameState() {
        lastFrameSignature = 0L
    }
}
