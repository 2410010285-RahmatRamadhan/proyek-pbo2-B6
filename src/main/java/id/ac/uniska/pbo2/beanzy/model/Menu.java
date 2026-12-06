package id.ac.uniska.pbo2.beanzy.model;

import java.math.BigDecimal;

/** Satu menu yang dijual. Nilai id 0 berarti menu belum pernah disimpan. */
public record Menu(int id, String nama, Kategori kategori, BigDecimal harga, StatusMenu status) {

    /** Salinan menu dengan id baru, dipakai setelah menu disimpan. */
    public Menu denganId(int idBaru) {
        return new Menu(idBaru, nama, kategori, harga, status);
    }
}
