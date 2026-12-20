# Character Manager — TP10 (AP13)

Aplikasi **Character Manager** merupakan aplikasi desktop berbasis Java Swing yang digunakan untuk mengelola karakter dengan berbagai role, level, HP, Attack, dan Mana.

Pada TP10, aplikasi dikembangkan dengan penambahan styling menggunakan kelas `AppTheme`, sehingga pengaturan warna, font, dan border menjadi lebih terpusat dan tampilan kartu karakter lebih menarik.

## Identitas

- **Nama:** Purnama Sari
- **NIM:** 253303621208
- **Mata Kuliah:** Pemrograman Visual
- **Bahasa Pemrograman:** Java
- **GUI Framework:** Java Swing
- **Versi:** v0.4

## Fitur Aplikasi

1. Menampilkan daftar karakter.
2. Menampilkan nama dan role karakter.
3. Menampilkan level, HP, Attack, dan Mana.
4. Menampilkan total karakter dan rata-rata level.
5. Menggunakan warna kartu berbeda berdasarkan role.
6. Memberikan highlight warna emas dan font tebal untuk karakter dengan level minimal 5.
7. Menampilkan informasi tambahan melalui tooltip.
8. Menonaktifkan kartu karakter dengan level 1.
9. Menggunakan border berbeda berdasarkan role karakter.

## Struktur Folder

```text
CharacterManager/
│
├── src/
│   └── com/
│       └── unpri/
│           └── charactermanager/
│               ├── Main.java
│               │
│               ├── model/
│               │   ├── Character.java
│               │   ├── CharacterManager.java
│               │   └── CharacterType.java
│               │
│               └── view/
│                   ├── AppTheme.java
│                   └── MainWindow.java
│
├── Screenshot/
│   ├── tp10_01-sebelum.png
│   └── tp10_02-sesudah.png
│
├── out/
│
└── README.md
```

## Teknologi yang Digunakan

- Java JDK 21
- Java Swing
- AWT
- Visual Studio Code
- Git dan GitHub

## TP10 — Styling dan Tampilan Character Manager v0.4

### 1. Mini-Challenge: Highlight Level

Pada TP10, karakter dengan level 5 atau lebih tinggi ditampilkan menggunakan warna emas dan font tebal.

Batas level disimpan sebagai konstanta bernama `LEVEL_GOLD_THRESHOLD` di kelas `AppTheme`.

```java
public static final int LEVEL_GOLD_THRESHOLD = 5;
```

Penerapan highlight dilakukan pada `MainWindow.java`:

```java
if (character.getLevel() >= AppTheme.LEVEL_GOLD_THRESHOLD) {
    detailLabel.setForeground(AppTheme.GOLD);
    detailLabel.setFont(AppTheme.FONT_LEVEL);
}
```

Dengan demikian, karakter yang memiliki level minimal 5 akan lebih mudah dikenali oleh pengguna.

### 2. Penggunaan AppTheme

Warna disimpan di dalam kelas `AppTheme` agar pengaturan tampilan aplikasi menjadi lebih terpusat dan mudah dikelola. Jika ingin mengganti warna aplikasi, perubahan cukup dilakukan melalui kelas `AppTheme` tanpa harus mengubah banyak bagian kode. Kelas `Character` bertugas menyimpan data dan informasi karakter, bukan mengatur tampilan visual aplikasi. Pemisahan ini membuat kode lebih terstruktur dan sesuai dengan konsep pemisahan tanggung jawab.

### 3. Properti Tambahan

Dua properti tambahan yang diterapkan pada TP10 adalah:

**a. Tooltip**

Setiap kartu karakter memiliki tooltip yang menampilkan informasi lengkap berupa nama, role, level, HP, Attack, dan Mana.

Alasannya: memudahkan pengguna mengetahui informasi karakter tambahan hanya dengan mengarahkan kursor ke kartu karakter.

**b. SetEnabled(false)**

Karakter dengan level 1 dibuat tidak aktif menggunakan `setEnabled(false)`.

Alasannya: memberikan perbedaan status antara karakter level 1 dan karakter dengan level lainnya.

Selain dua properti tersebut, aplikasi juga menggunakan border berbeda berdasarkan role karakter agar setiap kartu lebih mudah dibedakan.

### 4. Screenshot Sebelum dan Sesudah

#### Sebelum TP10 (v0.3)

![alt text](Screenshot/tp10_01-sebelum.png)

#### Sesudah TP10 (v0.4)

![alt text](Screenshot/tp10_02-sesudah.png)

### 5. Data Karakter

Aplikasi menggunakan enam karakter dengan role dan level yang bervariasi.

| No. | Nama | Role | Level | Keterangan |
|---|---|---|---:|---|
| 1 | Arjun | WARRIOR | 8 | Highlight emas |
| 2 | Merlin | MAGE | 10 | Highlight emas |
| 3 | Athena | ARCHER | 5 | Highlight emas |
| 4 | Gandalf | MAGE | 3 | Tampilan normal |
| 5 | Bima | WARRIOR | 1 | Tidak aktif |
| 6 | Luna | HEALER | 7 | Highlight emas |

### 6. Cara Menjalankan Aplikasi

Pastikan Java JDK sudah terpasang dan dapat digunakan melalui terminal.

Periksa versi Java:

```powershell
java -version
javac -version
```

Kompilasi seluruh file Java:

```powershell
javac -d out (Get-ChildItem -Recurse -Path src -Filter *.java).FullName
```

Jalankan aplikasi:

```powershell
java -cp out com.unpri.charactermanager.Main
```

## GitHub dan Riwayat Commit

Proyek ini dikerjakan menggunakan Git dan GitHub pada repository yang sama dengan Sprint #3.

Perubahan TP10 mencakup:
- Penambahan dan pembaruan kelas `AppTheme.java`.
- Pembaruan tampilan pada `MainWindow.java`.
- Pembaruan data karakter pada `Main.java`.
- Penambahan dokumentasi dan screenshot pada `README.md`.

Riwayat commit menggunakan format Conventional Commits untuk menjelaskan perubahan yang dilakukan secara bertahap.

Contoh format commit:

```text
feat(tp10): add centralized application theme
feat(tp10): improve character card styling
docs(tp10): add screenshots and documentation
```

## Google Docs — Bagian D

Dokumentasi analisis dan penjelasan TP10 dikerjakan secara terpisah melalui Google Docs.

**Nama dokumen:** `JavaVisual_TP10_253303621208_Purnama_Sari`

**Link Google Docs:** https://docs.google.com/document/d/1lELX_TyVMJQPOLAljyEHfkCS5N5zZFKsVN5dJ79yUGo/edit?usp=sharing

## Pengumpulan

Pengumpulan tugas dilakukan melalui Moodle dengan mengirimkan **satu link repository GitHub** yang berisi kode program dan dokumentasi TP10.

Pastikan repository sudah memuat:
- Folder `view/` yang berisi `AppTheme.java` dan `MainWindow.java`.
- `Main.java` terbaru.
- `README.md` beserta screenshot sebelum dan sesudah.
- Riwayat minimal 3 commit bermakna dengan format Conventional Commits.
- Link Google Docs Bagian D.