package id.ac.uniska.pbo2.beanzy.view;

import id.ac.uniska.pbo2.beanzy.model.Menu;
import java.util.List;
import javax.swing.JButton;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.SwingUtilities;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableCellRenderer;

/**
 * Halaman Data Menu. Kelas ini hanya menyusun komponen dan menampilkan data;
 * listener tombol dipasang oleh MenuController melalui getter.
 */
public class PanelMenu extends javax.swing.JPanel {

    // Dibuat sebelum initComponents() karena dipakai sebagai model JTable
    private final MenuTableModel model = new MenuTableModel();

    /** Membuat panel baru. */
    public PanelMenu() {
        initComponents();

        // Kode tambahan yang tidak tersedia di jendela Properties
        cariField.putClientProperty("JTextField.placeholderText", "Nama atau kategori menu");
        menuTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        menuTable.getColumnModel().getColumn(0).setPreferredWidth(260);
        DefaultTableCellRenderer rataKanan = new DefaultTableCellRenderer();
        rataKanan.setHorizontalAlignment(SwingConstants.RIGHT);
        menuTable.getColumnModel().getColumn(2).setCellRenderer(rataKanan);

        // Tombol Ubah dan Hapus hanya aktif jika ada baris yang dipilih
        menuTable.getSelectionModel().addListSelectionListener(e -> perbaruiTombol());
        perbaruiTombol();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        atasPanel = new javax.swing.JPanel();
        tombolPanel = new javax.swing.JPanel();
        tambahButton = new javax.swing.JButton();
        ubahButton = new javax.swing.JButton();
        hapusButton = new javax.swing.JButton();
        cariPanel = new javax.swing.JPanel();
        cariField = new javax.swing.JTextField();
        cariButton = new javax.swing.JButton();
        tabelScroll = new javax.swing.JScrollPane();
        menuTable = new javax.swing.JTable();
        statusLabel = new javax.swing.JLabel();

        setBorder(javax.swing.BorderFactory.createEmptyBorder(12, 12, 12, 12));
        setLayout(new java.awt.BorderLayout(0, 8));
        atasPanel.setLayout(new java.awt.BorderLayout());
        tombolPanel.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 8, 0));
        tambahButton.setText("Tambah");

        tombolPanel.add(tambahButton);
        ubahButton.setText("Ubah");

        tombolPanel.add(ubahButton);
        hapusButton.setText("Hapus");

        tombolPanel.add(hapusButton);

        atasPanel.add(tombolPanel, java.awt.BorderLayout.WEST);
        cariPanel.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.RIGHT, 8, 0));
        cariField.setColumns(18);

        cariPanel.add(cariField);
        cariButton.setText("Cari");

        cariPanel.add(cariButton);

        atasPanel.add(cariPanel, java.awt.BorderLayout.EAST);

        add(atasPanel, java.awt.BorderLayout.NORTH);

        menuTable.setModel(model);
        menuTable.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                menuTableMouseClicked(evt);
            }
        });

        tabelScroll.setViewportView(menuTable);

        add(tabelScroll, java.awt.BorderLayout.CENTER);

        statusLabel.setText("Siap");

        add(statusLabel, java.awt.BorderLayout.SOUTH);
    }// </editor-fold>//GEN-END:initComponents

    private void menuTableMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_menuTableMouseClicked
        // Klik dua kali pada baris sama dengan menekan tombol Ubah
        if (evt.getClickCount() == 2 && menuTable.getSelectedRow() >= 0) {
            ubahButton.doClick();
        }
    }//GEN-LAST:event_menuTableMouseClicked

    // Listener tombol dipasang oleh controller melalui getter berikut
    public JButton getTambahButton() {
        return tambahButton;
    }

    public JButton getUbahButton() {
        return ubahButton;
    }

    public JButton getHapusButton() {
        return hapusButton;
    }

    public JButton getCariButton() {
        return cariButton;
    }

    public JTextField getCariField() {
        return cariField;
    }

    public String getKataKunci() {
        return cariField.getText().trim();
    }

    public void tampilkanData(List<Menu> data) {
        model.setData(data);
        statusLabel.setText("Menampilkan " + data.size() + " menu");
        perbaruiTombol();
    }

    /** Menu pada baris yang dipilih, atau null jika belum ada yang dipilih. */
    public Menu getMenuTerpilih() {
        int baris = menuTable.getSelectedRow();
        return baris < 0 ? null : model.get(menuTable.convertRowIndexToModel(baris));
    }

    /** Membuka form menu. Mengembalikan null jika pengguna membatalkan. */
    public Menu tampilkanDialog(String judul, Menu awal) {
        return new DialogMenu(SwingUtilities.getWindowAncestor(this), judul, awal).tampilkan();
    }

    public void tampilkanInfo(String pesan) {
        statusLabel.setText(pesan);
    }

    public void tampilkanKesalahan(String pesan) {
        JOptionPane.showMessageDialog(this, pesan, "Tidak Dapat Diproses",
                JOptionPane.ERROR_MESSAGE);
    }

    public boolean konfirmasi(String pertanyaan) {
        return JOptionPane.showConfirmDialog(this, pertanyaan, "Konfirmasi",
                JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE) == JOptionPane.YES_OPTION;
    }

    private void perbaruiTombol() {
        boolean adaPilihan = menuTable.getSelectedRow() >= 0;
        ubahButton.setEnabled(adaPilihan);
        hapusButton.setEnabled(adaPilihan);
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel atasPanel;
    private javax.swing.JButton cariButton;
    private javax.swing.JTextField cariField;
    private javax.swing.JPanel cariPanel;
    private javax.swing.JButton hapusButton;
    private javax.swing.JTable menuTable;
    private javax.swing.JLabel statusLabel;
    private javax.swing.JScrollPane tabelScroll;
    private javax.swing.JButton tambahButton;
    private javax.swing.JPanel tombolPanel;
    private javax.swing.JButton ubahButton;
    // End of variables declaration//GEN-END:variables
}
