package dao;

import config.KoneksiDB;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/** Akses tb_transaksi (penjualan). */
public class TransaksiDAO {

    private Connection koneksi() throws SQLException {
        Connection conn = KoneksiDB.getConnection();
        if (conn == null) {
            throw new SQLException("Pastikan Laragon (MySQL) sudah aktif.");
        }
        return conn;
    }

    /** Simpan penjualan dan kurangi stok. Dua-duanya berhasil atau dua-duanya batal. */
    public void simpan(String kode, int idBarang, int idUser, int jumlah) throws SQLException {
        String kurangi = "UPDATE tb_barang SET stok = stok - ? WHERE id_barang = ? AND stok >= ?";
        String catat = "INSERT INTO tb_transaksi (kode_transaksi, id_barang, id_user, jumlah, "
                + "harga_satuan, subtotal) SELECT ?, id_barang, ?, ?, harga_jual, harga_jual * ? "
                + "FROM tb_barang WHERE id_barang = ?";
        try (Connection conn = koneksi()) {
            conn.setAutoCommit(false);
            try (PreparedStatement ps1 = conn.prepareStatement(kurangi);
                 PreparedStatement ps2 = conn.prepareStatement(catat)) {
                ps1.setInt(1, jumlah);
                ps1.setInt(2, idBarang);
                ps1.setInt(3, jumlah);
                if (ps1.executeUpdate() == 0) {
                    throw new SQLException("Stok tidak cukup.");
                }
                ps2.setString(1, kode);
                ps2.setInt(2, idUser);
                ps2.setInt(3, jumlah);
                ps2.setInt(4, jumlah);
                ps2.setInt(5, idBarang);
                ps2.executeUpdate();
                conn.commit();
            } catch (SQLException e) {
                conn.rollback();
                throw e;
            }
        }
    }

    public List<Object[]> riwayat() throws SQLException {
        String sql = "SELECT t.kode_transaksi, b.nama_barang, t.jumlah, t.harga_satuan, "
                + "t.subtotal, u.nama_lengkap, t.tanggal_transaksi FROM tb_transaksi t "
                + "INNER JOIN tb_barang b ON t.id_barang = b.id_barang "
                + "INNER JOIN tb_users u ON t.id_user = u.id_user "
                + "ORDER BY t.id_transaksi DESC";
        List<Object[]> hasil = new ArrayList<>();
        try (Connection conn = koneksi();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                hasil.add(new Object[]{rs.getString(1), rs.getString(2), rs.getInt(3),
                    rs.getLong(4), rs.getLong(5), rs.getString(6), rs.getString(7)});
            }
        }
        return hasil;
    }
}
