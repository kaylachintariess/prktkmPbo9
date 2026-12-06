package Pertemuan9;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== SOAL 1 ===");
        ContohHwn hewan = new ContohHwn();
        hewan.macamHewan();
        hewan.tampilContoh();

        System.out.println("\n=== SOAL 2 ===");
        Segitiga segitiga = new Segitiga(10, 6);
        segitiga.tampilLuas();

        System.out.println("\n=== SOAL 3 ===");
        Kubus kubus = new Kubus(4);
        System.out.println("Volume kubus: " + kubus.hitungVolume());

        System.out.println("\n=== SOAL 4 ===");
        Kucing kucing = new Kucing();
        kucing.nama = "Mochi";
        System.out.println("HewanSoal4 : " + kucing.nama());
        System.out.println(kucing.nama());

        System.out.println("\n=== SOAL 5 ===");
        Komik komik1 = new Komik("Naruto", "Masashi Kishimoto");
        Games game1 = new Games("Uncharted", "Neil Druckmann");
        System.out.println(komik1.getInfoProduk());
        System.out.println(game1.getInfoProduk());

        System.out.println("\n=== SOAL 6 ===");
        KomikDetail komik2 = new KomikDetail(100, "Naruto", "Masashi Kishimoto");
        GamesDetail game2 = new GamesDetail(50, "Uncharted", "Neil Druckmann");
        System.out.println(komik2.getInfoProduk());
        System.out.println(game2.getInfoProduk());
    }
}