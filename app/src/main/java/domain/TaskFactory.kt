package domain

import java.util.UUID

object TaskFactory {
    fun create(
        title: String,
        description: String?,
        estimatedMinutes: Int,
        tags: Set<String>
    ): CreateTaskResult {

        // 1. Cek dulu pakai Validator yang tadi kita buat
        val validationResult = TaskValidator.validateTitleAndEstimation(title, estimatedMinutes)
        if (validationResult is CreateTaskResult.Invalid) {
            return validationResult // Kalau gagal, langsung kembalikan error
        }

        // 2. Rapikan Title
        val trimmedTitle = title.trim()

        // 3. Rapikan Deskripsi (Kalau kosong/spasi doang, jadikan null)
        val finalDescription = if (description.isNullOrBlank()) null else description.trim()

        // 4. Rapikan Tag (Bersihkan spasi, jadikan huruf kecil, buang yang kosong, pastikan unik)
        val finalTags = tags.map { it.trim().lowercase() }
            .filter { it.isNotBlank() }
            .toSet()

        // 5. Rakit Task-nya! (Pakai UUID untuk bikin ID acak)
        val newTask = Task(
            id = UUID.randomUUID().toString(),
            title = trimmedTitle,
            description = finalDescription,
            priority = TaskPriority.LOW, // Anggap defaultnya LOW
            status = TaskStatus.TODO,    // Status awal pasti TODO
            estimatedMinutes = estimatedMinutes,
            tags = finalTags
        )

        return CreateTaskResult.Success(newTask)
    }
}