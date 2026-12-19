# Polimorfisme
<h4>Nama: Muhammad Hafiz</h4>
<h4>NIM: 254107020056</h4>
<h4>Kelas: TI - 2G</h4>

## Percobaan 1
Output:
> ![Percobaan 1 - GambaranDasar](Image/Percobaan1_GambaranDasar.jpg "Jobsheet 9")
> ![Percobaan 1 - MainPercobaan1](Image/Percobaan1_Main.jpg "Jobsheet 9")

### Tabel Pengamatan Eksperimen
| Perubahan | Pesan Error |
| :--- | :--- |
| Aktifkan baris `Vegetarian v2 = l;` | `incompatible types: Lion cannot be converted to Vegetarian` |
| Tambahkan `p = iEmp;` | `incompatible types: InternshipEmployee cannot be converted to Payable` |
| Tambahkan `e = eBill;` | `incompatible types: ElectricityBill cannot be converted to Employee` |

### Pertanyaan
1. Class apa saja yang merupakan turunan dari class `Employee`?
2. Class apa saja yang meng-implements interface `Payable`?
3. Pada `MainPercobaan1`, mengapa `e` dapat diisi dengan objek `pEmp` (`PermanentEmployee`) dan `iEmp` (`InternshipEmployee`)?
4. Pada `MainPercobaan1`, mengapa `p` dapat diisi dengan objek `pEmp` (`PermanentEmployee`) dan `eBill` (`ElectricityBill`)?
5. Apa penyebab error pada `p = iEmp;` dan `e = eBill;`? Bandingkan dengan error pada `Vegetarian v2 = l;`.
6. Pada `GambaranDasar`, variabel `a` bertipe `Animal`, tetapi `getClass()` menampilkan `Deer`. Apa beda tipe referensi dan tipe objek?
7. Ambil kesimpulan tentang konsep dan bentuk dasar polimorfisme.

### Jawaban
1. Class `PermanentEmployee` dan `InternshipEmployee`.
2. Class `PermanentEmployee` dan `ElectricityBill`.
3. Karena variabel `e` bertipe `Employee` (superclass), sedangkan `PermanentEmployee` dan `InternshipEmployee` merupakan subclass (turunan) dari `Employee`, sehingga keduanya memiliki relasi *is-a* terhadap `Employee`.
4. Karena variabel `p` bertipe interface `Payable`, sedangkan `PermanentEmployee` dan `ElectricityBill` sama-sama meng-implements interface `Payable`.
5. Penyebab error pada `p = iEmp;` adalah `InternshipEmployee` tidak meng-implements interface `Payable`. Pada `e = eBill;`, error terjadi karena `ElectricityBill` bukan turunan dari class `Employee`. Hal ini persis sama dengan error pada `Vegetarian v2 = l;` di mana class `Lion` tidak meng-implements interface `Vegetarian` sehingga tidak dapat dikonversi.
6. **Tipe referensi** (`Animal`) adalah tipe data variabel yang dikenali oleh *compiler* untuk menentukan method atau atribut apa saja yang boleh diakses. Sedangkan **tipe objek** (`Deer`) adalah bentuk asli objek yang dibuat di memori (`new Deer()`) dan dikenali oleh JVM saat program dijalankan (*runtime*).
7. Polimorfisme memungkinkan satu referensi bertipe *superclass* atau *interface* untuk menunjuk berbagai objek dari *subclass* atau *class* implementornya. Syaratnya, objek tersebut harus memiliki hubungan *is-a* (mewarisi atau meng-implements) dengan tipe referensinya.

---

## Percobaan 2
Output:
> ![Percobaan 2](Image/Percobaan2.jpg "Jobsheet 9")

### Tabel Pengamatan Eksperimen
| Perubahan | Pesan Error |
| :--- | :--- |
| Panggil `e.getSalary()` pada `e` bertipe `Employee` | `cannot find symbol: method getSalary() location: variable e of type Employee` |

### Pertanyaan
1. Pada langkah 1, mengapa `e.getEmployeeInfo()` dan `pEmp.getEmployeeInfo()` menghasilkan hasil yang sama?
2. Mengapa pemanggilan `e.getEmployeeInfo()` disebut pemanggilan method virtual, sedangkan `pEmp.getEmployeeInfo()` tidak?
3. Jelaskan maksud *virtual method invocation*. Mengapa disebut virtual?
4. Pada langkah 3, mengapa pernyataan `e.getEmployeeInfo()` yang sama menghasilkan keluaran berbeda?
5. Pada langkah 4, mengapa `e.getSalary()` ditolak compiler padahal objek yang ditunjuk `e` adalah `PermanentEmployee`?

### Jawaban
1. Karena pada langkah 1, variabel `e` dan `pEmp` sama-sama menunjuk ke objek `PermanentEmployee` yang sama (`Dedik`), sehingga versi method `getEmployeeInfo()` yang dijalankan saat *runtime* adalah milik `PermanentEmployee`.
2. Karena `e` adalah referensi polimorfik (bertipe `Employee` yang menunjuk objek `PermanentEmployee`), sehingga penentuan method dilakukan saat *runtime*. Sedangkan `pEmp` memiliki tipe referensi yang sama persis dengan tipe objeknya (`PermanentEmployee`).
3. *Virtual method invocation* (atau *dynamic method dispatch*) adalah pemanggilan method hasil *overriding* melalui referensi polimorfik. Disebut virtual karena method yang dikenali *compiler* (berdasarkan tipe referensi) berbeda dengan method yang sebenarnya dijalankan oleh JVM saat program berjalan (berdasarkan tipe objek aslinya).
4. Karena objek yang ditunjuk oleh `e` telah diubah dari `PermanentEmployee` (`Dedik`) menjadi `InternshipEmployee` (`Sunarto`). Saat `e.getEmployeeInfo()` dijalankan, JVM secara dinamis memilih versi method milik `InternshipEmployee`.
5. Karena *compiler* hanya memeriksa keberadaan method berdasarkan **tipe referensi**, bukan tipe objek. Class `Employee` tidak memiliki method `getSalary()`, sehingga *compiler* menolaknya.

---

## Percobaan 3
Output:
> ![Percobaan 3](Image/Percobaan3.jpg "Jobsheet 9")

### Tabel Pengamatan Eksperimen
| Perubahan | Pesan Error |
| :--- | :--- |
| Aktifkan baris `Employee[] e2 = {pEmp, iEmp, eBill};` | `incompatible types: ElectricityBill cannot be converted to Employee` |

### Pertanyaan
1. Mengapa array `e` dapat berisi objek `pEmp` (`PermanentEmployee`) dan `iEmp` (`InternshipEmployee`) yang bertipe berbeda?
2. Mengapa array `p` dapat berisi objek `pEmp` (`PermanentEmployee`) dan `eBill` (`ElectricityBill`) yang bertipe berbeda?
3. Mengapa terjadi error pada `Employee[] e2 = {pEmp, iEmp, eBill};`?
4. Pada perulangan `for (Employee emp : e)`, mengapa setiap elemen menghasilkan teks yang berbeda padahal pemanggilannya sama? Hubungkan dengan Percobaan 2.

### Jawaban
1. Karena array `e` bertipe `Employee`, dan baik `PermanentEmployee` maupun `InternshipEmployee` adalah turunan (*subclass*) dari `Employee` (*heterogeneous collection*).
2. Karena array `p` bertipe interface `Payable`, dan baik `PermanentEmployee` maupun `ElectricityBill` sama-sama meng-implements interface `Payable`.
3. Karena `ElectricityBill` bukan turunan dari class `Employee`, sehingga objek `eBill` tidak dapat dimasukkan ke dalam array bertipe `Employee[]`.
4. Hal ini terjadi karena mekanisme *virtual method invocation* (seperti pada Percobaan 2). Saat `emp.getEmployeeInfo()` dipanggil dalam perulangan, JVM akan mengeksekusi versi method `getEmployeeInfo()` sesuai dengan tipe objek asli dari masing-masing elemen array.

---

## Percobaan 4
Output:
> ![Percobaan 4](Image/Percobaan4.jpg "Jobsheet 9")
> ![Eksperimen 4](Image/Eksperimen4.jpg "Jobsheet 9")

### Tabel Pengamatan Eksperimen
| Perubahan | Hasil |
| :--- | :--- |
| Tambahkan `ow.pay(iEmp);` di akhir `main` pada `MainPercobaan4` | Compile Error: `incompatible types: InternshipEmployee cannot be converted to Payable` |
| Buat class `Eksperimen4` dan jalankan | Runtime Error: `ClassCastException: class InternshipEmployee cannot be cast to class ... PermanentEmployee` (teks `"Sesudah casting"` tidak pernah tercetak) |

### Pertanyaan
1. Pada `MainPercobaan4`, mengapa `ow.pay(eBill)` dan `ow.pay(pEmp)` dapat dilakukan, padahal parameter `pay()` bertipe `Payable`?
2. Apa tujuan membuat parameter bertipe `Payable` pada method `pay()` di class `Owner`?
3. Mengapa `ow.pay(iEmp)` menyebabkan error?
4. Pada `Owner`, untuk apa sintaks `p instanceof ElectricityBill` diperlukan?
5. Pada `Owner`, untuk apa casting `(ElectricityBill) p` diperlukan? Mengapa objek `p` bertipe `Payable` harus di-cast ke `eb` bertipe `ElectricityBill`?
6. Pada `Eksperimen4`, mengapa kode lolos kompilasi tetapi gagal saat dijalankan? Bagaimana `instanceof` mencegah kegagalan tersebut?

### Jawaban
1. Karena baik `ElectricityBill` maupun `PermanentEmployee` meng-implements interface `Payable`, sehingga keduanya secara otomatis mengalami *upcasting* menjadi `Payable` saat dikirim sebagai argumen.
2. Untuk menerapkan *polymorphic argument* agar satu method `pay()` dapat menerima berbagai jenis objek yang perlu dibayar (baik tagihan listrik maupun pegawai tetap) tanpa harus membuat banyak method terpisah.
3. Karena `InternshipEmployee` tidak meng-implements interface `Payable`, sehingga tidak memenuhi syarat tipe parameter method `pay(Payable p)`.
4. Untuk memeriksa apakah objek asli yang ditunjuk oleh referensi `p` benar-benar merupakan instance dari `ElectricityBill` sebelum dilakukan *downcasting*, agar program aman dari `ClassCastException`.
5. Karena tipe referensi `Payable` hanya mengenal method `getPaymentAmount()`. Untuk dapat memanggil method spesifik milik `ElectricityBill` seperti `getBillInfo()`, referensi `p` harus di-*downcast* terlebih dahulu ke tipe `ElectricityBill`.
6. Kode lolos kompilasi karena secara hierarki `PermanentEmployee` adalah turunan dari `Employee`, sehingga *compiler* menganggap *casting* `(PermanentEmployee) e` masuk akal. Namun saat *runtime*, JVM menemukan bahwa objek asli `e` adalah `InternshipEmployee`, sehingga melempar `ClassCastException`. Dengan mengecek `if (e instanceof PermanentEmployee)` terlebih dahulu, *casting* hanya akan dijalankan jika objek aslinya memang cocok.

---

## Tugas 1
Output:
> ![Tugas 1](Image/Tugas1.jpg "Jobsheet 9")

### Pertanyaan Analisis
- **(a)** Mengapa `Plant.doDestroy()` dapat menerima `WalkingZombie`, `JumpingZombie`, dan `Barrier` padahal ketiganya tidak berada dalam satu hierarki class?
- **(b)** Pada `d.destroyed()` di dalam `Plant`, apa tipe referensi dan tipe objek, dan versi `destroyed()` mana yang dijalankan untuk tiap pemanggilan di `MainTugas1`?
- **(c)** Apa yang terjadi bila Anda menulis `new Zombie(100, 1)`? Tuliskan pesan errornya.

### Jawaban
- **(a)** Karena parameter `doDestroy()` bertipe interface `Destroyable`, dan ketiganya sama-sama meng-implements interface `Destroyable` (`WalkingZombie` dan `JumpingZombie` mewarisi kewajiban tersebut dari `Zombie`).
- **(b)** Tipe referensinya adalah `Destroyable`, sedangkan tipe objeknya bergantung pada objek yang dikirim (`WalkingZombie`, `JumpingZombie`, atau `Barrier`). Versi `destroyed()` yang dijalankan secara dinamis adalah milik `WalkingZombie` (saat `p.doDestroy(wz)`), `JumpingZombie` (saat `p.doDestroy(jz)`), dan `Barrier` (saat `p.doDestroy(b)`).
- **(c)** Akan terjadi error kompilasi dengan pesan: `Zombie is abstract; cannot be instantiated`, karena `Zombie` adalah abstract class yang tidak dapat dibuat objeknya secara langsung.

---

## Tugas 2
Output:
> ![Tugas 2](Image/Tugas2.jpg "Jobsheet 9")

### Pertanyaan Analisis
- **(a)** Mengapa array harus bertipe `Destroyable`, bukan `Zombie`?
- **(b)** Mengapa casting ke `Zombie` diperlukan sebelum memanggil `heal()`?
- **(c)** Apa yang terjadi bila pemeriksaan `instanceof` dihilangkan dan elemen `Barrier` di-cast ke `Zombie`?

### Jawaban
- **(a)** Karena array tersebut juga menampung objek `Barrier`, di mana `Barrier` bukan turunan dari `Zombie`, melainkan sama-sama meng-implements `Destroyable`.
- **(b)** Karena tipe referensi elemen array adalah `Destroyable`, yang hanya memiliki method `destroyed()`. Method `heal()` hanya ada di class `Zombie`, sehingga perlu di-*cast* ke `Zombie` terlebih dahulu.
- **(c)** Program akan tetap lolos kompilasi, tetapi mengalami *runtime error* (`ClassCastException`) karena objek `Barrier` tidak dapat diubah menjadi `Zombie`.

---

## Tugas 3: Prediksi Hasil Kompilasi
| Pernyataan | Prediksi | Alasan |
| :--- | :--- | :--- |
| `Zombie z = new WalkingZombie(100, 1);` | **OK** | Upcasting otomatis, karena `WalkingZombie` adalah subclass dari `Zombie`. |
| `Destroyable d = z;` | **OK** | Upcasting otomatis, karena `Zombie` meng-implements interface `Destroyable`. |
| `Zombie z2 = d;` | **Error kompilasi** | `incompatible types`: `Destroyable` tidak bisa langsung disimpan ke variabel `Zombie` tanpa *explicit downcasting*. |
| `Zombie z3 = (Zombie) d;` | **OK** | Explicit downcasting berhasil saat *runtime* karena objek asli `d` adalah `WalkingZombie` (turunan `Zombie`). |
| `Zombie z4 = new Zombie(100, 1);` | **Error kompilasi** | `Zombie` adalah *abstract class*, sehingga tidak dapat diinstansiasi secara langsung dengan `new`. |
| `Destroyable d2 = new Plant();` | **Error kompilasi** | `incompatible types`: Class `Plant` tidak meng-implements interface `Destroyable`. |
| `Zombie z5 = new JumpingZombie(100, 2);` | **OK** | Upcasting otomatis, karena `JumpingZombie` adalah subclass dari `Zombie`. |
| `WalkingZombie w = (WalkingZombie) z5;` | **Error saat dijalankan** | Lolos kompilasi karena keduanya turunan `Zombie`, tetapi gagal saat *runtime* (`ClassCastException`) karena objek asli `z5` adalah `JumpingZombie`. |
