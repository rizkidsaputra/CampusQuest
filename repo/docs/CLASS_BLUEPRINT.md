# Blueprint class sesuai laporan

Sumber: laporan hlm. 6–11. Status: model, enum, achievement, DAO dan koordinator telah diimplementasikan pada source aktif.
Signature aktual dapat dibaca pada source melalui CODE_MAP; keputusan teknis dirinci pada SOURCE_OF_TRUTH.
Ada perbedaan antara narasi dan gambar laporan: lihat [SOURCE_OF_TRUTH](SOURCE_OF_TRUTH.md).

| Package target | Class/enum | Tanggung jawab |
|---|---|---|
| model | User abstract | id, username, passwordHash; constructor protected; abstract getRole() |
| model | Asdos, Mahasiswa | turunan User; Mahasiswa memiliki nim |
| model | Quest | creator, content, difficulty, deadline, dua skill, active; updateContent, updateConfiguration, deactivate, isPastDeadline, getBaseExp |
| model | QuestProgress | student, quest, startedAt, driveUrl, submittedAt, assessment; start, submit, grade, getStatus, isOnTime |
| model | Assessment | score, gradedBy, gradedAt; validateScore, correctScore, calculateExp(difficulty), calculateSkillPoints() |
| model | StudentProgress | total EXP/level, poin/rank skill, count graded/on-time, daftar achievement |
| service | CampusQuest | ConnectionFactory, clock, snapshot ArrayList lokal transaksi; koordinasi operasi dan role; ID database AUTO_INCREMENT |
| service | QuestDeadlineComparator | Comparator<Quest> untuk urutan deadline |
| achievement | Achievement interface | isEarned(StudentProgress) |
| achievement | FirstStepAchievement, QuestHunterAchievement, DeadlineMasterAchievement, SkillSpecialistAchievement | empat aturan berbeda melalui interface yang sama |
| dao | UserDAO, QuestDAO, QuestProgressDAO | CRUD JDBC/MySQL untuk data model |
| exception | UnauthorizedException, InvalidSubmissionException | pelanggaran role dan kesalahan pengumpulan |
| enums | Role, Difficulty, QuestStatus, Skill, SkillCategory, SkillRank, AchievementCode | nilai domain terkontrol |
| controller | BaseController, AuthController, DashboardController, QuestController, SubmissionController, StudentController | input, session, pemanggilan koordinator, respons/JSP (MVC berbasis Jakarta HttpServlet) |
| web | SecurityFilter, AppContextListener | infrastruktur filter keamanan dan inisialisasi konteks web |

## Operasi koordinator dari laporan

authenticate(username, password), addUser(user), createQuest(), editQuestContent(), editQuestConfiguration(), deactivateQuest(), canDeleteQuest(), deleteQuest(), listQuests(),
startQuest(actorId, questId), submit(actorId, questId, url), grade(actorId, studentId, questId, score),
getStudentProgress(actorId, studentId).
Helper private: findUser(id), requireAsdos(actorId), requireMahasiswa(actorId), getOrCreateProgress().

Parameter lengkap dan tipe hasil mengikuti source CampusQuest. ID dibuat database; collection adalah snapshot per transaksi. Ini merinci rancangan laporan untuk persistence dan request bersamaan.

## Relasi utama

- Asdos dan Mahasiswa mewarisi User.
- CampusQuest mengagregasi kumpulan User, Quest dan QuestProgress.
- Satu Quest memiliki satu creator Asdos dan 0..* QuestProgress.
- Satu Mahasiswa memiliki 0..* QuestProgress; pasangan mahasiswa–quest unik.
- QuestProgress mengomposisi 0..1 Assessment.
- Satu Assessment merujuk satu Asdos penilai.
- StudentProgress merangkum satu Mahasiswa dan membaca kumpulan progress.
- Empat class achievement merealisasikan interface Achievement.
- DAO bergantung pada model untuk pemetaan data.

[Ringkasan diagram target](../diagrams/report-domain.mmd) bukan pengganti signature lengkap.
[Indeks diagram](../diagrams/README.md) membedakan versi Spring Boot, Java murni dan target laporan.

[Arsitektur](ARCHITECTURE.md) · [Peta source aktual](CODE_MAP.md) · [Pembagian tim](TEAM_PLAN.md) · [Indeks](INDEX.md)
