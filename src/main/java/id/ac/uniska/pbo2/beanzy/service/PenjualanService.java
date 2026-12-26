/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.ac.uniska.pbo2.beanzy.service;

import id.ac.uniska.pbo2.beanzy.dao.MenuDao;
import id.ac.uniska.pbo2.beanzy.dao.PelangganDao;
import id.ac.uniska.pbo2.beanzy.dao.PenjualanDao;
import id.ac.uniska.pbo2.beanzy.model.ItemPenjualan;
import id.ac.uniska.pbo2.beanzy.model.Menu;
import id.ac.uniska.pbo2.beanzy.model.Pelanggan;
import id.ac.uniska.pbo2.beanzy.model.Pengguna;
import id.ac.uniska.pbo2.beanzy.model.Penjualan;
import id.ac.uniska.pbo2.beanzy.model.StatusMenu;
import id.ac.uniska.pbo2.beanzy.model.StatusPenjualan;
import id.ac.uniska.pbo2.beanzy.util.FormatRupiah;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** Seluruh aturan bisnis penjualan: validasi keranjang, diskon member, pembayaran. */
public class PenjualanService {

    private static final BigDecimal DISKON_MEMBER = new BigDecimal("0.10");
    /** Batas kolom DECIMAL(10,2) di database. */
    private static final BigDecimal BATAS_NILAI = new BigDecimal("99999999");

    private final MenuDao menuDao;
    private final PelangganDao pelangganDao;
    private final PenjualanDao penjualanDao;

    public PenjualanService(MenuDao menuDao, PelangganDao pelangganDao, PenjualanDao penjualanDao) {
        this.menuDao = menuDao;
        this.pelangganDao = pelangganDao;
        this.penjualanDao = penjualanDao;
    }

    /**
     * Menyusun rincian penjualan (belum disimpan) untuk ditampilkan di layar.
     * Menu yang sama digabung menjadi satu item, dan harga selalu diambil dari database.
     */
    public Penjualan hitung(List<BarisKeranjang> keranjang, String noHp) {
        if (keranjang == null || keranjang.isEmpty()) {
            throw new AturanPenjualanException(
                    "Keranjang masih kosong. Pilih menu lalu tekan Tambah ke Keranjang.");
        }

        Map<Integer, Integer> jumlahPerMenu = new LinkedHashMap<>();
        for (BarisKeranjang baris : keranjang) {
            if (baris.jumlah() <= 0) {
                throw new AturanPenjualanException("Jumlah harus lebih dari 0. Isi jumlah minimal 1.");
            }
            jumlahPerMenu.merge(baris.menuId(), baris.jumlah(), Integer::sum);
        }

        List<ItemPenjualan> items = new ArrayList<>();
        BigDecimal subtotal = BigDecimal.ZERO;
        for (Map.Entry<Integer, Integer> pilihan : jumlahPerMenu.entrySet()) {
            Menu menu = menuDao.cariId(pilihan.getKey());
            if (menu == null) {
                throw new AturanPenjualanException(
                        "Menu sudah tidak ada. Hapus item tersebut lalu pilih menu lain.");
            }
            if (menu.status() == StatusMenu.HABIS) {
                throw new AturanPenjualanException("Menu \"" + menu.nama()
                        + "\" sedang habis. Hapus dari keranjang atau pilih menu lain.");
            }
            ItemPenjualan item = new ItemPenjualan(menu, menu.harga(), pilihan.getValue());
            items.add(item);
            subtotal = subtotal.add(item.subtotal());
        }
        if (subtotal.compareTo(BATAS_NILAI) > 0) {
            throw new AturanPenjualanException("Total terlalu besar. Kurangi jumlah pesanan.");
        }

        Pelanggan member = cariMember(noHp);
        BigDecimal diskon = member == null ? BigDecimal.ZERO
                : subtotal.multiply(DISKON_MEMBER).setScale(0, RoundingMode.HALF_UP);

        return new Penjualan(0, LocalDateTime.now().truncatedTo(ChronoUnit.SECONDS), null, member,
                List.copyOf(items), diskon, BigDecimal.ZERO, StatusPenjualan.SELESAI, null);
    }

    /** Memeriksa ulang semua aturan, lalu menyimpan penjualan. */
    public Penjualan bayar(List<BarisKeranjang> keranjang, String noHp, BigDecimal uangBayar) {
        Penjualan draf = hitung(keranjang, noHp);

        if (uangBayar == null) {
            throw new AturanPenjualanException("Uang bayar belum diisi. Isi dengan angka, misalnya 50000.");
        }
        if (uangBayar.compareTo(BATAS_NILAI) > 0) {
            throw new AturanPenjualanException("Uang bayar terlalu besar. Periksa kembali angkanya.");
        }
        if (uangBayar.compareTo(draf.total()) < 0) {
            BigDecimal kurang = draf.total().subtract(uangBayar);
            throw new AturanPenjualanException("Uang bayar kurang " + FormatRupiah.format(kurang)
                    + ". Masukkan uang minimal sebesar total.");
        }
        Pengguna kasir = penjualanDao.cariKasir();
        if (kasir == null) {
            throw new AturanPenjualanException(
                    "Belum ada akun Kasir di tabel pengguna. Tambahkan akun Kasir terlebih dahulu.");
        }

        return penjualanDao.simpan(new Penjualan(0, draf.waktu(), kasir, draf.pelanggan(), draf.items(),
                draf.diskon(), uangBayar, StatusPenjualan.SELESAI, null));
    }

    /** Null berarti bukan member: transaksi tetap jalan tanpa diskon. */
    private Pelanggan cariMember(String noHp) {
        if (noHp == null || noHp.isBlank()) {
            return null;
        }
        return pelangganDao.cariNoHp(noHp.trim());
    }
}
