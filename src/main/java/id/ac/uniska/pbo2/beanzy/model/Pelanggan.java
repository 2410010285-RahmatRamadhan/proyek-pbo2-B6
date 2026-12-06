package id.ac.uniska.pbo2.beanzy.model;

/** Member kedai. Nilai id 0 berarti pelanggan belum pernah disimpan. */
public record Pelanggan(int id, String nama, String noHp) {

    /** Salinan pelanggan dengan id baru, dipakai setelah pelanggan disimpan. */
    public Pelanggan denganId(int idBaru) {
        return new Pelanggan(idBaru, nama, noHp);
    }
}
