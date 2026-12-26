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
import java.nio.file.Path;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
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
        view.getEksporButton().addActionListener(e -> jalankan(this::ekspor));

        jalankan(this::aturUlang);
    }

    /** Mengembalikan filter ke awal bulan ini sampai hari ini, status Semua, lalu memuat data. */
    private void aturUlang() {
        LocalDate hariIni = LocalDate.now();
        view.aturFilter(hariIni.withDayOfMonth(1), hariIni);
        muatData();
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
            view.tampilkanKesalahan("Berkas tidak dapat disimpan.\n" + e.getMessage());
            return;
        }
        view.tampilkanInfo("Laporan berhasil disimpan ke " + berkas);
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
