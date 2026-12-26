package id.ac.uniska.pbo2.beanzy.dao;

import id.ac.uniska.pbo2.beanzy.model.BarisLaporanPenjualan;
import id.ac.uniska.pbo2.beanzy.model.StatusPenjualan;
import java.time.LocalDate;
import java.util.List;

/** Pembacaan data untuk laporan daftar penjualan. Hanya membaca, tidak mengubah data. */
public interface LaporanPenjualanDao {

    /**
     * Penjualan yang terjadi dari tanggal dari sampai tanggal sampai (keduanya ikut dihitung),
     * diurutkan dari yang terbaru.
     *
     * @param status status yang dicari, atau null untuk semua status
     */
    List<BarisLaporanPenjualan> cari(LocalDate dari, LocalDate sampai, StatusPenjualan status);
}
