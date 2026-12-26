package id.ac.uniska.pbo2.beanzy.dao.jdbc;

import id.ac.uniska.pbo2.beanzy.config.Database;
import id.ac.uniska.pbo2.beanzy.dao.DataAksesException;
import id.ac.uniska.pbo2.beanzy.dao.LaporanPenjualanDao;
import id.ac.uniska.pbo2.beanzy.model.BarisLaporanPenjualan;
import id.ac.uniska.pbo2.beanzy.model.StatusPenjualan;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * Implementasi LaporanPenjualanDao dengan MySQL/MariaDB. Satu query menggabungkan
 * penjualan, pengguna (kasir), pelanggan, dan item_penjualan.
 */
public class LaporanPenjualanDaoJdbc implements LaporanPenjualanDao {

    // LEFT JOIN pelanggan: penjualan tanpa pelanggan tetap tampil.
    // LEFT JOIN item_penjualan + COALESCE: penjualan tanpa item tetap tampil dengan nilai 0.
    // Total tidak disimpan di tabel, jadi subtotal dihitung dari harga_satuan * jumlah.
    private static final String SELECT = """
            SELECT p.id, p.waktu, u.username AS kasir, pl.nama AS pelanggan,
                   COALESCE(SUM(i.jumlah), 0) AS jumlah_item,
                   COALESCE(SUM(i.harga_satuan * i.jumlah), 0) AS subtotal,
                   p.diskon, p.status, p.alasan_batal
            FROM penjualan p
            JOIN pengguna u ON u.id = p.pengguna_id
            LEFT JOIN pelanggan pl ON pl.id = p.pelanggan_id
            LEFT JOIN item_penjualan i ON i.penjualan_id = p.id
            WHERE p.waktu >= ? AND p.waktu < ?
            """;

    private static final String FILTER_STATUS = " AND p.status = ?\n";

    private static final String GROUP_ORDER = """
            GROUP BY p.id, p.waktu, u.username, pl.nama, p.diskon, p.status, p.alasan_batal
            ORDER BY p.waktu DESC, p.id DESC
            """;

    @Override
    public List<BarisLaporanPenjualan> cari(LocalDate dari, LocalDate sampai, StatusPenjualan status) {
        String sql = SELECT + (status == null ? "" : FILTER_STATUS) + GROUP_ORDER;
        try (Connection conn = Database.buka();
                PreparedStatement ps = conn.prepareStatement(sql)) {
            // Batas atas eksklusif pada awal hari berikutnya, supaya seluruh tanggal "sampai" ikut terhitung
            ps.setTimestamp(1, Timestamp.valueOf(dari.atStartOfDay()));
            ps.setTimestamp(2, Timestamp.valueOf(sampai.plusDays(1).atStartOfDay()));
            if (status != null) {
                ps.setString(3, status.name());
            }
            try (ResultSet rs = ps.executeQuery()) {
                List<BarisLaporanPenjualan> hasil = new ArrayList<>();
                while (rs.next()) {
                    hasil.add(keBaris(rs));
                }
                return hasil;
            }
        } catch (SQLException e) {
            throw new DataAksesException("Data laporan penjualan gagal dibaca.", e);
        }
    }

    private static BarisLaporanPenjualan keBaris(ResultSet rs) throws SQLException {
        return new BarisLaporanPenjualan(
                rs.getInt("id"),
                rs.getTimestamp("waktu").toLocalDateTime(),
                rs.getString("kasir"),
                rs.getString("pelanggan"), // null jika bukan pelanggan terdaftar
                rs.getInt("jumlah_item"),
                rs.getBigDecimal("subtotal"),
                rs.getBigDecimal("diskon"),
                StatusPenjualan.valueOf(rs.getString("status")),
                rs.getString("alasan_batal"));
    }
}
