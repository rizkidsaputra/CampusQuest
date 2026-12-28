---
tags: [campusquest, fitur, progres]
---
# Penilaian dan progres

Assessment memegang score 0..100, gradedBy dan gradedAt; koreksi memperbarui objek yang sama.
Reward mengikuti [BUSINESS_RULES](../BUSINESS_RULES.md): EXP difficulty setelah dinilai dan 1 poin per skill, termasuk nilai 0.
StudentProgress membaca koleksi progress untuk total EXP, level, poin/rank, count graded/on-time dan achievement.

Empat class merealisasikan Achievement; isEarned dipanggil secara polymorphic.
SKILL_SPECIALIST berlaku pada salah satu skill yang mencapai ADEPT (6 poin).
Tidak ada counter reward incremental yang bisa berlipat pada koreksi atau request grading ulang.

Halaman penilaian: submissions.jsp; halaman progres: progress.jsp.
[Peta source](../CODE_MAP.md) · [QuestProgress](QUESTS.md) · [Akun](ACCOUNTS.md) · [Database](PERSISTENCE_WEB.md)
Tes domain, JDBC dan HTTP memverifikasi koreksi 80→50→0 tetap satu assessment dengan reward difficulty.
[Indeks](../INDEX.md)
