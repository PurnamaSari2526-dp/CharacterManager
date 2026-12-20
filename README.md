# Character Manager — TP5 (AP6)

Aplikasi **Character Manager** merupakan program berbasis Java yang digunakan untuk mengelola data karakter. Pada TP5/AP6, program dikembangkan dengan menerapkan konsep Object-Oriented Programming (OOP), khususnya Encapsulation, serta menambahkan fitur analitik untuk mencari karakter dengan nilai attack tertinggi.

## Identitas Mahasiswa

| Keterangan | Data |
|---|---|
| Nama | Purnama Sari |
| NIM | 253303621208 |
| Mata Kuliah | Java Visual |
| Tugas | TP5 / AP6 |
| Branch | `sprint-2` |

## Struktur Folder

```text
CharacterManager/
├── src/
│   └── com/unpri/charactermanager/
│       ├── Main.java
│       ├── model/
│       │   ├── Character.java
│       │   ├── CharacterManager.java
│       │   └── CharacterType.java
│       └── view/
├── Screenshot/
│   ├── output_tp5_crud.png
│   ├── output_tp5_analisis.png
│   └── output_tp5-encapsulation.png
└── README.md
```

## Fitur Program

Program Character Manager memiliki beberapa fitur berikut:

1. **addCharacter()** — Menambahkan karakter baru ke dalam daftar.
2. **findByName()** — Mencari karakter berdasarkan nama.
3. **removeCharacter()** — Menghapus karakter berdasarkan nama.
4. **getTotalCharacters()** — Menghitung jumlah karakter yang tersimpan saat ini.
5. **getAllCharacters()** — Mengambil salinan daftar seluruh karakter.
6. **getAverageLevel()** — Menghitung rata-rata level karakter.
7. **findByType()** — Mencari karakter berdasarkan tipe karakter.
8. **findStrongest()** — Mencari karakter dengan nilai attack tertinggi.
9. **getTotalCharacterCreated()** — Menghitung total karakter yang berhasil ditambahkan melalui manager.

## Bagian A — Implementasi Encapsulation

Pada TP5, konsep Encapsulation diterapkan pada class `CharacterManager` dengan menggunakan atribut `private` untuk menyimpan daftar karakter.

Daftar karakter tidak dapat diakses atau diubah secara langsung dari luar class. Untuk mengelola data karakter, pengguna harus menggunakan method yang telah disediakan.

Salah satu penerapannya terdapat pada method `getAllCharacters()`, yaitu:

```java
public ArrayList<Character> getAllCharacters() {
    return new ArrayList<>(characters);
}
```

Method tersebut mengembalikan salinan daftar karakter, bukan ArrayList asli yang dimiliki oleh `CharacterManager`.

Dengan demikian, perubahan struktur pada daftar salinan tidak akan mengubah daftar asli yang tersimpan di dalam manager.

## Bagian B — Pengujian Program

Pengujian dilakukan untuk memastikan setiap fitur berjalan sesuai dengan hasil yang diharapkan.

### Hasil Pengujian

| No. | Pengujian | Hasil yang Diharapkan | Hasil Aktual | Status |
|---|---|---|---|---|
| 1 | Menambahkan karakter | Karakter berhasil ditambahkan | Karakter berhasil ditambahkan | Lulus |
| 2 | Menambahkan karakter duplikat | Karakter duplikat ditolak | Karakter duplikat ditolak | Lulus |
| 3 | Menampilkan seluruh karakter | Seluruh karakter ditampilkan | Data karakter berhasil ditampilkan | Lulus |
| 4 | Menghitung total karakter | Jumlah karakter sesuai data | Total karakter: 4 | Lulus |
| 5 | Mencari karakter | Karakter ditemukan berdasarkan nama | Merlin ditemukan | Lulus |
| 6 | Menghapus karakter | Karakter berhasil dihapus | Athena berhasil dihapus | Lulus |
| 7 | Menghitung rata-rata level | Rata-rata dihitung dengan benar | Rata-rata level: 5.0 | Lulus |
| 8 | Mencari karakter berdasarkan tipe | Karakter dengan tipe yang dipilih ditampilkan | Karakter MAGE ditampilkan | Lulus |
| 9 | Mencari karakter terkuat | Karakter dengan attack tertinggi ditemukan | Gandalf ditemukan | Lulus |
| 10 | Menguji salinan daftar karakter | Perubahan salinan tidak mengubah daftar asli | Jumlah data asli tetap 3 | Lulus |
| 11 | Menguji object reference | Perubahan objek yang sama dapat terlihat melalui referensi lain | Nilai level a dan b sama | Lulus |
| 12 | Menghitung total karakter yang pernah ditambahkan | Total penambahan berhasil dihitung | Total karakter berhasil ditambahkan: 4 | Lulus |

### Data Karakter yang Digunakan

| Nama | Tipe | Level | Hit Points | Attack | Mana |
|---|---|---:|---:|---:|---:|
| Arjun | WARRIOR | 3 | 300 | 30 | 20 |
| Merlin | MAGE | 5 | 500 | 50 | 100 |
| Athena | ARCHER | 4 | 400 | 40 | 50 |
| Gandalf | MAGE | 7 | 700 | 70 | 150 |

Setelah pengujian penghapusan, karakter Athena berhasil dihapus sehingga jumlah karakter yang tersisa adalah 3.

## Bagian C — Fitur Analitik Rancangan Sendiri

### Fitur findStrongest()

Pada TP5, saya menambahkan method `findStrongest()` pada class `CharacterManager`.

Method ini digunakan untuk mencari karakter yang mempunyai nilai attack paling tinggi dari seluruh karakter yang tersimpan di dalam manager.

Cara kerjanya adalah dengan memeriksa setiap karakter dan membandingkan nilai attack-nya. Jika ditemukan karakter dengan nilai attack lebih tinggi, karakter tersebut akan menjadi kandidat karakter terkuat.

Apabila daftar karakter kosong, method akan mengembalikan nilai `null`.

Method ini menjaga konsep Encapsulation karena hanya mengembalikan satu objek `Character`, bukan mengekspos ArrayList asli yang dimiliki oleh `CharacterManager`.

Fitur ini dibuat agar pengguna dapat mengetahui karakter dengan serangan tertinggi tanpa harus mengakses dan mengolah daftar karakter secara langsung.

### Javadoc

Method `findStrongest()` dilengkapi dengan Javadoc sebagai dokumentasi fungsi:

```java
/**
 * Mencari karakter dengan nilai attack tertinggi.
 *
 * @return karakter dengan attack tertinggi,
 * atau null jika daftar karakter kosong.
 */
```

### Hasil Pengujian Analitik

Berdasarkan hasil pengujian, karakter dengan nilai attack tertinggi adalah **Gandalf**, dengan nilai attack sebesar 70.

## Screenshot Pengujian TP5

### 1. Pengujian CRUD

Screenshot berikut menunjukkan proses penambahan, pencarian, penghapusan, dan penampilan data karakter.

![alt text](Screenshot/output_tp5_crud.png)

### 2. Pengujian Analitik

Screenshot berikut menunjukkan hasil pengujian fitur analitik, termasuk pencarian karakter berdasarkan tipe, perhitungan rata-rata level, dan pencarian karakter terkuat.

![alt text](Screenshot/output_tp5_analisis.png)

### 3. Pengujian Encapsulation

Screenshot berikut menunjukkan pengujian konsep Encapsulation, termasuk penggunaan salinan daftar karakter dan pengujian object reference.

![alt text](Screenshot/output_tp5-encapsulation.png)

## Bagian D — Analisis dan Dokumentasi

Penjelasan dan analisis lebih lanjut mengenai implementasi Encapsulation, fitur analitik, serta hasil pengujian TP5/AP6 dapat dilihat melalui Google Docs berikut:

**Dokumen Google Docs:**

[JavaVisual_TP05_253303621208_Purnama_Sari](https://docs.google.com/document/d/1-k-7-nAIzhpG5JW5TEwGooEHd7kvjymp7viPu1fDLWo/edit?usp=sharing)

## Teknologi yang Digunakan

- Java
- Java Development Kit (JDK)
- Visual Studio Code
- Git
- GitHub

## Kesimpulan

Melalui pengerjaan TP5/AP6, saya telah menerapkan konsep Encapsulation pada class `CharacterManager` dengan membatasi akses langsung terhadap daftar karakter.

Selain itu, saya juga menambahkan fitur analitik `findStrongest()` untuk mencari karakter dengan nilai attack tertinggi. Pengujian menunjukkan bahwa fitur-fitur yang dibuat dapat berjalan sesuai dengan hasil yang diharapkan.

Dengan demikian, program Character Manager dapat mengelola data karakter dengan lebih terstruktur serta menerapkan konsep Object-Oriented Programming (OOP).