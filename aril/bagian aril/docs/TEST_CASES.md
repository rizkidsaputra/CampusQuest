# Skenario penerimaan target dan bukti baseline

Ini daftar **skenario**, bukan hasil test yang sudah dijalankan.
Hasil eksekusi baseline dicatat terpisah di [PROJECT_STATUS](PROJECT_STATUS.md).
Rumus mengikuti [BUSINESS_RULES](BUSINESS_RULES.md).

| ID | Tindakan | Hasil target |
|---|---|---|
| AUTH-01 | login kedua role | HttpSession berisi identitas/role sesuai |
| AUTH-02 | mahasiswa mengakses operasi Asdos | ditolak pada server/koordinator |
| AUTH-03 | session tidak ada/berakhir; password salah | login diperlukan atau galat generik |
| QUE-01 | Asdos buat quest dengan dua kategori skill benar | dapat dilihat mahasiswa |
| QUE-02 | kedua skill sama kategori | ditolak |
| QUE-03 | edit konfigurasi sesudah submit | ditolak menurut default keputusan |
| QUE-04 | deactivate quest | tidak dapat dimulai baru; riwayat tetap |
| QUE-05 | urut deadline lewat comparator | urut sesuai deadline; aturan tie ditetapkan |
| SUB-01 | mulai lalu submit URL Drive valid | timestamp tersimpan; SUBMITTED |
| SUB-02 | edit URL sebelum deadline dan belum dinilai | URL dan submittedAt diperbarui |
| SUB-03 | now == deadline; now > deadline | pertama diterima, kedua ditolak |
| SUB-04 | URL HTTP, host tiruan, userinfo, path kosong | ditolak |
| SUB-05 | mahasiswa A mengubah progress B | ditolak tanpa membocorkan data |
| STA-01 | lewat deadline, belum submit | FAILED |
| STA-02 | sudah submit, Asdos belum nilai sesudah deadline | tetap SUBMITTED |
| GRD-01 | score -1 atau 101 | ditolak tanpa perubahan parsial |
| GRD-02 | HARD score 80 | 100 EXP, masing-masing skill 1 poin |
| GRD-03 | koreksi 80→50→0 | satu Assessment; tetap 100 EXP dan masing-masing 1 poin |
| GRD-04 | nilai 0 pada EASY | GRADED, 25 EXP, masing-masing 1 poin |
| GRD-05 | belum dinilai | belum mendapat reward |
| LVL-01 | totalExp 0/99/100/199/200 | level 1/1/2/2/3 |
| SKL-01 | poin 0/1/2/3/5/6 | UNRANKED/NOVICE/NOVICE/APPRENTICE/APPRENTICE/ADEPT |
| ACH-01 | graded 0→1 | FIRST_STEP berubah menjadi earned |
| ACH-02 | graded 9→10 | QUEST_HUNTER earned |
| ACH-03 | on-time graded 4→5 | DEADLINE_MASTER earned |
| ACH-04 | salah satu skill, termasuk adventurer, 5→6 | SKILL_SPECIALIST earned |
| DB-01 | simpan lalu restart/reload | data users/quests/progress/assessment tetap ada |
| DB-02 | JDBC gagal di tengah grading | tidak ada state parsial/reward semu |
| REG-01 | submit/grade ganda atau bersamaan | pasangan progress unik dan satu assessment, reward tidak ganda |
| WEB-01 | seluruh alur pada JSP/Servlet/MySQL | halaman dinamis, hasil konsisten dengan model |
| REG-02 | Kirim pilihan difficulty atau skill yang tidak dikenal | respons validasi 400, bukan 500; judul/deskripsi tetap terlihat |
| REG-03 | Quest dengan deadline pecahan detik sudah dikumpulkan; ubah hanya judul | judul tersimpan, deadline asli tetap; perubahan deadline nyata tetap ditolak |
| REG-04 | Clock aplikasi disetel melewati deadline | halaman menampilkan FAILED dan tidak menawarkan start/submit |
| REG-05 | Quest dinonaktifkan setelah dimulai mahasiswa | tidak direkomendasikan di dashboard; riwayat/detail tetap dapat diakses |

Default edit/deadline/URL berasal dari [DECISIONS](DECISIONS.md), bukan detail eksplisit laporan.
Saat implementasi, tambahkan test domain, DAO integration MySQL dan request/session sesuai risiko yang diuji.
DomainTest, JdbcServiceTest dan NativeHttpTest memeriksa implementasi aktif. Test kalkulator starter lama disimpan sebagai arsip.

[Development](DEVELOPMENT.md) · [Blueprint](CLASS_BLUEPRINT.md) · [Indeks](INDEX.md)
