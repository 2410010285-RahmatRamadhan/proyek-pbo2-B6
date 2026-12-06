package id.ac.uniska.pbo2.beanzy.dao;

import id.ac.uniska.pbo2.beanzy.model.Menu;
import java.util.List;

/**
 * Kontrak akses data menu. Controller hanya mengenal interface ini, sehingga
 * penyimpanan di memori dapat diganti database tanpa mengubah controller dan tampilan.
 */
public interface MenuDao {

    List<Menu> semua();

    /** Menu yang nama atau kategorinya mengandung kata kunci. */
    List<Menu> cari(String kataKunci);

    /** Mengembalikan null jika tidak ditemukan. */
    Menu cariId(int id);

    /** Mengembalikan null jika tidak ditemukan. Huruf besar dan kecil dianggap sama. */
    Menu cariNama(String nama);

    /** Menyimpan menu baru dan mengembalikan menu dengan id yang sudah terisi. */
    Menu tambah(Menu menu);

    void ubah(Menu menu);

    void hapus(int id);
}
