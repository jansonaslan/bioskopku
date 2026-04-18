package Datamahasiswa;

import java.util.ArrayList;
import java.util.Scanner;

class Barang {
    String nama;
    String harga;
    String stock;

    Barang(String nama, String harga, String stock) {
        this.nama = nama;
        this.harga = harga;
        this.stock = stock;
    }

    void tambahstock(int jumlah) {
        this.stock += jumlah;
    }

    void tampilkan() {
        System.out.println("Nama : " + nama + ", Harga : " + harga + ", Stock : " + stock);

    }
}

public class KiosDahlia {
    
    public static void main(String[] args){
        ArrayList<Barang> daftarBarang = new ArrayList<>();
        Scanner input = new Scanner(System.in);
        int pilihan;

        do {
            System.out.println("---------Kios Dahlia---------");
            System.out.println("1. Tambah Stock");
            System.out.println("2. Cek Stock");
            System.out.println("3. Keluar");
            System.out.print("Pilih menu : ");
            pilihan = input.nextLine();
            input.nextLine();

            switch (pilihan) {
                case 1:
                    tambahstock(daftarBarang, input);
                    break;
                case 2:
                    cekStock(daftarBarang);
                    break;
                case 3:
                    System.out.println("Terima Kasih");
                    break;
                default:
                    System.out.println("Maaf, pilihan tidak valid");
            }
        } while (pilihan !=3);

        input.close();
    }

    static void tambahStock(ArrayList<Barang> daftarBarang, Scanner input) {
        System.out.print("Nama Barang : ");
        String nama = input.nextLine();
        System.out.print("Harga : ");
        String harga = input.nextLine();
        System.out.print("Jumlah Stock yang ditambah : ");
        int jumlah = input.nextInt();
        input.nextInt();

        boolean found = false;
        for (Barang b : daftarBarang) {
            if (b.nama.equalsIgnoreCase(nama)) {
                found = true;
                break;
            }
        }
        if (!found) {
            daftarBarang.add(new Barang(nama, harga, jumlah));
        }
        System.out.println("Stock telah ditambahkan");
    }

    static void cekStock(ArrayList<Barang> daftarBarang) {
        if (daftarBarang.isEmpty()) {
            System.out.println("Tidak ada barang");
        } else {
            System.out.println("===== Daftar Stock =====");
            for (Barang b : daftarBarang) {
                b.tampilkan();
            }
        }
    }
}

