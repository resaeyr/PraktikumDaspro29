
package Pertemuan15;

import java.util.Scanner;

public class pegawai29 {

    // jam kerja terbanyak dalam sehari
    public static int cariJamTerbanyak(int[] jamKerjaPegawai) {
        int max = jamKerjaPegawai[0];

        for (int i = 1; i < jamKerjaPegawai.length; i++) {
            if (jamKerjaPegawai[i] > max) {
                max = jamKerjaPegawai[i];
            }
        }

        return max;
    }

    // status lembur
    public static String tentukanStatusLembur(int totalJamKerja) {
        if (totalJamKerja > 40) {
            return "LEMBUR";
        } else {
            return "TIDAK LEMBUR";
        }
    }

    public static void main(String[] args) {
        Scanner zahwa = new Scanner(System.in);

        int jumlahKaryawan;

        System.out.print("Masukkan jumlah pegawai: ");
        jumlahKaryawan = zahwa.nextInt();

        String[] namaKaryawan = new String[jumlahKaryawan];
        int[][] jamKerja = new int[jumlahKaryawan][5];

        int[] totalJamHari = new int[5];

        for (int i = 0; i < jumlahKaryawan; i++) {

            System.out.print("\nMasukkan nama pegawai ke-" + (i + 1) + ": ");
            namaKaryawan[i] = zahwa.next();

            int totalJamKerja = 0;

            for (int j = 0; j < jamKerja[i].length; j++) {

                System.out.print("Masukkan jam kerja hari ke-" + (j + 1) + ": ");
                jamKerja[i][j] = zahwa.nextInt();

                while (jamKerja[i][j] < 0 || jamKerja[i][j] > 12) {
                    System.out.println("Jam tidak valid, ulangi!");

                    System.out.print("Masukkan jam kerja hari ke-" + (j + 1) + ": ");
                    jamKerja[i][j] = zahwa.nextInt();
                }

                totalJamKerja += jamKerja[i][j];

                totalJamHari[j] += jamKerja[i][j];
            }

            int jamTerbanyak = cariJamTerbanyak(jamKerja[i]);

            String status = tentukanStatusLembur(totalJamKerja);

            System.out.println("\n=== DATA PEGAWAI ===");
            System.out.println("Nama pegawai       : " + namaKaryawan[i]);
            System.out.println("Total jam kerja    : " + totalJamKerja);
            System.out.println("Jam kerja terbanyak: " + jamTerbanyak);
            System.out.println("Status             : " + status);
        }

        System.out.println("\n=== TOTAL JAM KERJA PER HARI ===");

        int hariTertinggi = 0;
        int max = totalJamHari[0];

        for (int j = 0; j < totalJamHari.length; j++) {

            System.out.println("Hari ke-" + (j + 1) + ": "+ totalJamHari[j] + " jam");

            if (totalJamHari[j] > max) {
                max = totalJamHari[j];
                hariTertinggi = j;
            }
        }

        System.out.println("\n=== HASIL TERTINGGI ===");
        System.out.println("Hari dengan total jam kerja tertinggi: Hari ke-" + (hariTertinggi + 1));
        System.out.println("Total jam kerja: " + max + " jam");

        zahwa.close();
    }
}