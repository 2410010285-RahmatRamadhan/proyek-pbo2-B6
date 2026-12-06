package id.ac.uniska.pbo2.beanzy.model;

/** Status ketersediaan menu. Menu berstatus HABIS ditolak saat penjualan (KF-06). */
public enum StatusMenu {
    TERSEDIA("Tersedia"),
    HABIS("Habis");

    private final String label;

    StatusMenu(String label) {
        this.label = label;
    }

    @Override
    public String toString() {
        return label;
    }
}
