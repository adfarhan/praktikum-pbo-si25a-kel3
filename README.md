# Sistem Kasir & Stok Koperasi Mahasiswa

Praktikum Pemrograman Berbasis Objek (PBO) — Program Studi Sistem Informasi, Universitas Galuh (UNIGAL) 2026.

Aplikasi desktop (Java Swing) untuk mengelola kategori barang, daftar produk beserta harga/stok, dan rekap transaksi penjualan harian pada koperasi mahasiswa.

---

## 👥 Identitas Kelompok

**Kelompok 3 — Kelas SI25A**

| No | Nama Lengkap | NIM | Peran |
|----|--------------|-----|-------|
| 1  | Ade Farhan Gunawan | 7020250015 | Arsitek DB & Auth |
| 2  | _Nama Anggota 2_ | _NIM_ | _Peran (misal: UI/UX & Form Kategori)_ |
| 3  | _Nama Anggota 3_ | _NIM_ | _Peran (misal: Modul Barang/Stok)_ |
| 4  | _Nama Anggota 4_ | _NIM_ | _Peran (misal: Modul Transaksi)_ |

> ✏️ *Lengkapi tabel di atas sesuai anggota kelompok yang sebenarnya.*

---

## 📝 Deskripsi Aplikasi

Sistem Kasir & Stok Koperasi Mahasiswa adalah aplikasi berbasis Java Swing yang membantu pengurus koperasi mahasiswa dalam:

- **Mengelola kategori barang** — menambah, mengubah, menghapus kategori produk (data master).
- **Mengelola data barang** — mencatat nama barang, harga jual, dan stok, terhubung ke kategori terkait.
- **Mencatat transaksi penjualan** — merekam transaksi harian secara otomatis mengurangi stok barang terkait.
- **Autentikasi pengguna** — login dengan peran berbeda (**admin** dan **kasir**) untuk membatasi akses fitur.

---

## 🗄️ Struktur Database & ERD

**Nama database:** `db_koperasi_si`

### Tabel

| Tabel | Jenis | Keterangan |
|---|---|---|
| `tb_users` | Master | Data pengguna & kredensial login (`id_user`, `username`, `password`, `nama_lengkap`, `role`) |
| `tb_kategori_barang` | Master | Data kategori produk |
| `tb_barang` | Transaksional (FK) | Data produk, terhubung ke `tb_kategori_barang` |
| `tb_transaksi` | Transaksional (FK) | Data penjualan harian, terhubung ke `tb_barang` dan `tb_users` |

### Entity Relationship Diagram (ERD)

```mermaid
erDiagram
    TB_USERS {
        int id_user PK
        string username
        string password
        string nama_lengkap
        string role
    }

    TB_KATEGORI_BARANG {
        int id_kategori PK
        string nama_kategori
    }

    TB_BARANG {
        int id_barang PK
        int id_kategori FK
        string nama_barang
        int harga
        int stok
    }

    TB_TRANSAKSI {
        int id_transaksi PK
        int id_barang FK
        int id_user FK
        int jumlah
        int total_harga
        datetime tanggal_transaksi
    }

    TB_KATEGORI_BARANG ||--o{ TB_BARANG : "memiliki"
    TB_BARANG ||--o{ TB_TRANSAKSI : "terjual dalam"
    TB_USERS ||--o{ TB_TRANSAKSI : "mencatat"
```

> ✏️ *Sesuaikan nama kolom pada `tb_kategori_barang`, `tb_barang`, dan `tb_transaksi` di atas jika berbeda dengan struktur database final kalian. File SQL lengkap ada di folder [`database/`](./database).*

---

## ⚙️ Cara Menjalankan Project

### Kebutuhan (Prerequisites)
- [NetBeans IDE](https://netbeans.apache.org/) (dengan dukungan Java Swing / GUI Builder)
- [JDK](https://www.oracle.com/java/technologies/downloads/) versi 8 atau lebih baru
- Server MySQL aktif (misal via [Laragon](https://laragon.org/) atau XAMPP)
- Driver JDBC MySQL (`mysql-connector-j`) — sudah disediakan di folder `lib/`

### Langkah-langkah

1. **Clone repository**
   ```bash
   git clone https://github.com/adfarhan/praktikum-pbo-si25a-kel3.git
   ```

2. **Siapkan database**
   - Nyalakan MySQL (Laragon/XAMPP).
   - Buat database baru bernama `db_koperasi_si`.
   - Import file `database/database.sql` ke database tersebut (lewat phpMyAdmin → tab *Import*, atau via terminal):
     ```bash
     mysql -u root -p db_koperasi_si < database/database.sql
     ```

3. **Buka project di NetBeans**
   - Pilih **File → Open Project**, arahkan ke folder hasil clone.
   - Pastikan `lib/mysql-connector-j-x.x.x.jar` sudah terdaftar di **Libraries** project (klik kanan project → Properties → Libraries, tambahkan jika belum ada).

4. **Sesuaikan konfigurasi koneksi database** (jika perlu)
   Cek file `src/config/KoneksiDB.java`, sesuaikan jika URL/username/password MySQL kamu berbeda:
   ```java
   private static final String URL  = "jdbc:mysql://localhost:3306/db_koperasi_si";
   private static final String USER = "root";
   private static final String PASS = "";
   ```

5. **Jalankan aplikasi**
   - Klik kanan project → **Clean and Build**.
   - Jalankan `FormLogin.java` (klik kanan file → **Run File**), atau tombol **Run** utama jika `FormLogin` sudah diset sebagai *Main Class*.

6. **Login**
   Gunakan akun contoh berikut (atau sesuai data yang sudah di-import):

   | Username | Password | Role |
   |---|---|---|
   | `admin` | `admin123` | admin |
   | `kasir` | `kasir123` | kasir |

---

## 📸 Screenshot Aplikasi

### Form Login
![Form Login](./docs/screenshot_login.png)

### Form Utama
![Form Utama](./docs/screenshot_formutama.png)

> ✏️ *Tambahkan screenshot fitur lain (kategori barang, daftar barang, transaksi) di sini begitu modul-modul tersebut selesai dibuat. Simpan filenya di folder [`docs/`](./docs) lalu tambahkan baris gambar baru seperti contoh di atas.*

---

## 📁 Struktur Folder Project

```
praktikum-pbo-si25a-kel3/
├── src/
│   ├── config/   → KoneksiDB.java
│   ├── model/    → UserSession, Master, Transaksi
│   ├── dao/      → AuthDAO, MasterDAO, TransaksiDAO
│   └── view/     → FormLogin, FormUtama, Dialog... (.java & .form)
├── lib/          → mysql-connector-j-x.x.x.jar
├── nbproject/    → konfigurasi proyek NetBeans
├── build.xml     → skrip build Ant bawaan NetBeans
├── database/     → database.sql (ekspor phpMyAdmin)
├── docs/         → Laporan_Kelompok3.pdf & screenshot aplikasi
├── README.md     → dokumen ini
└── .gitignore
```

---

## 📄 Laporan

Laporan lengkap kelompok tersedia di [`docs/Laporan_Kelompok3.pdf`](./docs/Laporan_Kelompok3.pdf).
