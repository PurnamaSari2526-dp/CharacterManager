# Character Manager — TP3 (Sprint #1)

Aplikasi **Character Manager** merupakan program sederhana berbasis Java yang dikembangkan untuk memenuhi tugas TP3 (AP3 Belajar Praktik) mata kuliah Java Visual SIH-6406.

Project ini menerapkan konsep dasar Object-Oriented Programming (OOP), meliputi Class, Object, Attribute, Constructor, Method, dan Encapsulation. Program digunakan untuk membuat, mengatur, serta menampilkan informasi karakter berdasarkan tipe dan atribut yang dimiliki.

## Identitas Mahasiswa

| Keterangan | Informasi |
|---|---|
| Nama | Purnama Sari |
| NIM | 253303621208 |
| Mata Kuliah | Java Visual SIH-6406 |
| Tugas | TP3 – Character Manager Sprint #1 |

## Struktur Folder

```text
CharacterManager/
├── src/
│   └── com/unpri/charactermanager/
│       ├── Main.java
│       └── model/
│           ├── Character.java
│           └── CharacterType.java
├── Screenshot/
│   └── output_tp3.png
└── README.md
```

## Fitur Program

Fitur yang telah dikembangkan dalam TP3:

1. Membuat class `Character` sebagai representasi objek karakter.
2. Menggunakan enum `CharacterType` untuk menentukan jenis karakter.
3. Membuat objek menggunakan dua constructor.
4. Mengatur atribut karakter seperti nama, level, hit points, attack, dan mana.
5. Menggunakan getter dan setter untuk mengakses atribut.
6. Menerapkan validasi pada atribut mana.
7. Menggunakan method `toString()` untuk menampilkan informasi karakter.
8. Menggunakan method `isAlive()` untuk mengetahui apakah karakter masih hidup berdasarkan hit points.
9. Menampilkan tiga karakter dan demonstrasi level up melalui terminal.

## Bagian A — Implementasi OOP

Pada TP3, konsep dasar Object-Oriented Programming diterapkan melalui pembuatan class `Character` dan enum `CharacterType`.

Class `Character` digunakan sebagai cetakan untuk membuat objek karakter. Setiap objek memiliki atribut seperti nama, tipe, level, hit points, attack, dan mana.

Program juga menggunakan constructor untuk menginisialisasi objek, getter dan setter untuk mengakses serta mengubah atribut, dan method untuk menjalankan fungsi tertentu.

Selain itu, diterapkan konsep Encapsulation dengan membatasi akses atribut dan menyediakan method untuk mengelola data karakter.

## Bagian B — Pengujian Program

Pengujian dilakukan melalui terminal Visual Studio Code untuk memastikan program berjalan sesuai dengan fungsi yang telah dibuat.

Pengujian meliputi:
- Pembuatan tiga objek karakter.
- Penggunaan constructor.
- Penampilan informasi karakter melalui `toString()`.
- Demonstrasi peningkatan level (level up).
- Pengujian method `isAlive()`.
- Penggunaan getter dan setter.
- Pengujian validasi atribut mana.

## Screenshot Hasil Program

### Output Terminal

Berikut merupakan dokumentasi hasil pengujian program Character Manager TP3.

![alt text](Screenshot/output_tp3.png)

Screenshot tersebut memperlihatkan hasil program ketika dijalankan, termasuk informasi karakter, demonstrasi level up, dan hasil pengujian method `isAlive()`.

## Bagian C — Teknologi yang Digunakan

| Teknologi | Keterangan |
|---|---|
| Java JDK 17 | Bahasa pemrograman dan development kit |
| Visual Studio Code | Code editor |
| Git | Version control |
| GitHub | Penyimpanan repository |

## Bagian D — Dokumentasi dan Analisis

Dokumentasi analisis desain dan ekosistem Java untuk memenuhi Bagian D tugas TP3 dapat diakses melalui Google Docs berikut.

**Dokumen Google Docs:**

[JavaVisual_TP03_253303621208_Purnama_Sari](https://docs.google.com/document/d/1cNnojaEkfbqbCQm-m2F2BiJb9J3O-1br1udzQKoDyLU/edit?usp=sharing)

## Kesimpulan

Melalui tugas TP3 Character Manager, saya mempelajari penerapan konsep dasar Object-Oriented Programming menggunakan bahasa Java.

Saya memahami cara membuat class, object, constructor, attribute, dan method untuk membangun program pengelolaan karakter sederhana.

Selain itu, saya juga mempelajari penerapan Encapsulation, penggunaan enum, validasi data, serta pengembangan method tambahan seperti `isAlive()`.

Project ini menjadi dasar pengembangan Character Manager pada sprint berikutnya.