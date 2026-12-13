/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.ac.uniska.pbo2.beanzy.dao.jdbc;

import id.ac.uniska.pbo2.beanzy.config.Database;
import id.ac.uniska.pbo2.beanzy.dao.DataAksesException;
import id.ac.uniska.pbo2.beanzy.dao.MenuDao;
import id.ac.uniska.pbo2.beanzy.model.Kategori;
import id.ac.uniska.pbo2.beanzy.model.Menu;
import id.ac.uniska.pbo2.beanzy.model.StatusMenu;
import java.math.RoundingMode;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.SQLIntegrityConstraintViolationException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Implementasi MenuDao dengan MySQL/MariaDB. Seluruh SQL tabel menu berada di kelas ini. */
public class MenuDaoJdbc implements MenuDao {

    private static final String SELECT = "SELECT id, nama, kategori, harga, status FROM menu";

    @Override
    public List<Menu> semua() {
        return query(SELECT + " ORDER BY nama");
    }

    /**
     * Menu yang namanya mengandung kata kunci, atau yang kategorinya (label seperti "Non Kopi")
     * mengandung kata kunci. Perilakunya sama dengan MenuDaoMemori.cari().
     */
    @Override
    public List<Menu> cari(String kataKunci) {
        List<Object> parameter = new ArrayList<>();
        parameter.add("%" + escapeLike(kataKunci) + "%");

        // Kategori disimpan sebagai ENUM, sedangkan pengguna mengetik labelnya.
        // Karena itu label dicocokkan di Java, lalu nama ENUM yang cocok dikirim sebagai parameter.
        String kata = kataKunci.toLowerCase();
        List<String> kategoriCocok = new ArrayList<>();
        for (Kategori kategori : Kategori.values()) {
            if (kategori.toString().toLowerCase().contains(kata)) {
                kategoriCocok.add(kategori.name());
            }
        }

        String sql = SELECT + " WHERE nama LIKE ?";
        if (!kategoriCocok.isEmpty()) {
            // Yang digabung hanya tanda tanya; nilai dari pengguna tetap lewat parameter.
            sql += " OR kategori IN (" + String.join(", ", Collections.nCopies(kategoriCocok.size(), "?")) + ")";
            parameter.addAll(kategoriCocok);
        }
        return query(sql + " ORDER BY nama", parameter.toArray());
    }

    @Override
    public Menu cariId(int id) {
        List<Menu> hasil = query(SELECT + " WHERE id = ?", id);
        return hasil.isEmpty() ? null : hasil.get(0);
    }

    /** Huruf besar dan kecil dianggap sama karena kolom nama memakai collation utf8mb4_general_ci. */
    @Override
    public Menu cariNama(String nama) {
        List<Menu> hasil = query(SELECT + " WHERE nama = ?", nama);
        return hasil.isEmpty() ? null : hasil.get(0);
    }

    @Override
    public Menu tambah(Menu menu) {
        String sql = "INSERT INTO menu (nama, kategori, harga, status) VALUES (?, ?, ?, ?)";
        try (Connection conn = Database.buka();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            isiParameter(ps, menu.nama(), menu.kategori().name(), menu.harga(), menu.status().name());
            ps.executeUpdate();
            try (ResultSet kunci = ps.getGeneratedKeys()) {
                kunci.next();
                return menu.denganId(kunci.getInt(1));
            }
        } catch (SQLIntegrityConstraintViolationException e) {
            // Lapis terakhir: controller sudah memeriksa lewat cariNama(), ini untuk balapan dua pengguna
            throw new DataAksesException("Menu \"" + menu.nama() + "\" sudah ada. Gunakan nama lain.", e);
        } catch (SQLException e) {
            throw new DataAksesException("Menu \"" + menu.nama() + "\" gagal disimpan.", e);
        }
    }

    @Override
    public void ubah(Menu menu) {
        String sql = "UPDATE menu SET nama = ?, kategori = ?, harga = ?, status = ? WHERE id = ?";
        try (Connection conn = Database.buka();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            isiParameter(ps, menu.nama(), menu.kategori().name(), menu.harga(), menu.status().name(),
                    menu.id());
            ps.executeUpdate();
        } catch (SQLIntegrityConstraintViolationException e) {
            throw new DataAksesException("Menu \"" + menu.nama() + "\" sudah ada. Gunakan nama lain.", e);
        } catch (SQLException e) {
            throw new DataAksesException("Menu \"" + menu.nama() + "\" gagal diubah.", e);
        }
    }

    @Override
    public void hapus(int id) {
        try (Connection conn = Database.buka();
             PreparedStatement ps = conn.prepareStatement("DELETE FROM menu WHERE id = ?")) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLIntegrityConstraintViolationException e) {
            // Ditolak foreign key: menu masih dipakai tabel item_penjualan
            throw new DataAksesException(
                    "Menu tidak dapat dihapus karena sudah tercatat pada penjualan. "
                            + "Ubah statusnya menjadi Habis jika menu tidak dijual lagi.", e);
        } catch (SQLException e) {
            throw new DataAksesException("Menu gagal dihapus.", e);
        }
    }

    /** Menjalankan SELECT dengan parameter lalu mengubah setiap baris menjadi object Menu. */
    private List<Menu> query(String sql, Object... parameter) {
        try (Connection conn = Database.buka();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            isiParameter(ps, parameter);
            try (ResultSet rs = ps.executeQuery()) {
                List<Menu> hasil = new ArrayList<>();
                while (rs.next()) {
                    hasil.add(keMenu(rs));
                }
                return hasil;
            }
        } catch (SQLException e) {
            throw new DataAksesException("Data menu gagal dibaca.", e);
        }
    }

    /** Mengisi tanda tanya pada SQL secara berurutan, dimulai dari nomor 1. */
    private static void isiParameter(PreparedStatement ps, Object... nilai) throws SQLException {
        for (int i = 0; i < nilai.length; i++) {
            ps.setObject(i + 1, nilai[i]);
        }
    }

    private static Menu keMenu(ResultSet rs) throws SQLException {
        return new Menu(rs.getInt("id"), rs.getString("nama"),
                Kategori.valueOf(rs.getString("kategori")),
                rs.getBigDecimal("harga").setScale(0, RoundingMode.HALF_UP),
                StatusMenu.valueOf(rs.getString("status")));
    }

    /** Karakter % dan _ yang diketik pengguna dianggap huruf biasa, bukan wildcard LIKE. */
    private static String escapeLike(String teks) {
        return teks.replace("\\", "\\\\").replace("%", "\\%").replace("_", "\\_");
    }
}
