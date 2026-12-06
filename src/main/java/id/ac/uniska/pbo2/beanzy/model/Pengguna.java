package id.ac.uniska.pbo2.beanzy.model;

/** Akun yang dapat login. Kata sandi hanya disimpan dalam bentuk hash (KNF-01). */
public record Pengguna(int id, String username, String passwordHash, Peran peran) {
}
