/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.ac.uniska.pbo2.beanzy.config;

import java.io.FileInputStream;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

/**
 *
 * @author MyBook Hype AMD
 */
public final class Database {
    
    private static final String BERKAS_KONFIGURASI = "config.properties";
    
    private Database() {
    }
    
    public static Connection buka() throws SQLException {
        Properties config = bacaKonfigurasi();
        String url = config.getProperty("db.url");
        String user = config.getProperty("db.user", "root");
        String password = config.getProperty("db.password", "");
        if (url == null || url.isBlank()) {
            throw new SQLException("db.url belum diisi di config.properties.");
        }
        return DriverManager.getConnection(url, user, password);
    }
    
    private static Properties bacaKonfigurasi() throws SQLException {
        Properties config = new Properties();
        try (FileInputStream in = new FileInputStream(BERKAS_KONFIGURASI)) {
            config.load(in);
        } catch (IOException e) {
            throw new SQLException("Berkas config.properties tidak ditemukan. "
                    + "Salin config.example.properties menjadi config.properties.", e);
        }
        return config;
    }
}
