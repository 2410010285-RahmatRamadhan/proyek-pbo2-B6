package id.ac.uniska.pbo2.beanzy.controller;

import id.ac.uniska.pbo2.beanzy.dao.MenuDao;
import id.ac.uniska.pbo2.beanzy.model.Menu;
import id.ac.uniska.pbo2.beanzy.view.PanelMenu;
import java.util.List;

/**
 * Menghubungkan PanelMenu (view) dengan MenuDao (model).
 * View tidak tahu cara data disimpan, dan DAO tidak tahu data ditampilkan di mana.
 */
public class MenuController {

    private final MenuDao dao;
    private final PanelMenu view;

    public MenuController(MenuDao dao, PanelMenu view) {
        this.dao = dao;
        this.view = view;

        view.getTambahButton().addActionListener(e -> tambah());
        view.getUbahButton().addActionListener(e -> ubah());
        view.getHapusButton().addActionListener(e -> hapus());
        view.getCariButton().addActionListener(e -> muatData());
        view.getCariField().addActionListener(e -> muatData());

        muatData();
    }

    /** Mengambil data dari DAO lalu meminta view menampilkannya. */
    public void muatData() {
        String kata = view.getKataKunci();
        List<Menu> data = kata.isEmpty() ? dao.semua() : dao.cari(kata);
        view.tampilkanData(data);
    }

    private void tambah() {
        Menu isian = null;
        while (true) {
            isian = view.tampilkanDialog("Tambah Menu", isian);
            if (isian == null) {
                return; // dibatalkan pengguna
            }
            if (dao.cariNama(isian.nama()) == null) {
                break;
            }
            // Dialog dibuka lagi dengan isian sebelumnya agar pengguna tidak mengetik ulang
            view.tampilkanKesalahan("Menu \"" + isian.nama() + "\" sudah ada. Gunakan nama lain.");
        }
        dao.tambah(isian);
        muatData();
        view.tampilkanInfo("Menu \"" + isian.nama() + "\" berhasil ditambahkan.");
    }

    private void ubah() {
        Menu lama = view.getMenuTerpilih();
        if (lama == null) {
            return;
        }
        Menu isian = lama;
        while (true) {
            isian = view.tampilkanDialog("Ubah Menu", isian);
            if (isian == null) {
                return;
            }
            Menu pemilikNama = dao.cariNama(isian.nama());
            if (pemilikNama == null || pemilikNama.id() == lama.id()) {
                break;
            }
            view.tampilkanKesalahan("Menu \"" + isian.nama() + "\" sudah ada. Gunakan nama lain.");
        }
        dao.ubah(isian);
        muatData();
        view.tampilkanInfo("Menu \"" + isian.nama() + "\" berhasil diubah.");
    }

    private void hapus() {
        Menu menu = view.getMenuTerpilih();
        if (menu == null) {
            return;
        }
        if (view.konfirmasi("Hapus menu \"" + menu.nama() + "\"?")) {
            dao.hapus(menu.id());
            muatData();
            view.tampilkanInfo("Menu \"" + menu.nama() + "\" berhasil dihapus.");
        }
    }
}
