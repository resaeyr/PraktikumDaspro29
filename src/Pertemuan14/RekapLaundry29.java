package Pertemuan14;

import java.util.Scanner;

public class RekapLaundry29 {

    static Scanner zahwa = new Scanner(System.in);

    // Fungsi untuk menginputkan data berat cucian setiap layanan untuk setiap hari
    static void inputDataCucian(int[][] data, String[] layanan, String[] hari) {
        System.out.println("=== Input Berat Cucian (kg) ===");
        for (int i = 0; i < layanan.length; i++) {
            for (int j = 0; j < hari.length; j++) {
                System.out.print(layanan[i] + " - " + hari[j] + ": ");
                data[i][j] = zahwa.nextInt();
            }
        }
    }

    // Fungsi untuk menampilkan seluruh data dalam bentuk tabel
    static void tampilTabel(String[] layanan, int[] hargaPerKg, String[] hari, int[][] data) {
        System.out.printf("%-15s %-12s", "Layanan", "Harga/kg");
        for (String h : hari) {
            System.out.printf(" %-8s", h);
        }
        System.out.println();

        for (int i = 0; i < layanan.length; i++) {
            System.out.printf("%-15s Rp%-10d", layanan[i], hargaPerKg[i]);
            for (int j = 0; j < hari.length; j++) {
                System.out.printf(" %-8d", data[i][j]);
            }
            System.out.println();
        }
    }

    // Fungsi mengembalikan total berat cucian satu layanan selama periode hari
    static int totalPerLayanan(int[][] data, int idxLayanan) {
        int total = 0;
        for (int j = 0; j < data[idxLayanan].length; j++) {
            total += data[idxLayanan][j];
        }
        return total;
    }

    // Fungsi menampilkan layanan dengan total berat cucian tertinggi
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

    // Fungsi mengembalikan indeks hari dengan total berat cucian terbesar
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

    // Fungsi menghitung dan menampilkan pendapatan setiap layanan serta total pendapatan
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
        String[] layanan = {"Cuci Kering", "Cuci Setrika", "Setrika Saja", "Express"};
        int[] hargaPerKg = {6000, 8000, 5000, 12000};
        String[] hari = {"Senin", "Selasa", "Rabu", "Kamis", "Jumat", "Sabtu"};

        // Data awal sesuai tabel (bisa diganti dengan memanggil inputDataCucian)
        int[][] dataCucian = {
            {12, 15, 10, 18, 20, 25},
            {20, 18, 22, 15, 30, 35},
            {8,  5,  10, 7,  6,  12},
            {3,  6,  2,  5,  8,  10}
        };

        // Jika ingin menginput ulang dari keyboard, aktifkan baris berikut:
        // inputDataCucian(dataCucian, layanan, hari);

        System.out.println("=== Rekap Data Cucian ===");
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