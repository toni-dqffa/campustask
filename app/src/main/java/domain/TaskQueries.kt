package domain

// 1. Alat mencari tugas yang belum selesai (TODO atau IN_PROGRESS)
fun Iterable<Task>.openTasks(): List<Task> {
    return this.filter { it.status != TaskStatus.DONE }
}

// 2. Alat mengurutkan tugas dari yang paling penting (HIGH -> MEDIUM -> LOW)
fun Iterable<Task>.tasksByPriority(): List<Task> {
    // Enum diurutkan dari belakang ke depan, jadi kita pakai descending
    return this.sortedByDescending { it.priority }
}

// 3. Alat pencari berdasarkan kata kunci (di judul atau deskripsi, tidak peduli huruf besar/kecil)
fun Iterable<Task>.searchByKeyword(keyword: String): List<Task> {
    return this.filter {
        it.title.contains(keyword, ignoreCase = true) ||
                (it.description?.contains(keyword, ignoreCase = true) == true)
    }
}

// 4. Alat pengelompok tugas berdasarkan statusnya
fun Iterable<Task>.groupByStatus(): Map<TaskStatus, List<Task>> {
    return this.groupBy { it.status }
}

// 5. Alat Super (Generic) untuk mencari apa saja yang punya "ID"
fun <T : Identifiable> Iterable<T>.findById(id: String): T? {
    return this.find { it.id == id }
}