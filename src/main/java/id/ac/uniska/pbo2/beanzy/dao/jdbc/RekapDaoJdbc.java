/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.ac.uniska.pbo2.beanzy.dao.jdbc;

import id.ac.uniska.pbo2.beanzy.config.Database;
import id.ac.uniska.pbo2.beanzy.dao.DataAksesException;
import id.ac.uniska.pbo2.beanzy.dao.RekapDao;
import id.ac.uniska.pbo2.beanzy.model.RekapMenu;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author MyBook Hype AMD
 */

/** Implementasi RekapDao dengan MySQL (JOIN dan GROUP BY). */
public class RekapDaoJdbc implements RekapDao {
    
    private static final String SQL_REKAP_MENU = """
            SELECT m.nama,
                   SUM(i.jumlah)                  AS jumlah,
                   SUM(i.harga_satuan * i.jumlah) AS pendapatan
            FROM item_penjualan i
            JOIN penjualan p ON p.id = i.penjualan_id
            JOIN menu m      ON m.id = i.menu_id
            WHERE p.status = 'SELESAI'
              AND p.waktu >= ? AND p.waktu < ?
            GROUP BY m.id, m.nama
            ORDER BY jumlah DESC, m.nama
            """;
    
    @Override
    public List<RekapMenu> rekapMenu(LocalDate dari, LocalDate sampai) {
        try (Connection conn = Database.buka();
             PreparedStatement ps = conn.prepareStatement(SQL_REKAP_MENU)) {
            // waktu bertipe DATETIME: sampai dibuat eksklusif pada awal hari berikutnya
            ps.setObject(1, dari.atStartOfDay());
            ps.setObject(2, sampai.plusDays(1).atStartOfDay());
            try (ResultSet rs = ps.executeQuery()) {
                List<RekapMenu> hasil = new ArrayList<>();
                while (rs.next()) {
                    hasil.add(new RekapMenu(rs.getString("nama"),
                            rs.getInt("jumlah"), rs.getLong("pendapatan")));
                }
                return hasil;
            }
        } catch (SQLException e) {
            throw new DataAksesException("Rekap menu gagal dibaca.", e);
        }
    }
}
