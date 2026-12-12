# proyek-pbo2-kelompok-B6
Proyek Kelompok Pemrograman Berbasis Objek 2
 
## Beanzy: Aplikasi Kasir Kedai Kopi
 
Beanzy adalah aplikasi desktop Java (Swing + FlatLaf) untuk mencatat penjualan kedai kopi, mengelola data menu dan member, serta menampilkan laporan penjualan. Proyek ini dikerjakan kelompok B6, mata kuliah Pemrograman Berbasis Objek 2, Program Studi Teknik Informatika, Fakultas Teknologi Informasi, UNISKA Banjarmasin.
 
## Anggota Kelompok
 
| No | Nama | NPM |
|----|------|-----|
| 1 | Rahmat Ramadhan | 2410010285 |
| 2 | Dhea Novita Amelia Putri | 2410010360 |
| 3 | M. Rizqon | 2410010374 |
| 4 | Muhammad Syahruni | 2310010324 |
 
## Status Checkpoint
 
| Checkpoint | Isi | Status |
|------------|-----|--------|
| 1 | Dokumen kebutuhan, use case, skenario, activity diagram | Selesai |
| 2 | Class diagram, kerangka MVC, halaman Data Menu dengan DAO di memori | Selesai (repository ini) |
| 3 | CRUD dua tabel master dengan MySQL | Belum |
 
Pada Checkpoint 2 data hanya disimpan di memori, sehingga hilang saat aplikasi ditutup.
 
## Cara Menjalankan
 
Kebutuhan: JDK 21, Apache NetBeans, dan koneksi internet untuk mengunduh FlatLaf lewat Maven.
 
1. Clone repository ini, lalu di NetBeans pilih **File, Open Project** dan arahkan ke folder proyek.
2. Klik kanan proyek, pilih **Clean and Build**. Langkah ini wajib sebelum membuka form di tab Design.
3. Buka `AplikasiBeanzy.java`, klik kanan, pilih **Run File**.
 
Lewat terminal:
 
```
mvn compile exec:java -Dexec.mainClass=id.ac.uniska.pbo2.beanzy.AplikasiBeanzy
```
 
Setelah berjalan, jendela **Beanzy: Data Menu** tampil dengan beberapa data contoh. Pengguna dapat mencari, menambah, mengubah, dan menghapus menu.
 
## Struktur Proyek
 
```
src/main/java/id/ac/uniska/pbo2/beanzy
    AplikasiBeanzy.java       titik awal; merakit DAO, jendela, dan controller
    model/                    Menu, Pelanggan, Pengguna, Penjualan, ItemPenjualan, dan enum
    dao/                      interface MenuDao dan PelangganDao
    dao/memori/               implementasi di memori beserta data contoh
    dao/jdbc/                 (Checkpoint 3)
    service/                  (Checkpoint 4)
    controller/               MenuController
    view/                     PanelMenu, DialogMenu, JendelaMenu (.java dan .form), MenuTableModel
    util/                     FormatRupiah
    config/                   (Checkpoint 3)
docs/diagram/                 class diagram (.drawio dan .png)
```
 
## Pola MVC
 
- View hanya menyusun komponen dan menampilkan data. View tidak memanggil DAO.
- Tombol tidak diberi event di tab Design. Listener dipasang oleh `MenuController` lewat getter.
- Controller memegang `MenuDao` (interface), bukan `MenuDaoMemori`, sehingga penyimpanan dapat diganti ke MySQL tanpa mengubah tampilan.
 
## Cara Kerja Tim
 
Satu fitur satu branch (`fitur/nama-tugas`), digabung lewat pull request yang ditinjau anggota lain. Setiap anggota memiliki commit atas bagiannya sendiri. File `config.properties` tidak boleh di-commit.
 
## Deklarasi Penggunaan AI

Kelompok menggunakan Claude (Anthropic) sebagai alat bantu dalam proses pengerjaan proyek Beanzy, terutama untuk membantu penyusunan dokumen dan README.

Penggunaan AI bersifat sebagai pendamping, bukan pengganti pemahaman dan tanggung jawab anggota kelompok. Setiap hasil yang digunakan telah ditinjau dan disesuaikan oleh anggota kelompok. Seluruh anggota kelompok tetap bertanggung jawab atas kode, dokumentasi, serta hasil akhir proyek Beanzy.