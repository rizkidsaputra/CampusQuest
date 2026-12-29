# Roadmap target — empat minggu

Mengikuti laporan hlm. 15. Minggu adalah urutan relatif, bukan tanggal deadline resmi.
Status 16 November 2026: implementasi MVP JSP/Servlet/JDBC tersedia dan telah melalui test domain, persistence serta HTTP. Tabel tetap merekam rencana awal laporan; bukan klaim seluruh anggota telah menyelesaikan kontribusinya.

| Tahap | Pekerjaan | Kriteria selesai |
|---|---|---|
| Persiapan / Modul 8 | selaraskan narasi/diagram; verifikasi daftar class, API, versi Tomcat/Servlet/MySQL | satu kontrak aktif dan contoh alur yang disepakati |
| Minggu 1 | fondasi Maven web, package target, model dan enum; skema serta kontrak JDBC | build target; tes model; koneksi database dan rancangan load/save jelas |
| Minggu 2 | quest, start/submit, deadline, assessment, DAO CRUD | alur model tersimpan di MySQL; validasi role/URL/score dan koreksi lulus |
| Minggu 3 | StudentProgress, achievement, JSP/Servlet, HttpSession, integrasi | login → quest → submit → grade → ringkasan lewat web, tahan restart |
| Modul 15 | presentasikan progres JSP dan database | demonstrasi konten dinamis serta penjelasan OOP/JDBC |
| Minggu 4 | regresi, rapikan UI, sinkronkan diagram dan dokumentasi/demo | skenario penerimaan lulus, anggota memahami bagian masing-masing |

## Langkah berikutnya

1. Jalankan demo dan review class bersama enam anggota; bagi pemahaman dan pengujian sesuai TEAM_PLAN.
2. Verifikasi konfigurasi MySQL 8.4 bila itu server yang akan dipakai untuk penilaian.
3. Coba Run/Debug GUI NetBeans dan breakpoint pada komputer anggota.
4. Sinkronkan diagram Draw.io final serta bukti presentasi; pertahankan source dan test sebagai acuan implementasi.
5. Perubahan schema selanjutnya harus memakai migrasi berversi, tanpa reset data kerja.

[Arsitektur](ARCHITECTURE.md) · [Tim](TEAM_PLAN.md) · [Status](PROJECT_STATUS.md) · [Indeks](INDEX.md)
