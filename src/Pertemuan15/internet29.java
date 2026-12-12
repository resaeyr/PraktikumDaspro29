package Pertemuan15;

import java.util.Scanner;

public class internet29 {
    static double hitungRata(double[] hasilUji, int jmlGagal) {
        double total = 0;
        int jmlBerhasil = hasilUji.length - jmlGagal;

        for (double nilai : hasilUji) {
            total += nilai;
        }

        if (jmlBerhasil == 0) {
            return 0;
        }

        return total / jmlBerhasil;
    }

    static String tentukanStatus(double rata) {
        if (rata>= 20) {
           return "LAYAK";
        } else {
            return "TIDAK LAYAK";
        }
    }
    public static void main(String[] args) {
        Scanner zahwa = new Scanner(System.in);

        double[] hasilUji = new double[5];
        int jmlGagal = 0;

        for (int i = 0; i < hasilUji.length; i++) {
            System.out.print("Uji ke-" + (i + 1) + " (Mbps): ");
            hasilUji[i] = zahwa.nextDouble();
            if (hasilUji[i] == 0 ) {
                jmlGagal++;
            }
        } 

        double rataRata = hitungRata(hasilUji, jmlGagal);
        String status = tentukanStatus(rataRata);

        System.out.println("Jumlah gagal: " + jmlGagal);
        System.out.println("Rata - rata: " + rataRata);
        System.out.println("Status: " + status);


    }
    
}
