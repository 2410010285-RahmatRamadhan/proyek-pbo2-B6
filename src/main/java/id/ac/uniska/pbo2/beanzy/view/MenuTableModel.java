package id.ac.uniska.pbo2.beanzy.view;

import id.ac.uniska.pbo2.beanzy.model.Menu;
import id.ac.uniska.pbo2.beanzy.util.FormatRupiah;
import java.util.List;
import javax.swing.table.AbstractTableModel;

/** Menampilkan daftar Menu di JTable. Seluruh data diganti setiap kali dimuat ulang. */
public class MenuTableModel extends AbstractTableModel {

    private static final String[] KOLOM = {"Nama", "Kategori", "Harga", "Status"};

    private List<Menu> data = List.of();

    public void setData(List<Menu> dataBaru) {
        data = List.copyOf(dataBaru);
        fireTableDataChanged();
    }

    public Menu get(int baris) {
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
    public Object getValueAt(int baris, int kolom) {
        Menu m = data.get(baris);
        return switch (kolom) {
            case 0 -> m.nama();
            case 1 -> m.kategori();
            case 2 -> FormatRupiah.format(m.harga());
            default -> m.status();
        };
    }
}
