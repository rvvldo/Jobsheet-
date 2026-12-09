package Pertemuan15;
import java.util.Scanner;

public class Pegawai_16 {

    public static int cariJamTerbanyak(int[] jamPegawai) {
        int maxJam = jamPegawai[0];
        for (int i = 1; i < jamPegawai.length; i++) {
            if (jamPegawai[i] > maxJam) {
                maxJam = jamPegawai[i];
            }
        }
        return maxJam;
    }

    public static String tentukanStatus(int totalJam) {
        String status;
        if (totalJam > 40) {
            status = "Lembur";
        } else {
            status = "Tidak Lembur";
        }
        return status;
    }

    public static void main(String[] args) {
        Scanner aldo = new Scanner(System.in);

        System.out.print("Masukkan jumlah pegawai: ");
        int jmlPegawai = aldo.nextInt();
        aldo.nextLine();

        String[] namaPegawai = new String[jmlPegawai];
        int[][] jamKerja = new int[jmlPegawai][5];

        for (int i = 0; i < jmlPegawai; i++) {
            System.out.print("Nama pegawai ke-" + (i+1) + " : ");
            namaPegawai[i] = aldo.nextLine();

            for (int j = 0; j < 5; j++) {
                int jam;
                do {
                    System.out.print("Masukkan jam kerja (0-12) Hari ke-" + (j+1) + " : ");
                    jam = aldo.nextInt();
                    
                    if (jam >= 0 && jam <= 12 ) {
                    jamKerja[i][j] = jam;
                    break;
                    } else {
                        System.out.println("Jam tidak valid, ulangi.");
                    }
                } while (jam < 0 || jam > 12);
            }

            aldo.nextLine();
        }

        System.out.println(" REKAP JAM KERJA PER PEGAWAI ");

        for (int i = 0; i < jmlPegawai; i++) {
            int totalPerPegawai = 0;
            for (int j = 0; j < 5; j++) {
                totalPerPegawai += jamKerja[i][j];
            }

            int jamTerbanyak = cariJamTerbanyak(jamKerja[i]);
            String statusPegawai = tentukanStatus(totalPerPegawai);

            System.out.println(namaPegawai[i] + " -> Total: " + totalPerPegawai + " jam | Terbanyak: " + jamTerbanyak + " jam | Status: " + statusPegawai);
        }

        System.out.println(" REKAP TOTAL JAM KERJA PER HARI ");
        int maxHariTotal = -1;
        int hariTertinggi = 1;

        for(int j = 0; j < 5; j++) {
            int totalHari = 0;
            for (int i = 0; i < jmlPegawai; i++) {
                totalHari += jamKerja[i][j];
            }
            System.out.println("Hari ke-" + (j+1) + " : " + totalHari);

            if (totalHari > maxHariTotal) {
                maxHariTotal = totalHari;
                hariTertinggi = (j+1);
            }
        }
        System.out.println("Hari dengan total jam kerja tertinggi: Hari " + hariTertinggi + " (" + maxHariTotal + " jam)");
    }
}
