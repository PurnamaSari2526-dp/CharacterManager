# TP5 — Character Manager (Java Visual SIH-6406)

## 1. Deskripsi TP5

Pada TP5, project Character Manager dikembangkan dengan menambahkan pengelolaan data karakter menggunakan class `CharacterManager`. Pengembangan ini menerapkan konsep Object-Oriented Programming, seperti Encapsulation, pengelolaan objek, pencarian karakter, penghapusan karakter, dan analisis data karakter.

## 2. Fitur yang Dikembangkan

Fitur yang tersedia pada TP5:

- Menambahkan karakter menggunakan `addCharacter()`.
- Mencari karakter berdasarkan nama menggunakan `findByName()`.
- Menghapus karakter menggunakan `removeCharacter()`.
- Menghitung jumlah karakter menggunakan `getTotalCharacters()`.
- Menampilkan seluruh karakter menggunakan `getAllCharacters()`.
- Menghitung rata-rata level menggunakan `getAverageLevel()`.
- Mencari karakter berdasarkan tipe menggunakan `findByType()`.
- Menghitung total karakter yang pernah ditambahkan menggunakan `getTotalCharacterCreated()`.
- Menolak penambahan karakter duplikat.
- Mengembalikan salinan daftar karakter agar daftar asli tidak dapat diubah melalui hasil pemanggilan `getAllCharacters()`.

## 3. Bagian C — Fitur Analitik Rancangan Sendiri

### Method findStrongest()

Saya menambahkan method `findStrongest()` pada class `CharacterManager`. Method ini digunakan untuk mencari karakter dengan nilai attack tertinggi dari seluruh karakter yang tersimpan.

Proses pencarian dilakukan dengan membandingkan nilai attack setiap karakter. Karakter dengan nilai attack paling tinggi akan dikembalikan sebagai hasil pencarian.

Method ini menjaga Encapsulation karena hanya mengembalikan satu objek `Character`, bukan ArrayList asli milik CharacterManager. Jika daftar karakter kosong, method akan mengembalikan `null`.

Fitur ini bermanfaat untuk mengetahui karakter terkuat berdasarkan nilai attack tanpa harus membandingkan data karakter secara manual.

### Screenshot Hasil Analisis

![alt text](Screenshot/output_tp5_analisis.png)

### Screenshot Pengujian Encapsulation

![alt text](Screenshot/output_tp5-encapsulation.png)

### Screenshot Pengelolaan Karakter

![alt text](Screenshot/output_tp5_crud.png)

## 4. Dokumentasi Javadoc

Class `CharacterManager` dilengkapi dokumentasi Javadoc untuk menjelaskan fungsi class dan method yang digunakan dalam pengelolaan karakter. Dokumentasi ini membantu memahami tujuan, parameter, dan nilai yang dikembalikan oleh setiap method.

## 5. Kesimpulan TP5

Melalui TP5, saya mempelajari pengelolaan kumpulan objek menggunakan ArrayList serta penerapan Encapsulation dalam class `CharacterManager`.

Saya juga mengembangkan fitur analitik `findStrongest()` untuk mencari karakter dengan attack tertinggi. Selain itu, saya memahami pentingnya dokumentasi Javadoc dan pengujian untuk memastikan fitur program berjalan sesuai kebutuhan.

## 6. Link Google Docs — Bagian D TP5

**Google Docs Bagian D TP5:**

[JavaVisual_TP05_253303621208_Purnama_Sari](https://docs.google.com/document/d/1-k-7-nAIzhpG5JW5TEwGooEHd7kvjymp7viPu1fDLWo/edit?usp=sharing)