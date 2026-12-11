# Laporan Praktikum PBO Pertemuan 11
## Exception Handling pada Java

**Disusun oleh:** [Nama Mahasiswa]  
**NIM:** [NIM]  
**Dosen Pengampu:** Qori Halimatul Hidayah, S.Pd., M.Kom.  
**Mata Kuliah:** Pemrograman Berorientasi Objek (CR002)  
**Fakultas:** Ilmu Komputer  
**Universitas:** Esa Unggul  
**Tahun:** 2026

---

Dokumen ini berisi penyelesaian lima soal Latihan Exception Handling menggunakan bahasa Java. Setiap soal dilengkapi penjelasan, kode program, dan contoh output.

## Soal 1 — try, catch, finally

### Kode Program
File: `src/Soal1.java`

```java
public class Soal1 {
    public static void main(String[] args) {
        int[] angka = {10, 20, 30};

        try {
            System.out.println("A");
            System.out.println(angka[3]);
            System.out.println("B");
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("C");
        } finally {
            System.out.println("D");
        }

        System.out.println("E");
    }
}
```

### Output
```text
A
C
D
E
```

### Penjelasan
1. Huruf `A` tercetak karena dijalankan sebelum baris yang menyebabkan exception.
2. `angka[3]` menyebabkan `ArrayIndexOutOfBoundsException`, karena array hanya memiliki indeks `0`, `1`, dan `2`.
3. Setelah exception terjadi, program berpindah ke blok `catch`. Karena itu, huruf `B` tidak tercetak.
4. Blok `catch` mencetak huruf `C`.
5. Blok `finally` tetap dijalankan dan mencetak huruf `D`.
6. Setelah blok `try-catch-finally` selesai, program melanjutkan ke baris berikutnya dan mencetak huruf `E`.

## Soal 2 — Identifikasi Jenis Exception

### Hasil Identifikasi

| No. | Potongan kode | Nama exception | Penyebab |
|---|---|---|---|
| 1 | `int hasil = 15 / 0;` | `ArithmeticException` | Pembagian bilangan bulat dengan nol tidak diperbolehkan. |
| 2 | `String nama = null; nama.length();` | `NullPointerException` | Method dipanggil pada variabel yang bernilai `null`. |
| 3 | `Integer.parseInt("sepuluh");` | `NumberFormatException` | Teks `"sepuluh"` bukan representasi angka integer yang valid. |
| 4 | `int[] data = {1, 2}; data[5];` | `ArrayIndexOutOfBoundsException` | Indeks `5` berada di luar batas array yang hanya memiliki indeks `0` dan `1`. |

### Kode Program
File: `src/Soal2.java`

Setiap kasus dijalankan di dalam blok `try-catch`. Program menangkap exception yang sesuai, kemudian menampilkan nama class exception menggunakan `getClass().getSimpleName()`.

### Contoh Output
```text
1. ArithmeticException
2. NullPointerException
3. NumberFormatException
4. ArrayIndexOutOfBoundsException
```

## Soal 3 — Cari dan Perbaiki Bug (Debugging)

Terdapat dua kesalahan pada kode awal.

### Kesalahan 1 — Urutan catch salah

Kode awal menempatkan `catch (Exception e)` sebelum `catch (InputMismatchException e)`. Hal ini menyebabkan kesalahan kompilasi karena `InputMismatchException` merupakan turunan dari `Exception`. Blok yang lebih umum tidak boleh diletakkan sebelum blok yang lebih spesifik.

**Perbaikan:** letakkan `catch (InputMismatchException e)` terlebih dahulu, kemudian `catch (Exception e)`.

### Kesalahan 2 — Input yang salah tidak dibuang

Ketika `nextInt()` menerima input yang bukan angka, `InputMismatchException` terjadi. Token yang salah masih berada di buffer `Scanner`, sehingga perulangan dapat membaca token yang sama terus-menerus.

**Perbaikan:** panggil `sc.nextLine()` di dalam blok `catch` untuk membuang sisa input yang salah.

### Kode Program
File: `src/Soal3.java`

### Contoh Output
```text
Masukkan umur: abc
Harus berupa angka!
Masukkan umur: 20
Umur: 20
```

### Penjelasan
Program meminta input umur secara berulang. Jika input bukan bilangan bulat, exception ditangkap dan input yang salah dibuang. Jika input valid, umur ditampilkan dan perulangan dihentikan dengan `break`.

## Soal 4 — Penggunaan throw dan throws

### Kode Program
File: `src/Soal4.java`

Method `tarikSaldo(int saldo, int jumlah)` menggunakan `throws Exception` pada deklarasinya. Di dalam method, `throw new Exception(...)` digunakan untuk melempar exception ketika jumlah penarikan tidak valid atau saldo tidak mencukupi.

- Jika `jumlah <= 0`, program melempar exception dengan pesan `Jumlah penarikan harus lebih dari 0`.
- Jika `jumlah > saldo`, program melempar exception dengan pesan `Saldo tidak mencukupi`.
- Jika penarikan valid, program menampilkan sisa saldo.

Pemanggilan method dilakukan dari `main()` di dalam blok `try-catch`. Pesan exception ditampilkan menggunakan `e.getMessage()`.

### Contoh Output
Contoh ketika saldo Rp50.000 dan jumlah penarikan Rp100.000:

```text
Masukkan saldo: 50000
Masukkan jumlah penarikan: 100000
Error: Saldo tidak mencukupi
```

Contoh ketika penarikan berhasil:

```text
Masukkan saldo: 50000
Masukkan jumlah penarikan: 20000
Penarikan berhasil. Sisa saldo: 30000
```

## Soal 5 — Multi-catch, Loop, dan finally

### Kode Program
File: `src/Soal5.java`

Program meminta pengguna memasukkan dua bilangan bulat `a` dan `b`, kemudian menghitung hasil pembagian `a / b`.

Ketentuan penanganan:
1. `InputMismatchException` ditangani jika pengguna memasukkan input yang bukan bilangan bulat.
2. `ArithmeticException` ditangani jika nilai `b` adalah `0`.
3. `while (true)` membuat program mengulang input sampai pembagian berhasil.
4. Multi-catch digunakan untuk menangani kedua jenis exception dalam satu blok `catch`.
5. `instanceof` digunakan untuk membedakan jenis exception yang terjadi.
6. Blok `finally` selalu mencetak pesan bahwa proses pengecekan telah selesai pada setiap percobaan.

### Contoh Output
```text
Masukkan bilangan a: abc
Input harus berupa angka bulat!
--- Proses pengecekan selesai ---
Masukkan bilangan a: 10
Masukkan bilangan b: 0
Pembagian dengan nol tidak diperbolehkan!
--- Proses pengecekan selesai ---
Masukkan bilangan a: 10
Masukkan bilangan b: 2
Hasil 10 / 2 = 5
--- Proses pengecekan selesai ---
```

## Cara Menjalankan Program

Pastikan Java JDK sudah terpasang. Buka terminal pada folder utama proyek, lalu jalankan perintah berikut untuk mengompilasi dan menjalankan salah satu soal.

Contoh untuk Soal 1:

```bash
javac -d out src/Soal1.java
java -cp out Soal1
```

Untuk soal lainnya, ganti `Soal1` dengan `Soal2`, `Soal3`, `Soal4`, atau `Soal5`.

Contoh menjalankan Soal 3:

```bash
javac -d out src/Soal3.java
java -cp out Soal3
```

Setiap file memiliki class `public` sendiri, sehingga dapat dikompilasi dan dijalankan secara terpisah.

---

**Catatan:** Ganti bagian identitas pada halaman awal dengan nama dan NIM sendiri sebelum dikumpulkan.
