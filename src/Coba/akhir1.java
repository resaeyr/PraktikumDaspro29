package Coba;

public class akhir1 {

    static String[] produk = {"Laptop", "Mouse", "Keyboard", "Monitor"};

    static String[] hari = {"Senin", "Selasa", "Rabu", "Kamis", "Jumat"};

    static int[][] penjualan = {
        {5, 7, -1, 8, 10},
        {12, 15, 10, -1, 14},
        {8, 9, 11, 10, 12},
        {3, -1, 5, 7, 9}
    };

    static void tampilPenjualan() {
        System.out.println("REKAP PENJUALAN");
        System.out.printf("%-10s", "");
        for (String h : hari) {
            System.out.printf("%-8s", h);
        }
        System.out.println();
        for (int i = 0; i < produk.length; i++) {
            System.out.printf("%-10s", produk[i]);
            for (int j = 0; j < hari.length; j++) {
                System.out.printf("%-8d", penjualan[i][j]);
            }
            System.out.println();
        }
    }

    static double hitungRata(int[] data){
        int total = 0;

        for (int i = 0; i < data.length; i++) {
            int jualan = data[i];

            if (jualan == -1) {
                if (i == 0) {
                    jualan = 0;
                } else {
                    jualan = data[i - 1];
                }
            }

            total += jualan;
        }

        return (double) total / data.length;
    }

    // TODO 1: Buat method hitungRata()
    // Parameter: int[] data
    // Jika nilai -1, gunakan data hari sebelumnya
    // Jika hari pertama -1, gunakan 0
    // Kembalikan rata-rata penjualan

    public static void main(String[] args) {

    tampilPenjualan(); //manggil method buat nampilin tabel penjualan

    System.out.println("\nRata-rata:");

    for (int i = 0; i < produk.length; i++) {
        System.out.println(produk[i] + ": "+ hitungRata(penjualan[i]));
    }

    int max = 0;
    int hariTerlaris = 0;

    for (int j = 0; j < hari.length; j++) {

        int totalHari = 0;

        for (int i = 0; i < produk.length; i++) {

            int jualan = penjualan[i][j];

            if (jualan == -1) {
                if (j == 0) {
                    jualan = 0;
                } else {
                    jualan = penjualan[i][j - 1];

                    if (jualan == -1) {
                        jualan = 0;
                    }
                }
            }

            totalHari += jualan;
        }

        System.out.println(hari[j] + ": " + totalHari);

        if (totalHari > max) {
            max = totalHari;
            hariTerlaris = j;
        }
    }

    System.out.println("\nHari terlaris: " + hari[hariTerlaris] + " (" + max + " barang)");
}
}
