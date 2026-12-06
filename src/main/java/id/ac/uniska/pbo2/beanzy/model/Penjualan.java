package id.ac.uniska.pbo2.beanzy.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

/** Satu transaksi penjualan beserta item-itemnya. Nilai id 0 berarti belum disimpan. */
public record Penjualan(int id, LocalDateTime waktu, Pengguna kasir, Pelanggan pelanggan,
        List<ItemPenjualan> items, BigDecimal diskon, BigDecimal uangBayar,
        StatusPenjualan status, String alasanBatal) {

    /** Jumlah subtotal seluruh item, sebelum diskon. */
    public BigDecimal subtotal() {
        BigDecimal jumlah = BigDecimal.ZERO;
        for (ItemPenjualan item : items) {
            jumlah = jumlah.add(item.subtotal());
        }
        return jumlah;
    }

    /** Subtotal dikurangi diskon. */
    public BigDecimal total() {
        return subtotal().subtract(diskon);
    }

    public BigDecimal kembalian() {
        return uangBayar.subtract(total());
    }
}
