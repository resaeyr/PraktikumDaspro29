//-1 sensor rusak, rata' diambil dari satu hari sebelumnya
// nambahin method rata'
//ngelengkapi mainn
// outputnya kota, hari, suhu, rata', hari terpanas

package UAS;

public class UASSesi4_29 {
    static String[] kota = { "Malang", "Batu", "Surabaya", "Kediri", "Blitar" };
    static String[] hari = { "Senin", "Selasa", "Rabu", "Kamis" };
    static int[][] suhu = {
            { 24, 25, -1, 23 },
            { 20, 19, 21, -1 },
            { 32, 33, 31, 35 },
            { 30, -1, 29, 31 },
            { 29, 30, 30, 28 }
    };

    static void tampilSuhu() {
        System.out.println("SUHU HARIAN (derajat Celsius, -1 = sensor rusak)");
        System.out.printf("%-10s", "");
        for (String h : hari) {
            System.out.printf("%-8s", h);
        }
        System.out.println();
        for (int i = 0; i < kota.length; i++) {
            System.out.printf("%-10s", kota[i]);
            for (int j = 0; j < hari.length; j++) {
                System.out.printf("%-8d", suhu[i][j]);
            }
            System.out.println();
        }
    }

    static double hitungRata(int[] data){
        int total = 0;

        for (int i = 0; i < data.length; i++) {
            int suhuHari = data[i];

            if (suhuHari == -1) {
                if (i == 0) {
                    suhuHari = 0;
                } else {
                    suhuHari = data[i - 1];
                }
            }

            total += suhuHari;
        }

        return (double) total / data.length;
    }
      
    public static void main(String[] args) {

        tampilSuhu(); //manggil method void, outputnya nampilin kota, suhu dll.

        System.out.println("\nRata-rata suhu:");
        for (int i = 0; i < kota.length; i++) {
            System.out.println(kota[i] + ": " + hitungRata(suhu[i]) + " derajat Celsius");
        }

        int max = suhu[0][0];
        int hariTerpanas = 0;

        for (int i = 0; i < suhu.length; i++) {
            for (int j = 0; j < suhu[i].length; j++) {
                if (suhu[i][j] > max) {
                    max = suhu[i][j];
                    hariTerpanas = j;
                }
            }
        }

        System.out.println("Hari terpanas: " + hari[hariTerpanas] + " (" + max + " derajat Celsius)");
    }

}
