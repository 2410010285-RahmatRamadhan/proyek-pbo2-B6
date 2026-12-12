package id.ac.uniska.pbo2.beanzy.controller;

import id.ac.uniska.pbo2.beanzy.dao.DataAksesException;
import id.ac.uniska.pbo2.beanzy.dao.PelangganDao;
import id.ac.uniska.pbo2.beanzy.model.Pelanggan;
import id.ac.uniska.pbo2.beanzy.view.PanelPelanggan;
import java.util.List;

/**
 * Menghubungkan PanelPelanggan (view) dengan PelangganDao (model).
 * Aturan yang dijaga di sini: nomor HP tidak boleh ganda, dan kegagalan akses data
 * (termasuk hapus yang ditolak foreign key) ditampilkan sebagai pesan yang mudah dipahami.
 */
public class PelangganController {

    private final PelangganDao dao;
    private final PanelPelanggan view;

    public PelangganController(PelangganDao dao, PanelPelanggan view) {
        this.dao = dao;
        this.view = view;

        view.getTambahButton().addActionListener(e -> jalankan(this::tambah));
        view.getUbahButton().addActionListener(e -> jalankan(this::ubah));
        view.getHapusButton().addActionListener(e -> jalankan(this::hapus));
        view.getCariButton().addActionListener(e -> jalankan(this::muatData));
        view.getCariField().addActionListener(e -> jalankan(this::muatData));

        jalankan(this::muatData);
    }

    /** Mengambil data dari DAO lalu meminta view menampilkannya. */
    public void muatData() {
        String kata = view.getKataKunci();
        List<Pelanggan> data = kata.isEmpty() ? dao.semua() : dao.cari(kata);
        view.tampilkanData(data);
    }

    private void tambah() {
        Pelanggan isian = null;
        while (true) {
            isian = view.tampilkanDialog("Tambah Pelanggan", isian);
            if (isian == null) {
                return; // dibatalkan pengguna
            }
            Pelanggan pemilikNoHp = dao.cariNoHp(isian.noHp());
            if (pemilikNoHp == null) {
                break;
            }
            // Dialog dibuka lagi dengan isian sebelumnya agar pengguna tidak mengetik ulang
            view.tampilkanKesalahan(pesanNoHpGanda(pemilikNoHp));
        }
        dao.tambah(isian);
        muatData();
        view.tampilkanInfo("Pelanggan \"" + isian.nama() + "\" berhasil ditambahkan.");
    }

    private void ubah() {
        Pelanggan lama = view.getPelangganTerpilih();
        if (lama == null) {
            return;
        }
        Pelanggan isian = lama;
        while (true) {
            isian = view.tampilkanDialog("Ubah Pelanggan", isian);
            if (isian == null) {
                return;
            }
            Pelanggan pemilikNoHp = dao.cariNoHp(isian.noHp());
            if (pemilikNoHp == null || pemilikNoHp.id() == lama.id()) {
                break;
            }
            view.tampilkanKesalahan(pesanNoHpGanda(pemilikNoHp));
        }
        dao.ubah(isian);
        muatData();
        view.tampilkanInfo("Pelanggan \"" + isian.nama() + "\" berhasil diubah.");
    }

    private void hapus() {
        Pelanggan pelanggan = view.getPelangganTerpilih();
        if (pelanggan == null) {
            return;
        }
        if (!view.konfirmasi("Hapus pelanggan \"" + pelanggan.nama() + "\"?")) {
            return;
        }
        dao.hapus(pelanggan.id());
        muatData();
        view.tampilkanInfo("Pelanggan \"" + pelanggan.nama() + "\" berhasil dihapus.");
    }

    private static String pesanNoHpGanda(Pelanggan pemilik) {
        return "No. HP " + pemilik.noHp() + " sudah terdaftar atas nama \"" + pemilik.nama()
                + "\". Gunakan nomor lain.";
    }

    /** Menjalankan aksi; kegagalan akses data menjadi pesan di layar, bukan tumpukan galat. */
    private void jalankan(Runnable aksi) {
        try {
            aksi.run();
        } catch (DataAksesException e) {
            view.tampilkanKesalahan("Data pelanggan tidak dapat diproses.\n" + e.getMessage());
        }
    }
}
