package id.ac.uniska.pbo2.beanzy.controller;

import id.ac.uniska.pbo2.beanzy.dao.DataAksesException;
import id.ac.uniska.pbo2.beanzy.dao.LaporanPenjualanDao;
import id.ac.uniska.pbo2.beanzy.model.BarisLaporanPenjualan;
import id.ac.uniska.pbo2.beanzy.model.StatusPenjualan;
import id.ac.uniska.pbo2.beanzy.util.EksporCsv;
import id.ac.uniska.pbo2.beanzy.util.Format;
import id.ac.uniska.pbo2.beanzy.view.PanelLaporanPenjualan;
import java.io.IOException;
import java.math.BigDecimal;
import java.nio.file.AccessDeniedException;
import java.nio.file.FileSystemException;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.temporal.TemporalAdjusters;
import java.util.List;

/**
 * Menghubungkan PanelLaporanPenjualan (view) dengan LaporanPenjualanDao (model):
 * memeriksa filter tanggal, memuat data, menghitung omzet, dan mengekspor CSV.
 */
public class LaporanPenjualanController {

    private static final DateTimeFormatter TANGGAL_BERKAS = DateTimeFormatter.ofPattern("yyyyMMdd");

    private final LaporanPenjualanDao dao;
    private final PanelLaporanPenjualan view;

    // Rentang yang terakhir berhasil ditampilkan; dipakai untuk nama berkas ekspor
    private LocalDate dariTampil;
    private LocalDate sampaiTampil;

    public LaporanPenjualanController(LaporanPenjualanDao dao, PanelLaporanPenjualan view) {
        this.dao = dao;
        this.view = view;

        view.getTerapkanButton().addActionListener(e -> jalankan(this::muatData));
        view.getDariField().addActionListener(e -> jalankan(this::muatData));
        view.getSampaiField().addActionListener(e -> jalankan(this::muatData));
        view.getResetButton().addActionListener(e -> jalankan(this::aturUlang));
        view.getHariIniButton().addActionListener(e -> jalankan(this::tampilkanHariIni));
        view.getMingguIniButton().addActionListener(e -> jalankan(this::tampilkanMingguIni));
        view.getBulanIniButton().addActionListener(e -> jalankan(this::tampilkanBulanIni));
        view.getEksporButton().addActionListener(e -> jalankan(this::ekspor));

        jalankan(this::aturUlang);
    }

    /** Mengembalikan filter ke awal bulan ini sampai hari ini, status Semua, lalu memuat data. */
    private void aturUlang() {
        LocalDate hariIni = LocalDate.now();
        view.aturFilter(awalBulan(hariIni), hariIni);
        muatData();
    }

    // Tombol pilih cepat: kolom tanggal terisi otomatis dan data langsung ditampilkan.
    // Pilihan status tidak diubah. Urutan dan istilah tombol disamakan dengan Rekap Menu.

    private void tampilkanHariIni() {
        LocalDate hariIni = LocalDate.now();
        tampilkanRentang(hariIni, hariIni);
    }

    private void tampilkanMingguIni() {
        LocalDate hariIni = LocalDate.now();
        tampilkanRentang(awalMinggu(hariIni), hariIni);
    }

    private void tampilkanBulanIni() {
        LocalDate hariIni = LocalDate.now();
        tampilkanRentang(awalBulan(hariIni), hariIni);
    }

    private void tampilkanRentang(LocalDate dari, LocalDate sampai) {
        view.aturTanggal(dari, sampai);
        muatData();
    }

    /** Hari Senin pada minggu dari tanggal yang diberikan (tanggal itu sendiri jika hari Senin). */
    static LocalDate awalMinggu(LocalDate tanggal) {
        return tanggal.with(TemporalAdjusters.previousOrSame(DayOfWeek.MONDAY));
    }

    static LocalDate awalBulan(LocalDate tanggal) {
        return tanggal.withDayOfMonth(1);
    }

    /** Memeriksa filter, mengambil data dari DAO, lalu meminta view menampilkannya. */
    public void muatData() {
        LocalDate dari;
        LocalDate sampai;
        try {
            dari = Format.parseTanggal(view.getDariTeks());
            sampai = Format.parseTanggal(view.getSampaiTeks());
        } catch (DateTimeParseException e) {
            view.tampilkanKesalahan("Tanggal harus berformat hari/bulan/tahun, masing-masing "
                    + "dua digit, dan benar-benar ada di kalender.\nContoh: 01/12/2026");
            return;
        }
        if (dari.isAfter(sampai)) {
            view.tampilkanKesalahan("Tanggal awal tidak boleh setelah tanggal akhir.");
            return;
        }

        List<BarisLaporanPenjualan> data = dao.cari(dari, sampai, view.getStatusTerpilih());
        dariTampil = dari;
        sampaiTampil = sampai;
        view.tampilkanData(data);
        view.tampilkanInfo(ringkasan(data));
    }

    private void ekspor() {
        if (view.getModelTabel().getRowCount() == 0) {
            view.tampilkanKesalahan("Belum ada data untuk diekspor.\n"
                    + "Tampilkan laporan yang berisi data terlebih dahulu.");
            return;
        }
        Path berkas = view.pilihBerkasCsv(namaBerkasAwal());
        if (berkas == null) {
            return; // dibatalkan pengguna
        }
        try {
            EksporCsv.tulis(view.getModelTabel(), berkas);
        } catch (IOException e) {
            view.tampilkanKesalahan(pesanGagalSimpan(e, berkas));
            return;
        }
        view.tampilkanInfo("Laporan berhasil disimpan ke " + berkas);
    }

    /** Mengubah galat berkas menjadi kalimat yang menyebut kemungkinan penyebab dan jalan keluarnya. */
    static String pesanGagalSimpan(IOException e, Path berkas) {
        String dasar = "Berkas tidak dapat disimpan:\n" + berkas + "\n\n";
        if (e instanceof AccessDeniedException) {
            return dasar + "Windows menolak akses ke lokasi ini. Coba simpan di folder lain, "
                    + "misalnya Desktop atau Downloads. Jika berkasnya sudah ada, "
                    + "pastikan tidak berstatus hanya-baca.";
        }
        if (e instanceof NoSuchFileException) {
            return dasar + "Folder tujuan tidak ditemukan. Pilih folder lain.";
        }
        if (e instanceof FileSystemException fse && fse.getReason() != null) {
            return dasar + "Berkas mungkin sedang terbuka di program lain (misalnya Excel). "
                    + "Tutup dulu, lalu coba lagi.\n(" + fse.getReason() + ")";
        }
        return dasar + e.getClass().getSimpleName() + ": " + e.getMessage();
    }

    private String namaBerkasAwal() {
        return "laporan-penjualan-" + TANGGAL_BERKAS.format(dariTampil)
                + "-" + TANGGAL_BERKAS.format(sampaiTampil) + ".csv";
    }

    /** Omzet hanya menghitung penjualan Selesai; penjualan Dibatalkan tidak dihitung. */
    static String ringkasan(List<BarisLaporanPenjualan> data) {
        if (data.isEmpty()) {
            return "Tidak ada penjualan pada rentang tanggal dan status yang dipilih.";
        }
        BigDecimal omzet = BigDecimal.ZERO;
        for (BarisLaporanPenjualan baris : data) {
            if (baris.status() == StatusPenjualan.SELESAI) {
                omzet = omzet.add(baris.total());
            }
        }
        return "Menampilkan " + data.size() + " penjualan. Omzet (tidak termasuk yang dibatalkan): "
                + Format.rupiah(omzet.longValue());
    }

    /** Menjalankan aksi; kegagalan akses data menjadi pesan di layar, bukan tumpukan galat. */
    private void jalankan(Runnable aksi) {
        try {
            aksi.run();
        } catch (DataAksesException e) {
            view.tampilkanKesalahan("Laporan penjualan tidak dapat dimuat.\n" + e.getMessage());
        }
    }
}
