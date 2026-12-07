package Pertemuan14;
import java.util.Scanner;

public class BankSampah16 {
    static Scanner aldo = new Scanner(System.in);

    public static double[] inputSetoran(int n) {
        double[] setoran = new double[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Masukkan berat setoran nasabah ke-" + (i + 1) + " (kg): ");
            setoran[i] = aldo.nextDouble();
        }
        return setoran;
    }

    public static void tampilSetoran(double[] setoran) {
        System.out.println("\n DAFTAR SETORAN SAMPAH ");
        for (int i = 0; i < setoran.length; i++) {
            System.out.println("Nasabah ke-" + (i + 1) + " : " + setoran[i]);
        }
    }

    public static double totalSetoran(double[] setoran) {
        double total = 0;
        for (double berat : setoran) {
            total += berat;
        }
        return total;
    }

    public static double hitungSaldo(double berat, double hargaPerKg) {
        return berat * hargaPerKg;
    }

    public static int nasabahTerbanyak(double[] setoran) {
        int idxMax = 0;
        for (int i = 1; i < setoran.length; i++) {
            if (setoran[i] > setoran[idxMax]) {
                idxMax = i;
            }
        }
        return idxMax;
    }

    public static void main(String[] args) {
        System.out.print("Masukkan jumlah nasabah (N): ");
        int n = aldo.nextInt();

        double[] dataSetoran = inputSetoran(n);
        tampilSetoran(dataSetoran);

        double hargaPerKg = 3000;
        System.out.println("\n SALDO SETIAP NASABAH (Rp3.000/kg) ");
        for (int i = 0; i < dataSetoran.length; i++) {
            double saldo = hitungSaldo(dataSetoran[i], hargaPerKg);
            System.out.println("Nasabah ke-" + (i + 1) + " : " + saldo);
        }

        double totalBerat = totalSetoran(dataSetoran);
        int idxTerbanyak = nasabahTerbanyak(dataSetoran);

        System.out.println("\n REKAP BANK SAMPAH ");
        System.out.println("Total berat setoran seluruh nasabah : " + totalBerat);
        System.out.printf("Setoran terbesar: Nasabah ke-" + (idxTerbanyak + 1) + " ( " + idxTerbanyak + " ) " + "seberat "+ dataSetoran[idxTerbanyak]);
    }
}
