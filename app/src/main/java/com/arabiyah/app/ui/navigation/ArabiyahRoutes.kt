package com.arabiyah.app.ui.navigation

import com.arabiyah.app.ui.components.ArabiyahTab

/**
 * Daftar route navigasi untuk seluruh halaman aplikasi Arabiyah.
 */
object ArabiyahRoutes {
    const val LOGIN = "login"
    const val REGISTER = "register"

    const val HOME = "beranda"
    const val MATERIAL_BASE = "materi"
    const val MATERIAL_CATEGORY_ARG = "category"
    const val MATERIAL = "$MATERIAL_BASE?$MATERIAL_CATEGORY_ARG={$MATERIAL_CATEGORY_ARG}"
    const val QUIZ = "kuis"
    const val PROFILE = "profil"
    const val DICTIONARY = "dictionary"

    fun materialRoute(categoryId: String? = null): String {
        return if (categoryId.isNullOrBlank()) {
            MATERIAL_BASE
        } else {
            "$MATERIAL_BASE?$MATERIAL_CATEGORY_ARG=$categoryId"
        }
    }

    fun tabForRoute(route: String?): ArabiyahTab? {
        if (route == null) return null
        return when {
            route == HOME -> ArabiyahTab.BERANDA
            route.startsWith(MATERIAL_BASE) -> ArabiyahTab.MATERI
            route == QUIZ -> ArabiyahTab.KUIS
            route == PROFILE -> ArabiyahTab.PROFIL
            else -> null
        }
    }
}
