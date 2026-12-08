package kamusmini;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

/**
 * Kelas Kamus menyimpan pasangan kata Inggris -> Indonesia
 * menggunakan java.util.HashMap.
 *
 * Key   : kata dalam bahasa Inggris (huruf kecil)
 * Value : arti kata dalam bahasa Indonesia
 */
public class Kamus {

    private final HashMap<String, String> data = new HashMap<>();

    public Kamus() {
        isiData();
    }

    /**
     * Mencari arti sebuah kata.
     *
     * @param kata kata bahasa Inggris yang dicari
     * @return arti kata dalam bahasa Indonesia
     * @throws IllegalArgumentException     jika input kosong
     * @throws KataTidakDitemukanException  jika data.get(k) bernilai null
     */
    public String cari(String kata) throws KataTidakDitemukanException {
        if (kata == null || kata.trim().isEmpty()) {
            throw new IllegalArgumentException("Silakan masukkan kata terlebih dahulu");
        }

        String key = kata.trim().toLowerCase();
        String arti = data.get(key);

        if (arti == null) {
            throw new KataTidakDitemukanException(key);
        }
        return arti;
    }

    /** Jumlah kosakata yang tersimpan di kamus. */
    public int jumlahKata() {
        return data.size();
    }

    /** Semua kata (key) dalam urutan abjad, untuk ditampilkan di daftar. */
    public List<String> semuaKata() {
        List<String> daftar = new ArrayList<>(data.keySet());
        Collections.sort(daftar);
        return daftar;
    }

    private void tambah(String inggris, String indonesia) {
        data.put(inggris.toLowerCase(), indonesia);
    }

    /** Mengisi kamus dengan 120 kosakata Inggris -> Indonesia. */
    private void isiData() {
        // Kata benda umum
        tambah("apple", "apel");
        tambah("book", "buku");
        tambah("car", "mobil");
        tambah("cat", "kucing");
        tambah("dog", "anjing");
        tambah("house", "rumah");
        tambah("water", "air");
        tambah("food", "makanan");
        tambah("school", "sekolah");
        tambah("teacher", "guru");
        tambah("student", "siswa / mahasiswa");
        tambah("friend", "teman");
        tambah("family", "keluarga");
        tambah("mother", "ibu");
        tambah("father", "ayah");
        tambah("brother", "saudara laki-laki");
        tambah("sister", "saudara perempuan");
        tambah("child", "anak");
        tambah("table", "meja");
        tambah("chair", "kursi");
        tambah("door", "pintu");
        tambah("window", "jendela");
        tambah("pen", "pulpen");
        tambah("pencil", "pensil");
        tambah("bag", "tas");
        tambah("shoe", "sepatu");
        tambah("shirt", "kemeja / baju");
        tambah("money", "uang");
        tambah("city", "kota");
        tambah("village", "desa");
        tambah("country", "negara");
        tambah("road", "jalan");
        tambah("market", "pasar");
        tambah("hospital", "rumah sakit");
        tambah("office", "kantor");
        tambah("computer", "komputer");
        tambah("phone", "telepon");
        tambah("rice", "nasi / beras");
        tambah("bread", "roti");
        tambah("egg", "telur");
        tambah("milk", "susu");
        tambah("fish", "ikan");
        tambah("chicken", "ayam");
        tambah("tree", "pohon");
        tambah("flower", "bunga");
        tambah("river", "sungai");
        tambah("mountain", "gunung");
        tambah("sea", "laut");
        tambah("sky", "langit");
        tambah("sun", "matahari");
        tambah("moon", "bulan");
        tambah("star", "bintang");
        tambah("rain", "hujan");
        tambah("wind", "angin");
        tambah("fire", "api");
        tambah("time", "waktu");
        tambah("day", "hari");
        tambah("night", "malam");
        tambah("morning", "pagi");
        tambah("year", "tahun");
        tambah("week", "minggu (pekan)");
        tambah("hand", "tangan");
        tambah("head", "kepala");
        tambah("eye", "mata");
        tambah("heart", "hati / jantung");
        tambah("love", "cinta");
        tambah("dream", "mimpi");
        tambah("job", "pekerjaan");
        tambah("game", "permainan");
        tambah("music", "musik");

        // Kata kerja
        tambah("eat", "makan");
        tambah("drink", "minum");
        tambah("sleep", "tidur");
        tambah("run", "berlari");
        tambah("walk", "berjalan");
        tambah("read", "membaca");
        tambah("write", "menulis");
        tambah("speak", "berbicara");
        tambah("listen", "mendengarkan");
        tambah("see", "melihat");
        tambah("buy", "membeli");
        tambah("sell", "menjual");
        tambah("study", "belajar");
        tambah("work", "bekerja");
        tambah("play", "bermain");
        tambah("sing", "bernyanyi");
        tambah("cook", "memasak");
        tambah("open", "membuka");
        tambah("close", "menutup");
        tambah("give", "memberi");
        tambah("take", "mengambil");
        tambah("help", "membantu");
        tambah("learn", "mempelajari");
        tambah("think", "berpikir");
        tambah("know", "mengetahui");
        tambah("swim", "berenang");
        tambah("fly", "terbang");
        tambah("search", "mencari");
        tambah("find", "menemukan");
        tambah("wait", "menunggu");

        // Kata sifat
        tambah("big", "besar");
        tambah("small", "kecil");
        tambah("beautiful", "cantik / indah");
        tambah("happy", "senang / bahagia");
        tambah("sad", "sedih");
        tambah("good", "baik / bagus");
        tambah("bad", "buruk / jelek");
        tambah("hot", "panas");
        tambah("cold", "dingin");
        tambah("new", "baru");
        tambah("old", "tua / lama");
        tambah("fast", "cepat");
        tambah("slow", "lambat");
        tambah("strong", "kuat");
        tambah("weak", "lemah");
        tambah("smart", "pintar");
        tambah("rich", "kaya");
        tambah("poor", "miskin");
        tambah("clean", "bersih");
        tambah("dirty", "kotor");
    }
}
