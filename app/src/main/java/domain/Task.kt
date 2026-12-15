package domain
data class Task(
    override val id: String,
    val title: String,
    val description: String?,
    val priority: TaskPriority,
    val status: TaskStatus,
    val estimatedMinutes: Int,
    val tags: Set<String>
) : Identifiable {

    // Fungsi untuk menandai tugas sedang dikerjakan
    fun markInProgress(): Task {
        return this.copy(status = TaskStatus.IN_PROGRESS)
    }

    // Fungsi untuk menandai tugas sudah selesai
    fun markDone(): Task {
        return this.copy(status = TaskStatus.DONE)
    }
}