# proyek-pbo2-B6

Proyek Kelompok Pemrograman Berbasis Objek 2

## Beanzy: Aplikasi Kasir Kedai Kopi

Beanzy adalah aplikasi desktop berbasis Java Swing dengan FlatLaf untuk membantu proses pengelolaan data menu, pelanggan, dan transaksi penjualan kedai kopi.

Proyek ini dikerjakan oleh kelompok B6 untuk mata kuliah Pemrograman Berbasis Objek 2, Program Studi Teknik Informatika, Fakultas Teknologi Informasi, UNISKA Banjarmasin.

## Anggota Kelompok

| No | Nama | NPM |
|---|---|---|
| 1 | Rahmat Ramadhan | 2410010285 |
| 2 | Dhea Novita Amelia Putri | 2410010360 |
| 3 | M. Rizqon | 2410010374 |
| 4 | Muhammad Syahruni | 2310010324 |

## Status Checkpoint

| Checkpoint | Isi | Status |
|---|---|---|
| 1 | Dokumen kebutuhan, use case, skenario, dan activity diagram | Selesai |
| 2 | Class diagram, kerangka MVC, dan halaman Data Menu dengan DAO di memori | Selesai |
| 3 | CRUD dua tabel master (menu dan pelanggan) dengan MySQL | Selesai |
| 4 | Pengujian kegunaan aplikasi, evaluasi, dokumentasi, dan laporan | Sedang dikerjakan |

Pada Checkpoint 3, DAO Menu dan DAO Pelanggan telah dihubungkan dengan MySQL melalui JDBC, sehingga data tidak hilang saat aplikasi ditutup.

## Persyaratan Sistem

Pastikan perangkat telah memiliki:

- JDK 21.
- Apache Maven.
- XAMPP dengan MySQL.
- Apache NetBeans (opsional, untuk pengembangan melalui IDE).
- Koneksi internet saat pertama kali Maven mengunduh dependensi proyek.

## Persiapan Database dengan XAMPP

1. Buka XAMPP Control Panel.
2. Jalankan layanan **MySQL**.
3. Buka phpMyAdmin melalui browser:

   `http://localhost/phpmyadmin`

4. Pilih menu **Import**.
5. Pilih file `database/beanzy.sql` dari folder proyek.
6. Jalankan proses import dan pastikan database `beanzy` beserta tabel-tabelnya berhasil dibuat.

## Konfigurasi Koneksi Database

**Folder utama proyek** adalah folder yang berisi file `pom.xml`. File konfigurasi `config.properties` harus dibuat di folder yang sama dengan `pom.xml`, bukan di dalam folder `src`.

Buat file `config.properties` berdasarkan file contoh `config.example.properties`. Terdapat dua cara untuk membuatnya:

### Cara 1 — Melalui File Explorer (Windows)

1. Buka folder utama proyek Beanzy.
2. Cari file `config.example.properties`.
3. Salin file tersebut, kemudian tempel di folder yang sama.
4. Ubah nama file hasil salinan menjadi `config.properties`.
5. Buka file `config.properties` menggunakan Notepad atau Apache NetBeans.

### Cara 2 — Melalui Terminal

Jalankan perintah sesuai sistem operasi yang digunakan.

**Windows CMD:**

```cmd
copy config.example.properties config.properties
```

**macOS/Linux:**

```bash
cp config.example.properties config.properties
```

Setelah file dibuat, periksa pengaturan koneksi database berikut:

```properties
db.url=jdbc:mysql://localhost:3306/beanzy
db.user=root
db.password=
```

Untuk konfigurasi standar XAMPP, nilai tersebut sudah sesuai dan tidak perlu diubah. `db.password` dibiarkan kosong apabila MySQL XAMPP menggunakan password kosong.

Ubah konfigurasi hanya apabila MySQL pada perangkat menggunakan username, password, atau port yang berbeda.

**Penting:** File `config.properties` merupakan konfigurasi lokal setiap perangkat. File ini harus berada sejajar dengan `pom.xml` dan tidak boleh dimasukkan ke dalam commit atau di-push ke repository GitHub.

## Cara Menjalankan Aplikasi

Pastikan MySQL XAMPP sudah aktif dan file `config.properties` telah dibuat.

### Melalui Terminal

1. Buka terminal pada folder utama proyek.
2. Jalankan perintah berikut untuk membersihkan dan membangun proyek:

```cmd
mvn clean package
```

3. Pastikan proses build berhasil dengan hasil `BUILD SUCCESS`.
4. Jalankan aplikasi menggunakan perintah:

```cmd
mvn exec:java -Dexec.mainClass="id.ac.uniska.pbo2.beanzy.AplikasiBeanzy"
```

### Melalui Apache NetBeans

1. Buka Apache NetBeans.
2. Pilih **File > Open Project**.
3. Arahkan ke folder proyek Beanzy.
4. Klik kanan proyek dan pilih **Clean and Build**.
5. Klik kanan `AplikasiBeanzy.java`, lalu pilih **Run File**.

Setelah berjalan, jendela Beanzy menampilkan tab **Menu** dan **Pelanggan**. Pada kedua tab, pengguna dapat mencari, menambah, mengubah, dan menghapus data. Jika MySQL belum menyala atau `config.properties` belum dibuat, aplikasi menampilkan pesan yang menjelaskan penyebabnya.

## Struktur Proyek

```text
src/main/java/id/ac/uniska/pbo2/beanzy/
│
├── AplikasiBeanzy.java
│
├── config/
│   └── Database.java
│
├── controller/
│   ├── MenuController.java
│   └── PelangganController.java
│
├── dao/
│   ├── DataAksesException.java
│   ├── MenuDao.java
│   ├── PelangganDao.java
│   │
│   ├── jdbc/
│   │   ├── MenuDaoJdbc.java
│   │   └── PelangganDaoJdbc.java
│   │
│   └── memori/
│       ├── MenuDaoMemori.java
│       └── PelangganDaoMemori.java
│
├── model/
│
├── view/
│   ├── JendelaUtama.java (dan .form)
│   ├── PanelMenu.java (dan .form), DialogMenu.java (dan .form), MenuTableModel.java
│   └── PanelPelanggan.java (dan .form), DialogPelanggan.java (dan .form), PelangganTableModel.java
│
├── service/
│
└── util/

database/
└── beanzy.sql

config.example.properties
pom.xml
README.md
```

Keterangan:

- `config/`: mengatur konfigurasi dan koneksi database.
- `controller/`: mengatur alur interaksi antara view dan DAO.
- `dao/`: berisi interface dan kontrak akses data.
- `dao/jdbc/`: implementasi akses data menggunakan JDBC dan MySQL.
- `dao/memori/`: implementasi penyimpanan data di memori.
- `model/`: berisi representasi objek data aplikasi.
- `view/`: berisi tampilan antarmuka aplikasi.
- `service/`: disiapkan untuk pengembangan logika layanan aplikasi.
- `util/`: berisi kelas utilitas pendukung.

## Pola Arsitektur MVC

Beanzy menerapkan pola arsitektur Model-View-Controller (MVC).

- **Model:** merepresentasikan data dan objek dalam aplikasi.
- **View:** bertanggung jawab menyusun komponen antarmuka dan menampilkan data.
- **Controller:** mengatur alur interaksi pengguna dan menghubungkan View dengan DAO.
- **DAO:** memisahkan proses akses data dari bagian aplikasi lainnya.

Controller menggunakan interface DAO agar implementasi penyimpanan data dapat diganti tanpa harus mengubah bagian View. Kegagalan akses data dibungkus dalam `DataAksesException` dan ditampilkan controller sebagai pesan yang mudah dipahami, bukan tumpukan galat.

## Cara Kerja Tim

Pengembangan dilakukan menggunakan Git dan GitHub dengan ketentuan:

1. Setiap tugas dikerjakan pada branch terpisah.
2. Setiap tugas diajukan melalui Pull Request (PR).
3. Perubahan diperiksa oleh anggota kelompok sebelum digabungkan.
4. Penggabungan dilakukan melalui mekanisme Squash and Merge.
5. File konfigurasi lokal seperti `config.properties`, folder `target/`, dan `.idea/` tidak boleh dimasukkan ke dalam commit.

## Deklarasi Penggunaan AI

Dalam pengerjaan proyek Beanzy, kelompok menggunakan Claude (Anthropic) sebagai alat bantu untuk mendukung proses belajar dan pengembangan proyek, termasuk membantu penyusunan dokumentasi, pemeriksaan kode, serta perbaikan penulisan README.

Setiap saran dan hasil yang diperoleh dari penggunaan AI ditinjau kembali oleh anggota kelompok. Tanggung jawab terhadap kode program, dokumentasi, pengujian, dan hasil akhir proyek tetap berada pada masing-masing anggota kelompok.