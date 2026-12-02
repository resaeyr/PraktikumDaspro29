package Pertemuan13;

import java.util.Scanner;

public class TugasMandiri29 {
    public static void main(String[] args) {
        Scanner zahwa = new Scanner(System.in);

        int[][] survey = new int[10][6];

        for (int i = 0; i < 10; i++) {
            System.out.println("\nResponden ke-" + (i + 1));

            for (int j = 0; j < 6; j++) {
                System.out.print("Pertanyaan ke-" + (j + 1) + ": ");
                survey[i][j] = zahwa.nextInt();
            }
        }

        // B. Rata-rata setiap responden
        System.out.println("\n=== RATA-RATA SETIAP RESPONDEN ===");

        for (int i = 0; i < 10; i++) {
            int total = 0;

            for (int j = 0; j < 6; j++) {
                total = total + survey[i][j];
            }

            double rataRata = total / 6.0;

            System.out.println("Responden ke-" + (i + 1)
                    + " = " + rataRata);
        }

        // C. Rata-rata setiap pertanyaan
        System.out.println("\n=== RATA-RATA SETIAP PERTANYAAN ===");

        for (int j = 0; j < 6; j++) {
            int total = 0;

            for (int i = 0; i < 10; i++) {
                total = total + survey[i][j];
            }

            double rataRata = total / 10.0;

            System.out.println("Pertanyaan ke-" + (j + 1)
                    + " = " + rataRata);
        }

        // D. Rata-rata keseluruhan
        int totalSemua = 0;

        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < 6; j++) {
                totalSemua = totalSemua + survey[i][j];
            }
        }

        double rataKeseluruhan = totalSemua / 60.0;

        System.out.println("\n=== RATA-RATA KESELURUHAN ===");
        System.out.println("Rata-rata seluruh nilai = "
                + rataKeseluruhan);

        zahwa.close();
    }
}
