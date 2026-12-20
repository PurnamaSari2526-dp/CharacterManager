# Character Manager v0.5 — TP12

Aplikasi **Character Manager** merupakan aplikasi berbasis Java Swing yang digunakan untuk mengelola data karakter. Pada TP12, aplikasi dikembangkan dengan menerapkan Layout Manager, panel bersarang (nested panels), ScrollPane, dan pengaturan tampilan yang responsif terhadap perubahan ukuran jendela.

## Identitas

- **Nama:** Purnama Sari
- **NIM:** 253303621208
- **Kelas:** Pagi A
- **Mata Kuliah:** Pemrograman Visual

---

# TP12 — Character Manager v0.5

## 1. Wireframe Aplikasi

Berikut gambaran susunan komponen pada aplikasi Character Manager v0.5:

```text
+-------------------------------------------------------------+
|                    CHARACTER MANAGER                         |
|                                                             |
|  Total Karakter | Rata-rata Level | Warrior | Mage           |
|                                                             |
|  Nama: [____________]  Role: [________]                      |
|  Level: [____]         Mana: [____]   [Tambah Karakter]      |
+--------------------------------------+----------------------+
|                                      |                      |
|           DAFTAR KARAKTER            |     LEGENDA ROLE     |
|                                      |                      |
|  [Arjun - WARRIOR]                   |     WARRIOR          |
|  [Merlin - MAGE]                     |     MAGE             |
|  [Athena - ARCHER]                   |     ARCHER           |
|  [Gandalf - MAGE]                    |     HEALER           |
|  [Bima - WARRIOR]                    |                      |
|  [Luna - HEALER]                     |                      |
|  [Raka - ARCHER]                     |                      |
|  [Sinta - HEALER]                    |                      |
|                                      |                      |
+--------------------------------------+----------------------+
|  Menampilkan 8 karakter                         v0.5         |
+-------------------------------------------------------------+
```

## 2. Struktur Panel Bersarang (Nested Panels)

Aplikasi menggunakan `BorderLayout` sebagai layout utama dengan empat bagian, yaitu NORTH, CENTER, EAST, dan SOUTH.

- **NORTH:** Berisi judul aplikasi, panel statistik, dan formulir untuk menambahkan karakter.
- **CENTER:** Berisi daftar karakter yang menggunakan `BoxLayout` dengan arah vertikal. Panel daftar karakter dimasukkan ke dalam `JScrollPane` agar dapat digulir ketika jumlah karakter banyak.
- **EAST:** Berisi legenda jenis karakter yang disusun menggunakan `BoxLayout` secara vertikal.
- **SOUTH:** Berisi status bar yang menampilkan informasi aplikasi dan versi `v0.5`.

Penggunaan panel bersarang membantu memisahkan setiap bagian aplikasi sehingga susunan komponen lebih rapi dan mudah diatur. Dengan menggunakan Layout Manager, komponen dapat menyesuaikan posisi ketika ukuran jendela berubah.

## 3. Panel Tambahan dan Pemilihan Layout

Pada TP12, aplikasi memiliki panel statistik tambahan yang menampilkan informasi jumlah karakter, rata-rata level, serta jumlah karakter berdasarkan jenisnya.

Panel statistik menggunakan `GridLayout(2, 2)` karena layout ini membagi komponen menjadi dua baris dan dua kolom dengan ukuran yang sama. Dengan demikian, informasi statistik dapat ditampilkan secara teratur.

Layout yang tidak dipilih adalah `FlowLayout`. Alasannya, `FlowLayout` menyusun komponen secara berurutan dari kiri ke kanan dan dapat berpindah baris ketika ruang tidak mencukupi. Untuk menampilkan empat informasi statistik dalam susunan yang konsisten, `GridLayout` lebih sesuai.

## 4. Status Bar v0.5

Status bar ditempatkan pada bagian `SOUTH` menggunakan `BorderLayout`.

Status bar memiliki dua informasi:
- Bagian kiri menampilkan status aplikasi, seperti jumlah karakter yang sedang ditampilkan.
- Bagian kanan menampilkan versi aplikasi, yaitu `v0.5`.

Status bar membantu pengguna mengetahui kondisi aplikasi saat digunakan.

## 5. Penambahan Data Karakter

Aplikasi menampilkan minimal delapan karakter dengan jenis dan level yang bervariasi.

| No. | Nama | Jenis Karakter | Level |
|---|---|---|---:|
| 1 | Arjun | WARRIOR | 8 |
| 2 | Merlin | MAGE | 10 |
| 3 | Athena | ARCHER | 5 |
| 4 | Gandalf | MAGE | 3 |
| 5 | Bima | WARRIOR | 1 |
| 6 | Luna | HEALER | 7 |
| 7 | Raka | ARCHER | 4 |
| 8 | Sinta | HEALER | 9 |

Data tersebut digunakan untuk menguji tampilan daftar karakter, panel statistik, dan fungsi ScrollPane.

## 6. Screenshot Aplikasi

### A. Tampilan Ukuran Awal

Screenshot berikut menunjukkan tampilan aplikasi pada ukuran jendela awal.

![alt text](Screenshot/tp12_ukuran_awal.png)

### B. Tampilan Jendela Diperlebar

Screenshot berikut menunjukkan tampilan aplikasi ketika ukuran jendela diperlebar.

![alt text](Screenshot/tp12_ukuran_lebar.png)

### C. Tampilan Jendela Diperkecil

Screenshot berikut menunjukkan tampilan aplikasi ketika ukuran jendela diperkecil sehingga daftar karakter membutuhkan ScrollPane untuk melihat seluruh data.

![alt text](Screenshot/tp12_ukuran_kecil.png)

## 7. Tabel Pengamatan Perubahan Ukuran Jendela (Resize)

Pengujian dilakukan dengan mengubah ukuran jendela aplikasi untuk mengetahui bagaimana komponen menyesuaikan diri.

| No. | Kondisi Pengujian | Prediksi | Hasil Pengamatan |
|---|---|---|---|
| 1 | Ukuran awal | Komponen tampil sesuai susunan Layout Manager. | Komponen aplikasi tampil dengan normal dan seluruh bagian utama terlihat. |
| 2 | Jendela diperlebar | Area daftar karakter mendapatkan ruang lebih luas. | Daftar karakter terlihat lebih lebar dan komponen menyesuaikan ukuran jendela. |
| 3 | Jendela diperkecil | Area daftar karakter menjadi terbatas dan ScrollPane membantu melihat karakter lainnya. | Tidak semua kartu karakter terlihat sekaligus. Scrollbar dapat digunakan untuk melihat daftar karakter lainnya. |

## 8. Kesimpulan

Pada TP12, aplikasi Character Manager dikembangkan dengan menerapkan konsep Layout Manager dan nested panels. Penggunaan `BorderLayout`, `GridLayout`, dan `BoxLayout` membantu mengatur komponen berdasarkan fungsi dan posisinya.

Selain itu, penggunaan `JScrollPane` membuat daftar karakter tetap dapat diakses ketika ukuran jendela diperkecil. Panel statistik dan status bar juga memberikan informasi tambahan kepada pengguna.

Melalui pengujian perubahan ukuran jendela, dapat diketahui bahwa Layout Manager membantu menjaga susunan komponen agar tetap teratur dan lebih mudah digunakan.

## 9. Dokumentasi Bagian D — Analisis Layout & MVC

Dokumentasi lengkap analisis Bagian D dapat dibaca melalui tautan berikut:

[Google Docs — JavaVisual_TP12_253303621208_Purnama_Sari](https://docs.google.com/document/d/13SLfDceLyMYl8mjYeTWoKttJO3K-dsfIOsB1dpegD6M/edit?usp=sharing)

---

**Versi Aplikasi:** Character Manager v0.5  
**Tugas:** TP12 — Layout Manager & Nested Panels