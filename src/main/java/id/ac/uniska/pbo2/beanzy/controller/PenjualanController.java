/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.ac.uniska.pbo2.beanzy.controller;

import id.ac.uniska.pbo2.beanzy.service.AturanPenjualanException;
import id.ac.uniska.pbo2.beanzy.service.BarisKeranjang;
import id.ac.uniska.pbo2.beanzy.service.PenjualanService;
import id.ac.uniska.pbo2.beanzy.view.PanelPenjualan;
import id.ac.uniska.pbo2.beanzy.dao.DataAksesException;
import id.ac.uniska.pbo2.beanzy.dao.MenuDao;
import id.ac.uniska.pbo2.beanzy.model.ItemPenjualan;
import id.ac.uniska.pbo2.beanzy.model.Menu;
import id.ac.uniska.pbo2.beanzy.model.Penjualan;
import id.ac.uniska.pbo2.beanzy.util.FormatRupiah;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;


/** Menghubungkan PanelPenjualan dengan PenjualanService. Aturan bisnis ada di service. */
public class PenjualanController {

    private final PenjualanService service;
    private final MenuDao menuDao;
    private final PanelPenjualan view;

    private List<BarisKeranjang> keranjang = new ArrayList<>();

    public PenjualanController(PenjualanService service, MenuDao menuDao, PanelPenjualan view) {
        this.service = service;
        this.menuDao = menuDao;
        this.view = view;

        view.getTambahButton().addActionListener(e -> jalankan(this::tambahItem));
        view.getHapusButton().addActionListener(e -> jalankan(this::hapusItem));
        view.getBayarButton().addActionListener(e -> jalankan(this::bayar));
        view.getNoHpField().addActionListener(e -> jalankan(this::perbaruiRincian));
        view.getNoHpField().addFocusListener(new FocusAdapter() {
            @Override
            public void focusLost(FocusEvent e) {
                if (!e.isTemporary()) {
                    jalankan(PenjualanController.this::perbaruiRincian);
                }
            }
        });
        // Daftar menu dimuat ulang setiap tab dibuka agar perubahan di tab Menu ikut terbaca
        view.addComponentListener(new ComponentAdapter() {
            @Override
            public void componentShown(ComponentEvent e) {
                jalankan(PenjualanController.this::muatMenu);
            }
        });

        jalankan(this::muatMenu);
    }

    private void muatMenu() {
        view.tampilkanMenu(menuDao.semua());
    }

    private void tambahItem() {
        Menu menu = view.getMenuTerpilih();
        if (menu == null) {
            view.tampilkanKesalahan("Belum ada menu yang dipilih. Tambahkan menu di tab Menu.");
            return;
        }
        List<BarisKeranjang> baru = new ArrayList<>(keranjang);
        baru.add(new BarisKeranjang(menu.id(), view.getJumlah()));
        // Keranjang hanya berubah jika service menerima item tersebut
        Penjualan rincian = service.hitung(baru, view.getNoHp());
        simpanKeranjang(rincian);
        view.tampilkanRincian(rincian);
    }

    private void hapusItem() {
        int terpilih = view.getBarisTerpilih();
        if (terpilih < 0) {
            view.tampilkanKesalahan("Pilih dulu item di tabel yang ingin dihapus.");
            return;
        }
        keranjang.remove(terpilih);
        view.hapusBaris(terpilih);
        perbaruiRincian();
    }

    private void perbaruiRincian() {
        if (keranjang.isEmpty()) {
            view.kosongkanRincian();
            return;
        }
        view.tampilkanRincian(service.hitung(keranjang, view.getNoHp()));
    }

    private void bayar() {
        BigDecimal uang = bacaUang(view.getUangBayar());
        Penjualan tersimpan = service.bayar(keranjang, view.getNoHp(), uang);
        keranjang = new ArrayList<>();
        view.kosongkanForm();
        view.tampilkanBerhasil("Penjualan #" + tersimpan.id() + " berhasil disimpan (Selesai).\n"
                + "Total: " + FormatRupiah.format(tersimpan.total()) + "\n"
                + "Bayar: " + FormatRupiah.format(tersimpan.uangBayar()) + "\n"
                + "Kembalian: " + FormatRupiah.format(tersimpan.kembalian()),
                tersimpan.kembalian());
    }

    private void simpanKeranjang(Penjualan rincian) {
        keranjang = new ArrayList<>();
        for (ItemPenjualan item : rincian.items()) {
            keranjang.add(new BarisKeranjang(item.menu().id(), item.jumlah()));
        }
    }

    /** Menerima "50000" atau "50.000". Teks kosong dikembalikan sebagai null. */
    private static BigDecimal bacaUang(String teks) {
        if (teks.isEmpty()) {
            return null;
        }
        if (!teks.matches("\\d+|\\d{1,3}(\\.\\d{3})+")) {
            throw new AturanPenjualanException("Uang bayar harus berupa angka bulat, misalnya 50000.");
        }
        return new BigDecimal(teks.replace(".", ""));
    }

    private void jalankan(Runnable aksi) {
        try {
            aksi.run();
        } catch (AturanPenjualanException e) {
            view.tampilkanKesalahan(e.getMessage());
        } catch (DataAksesException e) {
            view.tampilkanKesalahan("Data penjualan tidak dapat diproses.\n" + e.getMessage());
        }
    }
}
