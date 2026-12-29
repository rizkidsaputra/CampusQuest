---
tags: [campusquest, fitur, akun]
---
# Pengguna, login, dan akses

User abstract menyimpan id, username dan passwordHash. Asdos/Mahasiswa mengimplementasikan getRole; Mahasiswa memiliki NIM.
CampusQuest.authenticate memakai BCrypt. AuthController menyimpan userId/role ke HttpSession baru setelah login.
SecurityFilter memerlukan session dan token CSRF; koordinator memeriksa actor dari database pada operasi bisnis.

Akun demo idempoten dibuat saat startup jika demo.seed=true. Tidak ada registrasi publik.
UserDAO menjalankan CRUD JDBC. Password/NIM existing tidak ditimpa oleh perubahan konfigurasi seed.

[Peta source](../CODE_MAP.md) · [Development](../DEVELOPMENT.md) · [Quest](QUESTS.md) · [Database](PERSISTENCE_WEB.md)
Tes role/owner/session/CSRF ada di JdbcServiceTest dan NativeHttpTest.
[Indeks](../INDEX.md)
