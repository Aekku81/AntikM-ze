CREATE DATABASE IF NOT EXISTS antik_muze
CHARACTER SET utf8mb4
COLLATE utf8mb4_turkish_ci;

USE antik_muze;

CREATE TABLE IF NOT EXISTS kullanicilar (
    id INT AUTO_INCREMENT PRIMARY KEY,
    kullanici_adi VARCHAR(50) NOT NULL UNIQUE,
    sifre VARCHAR(64) NOT NULL,
    rol VARCHAR(10) NOT NULL DEFAULT 'USER'
);

CREATE TABLE IF NOT EXISTS eserler (
    id INT AUTO_INCREMENT PRIMARY KEY,
    ad VARCHAR(150) NOT NULL,
    kategori VARCHAR(30) NOT NULL,
    sanatci VARCHAR(120),
    yil VARCHAR(40),
    aciklama TEXT,
    gorsel_yolu VARCHAR(500)
);

CREATE TABLE IF NOT EXISTS sergiler (
    id INT AUTO_INCREMENT PRIMARY KEY,
    ad VARCHAR(150) NOT NULL,
    aciklama TEXT,
    konum VARCHAR(200),
    baslangic DATE NOT NULL,
    bitis DATE NOT NULL
);

CREATE TABLE IF NOT EXISTS muze_ayarlari (
    id INT PRIMARY KEY,
    ziyaret_saatleri VARCHAR(100) NOT NULL,
    giris_ucreti DECIMAL(10,2) NOT NULL,
    aciklama TEXT NOT NULL
);

INSERT INTO muze_ayarlari
(id, ziyaret_saatleri, giris_ucreti, aciklama)
VALUES
(1, '09:00 - 18:00', 100.00,
'Antik uygarlıklardan günümüze ulaşan eserleri keşfedin.')
ON DUPLICATE KEY UPDATE id=id;

INSERT INTO kullanicilar
(kullanici_adi, sifre, rol)
VALUES
('admin', SHA2('antik123', 256), 'ADMIN')
ON DUPLICATE KEY UPDATE rol='ADMIN';