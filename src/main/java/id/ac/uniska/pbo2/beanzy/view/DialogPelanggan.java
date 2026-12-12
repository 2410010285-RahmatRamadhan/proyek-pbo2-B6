package id.ac.uniska.pbo2.beanzy.view;

import com.formdev.flatlaf.FlatLaf;
import id.ac.uniska.pbo2.beanzy.model.Pelanggan;
import java.awt.Color;
import java.awt.Window;
import javax.swing.JTextField;

/**
 * Form tambah dan ubah pelanggan. Dialog hanya memeriksa isian (nama tidak kosong,
 * nomor HP 10 sampai 13 angka); pemeriksaan nomor HP ganda dilakukan PelangganController
 * karena membutuhkan data dari DAO.
 */
public class DialogPelanggan extends javax.swing.JDialog {

    // Bukan bernama id: nama itu akan menutupi paket id.ac.uniska pada kode buatan NetBeans
    private final int idPelanggan;
    private Pelanggan hasil; // tetap null jika dibatalkan

    /** @param awal pelanggan yang diubah atau isian sebelumnya, null untuk form kosong */
    public DialogPelanggan(Window pemilik, String judul, Pelanggan awal) {
        super(pemilik, judul, ModalityType.APPLICATION_MODAL);
        initComponents();
        idPelanggan = awal == null ? 0 : awal.id();

        if (awal != null) {
            namaField.setText(awal.nama());
            noHpField.setText(awal.noHp());
        }
        namaField.putClientProperty("JTextField.placeholderText", "Contoh: Budi Santoso");
        noHpField.putClientProperty("JTextField.placeholderText", "Contoh: 081234567890");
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
        noHpLabel = new javax.swing.JLabel();
        isianPanel = new javax.swing.JPanel();
        namaField = new javax.swing.JTextField();
        noHpField = new javax.swing.JTextField();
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
        namaLabel.setText("Nama pelanggan");
        namaLabel.setLabelFor(namaField);

        labelPanel.add(namaLabel);
        noHpLabel.setText("No. HP");
        noHpLabel.setLabelFor(noHpField);

        labelPanel.add(noHpLabel);

        formPanel.add(labelPanel, java.awt.BorderLayout.WEST);
        isianPanel.setLayout(new java.awt.GridLayout(0, 1, 0, 8));
        namaField.setColumns(22);

        isianPanel.add(namaField);

        isianPanel.add(noHpField);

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
            tandai(namaField, "Nama pelanggan wajib diisi");
            return;
        }
        if (nama.length() > 100) {
            tandai(namaField, "Nama pelanggan paling banyak 100 huruf");
            return;
        }
        String noHp = noHpField.getText().trim();
        if (!noHp.matches("\\d{10,13}")) {
            tandai(noHpField, "No. HP harus 10 sampai 13 angka, tanpa spasi atau tanda hubung. "
                    + "Contoh: 081234567890");
            return;
        }

        hasil = new Pelanggan(idPelanggan, nama, noHp);
        dispose();
    }

    private void tandai(JTextField field, String pesan) {
        pesanLabel.setText("<html>" + pesan + "</html>");
        field.requestFocusInWindow();
    }

    /** Menampilkan dialog dan menunggu sampai ditutup. */
    public Pelanggan tampilkan() {
        setVisible(true);
        return hasil;
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton batalButton;
    private javax.swing.JPanel bawahPanel;
    private javax.swing.JPanel formPanel;
    private javax.swing.JPanel isianPanel;
    private javax.swing.JPanel labelPanel;
    private javax.swing.JTextField namaField;
    private javax.swing.JLabel namaLabel;
    private javax.swing.JTextField noHpField;
    private javax.swing.JLabel noHpLabel;
    private javax.swing.JLabel pesanLabel;
    private javax.swing.JButton simpanButton;
    private javax.swing.JPanel tombolPanel;
    // End of variables declaration//GEN-END:variables
}
