package com.arabiyah.app

import com.arabiyah.app.data.model.LearningSummary
import com.arabiyah.app.data.model.MaterialCategory
import com.arabiyah.app.ui.components.ArabiyahTab
import com.arabiyah.app.ui.navigation.ArabiyahRoutes
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class HomeAndNavigationTest {

    @Test
    fun learningSummary_calculatesPercentageSafely() {
        val empty = LearningSummary(completedMaterialsCount = 0, totalMaterialsCount = 11)
        assertEquals(0, empty.progressPercentage)

        val partial = LearningSummary(completedMaterialsCount = 5, totalMaterialsCount = 10)
        assertEquals(50, partial.progressPercentage)

        val zeroTotal = LearningSummary(completedMaterialsCount = 1, totalMaterialsCount = 0)
        assertEquals(0, zeroTotal.progressPercentage)
    }

    @Test
    fun materialCategory_resolvesFromId() {
        assertEquals(MaterialCategory.NAHWU, MaterialCategory.fromId("nahwu"))
        assertEquals(MaterialCategory.SHARAF, MaterialCategory.fromId("sharaf"))
        assertNull(MaterialCategory.fromId("tidak-ada"))
        assertNull(MaterialCategory.fromId(null))
    }

    @Test
    fun arabiyahRoutes_buildsAndMapsTabRoutesCorrectly() {
        assertEquals("materi", ArabiyahRoutes.materialRoute(null))
        assertEquals("materi?category=nahwu", ArabiyahRoutes.materialRoute("nahwu"))

        assertEquals(ArabiyahTab.BERANDA, ArabiyahRoutes.tabForRoute("beranda"))
        assertEquals(ArabiyahTab.MATERI, ArabiyahRoutes.tabForRoute("materi?category={category}"))
        assertEquals(ArabiyahTab.KUIS, ArabiyahRoutes.tabForRoute("kuis"))
        assertEquals(ArabiyahTab.PROFIL, ArabiyahRoutes.tabForRoute("profil"))
        assertNull(ArabiyahRoutes.tabForRoute("dictionary"))
    }
}
