package Pertemuan15;

import java.util.Scanner;

import javax.print.attribute.standard.MediaSize.NA;

public class punyataufik {

    public static double hitungNA(double kuis, double uts, double uas, double rataTugas) {
        double NA;

        NA = 0.35 * kuis + 0.15 * uts + 0.30 * uas + 0.20 * rataTugas;

        return NA;
    }

    public static String tentukanStatus(double NA){
        String status = "";

        if (NA > 50) {
            status = "LULUS";

        } else {
            status = "TIDAK LULUS";
        }

        return status;
    }

    public static void main(String[] args) {
        Scanner zahwa = new Scanner(System.in);

        double kuis, uts, uas;
        double[] tugas = new double[5];
        double totalTugas = 0 , rataTugas, NA;
        int jumlahMhs = 0, jumlahLulus = 0, jumlahTidakLulus = 0;
        char tambah;
        String nama, status;

        do {

        System.out.print("Masukkan nama: ");
        nama = zahwa.nextLine();

        jumlahMhs++;

        do {
            System.out.print("Masukkan nilai kuis: ");
            kuis = zahwa.nextDouble();

            if (kuis < 0 || kuis > 100) {
            System.out.println("Nilai tidak valid.");
            }
        } while (kuis < 0 || kuis > 100);
        
        do {
            System.out.print("Masukkan nilai uts: ");
            uts = zahwa.nextDouble();

            if (uts < 0 || uts > 100) {
            System.out.println("Nilai tidak valid.");
            }
        } while (uts < 0 || uts > 100);

        do {
            System.out.print("Masukkan nilai uas: ");
            uas = zahwa.nextDouble();

            if (uas < 0 || uas > 100) {
            System.out.println("Nilai tidak valid.");
            }
        } while (uas < 0 || uas > 100);

        for (int i = 0; i < tugas.length; i++) {
            do {
                System.out.print("Masukkan nilai tugas: ");
                tugas[i] = zahwa.nextDouble();
                
                if (tugas[i] < 0 || tugas[i] > 100) {
                System.out.println("Nilai tidak valid.");   
                }
            } while (tugas[i] < 0 || tugas[i] > 100); 

            totalTugas += tugas[i];
        }

        rataTugas = totalTugas / tugas.length;
        System.out.println(rataTugas);

        totalTugas = 0;

        NA = hitungNA(kuis, uts, uas, rataTugas);
        System.out.println(NA);
        status = tentukanStatus(NA);
        System.out.println(status);

        if (status == "LULUS") {
            jumlahLulus++;
        } else {
            jumlahTidakLulus++;
        }

        System.out.print("Tambah mahasiswa? (y/t): ");
        tambah = zahwa.next().charAt(0);

        zahwa.nextLine();

    } while (tambah == 'y' || tambah == 'Y');
        System.out.println("Jumlah Mahasiswa: " + jumlahMhs);
        System.out.println("Jumlah lulus: " + jumlahLulus);
        System.out.println("Jumlah tidak lulus: " +jumlahTidakLulus);
    }
}
