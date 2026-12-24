package com.example

import android.content.Context
import android.content.pm.PackageManager
import androidx.test.core.app.ApplicationProvider
import com.example.data.IslamicContentRepository
import com.example.domain.model.PrayerCategory
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class CompleteNamazTest {

    private val repo = IslamicContentRepository()

    @Test
    fun `app name matches Complete Namaz`() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        assertEquals("Complete Namaz", context.getString(R.string.app_name))
    }

    @Test
    fun `manifest declares zero android system or runtime permissions`() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        val pkgInfo = context.packageManager.getPackageInfo(
            context.packageName,
            PackageManager.GET_PERMISSIONS
        )
        val requested = pkgInfo.requestedPermissions ?: emptyArray()
        val systemPermissions = requested.filter { !it.endsWith(".DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION") }
        assertEquals(
            "Expected zero system/runtime permissions, found: ${systemPermissions.joinToString()}",
            0,
            systemPermissions.size
        )
    }

    @Test
    fun `all five daily prayers exist with steps`() {
        val daily = repo.getPrayersByCategory(PrayerCategory.DAILY)
        assertEquals(5, daily.size)
        val ids = daily.map { it.id }.toSet()
        assertEquals(setOf("fajr", "zuhr", "asr", "maghrib", "isha"), ids)
        daily.forEach { prayer ->
            val steps = repo.getStepsForPrayer(prayer.id)
            assertTrue("${prayer.id} should have steps", steps.size >= 15)
        }
    }

    @Test
    fun `all six kalmas have arabic urdu roman and english text`() {
        val kalmas = repo.getSixKalmas()
        assertEquals(6, kalmas.size)
        kalmas.forEach { k ->
            assertTrue("Arabic missing for ${k.id}", k.arabic.isNotBlank())
            assertTrue("Urdu missing for ${k.id}", k.urdu.isNotBlank())
            assertTrue("Roman Urdu missing for ${k.id}", k.romanUrdu.isNotBlank())
            assertTrue("English missing for ${k.id}", k.english.isNotBlank())
        }
    }

    @Test
    fun `janaza includes adult male female and minor child duas`() {
        val steps = repo.getJanazaSteps()
        assertEquals(7, steps.size)
        assertNotNull(steps.firstOrNull { it.id == "janaza_t3_adult" })
        assertNotNull(steps.firstOrNull { it.id == "janaza_t3_boy" })
        assertNotNull(steps.firstOrNull { it.id == "janaza_t3_girl" })
    }

    @Test
    fun `duas include ayat ul kursi and all four quls`() {
        val ids = repo.getAllDuas().map { it.id }.toSet()
        assertTrue("ayat_ul_kursi" in ids)
        assertTrue("qul_kafirun" in ids)
        assertTrue("qul_ikhlas" in ids)
        assertTrue("qul_falaq" in ids)
        assertTrue("qul_nas" in ids)
    }

    @Test
    fun `favorites resolve correctly`() {
        val resolved = repo.resolveFavorites(setOf("fajr", "kalma_1", "ayat_ul_kursi", "wuzu"))
        assertEquals(4, resolved.size)
    }
}
