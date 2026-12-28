# Panduan Push GitHub — Muhammad Rilvandio Febrian

- **Bagian:** Pengerjaan, Validasi Pengumpulan & Pengujian Domain
- **Branch disarankan:** `feat/submission-rilvandio`
- **Jumlah file:** 9 file (5 file Java produksi)

## Konsep PBO & Materi untuk Responsi
- Inheritance `Mahasiswa extends User` (dengan atribut `nim`)
- Komposisi `QuestProgress` -> `Assessment` opsional dan state machine `QuestStatus`
- Validasi URL Google Drive & deadline dengan custom exception `InvalidSubmissionException`
- MVC `SubmissionController` (`/quest/start`, `/quest/submit`, `/submissions`, `/grade`) + `DomainTest`

## Daftar File Bagian Ini (di dalam folder `repo/`)
- `src/main/java/com/campusquest/model/Mahasiswa.java`
- `src/main/java/com/campusquest/model/QuestProgress.java`
- `src/main/java/com/campusquest/enums/QuestStatus.java`
- `src/main/java/com/campusquest/exception/InvalidSubmissionException.java`
- `src/main/java/com/campusquest/controller/SubmissionController.java`
- `src/main/webapp/WEB-INF/views/submissions.jsp`
- `src/test/java/com/campusquest/DomainTest.java`
- `docs/BUSINESS_RULES.md`
- `docs/TEST_CASES.md`

## Cara Push ke Repository GitHub Tim
> Semua file di dalam folder `repo/` sudah mengikuti struktur folder proyek aslinya (`src/main/...`, dll.) dan **tidak bentrok** dengan anggota lain.

1. Clone repository GitHub tim ke laptop (atau `git pull origin main` jika sudah ada):
   ``bash
   git clone <URL_REPO_GITHUB_TIM>
   cd <NAMA_FOLDER_REPO>
   ``
2. Buat branch baru untuk bagianmu:
   ``bash
   git checkout -b feat/submission-rilvandio
   ``
3. Salin **seluruh isi** di dalam folder `repo/` dari ZIP ini ke root repository (pertahankan struktur foldernya).
   *(Catatan: jangan ikut menyalin file `PANDUAN_PUSH.md` ke dalam repo jika tidak diperlukan).*
4. Cek file yang masuk, commit, dan push:
   ``bash
   git status
   git add .
   git commit -m "feat(submission): implement Mahasiswa, QuestProgress, SubmissionController, and domain tests"
   git push -u origin feat/submission-rilvandio
   ``
5. Buka GitHub, buat **Pull Request** dari branch `feat/submission-rilvandio` ke `main`.

## Catatan Urutan Integrasi
- **Tahap 1 (Fondasi):** Mohammad Rizki Dwi Saputra push `06_Mohammad_Rizki_Dwi_Saputra.zip` terlebih dahulu ke `main` (karena berisi `pom.xml`, `web.xml`, konfigurasi DB, dan `BaseController`).
- **Tahap 2 (Fitur):** Anggota 01–05 masing-masing push branch-nya dan buka PR.
- **Tahap 3 (Verifikasi):** Setelah seluruh 6 bagian di-merge ke `main`, proyek menjadi 100% utuh dan siap dijalankan dengan `mvn -B test` atau Apache NetBeans (`F6`). *(Sebelum ke-6 PR selesai di-merge, branch parsial memang belum bisa dikompilasi sendiri karena saling memanggil class antaranggota).*
