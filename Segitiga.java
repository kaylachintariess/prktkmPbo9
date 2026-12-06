package Pertemuan9;

public class Segitiga extends BangunDatar {
    public Segitiga(double alas, double tinggi) {
        super(alas, tinggi);
    }

    public void tampilLuas() {
        System.out.println("Luas segitiga: " + hitungLuas());
    }
}