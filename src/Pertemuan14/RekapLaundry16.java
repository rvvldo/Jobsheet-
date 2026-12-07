package Pertemuan14;
import java.util.Scanner;

public class RekapLaundry16 {
    static Scanner aldo = new Scanner(System.in);

    public static void inputData(int[][] data, String[] layanan, String[] hari) {
        for (int i = 0; i < data.length; i++) {
            System.out.println("\nInput berat cucian layanan " + layanan[i] + " (kg):");
            for (int j = 0; j < data[i].length; j++) {
                System.out.print("  " + hari[j] + ": ");
                data[i][j] = aldo.nextInt();
            }
        }
    }

    public static void tampilTabel(int[][] data, String[] layanan, int[] harga, String[] hari) {
        System.out.println("\n============================== REKAP BERAT CUCIAN (KG) ==============================");
        System.out.printf("%-15s %-12s", "Layanan", "Harga/kg");
        for (String h : hari) {
            System.out.printf("%-10s", h);
        }
        System.out.println();
        System.out.println("---------------------------------------------------------------------------------------");

        for (int i = 0; i < data.length; i++) {
            System.out.printf("%-15s Rp%-10d", layanan[i], harga[i]);
            for (int j = 0; j < data[i].length; j++) {
                System.out.printf("%-10d", data[i][j]);
            }
            System.out.println();
        }
        System.out.println("=======================================================================================");
    }

    public static int totalPerLayanan(int[][] data, int idxLayanan) {
        int total = 0;
        for (int j = 0; j < data[idxLayanan].length; j++) {
            total += data[idxLayanan][j];
        }
        return total;
    }

    public static void tampilLayananTertinggi(int[][] data, String[] layanan) {
        int idxMax = 0;
        int maxBerat = totalPerLayanan(data, 0);

        for (int i = 1; i < data.length; i++) {
            int totalSekarang = totalPerLayanan(data, i);
            if (totalSekarang > maxBerat) {
                maxBerat = totalSekarang;
                idxMax = i;
            }
        }
        System.out.println("Layanan dengan total berat tertinggi : " + layanan[idxMax] + " (" + maxBerat + " kg)");
    }

    public static int hariTersibuk(int[][] data) {
        int idxHariMax = 0;
        int maxBeratHari = 0;

        for (int j = 0; j < data[0].length; j++) {
            int totalHari = 0;
            for (int i = 0; i < data.length; i++) {
                totalHari += data[i][j];
            }
            if (j == 0 || totalHari > maxBeratHari) {
                maxBeratHari = totalHari;
                idxHariMax = j;
            }
        }
        return idxHariMax;
    }

    public static void tampilPendapatan(int[][] data, String[] layanan, int[] harga) {
        int totalPendapatanSemua = 0;
        System.out.println("\n===== PENDAPATAN PER LAYANAN (6 HARI) =====");
        for (int i = 0; i < data.length; i++) {
            int beratLayanan = totalPerLayanan(data, i);
            int pendapatan = beratLayanan * harga[i];
            totalPendapatanSemua += pendapatan;
            System.out.printf("%-15s : %3d kg x Rp%-6d = Rp%d%n", layanan[i], beratLayanan, harga[i], pendapatan);
        }
        System.out.println("---------------------------------------------");
        System.out.println("Total Pendapatan Keseluruhan : Rp" + totalPendapatanSemua);
    }

    public static void main(String[] args) {
        String[] layanan = {"Cuci Kering", "Cuci Setrika", "Setrika Saja", "Express"};
        int[] harga = {6000, 8000, 5000, 12000};
        String[] hari = {"Senin", "Selasa", "Rabu", "Kamis", "Jumat", "Sabtu"};
        int[][] data = new int[layanan.length][hari.length];

        inputData(data, layanan, hari);
        tampilTabel(data, layanan, harga, hari);

        System.out.println();
        tampilLayananTertinggi(data, layanan);
        int idxSibuk = hariTersibuk(data);
        System.out.println("Hari tersibuk: " + hari[idxSibuk] + " (indeks " + idxSibuk + ")");

        tampilPendapatan(data, layanan, harga);
    }
}
