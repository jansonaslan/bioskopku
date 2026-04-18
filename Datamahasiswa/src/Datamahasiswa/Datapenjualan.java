package Datamahasiswa;

import java.util.Scanner;

public class Datapenjualan {
    
    public static void main(String[] args){
        String nama_pembeli;
        String nama_barang;
        String metode_pembayaran;
        String tanggal_pembelian;

        int jumlah_barang_yang_dibeli;

        Double harga_satuan;
        Double total_harga;

        try (Scanner input = new Scanner(System.in)) {

            System.out.println(" ====== Data Penjualan ====== ");
            System.out.println("Kios Dahlia");

            System.out.print("Nama Pembeli : ");
            nama_pembeli = input.nextLine();

            System.out.print("Nama Barang : ");
            nama_barang = input.nextLine();

            System.out.print("Metode Pembayaran : ");
            metode_pembayaran = input.nextLine();

            System.out.print("Tanggal Pembelian : ");
            tanggal_pembelian = input.nextLine();

            System.out.print("Jumlah Barang Yang Dibeli : ");
            jumlah_barang_yang_dibeli = input.nextInt();
            input.nextLine();

            System.out.print("Harga Satuan : ");
            harga_satuan = input.nextDouble();

            System.out.print("Total Harga : ");
            total_harga = input.nextDouble();

            System.out.println("--------------------------");
            System.out.println("Nama Pembeli : " + nama_pembeli);
            System.out.println("Nama Makanan : " + nama_barang);
            System.out.println("Metode Pembayaran : " + metode_pembayaran);
            System.out.println("Tanggal Pembelian : " + tanggal_pembelian);
            System.out.println("Jumlah Barang Yang Dibeli : " + jumlah_barang_yang_dibeli);
            System.out.println("Harga Satuan : " + harga_satuan);
            System.out.println("Total Harga : " + total_harga);

        }
    }
}
