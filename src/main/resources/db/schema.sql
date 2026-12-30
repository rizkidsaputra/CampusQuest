-- Version 1. Additive, does not drop existing data.
CREATE TABLE IF NOT EXISTS schema_version (version INT PRIMARY KEY);
CREATE TABLE IF NOT EXISTS app_lock (id INT PRIMARY KEY);
CREATE TABLE IF NOT EXISTS demo_seed (id INT PRIMARY KEY);
CREATE TABLE IF NOT EXISTS users (
 id INT AUTO_INCREMENT PRIMARY KEY, username VARCHAR(64) NOT NULL UNIQUE,
 password_hash VARCHAR(60) NOT NULL, role VARCHAR(16) NOT NULL, nim VARCHAR(32) UNIQUE,
 CHECK (role IN ('ASDOS','MAHASISWA')), CHECK (role <> 'MAHASISWA' OR nim IS NOT NULL)
);
CREATE TABLE IF NOT EXISTS quests (
 id INT AUTO_INCREMENT PRIMARY KEY, creator_id INT NOT NULL,
 title VARCHAR(160) NOT NULL, description TEXT NOT NULL, difficulty VARCHAR(16) NOT NULL,
 deadline_at TIMESTAMP(6) NOT NULL, pbo_skill VARCHAR(32) NOT NULL,
 adventurer_skill VARCHAR(32) NOT NULL, active BOOLEAN NOT NULL DEFAULT TRUE,
 FOREIGN KEY (creator_id) REFERENCES users(id)
);
CREATE TABLE IF NOT EXISTS quest_progress (
 id INT AUTO_INCREMENT PRIMARY KEY, student_id INT NOT NULL, quest_id INT NOT NULL,
 started_at TIMESTAMP(6) NULL, drive_url VARCHAR(2048), submitted_at TIMESTAMP(6) NULL,
 score INT NULL, graded_by INT NULL, graded_at TIMESTAMP(6) NULL,
 UNIQUE (student_id, quest_id),
 FOREIGN KEY (student_id) REFERENCES users(id), FOREIGN KEY (quest_id) REFERENCES quests(id),
 FOREIGN KEY (graded_by) REFERENCES users(id),
 CHECK (score IS NULL OR (score >= 0 AND score <= 100)),
 CHECK ((drive_url IS NULL AND submitted_at IS NULL) OR (drive_url IS NOT NULL AND submitted_at IS NOT NULL)),
 CHECK ((score IS NULL AND graded_by IS NULL AND graded_at IS NULL) OR
        (score IS NOT NULL AND graded_by IS NOT NULL AND graded_at IS NOT NULL AND submitted_at IS NOT NULL))
);
