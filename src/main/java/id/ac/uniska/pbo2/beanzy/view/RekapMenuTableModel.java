/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.ac.uniska.pbo2.beanzy.view;

import id.ac.uniska.pbo2.beanzy.model.RekapMenu;
import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;

/**
 *
 * @author MyBook Hype AMD
 */

/** Model tabel untuk rekap penjualan per menu. */
public class RekapMenuTableModel extends AbstractTableModel {
    
    private static final String[] KOLOM = {"No", "Menu", "Jumlah Terjual", "Pendapatan"};

    private List<RekapMenu> data = new ArrayList<>();

    public void setData(List<RekapMenu> data) {
        this.data = new ArrayList<>(data);
        fireTableDataChanged();
    }
    
    public List<RekapMenu> getData() {
        return List.copyOf(data);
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
            case 0, 2 -> Integer.class;
            case 3 -> Long.class;
            default -> String.class;
        };
    }

    @Override
    public Object getValueAt(int baris, int kolom) {
        RekapMenu r = data.get(baris);
        return switch (kolom) {
            case 0 -> baris + 1;
            case 1 -> r.namaMenu();
            case 2 -> r.jumlah();
            case 3 -> r.pendapatan();
            default -> null;
        };
    }
}
