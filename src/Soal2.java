// Program buat ngitung hasil 5 kuis praktikum Andi
public class Soal2 {

    // Program mulai jalan dari sini
    public static void main(String[] args) {
        // Nilai kuis Andi disimpan di array biar gampang diolah pakai for
        int[] nilaiKuis = {70, 85, 90, 60, 75};

        // Wadah buat nampung jumlah semua nilai, mulai dari 0
        int total = 0;
        // Nilai tertinggi dimisalkan nilai pertama dulu, nanti dibandingkan sama yang lain
        int tertinggi = nilaiKuis[0];
        // Nilai terendah juga dimisalkan nilai pertama dulu
        int terendah = nilaiKuis[0];

        // Perulangan buat ngecek satu per satu nilai di dalam array
        for (int i = 0; i < nilaiKuis.length; i++) {
            // Nilai yang lagi dicek ditambahin ke total
            total += nilaiKuis[i];

            // Kalau nilai sekarang lebih besar, berarti ini jadi nilai tertinggi yang baru
            if (nilaiKuis[i] > tertinggi) {
                // Simpan nilai tertinggi yang baru
                tertinggi = nilaiKuis[i];
            }

            // Kalau nilai sekarang lebih kecil, berarti ini jadi nilai terendah yang baru
            if (nilaiKuis[i] < terendah) {
                // Simpan nilai terendah yang baru
                terendah = nilaiKuis[i];
            }
        }

        // Rata-rata = total dibagi banyaknya kuis, pakai double biar ada komanya
        double rataRata = (double) total / nilaiKuis.length;

        // Status defaultnya Remedial
        String status = "Remedial";
        // Kalau rata-ratanya minimal 70, statusnya diganti jadi Lulus
        if (rataRata >= 70) {
            // Andi dinyatakan lulus
            status = "Lulus";
        }

        // menampilkan rata-rata nilai kuis
        System.out.println("Rata-rata      : " + rataRata);
        // menampilkan nilai paling tinggi
        System.out.println("Nilai tertinggi: " + tertinggi);
        // menampilkan nilai paling rendah
        System.out.println("Nilai terendah : " + terendah);
        // menampilkan status kelulusan Andi
        System.out.println("Status         : " + status);
    }
}
