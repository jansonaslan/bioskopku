package Datamahasiswa;

import java.util.Scanner;

public class Datamahasiswa {
    
    public static void main(String[] args){
        String nama_lengkap;
        String NIM;
        String umur;
        int kode_kelas = 457;
        int tahun_masuk;
        int semester;
        String jurusan;
        String fakultas;
        String universitas;

        Scanner input = new Scanner(System.in);

        System.out.println("===== Screening Data Mahasiswa Kelas PBO =====");

        System.out.print("Nama Lengkap : ");
        nama_lengkap = input.nextLine();

        System.out.print("NIM : ");
        NIM = input.nextLine();

        System.out.print("Umur : ");
        umur = input.nextLine();
    
        System.out.print("Kode Kelas : ");
        kode_kelas = input.nextInt();

        System.out.print("Tahun Masuk : ");
        tahun_masuk = input.nextInt();

        System.out.print("Semester : ");
        semester = input.nextInt();
        input.nextLine();

        System.out.print("Jurusan : ");
        jurusan = input.nextLine();

        System.out.print("Fakultas : ");
        fakultas = input.nextLine();

        System.out.print("Universitas : ");
        universitas = input.nextLine();

        System.out.println("--------------------------");
        System.out.println("Nama Lengkap : " + nama_lengkap);
        System.out.println("NIM : " + NIM);
        System.out.println("Umur : " + umur + "tahun ");
        System.out.println("Kode Kelas : " + "FTI " + kode_kelas);
        System.out.println("Tahun Masuk : " + tahun_masuk);
        System.out.println("Semester : " + semester);
        System.out.println("Jurusan : " + jurusan);
        System.out.println("Fakultas : " + fakultas);
        System.out.println("Universitas : " + universitas);

        if (kode_kelas == 457) {
            System.out.println("Kamu adalah anak kelas PBO A");
        } else if (kode_kelas == 458) {
            System.out.println("Kamu adalah anak kelas PBO B");
        } else if (kode_kelas == 459) {
            System.out.println("Kamu adalah anak kelas PBO C");
        } else if (kode_kelas == 460) {
            System.out.println("Kamu adalah anak kelas PBO D");
        } else if (kode_kelas == 461) {
            System.out.println("Kamu adalah anak kelas PBO E");
        } else {
            System.out.println("Maaf, kamu bukan bagian dari kelas PBO");
        }

        input.close();
    }
}