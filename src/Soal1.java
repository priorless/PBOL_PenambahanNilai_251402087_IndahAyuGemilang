// Scanner dipakai buat baca input dari keyboard
import java.util.Scanner;

// Program kasir sederhana buat warung kopi Bu Sari
public class Soal1 {

    // Harga kopi per gelas, dibikin konstanta biar gampang diganti kalau harganya naik
    static final int HARGA_KOPI = 5000;
    // Harga teh per gelas, sama kayak kopi dibikin konstanta juga
    static final int HARGA_TEH = 3000;
    // Batas belanja minimal supaya pembeli dapet diskon
    static final int MIN_DISKON = 50000;

    // Method bantu buat minta angka, sekalian ngecek inputnya bener atau nggak
    static int inputJumlah(Scanner input, String label) {
        // Diulang terus sampai user masukin angka yang valid
        while (true) {
            // Tampilin label dulu biar user tau lagi ngisi apa
            System.out.print(label);
            // Cek dulu yang diketik itu angka bulat atau bukan
            if (input.hasNextInt()) {
                // Kalau angka, langsung diambil nilainya
                int jumlah = input.nextInt();
                // Jumlah gelas nggak mungkin minus, jadi minimal 0
                if (jumlah >= 0) {
                    // Angkanya aman, balikin ke main
                    return jumlah;
                }
                // Kalau minus kasih tau user biar ngulang
                System.out.println("Jumlah nggak boleh minus, coba lagi ya.");
            } else {
                // Buang input yang bukan angka supaya nggak bikin looping terus
                input.next();
                // Kasih tau user kalau yang diketik bukan angka
                System.out.println("Masukin angka aja ya.");
            }
        }
    }

    // Program mulai jalan dari sini
    public static void main(String[] args) {
        // Bikin objek Scanner buat ambil input
        Scanner input = new Scanner(System.in);

        // Minta jumlah kopi yang dibeli
        int jumlahKopi = inputJumlah(input, "Jumlah kopi : ");
        // Minta jumlah teh yang dibeli
        int jumlahTeh = inputJumlah(input, "Jumlah teh  : ");

        // Total harga = harga kopi dikali jumlahnya ditambah harga teh dikali jumlahnya
        int totalHarga = (HARGA_KOPI * jumlahKopi) + (HARGA_TEH * jumlahTeh);

        // Awalnya diskon 0, nanti diisi kalau belanjanya memenuhi syarat
        int diskon = 0;
        // Kalau total udah nyampe 50 ribu, pembeli dapet diskon 10%
        if (totalHarga >= MIN_DISKON) {
            // Diskon 10% dihitung dari total harga
            diskon = totalHarga * 10 / 100;
        }

        // Yang harus dibayar adalah total harga dikurangi diskon
        int totalBayar = totalHarga - diskon;

        // Menampilkan total harga sebelum diskon
        System.out.println("Total harga : Rp" + totalHarga);
        // Menampilkan berapa potongan diskonnya
        System.out.println("Diskon      : Rp" + diskon);
        // Menampilkan jumlah akhir yang dibayar pembeli
        System.out.println("Total bayar : Rp" + totalBayar);

        // Scanner ditutup karena udah nggak dipakai lagi
        input.close();
    }
}
