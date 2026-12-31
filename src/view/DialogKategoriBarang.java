/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JDialog.java to edit this template
 */
package view;

import dao.KategoriBarangDAO;
import model.KategoriBarang;
import java.sql.SQLException;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.ListSelectionModel;
import javax.swing.table.DefaultTableModel;

/**
 * Proyek   : Praktikum PBO Kelompok 3 - Koperasi Mahasiswa
 * Prodi    : Sistem Informasi UNIGAL 2026
 * @author  : Afifah Rahma (7020250021)
 * Peran    : Navigasi & Master
 */

public class DialogKategoriBarang extends javax.swing.JDialog {
    private KategoriBarangDAO kategoriDAO = new KategoriBarangDAO();
    
    private DefaultTableModel modelTabel;
    private final boolean isAdmin;
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(DialogKategoriBarang.class.getName());

    /**
     * Creates new form DialogKategoriBarang
     */
    public DialogKategoriBarang(java.awt.Frame parent, boolean modal, boolean isAdmin) {
        super(parent, modal);
        this.isAdmin = isAdmin;
        initComponents();
        
        // Mengatur hak akses berdasarkan role
btnSimpan.setEnabled(isAdmin);
btnUbah.setEnabled(isAdmin);
btnHapus.setEnabled(isAdmin);
btnReset.setEnabled(isAdmin);
        
txtNamaKategori.setEditable(isAdmin);
txtKeterangan.setEditable(isAdmin);

    setLocationRelativeTo(parent);

    aturTabel();

    tampilData();

    tblKategori.addMouseListener(
        new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                pilihBaris();
            }
        }
    );
    }

        private void aturTabel() {

        modelTabel = new DefaultTableModel(
            new Object[]{"ID", "Nama Kategori", "Keterangan"}, 0
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tblKategori.setModel(modelTabel);
        tblKategori.setSelectionMode(
    javax.swing.ListSelectionModel.SINGLE_SELECTION
);
tblKategori.setRowHeight(24);
            }

    // MENAMPILKAN DATA DARI DATABASE
 
private void tampilData() {

    modelTabel.setRowCount(0);

    try {

        List<KategoriBarang> daftar = kategoriDAO.findAll();

        for (KategoriBarang k : daftar) {

            modelTabel.addRow(new Object[]{
                k.getIdKategori(),
                k.getNamaKategori(),
                k.getKeterangan()
            });
        }

    } catch (SQLException e) {

        JOptionPane.showMessageDialog(
            this,
            "Gagal menampilkan data kategori: " + e.getMessage(),
            "Kesalahan Database",
            JOptionPane.ERROR_MESSAGE
        );
    }
    }

    private void simpanKategori() {
        if (!isAdmin) return;

        String nama = txtNamaKategori.getText().trim();
        String keterangan = txtKeterangan.getText().trim();

         // Validasi nama kategori
        if (nama.isEmpty()) {
            JOptionPane.showMessageDialog(
                this, "Nama kategori wajib diisi!"
            );
            txtNamaKategori.requestFocus();
            return;
        }

        if (nama.length() > 100) {
            JOptionPane.showMessageDialog(
                this, "Nama kategori maksimal 100 karakter!"
            );
            return;
        }
 // Validasi panjang keterangan
    if (keterangan.length() > 255) {

        JOptionPane.showMessageDialog(
            this,
            "Keterangan maksimal 255 karakter!"
        );

        return;
    }

    // Membuat objek kategori baru
    KategoriBarang kategori = new KategoriBarang(
        0,
        nama,
        keterangan.isEmpty() ? null : keterangan
    );

    try {

        if (kategoriDAO.insert(kategori)) {

            JOptionPane.showMessageDialog(
                this,
                "Kategori berhasil disimpan!"
            );

            tampilData();
            resetForm();

        } else {

            JOptionPane.showMessageDialog(
                this,
                "Data kategori gagal disimpan!"
            );
        }

    } catch (SQLException e) {

        JOptionPane.showMessageDialog(
            this,
            "Gagal menyimpan kategori: " + e.getMessage(),
            "Kesalahan Database",
            JOptionPane.ERROR_MESSAGE
        );
    }
}
    private void ubahKategori() {
        if (!isAdmin) return;

    int baris = tblKategori.getSelectedRow();

    // Pastikan ada baris yang dipilih
    if (baris == -1) {

        JOptionPane.showMessageDialog(
            this,
            "Pilih kategori yang ingin diubah!"
        );

        return;
    }

    String nama = txtNamaKategori.getText().trim();
    String keterangan = txtKeterangan.getText().trim();

    // Validasi nama
    if (nama.isEmpty()) {

        JOptionPane.showMessageDialog(
            this,
            "Nama kategori wajib diisi!"
        );

        txtNamaKategori.requestFocus();
        return;
    }

    if (nama.length() > 100) {

        JOptionPane.showMessageDialog(
            this,
            "Nama kategori maksimal 100 karakter!"
        );

        return;
    }

    // Validasi keterangan
    if (keterangan.length() > 255) {

        JOptionPane.showMessageDialog(
            this,
            "Keterangan maksimal 255 karakter!"
        );

        return;
    }

    // Mengambil ID dari baris yang dipilih
    int barisModel = tblKategori.convertRowIndexToModel(baris);

    int id = Integer.parseInt(
        modelTabel.getValueAt(barisModel, 0).toString()
    );

    KategoriBarang kategori = new KategoriBarang(
        id,
        nama,
        keterangan.isEmpty() ? null : keterangan
    );

    try {

        if (kategoriDAO.update(kategori)) {

            JOptionPane.showMessageDialog(
                this,
                "Kategori berhasil diubah!"
            );

            tampilData();
            resetForm();

        } else {

            JOptionPane.showMessageDialog(
                this,
                "Data kategori tidak ditemukan atau tidak berubah!"
            );
        }

    } catch (SQLException e) {

        JOptionPane.showMessageDialog(
            this,
            "Gagal mengubah kategori: " + e.getMessage(),
            "Kesalahan Database",
            JOptionPane.ERROR_MESSAGE
        );
    }
}
   private void hapusKategori() {
       if (!isAdmin) return;

    int baris = tblKategori.getSelectedRow();

    if (baris == -1) {

        JOptionPane.showMessageDialog(
            this,
            "Pilih kategori yang ingin dihapus!"
        );

        return;
    }

    int konfirmasi = JOptionPane.showConfirmDialog(
        this,
        "Yakin ingin menghapus kategori ini?",
        "Konfirmasi Hapus",
        JOptionPane.YES_NO_OPTION
    );

    if (konfirmasi != JOptionPane.YES_OPTION) {
        return;
    }

    int barisModel = tblKategori.convertRowIndexToModel(baris);

    int id = Integer.parseInt(
        modelTabel.getValueAt(barisModel, 0).toString()
    );

    try {

        if (kategoriDAO.delete(id)) {

            JOptionPane.showMessageDialog(
                this,
                "Kategori berhasil dihapus!"
            );

            tampilData();
            resetForm();

        } else {

            JOptionPane.showMessageDialog(
                this,
                "Kategori tidak ditemukan!"
            );
        }

    } catch (SQLException e) {

        JOptionPane.showMessageDialog(
            this,
            "Kategori tidak dapat dihapus.\n"
            + "Pastikan kategori tidak sedang digunakan oleh data barang.\n"
            + e.getMessage(),
            "Kesalahan Database",
            JOptionPane.ERROR_MESSAGE
        );
    }
} 
   private void resetForm() {
       if (!isAdmin) return;

    txtNamaKategori.setText("");
    txtKeterangan.setText("");

    tblKategori.clearSelection();

    txtNamaKategori.requestFocus();
}
   private void pilihBaris() {

    int baris = tblKategori.getSelectedRow();

    if (baris != -1) {

        int barisModel = tblKategori.convertRowIndexToModel(baris);

        txtNamaKategori.setText(
            modelTabel.getValueAt(barisModel, 1).toString()
        );

        Object ket = modelTabel.getValueAt(barisModel, 2);

        txtKeterangan.setText(
            ket == null ? "" : ket.toString()
        );
    }
}
    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        txtNamaKategori = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();
        btnSimpan = new javax.swing.JButton();
        btnUbah = new javax.swing.JButton();
        btnHapus = new javax.swing.JButton();
        btnReset = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        txtKeterangan = new javax.swing.JTextArea();
        jPanel2 = new javax.swing.JPanel();
        jScrollPane2 = new javax.swing.JScrollPane();
        tblKategori = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        jPanel1.setBorder(javax.swing.BorderFactory.createTitledBorder("Data Kategori Barang"));

        jLabel1.setText("Nama Kategori");

        jLabel2.setText("Keterangan");

        btnSimpan.setBackground(new java.awt.Color(192, 255, 192));
        btnSimpan.setForeground(new java.awt.Color(0, 153, 51));
        btnSimpan.setText("Simpan");
        btnSimpan.addActionListener(this::btnSimpanActionPerformed);

        btnUbah.setBackground(new java.awt.Color(193, 234, 255));
        btnUbah.setForeground(new java.awt.Color(0, 51, 153));
        btnUbah.setText("Ubah");
        btnUbah.addActionListener(this::btnUbahActionPerformed);

        btnHapus.setBackground(new java.awt.Color(255, 173, 173));
        btnHapus.setForeground(new java.awt.Color(153, 0, 0));
        btnHapus.setText("Hapus");
        btnHapus.addActionListener(this::btnHapusActionPerformed);

        btnReset.setBackground(new java.awt.Color(204, 204, 204));
        btnReset.setText("Reset");
        btnReset.addActionListener(this::btnResetActionPerformed);

        txtKeterangan.setColumns(20);
        txtKeterangan.setRows(5);
        jScrollPane1.setViewportView(txtKeterangan);

        jPanel2.setBorder(javax.swing.BorderFactory.createTitledBorder("Daftar Kategori Barang"));

        tblKategori.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        jScrollPane2.setViewportView(tblKategori);

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane2, javax.swing.GroupLayout.DEFAULT_SIZE, 366, Short.MAX_VALUE)
                .addContainerGap())
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane2, javax.swing.GroupLayout.DEFAULT_SIZE, 144, Short.MAX_VALUE)
                .addContainerGap())
        );

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                        .addComponent(txtNamaKategori)
                        .addComponent(jScrollPane1)
                        .addComponent(jLabel1)
                        .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 75, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGroup(jPanel1Layout.createSequentialGroup()
                            .addComponent(btnSimpan, javax.swing.GroupLayout.PREFERRED_SIZE, 88, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                            .addComponent(btnUbah, javax.swing.GroupLayout.PREFERRED_SIZE, 88, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                            .addComponent(btnHapus, javax.swing.GroupLayout.PREFERRED_SIZE, 88, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                            .addComponent(btnReset, javax.swing.GroupLayout.PREFERRED_SIZE, 85, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(27, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(44, 44, 44)
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(txtNamaKategori, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnSimpan, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnUbah, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnHapus, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnReset, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(27, 27, 27)
                .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnUbahActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnUbahActionPerformed
        // TODO add your handling code here:
        ubahKategori();
    }//GEN-LAST:event_btnUbahActionPerformed

    private void btnSimpanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSimpanActionPerformed
        // TODO add your handling code here:
        simpanKategori();
    }//GEN-LAST:event_btnSimpanActionPerformed

    private void btnHapusActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnHapusActionPerformed
        // TODO add your handling code here:
        hapusKategori();
    }//GEN-LAST:event_btnHapusActionPerformed

    private void btnResetActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnResetActionPerformed
        // TODO add your handling code here:
        resetForm();
    }//GEN-LAST:event_btnResetActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the dialog */
        java.awt.EventQueue.invokeLater(new Runnable() {
            @Override
            public void run() {
                DialogKategoriBarang dialog = new DialogKategoriBarang(new javax.swing.JFrame(), true, true);
                dialog.addWindowListener(new java.awt.event.WindowAdapter() {
                    @Override
                    public void windowClosing(java.awt.event.WindowEvent e) {
                        System.exit(0);
                    }
                });
                dialog.setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnHapus;
    private javax.swing.JButton btnReset;
    private javax.swing.JButton btnSimpan;
    private javax.swing.JButton btnUbah;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTable tblKategori;
    private javax.swing.JTextArea txtKeterangan;
    private javax.swing.JTextField txtNamaKategori;
    // End of variables declaration//GEN-END:variables
}
