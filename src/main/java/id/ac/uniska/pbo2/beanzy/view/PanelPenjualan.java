package id.ac.uniska.pbo2.beanzy.view;

import id.ac.uniska.pbo2.beanzy.model.Menu;
import id.ac.uniska.pbo2.beanzy.model.Penjualan;
import id.ac.uniska.pbo2.beanzy.model.StatusMenu;
import id.ac.uniska.pbo2.beanzy.util.FormatRupiah;
import java.awt.Component;
import java.math.BigDecimal;
import java.util.List;
import javax.swing.DefaultComboBoxModel;
import javax.swing.DefaultListCellRenderer;
import javax.swing.JButton;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;

/**
 * Halaman Penjualan. Hanya menyusun komponen dan menampilkan data;
 * listener tombol dipasang oleh PenjualanController melalui getter.
 */
public class PanelPenjualan extends javax.swing.JPanel {

    // Dibuat sebelum initComponents() karena dipakai sebagai model JTable
    private final KeranjangTableModel model = new KeranjangTableModel();

    /** Membuat panel baru. */
    public PanelPenjualan() {
        initComponents();

        keranjangTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        noHpField.putClientProperty("JTextField.placeholderText", "Kosongkan jika bukan member");
        uangField.putClientProperty("JTextField.placeholderText", "Contoh: 50000");
        menuCombo.setRenderer(new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(JList<?> list, Object value, int index,
                    boolean isSelected, boolean cellHasFocus) {
                super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
                if (value instanceof Menu menu) {
                    setText(menu.nama() + " - " + FormatRupiah.format(menu.harga())
                            + (menu.status() == StatusMenu.HABIS ? " (Habis)" : ""));
                }
                return this;
            }
        });
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        inputPanel = new javax.swing.JPanel();
        menuLabel = new javax.swing.JLabel();
        menuCombo = new javax.swing.JComboBox();
        jumlahLabel = new javax.swing.JLabel();
        jumlahSpinner = new javax.swing.JSpinner();
        tambahButton = new javax.swing.JButton();
        hapusButton = new javax.swing.JButton();
        tabelScroll = new javax.swing.JScrollPane();
        keranjangTable = new javax.swing.JTable();
        bawahPanel = new javax.swing.JPanel();
        ringkasanPanel = new javax.swing.JPanel();
        noHpLabel = new javax.swing.JLabel();
        noHpField = new javax.swing.JTextField();
        subtotalLabel = new javax.swing.JLabel();
        subtotalNilai = new javax.swing.JLabel();
        diskonLabel = new javax.swing.JLabel();
        diskonNilai = new javax.swing.JLabel();
        totalLabel = new javax.swing.JLabel();
        totalNilai = new javax.swing.JLabel();
        uangLabel = new javax.swing.JLabel();
        uangField = new javax.swing.JTextField();
        kembalianLabel = new javax.swing.JLabel();
        kembalianNilai = new javax.swing.JLabel();
        kosongLabel = new javax.swing.JLabel();
        bayarButton = new javax.swing.JButton();

        setBorder(javax.swing.BorderFactory.createEmptyBorder(12, 12, 12, 12));
        setLayout(new java.awt.BorderLayout(0, 8));

        inputPanel.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 8, 0));

        menuLabel.setText("Menu");
        inputPanel.add(menuLabel);
        inputPanel.add(menuCombo);

        jumlahLabel.setText("Jumlah");
        inputPanel.add(jumlahLabel);

        jumlahSpinner.setModel(new javax.swing.SpinnerNumberModel(1, 1, 999, 1));
        inputPanel.add(jumlahSpinner);

        tambahButton.setText("Tambah ke Keranjang");
        inputPanel.add(tambahButton);

        hapusButton.setText("Hapus Item");
        inputPanel.add(hapusButton);

        add(inputPanel, java.awt.BorderLayout.NORTH);

        keranjangTable.setModel(model);
        tabelScroll.setViewportView(keranjangTable);

        add(tabelScroll, java.awt.BorderLayout.CENTER);

        bawahPanel.setLayout(new java.awt.BorderLayout());

        ringkasanPanel.setLayout(new java.awt.GridLayout(0, 2, 8, 6));

        noHpLabel.setText("No. HP member");
        ringkasanPanel.add(noHpLabel);

        noHpField.setColumns(17);
        ringkasanPanel.add(noHpField);

        subtotalLabel.setText("Subtotal");
        ringkasanPanel.add(subtotalLabel);

        subtotalNilai.setText("Rp0");
        ringkasanPanel.add(subtotalNilai);

        diskonLabel.setText("Diskon member");
        ringkasanPanel.add(diskonLabel);

        diskonNilai.setText("Rp0");
        ringkasanPanel.add(diskonNilai);

        totalLabel.setText("Total");
        ringkasanPanel.add(totalLabel);

        totalNilai.setText("Rp0");
        ringkasanPanel.add(totalNilai);

        uangLabel.setText("Uang bayar");
        ringkasanPanel.add(uangLabel);

        uangField.setColumns(14);
        ringkasanPanel.add(uangField);

        kembalianLabel.setText("Kembalian terakhir");
        ringkasanPanel.add(kembalianLabel);

        kembalianNilai.setText("-");
        ringkasanPanel.add(kembalianNilai);
        ringkasanPanel.add(kosongLabel);

        bayarButton.setText("Bayar");
        ringkasanPanel.add(bayarButton);

        bawahPanel.add(ringkasanPanel, java.awt.BorderLayout.EAST);

        add(bawahPanel, java.awt.BorderLayout.SOUTH);
    }// </editor-fold>//GEN-END:initComponents

    public JButton getTambahButton() {
        return tambahButton;
    }

    public JButton getHapusButton() {
        return hapusButton;
    }

    public JButton getBayarButton() {
        return bayarButton;
    }

    public JTextField getNoHpField() {
        return noHpField;
    }

    public Menu getMenuTerpilih() {
        return (Menu) menuCombo.getSelectedItem();
    }

    public int getJumlah() {
        return (Integer) jumlahSpinner.getValue();
    }

    public int getBarisTerpilih() {
        int baris = keranjangTable.getSelectedRow();
        return baris < 0 ? -1 : keranjangTable.convertRowIndexToModel(baris);
    }

    public String getNoHp() {
        return noHpField.getText().trim();
    }

    public String getUangBayar() {
        return uangField.getText().trim();
    }

    /** Mengisi daftar menu dan mempertahankan menu yang sedang dipilih. */
    public void tampilkanMenu(List<Menu> daftar) {
        Menu lama = getMenuTerpilih();
        menuCombo.setModel(new DefaultComboBoxModel<>(daftar.toArray(Menu[]::new)));
        if (lama != null) {
            daftar.stream().filter(m -> m.id() == lama.id()).findFirst()
                    .ifPresent(menuCombo::setSelectedItem);
        }
    }

    public void tampilkanRincian(Penjualan rincian) {
        model.setData(rincian.items());
        subtotalNilai.setText(FormatRupiah.format(rincian.subtotal()));
        String keterangan = "";
        if (!getNoHp().isEmpty()) {
            keterangan = rincian.pelanggan() == null
                    ? " (nomor tidak terdaftar)"
                    : " (" + rincian.pelanggan().nama() + ")";
        }
        diskonNilai.setText(FormatRupiah.format(rincian.diskon()) + keterangan);
        totalNilai.setText(FormatRupiah.format(rincian.total()));
    }

    /** Menghapus satu baris dari tabel keranjang. */
    public void hapusBaris(int baris) {
        model.hapus(baris);
    }

    public void kosongkanRincian() {
        model.setData(List.of());
        subtotalNilai.setText("Rp0");
        diskonNilai.setText("Rp0");
        totalNilai.setText("Rp0");
    }

    /** Menyiapkan form untuk transaksi berikutnya. */
    public void kosongkanForm() {
        kosongkanRincian();
        noHpField.setText("");
        uangField.setText("");
        jumlahSpinner.setValue(1);
    }

    public void tampilkanBerhasil(String pesan, BigDecimal kembalian) {
        kembalianNilai.setText(FormatRupiah.format(kembalian));
        JOptionPane.showMessageDialog(this, pesan, "Transaksi Berhasil", JOptionPane.INFORMATION_MESSAGE);
    }

    public void tampilkanKesalahan(String pesan) {
        JOptionPane.showMessageDialog(this, pesan, "Tidak Dapat Diproses", JOptionPane.ERROR_MESSAGE);
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel bawahPanel;
    private javax.swing.JButton bayarButton;
    private javax.swing.JLabel diskonLabel;
    private javax.swing.JLabel diskonNilai;
    private javax.swing.JButton hapusButton;
    private javax.swing.JPanel inputPanel;
    private javax.swing.JLabel jumlahLabel;
    private javax.swing.JSpinner jumlahSpinner;
    private javax.swing.JLabel kembalianLabel;
    private javax.swing.JLabel kembalianNilai;
    private javax.swing.JTable keranjangTable;
    private javax.swing.JLabel kosongLabel;
    private javax.swing.JComboBox menuCombo;
    private javax.swing.JLabel menuLabel;
    private javax.swing.JTextField noHpField;
    private javax.swing.JLabel noHpLabel;
    private javax.swing.JPanel ringkasanPanel;
    private javax.swing.JLabel subtotalLabel;
    private javax.swing.JLabel subtotalNilai;
    private javax.swing.JScrollPane tabelScroll;
    private javax.swing.JButton tambahButton;
    private javax.swing.JLabel totalLabel;
    private javax.swing.JLabel totalNilai;
    private javax.swing.JTextField uangField;
    private javax.swing.JLabel uangLabel;
    // End of variables declaration//GEN-END:variables
}
