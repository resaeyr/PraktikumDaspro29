package Pertemuan14;

import java.util.Scanner;

public class RekapLaundry29 {

    static Scanner zahwa = new Scanner(System.in);

    // Menginputkan berat cucian setiap layanan untuk setiap hari
    static void inputDataCucian(int[][] data, String[] layanan, String[] hari) {
        System.out.println("\n=== Input Berat Cucian (kg) ===");
        for (int i = 0; i < layanan.length; i++) {
            for (int j = 0; j < hari.length; j++) {
                System.out.print(layanan[i] + " - " + hari[j] + ": ");
                data[i][j] = zahwa.nextInt();
            }
        }
    }

    // Menampilkan seluruh data dalam bentuk tabel
    static void tampilTabel(String[] layanan, int[] hargaPerKg, String[] hari, int[][] data) {
        System.out.printf("%-15s %-12s", "Layanan", "Harga/kg");
        for (String h : hari) {
            System.out.printf(" %-10s", h);
        }
        System.out.println();

        for (int i = 0; i < layanan.length; i++) {
            System.out.printf("%-15s Rp%-10d", layanan[i], hargaPerKg[i]);
            for (int j = 0; j < hari.length; j++) {
                System.out.printf(" %-10d", data[i][j]);
            }
            System.out.println();
        }
    }

    // Mengembalikan total berat cucian satu layanan
    static int totalPerLayanan(int[][] data, int idxLayanan) {
        int total = 0;
        for (int j = 0; j < data[idxLayanan].length; j++) {
            total += data[idxLayanan][j];
        }
        return total;
    }

    // Menampilkan layanan dengan total berat cucian tertinggi
    static void tampilLayananTertinggi(String[] layanan, int[][] data) {
        int idxMax = 0;
        int maxTotal = totalPerLayanan(data, 0);

        for (int i = 1; i < layanan.length; i++) {
            int totalSaatIni = totalPerLayanan(data, i);
            if (totalSaatIni > maxTotal) {
                maxTotal = totalSaatIni;
                idxMax = i;
            }
        }

        System.out.println("Layanan berat tertinggi: " + layanan[idxMax] + " (" + maxTotal + " kg)");
    }

    // Mengembalikan indeks hari dengan total berat cucian terbesar
    static int hariTersibuk(int[][] data) {
        int jumlahHari = data[0].length;
        int idxHariMax = 0;
        int maxBeratHari = 0;

        for (int i = 0; i < data.length; i++) {
            maxBeratHari += data[i][0];
        }

        for (int j = 1; j < jumlahHari; j++) {
            int totalHariIni = 0;
            for (int i = 0; i < data.length; i++) {
                totalHariIni += data[i][j];
            }
            if (totalHariIni > maxBeratHari) {
                maxBeratHari = totalHariIni;
                idxHariMax = j;
            }
        }

        return idxHariMax;
    }

    // Menghitung dan menampilkan pendapatan setiap layanan serta total pendapatan
    static void tampilPendapatan(String[] layanan, int[] hargaPerKg, int[][] data) {
        int totalPendapatan = 0;
        System.out.println("\n=== Pendapatan per Layanan ===");
        for (int i = 0; i < layanan.length; i++) {
            int totalKg = totalPerLayanan(data, i);
            int pendapatanLayanan = totalKg * hargaPerKg[i];
            totalPendapatan += pendapatanLayanan;
            System.out.printf("%-15s : %3d kg x Rp%-6d = Rp%d%n",
                    layanan[i], totalKg, hargaPerKg[i], pendapatanLayanan);
        }
        System.out.println("Total pendapatan seluruh layanan: Rp" + totalPendapatan);
    }

    public static void main(String[] args) {
        System.out.print("Masukkan jumlah layanan: ");
        int jumlahLayanan = zahwa.nextInt();

        System.out.print("Masukkan jumlah hari: ");
        int jumlahHari = zahwa.nextInt();
        zahwa.nextLine();

        String[] layanan = new String[jumlahLayanan];
        int[] hargaPerKg = new int[jumlahLayanan];
        String[] hari = new String[jumlahHari];
        int[][] dataCucian = new int[jumlahLayanan][jumlahHari];

        for (int i = 0; i < jumlahLayanan; i++) {
            System.out.print("Nama layanan ke-" + (i + 1) + ": ");
            layanan[i] = zahwa.nextLine();
            System.out.print("Harga per kg untuk " + layanan[i] + ": ");
            hargaPerKg[i] = zahwa.nextInt();
            zahwa.nextLine();
        }

        for (int j = 0; j < jumlahHari; j++) {
            hari[j] = "Hari ke-" + (j + 1);
        }

        inputDataCucian(dataCucian, layanan, hari);

        System.out.println("\n=== Rekap Data Cucian ===");
        tampilTabel(layanan, hargaPerKg, hari, dataCucian);

        System.out.println("\n=== Total Berat per Layanan ===");
        for (int i = 0; i < layanan.length; i++) {
            System.out.println(layanan[i] + ": " + totalPerLayanan(dataCucian, i) + " kg");
        }

        System.out.println();
        tampilLayananTertinggi(layanan, dataCucian);

        int idxSibuk = hariTersibuk(dataCucian);
        System.out.println("Hari tersibuk: " + hari[idxSibuk] + " (indeks ke-" + idxSibuk + ")");

        tampilPendapatan(layanan, hargaPerKg, dataCucian);

        zahwa.close();
    }
}