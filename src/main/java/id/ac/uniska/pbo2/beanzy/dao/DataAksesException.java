package id.ac.uniska.pbo2.beanzy.dao;

/**
 * Dilempar oleh lapisan DAO ketika akses data gagal (misalnya koneksi database
 * terputus atau query ditolak). Bersifat unchecked agar interface DAO tidak
 * perlu mendeklarasikan SQLException; controller yang menangkapnya dan
 * menampilkan pesan yang ramah kepada pengguna.
 */
public class DataAksesException extends RuntimeException {

    public DataAksesException(String pesan, Throwable penyebab) {
        super(pesan, penyebab);
    }

    public DataAksesException(String pesan) {
        super(pesan);
    }
}
