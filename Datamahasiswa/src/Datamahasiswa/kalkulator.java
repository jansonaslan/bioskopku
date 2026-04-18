package Datamahasiswa;

import java.util.Scanner;

public class kalkulator {
    
    public static void main(String[] args) {
        int panjang;
        int lebar;
        int tinggi;
        int luas;
        int keliling;
        int volume;
        String pilihan;

        Scanner input = new Scanner(System.in);

        System.out.println("====== Kalkulator Segi empat dan Balok ======");
        System.out.println("(1). Luas");
        System.out.println("(2). Keliling");
        System.out.println("(3). Volume");
        System.out.print("Masukkan Pilihan : ");
        pilihan = input.nextLine();

        if (pilihan.equals("1")) {
            System.out.print("Masukkan Panjang : ");
            panjang = input.nextInt();
            System.out.print("Masukkan lebar : ");
            lebar = input.nextInt();
            luas = panjang * lebar;
            System.out.println("Luas segi 4 dengan panjang " + panjang + "cm " + "dan lebar " + lebar + "cm " + "adalah " + luas + "cm2");

            if (luas < 100) {
                System.out.println("Hasilnya kurang dari 100");
            } else {
                System.out.println("Hasilnya lebih dari 100");
            }

        } else if (pilihan.equals("2")) {
            System.out.print("Masukkan Panjang : ");
            panjang = input.nextInt();
            System.out.print("Masukkan lebar : ");
            lebar = input.nextInt();
            keliling = (panjang + lebar) * 2;
            System.out.println("Keliling segi 4 dengan panjang " + panjang + "cm " + "dan lebar " + lebar + "cm " + "adalah " + keliling + "cm");

            if (keliling < 100) {
                System.out.println("Hasilnya kurang dari 100");
            } else {
                System.out.println("Hasilnya lebih dari 100");
            }

        } else if (pilihan.equals("3")) {
            System.out.print("Masukkan Panjang : ");
            panjang = input.nextInt();  
            System.out.print("Masukkan lebar : ");
            lebar = input.nextInt();
            System.out.print("Masukkan tinggi : ");
            tinggi = input.nextInt();
            volume = panjang * lebar * tinggi;
            System.out.println("Volume balok dengan panjang " + panjang + "cm" + ", lebar " + lebar + "cm" + "dan tinggi " + tinggi + "cm" + volume + "cm3");

            if (volume < 100) {
                System.out.println("Hasilnya kurang dari 100");
            } else {
                System.out.println("Hasilnya lebih dari 100");
            }
            
        } else {
            System.out.println("Maaf, pilihan anda tidak valid");
            
        } input.close();
    }

}

