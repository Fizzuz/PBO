# Polimorfisme
<h4>Nama: Muhammad Hafiz<h4>
<h4>NIM: 254107020056 <h4>
<h4>Kelas: TI - 2G <h4>

## Percobaan 1
Output: 
> ![Langkah 1](Image/Percobaan1.jpg "Jobsheet 8")

### Pertanyaan
1. Class apa saja yang merupakan turunan dari class Employee?
2. Class apa saja yang meng-implements interface Payable?
3. Pada MainPercobaan1, mengapa e dapat diisi dengan objek pEmp (PermanentEmployee) dan iEmp (InternshipEmployee)?
4. Pada MainPercobaan1, mengapa p dapat diisi dengan objek pEmp (PermanentEmployee) dan
eBill (ElectricityBill)?
5. Apa penyebab error pada p = iEmp; dan e = eBill;? Bandingkan dengan error pada
Vegetarian v2 = l;.
6. Pada GambaranDasar, variabel a bertipe Animal, tetapi getClass() menampilkan Deer. Apa
beda tipe referensi dan tipe objek?
7. Ambil kesimpulan tentang konsep dan bentuk dasar polimorfisme.

### Jawaban
1. PermanentEmployee dan InternshipEmployee.
2. PermanentEmployee dan ElectricityBill.
3. Karena keduanya merupakan subclass dari Employee, sehingga memenuhi relasi is-a.
4. Karena kedua class tersebut mengimplementasikan interface Payable.
5. iEmp tidak mengimplementasikan interface Payable dan eBill bukan turunan dari class Employee. Hal ini sama dengan l (Lion) yang tidak mengimplementasikan interface Vegetarian.
6. Tipe referensi (Animal) adalah tipe variabel yang dideklarasikan saat kompilasi, sedangkan tipe objek (Deer) adalah wujud instansiasi objek nyata di memori saat runtime.
7. Polimorfisme memungkinkan referensi bertipe superclass atau interface untuk menunjuk objek dari subclass atau class implementornya, sehingga satu variabel dapat merepresentasikan berbagai bentuk objek yang sesuai.

## Percobaan 2
Output: 
> ![Langkah 2](Image/Percobaan2.jpg "Jobsheet 8")

### Pertanyaan
1. Pada langkah 1, mengapa e.getEmployeeInfo() dan pEmp.getEmployeeInfo()
menghasilkan hasil yang sama?
2. Mengapa pemanggilan e.getEmployeeInfo() disebut pemanggilan method virtual,
sedangkan pEmp.getEmployeeInfo() tidak?
3. Jelaskan maksud virtual method invocation. Mengapa disebut virtual?
4. Pada langkah 3, mengapa pernyataan e.getEmployeeInfo() yang sama menghasilkan
keluaran berbeda?
5. Pada langkah 4, mengapa e.getSalary() ditolak compiler padahal objek yang ditunjuk e
adalah PermanentEmployee?

### Jawaban
1. Karena variabel e menunjuk pada objek pEmp yang sama, dan method getEmployeeInfo() telah dioverride di PermanentEmployee.
2. Karena e menggunakan referensi superclass (Employee) sehingga versi method yang dijalankan ditentukan berdasarkan objek aktual saat runtime, sedangkan pEmp memiliki tipe referensi dan objek yang sama.
3. Virtual method invocation adalah mekanisme pemanggilan method hasil overriding melalui referensi polimorfik di mana versi method yang dieksekusi ditentukan oleh JVM saat runtime. Disebut virtual karena keputusan method yang dijalankan ditunda hingga program berjalan.
4. Karena objek yang ditunjuk oleh e telah diubah dari pEmp menjadi iEmp.
5. Karena compiler hanya mengenali anggota yang dimiliki oleh tipe referensi variabel tersebut (Employee), di mana method getSalary() tidak dideklarasikan di class Employee.

## Percobaan 3
Output: 
> ![Langkah 3](Image/Percobaan3.jpg "Jobsheet 8")

### Pertanyaan
1. Mengapa array e dapat berisi objek pEmp (PermanentEmployee) dan iEmp
(InternshipEmployee) yang bertipe berbeda?
2. Mengapa array p dapat berisi objek pEmp (PermanentEmployee) dan eBill
(ElectricityBill) yang bertipe berbeda?
3. Mengapa terjadi error pada Employee[] e2 = {pEmp, iEmp, eBill};?
4. Pada perulangan for (Employee emp : e), mengapa setiap elemen menghasilkan teks yang berbeda padahal pemanggilannya sama? Hubungkan dengan Percobaan 2.

### Jawaban
1. Karena keduanya adalah turunan (subclass) dari tipe elemen array tersebut (Employee).
2. Karena keduanya mengimplementasikan interface yang sama (Payable).
3. Karena eBill (ElectricityBill) bukan merupakan turunan dari class Employee.
4. Karena terjadi virtual method invocation, di mana JVM menjalankan method getEmployeeInfo() sesuai versi dari masing-masing tipe objek aktual di dalam array.

## Percobaan 4
Output:
> ![Langkah 4](Image/Percobaan4.jpg "Jobsheet 8")

### Pertanyaan
1. Pada MainPercobaan4, mengapa ow.pay(eBill) dan ow.pay(pEmp) dapat dilakukan,
padahal parameter pay() bertipe Payable? Perhatikan bahwa eBill adalah ElectricityBill
dan pEmp adalah PermanentEmployee.
2. Apa tujuan membuat parameter bertipe Payable pada method pay() di class Owner?
3. Mengapa ow.pay(iEmp) menyebabkan error?
4. Pada Owner, untuk apa sintaks p instanceof ElectricityBill diperlukan?
5. Pada Owner, untuk apa casting (ElectricityBill) p diperlukan? Mengapa objek p bertipe
Payable harus di-cast ke eb bertipe ElectricityBill? Petunjuk: method apa yang dikenal
oleh tipe Payable?
6. Pada Eksperimen4, mengapa kode lolos kompilasi tetapi gagal saat dijalankan? Bagaimana
instanceof mencegah kegagalan tersebut?

### Jawaban
1. Karena eBill dan pEmp sama-sama mengimplementasikan interface Payable.
2. Agar method pay() bersifat polimorfik, sehingga dapat menerima berbagai objek berbeda asalkan mengimplementasikan interface Payable.
3. Karena iEmp (InternshipEmployee) tidak mengimplementasikan interface Payable.
4. Untuk memeriksa tipe objek aktual yang ditunjuk oleh referensi secara aman sebelum dilakukan downcasting.
5. Karena interface Payable hanya mengenali method getPaymentAmount(). Untuk mengakses method khusus milik ElectricityBill seperti getBillInfo(), referensi harus di-cast kembali ke tipe asalnya.
6. Karena compiler hanya memeriksa hubungan hierarki, tetapi saat runtime JVM mendeteksi objek aslinya adalah InternshipEmployee sehingga tidak dapat dikonversi menjadi PermanentEmployee. Operator instanceof mencegah kegagalan ini dengan memastikan pengecekan tipe objek dilakukan terlebih dahulu secara aman sebelum casting.


### Pertanyaan Analisis Tugas 1
(a) Mengapa Plant.doDestroy() dapat menerima WalkingZombie, JumpingZombie, dan Barrier padahal ketiganya tidak berada dalam satu hierarki class?

Karena parameter doDestroy() bertipe interface Destroyable, di mana WalkingZombie/JumpingZombie (melalui superclass Zombie) dan Barrier sama-sama mengimplementasikan interface Destroyable.

(b) Pada d.destroyed() di dalam Plant, apa tipe referensi dan tipe objek, serta versi destroyed() mana yang dijalankan untuk tiap pemanggilan di MainTugas1?

Tipe referensi: Destroyable

Tipe objek aktual: WalkingZombie, JumpingZombie, atau Barrier (tergantung argumen yang dikirim).

Versi destroyed() yang dijalankan mengikuti tipe objek aktualnya masing-masing (dynamic method dispatch).

(c). Apa yang terjadi bila Anda menulis new Zombie(100, 1)? Tuliskan pesan errornya.

Terjadi error kompilasi karena Zombie adalah class abstract sehingga tidak dapat diinstansiasi secara langsung.

Pesan error: Zombie is abstract; cannot be instantiated.

### Jawaban 
(a) Karena Barrier bukan merupakan turunan dari class Zombie. Agar Barrier dapat disatukan ke dalam satu array yang sama dengan zombie, tipe array harus menggunakan interface bersama yang diimplementasikan oleh keduanya, yaitu Destroyable.

(b) Karena method heal() hanya didefinisikan di dalam class Zombie (dan subclass-nya), sedangkan tipe referensi elemen array saat ditelusuri adalah Destroyable yang tidak memiliki method heal().

(c) Program akan mengalami crash saat runtime ketika iterasi mencapai elemen Barrier karena Barrier tidak bisa di-cast menjadi Zombie, dan menghasilkan exception ClassCastException.