package id.ac.uniska.pbo2.beanzy;

import com.formdev.flatlaf.FlatLightLaf;
import id.ac.uniska.pbo2.beanzy.controller.MenuController;
import id.ac.uniska.pbo2.beanzy.dao.MenuDao;
import id.ac.uniska.pbo2.beanzy.dao.memori.MenuDaoMemori;
import id.ac.uniska.pbo2.beanzy.view.JendelaMenu;
import javax.swing.SwingUtilities;

/** Titik awal aplikasi: merakit model, view, dan controller. */
public class AplikasiBeanzy {

    public static void main(String[] args) {
        FlatLightLaf.setup();
        SwingUtilities.invokeLater(() -> {
            MenuDao dao = MenuDaoMemori.denganContoh();
            JendelaMenu jendela = new JendelaMenu("Beanzy: Data Menu");
            new MenuController(dao, jendela.getMenuPanel());
            jendela.setVisible(true);
        });
    }
}
