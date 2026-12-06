package id.ac.uniska.pbo2.beanzy.model;

/** Kategori menu yang dipakai pada daftar menu dan ringkasan penjualan. */
public enum Kategori {
    KOPI("Kopi"),
    NON_KOPI("Non Kopi"),
    MAKANAN("Makanan");

    private final String label;

    Kategori(String label) {
        this.label = label;
    }

    /** Label inilah yang tampil di tabel dan combo box. */
    @Override
    public String toString() {
        return label;
    }
}
