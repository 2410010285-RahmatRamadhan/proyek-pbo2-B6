/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.ac.uniska.pbo2.beanzy.dao;

import id.ac.uniska.pbo2.beanzy.model.Pengguna;
import id.ac.uniska.pbo2.beanzy.model.Penjualan;

/** Kontrak penyimpanan transaksi penjualan. Query laporan dibuat di DAO terpisah. */
public interface PenjualanDao {

    /** Akun berperan Kasir yang dicatat pada penjualan, atau null jika belum ada. */
    Pengguna cariKasir();

    /**
     * Menyimpan penjualan beserta semua itemnya dalam satu transaksi.
     * Mengembalikan penjualan dengan id yang sudah terisi.
     */
    Penjualan simpan(Penjualan penjualan);
}
