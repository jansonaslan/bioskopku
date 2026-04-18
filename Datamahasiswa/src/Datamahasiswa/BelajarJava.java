package Datamahasiswa;

class Mahasiswaa {
    String nama_lengkap;
    String NIM;
    String jurusan;
    String fakultas;
    String universitas;

    Mahasiswaa (String nama_lengkap, String NIM, String jurusan, String fakultas, String universitas) {
        this.nama_lengkap = nama_lengkap;
        this.NIM = NIM;
        this.jurusan = jurusan;
        this.fakultas = fakultas;
        this.universitas = universitas;
    }

    void tampilkan() {
        System.out.println(this.nama_lengkap);
        System.out.println(this.NIM);
        System.out.println(this.jurusan);
        System.out.println(this.fakultas);
        System.out.println(this.universitas);
        System.out.println("----------------------");
        }
    }

    public class BelajarJava {
        public static void main(String[] args) {
        Mahasiswaa mahasiswa1 = new Mahasiswaa ("Christian Janson", "682025029", "Sistem Informasi", "Fakultas Teknologi Informasi", "Universitas Kristen Satya Wacana");
        mahasiswa1.tampilkan();
    }
}

