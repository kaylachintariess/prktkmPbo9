package Pertemuan9;

public class BangunDatar {
    protected double alas;
    protected double tinggi;

    public BangunDatar(double alas, double tinggi) {
        this.alas = alas;
        this.tinggi = tinggi;
    }

    protected double hitungLuas() {
        return 0.5 * this.alas * this.tinggi;
    }
}