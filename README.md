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

## Fitur Aplikasi

Beanzy menyediakan beberapa fitur utama berikut:

- **Pengelolaan Menu:** menambah, melihat, mengubah, menghapus, dan mencari data menu.
- **Pengelolaan Pelanggan:** menambah, melihat, mengubah, menghapus, dan mencari data pelanggan.
- **Penjualan:** mencatat transaksi penjualan berdasarkan menu dan jumlah pesanan.
- **Laporan Penjualan:** menampilkan riwayat penjualan dengan filter tanggal dan status serta menyediakan ekspor data ke CSV.
- **Rekap Menu:** menampilkan rekap penjualan berdasarkan menu.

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

**Penting:** Mengimpor ulang file `database/beanzy.sql` akan mengatur ulang database ke data contoh. Data yang sebelumnya tersimpan dapat tertimpa atau hilang. Pastikan data penting sudah dicadangkan sebelum melakukan import ulang.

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

Setelah berjalan, jendela utama Beanzy menyediakan lima tab:

1. **Menu**
2. **Pelanggan**
3. **Laporan Penjualan**
4. **Rekap Menu**
5. **Penjualan**

Pengguna dapat mengelola data menu dan pelanggan, mencatat transaksi, melihat laporan penjualan, mengekspor laporan ke CSV, serta melihat rekap penjualan per menu.

Jika MySQL belum menyala atau `config.properties` belum dibuat, aplikasi menampilkan pesan yang menjelaskan penyebabnya.

## Menjalankan Unit Test

Proyek menyediakan unit test untuk memeriksa logika layanan penjualan dan fungsi utilitas.

Untuk menjalankan seluruh unit test, buka terminal pada folder utama proyek dan jalankan:

```cmd
mvn test
```

Maven akan menjalankan pengujian yang tersedia di folder `src/test/java`.

## Struktur Proyek

```text
proyek-pbo2-B6/
│
├── database/
│   └── beanzy.sql
│
├── docs/
│   └── usability/
│       ├── 01-rancangan-pengujian.md
│       ├── 02-lembar-observasi.md
│       ├── 03-rekap-hasil-pengujian.md
│       └── Laporan_Usability_Testing_Beanzy.pdf
│
├── src/
│   ├── main/
│   │   └── java/id/ac/uniska/pbo2/beanzy/
│   │       ├── AplikasiBeanzy.java
│   │       │
│   │       ├── config/
│   │       │   └── Database.java
│   │       │
│   │       ├── controller/
│   │       │   ├── LaporanPenjualanController.java
│   │       │   ├── MenuController.java
│   │       │   ├── PelangganController.java
│   │       │   ├── PenjualanController.java
│   │       │   └── RekapController.java
│   │       │
│   │       ├── dao/
│   │       │   ├── DataAksesException.java
│   │       │   ├── LaporanPenjualanDao.java
│   │       │   ├── MenuDao.java
│   │       │   ├── PelangganDao.java
│   │       │   ├── PenjualanDao.java
│   │       │   ├── RekapDao.java
│   │       │   │
│   │       │   ├── jdbc/
│   │       │   │   ├── LaporanPenjualanDaoJdbc.java
│   │       │   │   ├── MenuDaoJdbc.java
│   │       │   │   ├── package-info.java
│   │       │   │   ├── PelangganDaoJdbc.java
│   │       │   │   ├── PenjualanDaoJdbc.java
│   │       │   │   └── RekapDaoJdbc.java
│   │       │   │
│   │       │   └── memori/
│   │       │       ├── MenuDaoMemori.java
│   │       │       └── PelangganDaoMemori.java
│   │       │
│   │       ├── model/
│   │       │   ├── BarisLaporanPenjualan.java
│   │       │   ├── ItemPenjualan.java
│   │       │   ├── Kategori.java
│   │       │   ├── Menu.java
│   │       │   ├── Pelanggan.java
│   │       │   ├── Pengguna.java
│   │       │   ├── Penjualan.java
│   │       │   ├── Peran.java
│   │       │   ├── RekapMenu.java
│   │       │   ├── StatusMenu.java
│   │       │   └── StatusPenjualan.java
│   │       │
│   │       ├── service/
│   │       │   ├── AturanPenjualanException.java
│   │       │   ├── BarisKeranjang.java
│   │       │   ├── package-info.java
│   │       │   └── PenjualanService.java
│   │       │
│   │       ├── util/
│   │       │   ├── EksporCsv.java
│   │       │   ├── Format.java
│   │       │   └── FormatRupiah.java
│   │       │
│   │       └── view/
│   │           ├── DialogMenu.form
│   │           ├── DialogMenu.java
│   │           ├── DialogPelanggan.form
│   │           ├── DialogPelanggan.java
│   │           ├── JendelaMenu.form
│   │           ├── JendelaMenu.java
│   │           ├── JendelaUtama.form
│   │           ├── JendelaUtama.java
│   │           ├── KeranjangTableModel.java
│   │           ├── LaporanPenjualanTableModel.java
│   │           ├── MenuTableModel.java
│   │           ├── PanelLaporanPenjualan.form
│   │           ├── PanelLaporanPenjualan.java
│   │           ├── PanelMenu.form
│   │           ├── PanelMenu.java
│   │           ├── PanelPelanggan.form
│   │           ├── PanelPelanggan.java
│   │           ├── PanelPenjualan.form
│   │           ├── PanelPenjualan.java
│   │           ├── PanelRekapMenu.form
│   │           ├── PanelRekapMenu.java
│   │           ├── PelangganTableModel.java
│   │           ├── RekapMenuTableModel.java
│   │           └── RupiahRenderer.java
│   │
│   └── test/
│       └── java/id/ac/uniska/pbo2/beanzy/
│           ├── service/
│           │   └── PenjualanServiceTest.java
│           └── util/
│               ├── EksporCsvTest.java
│               └── FormatTest.java
│
├── config.example.properties
├── pom.xml
└── README.md
```

Keterangan:

- `config/`: mengatur konfigurasi dan koneksi database.
- `controller/`: mengatur alur interaksi antara view dan DAO.
- `dao/`: berisi interface dan kontrak akses data.
- `dao/jdbc/`: implementasi akses data menggunakan JDBC dan MySQL.
- `dao/memori/`: implementasi penyimpanan data di memori.
- `model/`: berisi representasi objek data aplikasi.
- `service/`: mengatur logika layanan dan proses bisnis penjualan.
- `util/`: menyediakan fungsi pendukung, termasuk format data dan ekspor CSV.
- `view/`: berisi tampilan antarmuka aplikasi dan model tabel.
- `src/test/`: berisi unit test untuk layanan dan utilitas aplikasi.
- `database/`: berisi file SQL untuk menyiapkan database.
- `docs/usability/`: berisi rancangan, lembar observasi, rekap, dan laporan pengujian kegunaan.

## Pola Arsitektur MVC

Beanzy menerapkan pola arsitektur Model-View-Controller (MVC).

- **Model:** merepresentasikan data dan objek dalam aplikasi.
- **View:** bertanggung jawab menyusun komponen antarmuka dan menampilkan data.
- **Controller:** mengatur alur interaksi pengguna dan menghubungkan View dengan DAO.
- **DAO:** memisahkan proses akses data dari bagian aplikasi lainnya.
- **Service:** menangani logika bisnis yang berkaitan dengan proses layanan aplikasi.

Controller menggunakan interface DAO agar implementasi penyimpanan data dapat diganti tanpa harus mengubah bagian View. Kegagalan akses data dibungkus dalam `DataAksesException` dan ditampilkan controller sebagai pesan yang mudah dipahami, bukan tumpukan galat.

## Dokumentasi Usability Testing

Dokumentasi pengujian kegunaan aplikasi Beanzy tersedia pada folder `docs/usability/`.

Laporan utama:

[Laporan Uji Kegunaan Beanzy (PDF)](docs/usability/Laporan_Usability_Testing_Beanzy.pdf)

Dokumentasi pendukung:

- [Rancangan Pengujian](docs/usability/01-rancangan-pengujian.md)
- [Lembar Observasi](docs/usability/02-lembar-observasi.md)
- [Rekap Hasil Pengujian](docs/usability/03-rekap-hasil-pengujian.md)

Hasil pengujian dan temuan dalam laporan harus berdasarkan sesi pengujian dengan peserta nyata. Contoh simulasi tidak digunakan sebagai hasil pengujian aktual.

## Cara Kerja Tim

Pengembangan dilakukan menggunakan Git dan GitHub dengan ketentuan:

1. Setiap tugas dikerjakan pada branch terpisah.
2. Setiap tugas diajukan melalui Pull Request (PR).
3. Perubahan diperiksa oleh anggota kelompok sebelum digabungkan.
4. Penggabungan dilakukan melalui mekanisme Squash and Merge.
5. File konfigurasi lokal seperti `config.properties`, folder `target/`, dan `.idea/` tidak boleh dimasukkan ke dalam commit.

## Deklarasi Penggunaan AI

Dalam pengerjaan proyek Beanzy, kelompok menggunakan alat bantu AI, termasuk Claude (Anthropic) dan ChatGPT, untuk mendukung proses belajar dan pengembangan proyek. Penggunaannya mencakup bantuan penyusunan draf dokumentasi, perbaikan penulisan README, pemeriksaan kode, serta penyusunan contoh simulasi untuk keperluan perencanaan pengujian.

Contoh simulasi yang dibuat dengan bantuan AI bukan merupakan hasil pengujian peserta nyata dan tidak digunakan sebagai bukti hasil pengujian aktual.

Setiap saran dan hasil yang diperoleh dari penggunaan AI perlu ditinjau kembali oleh anggota kelompok. Tanggung jawab terhadap kode program, dokumentasi, pengujian, dan hasil akhir proyek tetap berada pada masing-masing anggota kelompok.