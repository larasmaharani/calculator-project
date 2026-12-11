# Calculator Project

Proyek kalkulator sederhana dan pengecekan kelulusan mahasiswa menggunakan bahasa pemrograman Java. Proyek ini dibuat sebagai bagian dari tugas Quality Assurance Bootcamp untuk mempraktikkan penggunaan Git dan GitHub serta dokumentasi proyek.

## Deskripsi Proyek

Proyek ini terdiri dari dua program utama:

- **Kalkulator** – Melakukan operasi aritmatika dasar, meliputi penjumlahan, pengurangan, perkalian, dan pembagian.
- **Pengecekan Kelulusan** – Memeriksa status kelulusan mahasiswa berdasarkan nilai yang dimasukkan.

## Tujuan

- Menerapkan konsep dasar pemrograman Java.
- Mempraktikkan penggunaan Git sebagai version control.
- Memahami alur kerja Git dan GitHub.
- Mengelola source code dan dokumentasi proyek.
- Mendokumentasikan hasil pengujian program.

## Tools dan Teknologi

| Tools | Keterangan |
|---|---|
| Java (JDK) | Bahasa pemrograman |
| IntelliJ IDEA | Lingkungan pengembangan program |
| Git | Version control |
| GitHub | Platform penyimpanan repository |

## Struktur Folder

```text
calculator-project/
├── docs/
│   └── hasil-pengujian.png
├── src/
│   └── main/
│       └── java/
│           ├── BaseCalculator.java
│           ├── Calculator.java
│           └── CekKelulusan.java
├── .gitignore
└── README.md
```

## Prasyarat

Pastikan perangkat sudah memiliki:
- Java Development Kit (JDK)
- Git
- IntelliJ IDEA atau editor Java lainnya

## Instalasi

Clone repository ke komputer lokal menggunakan perintah berikut:

```bash
git clone https://github.com/larasmaharani/calculator-project.git
cd calculator-project
```

## Konfigurasi

1. Buka folder proyek melalui IntelliJ IDEA.
2. Pilih menu **File → Project Structure**.
3. Pilih JDK yang sudah terinstal pada bagian **Project SDK**.
4. Pastikan folder `src/main/java` sudah ditandai sebagai **Sources Root**.

Proyek ini tidak memerlukan konfigurasi credential maupun dependency eksternal tambahan.

## Cara Menjalankan Program

### Melalui IntelliJ IDEA

Buka file Java yang ingin dijalankan, kemudian klik tombol **Run**:

- `Calculator.java`
- `CekKelulusan.java`

### Melalui Terminal

Kompilasi seluruh file Java:

```bash
javac -d out src/main/java/*.java
```

Jalankan program kalkulator:

```bash
java -cp out Calculator
```

Jalankan program pengecekan kelulusan:

```bash
java -cp out CekKelulusan
```

## Hasil Pengujian

### 1. Kalkulator

| Operasi | Input Pengujian | Hasil |
|---|---|---|
| Penjumlahan | 10 + 5, 100 + 50, -10 + 5 | 15, 150, -5 |
| Pengurangan | 10 - 5, 100 - 50, -10 - 5 | 5, 50, -15 |
| Perkalian | 5 × 10, 12 × 0 | 50, 0 |
| Pembagian | 10 / 5, 12 / 3 | 2, 4 |

### 2. Pengecekan Kelulusan

| Nilai | Hasil |
|---:|---|
| 20 | Tidak Lulus |
| 70 | Lulus |
| 90 | Lulus |
| 100 | Lulus |
| 150 | Tidak valid |

## Dokumentasi Pengujian

Dokumentasi lengkap hasil pengujian proyek dapat dilihat melalui tautan berikut:

📄 [Lihat Laporan Hasil Pengujian](https://docs.google.com/document/d/1Fss1kWXeHp6wrY7hxxiOc77X1DGbza46yFCJK6dar5k/edit?usp=sharing)