# Kamus Mini (Inggris → Indonesia)

Aplikasi kamus sederhana berbasis **GUI Java (Swing)** untuk menerjemahkan kata bahasa Inggris ke bahasa Indonesia. Data kosakata disimpan memakai **`java.util.HashMap`** dan berisi **120 kosakata**.

## Anggota Kelompok

|No|Nama|NIM|
|-|-|-|
|1|Putri Nabilah|202510370110285|
|2|Chelfani Asyeni Putri|202510370110308|

## Spesifikasi yang Dipenuhi

|Spesifikasi|Implementasi|
|-|-|
|Aplikasi GUI Java interaktif|Java Swing (`JFrame`, `JTextField`, `JButton`, `JList`, `JOptionPane`) di `KamusGUI.java`|
|Menggunakan `java.util.HashMap`|`HashMap<String, String>` di `Kamus.java` (key = kata Inggris, value = arti Indonesia)|
|Minimal 100 kosakata|120 kosakata (kata benda, kata kerja, kata sifat)|
|Mencari arti kata lewat input GUI|Kolom input + tombol **Cari** / tombol **Enter**|
|Exception jika `get(k)` bernilai `null`|Melempar `KataTidakDitemukanException`, lalu GUI menampilkan peringatan **"Kata tidak ada di kamus"**|

## Struktur Project

```
kamus-mini/
├── src/kamusmini/
│   ├── Main.java                         # titik masuk program
│   ├── Kamus.java                        # data HashMap + method cari()
│   ├── KamusGUI.java                     # tampilan GUI (Swing)
│   └── KataTidakDitemukanException.java  # exception khusus
├── screenshots/                          # gambar untuk dokumentasi
└── README.md
```

## Cara Menjalankan

Butuh **JDK 8 atau lebih baru**.

```bash
# dari folder kamus-mini
javac -d out src/kamusmini/\*.java
java -cp out kamusmini.Main
```

Bisa juga dibuka di NetBeans / IntelliJ / VS Code: jadikan folder `src` sebagai source root, lalu jalankan `kamusmini.Main`.

## Fitur dan Screenshot

### 1\. Tampilan Awal

Saat dibuka, aplikasi menampilkan kolom input, tombol **Cari** dan **Reset**, kartu hasil, serta **Daftar Kata** berisi seluruh 120 kosakata yang diurutkan sesuai abjad. Jumlah kosakata tampil di header dan di status bar.

\[Tampilan awal](screenshots/01-tampilan-awal.png)

### 2\. Mencari Arti Kata

User mengetik kata bahasa Inggris lalu menekan tombol **Cari** atau **Enter**. Arti kata tampil di kartu hasil. Pencarian **tidak membedakan huruf besar/kecil** dan spasi di awal/akhir diabaikan, jadi `Book`, `BOOK`, dan `book` tetap ditemukan.

\[Kata ditemukan](screenshots/02-kata-ditemukan.png)

### 3\. Filter Daftar Kata Otomatis

Saat user mengetik, **Daftar Kata** di sebelah kanan langsung tersaring sesuai huruf awal yang diketik (contoh: `ha` → `hand`, `happy`). User juga bisa **mengklik kata** di daftar untuk langsung melihat artinya.

\[Filter daftar kata](screenshots/03-filter-daftar.png)

### 4\. Penanganan Exception: Kata Tidak Ada di Kamus

Jika kata yang dicari tidak ada, `HashMap.get(k)` mengembalikan `null`. Method `cari()` lalu melempar `KataTidakDitemukanException`. Exception ini ditangkap oleh GUI dengan `try-catch` dan ditampilkan sebagai peringatan **"Kata tidak ada di kamus"**.

\[Kata tidak ditemukan](screenshots/04-kata-tidak-ditemukan.png)

Potongan kode di `Kamus.java`:

```java
public String cari(String kata) throws KataTidakDitemukanException {
    if (kata == null || kata.trim().isEmpty()) {
        throw new IllegalArgumentException("Silakan masukkan kata terlebih dahulu");
    }

    String key = kata.trim().toLowerCase();
    String arti = data.get(key);          // HashMap.get(k)

    if (arti == null) {                   // kata tidak ada
        throw new KataTidakDitemukanException(key);
    }
    return arti;
}
```

Potongan kode di `KamusGUI.java`:

```java
try {
    String arti = kamus.cari(kata);
    labelArti.setText(arti);
} catch (KataTidakDitemukanException ex) {
    JOptionPane.showMessageDialog(this,
            ex.getMessage(),              // "Kata tidak ada di kamus"
            "Peringatan",
            JOptionPane.WARNING\_MESSAGE);
}
```

### 5\. Validasi Input Kosong

Jika tombol **Cari** ditekan saat input masih kosong (atau hanya berisi spasi), aplikasi menampilkan pesan *"Silakan masukkan kata terlebih dahulu"* (ditangani lewat `IllegalArgumentException`).

\[Input kosong](screenshots/05-input-kosong.png)

### 6\. Tombol Reset

Tombol **Reset** mengosongkan input, mengembalikan kartu hasil ke kondisi awal, dan menampilkan lagi seluruh daftar kata.

## Penjelasan Kelas

* **`Kamus`**: menyimpan data di `HashMap<String, String>`. Method `cari()` memakai `get(k)` dan melempar exception bila hasilnya `null`. Ada juga `jumlahKata()` (memakai `size()`) dan `semuaKata()` (memakai `keySet()`).
* **`KataTidakDitemukanException`**: exception khusus (turunan `Exception`) dengan pesan `"Kata tidak ada di kamus"`.
* **`KamusGUI`**: tampilan Swing beserta event handler tombol, Enter, filter daftar, dan klik daftar.
* **`Main`**: menjalankan GUI di Event Dispatch Thread memakai `SwingUtilities.invokeLater`.

