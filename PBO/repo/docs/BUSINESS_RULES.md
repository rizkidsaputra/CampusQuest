# Aturan bisnis target

Acuan: laporan hlm. 6–8 dan [DECISIONS](DECISIONS.md). Aturan ini menjadi acuan implementasi aktif JSP/Servlet/JDBC.

## Alur dan status

AVAILABLE → IN_PROGRESS → SUBMITTED → GRADED.
Start bersifat pencatatan awal. Untuk request submit tanpa start, tetapkan perilakunya dalam kontrak implementasi; laporan tidak menyatakan start wajib.

Prioritas getStatus(now):
1. Assessment ada: GRADED, termasuk score 0.
2. Pengumpulan ada: SUBMITTED, walau deadline lewat.
3. Deadline lewat tanpa pengumpulan: FAILED.
4. startedAt ada: IN_PROGRESS.
5. Selain itu: AVAILABLE.

Satu mahasiswa dan satu quest memiliki satu QuestProgress. Assessment merupakan bagian opsional progress; koreksi tidak menambah progress atau assessment kedua.

## Quest dan tautan

Quest memiliki creator Asdos, judul, deskripsi, difficulty, deadline, active, satu skill kategori PBO dan satu skill ADVENTURER.
Skill PBO: INHERITANCE, ENCAPSULATION, ABSTRACTION, POLYMORPHISM.
Skill adventurer: PROBLEM_SOLVING, DISCIPLINE, COLLABORATION.

Submit mencatat driveUrl dan submittedAt. Ikuti default deadline/URL/edit/nonaktif dari [keputusan](DECISIONS.md).
Clock aplikasi dipakai untuk operasi bisnis dan keputusan tampilan pada satu request. Waktu disimpan UTC dengan ketelitian TIMESTAMP(6); mengubah judul/deskripsi tidak boleh mengubah pecahan detik deadline yang tidak diedit.
Pengumpulan tidak mengunggah file atau memeriksa izin Drive. Data mahasiswa lain harus dilindungi.

## Penilaian, EXP, dan skill

| Difficulty | EXP per quest yang dinilai |
|---|---:|
| EASY | 25 |
| MEDIUM | 50 |
| HARD | 100 |
| EPIC | 150 |

Assessment menerima score integer 0..100. EXP tidak bergantung pada score.
Setiap assessment memberi 1 poin pada setiap skill terkait quest.
totalExp adalah jumlah EXP dari semua progress yang dinilai; level = 1 + totalExp / 100.

Contoh: quest HARD dinilai 80 → 100 EXP dan 1 poin pada masing-masing skill.
Koreksi 80 → 50 → 0 pada quest yang sama tetap 100 EXP dan masing-masing 1 poin.
Kalkulator starter lama berada di arsip; [CODE_MAP](CODE_MAP.md) menunjuk implementasi aktif.

## Rank dan achievement

| Rank | Poin per skill |
|---|---:|
| UNRANKED | 0 |
| NOVICE | 1–2 |
| APPRENTICE | 3–5 |
| ADEPT | >=6 |

FIRST_STEP: >=1 quest dinilai.
QUEST_HUNTER: >=10 quest dinilai.
DEADLINE_MASTER: >=5 pengumpulan tepat waktu yang dinilai.
SKILL_SPECIALIST: salah satu skill mencapai ADEPT, termasuk skill adventurer sesuai ungkapan laporan.

Reward dan achievement dihitung dari data progress terkini; jangan mengakumulasi reward baru saat request grading/koreksi diulang.
Penyimpanan assessment dan progress harus konsisten saat operasi JDBC gagal.

[Penilaian dan progres](modules/PROGRESSION.md) · [Skenario uji](TEST_CASES.md) · [Indeks](INDEX.md)
