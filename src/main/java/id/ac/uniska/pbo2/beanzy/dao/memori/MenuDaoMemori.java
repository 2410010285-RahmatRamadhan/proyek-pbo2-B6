package id.ac.uniska.pbo2.beanzy.dao.memori;

import id.ac.uniska.pbo2.beanzy.dao.MenuDao;
import id.ac.uniska.pbo2.beanzy.model.Kategori;
import id.ac.uniska.pbo2.beanzy.model.Menu;
import id.ac.uniska.pbo2.beanzy.model.StatusMenu;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/** Implementasi MenuDao yang menyimpan data di memori. Data hilang saat aplikasi ditutup. */
public class MenuDaoMemori implements MenuDao {

    private final List<Menu> daftar = new ArrayList<>();
    private int idTerakhir = 0;

    /** DAO berisi beberapa menu contoh. */
    public static MenuDaoMemori denganContoh() {
        MenuDaoMemori dao = new MenuDaoMemori();
        dao.tambah(new Menu(0, "Espresso", Kategori.KOPI, BigDecimal.valueOf(15000), StatusMenu.TERSEDIA));
        dao.tambah(new Menu(0, "Es Kopi Susu", Kategori.KOPI, BigDecimal.valueOf(18000), StatusMenu.TERSEDIA));
        dao.tambah(new Menu(0, "Cappuccino", Kategori.KOPI, BigDecimal.valueOf(22000), StatusMenu.HABIS));
        dao.tambah(new Menu(0, "Teh Lemon", Kategori.NON_KOPI, BigDecimal.valueOf(12000), StatusMenu.TERSEDIA));
        dao.tambah(new Menu(0, "Roti Bakar Coklat", Kategori.MAKANAN, BigDecimal.valueOf(16000), StatusMenu.TERSEDIA));
        return dao;
    }

    @Override
    public List<Menu> semua() {
        return daftar.stream().sorted(Comparator.comparing(Menu::nama, String.CASE_INSENSITIVE_ORDER)).toList();
    }

    @Override
    public List<Menu> cari(String kataKunci) {
        String kata = kataKunci.toLowerCase();
        return daftar.stream()
                .filter(m -> m.nama().toLowerCase().contains(kata)
                        || m.kategori().toString().toLowerCase().contains(kata))
                .sorted(Comparator.comparing(Menu::nama, String.CASE_INSENSITIVE_ORDER))
                .toList();
    }

    @Override
    public Menu cariId(int id) {
        for (Menu m : daftar) {
            if (m.id() == id) {
                return m;
            }
        }
        return null;
    }

    @Override
    public Menu cariNama(String nama) {
        for (Menu m : daftar) {
            if (m.nama().equalsIgnoreCase(nama)) {
                return m;
            }
        }
        return null;
    }

    @Override
    public Menu tambah(Menu menu) {
        idTerakhir++;
        Menu baru = menu.denganId(idTerakhir);
        daftar.add(baru);
        return baru;
    }

    @Override
    public void ubah(Menu menu) {
        for (int i = 0; i < daftar.size(); i++) {
            if (daftar.get(i).id() == menu.id()) {
                daftar.set(i, menu);
                return;
            }
        }
    }

    @Override
    public void hapus(int id) {
        daftar.removeIf(m -> m.id() == id);
    }
}
