package domain

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class TaskValidatorTest {

    // Ujian T01: Judul dan Estimasi Valid
    @Test
    fun T01_title_valid_dan_estimasi_valid() {
        val result = TaskValidator.validateTitleAndEstimation("Belajar Kotlin", 60)
        assertTrue(result is CreateTaskResult.Success)

        // Memastikan judul dirapikan (ter-trim)
        val resultTrim = TaskValidator.validateTitleAndEstimation("  Belajar Kotlin  ", 60)
        val success = resultTrim as CreateTaskResult.Success
        assertEquals("Belajar Kotlin", success.task.title)
    }

    // Ujian T02: Judul Kosong (Blank)
    @Test
    fun T02_title_blank() {
        val result = TaskValidator.validateTitleAndEstimation("   ", 60)
        assertTrue(result is CreateTaskResult.Invalid)
    }

    // Ujian T03: Judul Tepat 3 Karakter
    @Test
    fun T03_title_tepat_3_karakter() {
        val result = TaskValidator.validateTitleAndEstimation("abc", 60)
        assertTrue(result is CreateTaskResult.Success)
    }

    // Ujian T04: Judul 81 Karakter
    @Test
    fun T04_title_81_karakter() {
        val longTitle = "a".repeat(81)
        val result = TaskValidator.validateTitleAndEstimation(longTitle, 60)
        assertTrue(result is CreateTaskResult.Invalid)
    }

    // Ujian T05: Estimasi Tepat 5 Menit
    @Test
    fun T05_estimasi_tepat_5_menit() {
        val result = TaskValidator.validateTitleAndEstimation("Tugas Singkat", 5)
        assertTrue(result is CreateTaskResult.Success)
    }

    // Ujian T06: Estimasi 481 Menit
    @Test
    fun T06_estimasi_481_menit() {
        val result = TaskValidator.validateTitleAndEstimation("Tugas Panjang", 481)
        assertTrue(result is CreateTaskResult.Invalid)
    }
}
