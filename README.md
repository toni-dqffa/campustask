# Aturan Domain CampusTasks

Project ini adalah implementasi sistem daftar tugas (To-Do List) menggunakan bahasa pemrograman Kotlin dengan menerapkan arsitektur domain model. Aturan utama dalam domain ini meliputi:
1. **Task**: Memiliki atribut id, title, description, priority, status, estimatedMinutes, dan tags.
2. **Validasi**: Judul harus 3-80 karakter, estimasi waktu 5-480 menit, dan tag tidak boleh kosong.
3. **Normalisasi**: Semua teks input (title, description, tag) dirapikan menggunakan `.trim()`. Deskripsi kosong akan diubah menjadi `null`. Tag akan diubah menjadi huruf kecil dan dipastikan unik.
4. **Behavior**: Perubahan status tugas (`markInProgress` dan `markDone`) selalu mengembalikan instance salinan baru (immutable).

---

## Cara Menjalankan Test
1. Buka folder `app/src/test/java/domain/`.
2. Klik kanan pada folder `domain`.
3. Pilih opsi **"Run 'Tests in 'domain''"** (ikon panah hijau dengan lingkaran).
4. Hasil test akan muncul di panel *Run* bagian bawah Android Studio.

---

## Refleksi Pengerjaan (Pengalaman Belajar)

Pengalaman mengerjakan tugas CampusTasks ini sangat berkesan dan penuh tantangan bagi saya. Pada awalnya, saya sempat merasa kebingungan karena mencari link "baseline repository" yang ternyata tidak ada. Setelah berkonsultasi dan mengonfirmasi bahwa instruksinya telah direvisi untuk membangun project dari nol, saya mulai membuat struktur `Empty Activity` dan melakukan inisialisasi Git untuk mencatat setiap progres pekerjaan.

Melalui tugas ini, saya benar-benar merasakan manfaat dari siklus "Test-First" atau *Test-Driven Development* (TDD). Awalnya terasa aneh karena harus menulis soal ujian (`Test`) terlebih dahulu dan membiarkannya gagal (merah), baru kemudian memikirkan logika kodenya agar bisa lulus (hijau). Namun, perlahan saya menyadari bahwa metode ini justru sangat membantu saya fokus pada "apa yang seharusnya dilakukan oleh kode" sebelum sibuk mengetik kodenya.

Saya belajar banyak tentang pemanfaatan *Data Class*, *Enum Class* untuk `TaskPriority` dan `TaskStatus`, serta cara merapikan (normalisasi) input data menggunakan Kotlin Collection (seperti `.map` dan `.filter`). Momen paling memuaskan adalah ketika menekan tombol 'Run' pada pengujian terakhir dan melihat seluruh 10 skenario *Test Case* (T01 sampai T10) mendapatkan tanda centang hijau secara bersamaan. Tugas ini tidak hanya melatih kemampuan *coding* Kotlin saya, tetapi juga melatih ketelitian dalam membaca spesifikasi dan keberanian dalam mengatasi *error*.