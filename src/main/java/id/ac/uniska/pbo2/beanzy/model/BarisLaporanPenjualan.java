package id.ac.uniska.pbo2.beanzy.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Satu baris pada laporan daftar penjualan. Bentuk ringkas khusus untuk dibaca:
 * kasir dan pelanggan berupa nama, dan item sudah dijumlahkan oleh query.
 * pelanggan bernilai null jika pembeli bukan pelanggan terdaftar.
 */
public record BarisLaporanPenjualan(int id, LocalDateTime waktu, String kasir, String pelanggan,
        int jumlahItem, BigDecimal subtotal, BigDecimal diskon,
        StatusPenjualan status, String alasanBatal) {

    /** Subtotal dikurangi diskon, sama dengan Penjualan.total(). */
    public BigDecimal total() {
        return subtotal.subtract(diskon);
    }
}
