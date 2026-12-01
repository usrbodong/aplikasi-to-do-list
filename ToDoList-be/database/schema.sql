-- Database Schema: Aplikasi To-Do List Berbasis Android (SMKN 1 Depok - XII PPLG)
CREATE DATABASE IF NOT EXISTS todolist_db
  CHARACTER SET utf8mb4
  COLLATE utf8mb4_unicode_ci;

USE todolist_db;

-- 1. Tabel Users (Role: user / admin, plus alur pengajuan jadi admin)
CREATE TABLE IF NOT EXISTS users (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nama VARCHAR(100) NOT NULL,
    email VARCHAR(100) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    role ENUM('user', 'admin') NOT NULL DEFAULT 'user',
    admin_request_status ENUM('none', 'pending', 'approved', 'rejected') NOT NULL DEFAULT 'none',
    api_token VARCHAR(64) NULL,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
) ENGINE=InnoDB;

-- 2. Tabel Todos (Kategori: harian, mingguan, bulanan + Timer/Deadline oleh Admin)
CREATE TABLE IF NOT EXISTS todos (
    id INT AUTO_INCREMENT PRIMARY KEY,
    user_id INT NOT NULL COMMENT 'Karyawan pemilik/penerima tugas',
    created_by INT NOT NULL COMMENT 'Pembuat tugas (user sendiri atau admin)',
    judul VARCHAR(150) NOT NULL,
    deskripsi TEXT NULL,
    kategori ENUM('harian', 'mingguan', 'bulanan') NOT NULL DEFAULT 'harian',
    status ENUM('pending', 'in_progress', 'reported', 'approved', 'revision') NOT NULL DEFAULT 'pending',
    deadline_at DATETIME NULL COMMENT 'Batas waktu/timer yang diatur oleh Admin',
    timer_duration_minutes INT NULL COMMENT 'Durasi timer dalam menit jika diset via timer cepat',
    timer_set_by INT NULL COMMENT 'ID Admin yang mengatur waktu/timer',
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    CONSTRAINT fk_todos_user FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE,
    CONSTRAINT fk_todos_creator FOREIGN KEY (created_by) REFERENCES users(id) ON DELETE CASCADE,
    CONSTRAINT fk_todos_timer_admin FOREIGN KEY (timer_set_by) REFERENCES users(id) ON DELETE SET NULL
) ENGINE=InnoDB;

-- 3. Tabel Todo Reports (Laporan penyelesaian tugas oleh User & Review oleh Admin)
CREATE TABLE IF NOT EXISTS todo_reports (
    id INT AUTO_INCREMENT PRIMARY KEY,
    todo_id INT NOT NULL,
    user_id INT NOT NULL,
    catatan_laporan TEXT NOT NULL,
    status_review ENUM('menunggu', 'approved', 'revision') NOT NULL DEFAULT 'menunggu',
    catatan_admin TEXT NULL,
    reviewed_by INT NULL,
    reported_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    reviewed_at DATETIME NULL,
    CONSTRAINT fk_reports_todo FOREIGN KEY (todo_id) REFERENCES todos(id) ON DELETE CASCADE,
    CONSTRAINT fk_reports_user FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE,
    CONSTRAINT fk_reports_reviewer FOREIGN KEY (reviewed_by) REFERENCES users(id) ON DELETE SET NULL
) ENGINE=InnoDB;

-- 4. Tabel Reminders (Pengingat dari Admin ke User -> In-App Alert)
CREATE TABLE IF NOT EXISTS reminders (
    id INT AUTO_INCREMENT PRIMARY KEY,
    todo_id INT NOT NULL,
    admin_id INT NOT NULL,
    user_id INT NOT NULL,
    pesan TEXT NOT NULL,
    is_read TINYINT(1) NOT NULL DEFAULT 0,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_reminders_todo FOREIGN KEY (todo_id) REFERENCES todos(id) ON DELETE CASCADE,
    CONSTRAINT fk_reminders_admin FOREIGN KEY (admin_id) REFERENCES users(id) ON DELETE CASCADE,
    CONSTRAINT fk_reminders_user FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE
) ENGINE=InnoDB;

-- Seeder Akun Awal (Password default kedua akun: "password")
INSERT INTO users (nama, email, password, role, admin_request_status) VALUES
('Admin SanFai', 'admin@sanfai.com', '$2y$10$92IXUNpkjO0rOQ5byMi.Ye4oKoEa3Ro9llC/.og/at2.uheWG/igi', 'admin', 'approved'),
('Keysha Aura Putri', 'karyawan@sanfai.com', '$2y$10$92IXUNpkjO0rOQ5byMi.Ye4oKoEa3Ro9llC/.og/at2.uheWG/igi', 'user', 'none');
