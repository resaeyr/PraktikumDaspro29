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
    
    public static void main(String[] args) {
        daftarPengunjung(1, "Ali", "Budi", "Citra");
        daftarPengunjung(2, "Andi");
        daftarPengunjung(3, "Doni", "Eti", "Fahmi", "Galih");
    }
}
