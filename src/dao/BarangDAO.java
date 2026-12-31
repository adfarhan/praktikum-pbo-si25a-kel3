/**
 * Proyek  : Praktikum PBO Kelompok [Nomor] - [Nama Tema]
 * Prodi   : Sistem Informasi UNIGAL 2026
 * @author : Ilham Maulana ([7020250022])
 * Peran   : CRUD Transaksi & Data Barang
 */
package dao;

import config.KoneksiDB;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import model.Barang;

/** Anggota 3 - akses tb_barang. */
public class BarangDAO {

    private Connection koneksi() throws SQLException {
        Connection conn = KoneksiDB.getConnection();
        if (conn == null) {
            throw new SQLException("Pastikan Laragon (MySQL) sudah aktif.");
        }
        return conn;
    }

    public List<Barang> findAll() throws SQLException {
        String sql = "SELECT b.id_barang, b.kode_barang, b.nama_barang, b.id_kategori, "
                + "k.nama_kategori, b.harga_beli, b.harga_jual, b.stok, b.satuan "
                + "FROM tb_barang b "
                + "INNER JOIN tb_kategori_barang k ON b.id_kategori = k.id_kategori "
                + "ORDER BY b.id_barang";
        List<Barang> daftar = new ArrayList<>();
        try (Connection conn = koneksi();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                daftar.add(new Barang(rs.getInt(1), rs.getString(2), rs.getString(3),
                        rs.getInt(4), rs.getString(5), rs.getDouble(6), rs.getDouble(7),
                        rs.getInt(8), rs.getString(9)));
            }
        }
        return daftar;
    }

    public boolean insert(Barang b) throws SQLException {
        String sql = "INSERT INTO tb_barang (kode_barang, nama_barang, id_kategori, "
                + "harga_beli, harga_jual, stok, satuan) VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = koneksi();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, b.getKode());
            ps.setString(2, b.getNama());
            ps.setInt(3, b.getIdKategori());
            ps.setDouble(4, b.getHargaBeli());
            ps.setDouble(5, b.getHargaJual());
            ps.setInt(6, b.getStok());
            ps.setString(7, b.getSatuan());
            return ps.executeUpdate() > 0;
        }
    }

    public boolean update(Barang b) throws SQLException {
        String sql = "UPDATE tb_barang SET nama_barang = ?, id_kategori = ?, harga_beli = ?, "
                + "harga_jual = ?, stok = ?, satuan = ? WHERE id_barang = ?";
        try (Connection conn = koneksi();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, b.getNama());
            ps.setInt(2, b.getIdKategori());
            ps.setDouble(3, b.getHargaBeli());
            ps.setDouble(4, b.getHargaJual());
            ps.setInt(5, b.getStok());
            ps.setString(6, b.getSatuan());
            ps.setInt(7, b.getIdBarang());
            return ps.executeUpdate() > 0;
        }
    }

    public boolean delete(int idBarang) throws SQLException {
        try (Connection conn = koneksi();
             PreparedStatement ps = conn.prepareStatement("DELETE FROM tb_barang WHERE id_barang = ?")) {
            ps.setInt(1, idBarang);
            return ps.executeUpdate() > 0;
        }
    }
}
