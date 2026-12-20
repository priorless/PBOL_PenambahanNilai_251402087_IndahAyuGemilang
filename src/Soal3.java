// Program buat ngitung biaya parkir motor di kampus
public class Soal3 {

    // Tarif jam pertama
    static final int TARIF_JAM_PERTAMA = 3000;
    // Tarif tiap jam setelah jam pertama
    static final int TARIF_JAM_BERIKUTNYA = 2000;
    // Biaya paling mahal dalam sehari
    static final int BIAYA_MAKSIMAL = 15000;

    // Method buat ngitung biaya parkir berdasarkan lama parkir (jam)
    static int hitungBiaya(int jam) {
        // Kalau jamnya 0 atau minus berarti nggak valid, jadi biayanya 0
        if (jam <= 0) {
            // Langsung balikin 0
            return 0;
        }

        // Jam pertama kena 3000, sisanya (jam - 1) dikali 2000
        int biaya = TARIF_JAM_PERTAMA + (jam - 1) * TARIF_JAM_BERIKUTNYA;

        // Kalau biayanya lewat batas maksimal, dipotong jadi 15000 aja
        if (biaya > BIAYA_MAKSIMAL) {
            // Biaya disamain dengan batas maksimal
            biaya = BIAYA_MAKSIMAL;
        }

        // Balikin hasil biaya parkir ke yang manggil method ini
        return biaya;
    }

    // Program mulai jalan dari sini
    public static void main(String[] args) {
        // Lama parkir tiap motor disimpan di array biar bisa dipanggil pakai perulangan
        int[] lamaParkir = {1, 4, 10};
        // Wadah buat total pendapatan, mulai dari 0
        int totalPendapatan = 0;

        // Perulangan buat ngitung biaya tiap motor satu per satu
        for (int i = 0; i < lamaParkir.length; i++) {
            // Method hitungBiaya dipanggil dengan jam yang beda-beda sesuai motornya
            int biaya = hitungBiaya(lamaParkir[i]);
            // Biaya motor ini ditambahin ke total pendapatan
            totalPendapatan += biaya;
            // Tampilin biaya parkir motor ini, nomor motor dimulai dari 1
            System.out.println("Motor " + (i + 1) + " (" + lamaParkir[i] + " jam) : Rp" + biaya);
        }

        // Tampilin total pendapatan Pak Joko dari ketiga motor
        System.out.println("Total pendapatan : Rp" + totalPendapatan);
    }
}
