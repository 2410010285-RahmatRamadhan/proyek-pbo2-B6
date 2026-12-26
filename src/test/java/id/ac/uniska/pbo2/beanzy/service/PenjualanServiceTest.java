package id.ac.uniska.pbo2.beanzy.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import id.ac.uniska.pbo2.beanzy.dao.PenjualanDao;
import id.ac.uniska.pbo2.beanzy.dao.memori.MenuDaoMemori;
import id.ac.uniska.pbo2.beanzy.dao.memori.PelangganDaoMemori;
import id.ac.uniska.pbo2.beanzy.model.Pengguna;
import id.ac.uniska.pbo2.beanzy.model.Penjualan;
import id.ac.uniska.pbo2.beanzy.model.Peran;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class PenjualanServiceTest {

    private static final String HP_MEMBER = "081234567890";

    private MenuDaoMemori menuDao;
    private PenjualanDaoPalsu penjualanDao;
    private PenjualanService service;
    private int idEspresso;
    private int idHabis;

    /** DAO tiruan: mencatat penjualan yang disimpan tanpa database. */
    private static class PenjualanDaoPalsu implements PenjualanDao {

        final List<Penjualan> tersimpan = new ArrayList<>();

        @Override
        public Pengguna cariKasir() {
            return new Pengguna(1, "kasir", "hash", Peran.KASIR);
        }

        @Override
        public Penjualan simpan(Penjualan penjualan) {
            tersimpan.add(penjualan);
            return penjualan;
        }
    }

    @BeforeEach
    void siapkan() {
        menuDao = MenuDaoMemori.denganContoh();
        penjualanDao = new PenjualanDaoPalsu();
        service = new PenjualanService(menuDao, PelangganDaoMemori.denganContoh(), penjualanDao);
        idEspresso = menuDao.cariNama("Espresso").id();       // Rp15.000, tersedia
        idHabis = menuDao.cariNama("Cappuccino").id();        // habis
    }

    @Test
    void keranjangKosongDitolak() {
        assertThrows(AturanPenjualanException.class,
                () -> service.bayar(List.of(), "", BigDecimal.valueOf(50000)));
        assertTrue(penjualanDao.tersimpan.isEmpty());
    }

    @Test
    void jumlahNolDitolak() {
        assertThrows(AturanPenjualanException.class,
                () -> service.hitung(List.of(new BarisKeranjang(idEspresso, 0)), ""));
    }

    @Test
    void menuHabisDitolak() {
        assertThrows(AturanPenjualanException.class,
                () -> service.bayar(List.of(new BarisKeranjang(idHabis, 1)), "", BigDecimal.valueOf(50000)));
        assertTrue(penjualanDao.tersimpan.isEmpty());
    }

    @Test
    void totalDihitungDariHargaMenuDanMenuSamaDigabung() {
        Penjualan hasil = service.hitung(List.of(new BarisKeranjang(idEspresso, 1),
                new BarisKeranjang(idEspresso, 2)), "");
        assertEquals(1, hasil.items().size());
        assertEquals(BigDecimal.valueOf(45000), hasil.total());
        assertNull(hasil.pelanggan());
    }

    @Test
    void memberMendapatDiskonSepuluhPersen() {
        Penjualan hasil = service.hitung(List.of(new BarisKeranjang(idEspresso, 2)), HP_MEMBER);
        assertNotNull(hasil.pelanggan());
        assertEquals(BigDecimal.valueOf(3000), hasil.diskon());
        assertEquals(BigDecimal.valueOf(27000), hasil.total());
    }

    @Test
    void uangKurangTidakDisimpan() {
        assertThrows(AturanPenjualanException.class,
                () -> service.bayar(List.of(new BarisKeranjang(idEspresso, 2)), "", BigDecimal.valueOf(20000)));
        assertTrue(penjualanDao.tersimpan.isEmpty());
    }

    @Test
    void pembayaranCukupDisimpanDenganKembalian() {
        Penjualan hasil = service.bayar(List.of(new BarisKeranjang(idEspresso, 2)), "",
                BigDecimal.valueOf(50000));
        assertEquals(1, penjualanDao.tersimpan.size());
        assertEquals(BigDecimal.valueOf(20000), hasil.kembalian());
    }
}
