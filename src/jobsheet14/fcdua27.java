
package jobsheet14;

import java.util.Scanner;

public class fcdua27 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Preparation (deklarasi variabel)
        int n, i, j, total, terbanyak, hariMax;
        String[] nama;
        String status;
        int[][] jam;
        int[] totalHari;

        System.out.print("Jumlah pegawai: ");
        n = sc.nextInt();
        sc.nextLine(); // buang enter sisa dari nextInt

        nama = new String[n];
        jam = new int[n][5];
        totalHari = new int[5];

        // Bagian input
        for (i = 0; i < n; i++) {
            System.out.print("Nama pegawai ke-" + (i + 1) + ": ");
            nama[i] = sc.nextLine();

            for (j = 0; j < 5; j++) {
                System.out.print("Jam kerja hari ke-" + (j + 1) + ": ");
                jam[i][j] = sc.nextInt();

                // Validasi: ulangi sampai jam bernilai 0 sampai 12
                while (jam[i][j] < 0 || jam[i][j] > 12) {
                    System.out.println("Jam tidak valid, ulangi!");
                    System.out.print("Jam kerja hari ke-" + (j + 1) + ": ");
                    jam[i][j] = sc.nextInt();
                }
            }
            sc.nextLine(); // buang enter sebelum input nama berikutnya
        }

        // Bagian proses dan output per pegawai
        System.out.println();
        for (i = 0; i < n; i++) {
            total = 0;
            for (j = 0; j < 5; j++) {
                total = total + jam[i][j];
                totalHari[j] = totalHari[j] + jam[i][j];
            }

            terbanyak = cariJamTerbanyak(jam[i]);
            status = tentukanStatusLembur(total);

            System.out.println("Nama            : " + nama[i]);
            System.out.println("Jam terbanyak   : " + terbanyak);
            System.out.println("Total jam kerja : " + total);
            System.out.println("Status          : " + status);
            System.out.println();
        }

        // Total per hari dan hari tertinggi
        hariMax = 0;
        for (j = 0; j < 5; j++) {
            System.out.println("Total jam hari ke-" + (j + 1) + ": " + totalHari[j]);
            if (totalHari[j] > totalHari[hariMax]) {
                hariMax = j;
            }
        }
        System.out.println("Hari dengan total jam tertinggi: hari ke-" + (hariMax + 1));

        sc.close();
    }

    // Mengembalikan jam kerja terbanyak dalam sehari milik satu pegawai
    static int cariJamTerbanyak(int[] jamPegawai) {
        int max = jamPegawai[0];
        for (int i = 1; i < jamPegawai.length; i++) {
            if (jamPegawai[i] > max) {
                max = jamPegawai[i];
            }
        }
        return max;
    }

    // Mengembalikan status LEMBUR atau TIDAK LEMBUR dari total jam kerja
    static String tentukanStatusLembur(int total) {
        String status;
        if (total > 40) {
            status = "LEMBUR";
        } else {
            status = "TIDAK LEMBUR";
        }
        return status;
    }
}