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
        System.out.printf("%-18s %-12s", "Layanan", "Harga/kg");
        for (String h : hari) {
            System.out.printf("%-12s", h);
        }
        System.out.println();
        System.out.println("---------------------------------------------------------------------------------------");

        for (int i = 0; i < data.length; i++) {
            System.out.printf("%-18s Rp%-10d", layanan[i], harga[i]);
            for (int j = 0; j < data[i].length; j++) {
                System.out.printf("%-12d", data[i][j]);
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
        System.out.println("\n===== PENDAPATAN PER LAYANAN (" + data[0].length + " HARI) =====");
        for (int i = 0; i < data.length; i++) {
            int beratLayanan = totalPerLayanan(data, i);
            int pendapatan = beratLayanan * harga[i];
            totalPendapatanSemua += pendapatan;
            System.out.printf("%-18s : %3d kg x Rp%-6d = Rp%d%n", layanan[i], beratLayanan, harga[i], pendapatan);
        }
        System.out.println("--------------------------------------------------");
        System.out.println("Total Pendapatan Keseluruhan : Rp" + totalPendapatanSemua);
    }

    public static void main(String[] args) {
        System.out.print("Masukkan jumlah layanan: ");
        int jmlLayanan = aldo.nextInt();
        System.out.print("Masukkan jumlah hari   : ");
        int jmlHari = aldo.nextInt();
        aldo.nextLine(); 

        String[] layanan = new String[jmlLayanan];
        int[] harga = new int[jmlLayanan];
        String[] hari = new String[jmlHari];
        int[][] data = new int[jmlLayanan][jmlHari];

        for (int j = 0; j < jmlHari; j++) {
            hari[j] = "Hari ke-" + (j + 1);
        }

        for (int i = 0; i < jmlLayanan; i++) {
            System.out.print("\nNama layanan ke-" + (i + 1) + "  : ");
            layanan[i] = aldo.nextLine();
            System.out.print("Harga/kg layanan ke-" + (i + 1) + ": ");
            harga[i] = aldo.nextInt();
            aldo.nextLine();
        }

        inputData(data, layanan, hari);
        tampilTabel(data, layanan, harga, hari);

        System.out.println();
        tampilLayananTertinggi(data, layanan);
        int idxSibuk = hariTersibuk(data);
        System.out.println("Hari tersibuk: " + hari[idxSibuk] + " (indeks " + idxSibuk + ")");

        tampilPendapatan(data, layanan, harga);
    }
}
