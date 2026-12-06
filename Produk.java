package Pertemuan9;

public class Produk {
    public String judul;
    public String penulis;

    public Produk(String judul, String penulis) {
        this.judul = judul;
        this.penulis = penulis;
    }

    public String getInfoProduk() {
        return this.judul + " | " + this.penulis;
    }
}