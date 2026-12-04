package com.arabiyah.app.data.model

/**
 * Tiga kategori utama materi pembelajaran di aplikasi Arabiyah.
 */
enum class MaterialCategory(
    val id: String,
    val title: String,
    val arabicLabel: String,
    val description: String,
    val topicCount: Int
) {
    PENGANTAR(
        id = "pengantar",
        title = "Pengantar",
        arabicLabel = "المُقَدِّمَةُ",
        description = "Pengenalan dasar ilmu Nahwu, Sharaf, dan perbedaannya.",
        topicCount = 3
    ),
    NAHWU(
        id = "nahwu",
        title = "Nahwu",
        arabicLabel = "عِلْمُ النَّحْوِ",
        description = "Pembagian kalimah (Isim, Fi'il, Huruf) dan dasar I'rab.",
        topicCount = 4
    ),
    SHARAF(
        id = "sharaf",
        title = "Sharaf",
        arabicLabel = "عِلْمُ الصَّرْفِ",
        description = "Fi'il Madhi, Mudhari', Amr, Wazan, dan Tashrif.",
        topicCount = 4
    );

    companion object {
        fun fromId(id: String?): MaterialCategory? {
            return entries.firstOrNull { it.id == id }
        }
    }
}

/**
 * Ringkasan progress belajar pengguna untuk ditampilkan di Beranda dan Profil.
 */
data class LearningSummary(
    val completedMaterialsCount: Int = 0,
    val totalMaterialsCount: Int = 11,
    val lastStudiedMaterialTitle: String? = null,
    val lastStudiedCategory: MaterialCategory? = null
) {
    val progressFraction: Float
        get() = if (totalMaterialsCount <= 0) {
            0f
        } else {
            (completedMaterialsCount.toFloat() / totalMaterialsCount).coerceIn(0f, 1f)
        }

    val progressPercentage: Int
        get() = (progressFraction * 100).toInt()
}
