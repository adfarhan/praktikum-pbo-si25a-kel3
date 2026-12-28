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
   private final String username;
    private final String namaLengkap;
    private final String role; // "Admin" atau "Dosen"

    public UserSession(String u, String n, String r) {
        this.username = u;
        this.namaLengkap = n;
        this.role = r;
    }

    public String getUsername()    { return username; }
    public String getNamaLengkap() { return namaLengkap; }
    public String getRole()        { return role; } 
}
