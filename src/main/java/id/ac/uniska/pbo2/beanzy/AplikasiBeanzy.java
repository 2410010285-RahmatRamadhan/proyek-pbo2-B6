
package id.ac.uniska.pbo2.beanzy;

import com.formdev.flatlaf.FlatLightLaf;
import id.ac.uniska.pbo2.beanzy.controller.MenuController;
import id.ac.uniska.pbo2.beanzy.controller.PelangganController;
import id.ac.uniska.pbo2.beanzy.dao.MenuDao;
import id.ac.uniska.pbo2.beanzy.dao.PelangganDao;
import id.ac.uniska.pbo2.beanzy.dao.jdbc.MenuDaoJdbc;
import id.ac.uniska.pbo2.beanzy.dao.memori.PelangganDaoMemori;
import id.ac.uniska.pbo2.beanzy.view.JendelaUtama;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;

/** Titik awal aplikasi: merakit model, view, dan controller. */
public class AplikasiBeanzy {

    public static void main(String[] args) {
        FlatLightLaf.setup();

        SwingUtilities.invokeLater(() -> {
            MenuDao menuDao = new MenuDaoJdbc();
            PelangganDao pelangganDao = new PelangganDaoMemori();

            JendelaUtama jendela = new JendelaUtama();

            new MenuController(menuDao, jendela.getMenuPanel());
            new PelangganController(pelangganDao, jendela.getPelangganPanel());

            jendela.setLocationRelativeTo(null);
            jendela.setVisible(true);
        });
    }
}
