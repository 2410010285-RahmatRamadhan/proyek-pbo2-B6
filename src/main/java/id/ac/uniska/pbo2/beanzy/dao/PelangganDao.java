package id.ac.uniska.pbo2.beanzy.dao;

import id.ac.uniska.pbo2.beanzy.model.Pelanggan;
import java.util.List;

/** Kontrak akses data pelanggan (member). */
public interface PelangganDao {

    List<Pelanggan> semua();

    /** Pelanggan yang nama atau nomor HP-nya mengandung kata kunci. */
    List<Pelanggan> cari(String kataKunci);

    /** Mengembalikan null jika tidak ditemukan. */
    Pelanggan cariId(int id);

    /** Mengembalikan null jika nomor HP belum terdaftar. */
    Pelanggan cariNoHp(String noHp);

    /** Menyimpan pelanggan baru dan mengembalikan pelanggan dengan id yang sudah terisi. */
    Pelanggan tambah(Pelanggan pelanggan);

    void ubah(Pelanggan pelanggan);

    void hapus(int id);
}
