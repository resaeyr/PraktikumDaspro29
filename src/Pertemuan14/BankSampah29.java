package Pertemuan14;

import java.util.Scanner;

public class BankSampah29 {

    static Scanner zahwa = new Scanner(System.in);

    // a. Membaca berat setoran tiap nasabah dan mengembalikan array double[]
    static double[] inputSetoran(int n) {
        double[] setoran = new double[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Masukkan berat setoran nasabah ke-" + (i + 1) + " (kg): ");
            setoran[i] = zahwa.nextDouble();
        }
        return setoran;
    }

    // b. Menampilkan berat setoran setiap nasabah
    static void tampilSetoran(double[] setoran) {
        System.out.println("\n=== Daftar Setoran Sampah ===");
        for (int i = 0; i < setoran.length; i++) {
            System.out.println("Nasabah ke-" + (i + 1) + ": " + setoran[i] + " kg");
        }
    }

    // c. Menghitung dan mengembalikan total berat setoran seluruh nasabah
    static double totalSetoran(double[] setoran) {
        double total = 0;
        for (double berat : setoran) {
            total += berat;
        }
        return total;
    }

    // d. Menghitung saldo dalam rupiah berdasarkan berat (kg) dan harga per kg
    static double hitungSaldo(double beratKg, double hargaPerKg) {
        return beratKg * hargaPerKg;
    }

    // e. Mengembalikan indeks nasabah dengan setoran terbesar
    static int nasabahTerbanyak(double[] setoran) {
        int idxTerbesar = 0;
        for (int i = 1; i < setoran.length; i++) {
            if (setoran[i] > setoran[idxTerbesar]) {
                idxTerbesar = i;
            }
        }
        return idxTerbesar;
    }

    // f. Fungsi main untuk menjalankan seluruh alur program
    public static void main(String[] args) {
        final double HARGA_PER_KG = 3000.0;

        System.out.print("Masukkan jumlah nasabah (N): ");
        int n = zahwa.nextInt();

        if (n <= 0) {
            System.out.println("Jumlah nasabah harus lebih dari 0.");
            zahwa.close();
            return;
        }

        double[] dataSetoran = inputSetoran(n);

        tampilSetoran(dataSetoran);

        System.out.println("\n=== Saldo Setiap Nasabah (Rp3.000 / kg) ===");
        for (int i = 0; i < dataSetoran.length; i++) {
            double saldo = hitungSaldo(dataSetoran[i], HARGA_PER_KG);
            System.out.println("Nasabah ke-" + (i + 1) + " (" + dataSetoran[i] + " kg): Rp" + saldo);
        }

        double totalBerat = totalSetoran(dataSetoran);
        double totalSaldo = hitungSaldo(totalBerat, HARGA_PER_KG);
        int idxMax = nasabahTerbanyak(dataSetoran);

        System.out.println("\n=== Ringkasan ===");
        System.out.println("Total berat setoran : " + totalBerat + " kg");
        System.out.println("Total seluruh saldo : Rp" + totalSaldo);
        System.out.println("Setoran terbesar    : Nasabah ke-" + (idxMax + 1) + " (indeks ke-" + idxMax + ", berat " + dataSetoran[idxMax] + " kg)");

        zahwa.close();
    }
}