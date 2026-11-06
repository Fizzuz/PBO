# Abstract Class dan Interface
<h4>Nama: Muhammad Hafiz<h4>
<h4>NIM: 254107020056 <h4>
<h4>Kelas: TI - 2G <h4>

## Percobaan 1
Output: 
> ![Langkah 1](Image/Percobaan1.jpg "Jobsheet 9")

### Pertanyaan
1. Jelaskan jalannya program di atas. Mengapa pemanggilan
this.hewanPeliharaan.bergerak() di class Orang menghasilkan output yang berbeda
untuk Ani dan Budi?
2. Tambahkan baris Hewan hewan = new Hewan(); pada method main(). Tunjukkan hasil
kompilasinya dan jelaskan secara singkat.
3. Bolehkah sebuah class yang meng-extend abstract class tidak mengimplementasikan abstract
method induknya? Buktikan dengan menghapus method bergerak() dari class Ikan, lalu
tunjukkan hasil kompilasinya dan jelaskan.
4. Tambahkan abstract method public abstract void bernapas(); di dalam class Ikan
tanpa mengubah deklarasi class Ikan. Tunjukkan hasil kompilasinya dan jelaskan aturan yang
dilanggar.

### Jawaban
1. Program ini mengilustrasikan polimorfisme menggunakan abstract class. Class Orang memiliki atribut bertipe Hewan (superclass). Saat Ani memelihara Kucing dan Budi memelihara Ikan, objek turunan tersebut dimasukkan ke dalam atribut hewanPeliharaan. Ketika method ajakPeliharaanJalanJalan() dipanggil, perintah this.hewanPeliharaan.bergerak() akan mengeksekusi method bergerak() sesuai dengan bentuk objek aktualnya (dynamic method dispatch). Karena Ani memelihara Kucing, maka method yang dipanggil adalah milik Kucing (tap..tap..), sedangkan Budi memelihara Ikan sehingga yang dipanggil adalah milik Ikan (wush..wush..).
2. Hasil kompilasi: Error (Hewan is abstract; cannot be instantiated). Penjelasan: Sebuah abstract class bersifat abstrak dan tidak dapat diinstansiasi secara langsung menggunakan kata kunci new karena belum memiliki bentuk/implementasi yang spesifik.
3. Hasil kompilasi: Error (Ikan is not abstract and does not override abstract method bergerak() in Hewan). Penjelasan: Class non-abstrak yang mewarisi abstract class wajib meng-override seluruh abstract method yang ada di induknya, kecuali jika class turunan tersebut dideklarasikan sebagai abstract juga.
4. Hasil kompilasi: Error (Ikan is not abstract and does not override abstract method bernapas() in Hewan). Penjelasan: Menambahkan abstract method baru pada Hewan berarti menambah kontrak baru yang wajib diimplementasikan oleh semua class turunannya (Ikan dan Kucing). Karena Ikan belum meng-override method bernapas(), maka Java menuntut class Ikan untuk mendeklarasikan dirinya sebagai abstract class atau mengimplementasikan method tersebut.

## Percobaan 2
Output:
> ![Langkah 2](Image/Percobaan2.jpg "Jobsheet 9")

### Pertanyaan
1. 1. Mengapa pada langkah 7 terjadi error? Tuliskan pesan error-nya dan jelaskan bagaimana
Anda memperbaikinya.
2. Dapatkah method kuliahDiKampus() dipanggil dari objek sarjanaCumlaude di class
Program? Mengapa demikian?
3. Dapatkah method kuliahDiKampus() dipanggil dari parameter mahasiswaCumlaude di
method beriSertifikatCumlaude() pada class Rektor? Mengapa demikian?
4. Hapus kata kunci public pada method lulus() di class Sarjana. Tunjukkan hasil
kompilasinya dan jelaskan, lalu kembalikan seperti semula.

### Jawaban
1. Pesan error: incompatible types: Mahasiswa cannot be converted to ICumlaude pada baris pakRektor.beriSertifikatCumlaude(mhsBiasa);. Penjelasan: Method beriSertifikatCumlaude() pada class Rektor memerlukan parameter bertipe interface ICumlaude. Objek mhsBiasa bertipe Mahasiswa dan class Mahasiswa tidak mengimplementasikan interface ICumlaude. Perbaikannya adalah dengan menghapus atau tidak memanggil baris pakRektor.beriSertifikatCumlaude(mhsBiasa); di dalam method main().
2. Bisa. Karena Sarjana mewarisi (extends) class Mahasiswa di mana method kuliahDiKampus() didefinisikan.
3. Tidak bisa. Karena tipe data parameter mahasiswaCumlaude adalah ICumlaude (interface), sedangkan method kuliahDiKampus() berada di dalam class Mahasiswa. Interface ICumlaude hanya mendefinisikan kontrak lulus() dan meraihIPKTinggi().
4. Hasil kompilasi: Error (attempting to assign weaker access privileges; was public). Penjelasan: Semua method di dalam interface secara otomatis bersifat public. Ketika sebuah class mengimplementasikan interface tersebut, method hasil override pada class tidak boleh memperkecil tingkat visibilitas aksesnya (harus tetap public).

## Percobaan 3
Output:
> ![Langkah 3](Image/Percobaan3.jpg "Jobsheet 9")

### Pertanyaan
1. 1. Pada interface IBerprestasi, ganti modifier public pada method
menjuaraiKompetisi() menjadi protected dan pada method
membuatPublikasiIlmiah() menjadi private. Apa yang terjadi? Jelaskan alasannya
(sertakan capture hasilnya), lalu kembalikan seperti semula.
2. Tambahkan baris IBerprestasi prestasi = new IBerprestasi(); pada method
main(). Mengapa baris tersebut error?
3. Apabila Sarjana Berprestasi harus menjuarai kompetisi NASIONAL dan menerbitkan
artikel di jurnal NASIONAL, modifikasilah class-class yang terkait agar di class Program
objek pakRektor dapat memberikan sertifikat mawapres kepada objek sarjanaCumlaude,
dengan output seperti berikut.

### Jawaban
1.  Terjadi Error Kompilasi (modifier protected/private not allowed here). Alasan: Semua method di dalam interface secara implisit harus bersifat public dan abstrak. Java melarang penggunaan modifier akses selain public (seperti protected, private, atau default) pada deklarasi abstract method di dalam interface agar method tersebut dapat diakses secara bebas oleh class yang mengimplementasikannya.
2. Alasan: Interface tidak memiliki constructor dan tidak dapat diinstansiasi secara langsung menggunakan kata kunci new. Objek hanya dapat dibuat dari class konkret yang mengimplementasikan interface tersebut.