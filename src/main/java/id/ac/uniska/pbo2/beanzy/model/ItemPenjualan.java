package id.ac.uniska.pbo2.beanzy.model;

import java.math.BigDecimal;

/**
 * Satu baris item pada penjualan. hargaSatuan disalin dari menu saat terjual,
 * sehingga perubahan harga menu tidak mengubah riwayat penjualan.
 */
public record ItemPenjualan(Menu menu, BigDecimal hargaSatuan, int jumlah) {

    public BigDecimal subtotal() {
        return hargaSatuan.multiply(BigDecimal.valueOf(jumlah));
    }
}
