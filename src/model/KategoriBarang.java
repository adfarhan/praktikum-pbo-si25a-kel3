/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 * Proyek   : Praktikum PBO Kelompok 3 - Sistem Kasir & Koperasi Mahasiswa
 * Prodi    : Sistem Informasi UNIGAL 2026
 * @author  : Afifah Rahma (7020250021)
 * Peran    : Navigasi & Master
 */

public class KategoriBarang {
    
private int idKategori;
    private String namaKategori;
    private String keterangan;

    public KategoriBarang(int idKategori,
                          String namaKategori,
                          String keterangan) {
        this.idKategori = idKategori;
        this.namaKategori = namaKategori;
        this.keterangan = keterangan;
    }

    public int getIdKategori() {
        return idKategori;
    }

    public String getNamaKategori() {
        return namaKategori;
    }

    public String getKeterangan() {
        return keterangan;
    }

    public void setIdKategori(int idKategori) {
        this.idKategori = idKategori;
    }

    public void setNamaKategori(String namaKategori) {
        this.namaKategori = namaKategori;
    }

    public void setKeterangan(String keterangan) {
        this.keterangan = keterangan;
    }

    @Override
    public String toString() {
        return idKategori + " - " + namaKategori;
    }
}
