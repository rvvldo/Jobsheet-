package Pertemuan13;
import java.util.Scanner;

public class BioskopWithScanner16 {
    public static void main(String[] args) {
        Scanner aldo = new Scanner(System.in);

        int baris, kolom, pilihanMenu;
        String nama, pilihan;
        String[][] penonton = new String[4][2];

        while (true) {
            System.out.println("MENU BIOSKOP");
            System.out.println("1 - Input data penonton");
            System.out.println("2 - Tampilkan daftar penonton");
            System.out.println("3 - Exit");

            System.out.print("Pilih menu: ");
            pilihanMenu = aldo.nextInt();

            if (pilihanMenu == 1) {
                while (true) {
                    System.out.println("MASUKKAN DATA PENONTON");
                    aldo.nextLine();

                    while (true) {

                    System.out.print("Masukkan nama: ");
                    nama = aldo.nextLine();
                    System.out.print("Masukkan baris (1-4): ");
                    baris = aldo.nextInt();
                    System.out.print("Masukkan kolom (1-2): ");
                    kolom = aldo.nextInt();

                    aldo.nextLine();

                    if (baris < 1 || baris > penonton.length || kolom < 1 || kolom > penonton[0].length) {
                            System.out.println("Nomor baris atau kolom tidak tersedia. Silakan masukkan kembali.");
                    } else if (penonton[baris - 1][kolom - 1] != null) {
                            System.out.println("Kursi baris " + baris + " kolom " + kolom + " sudah terisi oleh " + penonton[baris - 1][kolom - 1] + ". Silakan pilih baris dan kolom kembali.");
                    } else {
                            penonton[baris - 1][kolom - 1] = nama;
                            break;
                        }
                    }

                    System.out.print("Input penonton lainnya? (y/n): ");
                    pilihan = aldo.nextLine();

                    if(pilihan.equalsIgnoreCase("n")) {
                        break;
                    }
                 }

            } else if (pilihanMenu == 2) {
                System.out.println("DAFTAR PENONTON");

                for (int i = 0; i < penonton.length; i++) {
                    System.out.println("Penonton baris ke-" + (i+1) + ": ");
                    for (int j = 0; j < penonton[i].length; j++) {
                        String adaPenonton = (penonton[i][j] == null) ? "***" : penonton[i][j];
                        System.out.print(adaPenonton + " ");
                    }
                    System.out.println();
                }

            } else if (pilihanMenu == 3) {
                System.out.println("Kamu keluar dari pemilihan menu.");
                break;
                
            } else {
                System.out.println("Menu tidak valid.");
            }
        }
    }
}