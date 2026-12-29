/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import config.KoneksiDB;
import model.KategoriBarang;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * Proyek   : Praktikum PBO Kelompok 3 - Koperasi Mahasiswa
 * Prodi    : Sistem Informasi UNIGAL 2026
 * @author  : Afifah Rahma (7020250021)
 * Peran    : Navigasi & Master
 */

public class KategoriBarangDAO {
    private Connection getConnectionOrThrow() throws SQLException {

    Connection conn = KoneksiDB.getConnection();

    if (conn == null) {

        throw new SQLException(
            "Koneksi database gagal. Pastikan Laragon sudah aktif."
        );
    }

    return conn;
}
    
        // 1. Menampilkan seluruh kategori
    public List<KategoriBarang> findAll() throws SQLException {

        List<KategoriBarang> daftar = new ArrayList<>();

        String sql = "SELECT id_kategori, nama_kategori, keterangan "
                   + "FROM tb_kategori_barang "
                   + "ORDER BY id_kategori";

        try (Connection conn = KoneksiDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                KategoriBarang kategori = new KategoriBarang(
                    rs.getInt("id_kategori"),
                    rs.getString("nama_kategori"),
                    rs.getString("keterangan")
                );

                daftar.add(kategori);
            }
        }

        return daftar;
    }

    // 2. Menambahkan kategori
    public boolean insert(KategoriBarang kategori)
            throws SQLException {

        String sql = "INSERT INTO tb_kategori_barang "
                   + "(nama_kategori, keterangan) VALUES (?, ?)";

        try (Connection conn = KoneksiDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, kategori.getNamaKategori());
            ps.setString(2, kategori.getKeterangan());

            return ps.executeUpdate() > 0;
        }
    }

    // 3. Mengubah kategori
    public boolean update(KategoriBarang kategori)
            throws SQLException {

        String sql = "UPDATE tb_kategori_barang "
                   + "SET nama_kategori = ?, keterangan = ? "
                   + "WHERE id_kategori = ?";

        try (Connection conn = KoneksiDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, kategori.getNamaKategori());
            ps.setString(2, kategori.getKeterangan());
            ps.setInt(3, kategori.getIdKategori());

            return ps.executeUpdate() > 0;
        }
    }

    // 4. Menghapus kategori
    public boolean delete(int idKategori)
            throws SQLException {

        String sql = "DELETE FROM tb_kategori_barang "
                   + "WHERE id_kategori = ?";

        try (Connection conn = getConnectionOrThrow();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, idKategori);

            return ps.executeUpdate() > 0;
        }
    }
}

