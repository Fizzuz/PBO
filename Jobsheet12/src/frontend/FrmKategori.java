package frontend;

import backend.*;
import java.util.ArrayList;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class FrmKategori extends javax.swing.JFrame {

    // --- Deklarasi Komponen (Langkah 2) ---
    private javax.swing.JTextField txtIdKategori;
    private javax.swing.JTextField txtNama;
    private javax.swing.JTextField txtKeterangan;
    private javax.swing.JTextField txtCari;
    private javax.swing.JButton btnSimpan;
    private javax.swing.JButton btnTambahBaru;
    private javax.swing.JButton btnHapus;
    private javax.swing.JButton btnCari;
    private javax.swing.JTable tblKategori;
    private javax.swing.JScrollPane jScrollPane1;

    // --- Constructor (Langkah 3) ---
    public FrmKategori() {
        initComponents();
        setLocationRelativeTo(null);
        tampilkanData();
        kosongkanForm();
    }

    // --- Langkah 2: Pengganti NetBeans Matisse ---
    private void initComponents() {
        txtIdKategori = new javax.swing.JTextField();
        txtIdKategori.setEnabled(false); // sesuai jobsheet: tidak bisa diketik
        txtNama = new javax.swing.JTextField();
        txtKeterangan = new javax.swing.JTextField();
        txtCari = new javax.swing.JTextField();
        txtCari.setColumns(15);

        btnSimpan = new javax.swing.JButton("Simpan");
        btnTambahBaru = new javax.swing.JButton("Tambah Baru");
        btnHapus = new javax.swing.JButton("Hapus");
        btnCari = new javax.swing.JButton("Cari");

        tblKategori = new javax.swing.JTable();
        jScrollPane1 = new javax.swing.JScrollPane(tblKategori);

        // Pasang Event Listener (pengganti generate otomatis Matisse)
        btnSimpan.addActionListener(this::btnSimpanActionPerformed);
        btnTambahBaru.addActionListener(this::btnTambahBaruActionPerformed);
        btnHapus.addActionListener(this::btnHapusActionPerformed);
        btnCari.addActionListener(this::btnCariActionPerformed);
        tblKategori.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblKategoriMouseClicked(evt);
            }
        });

        // Tata letak form
        javax.swing.JPanel formPanel = new javax.swing.JPanel(new java.awt.GridLayout(3, 2, 6, 6));
        formPanel.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 10, 5, 10));
        formPanel.add(new javax.swing.JLabel("ID Kategori"));
        formPanel.add(txtIdKategori);
        formPanel.add(new javax.swing.JLabel("Nama Kategori"));
        formPanel.add(txtNama);
        formPanel.add(new javax.swing.JLabel("Keterangan"));
        formPanel.add(txtKeterangan);

        javax.swing.JPanel buttonPanel = new javax.swing.JPanel(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT));
        buttonPanel.add(btnSimpan);
        buttonPanel.add(btnTambahBaru);
        buttonPanel.add(btnHapus);
        buttonPanel.add(txtCari);
        buttonPanel.add(btnCari);

        javax.swing.JPanel northPanel = new javax.swing.JPanel(new java.awt.BorderLayout());
        northPanel.add(formPanel, java.awt.BorderLayout.CENTER);
        northPanel.add(buttonPanel, java.awt.BorderLayout.SOUTH);

        setTitle("Data Kategori");
        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setLayout(new java.awt.BorderLayout(8, 8));
        add(northPanel, java.awt.BorderLayout.NORTH);
        add(jScrollPane1, java.awt.BorderLayout.CENTER);

        pack();
        setSize(700, 420);
    }

    // --- Langkah 3: Menampilkan Data & Mengosongkan Form ---
    public void kosongkanForm() {
        txtIdKategori.setText("0");
        txtNama.setText("");
        txtKeterangan.setText("");
        txtNama.requestFocus();
    }

    private void tampilkan(ArrayList<Kategori> list) {
        String[] kolom = {"ID", "Nama", "Keterangan"};
        DefaultTableModel model = new DefaultTableModel(kolom, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        for (Kategori kat : list) {
            model.addRow(new Object[]{
                kat.getIdkategori(), kat.getNama(), kat.getKeterangan()
            });
        }
        tblKategori.setModel(model);
    }

    public void tampilkanData() {
        tampilkan(new Kategori().getAll());
    }

    // --- Langkah 4: Event Simpan & Tambah Baru ---
    private void btnSimpanActionPerformed(java.awt.event.ActionEvent evt) {
        String nama = txtNama.getText().trim();
        if (nama.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Nama kategori wajib diisi.");
            txtNama.requestFocus();
            return;
        }

        Kategori kat = new Kategori();
        kat.setIdkategori(Integer.parseInt(txtIdKategori.getText()));
        kat.setNama(nama);
        kat.setKeterangan(txtKeterangan.getText());
        kat.save();

        txtIdKategori.setText(String.valueOf(kat.getIdkategori()));
        tampilkanData();
    }

    private void btnTambahBaruActionPerformed(java.awt.event.ActionEvent evt) {
        kosongkanForm();
        tblKategori.clearSelection();
    }

    // --- Langkah 5: Event Klik Tabel, Hapus, & Cari ---
    private void tblKategoriMouseClicked(java.awt.event.MouseEvent evt) {
        int row = tblKategori.getSelectedRow();
        if (row < 0) {
            return;
        }
        txtIdKategori.setText(tblKategori.getValueAt(row, 0).toString());
        txtNama.setText(tblKategori.getValueAt(row, 1).toString());
        txtKeterangan.setText(tblKategori.getValueAt(row, 2).toString());
    }

    private void btnHapusActionPerformed(java.awt.event.ActionEvent evt) {
        int row = tblKategori.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Pilih data pada tabel terlebih dahulu.");
            return;
        }
        int jawab = JOptionPane.showConfirmDialog(this, "Hapus data ini?",
                "Konfirmasi", JOptionPane.YES_NO_OPTION);
        if (jawab != JOptionPane.YES_OPTION) {
            return;
        }

        int id = (int) tblKategori.getValueAt(row, 0);
        new Kategori().getById(id).delete();
        kosongkanForm();
        tampilkanData();
    }

    private void btnCariActionPerformed(java.awt.event.ActionEvent evt) {
        tampilkan(new Kategori().search(txtCari.getText()));
    }

    // --- Entry Point untuk Run di VS Code ---
    public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(() -> new FrmKategori().setVisible(true));
    }
}
