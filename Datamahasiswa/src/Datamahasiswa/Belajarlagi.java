package Datamahasiswa;

class Bioskop {

    String judul_film;
    String genre;
    int durasi_jam;
    int durasi_menit;
    String tanggal_tayang;

    Bioskop (String judul_film, String genre, int durasi_jam, int durasi_menit, String tanggal_tayang) {

            this.judul_film = judul_film;
            this.genre = genre;
            this.durasi_jam = durasi_jam;
            this.durasi_menit = durasi_menit;
            this.tanggal_tayang = tanggal_tayang;
    }

    void tampilkan() {
        System.out.println("Judul Film : " + this.judul_film);
        System.out.println("Genre : " + this.genre);
        System.out.println("Durasi : " + this.durasi_jam + "h" + this.durasi_menit + "m");
        System.out.println("Tanggal Tayang : " + this.tanggal_tayang);
        System.out.println("-------------------------");
    }
}

public class Belajarlagi {
    public static void main(String[] args) {
        Bioskop film1 = new Bioskop ("Avatar 3", "Action, Slice of Life", 3, 17,"17 Desember 2025");
        Bioskop film2 = new Bioskop ("The Nun 2", "Horor", 1, 50,"6 September 2023");
        film1.tampilkan();
        film2.tampilkan();
    }
}
        


        
    
