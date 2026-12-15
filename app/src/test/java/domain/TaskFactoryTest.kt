package domain

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class TaskFactoryTest {

    // Ujian T07: Description kalau cuma spasi (blank) harus diubah jadi null
    @Test
    fun T07_description_blank_menjadi_null() {
        val result = TaskFactory.create("Tugas Kuliah", "   ", 60, setOf("kampus"))
        val success = result as CreateTaskResult.Success

        assertNull(success.task.description)
    }

    // Ujian T08: Tag kalau ada spasi berlebih atau ganda, harus bersih dan unik
    @Test
    fun T08_tag_dibersihkan_dan_unik() {
        val tagsKotor = setOf(" kampus ", "kampus", "  Tugas  ", "")
        val result = TaskFactory.create("Tugas Kuliah", "Deskripsi", 60, tagsKotor)
        val success = result as CreateTaskResult.Success

        // Ekspektasi: "kampus" dan "tugas" (huruf kecil, tanpa spasi, tidak ganda)
        assertEquals(setOf("kampus", "tugas"), success.task.tags)
    }

    // Ujian T09: Coba fungsi markDone()
    @Test
    fun T09_markDone_dipanggil_hasilkan_instance_baru() {
        val result = TaskFactory.create("Tugas", "Deskripsi", 60, setOf("tag"))
        val taskAwal = (result as CreateTaskResult.Success).task

        // Panggil fungsi markDone
        val taskBaru = taskAwal.markDone()

        // Yang lama tetap TODO, yang baru jadi DONE
        assertEquals(TaskStatus.TODO, taskAwal.status)
        assertEquals(TaskStatus.DONE, taskBaru.status)
    }
}