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

package dao;

import config.KoneksiDB;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import model.UserSession;

/**
 * Data Access Object untuk proses autentikasi (login) ke tabel tb_users
 * pada database db_koperasi_si.
 */
public class AuthDAO {

    /**
     * Proses login: cek username & password ke tabel tb_users.
     *
     * Alurnya:
     * 1. Ambil koneksi aktif dari KoneksiDB.
     * 2. Siapkan query SELECT dengan PreparedStatement (parameter ? supaya
     *    aman dari SQL Injection, tidak digabung string biasa).
     * 3. Isi parameter username & password sesuai input dari FormLogin.
     * 4. Jalankan query, cek hasilnya (ResultSet).
     * 5. Kalau ada 1 baris yang cocok -> bungkus datanya jadi objek
     *    UserSession dan kembalikan ke FormLogin.
     * 6. Kalau tidak ada baris yang cocok -> kembalikan null (artinya
     *    username/password salah).
     *
     * @param username username yang diketik user di form
     * @param password password yang diketik user di form
     * @return UserSession jika username & password cocok, atau null jika salah
     */
    public UserSession login(String username, String password) {
        String sql = "SELECT id_user, username, nama_lengkap, role "
                + "FROM tb_users WHERE username = ? AND password = ?";

        // 1. Ambil koneksi aktif
        Connection conn = KoneksiDB.getConnection();
        if (conn == null) {
            // Koneksi gagal (misal Laragon belum running), KoneksiDB
            // sudah menampilkan dialog error-nya sendiri, di sini
            // cukup hentikan proses login.
            return null;
        }

        // 2-4. Siapkan & jalankan query
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, username);
            ps.setString(2, password);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    // 5. Username & password cocok -> bungkus jadi UserSession
                    return new UserSession(
                            rs.getInt("id_user"),
                            rs.getString("username"),
                            rs.getString("nama_lengkap"),
                            rs.getString("role")
                    );
                }
            }
        } catch (SQLException e) {
            System.err.println("Error saat login: " + e.getMessage());
        }

        // 6. Tidak ada baris yang cocok
        return null;
    }

    /**
     * Cek apakah sebuah username sudah terdaftar di tb_users.
     * Berguna untuk validasi kalau nanti ada fitur tambah user baru,
     * supaya tidak terjadi username duplikat.
     *
     * @param username username yang mau dicek
     * @return true jika username sudah ada, false jika belum
     */
    public boolean isUsernameExist(String username) {
        String sql = "SELECT id_user FROM tb_users WHERE username = ?";

        Connection conn = KoneksiDB.getConnection();
        if (conn == null) {
            return false;
        }

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, username);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        } catch (SQLException e) {
            System.err.println("Error cek username: " + e.getMessage());
            return false;
        }
    }
    
}
