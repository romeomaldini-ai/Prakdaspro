package jobsheet13;

import java.util.Scanner;

public class bioskopWithScan27percobaan2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int baris, kolom, menu;
        String nama, pilihan;
        String [][] penonton = new String[4][2];
        
        while (true) {
            System.out.println("Menu bioskop");
            System.out.println("1. Input data penonton");
            System.out.println("2. Tampilkan data penonton");
            System.out.println("Exit");
            System.out.println("Menu: ");
            menu = sc.nextInt();
            sc.nextLine();
            if (menu == 1) {
                while (true) {
                    boolean kosong = false;
                    // for (String[] bariskursi : penonton) {
                    //     for (String[] kursi : penonton) {
                    //         if (kursi == null) {
                    //             kosong = true;
                                
                    //         }
                    //     }
                    // }
                    for (int i = 0; i < penonton.length; i++) {
                        for (int j = 0; j < penonton[i].length; j++) {
                            if(penonton[i][j]==null){
                                kosong=true;
                            }
                        }
                    }
                    
                    if (!kosong) {
                        System.out.println("Semua kursi sudah terisi.");
                        break;
                    }

                    System.out.print("Masukkan nama: ");
                    nama = sc.nextLine();
                    while (true) {
                        System.out.print("Masukkan baris: ");
                        baris = sc.nextInt();
                        System.out.print("Masukkan kolom: ");
                        kolom = sc.nextInt();
                        sc.nextLine();

                        if (baris < 1 || baris > penonton.length || kolom < 1 || kolom > penonton[0].length) {
                            System.out.println("Kursi tidak tersedia! Baris 1-" + penonton.length + ", kolom 1-" + penonton[0].length + ".");
                        } else if (penonton[baris - 1][kolom - 1] != null) {
                            System.out.println("Peringatan: kursi sudah terisi! Pilih kursi lain.");
                        } else {
                            break;
                        }
                        
                    }

                    penonton[baris - 1][kolom - 1] = nama;
         

                    System.out.print("Input penonton lainnya? (y/n): ");
                    pilihan = sc.nextLine();
                    if (pilihan.equalsIgnoreCase("n")) {
                        break;
                    }
                }
            } else if (menu == 2) {
                System.out.println("\nDaftar penonton:");
                for (int i = 0; i < penonton.length; i++) {
                    System.out.print("Baris " + (i + 1) + ": ");
                    for (int j = 0; j < penonton[i].length; j++) {
                        if (penonton[i][j] == null) {
                            System.out.print("***\t");
                        } else {
                            System.out.print(penonton[i][j] + "\t");
                        }
                    }
                    System.out.println();
                }
            } else if (menu == 3) {
                System.out.println("Program selesai.");
                break;
            } else {
                System.out.println("Menu tidak tersedia!");
            }
        }
        sc.close();
    }
}

               