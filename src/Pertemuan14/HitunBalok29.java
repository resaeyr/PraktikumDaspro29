package Pertemuan14;

import java.util.Scanner;

public class HitunBalok29 {
    static int hitungLuas(int pjg, int lb) {
        int luas = pjg * lb;
        return luas;
    }

    static int hitungVolume(int tinggi, int a, int b) {
        int volume = hitungLuas(a, b) * tinggi;
        return volume;
    }

    public static void main(String[] args) {
        Scanner zahwa = new Scanner(System.in);

        int p, l, t, L, vol;

        System.out.print("Masukkan panjang: ");
        p = zahwa.nextInt();

        System.out.print("Masukkan lebar: ");
        l = zahwa.nextInt();

        System.out.print("Masukkan tinggi: ");
        t = zahwa.nextInt();

        L = p * l;
        System.out.println("lulas persegi panjang adalah: " + L);
        
        vol = p * l * t;
        System.out.println("Volume balok adalah: " + vol);

        zahwa.close();
    }
    
}
