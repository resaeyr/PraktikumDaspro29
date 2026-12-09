package Pertemuan14;

import java.util.Scanner;

public class TabungKerucut29 {

    static double luasLingkaran(double r) {
        return Math.PI * r * r;
    }

    static double volumeTabung(double r, double t) {
        return luasLingkaran(r) * t;
    }

    static double luasPermukaanTabung(double r, double t) {
        double luasAlasTutup = 2 * luasLingkaran(r);
        double luasSelimut = 2 * Math.PI * r * t;
        return luasAlasTutup + luasSelimut;
    }

    static double volumeKerucut(double r, double t) {
        return volumeTabung(r, t) / 3.0;
    }

    public static void main(String[] args) {
        Scanner zahwa = new Scanner(System.in);
        int pilihan;

        do {
            System.out.println("\n=== MENU PERHITUNGAN BANGUN RUANG ===");
            System.out.println("1. Luas Lingkaran");
            System.out.println("2. Volume Tabung");
            System.out.println("3. Luas Permukaan Tabung");
            System.out.println("4. Volume Kerucut");
            System.out.println("0. Keluar");
            System.out.print("Pilih menu: ");
            pilihan = zahwa.nextInt();

            switch (pilihan) {
                case 1:
                    System.out.print("Masukkan jari-jari (r): ");
                    double r1 = zahwa.nextDouble();
                    System.out.println("Hasil Luas Lingkaran: " + luasLingkaran(r1));
                    break;
                case 2:
                    System.out.print("Masukkan jari-jari (r): ");
                    double r2 = zahwa.nextDouble();
                    System.out.print("Masukkan tinggi (t): ");
                    double t2 = zahwa.nextDouble();
                    System.out.println("Hasil Volume Tabung: " + volumeTabung(r2, t2));
                    break;
                case 3:
                    System.out.print("Masukkan jari-jari (r): ");
                    double r3 = zahwa.nextDouble();
                    System.out.print("Masukkan tinggi (t): ");
                    double t3 = zahwa.nextDouble();
                    System.out.println("Hasil Luas Permukaan Tabung: " + luasPermukaanTabung(r3, t3));
                    break;
                case 4:
                    System.out.print("Masukkan jari-jari (r): ");
                    double r4 = zahwa.nextDouble();
                    System.out.print("Masukkan tinggi (t): ");
                    double t4 = zahwa.nextDouble();
                    System.out.println("Hasil Volume Kerucut: " + volumeKerucut(r4, t4));
                    break;
                case 0:
                    System.out.println("Program selesai. Terima kasih!");
                    break;
                default:
                    System.out.println("Pilihan tidak valid. Silakan coba lagi.");
            }
        } while (pilihan != 0);

        zahwa.close();
    }
}