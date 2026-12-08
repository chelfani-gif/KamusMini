package kamusmini;

/**
 * Exception khusus yang dilempar ketika kata yang dicari
 * tidak ada di dalam kamus (hasil HashMap.get(k) bernilai null).
 */
public class KataTidakDitemukanException extends Exception {

    private final String kata;

    public KataTidakDitemukanException(String kata) {
        super("Kata tidak ada di kamus");
        this.kata = kata;
    }

    /** Kata yang dicari user tetapi tidak ditemukan. */
    public String getKata() {
        return kata;
    }
}
