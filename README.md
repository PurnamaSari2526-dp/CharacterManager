# TP14 — Character Manager Sprint #6

## A. Screenshot Pengujian

### 1. Error Nama Kosong

Ketika pengguna menekan tombol tambah tanpa mengisi nama karakter, aplikasi menampilkan pesan bahwa nama karakter wajib diisi.

![alt text](Screenshot/tp14_error_nama_kosong.png)

### 2. Error Nama Duplikat

Ketika pengguna memasukkan nama karakter yang sudah terdaftar, aplikasi menolak penambahan karakter dan menampilkan pesan nama sudah digunakan.
![alt text](Screenshot/tp14_error_nama_duplikat.png)

### 3. Karakter Berhasil Ditambahkan

Ketika pengguna memasukkan data yang valid, aplikasi berhasil menambahkan karakter dan menampilkan kartu karakter baru.

![alt text](Screenshot/tp14_karakter_berhasil.png)

## B. Tabel Pengujian

| No. | Pengujian | Hasil yang Diharapkan | Hasil Aktual | Status | Catatan / Tindakan Perbaikan |
|---|---|---|---|---|---|
| 1 | Nama kosong | Ditolak, muncul pesan nama wajib diisi | Sesuai harapan | Lulus | Tidak perlu perbaikan |
| 2 | Nama hanya spasi | Ditolak | Sesuai harapan | Lulus | Menggunakan trim() |
| 3 | Nama kurang dari 3 karakter | Ditolak | Sesuai harapan | Lulus | Validasi panjang nama |
| 4 | Nama lebih dari 20 karakter | Ditolak | Sesuai harapan | Lulus | Validasi panjang nama |
| 5 | Nama mengandung angka atau simbol | Ditolak | Sesuai harapan | Lulus | Validasi format nama |
| 6 | Nama diawali huruf kecil | Ditolak | Sesuai harapan | Lulus | Validasi huruf kapital |
| 7 | Nama duplikat | Ditolak | Sesuai harapan | Lulus | Pemeriksaan nama menggunakan isNameTaken() |
| 8 | Nama valid | Berhasil ditambahkan | Sesuai harapan | Lulus | Kartu baru ditampilkan |
| 9 | MAGE level 60 | Berhasil ditambahkan | Sesuai harapan | Lulus | Batas maksimal MAGE |
| 10 | MAGE level 61 | Ditolak oleh Model | Sesuai harapan | Lulus | IllegalArgumentException |
| 11 | WARRIOR level 99 | Berhasil ditambahkan | Sesuai harapan | Lulus | Level masih dalam batas |
| 12 | Karakter ke-21 | Ditolak | Sesuai harapan | Lulus | Batas maksimal 20 karakter |

**Catatan:** Jika hasil aktual berbeda dari hasil yang diharapkan, periksa bagian View atau Model yang menangani validasi. Lakukan perbaikan sesuai penyebab kesalahan, kemudian ulangi pengujian sampai hasil sesuai harapan.

## C. Kompromi Sementara

Pada Sprint ini, penggunaan ActionListener masih dibuat secara sederhana menggunakan lambda untuk menangani tombol Tambah Karakter. Selain itu, CharacterFormPanel masih memanggil CharacterManager secara langsung melalui method addCharacter() untuk menambahkan data. Cara ini digunakan sebagai kompromi sementara agar fitur dapat berjalan meskipun hubungan View dan Model masih cukup erat. Pada pengembangan berikutnya, Controller diharapkan mengambil alih pengelolaan event dan komunikasi antara View dengan Model agar penerapan MVC lebih terstruktur.

## D. Dokumentasi Analisis Input dan Validasi

Analisis lengkap mengenai input dan validasi aplikasi CharacterManager tersedia pada Google Docs berikut:

**JavaVisual_TP14_253303621208_PurnamaSari**

[Tautan Google Docs Bagian D](https://docs.google.com/document/d/14Q6wwmK0RdVE9Mn6PRAoOYDBfs2eOuT1yNx-CEdBf10/edit?usp=sharing)