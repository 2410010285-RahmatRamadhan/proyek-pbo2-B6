package id.ac.uniska.pbo2.beanzy;

import com.formdev.flatlaf.FlatLightLaf;
import id.ac.uniska.pbo2.beanzy.config.Database;
import id.ac.uniska.pbo2.beanzy.controller.MenuController;
import id.ac.uniska.pbo2.beanzy.controller.PelangganController;
import id.ac.uniska.pbo2.beanzy.controller.PenjualanController;
import id.ac.uniska.pbo2.beanzy.dao.MenuDao;
import id.ac.uniska.pbo2.beanzy.dao.PelangganDao;
import id.ac.uniska.pbo2.beanzy.dao.jdbc.MenuDaoJdbc;
import id.ac.uniska.pbo2.beanzy.dao.jdbc.PelangganDaoJdbc;
import id.ac.uniska.pbo2.beanzy.dao.jdbc.PenjualanDaoJdbc;
import id.ac.uniska.pbo2.beanzy.service.PenjualanService;
import id.ac.uniska.pbo2.beanzy.view.JendelaUtama;
import id.ac.uniska.pbo2.beanzy.view.PanelPenjualan;
import java.sql.Connection;
import java.sql.SQLException;
import javax.swing.JOptionPane;
import javax.swing.JTabbedPane;
import javax.swing.SwingUtilities;
import id.ac.uniska.pbo2.beanzy.controller.LaporanPenjualanController;
import id.ac.uniska.pbo2.beanzy.controller.RekapController;
import id.ac.uniska.pbo2.beanzy.dao.jdbc.LaporanPenjualanDaoJdbc;
import id.ac.uniska.pbo2.beanzy.dao.jdbc.RekapDaoJdbc;
import id.ac.uniska.pbo2.beanzy.view.PanelLaporanPenjualan;
import id.ac.uniska.pbo2.beanzy.view.PanelRekapMenu;

/** Titik awal aplikasi: merakit model, view, dan controller. */
public class AplikasiBeanzy {

    public static void main(String[] args) {
        FlatLightLaf.setup();

        SwingUtilities.invokeLater(() -> {
            try (Connection ignored = Database.buka()) {
                // koneksi berhasil, aplikasi dilanjutkan
            } catch (SQLException e) {
                JOptionPane.showMessageDialog(null,
                        "Tidak dapat terhubung ke database.\n"
                        + "Pastikan MySQL di XAMPP sudah menyala dan config.properties sudah dibuat.\n\n"
                        + e.getMessage(),
                        "Beanzy", JOptionPane.ERROR_MESSAGE);
                return;
            }

            MenuDao menuDao = new MenuDaoJdbc();
            PelangganDao pelangganDao = new PelangganDaoJdbc();

            JendelaUtama jendela = new JendelaUtama();

            new MenuController(menuDao, jendela.getMenuPanel());
            new PelangganController(pelangganDao, jendela.getPelangganPanel());
            PanelLaporanPenjualan panelLaporan = new PanelLaporanPenjualan();
            new LaporanPenjualanController(new LaporanPenjualanDaoJdbc(), panelLaporan);
            jendela.tambahHalaman("Laporan Penjualan", panelLaporan);

            // Rekap Menu (Rahmat)
            PanelRekapMenu panelRekap = new PanelRekapMenu();
            RekapController rekapController = new RekapController(new RekapDaoJdbc(), panelRekap);
            jendela.tambahHalaman("Rekap Menu", panelRekap);
            rekapController.segarkan();
            
            // Transaksi (Dhea)
            PanelPenjualan panelPenjualan = new PanelPenjualan();
            new PenjualanController(new PenjualanService(menuDao, pelangganDao, new PenjualanDaoJdbc()),
                    menuDao, panelPenjualan);
            for (java.awt.Component komponen : jendela.getContentPane().getComponents()) {
                if (komponen instanceof JTabbedPane tab) {
                    tab.addTab("Penjualan", panelPenjualan);
                }
            }

            jendela.setLocationRelativeTo(null);
            jendela.setVisible(true);
        });
    }
}