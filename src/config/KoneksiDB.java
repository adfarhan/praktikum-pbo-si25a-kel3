/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 * Proyek  : Praktikum PBO Kelompok 3 - Sistem Kasir & Stok Koperasi Mahasiswa
 * Prodi   : Sistem Informasi UNIGAL 2026
 * @author : Ade Farhan Gunawan 7020250015
 * Peran   : Arsitek DB & Auth 
 */

package config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import javax.swing.JOptionPane;
/**
 *
 * @author Asus
 */
public class KoneksiDB {
    
    private static final String URL  = "jdbc:mysql://localhost:3306/db_koperasi_si";
    private static final String USER = "root";
    private static final String PASS = "";
    private static Connection conn;
    
    private KoneksiDB() {
        // mencegah instansiasi, class ini dipakai secara static
    }

     public static Connection getConnection() {
        try {
            if (conn == null || conn.isClosed()) {
                conn = DriverManager.getConnection(URL, USER, PASS);
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null,
                    "Gagal terhubung ke database:\n" + e.getMessage(),
                    "Koneksi Database Error",
                    JOptionPane.ERROR_MESSAGE);
            conn = null;
        }
        return conn;
    }
    
}
