package Pertemuan9;

public class Komik extends Produk {
    public Komik(String judul, String penulis) {
        super(judul, penulis);
    }

    @Override
    public String getInfoProduk() {
        return "Komik : " + super.getInfoProduk();
    }
}