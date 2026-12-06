package id.ac.uniska.pbo2.beanzy.view;

import com.formdev.flatlaf.FlatLaf;
import id.ac.uniska.pbo2.beanzy.model.Kategori;
import id.ac.uniska.pbo2.beanzy.model.Menu;
import id.ac.uniska.pbo2.beanzy.model.StatusMenu;
import java.awt.Color;
import java.awt.Window;
import java.math.BigDecimal;
import javax.swing.JTextField;

/**
 * Form tambah dan ubah menu. Dialog hanya memeriksa isian; pemeriksaan nama ganda
 * dilakukan MenuController karena membutuhkan data dari DAO.
 */
public class DialogMenu extends javax.swing.JDialog {

    // Bukan bernama id: nama itu akan menutupi paket id.ac.uniska pada kode buatan NetBeans
    private final int idMenu;
    private Menu hasil; // tetap null jika dibatalkan

    /** @param awal menu yang diubah atau isian sebelumnya, null untuk form kosong */
    public DialogMenu(Window pemilik, String judul, Menu awal) {
        super(pemilik, judul, ModalityType.APPLICATION_MODAL);
        initComponents();
        idMenu = awal == null ? 0 : awal.id();

        if (awal != null) {
            namaField.setText(awal.nama());
            kategoriCombo.setSelectedItem(awal.kategori());
            hargaField.setText(awal.harga().toPlainString());
            statusCombo.setSelectedItem(awal.status());
        }
        namaField.putClientProperty("JTextField.placeholderText", "Contoh: Es Kopi Susu");
        hargaField.putClientProperty("JTextField.placeholderText", "Contoh: 18000");
        pesanLabel.putClientProperty("FlatLaf.styleClass", "small");
        pesanLabel.setForeground(FlatLaf.isLafDark()
                ? new Color(0xFF8A80) : new Color(0xC62828));
        getRootPane().setDefaultButton(simpanButton);

        pack();
        setLocationRelativeTo(pemilik);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        formPanel = new javax.swing.JPanel();
        labelPanel = new javax.swing.JPanel();
        namaLabel = new javax.swing.JLabel();
        kategoriLabel = new javax.swing.JLabel();
        hargaLabel = new javax.swing.JLabel();
        statusLabel = new javax.swing.JLabel();
        isianPanel = new javax.swing.JPanel();
        namaField = new javax.swing.JTextField();
        kategoriCombo = new javax.swing.JComboBox<>();
        hargaField = new javax.swing.JTextField();
        statusCombo = new javax.swing.JComboBox<>();
        bawahPanel = new javax.swing.JPanel();
        pesanLabel = new javax.swing.JLabel();
        tombolPanel = new javax.swing.JPanel();
        batalButton = new javax.swing.JButton();
        simpanButton = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setResizable(false);
        getContentPane().setLayout(new java.awt.BorderLayout());
        formPanel.setBorder(javax.swing.BorderFactory.createEmptyBorder(16, 16, 8, 16));
        formPanel.setLayout(new java.awt.BorderLayout(12, 0));
        labelPanel.setLayout(new java.awt.GridLayout(0, 1, 0, 8));
        namaLabel.setText("Nama menu");
        namaLabel.setLabelFor(namaField);

        labelPanel.add(namaLabel);
        kategoriLabel.setText("Kategori");
        kategoriLabel.setLabelFor(kategoriCombo);

        labelPanel.add(kategoriLabel);
        hargaLabel.setText("Harga (Rp)");
        hargaLabel.setLabelFor(hargaField);

        labelPanel.add(hargaLabel);
        statusLabel.setText("Status");
        statusLabel.setLabelFor(statusCombo);

        labelPanel.add(statusLabel);

        formPanel.add(labelPanel, java.awt.BorderLayout.WEST);
        isianPanel.setLayout(new java.awt.GridLayout(0, 1, 0, 8));
        namaField.setColumns(22);

        isianPanel.add(namaField);
        kategoriCombo.setModel(new javax.swing.DefaultComboBoxModel<>(id.ac.uniska.pbo2.beanzy.model.Kategori.values()));

        isianPanel.add(kategoriCombo);

        isianPanel.add(hargaField);
        statusCombo.setModel(new javax.swing.DefaultComboBoxModel<>(id.ac.uniska.pbo2.beanzy.model.StatusMenu.values()));

        isianPanel.add(statusCombo);

        formPanel.add(isianPanel, java.awt.BorderLayout.CENTER);

        getContentPane().add(formPanel, java.awt.BorderLayout.CENTER);

        bawahPanel.setBorder(javax.swing.BorderFactory.createEmptyBorder(0, 16, 16, 16));
        bawahPanel.setLayout(new java.awt.BorderLayout(0, 8));
        pesanLabel.setText(" ");

        bawahPanel.add(pesanLabel, java.awt.BorderLayout.NORTH);
        tombolPanel.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.RIGHT, 8, 0));
        batalButton.setText("Batal");
        batalButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                batalButtonActionPerformed(evt);
            }
        });

        tombolPanel.add(batalButton);
        simpanButton.setText("Simpan");
        simpanButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                simpanButtonActionPerformed(evt);
            }
        });

        tombolPanel.add(simpanButton);

        bawahPanel.add(tombolPanel, java.awt.BorderLayout.SOUTH);

        getContentPane().add(bawahPanel, java.awt.BorderLayout.SOUTH);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void batalButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_batalButtonActionPerformed
        dispose();
    }//GEN-LAST:event_batalButtonActionPerformed

    private void simpanButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_simpanButtonActionPerformed
        simpan();
    }//GEN-LAST:event_simpanButtonActionPerformed

    private void simpan() {
        String nama = namaField.getText().trim();
        if (nama.isEmpty()) {
            tandai(namaField, "Nama menu wajib diisi");
            return;
        }
        if (nama.length() > 50) {
            tandai(namaField, "Nama menu paling banyak 50 huruf");
            return;
        }
        BigDecimal harga = bacaHarga(hargaField.getText());
        if (harga == null || harga.signum() <= 0) {
            tandai(hargaField, "Harga harus angka lebih dari 0 tanpa titik. Contoh: 18000");
            return;
        }

        hasil = new Menu(idMenu, nama, (Kategori) kategoriCombo.getSelectedItem(), harga,
                (StatusMenu) statusCombo.getSelectedItem());
        dispose();
    }

    /** Mengembalikan null jika teks bukan bilangan bulat positif (paling banyak 9 digit). */
    private static BigDecimal bacaHarga(String teks) {
        String bersih = teks.trim();
        return bersih.matches("\\d{1,9}") ? new BigDecimal(bersih) : null;
    }

    private void tandai(JTextField field, String pesan) {
        pesanLabel.setText(pesan);
        field.requestFocusInWindow();
    }

    /** Menampilkan dialog dan menunggu sampai ditutup. */
    public Menu tampilkan() {
        setVisible(true);
        return hasil;
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton batalButton;
    private javax.swing.JPanel bawahPanel;
    private javax.swing.JPanel formPanel;
    private javax.swing.JTextField hargaField;
    private javax.swing.JLabel hargaLabel;
    private javax.swing.JPanel isianPanel;
    private javax.swing.JComboBox<id.ac.uniska.pbo2.beanzy.model.Kategori> kategoriCombo;
    private javax.swing.JLabel kategoriLabel;
    private javax.swing.JPanel labelPanel;
    private javax.swing.JTextField namaField;
    private javax.swing.JLabel namaLabel;
    private javax.swing.JLabel pesanLabel;
    private javax.swing.JButton simpanButton;
    private javax.swing.JComboBox<id.ac.uniska.pbo2.beanzy.model.StatusMenu> statusCombo;
    private javax.swing.JLabel statusLabel;
    private javax.swing.JPanel tombolPanel;
    // End of variables declaration//GEN-END:variables
}
