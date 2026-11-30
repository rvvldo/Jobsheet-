package Pertemuan13;
import java.util.Scanner;

public class Survei16 {
    public static void main(String[] args) {
        Scanner aldo = new Scanner(System.in);

        int[][] survei = new int[10][6];
        int totalKeseluruhan = 0;

        System.out.println(" INPUT DATA SURVEI KEPUASAN PELANGGAN ");
        for (int i = 0; i < survei.length; i++) {
            System.out.println("Responden ke-" + (i+1));
            for (int j = 0; j < survei[i].length; j++) {
                int jawaban = 0;
                do {
                    System.out.print("Pertanyaan ke-" + (j+1) + "(1-5): " );
                    jawaban = aldo.nextInt();

                    if (jawaban < 1 || jawaban > 5) {
                        System.out.println("Input tidak valid. Masukkan lagi angka yang valid antara 1 - 5.");
                    }

                } while (jawaban < 1 || jawaban > 5);

                survei[i][j] = jawaban;
                totalKeseluruhan += jawaban;
            }
        }

        System.out.println(" RATA RATA NILAI SETIAP RESPONDEN ");
        for (int i = 0; i < survei.length; i++) {
            double totalResponden = 0;
            for (int j = 0; j < survei[i].length; j++) {
                totalResponden += survei[i][j];
            }
            double rataResponden = totalResponden / survei[i].length;
            System.out.println("Responden ke-" + (i+1) + " : " + rataResponden);
        }

        System.out.println(" RATA RATA NILAI SETIAP PERTANYAAN ");
        for (int i = 0; i < survei[0].length; i++) {
            double totalPertanyaan = 0;
            for (int j = 0; j < survei.length; j++) {
                totalPertanyaan += survei[j][i];
            }
            double rataPertanyaan = totalPertanyaan / survei.length;
            System.out.println("Pertanyaan ke-" + (i+1) + " : " + rataPertanyaan);
        }

        int jumlahSeluruh = survei.length * survei[0].length;
        double rataKeseluruhan = (double) totalKeseluruhan / jumlahSeluruh;
        System.out.println(" RATA RATA KESELURUHAN : " + rataKeseluruhan);

    }
}
