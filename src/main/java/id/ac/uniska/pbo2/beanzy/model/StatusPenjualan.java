package id.ac.uniska.pbo2.beanzy.model;

/** Status penjualan. Penjualan DIBATALKAN tidak dihitung dalam omzet. */
public enum StatusPenjualan {
    SELESAI("Selesai"),
    DIBATALKAN("Dibatalkan");

    private final String label;

    StatusPenjualan(String label) {
        this.label = label;
    }

    @Override
    public String toString() {
        return label;
    }
}
