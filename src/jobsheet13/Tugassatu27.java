package jobsheet13;

import java.util.Scanner;


import java.util.Scanner;

public class Tugassatu27 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[][] nilai = new int[10][6];
        int[] jmlPert = new int[6];
        int total = 0;

        // A. Input data survei
        for (int i = 0; i < nilai.length; i++) {
            System.out.println("Responden ke-" + (i + 1));

            for (int j = 0; j < nilai[i].length; j++) {
                System.out.print("Pertanyaan ke-" + (j + 1) + ": ");
                nilai[i][j] = sc.nextInt();

                while (nilai[i][j] < 1 || nilai[i][j] > 5) {
                    System.out.print("Masukkan nilai 1-5: ");
                    nilai[i][j] = sc.nextInt();
                }
            }
        }

        // B. Menghitung rata-rata setiap responden
        for (int i = 0; i < nilai.length; i++) {
            int sum = 0;

            for (int j = 0; j < nilai[i].length; j++) {
                sum = sum + nilai[i][j];
                jmlPert[j] += nilai[i][j];
            }

            System.out.println("Rata-rata responden ke-" + (i + 1)
                    + ": " + (double) sum / 6);

            total = total + sum;
        }

        // C. Menghitung rata-rata setiap pertanyaan
        System.out.println("\nRata-rata setiap pertanyaan:");

        for (int j = 0; j < jmlPert.length; j++) {
            System.out.println("Pertanyaan ke-" + (j + 1)
                    + ": " + (double) jmlPert[j] / 10);
        }

        // D. Menghitung rata-rata keseluruhan
        System.out.println("\nRata-rata keseluruhan: "
                + (double) total / 60);

        sc.close();
    }
}

