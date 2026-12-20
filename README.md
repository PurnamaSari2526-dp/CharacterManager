# Character Manager — TP8

Aplikasi Character Manager merupakan program berbasis Java Swing yang digunakan untuk mengelola data karakter. Pada TP8, aplikasi dikembangkan dengan menambahkan dua karakter baru sehingga jumlah keseluruhan menjadi lima karakter serta menampilkan statistik total karakter dan rata-rata level.

## Identitas Mahasiswa

| Keterangan | Data |
|---|---|
| Nama | Purnama Sari |
| NIM | 253303621208 |
| Mata Kuliah | Pemrograman Visual |
| Bahasa Pemrograman | Java |
| GUI | Java Swing |

## Struktur Folder

```text
CharacterManager/
│
├── README.md
│
├── Screenshot/
│   ├── tp8-sebelum.png
│   └── tp8-sesudah.png
│
└── src/
    └── com/
        └── unpri/
            └── charactermanager/
                ├── Main.java
                │
                ├── model/
                │   ├── Character.java
                │   ├── CharacterManager.java
                │   └── CharacterType.java
                │
                └── view/
                    └── MainWindow.java
```

---

## A. Fitur Program

Fitur yang dikembangkan pada TP8:

1. Menampilkan daftar karakter.
2. Menambahkan karakter baru.
3. Menampilkan nama, tipe, level, HP, Attack, dan Mana karakter.
4. Menghitung total karakter secara otomatis.
5. Menghitung rata-rata level karakter secara otomatis.
6. Memvalidasi input karakter agar data yang dimasukkan sesuai.
7. Menampilkan pesan ketika karakter berhasil ditambahkan atau terjadi kesalahan.

## B. Penambahan Karakter

Pada TP8 dilakukan penambahan dua karakter baru sehingga jumlah keseluruhan menjadi lima karakter.

### Daftar Karakter

| No. | Nama | Tipe | Level | Mana |
|---|---|---|---:|---:|
| 1 | Arjun | WARRIOR | 3 | 20 |
| 2 | Merlin | MAGE | 5 | 100 |
| 3 | Athena | ARCHER | 4 | 50 |
| 4 | Gandalf | MAGE | 7 | 150 |
| 5 | Bima | WARRIOR | 8 | 40 |

### Alasan Pemilihan Karakter Baru

- **Gandalf (MAGE, Level 7):** Dipilih sebagai karakter penyihir dengan level tinggi dan mana besar karena menggambarkan kemampuan sihir yang kuat.
- **Bima (WARRIOR, Level 8):** Dipilih sebagai karakter petarung dengan level tinggi karena menggambarkan kekuatan fisik dan kemampuan bertarung.

## C. Screenshot Hasil Program

### 1. Sebelum Penambahan Karakter

Tampilan aplikasi sebelum penambahan dua karakter baru. Pada tahap ini terdapat tiga karakter, yaitu Arjun, Merlin, dan Athena.

![alt text](Screenshot/tp8_01-sebelum.png)

**Hasil statistik:**

- Total Karakter: 3
- Rata-rata Level: 4.00

### 2. Sesudah Penambahan Karakter

Tampilan aplikasi setelah penambahan karakter Gandalf dan Bima sehingga jumlah keseluruhan menjadi lima karakter.

![alt text](Screenshot/tp8_02-sesudah.png)

**Hasil statistik:**

- Total Karakter: 5
- Rata-rata Level: 5.40

## D. Alur Data dan Penerapan MVC

Pada aplikasi ini, `Main` bertugas membuat objek `CharacterManager` dan memasukkan data karakter ke dalamnya. Selanjutnya, `CharacterManager` menyimpan dan mengelola seluruh data karakter. Data tersebut kemudian diberikan kepada `MainWindow` melalui constructor untuk ditampilkan pada antarmuka aplikasi. Alur ini menerapkan konsep MVC, yaitu Model mengelola data, View menampilkan data, sedangkan `Main` menginisialisasi Model dan membuka tampilan aplikasi.

### Alur Data

```text
Main.java
    |
    v
CharacterManager
    |
    v
MainWindow
    |
    v
Menampilkan Daftar Karakter
dan Statistik
```

## E. Hasil Perhitungan Statistik

Statistik rata-rata level dihitung berdasarkan seluruh level karakter.

**Sebelum penambahan:**

(3 + 5 + 4) / 3 = 4.00

**Sesudah penambahan:**

(3 + 5 + 4 + 7 + 8) / 5 = 5.40

Dengan demikian, penambahan dua karakter baru berhasil memengaruhi jumlah karakter dan rata-rata level yang ditampilkan aplikasi.

## F. Dokumentasi Google Docs

Dokumentasi analisis dan pembahasan TP8 dapat dilihat melalui Google Docs berikut:

[JavaVisual_TP08_253303621208_Purnama_Sari](https://docs.google.com/document/d/15gXdWgjd5yHfUMlN9kj5hmILqvDoNlFoP67IFu6RnsY/edit?usp=sharing)

## G. Kesimpulan

Melalui TP8, aplikasi Character Manager berhasil dikembangkan dengan menambahkan dua karakter baru sehingga jumlah keseluruhan menjadi lima karakter. Aplikasi dapat menampilkan total karakter dan menghitung rata-rata level secara otomatis. Selain itu, tugas ini membantu memahami alur pengelolaan data antara `Main`, `CharacterManager`, dan `MainWindow` serta penerapan konsep MVC dalam aplikasi Java.