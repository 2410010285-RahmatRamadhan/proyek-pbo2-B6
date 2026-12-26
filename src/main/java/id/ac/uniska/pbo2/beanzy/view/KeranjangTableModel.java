package id.ac.uniska.pbo2.beanzy.view;

import id.ac.uniska.pbo2.beanzy.model.ItemPenjualan;
import id.ac.uniska.pbo2.beanzy.util.FormatRupiah;
import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;

/** Menampilkan isi keranjang di JTable. */
public class KeranjangTableModel extends AbstractTableModel {

    private static final String[] KOLOM = {"Menu", "Harga", "Jumlah", "Subtotal"};

    private List<ItemPenjualan> data = List.of();

    public void setData(List<ItemPenjualan> dataBaru) {
        data = List.copyOf(dataBaru);
        fireTableDataChanged();
    }

    public void hapus(int baris) {
        List<ItemPenjualan> sisa = new ArrayList<>(data);
        sisa.remove(baris);
        setData(sisa);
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
    public Object getValueAt(int baris, int kolom) {
        ItemPenjualan item = data.get(baris);
        return switch (kolom) {
            case 0 -> item.menu().nama();
            case 1 -> FormatRupiah.format(item.hargaSatuan());
            case 2 -> item.jumlah();
            default -> FormatRupiah.format(item.subtotal());
        };
    }
}
