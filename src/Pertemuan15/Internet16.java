package Pertemuan15;
import java.util.Scanner;

public class Internet16 {

    public static double hitungRataRata(double[] hasilUji, int jumlahGagal) {
        double total = 0;
        int jumlahBerhasil = hasilUji.length - jumlahGagal;

        for (double nilai : hasilUji) {
            total += nilai;
        }

        if (jumlahBerhasil == 0) return 0;
        
        return total / jumlahBerhasil;
    }

    public static String tentukanStatus(double rataRata) {
        String status;

        if (rataRata >= 20) {
            status = "Layak";
        } else {
            status = "Tidak Layak";
        }

        return status;
    }

    public static void main(String[] args) {
        Scanner aldo = new Scanner(System.in);
        double[] hasilUji = new double[5];
        int jumlahGagal = 0;

        for (int i = 0; i < 5; i++) {
            System.out.print("Uji ke-" + (i+1) + " (Mbps): ");
            hasilUji[i] = aldo.nextDouble();
            if(hasilUji[i] == 0) {
                jumlahGagal++;
            }
        }

        double rataRata = hitungRataRata(hasilUji, jumlahGagal);
        String status = tentukanStatus(rataRata);

        System.out.println(" HASIL EVALUASI ");
        System.out.println("Jumlah gagal           : " + jumlahGagal);
        System.out.println("Rata-rata uji berhasil : " + rataRata);
        System.out.println("Status koneksi         : " + status);
    }
}
