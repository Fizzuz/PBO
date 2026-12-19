# SOLID Principle dan Collections
<h4>Nama: Muhammad Hafiz</h4>
<h4>NIM: 254107020056</h4>
<h4>Kelas: TI - 2G</h4>

## Langkah 3: Bank Berbasis Array (Baseline)
Output:
> ![Langkah 3](Image/Langkah3.jpg "Jobsheet 11")

### Catatan Error / Kendala
- Memanggil `new Account(...)` memicu compile error karena `Account` bersifat `abstract`.
- Memanggil `withdraw()` tanpa `try-catch` atau `throws` memicu compile error `unreported exception InsufficientBalanceException`.

## Langkah 4: Bank Beralih ke Map (`LinkedHashMap`)
Output:
> ![Langkah 4](Image/Langkah4.jpg "Jobsheet 11")

### Ringkasan Perubahan
Penyimpanan `Account[]` dan penghitung `count` diganti `Map<String, Account>` (`LinkedHashMap`), sehingga urutan penambahan tetap terjaga dan pencarian via nomor rekening langsung memakai `get()`.

## Langkah 5 & 6: SRP (`Transaction`) dan DIP (`AccountRepository`)
Output:
> ![Langkah 6](Image/Langkah6.jpg "Jobsheet 11")

### Ringkasan Perubahan
- `TransactionType` dan `Transaction` memisahkan representasi riwayat transaksi dari logika rekening.
- `Bank` bergantung pada interface `AccountRepository` dengan implementasi `InMemoryAccountRepository`.

## Tugas Mandiri: `BusinessAccount` & Pembuktian SOLID
Output:
> ![Tugas Mandiri](Image/TugasMandiri.jpg "Jobsheet 11")

### Pertanyaan
1. Sebutkan prinsip SOLID mana yang dibuktikan oleh fakta bahwa `Account.java` dan `Bank.java` tidak berubah sama sekali setelah `BusinessAccount` ditambahkan, dan jelaskan mengapa.
2. `processMonthEnd()` memakai `instanceof InterestBearing`, bukan `instanceof SavingsAccount`. Jelaskan mengapa `BusinessAccount` otomatis diperlakukan benar (tidak dikenai bunga) tanpa `Bank.java` perlu tahu apa pun tentang keberadaannya.
3. Suatu saat nanti, `InMemoryAccountRepository` akan diganti kelas lain yang menyimpan data ke database. Jelaskan mengapa `Bank.java` tidak perlu diubah satu baris pun untuk pergantian itu, dan prinsip SOLID mana yang membuat ini mungkin.

### Jawaban
1. Prinsip **Open/Closed Principle (OCP)** dan **Liskov Substitution Principle (LSP)**. `Account` dan `Bank` terbuka untuk perluasan lewat subclass baru (`BusinessAccount`) namun tertutup untuk modifikasi, sementara `BusinessAccount` dapat menggantikan `Account` secara polimorfik tanpa mengubah perilaku sistem.
2. Ini membuktikan **Interface Segregation Principle (ISP)** dan polimorfisme berbasis kontrak. Karena `BusinessAccount` tidak meng-implements `InterestBearing`, pengecekan `acc instanceof InterestBearing` bernilai `false` sehingga bunga tidak diterapkan.
3. Prinsip **Dependency Inversion Principle (DIP)**. `Bank` hanya bergantung pada abstraksi `AccountRepository`, sehingga implementasi penyimpanan cukup membuat kelas baru yang meng-implements `AccountRepository` dan menyuntikkannya lewat constructor `Bank`.