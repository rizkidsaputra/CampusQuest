# Pembagian enam anggota — Kelompok 7

Mengikuti laporan Bab V hlm. 14–15. Ini pembagian **rencana**, bukan bukti kontribusi sudah dilakukan.

| Anggota | Bagian | Class/tanggung jawab | Demo minimum |
|---|---|---|---|
| Muhammad Rafly Al Farizky | koordinasi, login, session | CampusQuest, User, Role, UnauthorizedException; koleksi, authenticate dan pemeriksaan actor | login dua role dan akses ditolak |
| Witness Moses Simanjuntak | pengelolaan quest | Asdos, Quest, Difficulty, Skill, SkillCategory, QuestDeadlineComparator | create/edit/deactivate dan urutan deadline |
| Muhammad Rilvandio Febrian | pengerjaan dan submit | Mahasiswa, QuestProgress, QuestStatus, InvalidSubmissionException | start/submit, URL salah, deadline dan status |
| Muhammad Wahyu Firmandana | penilaian dan reward | Assessment; validasi skor, koreksi, penilai/waktu, EXP/poin | score 80→50→0 tetap reward difficulty, tanpa duplikasi |
| Ferdy Athaya Ramadhan | ringkasan dan capaian | StudentProgress, SkillRank, AchievementCode, Achievement dan empat implementasi | agregasi EXP, level, rank dan empat achievement |
| Mohammad Rizki Dwi Saputra | database dan halaman | UserDAO, QuestDAO, QuestProgressDAO, controller MVC (`BaseController`, `AuthController`, `DashboardController`, `QuestController`, `SubmissionController`, `StudentController`), JSP, MySQL/JDBC CRUD | simpan-baca-update-hapus, restart, session dan halaman dinamis |

Nama/NIM resmi lengkap tetap berada pada laporan sumber; tidak perlu menggandakannya di catatan teknis.

## Kerja bersama

Setiap anggota mengimplementasikan, memahami, dan menguji class miliknya; bukan hanya menyerahkan UI.
API antaranggota mengikuti [CLASS_BLUEPRINT](CLASS_BLUEPRINT.md) dan diagram yang sudah diselaraskan.
Perubahan signature/relasi dibahas bersama dan dicatat; seluruh anggota menguji integrasi end-to-end.
Koordinator, pemilik model dan pemilik DAO menetapkan transaksi serta sinkronisasi ArrayList/database sebelum integrasi.

[Roadmap empat minggu](ROADMAP.md) · [Pengujian](TEST_CASES.md) · [Indeks](INDEX.md)
