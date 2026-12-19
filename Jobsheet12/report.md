 GUI dan Event Handling dengan Java Swing (NetBeans Matisse)
<h4>Nama: Muhammad Hafiz</h4>
<h4>NIM: 254107020056</h4>
<h4>Kelas: TI - 2G</h4>

## Langkah 1: TestBackend
Output:
> ![Langkah 1 - TestBackend](Image/TestBackend.jpg "Jobsheet 12")

### Hasil Pengamatan
- `TestBackend` berhasil memanggil backend tanpa GUI dan menampilkan data awal:
  - `1 Novel`
  - `2 Referensi`
  - `3 Komik`
  - `Timun Mas - Novel`
- Hal ini membuktikan pemisahan lapisan `backend` (pengelolaan data) dan `frontend` (tampilan/pengguna).

## Langkah 2–5: FrmKategori (CRUD & Dialog)
Output:
> ![Langkah 5 - FrmKategori](Image/FrmKategori.jpg "Jobsheet 12")

### Hasil Pengamatan
- Saat form dibuka, `tblKategori` langsung terisi 3 data awal (`Novel`, `Referensi`, `Komik`), `txtIdKategori` bernilai `0` dan tidak dapat diketik.
- Tombol **Simpan** menambah data baru saat ID bernilai `0` dan mengubah data saat ID sudah terisi dari klik baris tabel.
- Validasi input berjalan: jika **Nama Kategori** kosong, muncul dialog `JOptionPane` (`"Nama kategori wajib diisi."`).
- Klik baris tabel mengisi form secara otomatis (`mouseClicked`).
- Tombol **Hapus** memeriksa apakah ada baris dipilih, menampilkan konfirmasi `YES_NO_OPTION`, lalu menghapus data melalui backend jika dipilih **Yes**.
- Tombol **Cari** menampilkan hasil pencarian dari `new Kategori().search(...)` menggunakan method `tampilkan(...)` yang sama.

## Tugas Mandiri: FrmBuku
Output:
> ![Tugas Mandiri - FrmBuku](Image/FrmBuku.jpg "Jobsheet 12")

### Ringkasan Implementasi
- Menambahkan override method `toString()` pada `backend/Kategori.java` agar `JComboBox` menampilkan nama kategori, bukan referensi objek.
- Membangun `FrmBuku` dengan kolom tabel `ID`, `Kategori`, `Judul`, `Penulis`, dan `Penerbit` (tidak dapat diedit langsung di tabel).
- Menggunakan `JComboBox` (`cmbKategori`) yang diisi objek `Kategori` dari `new Kategori().getAll()`.
- Mengimplementasikan fitur **Simpan** (tambah/ubah dengan validasi Judul wajib diisi), **Tambah Baru**, **Hapus** dengan konfirmasi, **Cari**, dan **klik baris tabel** untuk mengisi form beserta sinkronisasi item `cmbKategori`.

### Pertanyaan
1. Jelaskan perbedaan event source, listener, dan handler dengan contoh dari tombol Simpan. Mengapa blok `initComponents()` tidak boleh diedit?
2. Mengapa setelah `save()` kode memanggil `tampilkanData()` dan tidak menambah baris ke tabel secara langsung?
3. Pertemuan berikutnya data diganti dari memori ke database. Bagian mana dari form yang perlu diubah, dan mengapa?

### Jawaban
1. Pada tombol Simpan, `btnSimpan` adalah **event source** yang menghasilkan `ActionEvent` saat diklik; **listener** (`ActionListener` yang dipasang di `initComponents()`) bertugas mendengarkan event tersebut; dan **handler** (`btnSimpanActionPerformed()`) adalah method yang dijalankan untuk memvalidasi input serta menyimpan data. Blok `initComponents()` tidak boleh diedit karena dikelola dan dikunci oleh NetBeans Matisse agar tetap sinkron dengan desain visual pada file `.form`.
2. Karena **backend** adalah satu-satunya sumber kebenaran data (*single source of truth*), termasuk penetapan ID otomatis saat data baru disimpan. Memanggil `tampilkanData()` memastikan isi `JTable` selalu sinkron dengan kondisi terbaru data di backend.
3. Tidak ada bagian logika tampilan pada form yang perlu diubah selama kontrak method di backend (`getAll()`, `getById()`, `search()`, `save()`, `delete()`) tetap sama. Perubahan cukup dilakukan pada implementasi di dalam package `backend` (serta penanganan koneksi/error database bila diperlukan).