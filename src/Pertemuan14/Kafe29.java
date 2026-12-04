package Pertemuan14;

import java.util.Scanner;

public class Kafe29 {
    public static void Menu(String namaPelanggan, char member, int jamKunjung) {

        System.out.println("Selamat datang, " + namaPelanggan + "!");

        if (member == 'Y' || member == 'y') {
            System.out.println("Anda adalah member, dapatkan diskon 10% untuk setiap pembelian!");
        }

        System.out.println("Anda berkunjung pada pukul " + jamKunjung + ":00.");

        if (jamKunjung >= 14 && jamKunjung <= 16) {
            System.out.println("Happy Hour! Diskon 20% untuk semua minuman");
        }

        System.out.println("===== MENU RESTO KAFE =====");
        System.out.println("1. Kopi Hitam - Rp 15,000");
        System.out.println("2. Cappucino - Rp 20,000");
        System.out.println("3. Latte - Rp 22,000");
        System.out.println("4. Teh Tarik - Rp 12,000");
        System.out.println("5. Roti bakar - Rp 10,000");
        System.out.println("6. Mie Goreng - Rp 18,000");

        System.out.println("==========================");
        System.out.println("Silahkan pilih menu yang Anda inginkan.");

    }

    public static int hitungTotalHarga29(int pilihanMenu, int banyakItem) {
        int[] hargaItem = {15000, 20000, 22000, 12000, 10000, 18000};

        int hargaTotal = hargaItem[pilihanMenu - 1] * banyakItem;
        return hargaTotal;
    }
    public static void main(String[] args) {
        Scanner zahwa = new Scanner(System.in);

        String namaPelanggan;
        char member;
        int jamKunjung;
        
        // nama pelanggan
        System.out.print("Masukkan nama pelanggan: ");
        namaPelanggan = zahwa.nextLine();

        // member
        System.out.print("Apakah Anda member? (Y/N): ");
        String memberInput = zahwa.next();
        member = memberInput.charAt(0);

        // jam kunjung
        System.out.print("Jam kunjung Anda adalah pukul: ");
        jamKunjung = zahwa.nextInt();

        Menu(namaPelanggan, member, jamKunjung);

        System.out.print("\nMasukkan nomor menu yang ingin Anda pesan: ");
        int pilihanMenu = zahwa.nextInt();
        System.out.print("Masukkan jumlah item yang ingin Anda pesan: ");
        int banyakItem = zahwa.nextInt();

        int totalBayar = hitungTotalHarga29(pilihanMenu, banyakItem);
        System.out.println("Total harga untuk pesanan Anda: Rp " + totalBayar);
    }
}
