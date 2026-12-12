/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.ac.uniska.pbo2.beanzy.dao.jdbc;

import id.ac.uniska.pbo2.beanzy.config.Database;
import id.ac.uniska.pbo2.beanzy.dao.DataAksesException;
import id.ac.uniska.pbo2.beanzy.dao.PelangganDao;
import id.ac.uniska.pbo2.beanzy.model.Pelanggan;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.SQLIntegrityConstraintViolationException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author MyBook Hype AMD
 */

/** Implementasi PelangganDao dengan MySQL/MariaDB. Seluruh SQL tabel pelanggan berada di kelas ini. */
public class PelangganDaoJdbc implements PelangganDao {

    private static final String SELECT = "SELECT id, nama, no_hp FROM pelanggan";
    
    @Override
    public List<Pelanggan> semua() {
        return query(SELECT + " ORDER BY nama");
    }

    /** Pelanggan yang nama atau nomor HP-nya mengandung kata kunci. */
    @Override
    public List<Pelanggan> cari(String kataKunci) {
        String pola = "%" + escapeLike(kataKunci) + "%";
        return query(SELECT + " WHERE nama LIKE ? OR no_hp LIKE ? ORDER BY nama", pola, pola);
    }

    @Override
    public Pelanggan cariId(int id) {
        List<Pelanggan> hasil = query(SELECT + " WHERE id = ?", id);
        return hasil.isEmpty() ? null : hasil.get(0);
    }

    @Override
    public Pelanggan cariNoHp(String noHp) {
        List<Pelanggan> hasil = query(SELECT + " WHERE no_hp = ?", noHp);
        return hasil.isEmpty() ? null : hasil.get(0);
    }

    @Override
    public Pelanggan tambah(Pelanggan pelanggan) {
        String sql = "INSERT INTO pelanggan (nama, no_hp) VALUES (?, ?)";
        try (Connection conn = Database.buka();
                PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            isiParameter(ps, pelanggan.nama(), pelanggan.noHp());
            ps.executeUpdate();
            try (ResultSet kunci = ps.getGeneratedKeys()) {
                kunci.next();
                return pelanggan.denganId(kunci.getInt(1));
            }
        } catch (SQLIntegrityConstraintViolationException e) {
            // Lapis terakhir: controller sudah memeriksa lewat cariNoHp(), ini untuk balapan dua pengguna
            throw new DataAksesException("No. HP " + pelanggan.noHp()
                    + " sudah terdaftar. Gunakan nomor lain.", e);
        } catch (SQLException e) {
            throw new DataAksesException("Pelanggan \"" + pelanggan.nama() + "\" gagal disimpan.", e);
        }
    }

    @Override
    public void ubah(Pelanggan pelanggan) {
        String sql = "UPDATE pelanggan SET nama = ?, no_hp = ? WHERE id = ?";
        try (Connection conn = Database.buka();
                PreparedStatement ps = conn.prepareStatement(sql)) {
            isiParameter(ps, pelanggan.nama(), pelanggan.noHp(), pelanggan.id());
            ps.executeUpdate();
        } catch (SQLIntegrityConstraintViolationException e) {
            throw new DataAksesException("No. HP " + pelanggan.noHp()
                    + " sudah terdaftar. Gunakan nomor lain.", e);
        } catch (SQLException e) {
            throw new DataAksesException("Pelanggan \"" + pelanggan.nama() + "\" gagal diubah.", e);
        }
    }

    @Override
    public void hapus(int id) {
        try (Connection conn = Database.buka();
                PreparedStatement ps = conn.prepareStatement("DELETE FROM pelanggan WHERE id = ?")) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLIntegrityConstraintViolationException e) {
            // Ditolak foreign key: pelanggan masih dipakai tabel penjualan
            throw new DataAksesException(
                    "Pelanggan tidak dapat dihapus karena sudah tercatat pada penjualan. "
                    + "Data pelanggan tetap disimpan agar riwayat penjualan tidak hilang.", e);
        } catch (SQLException e) {
            throw new DataAksesException("Pelanggan gagal dihapus.", e);
        }
    }
    
    /** Menjalankan SELECT dengan parameter lalu mengubah setiap baris menjadi object Pelanggan. */
    private List<Pelanggan> query(String sql, Object... parameter) {
        try (Connection conn = Database.buka();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            isiParameter(ps, parameter);
            try (ResultSet rs = ps.executeQuery()) {
                List<Pelanggan> hasil = new ArrayList<>();
                while (rs.next()) {
                    hasil.add(kePelanggan(rs));
                }
                return hasil;
            }
        } catch (SQLException e) {
            throw new DataAksesException("Data pelanggan gagal dibaca.", e);
        }
    }
    
    /** Mengisi tanda tanya pada SQL secara berurutan, dimulai dari nomor 1. */
    private static void isiParameter(PreparedStatement ps, Object... nilai) throws SQLException {
        for (int i = 0; i < nilai.length; i++) {
            ps.setObject(i + 1, nilai[i]);
        }
    }
    
    private static Pelanggan kePelanggan(ResultSet rs) throws SQLException {
        return new Pelanggan(rs.getInt("id"), rs.getString("nama"), rs.getString("no_hp"));
    }
    
    /** Karakter % dan _ yang diketik pengguna dianggap huruf biasa, bukan wildcard LIKE. */
    private static String escapeLike(String teks) {
        return teks.replace("\\", "\\\\").replace("%", "\\%").replace("_", "\\_");
    }
}
