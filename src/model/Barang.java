/**
 * Proyek  : Praktikum PBO Kelompok [Nomor] - [Nama Tema]
 * Prodi   : Sistem Informasi UNIGAL 2026
 * @author : Ilham Maulana ([7020250022])
 * Peran   : CRUD Transaksi & Data Barang
 */

package model;

/** Anggota 3 - data satu baris tb_barang. */
public class Barang {
    private int idBarang;
    private String kode;
    private String nama;
    private int idKategori;
    private String namaKategori;
    private double hargaBeli;
    private double hargaJual;
    private int stok;
    private String satuan;

    public Barang(int idBarang, String kode, String nama, int idKategori, String namaKategori,
            double hargaBeli, double hargaJual, int stok, String satuan) {
        this.idBarang = idBarang;
        this.kode = kode;
        this.nama = nama;
        this.idKategori = idKategori;
        this.namaKategori = namaKategori;
        this.hargaBeli = hargaBeli;
        this.hargaJual = hargaJual;
        this.stok = stok;
        this.satuan = satuan;
    }

    public int getIdBarang() { return idBarang; }
    public String getKode() { return kode; }
    public String getNama() { return nama; }
    public int getIdKategori() { return idKategori; }
    public String getNamaKategori() { return namaKategori; }
    public double getHargaBeli() { return hargaBeli; }
    public double getHargaJual() { return hargaJual; }
    public int getStok() { return stok; }
    public String getSatuan() { return satuan; }
}
