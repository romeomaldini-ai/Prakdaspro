package jobsheet14;


import java.util.Scanner;

public class fcsatu27 {

    static Scanner input = new Scanner(System.in);

    // Function menghitung rata-rata kecepatan
    static double hitungRataRata(int[] hasilUji, int jumlahGagal) {
        double total = 0;
        int jumlahBerhasil = 0;

        for (int i = 0; i < 5; i++) {
            if (hasilUji[i] != 0) {
                total = total + hasilUji[i];
                jumlahBerhasil++;
            }
        }

        if (jumlahBerhasil == 0) {
            return 0;
        }

        return total / jumlahBerhasil;
    }

    // Function menentukan status internet
    static String tentukanStatus(double rataRata) {
        String status;

        if (rataRata >= 20) {
            status = "LAYAK";
        } else {
            status = "TIDAK LAYAK";
        }

        return status;
    }

    public static void main(String[] args) {

        int[] hasilUji = new int[5];

        int jumlahGagal = 0;
        double rataRata;
        String status;

        // Input 5 hasil pengujian
        for (int i = 0; i < 5; i++) {
            System.out.print("Masukkan hasil uji ke-" + (i + 1) + ": ");
            hasilUji[i] = input.nextInt();

            if (hasilUji[i] == 0) {
                jumlahGagal++;
            }
        }

        // Memanggil function
        rataRata = hitungRataRata(hasilUji, jumlahGagal);
        status = tentukanStatus(rataRata);

        // Menampilkan hasil
        System.out.println("\n===== HASIL EVALUASI INTERNET =====");
        System.out.println("Jumlah uji gagal : " + jumlahGagal);
        System.out.println("Rata-rata        : " + rataRata);
        System.out.println("Status           : " + status);

        input.close();
    }
}

