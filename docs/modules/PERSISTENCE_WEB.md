---
tags: [campusquest, fitur, jdbc, web]
---
# Database, Servlet, dan JSP

UserDAO, QuestDAO dan QuestProgressDAO memakai JDBC PreparedStatement dengan MySQL-compatible SQL.
Controller MVC (`BaseController`, `AuthController`, `DashboardController`, `QuestController`, `SubmissionController`, `StudentController`) berbasis Jakarta `HttpServlet` mengolah request/HttpSession, memanggil CampusQuest, menangani exception dan meneruskan ke JSP.
`QuestController` juga menyediakan aksi `/quest/delete` khusus Asdos untuk menghapus quest yang belum memiliki progress/submission.
SecurityFilter menyiapkan encoding, pemeriksaan session, CSRF dan header respons.

Database menyimpan users, quests dan quest_progress. Assessment dipersist pada kolom progress (komposisi).
ArrayList yang dibaca DAO hanya snapshot lokal transaksi; tidak dibagikan sebagai cache mutable antarrequest.
Perubahan mengunci app_lock, kemudian commit/rollback. ID memakai AUTO_INCREMENT, bukan counter JVM.

Schema additive dibuat oleh Schema.initialize. Upgrade schema selanjutnya perlu migrasi eksplisit.
Target MySQL 8.4; hasil native yang sudah dijalankan di laptop memakai MariaDB XAMPP pada data terpisah.
JSP dan Servlet memakai Jakarta/Tomcat 10.1; Tomcat 8.5 XAMPP tidak cocok.

[Arsitektur](../ARCHITECTURE.md) · [Development](../DEVELOPMENT.md) · [Akun](ACCOUNTS.md) · [Quest](QUESTS.md) · [Progres](PROGRESSION.md)
[Indeks](../INDEX.md)
