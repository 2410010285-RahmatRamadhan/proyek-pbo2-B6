/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.ac.uniska.pbo2.beanzy.dao.jdbc;

import id.ac.uniska.pbo2.beanzy.config.Database;
import id.ac.uniska.pbo2.beanzy.dao.DataAksesException;
import id.ac.uniska.pbo2.beanzy.dao.PenjualanDao;
import id.ac.uniska.pbo2.beanzy.model.ItemPenjualan;
import id.ac.uniska.pbo2.beanzy.model.Pengguna;
import id.ac.uniska.pbo2.beanzy.model.Penjualan;
import id.ac.uniska.pbo2.beanzy.model.Peran;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;
import java.sql.Types;

public class PenjualanDaoJdbc implements PenjualanDao {

    private static final String SQL_KASIR =
            "SELECT id, username, password_hash, peran FROM pengguna WHERE peran = ? ORDER BY id LIMIT 1";

    private static final String SQL_PENJUALAN =
            "INSERT INTO penjualan (waktu, pengguna_id, pelanggan_id, diskon, uang_bayar, status) "
            + "VALUES (?, ?, ?, ?, ?, ?)";

    private static final String SQL_ITEM =
            "INSERT INTO item_penjualan (penjualan_id, menu_id, harga_satuan, jumlah) VALUES (?, ?, ?, ?)";

    @Override
    public Pengguna cariKasir() {
        try (Connection conn = Database.buka();
             PreparedStatement ps = conn.prepareStatement(SQL_KASIR)) {
            ps.setString(1, Peran.KASIR.name());
            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.next()) {
                    return null;
                }
                return new Pengguna(rs.getInt("id"), rs.getString("username"),
                        rs.getString("password_hash"), Peran.valueOf(rs.getString("peran")));
            }
        } catch (SQLException e) {
            throw new DataAksesException("Data kasir gagal dibaca.", e);
        }
    }

    /** Header dan item disimpan bersama: semuanya berhasil (commit) atau tidak sama sekali (rollback). */
    @Override
    public Penjualan simpan(Penjualan penjualan) {
        try (Connection conn = Database.buka()) {
            conn.setAutoCommit(false);
            try {
                int id = simpanHeader(conn, penjualan);
                simpanItem(conn, id, penjualan);
                conn.commit();
                return new Penjualan(id, penjualan.waktu(), penjualan.kasir(), penjualan.pelanggan(),
                        penjualan.items(), penjualan.diskon(), penjualan.uangBayar(),
                        penjualan.status(), penjualan.alasanBatal());
            } catch (SQLException | RuntimeException e) {
                conn.rollback();
                throw e;
            }
        } catch (SQLException e) {
            throw new DataAksesException("Penjualan gagal disimpan, tidak ada data yang tersimpan. "
                    + "Periksa koneksi database lalu tekan Bayar lagi.", e);
        }
    }

    private int simpanHeader(Connection conn, Penjualan p) throws SQLException {
        try (PreparedStatement ps = conn.prepareStatement(SQL_PENJUALAN, Statement.RETURN_GENERATED_KEYS)) {
            ps.setTimestamp(1, Timestamp.valueOf(p.waktu()));
            ps.setInt(2, p.kasir().id());
            if (p.pelanggan() == null) {
                ps.setNull(3, Types.INTEGER);
            } else {
                ps.setInt(3, p.pelanggan().id());
            }
            ps.setBigDecimal(4, p.diskon());
            ps.setBigDecimal(5, p.uangBayar());
            ps.setString(6, p.status().name());
            ps.executeUpdate();
            try (ResultSet kunci = ps.getGeneratedKeys()) {
                kunci.next();
                return kunci.getInt(1);
            }
        }
    }

    private void simpanItem(Connection conn, int penjualanId, Penjualan p) throws SQLException {
        try (PreparedStatement ps = conn.prepareStatement(SQL_ITEM)) {
            for (ItemPenjualan item : p.items()) {
                ps.setInt(1, penjualanId);
                ps.setInt(2, item.menu().id());
                ps.setBigDecimal(3, item.hargaSatuan());
                ps.setInt(4, item.jumlah());
                ps.addBatch();
            }
            ps.executeBatch();
        }
    }
}