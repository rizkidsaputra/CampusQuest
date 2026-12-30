-- Run as a MySQL administrator. Change the development password for shared machines.
-- Additive: does not drop existing tables or databases.
CREATE DATABASE IF NOT EXISTS campusquest CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
CREATE USER IF NOT EXISTS 'campusquest'@'localhost' IDENTIFIED BY 'campusquest_dev_only';
CREATE USER IF NOT EXISTS 'campusquest'@'127.0.0.1' IDENTIFIED BY 'campusquest_dev_only';
GRANT ALL PRIVILEGES ON campusquest.* TO 'campusquest'@'localhost';
GRANT ALL PRIVILEGES ON campusquest.* TO 'campusquest'@'127.0.0.1';
-- Application creates its own additive schema on first startup.
