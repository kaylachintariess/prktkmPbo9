package Pertemuan9;

public class Kubus {
    private double sisi;

    public Kubus(double sisi) {
        this.sisi = sisi;
    }

    public double hitungVolume() {
        return this.sisi * this.sisi * this.sisi;
    }
}