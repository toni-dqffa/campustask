package domain

import org.junit.Assert.assertTrue
import org.junit.Test

class TaskQueriesTest {

    // Ujian T10: Search tidak menemukan data menghasilkan empty list
    @Test
    fun T10_search_tidak_menemukan_data() {
        // Kita bikin 1 tugas pura-pura
        val resultCreate = TaskFactory.create("Belajar Kotlin", "Materi dasar", 60, setOf("belajar"))
        val task = (resultCreate as CreateTaskResult.Success).task
        val daftarTugas = listOf(task)

        // Kita cari kata yang TIDAK ADA di judul maupun deskripsi
        val hasilPencarian = daftarTugas.searchByKeyword("Rahasia")

        // Pastikan hasilnya adalah kotak kosong (empty), tidak error/crash
        assertTrue(hasilPencarian.isEmpty())
    }
}