-- ============================================================================
-- Beanzy - Aplikasi Kasir Kedai Kopi (Proyek Kelompok PBO 2, Checkpoint 3)
-- Skrip pembuat database: 5 tabel beserta data contoh.
-- Dirancang untuk XAMPP (MariaDB 10.4 ke atas) dan MySQL 8.
--
-- PERINGATAN: skrip ini menghapus lalu membuat ulang kelima tabel, sehingga
-- semua data di database "beanzy" kembali ke data contoh di bawah.
--
-- Cara menjalankan dengan XAMPP (MySQL harus sudah di-Start di XAMPP Control Panel)
--   A. phpMyAdmin : buka http://localhost/phpmyadmin, pilih tab Import
--                   (di halaman utama, bukan di dalam database), pilih file ini,
--                   lalu klik Import.
--   B. Terminal   : C:\xampp\mysql\bin\mysql.exe -u root < database\beanzy.sql
--
-- Urutan DROP mengikuti ketergantungan foreign key (tabel anak dihapus lebih dulu).
-- ============================================================================

SET NAMES utf8mb4;

CREATE DATABASE IF NOT EXISTS beanzy
    CHARACTER SET utf8mb4
    COLLATE utf8mb4_general_ci;

USE beanzy;

DROP TABLE IF EXISTS item_penjualan;
DROP TABLE IF EXISTS penjualan;
DROP TABLE IF EXISTS pelanggan;
DROP TABLE IF EXISTS menu;
DROP TABLE IF EXISTS pengguna;

-- ---------------------------------------------------------------------------
-- Tabel pengguna (dipakai login pada Checkpoint 5)
-- ---------------------------------------------------------------------------
CREATE TABLE pengguna (
    id            INT AUTO_INCREMENT PRIMARY KEY,
    username      VARCHAR(30)  NOT NULL,
    password_hash VARCHAR(100) NOT NULL,
    peran         ENUM('KASIR', 'PEMILIK') NOT NULL,
    CONSTRAINT uq_pengguna_username UNIQUE (username)
) ENGINE = InnoDB;

-- ---------------------------------------------------------------------------
-- Tabel master pertama: menu
-- Collation _ci membuat nama menu tidak membedakan huruf besar dan kecil,
-- sama seperti MenuDaoMemori.cariNama().
-- ---------------------------------------------------------------------------
CREATE TABLE menu (
    id       INT AUTO_INCREMENT PRIMARY KEY,
    nama     VARCHAR(50)   NOT NULL,
    kategori ENUM('KOPI', 'NON_KOPI', 'MAKANAN') NOT NULL,
    harga    DECIMAL(10,2) NOT NULL,
    status   ENUM('TERSEDIA', 'HABIS') NOT NULL DEFAULT 'TERSEDIA',
    CONSTRAINT uq_menu_nama  UNIQUE (nama),
    CONSTRAINT chk_menu_harga CHECK (harga > 0)
) ENGINE = InnoDB;

-- ---------------------------------------------------------------------------
-- Tabel master kedua: pelanggan (member)
-- ---------------------------------------------------------------------------
CREATE TABLE pelanggan (
    id    INT AUTO_INCREMENT PRIMARY KEY,
    nama  VARCHAR(50) NOT NULL,
    no_hp VARCHAR(13) NOT NULL,
    CONSTRAINT uq_pelanggan_no_hp UNIQUE (no_hp)
) ENGINE = InnoDB;

-- ---------------------------------------------------------------------------
-- Tabel transaksi: penjualan dan item_penjualan
-- Foreign key memakai aturan bawaan (RESTRICT): menu atau pelanggan yang sudah
-- tercatat pada penjualan tidak dapat dihapus.
-- ---------------------------------------------------------------------------
CREATE TABLE penjualan (
    id           INT AUTO_INCREMENT PRIMARY KEY,
    waktu        DATETIME      NOT NULL,
    pengguna_id  INT           NOT NULL,
    pelanggan_id INT           NULL,
    diskon       DECIMAL(10,2) NOT NULL DEFAULT 0,
    uang_bayar   DECIMAL(10,2) NOT NULL,
    status       ENUM('SELESAI', 'DIBATALKAN') NOT NULL DEFAULT 'SELESAI',
    alasan_batal VARCHAR(200)  NULL,
    CONSTRAINT fk_penjualan_pengguna  FOREIGN KEY (pengguna_id)  REFERENCES pengguna (id),
    CONSTRAINT fk_penjualan_pelanggan FOREIGN KEY (pelanggan_id) REFERENCES pelanggan (id)
) ENGINE = InnoDB;

CREATE TABLE item_penjualan (
    id           INT AUTO_INCREMENT PRIMARY KEY,
    penjualan_id INT           NOT NULL,
    menu_id      INT           NOT NULL,
    harga_satuan DECIMAL(10,2) NOT NULL,
    jumlah       INT           NOT NULL,
    CONSTRAINT fk_item_penjualan FOREIGN KEY (penjualan_id) REFERENCES penjualan (id),
    CONSTRAINT fk_item_menu      FOREIGN KEY (menu_id)      REFERENCES menu (id),
    CONSTRAINT chk_item_jumlah   CHECK (jumlah >= 1)
) ENGINE = InnoDB;

-- ============================================================================
-- DATA CONTOH
-- ============================================================================

-- Kata sandi contoh: kasir123 dan pemilik123, disimpan sebagai hash SHA-256
-- (heksadesimal). Metode hash final ditentukan tim pada fitur login (Checkpoint 5);
-- jika berubah, perbarui dua baris ini.
INSERT INTO pengguna (id, username, password_hash, peran) VALUES
    (1, 'kasir',   'f02b7c1e519e4fa436147f7e1399974f9510aa9c8e0cb8be29151eb540f9d214', 'KASIR'),
    (2, 'pemilik', '19412f55c5fec07a10b4702cd19103f93ac1039b6c7a163c05d3b823f497d4ab', 'PEMILIK');

-- 10 menu (5 pertama sama dengan data contoh MenuDaoMemori)
INSERT INTO menu (id, nama, kategori, harga, status) VALUES
    (1,  'Espresso',          'KOPI',     15000, 'TERSEDIA'),
    (2,  'Es Kopi Susu',      'KOPI',     18000, 'TERSEDIA'),
    (3,  'Cappuccino',        'KOPI',     22000, 'HABIS'),
    (4,  'Teh Lemon',         'NON_KOPI', 12000, 'TERSEDIA'),
    (5,  'Roti Bakar Coklat', 'MAKANAN',  16000, 'TERSEDIA'),
    (6,  'Americano',         'KOPI',     17000, 'TERSEDIA'),
    (7,  'Caffe Latte',       'KOPI',     24000, 'TERSEDIA'),
    (8,  'Coklat Dingin',     'NON_KOPI', 20000, 'TERSEDIA'),
    (9,  'Pisang Goreng',     'MAKANAN',  14000, 'TERSEDIA'),
    (10, 'Kentang Goreng',    'MAKANAN',  15000, 'TERSEDIA');

-- 8 pelanggan (nomor HP hanya contoh)
INSERT INTO pelanggan (id, nama, no_hp) VALUES
    (1, 'Aulia Rahmah',    '081234567801'),
    (2, 'Muhammad Fadli',  '081234567802'),
    (3, 'Siti Nurhaliza',  '081234567803'),
    (4, 'Rizky Pratama',   '081234567804'),
    (5, 'Putri Maharani',  '081234567805'),
    (6, 'Ahmad Zaki',      '081234567806'),
    (7, 'Nurul Hidayah',   '081234567807'),
    (8, 'Dewi Anjani',     '081234567808');

-- 4 penjualan contoh. Diskon member 10% dari subtotal.
-- Dipakai untuk memperlihatkan penolakan hapus karena foreign key:
--   menu 1, 2, 3, 4, 5, 6, 10 dan pelanggan 1, 2 sudah punya riwayat (tidak bisa dihapus);
--   menu 7, 8, 9 dan pelanggan 3 sampai 8 belum punya riwayat (bisa dihapus).
INSERT INTO penjualan (id, waktu, pengguna_id, pelanggan_id, diskon, uang_bayar, status, alasan_batal) VALUES
    (1, '2026-12-01 09:15:00', 1, 1,    5200, 50000, 'SELESAI',    NULL),
    (2, '2026-12-01 10:40:00', 1, NULL, 0,    40000, 'SELESAI',    NULL),
    (3, '2026-12-02 11:20:00', 1, 1,    4900, 50000, 'SELESAI',    NULL),
    (4, '2026-12-02 14:05:00', 1, 2,    2200, 20000, 'DIBATALKAN', 'Pelanggan membatalkan pesanan');

INSERT INTO item_penjualan (penjualan_id, menu_id, harga_satuan, jumlah) VALUES
    (1, 2,  18000, 2),
    (1, 5,  16000, 1),
    (2, 1,  15000, 1),
    (2, 4,  12000, 2),
    (3, 6,  17000, 2),
    (3, 10, 15000, 1),
    (4, 3,  22000, 1);
