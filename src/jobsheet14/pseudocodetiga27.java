package jobsheet14;


import java.util.Scanner;

public class pseudocodetiga27 {

    static Scanner input = new Scanner(System.in);

    // Function untuk menghitung nilai akhir
    static double hitungNilaiAkhir(double kuis, double uts, double uas, double rataTugas) {
        double na;

        na = 0.35 * kuis + 0.15 * uts
             + 0.30 * uas + 0.20 * rataTugas;

        return na;
    }

    // Function untuk menentukan status kelulusan
    static String tentukanStatus(double na) {
        String status;

        if (na > 50) {
            status = "LULUS";
        } else {
            status = "TIDAK LULUS";
        }

        return status;
    }

    public static void main(String[] args) {

        String nama, status;
        double kuis, uts, uas, nilaiTugas;
        double totalTugas, rataTugas, na;

        int jumlahMhs = 0;
        int jumlahLulus = 0;
        int jumlahTidakLulus = 0;

        char ulang;

        do {
            System.out.print("\nMasukkan nama mahasiswa: ");
            nama = input.nextLine();

            // Input nilai kuis
            System.out.print("Masukkan nilai kuis: ");
            kuis = input.nextDouble();

            while (kuis < 0 || kuis > 100) {
                System.out.println("Nilai tidak valid, ulangi!");
                System.out.print("Masukkan nilai kuis: ");
                kuis = input.nextDouble();
            }

            // Input nilai UTS
            System.out.print("Masukkan nilai UTS: ");
            uts = input.nextDouble();

            while (uts < 0 || uts > 100) {
                System.out.println("Nilai tidak valid, ulangi!");
                System.out.print("Masukkan nilai UTS: ");
                uts = input.nextDouble();
            }

            // Input nilai UAS
            System.out.print("Masukkan nilai UAS: ");
            uas = input.nextDouble();

            while (uas < 0 || uas > 100) {
                System.out.println("Nilai tidak valid, ulangi!");
                System.out.print("Masukkan nilai UAS: ");
                uas = input.nextDouble();
            }

            // Menghitung total nilai tugas
            totalTugas = 0;

            for (int k = 1; k <= 5; k++) {
                System.out.print("Masukkan nilai tugas ke-" + k + ": ");
                nilaiTugas = input.nextDouble();

                while (nilaiTugas < 0 || nilaiTugas > 100) {
                    System.out.println("Nilai tidak valid, ulangi!");
                    System.out.print("Masukkan nilai tugas ke-" + k + ": ");
                    nilaiTugas = input.nextDouble();
                }

                totalTugas = totalTugas + nilaiTugas;
            }

            // Menghitung rata-rata tugas
            rataTugas = totalTugas / 5;

            // Memanggil function
            na = hitungNilaiAkhir(kuis, uts, uas, rataTugas);
            status = tentukanStatus(na);

            // Menampilkan hasil
            System.out.println("\n===== HASIL NILAI MAHASISWA =====");
            System.out.println("Nama        : " + nama);
            System.out.println("Nilai Akhir : " + na);
            System.out.println("Status      : " + status);

            // Menghitung jumlah mahasiswa
            jumlahMhs++;

            if (status.equals("LULUS")) {
                jumlahLulus++;
            } else {
                jumlahTidakLulus++;
            }

            // Menanyakan pengulangan
            System.out.print("\nTambah mahasiswa? (y/t): ");
            ulang = input.next().charAt(0);
            input.nextLine();

        } while (ulang == 'y' || ulang == 'Y');

        // Menampilkan rekapitulasi
        System.out.println("\n===== REKAPITULASI MAHASISWA =====");
        System.out.println("Jumlah Mahasiswa : " + jumlahMhs);
        System.out.println("Jumlah Lulus     : " + jumlahLulus);
        System.out.println("Jumlah Tidak Lulus: " + jumlahTidakLulus);

        input.close();
    }
}
