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

package model;

/**
 *
 * @author Asus
 */
public class UserSession {
   private int idUser;
    private String username;
    private String namaLengkap;
    private String role; // "admin" atau "kasir"

    public UserSession(int idUser, String username, String namaLengkap, String role) {
        this.idUser = idUser;
        this.username = username;
        this.namaLengkap = namaLengkap;
        this.role = role;
    }

    public int getIdUser() {
        return idUser;
    }

    public String getUsername() {
        return username;
    }

    public String getNamaLengkap() {
        return namaLengkap;
    }

    public String getRole() {
        return role;
    }

    public boolean isAdmin() {
        return "admin".equalsIgnoreCase(role);
    }

    public boolean isKasir() {
        return "kasir".equalsIgnoreCase(role);
    }

    @Override
    public String toString() {
        return namaLengkap + " (" + role + ")";
    }
}
