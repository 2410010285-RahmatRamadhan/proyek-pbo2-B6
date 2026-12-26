package id.ac.uniska.pbo2.beanzy.view;

import id.ac.uniska.pbo2.beanzy.model.BarisLaporanPenjualan;
import java.time.format.DateTimeFormatter;
import java.util.List;
import javax.swing.table.AbstractTableModel;

/**
 * Menampilkan laporan daftar penjualan di JTable. Kolom uang bernilai Long (bukan teks
 * berformat) agar hasil ekspor CSV berupa angka murni; tampilan "Rp" diatur oleh renderer di panel.
 */
public class LaporanPenjualanTableModel extends AbstractTableModel {

    private static final String[] KOLOM = {"No.", "Waktu", "Kasir", "Pelanggan", "Item",
        "Diskon", "Total", "Status", "Keterangan"};
    private static final DateTimeFormatter WAKTU = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

    static final int KOLOM_DISKON = 5;
    static final int KOLOM_TOTAL = 6;

    private List<BarisLaporanPenjualan> data = List.of();

    public void setData(List<BarisLaporanPenjualan> dataBaru) {
        data = List.copyOf(dataBaru);
        fireTableDataChanged();
    }

    public BarisLaporanPenjualan get(int baris) {
        return data.get(baris);
    }

    @Override
    public int getRowCount() {
        return data.size();
    }

    @Override
    public int getColumnCount() {
        return KOLOM.length;
    }

    @Override
    public String getColumnName(int kolom) {
        return KOLOM[kolom];
    }

    @Override
    public Class<?> getColumnClass(int kolom) {
        return switch (kolom) {
            case 0, 4 -> Integer.class;
            case KOLOM_DISKON, KOLOM_TOTAL -> Long.class;
            default -> String.class;
        };
    }

    @Override
    public Object getValueAt(int baris, int kolom) {
        BarisLaporanPenjualan b = data.get(baris);
        return switch (kolom) {
            case 0 -> b.id();
            case 1 -> WAKTU.format(b.waktu());
            case 2 -> b.kasir();
            case 3 -> b.pelanggan() == null ? "-" : b.pelanggan();
            case 4 -> b.jumlahItem();
            case KOLOM_DISKON -> b.diskon().longValue();
            case KOLOM_TOTAL -> b.total().longValue();
            case 7 -> b.status().toString();
            default -> b.alasanBatal() == null ? "" : b.alasanBatal();
        };
    }
}
