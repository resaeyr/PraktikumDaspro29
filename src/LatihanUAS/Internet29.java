package LatihanUAS;

import java.util.Scanner;

public class Internet29 {

    // Menghitung rata-rata dari uji yang berhasil (nilai > 0)
    public static double hitungRataRata(double[] hasilUji) {
        double total = 0;
        int jumlahBerhasil = 0;

        for (double nilai : hasilUji) {
            if (nilai == 0) {
                continue;
            }
            jumlahBerhasil++;
            total += nilai;
        }

        if (jumlahBerhasil == 0) {
            return 0;
        }

        double jumlahRata = total / jumlahBerhasil;
        return jumlahRata;
    }

    public static String tentukanStatus(double rataRata) {
        if (rataRata >= 20) {
            return "LAYAK";
        } else {
            return "TIDAK LAYAK";
        }
    }

    public static void main(String[] args) {
        Scanner zahwa = new Scanner(System.in);

        double[] hasilUji = new double[5];
        int jumlahGagal = 0;

        for (int i = 0; i < hasilUji.length; i++) {
            System.out.print("Uji ke-" + (i + 1) + " (Mbps): ");
            hasilUji[i] = zahwa.nextDouble();
            if (hasilUji[i] == 0) {
                jumlahGagal++;
            }
        }

        double rataRata = hitungRataRata(hasilUji);
        String status = tentukanStatus(rataRata);

        System.out.println("Uji gagal: " + jumlahGagal);
        System.out.println("Rata-rata uji berhasil: " + rataRata);
        System.out.println("Status: " + status);

        zahwa.close();
    }
}