package fixit;

/** skor = tingkat(1-5) x 10 + bobot jenis(1-5) x 8 + lama menunggu (maks 10 hari) */
public class PriorityCalculator {
    public static final String[] TINGKAT = {
        "1 - Sangat Ringan", "2 - Ringan", "3 - Sedang",
        "4 - Berat", "5 - Sangat Berat/Berbahaya"
    };

    public static int hitung(int tingkat, int bobot, long hariMenunggu) {
        return tingkat * 10 + bobot * 8 + (int) Math.min(Math.max(hariMenunggu, 0), 10);
    }

    public static String kategori(int skor) {
        if (skor >= 80) return "KRITIS";
        if (skor >= 60) return "TINGGI";
        if (skor >= 40) return "SEDANG";
        return "RENDAH";
    }
}