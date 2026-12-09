package Pertemuan14;

public class PengunjungCafe29 {
    
    static void daftarPengunjung(int nomorMeja, String... namaPengunjung) {
        System.out.println("Nomor Meja: " + nomorMeja);
        System.out.println("Daftar Nama Pengunjnung: ");
        for (String nama : namaPengunjung) {
            System.out.println( "- " + nama);
        }
        System.out.println();
    }

    static int hitungTotalBelanja(int... harga) {
        int total = 0;
        for (int item : harga) {
            total += item;
        }
        return total;
    }
    
    public static void main(String[] args) {
        daftarPengunjung(1, "Ali", "Budi", "Citra");
        System.out.println("Total belanja meja 1 (1 item): " + hitungTotalBelanja(15000));
        System.out.println();

        daftarPengunjung(2, "Andi");
        System.out.println("Total belanja meja 2 (3 item): " + hitungTotalBelanja(12000, 18000, 10000));
        System.out.println();

        daftarPengunjung(3, "Doni", "Eti", "Fahmi", "Galih");
        System.out.println("Total belanja meja 3 (5 item): " + hitungTotalBelanja(25000, 15000, 8000, 20000, 12000));
    }
}
