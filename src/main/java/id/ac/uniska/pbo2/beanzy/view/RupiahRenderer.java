/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.ac.uniska.pbo2.beanzy.view;

import id.ac.uniska.pbo2.beanzy.util.Format;
import javax.swing.table.DefaultTableCellRenderer;

/**
 *
 * @author MyBook Hype AMD
 */

/** Menampilkan angka bertipe Long sebagai rupiah, rata kanan. */
public class RupiahRenderer extends DefaultTableCellRenderer {
    
    public RupiahRenderer() {
        setHorizontalAlignment(RIGHT);
    }

    @Override
    protected void setValue(Object nilai) {
        setText(nilai instanceof Long angka ? Format.rupiah(angka)
                : nilai == null ? "" : nilai.toString());
    }
}
