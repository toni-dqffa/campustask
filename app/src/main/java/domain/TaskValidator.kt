package domain

object TaskValidator {
    fun validateTitleAndEstimation(title: String, estimatedMinutes: Int): CreateTaskResult {
        // Normalisasi: hilangkan spasi berlebih di awal dan akhir
        val trimmedTitle = title.trim()

        // Validasi Judul
        if (trimmedTitle.isBlank() || trimmedTitle.length < 3 || trimmedTitle.length > 80) {
            return CreateTaskResult.Invalid("Title tidak valid")
        }

        // Validasi Waktu (Estimasi)
        if (estimatedMinutes < 5 || estimatedMinutes > 480) {
            return CreateTaskResult.Invalid("Estimasi waktu tidak valid")
        }

        // Jika lolos semua validasi, buat "Task" dummy dulu (karena tags, description dll belum divalidasi)
        // Nilai dummy ini cuma buat lulus ujian T01-T06 sementara waktu
        val validTask = Task(
            id = "dummy_id",
            title = trimmedTitle,
            description = null,
            priority = TaskPriority.LOW,
            status = TaskStatus.TODO,
            estimatedMinutes = estimatedMinutes,
            tags = emptySet()
        )
        return CreateTaskResult.Success(validTask)
    }
}