package frontend;

import backend.*;
import java.util.ArrayList;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class FrmBuku extends javax.swing.JFrame {

    private javax.swing.JTextField txtIdBuku;
    private javax.swing.JComboBox<String> cmbKategori;
    private javax.swing.JTextField txtJudul;
    private javax.swing.JTextField txtPenerbit;
    private javax.swing.JTextField txtPenulis;
    private javax.swing.JTextField txtCari;
    private javax.swing.JButton btnSimpan;
    private javax.swing.JButton btnTambahBaru;
    private javax.swing.JButton btnHapus;
    private javax.swing.JButton btnCari;
    private javax.swing.JTable tblBuku;
    private javax.swing.JScrollPane jScrollPane1;

    public FrmBuku() {
        initComponents();
        setLocationRelativeTo(null);
        tampilkanCmbKategori();
        tampilkanData();
        kosongkanForm();
    }

    private void initComponents() {
        txtIdBuku = new javax.swing.JTextField();
        txtIdBuku.setEnabled(false);
        cmbKategori = new javax.swing.JComboBox<>();
        txtJudul = new javax.swing.JTextField();
        txtPenerbit = new javax.swing.JTextField();
        txtPenulis = new javax.swing.JTextField();
        txtCari = new javax.swing.JTextField();
        txtCari.setColumns(15);

        btnSimpan = new javax.swing.JButton("Simpan");
        btnTambahBaru = new javax.swing.JButton("Tambah Baru");
        btnHapus = new javax.swing.JButton("Hapus");
        btnCari = new javax.swing.JButton("Cari");

        tblBuku = new javax.swing.JTable();
        jScrollPane1 = new javax.swing.JScrollPane(tblBuku);

        btnSimpan.addActionListener(this::btnSimpanActionPerformed);
        btnTambahBaru.addActionListener(this::btnTambahBaruActionPerformed);
        btnHapus.addActionListener(this::btnHapusActionPerformed);
        btnCari.addActionListener(this::btnCariActionPerformed);
        tblBuku.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblBukuMouseClicked(evt);
            }
        });

        javax.swing.JPanel formPanel = new javax.swing.JPanel(new java.awt.GridLayout(5, 2, 6, 6));
        formPanel.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 10, 5, 10));
        formPanel.add(new javax.swing.JLabel("ID Buku"));
        formPanel.add(txtIdBuku);
        formPanel.add(new javax.swing.JLabel("Kategori"));
        formPanel.add(cmbKategori);
        formPanel.add(new javax.swing.JLabel("Judul"));
        formPanel.add(txtJudul);
        formPanel.add(new javax.swing.JLabel("Penerbit"));
        formPanel.add(txtPenerbit);
        formPanel.add(new javax.swing.JLabel("Penulis"));
        formPanel.add(txtPenulis);

        javax.swing.JPanel buttonPanel = new javax.swing.JPanel(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT));
        buttonPanel.add(btnSimpan);
        buttonPanel.add(btnTambahBaru);
        buttonPanel.add(btnHapus);
        buttonPanel.add(txtCari);
        buttonPanel.add(btnCari);

        javax.swing.JPanel northPanel = new javax.swing.JPanel(new java.awt.BorderLayout());
        northPanel.add(formPanel, java.awt.BorderLayout.CENTER);
        northPanel.add(buttonPanel, java.awt.BorderLayout.SOUTH);

        setTitle("Data Buku");
        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setLayout(new java.awt.BorderLayout(8, 8));
        add(northPanel, java.awt.BorderLayout.NORTH);
        add(jScrollPane1, java.awt.BorderLayout.CENTER);

        pack();
        setSize(760, 460);
    }

    @SuppressWarnings("unchecked")
    public void tampilkanCmbKategori() {
        cmbKategori.setModel(new DefaultComboBoxModel(new Kategori().getAll().toArray()));
    }

    public void kosongkanForm() {
        txtIdBuku.setText("0");
        if (cmbKategori.getItemCount() > 0) {
            cmbKategori.setSelectedIndex(0);
        }
        txtJudul.setText("");
        txtPenerbit.setText("");
        txtPenulis.setText("");
        txtJudul.requestFocus();
    }

    private void tampilkan(ArrayList<Buku> list) {
        String[] kolom = {"ID", "Kategori", "Judul", "Penulis", "Penerbit"};
        DefaultTableModel model = new DefaultTableModel(kolom, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        for (Buku buku : list) {
            model.addRow(new Object[]{
                buku.getIdbuku(),
                buku.getKategori().getNama(),
                buku.getJudul(),
                buku.getPenulis(),
                buku.getPenerbit()
            });
        }
        tblBuku.setModel(model);
    }

    public void tampilkanData() {
        tampilkan(new Buku().getAll());
    }

    private void btnSimpanActionPerformed(java.awt.event.ActionEvent evt) {
        String judul = txtJudul.getText().trim();
        if (judul.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Judul buku wajib diisi.");
            txtJudul.requestFocus();
            return;
        }

        Buku buku = new Buku();
        buku.setIdbuku(Integer.parseInt(txtIdBuku.getText()));
        buku.setKategori((Kategori) cmbKategori.getSelectedItem());
        buku.setJudul(judul);
        buku.setPenerbit(txtPenerbit.getText().trim());
        buku.setPenulis(txtPenulis.getText().trim());
        buku.save();

        txtIdBuku.setText(String.valueOf(buku.getIdbuku()));
        tampilkanData();
    }

    private void btnTambahBaruActionPerformed(java.awt.event.ActionEvent evt) {
        kosongkanForm();
        tblBuku.clearSelection();
    }

    private void tblBukuMouseClicked(java.awt.event.MouseEvent evt) {
        int row = tblBuku.getSelectedRow();
        if (row < 0) {
            return;
        }

        int id = (int) tblBuku.getValueAt(row, 0);
        Buku buku = new Buku().getById(id);
        if (buku != null) {
            txtIdBuku.setText(String.valueOf(buku.getIdbuku()));
            cmbKategori.setSelectedItem(buku.getKategori());
            txtJudul.setText(buku.getJudul());
            txtPenerbit.setText(buku.getPenerbit());
            txtPenulis.setText(buku.getPenulis());
        }
    }

    private void btnHapusActionPerformed(java.awt.event.ActionEvent evt) {
        int row = tblBuku.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Pilih data pada tabel terlebih dahulu.");
            return;
        }
        int jawab = JOptionPane.showConfirmDialog(this, "Hapus data ini?",
                "Konfirmasi", JOptionPane.YES_NO_OPTION);
        if (jawab != JOptionPane.YES_OPTION) {
            return;
        }

        int id = (int) tblBuku.getValueAt(row, 0);
        new Buku().getById(id).delete();
        kosongkanForm();
        tampilkanData();
    }

    private void btnCariActionPerformed(java.awt.event.ActionEvent evt) {
        tampilkan(new Buku().search(txtCari.getText()));
    }

    public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(() -> new FrmBuku().setVisible(true));
    }
}

