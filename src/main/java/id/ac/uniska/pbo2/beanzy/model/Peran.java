package id.ac.uniska.pbo2.beanzy.model;

/** Peran pengguna yang menentukan menu yang boleh dibuka. */
public enum Peran {
    KASIR("Kasir"),
    PEMILIK("Pemilik");

    private final String label;

    Peran(String label) {
        this.label = label;
    }

    @Override
    public String toString() {
        return label;
    }
}
