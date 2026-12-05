# Kamus Mini

Tugas Kuliah Struktur Data (HashMap) Program Studi Informatika, Universitas Muhammadiyah Malang

Aplikasi kamus **Inggris → Indonesia** berbasis desktop yang dibuat dengan **Java Swing**. Kosakata disimpan dalam `java.util.HashMap` (berisi 190 kosakata). Pencarian memakai `get(k)` sehingga berjalan dengan kompleksitas rata-rata **O(1)**.

## Anggota Kelompok Tugas

| No | Nama | NIM |
|----|------|-----|
| 1 | Muhammad Zaki Ahnaf | 192 |
| 2 | Fahri Irfansyah | 209 |

## Daftar Isi
- [Anggota Kelompok Tugas](#anggota-kelompok-tugas)
- [Fitur](#fitur)
- [Tampilan Aplikasi](#tampilan-aplikasi)
- [Struktur Project](#struktur-project)
- [Cara Menjalankan](#cara-menjalankan)
- [Cara Menambah Kosakata](#cara-menambah-kosakata)
- [Teknologi](#teknologi)

---

## Fitur

| No | Fitur | Penjelasan |
|----|-------|------------|
| 1 | Terjemahan Inggris → Indonesia | Pengguna mengetik kata bahasa Inggris, lalu aplikasi menampilkan artinya dalam bahasa Indonesia. |
| 2 | Autocomplete / rekomendasi kata | Saat mengetik, muncul daftar saran kata yang diawali huruf yang sama beserta artinya (maksimal 8 saran, urut abjad). Saran bisa diklik untuk langsung menerjemahkan. |
| 3 | Pencarian dengan tombol atau Enter | Terjemahan bisa dijalankan dengan tombol **TERJEMAHKAN** atau menekan tombol **Enter**. |
| 4 | Tidak membedakan huruf besar/kecil | Input `Apple`, `APPLE`, dan `apple` menghasilkan arti yang sama. Spasi di awal dan akhir juga diabaikan. |
| 5 | Tombol Reset | Menghapus input dan mengembalikan tampilan hasil ke kondisi awal. |
| 6 | Validasi input | Jika kolom kosong atau kata tidak ada di kamus, aplikasi menampilkan pesan peringatan. |
| 7 | Penghitung kosakata | Menampilkan total kosakata yang tersedia (saat ini **190 kata**). |

---

## Tampilan Aplikasi

### 1. Tampilan awal
Saat aplikasi dibuka, tersedia kolom input, tombol **TERJEMAHKAN** dan **RESET**, panel hasil, serta jumlah total kosakata.

![Tampilan awal](screenshots/01-tampilan-awal.png)

### 2. Autocomplete
Ketika pengguna mengetik `ap`, aplikasi menampilkan saran kata yang diawali `ap` beserta artinya.

![Autocomplete](screenshots/02-autocomplete.png)

### 3. Hasil terjemahan ditemukan
Setelah mencari kata `apple`, arti **Apel** tampil pada panel hasil, disertai keterangan status.

![Hasil ditemukan](screenshots/03-hasil-ditemukan.png)

### 4. Kata tidak ditemukan
Jika kata tidak ada di kamus (contoh: `xyz`), muncul dialog peringatan dan panel hasil menampilkan pesan "Kata tidak ditemukan".

![Kata tidak ditemukan](screenshots/04-kata-tidak-ditemukan.png)

### 5. Input kosong
Jika tombol **TERJEMAHKAN** ditekan saat kolom kosong, aplikasi meminta pengguna memasukkan kata terlebih dahulu.

![Input kosong](screenshots/05-input-kosong.png)

---

## Struktur Project

```
Kamus-Mini/
├── src/
│   ├── KamusMini.java    # Entry point (main), mengatur tampilan dan membuka jendela
│   ├── KamusFrame.java   # Antarmuka pengguna (GUI Swing) dan logika interaksi
│   └── KamusData.java    # Data kosakata (HashMap), pencarian arti, dan saran kata
├── screenshots/          # Gambar untuk dokumentasi
└── README.md
```

### Peran tiap kelas
- **`KamusMini`** : menjalankan aplikasi pada thread Swing (`SwingUtilities.invokeLater`).
- **`KamusFrame`** : membangun tampilan (header, input, tombol, panel hasil) dan menangani aksi pengguna.
- **`KamusData`** : menyimpan pasangan kata di `HashMap<String, String>`. Method utamanya:
  - `cariArti(String kata)` : mengembalikan arti kata, atau `null` jika tidak ada.
  - `getSuggestions(String prefix)` : mengembalikan maksimal 8 kata yang diawali `prefix`.
  - `jumlahKata()` : mengembalikan jumlah kosakata.

---

## Cara Menjalankan

**Prasyarat:** JDK 11 atau lebih baru.

```bash
# 1. Clone repository
git clone https://github.com/fahriirwansah73-arch/Kamus-Mini.git
cd Kamus-Mini

# 2. Kompilasi
mkdir -p out
javac -d out src/*.java

# 3. Jalankan
java -cp out KamusMini
```

Project juga bisa dibuka langsung di **IntelliJ IDEA**, lalu jalankan `KamusMini.java`.

---

## Cara Menambah Kosakata

Buka `src/KamusData.java`, lalu tambahkan pasangan `{"kata inggris", "arti indonesia"}` pada array `data` di method `isiKamus()`:

```java
{"cat", "Kucing"},
{"school", "Sekolah"},
```

---

## Teknologi

- Bahasa: **Java**
- GUI: **Java Swing**
- Struktur data: **HashMap**
