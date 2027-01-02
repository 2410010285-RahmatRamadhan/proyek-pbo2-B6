package id.ac.uniska.pbo2.beanzy.view;

import id.ac.uniska.pbo2.beanzy.model.BarisLaporanPenjualan;
import id.ac.uniska.pbo2.beanzy.model.StatusPenjualan;
import id.ac.uniska.pbo2.beanzy.util.Format;
import java.io.File;
import java.nio.file.Path;
import java.time.LocalDate;
import java.util.List;
import javax.swing.JButton;
import javax.swing.JFileChooser;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.filechooser.FileNameExtensionFilter;
import javax.swing.table.DefaultTableCellRenderer;

/**
 * Halaman Laporan Penjualan: filter tanggal dan status, tabel daftar penjualan,
 * dan tombol Ekspor CSV. Kelas ini hanya menyusun komponen dan menampilkan data;
 * listener tombol dipasang oleh LaporanPenjualanController melalui getter.
 */
public class PanelLaporanPenjualan extends javax.swing.JPanel {

    // Dibuat sebelum initComponents() karena dipakai sebagai model JTable
    private final LaporanPenjualanTableModel model = new LaporanPenjualanTableModel();

    /** Membuat panel baru. */
    public PanelLaporanPenjualan() {
        initComponents();

        // Kode tambahan yang tidak tersedia di jendela Properties
        dariField.putClientProperty("JTextField.placeholderText", "hh/bb/tttt");
        sampaiField.putClientProperty("JTextField.placeholderText", "hh/bb/tttt");
        dariField.setToolTipText("Format hari/bulan/tahun, contoh 01/12/2026");
        sampaiField.setToolTipText("Format hari/bulan/tahun, contoh 31/12/2026");

        laporanTable.getTableHeader().setReorderingAllowed(false);
        int[] lebar = {50, 130, 90, 150, 50, 90, 100, 90, 230};
        for (int i = 0; i < lebar.length; i++) {
            laporanTable.getColumnModel().getColumn(i).setPreferredWidth(lebar[i]);
        }
        RupiahRenderer rupiah = new RupiahRenderer();
        laporanTable.getColumnModel().getColumn(LaporanPenjualanTableModel.KOLOM_DISKON)
                .setCellRenderer(rupiah);
        laporanTable.getColumnModel().getColumn(LaporanPenjualanTableModel.KOLOM_TOTAL)
                .setCellRenderer(rupiah);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        atasPanel = new javax.swing.JPanel();
        filterPanel = new javax.swing.JPanel();
        dariLabel = new javax.swing.JLabel();
        dariField = new javax.swing.JTextField();
        sampaiLabel = new javax.swing.JLabel();
        sampaiField = new javax.swing.JTextField();
        statusFilterLabel = new javax.swing.JLabel();
        statusCombo = new javax.swing.JComboBox<>();
        terapkanButton = new javax.swing.JButton();
        resetButton = new javax.swing.JButton();
        eksporPanel = new javax.swing.JPanel();
        eksporButton = new javax.swing.JButton();
        cepatPanel = new javax.swing.JPanel();
        cepatLabel = new javax.swing.JLabel();
        hariIniButton = new javax.swing.JButton();
        mingguIniButton = new javax.swing.JButton();
        bulanIniButton = new javax.swing.JButton();
        tabelScroll = new javax.swing.JScrollPane();
        laporanTable = new javax.swing.JTable();
        infoLabel = new javax.swing.JLabel();

        setBorder(javax.swing.BorderFactory.createEmptyBorder(12, 12, 12, 12));
        setLayout(new java.awt.BorderLayout(0, 8));
        atasPanel.setLayout(new java.awt.BorderLayout());
        filterPanel.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 8, 0));
        dariLabel.setText("Dari tanggal");
        dariLabel.setLabelFor(dariField);

        filterPanel.add(dariLabel);
        dariField.setColumns(9);

        filterPanel.add(dariField);
        sampaiLabel.setText("sampai");
        sampaiLabel.setLabelFor(sampaiField);

        filterPanel.add(sampaiLabel);
        sampaiField.setColumns(9);

        filterPanel.add(sampaiField);
        statusFilterLabel.setText("Status");
        statusFilterLabel.setLabelFor(statusCombo);

        filterPanel.add(statusFilterLabel);
        statusCombo.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Semua", "Selesai", "Dibatalkan" }));

        filterPanel.add(statusCombo);
        terapkanButton.setText("Tampilkan");

        filterPanel.add(terapkanButton);
        resetButton.setText("Atur Ulang");

        filterPanel.add(resetButton);

        atasPanel.add(filterPanel, java.awt.BorderLayout.WEST);
        eksporPanel.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.RIGHT, 8, 0));
        eksporButton.setText("Ekspor CSV");

        eksporPanel.add(eksporButton);

        atasPanel.add(eksporPanel, java.awt.BorderLayout.EAST);
        cepatPanel.setBorder(javax.swing.BorderFactory.createEmptyBorder(8, 0, 0, 0));
        cepatPanel.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 8, 0));
        cepatLabel.setText("Pilih cepat:");

        cepatPanel.add(cepatLabel);
        hariIniButton.setText("Hari ini");

        cepatPanel.add(hariIniButton);
        mingguIniButton.setText("Minggu ini");

        cepatPanel.add(mingguIniButton);
        bulanIniButton.setText("Bulan ini");

        cepatPanel.add(bulanIniButton);

        atasPanel.add(cepatPanel, java.awt.BorderLayout.SOUTH);

        add(atasPanel, java.awt.BorderLayout.NORTH);

        laporanTable.setModel(model);
        tabelScroll.setViewportView(laporanTable);

        add(tabelScroll, java.awt.BorderLayout.CENTER);

        infoLabel.setText("Siap");

        add(infoLabel, java.awt.BorderLayout.SOUTH);
    }// </editor-fold>//GEN-END:initComponents

    // Listener tombol dipasang oleh controller melalui getter berikut
    public JButton getTerapkanButton() {
        return terapkanButton;
    }

    public JButton getResetButton() {
        return resetButton;
    }

    public JButton getEksporButton() {
        return eksporButton;
    }

    public JButton getHariIniButton() {
        return hariIniButton;
    }

    public JButton getMingguIniButton() {
        return mingguIniButton;
    }

    public JButton getBulanIniButton() {
        return bulanIniButton;
    }

    public JTextField getDariField() {
        return dariField;
    }

    public JTextField getSampaiField() {
        return sampaiField;
    }

    public String getDariTeks() {
        return dariField.getText();
    }

    public String getSampaiTeks() {
        return sampaiField.getText();
    }

    /** Status yang dipilih pada filter, atau null jika "Semua". */
    public StatusPenjualan getStatusTerpilih() {
        return switch (statusCombo.getSelectedIndex()) {
            case 1 -> StatusPenjualan.SELESAI;
            case 2 -> StatusPenjualan.DIBATALKAN;
            default -> null;
        };
    }

    /** Mengisi kolom tanggal saja; pilihan status tidak diubah. */
    public void aturTanggal(LocalDate dari, LocalDate sampai) {
        dariField.setText(Format.tanggal(dari));
        sampaiField.setText(Format.tanggal(sampai));
    }

    /** Mengisi kembali filter: rentang tanggal yang diberikan dan status "Semua". */
    public void aturFilter(LocalDate dari, LocalDate sampai) {
        aturTanggal(dari, sampai);
        statusCombo.setSelectedIndex(0);
    }

    /** Model tabel yang sedang tampil; dipakai controller untuk ekspor CSV. */
    public LaporanPenjualanTableModel getModelTabel() {
        return model;
    }

    public void tampilkanData(List<BarisLaporanPenjualan> data) {
        model.setData(data);
    }

    /** Teks ringkasan di bawah tabel (jumlah data, omzet, atau hasil ekspor). */
    public void tampilkanInfo(String pesan) {
        infoLabel.setText(pesan);
    }

    public void tampilkanKesalahan(String pesan) {
        JOptionPane.showMessageDialog(this, pesan, "Tidak Dapat Diproses",
                JOptionPane.ERROR_MESSAGE);
    }

    /**
     * Meminta pengguna memilih lokasi penyimpanan berkas CSV.
     * Mengembalikan null jika dibatalkan atau pengguna menolak menimpa berkas yang sudah ada.
     */
    public Path pilihBerkasCsv(String namaAwal) {
        JFileChooser pemilih = new JFileChooser();
        pemilih.setDialogTitle("Simpan Laporan sebagai CSV");
        pemilih.setFileFilter(new FileNameExtensionFilter("Berkas CSV (*.csv)", "csv"));
        pemilih.setSelectedFile(new File(namaAwal));
        if (pemilih.showSaveDialog(this) != JFileChooser.APPROVE_OPTION) {
            return null;
        }
        File berkas = pemilih.getSelectedFile();
        if (!berkas.getName().toLowerCase().endsWith(".csv")) {
            berkas = new File(berkas.getParentFile(), berkas.getName() + ".csv");
        }
        if (berkas.exists() && JOptionPane.showConfirmDialog(this,
                "Berkas \"" + berkas.getName() + "\" sudah ada. Timpa?", "Konfirmasi",
                JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE) != JOptionPane.YES_OPTION) {
            return null;
        }
        return berkas.toPath();
    }

    /** Menampilkan angka sebagai rupiah (Rp15.000), rata kanan. */
    private static class RupiahRenderer extends DefaultTableCellRenderer {

        RupiahRenderer() {
            setHorizontalAlignment(SwingConstants.RIGHT);
        }

        @Override
        protected void setValue(Object nilai) {
            setText(nilai instanceof Number angka ? Format.rupiah(angka.longValue()) : "");
        }
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel atasPanel;
    private javax.swing.JButton bulanIniButton;
    private javax.swing.JLabel cepatLabel;
    private javax.swing.JPanel cepatPanel;
    private javax.swing.JTextField dariField;
    private javax.swing.JLabel dariLabel;
    private javax.swing.JButton eksporButton;
    private javax.swing.JPanel eksporPanel;
    private javax.swing.JPanel filterPanel;
    private javax.swing.JButton hariIniButton;
    private javax.swing.JLabel infoLabel;
    private javax.swing.JTable laporanTable;
    private javax.swing.JButton mingguIniButton;
    private javax.swing.JButton resetButton;
    private javax.swing.JTextField sampaiField;
    private javax.swing.JLabel sampaiLabel;
    private javax.swing.JComboBox<String> statusCombo;
    private javax.swing.JLabel statusFilterLabel;
    private javax.swing.JScrollPane tabelScroll;
    private javax.swing.JButton terapkanButton;
    // End of variables declaration//GEN-END:variables
}
