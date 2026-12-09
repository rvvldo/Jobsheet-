package Pertemuan15;
import java.util.Scanner;

public class RekapNilaiMahasiswa16 {

    public static double hitungNilaiAkhir(double kuis, double uts, double uas, double rataTugas) {
        double nilaiAkhir = 0;

        nilaiAkhir = (0.35 * kuis) + (0.15 * uts) + (0.30 * uas) + (0.20 * rataTugas);
        return nilaiAkhir;
    }

    public static String tentukanStatus(double nilaiAkhir) {
        String status;

        if (nilaiAkhir > 70) {
            status = "Lulus";
        } else {
            status = "Tidak Lulus";
        }

        return status;
    }

    public static void main(String[] args) {
        Scanner aldo = new Scanner(System.in);

        double kuis, uts, uas;
        double[] tugas = new double[5];
        double totalTugas, rataTugas, nilaiAkhir;
        int jmlMahasiswa = 0, jmlLulus = 0, jmlTidakLulus = 0;
        boolean tambah;
        String nama, status;

        int i;

        do {
            
            totalTugas = 0;
            rataTugas = 0;
            nilaiAkhir = 0;

            System.out.print("Masukkan nama mahasiswa: ");
            nama = aldo.nextLine();

            do {
                System.out.print("Masukkan nilai kuis (0-100): ");
                kuis = aldo.nextDouble();
                if (kuis < 0 || kuis > 100) {
                    System.out.println("Nilai tidak valid, ulangi!");
                    }
            } while (kuis < 0 || kuis > 100);

            do {
                System.out.print("Masukkan nilai uts (0-100): ");
                uts = aldo.nextDouble();
                if (uts < 0 || uts > 100) {
                    System.out.println("Nilai tidak valid, ulangi!");
                    }
            } while (uts < 0 || uts > 100);

            do {
                System.out.print("Masukkan nilai uas (0-100): ");
                uas = aldo.nextDouble();
                if (uas < 0 || uas > 100) {
                    System.out.println("Nilai tidak valid, ulangi!");
                    }
            } while (uas < 0 || uas > 100);

            for (i = 0; i < tugas.length; i++) {
                do {
                    System.out.print("Masukkan nilai tugas ke-" + (i+1) + " (0-100): ");
                    tugas[i] = aldo.nextDouble();
                    if (tugas[i] < 0 || tugas[i] > 100) {
                        System.out.println("Nilai tidak valid, ulangi!");
                    }  
                } while (tugas[i] < 0 || tugas[i] > 100);

                totalTugas += tugas[i];
            }

            rataTugas = (double) totalTugas / tugas.length;
            System.out.println("Rata-rata nilai tugas: " + rataTugas);

            nilaiAkhir = hitungNilaiAkhir(kuis, uts, uas, rataTugas);
            System.out.println("Nilai akhir: " + nilaiAkhir);

            status = tentukanStatus(nilaiAkhir);
            System.out.println("Status: " + status);

            if (status.equalsIgnoreCase("Lulus")) {
                jmlLulus++;
            } else {
                jmlTidakLulus++;
            }

            jmlMahasiswa++;

            System.out.print("Tambah mahasiswa? (true/false): ");
            tambah = aldo.nextBoolean();
            aldo.nextLine();

        } while (tambah == true);

        System.out.println(" REKAPAN MAHASISWA ");
        System.out.println("Jumlah mahasiswa: " + jmlMahasiswa);
        System.out.println("Jumlah mahasiswa yang lulus: " + jmlLulus);
        System.out.println("Jumlah mahasiswa yang tidak lulus: " + jmlTidakLulus);
        
    }
}
