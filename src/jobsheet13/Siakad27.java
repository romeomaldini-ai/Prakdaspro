
package jobsheet13;

import java.util.Scanner;

public class Siakad27 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan jumlah mahasiswa: ");
        int jumlahMhs = sc.nextInt();

        System.out.print("Masukkan jumlah mata kuliah: ");
        int jumlahMK = sc.nextInt();

        int[][] nilai = new int[jumlahMhs][jumlahMK];

        for (int i = 0; i < nilai.length; i++) {
            System.out.println("Input nilai mahasiswa ke-" + (i + 1));
            double totalPerSiswa = 0;

            for (int j = 0; j < nilai[i].length; j++) {
                System.out.print("Nilai mata kuliah " + (j + 1) + ": ");
                nilai[i][j] = sc.nextInt();

                totalPerSiswa += nilai[i][j];
            }

            System.out.println("Nilai rata-rata: " +
                    totalPerSiswa / nilai[i].length);
        }

        sc.close();
    }
}