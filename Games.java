package Pertemuan9;

public class Games extends Produk {
    public Games(String judul, String penulis) {
        super(judul, penulis);
    }

    @Override
    public String getInfoProduk() {
        return "Games : " + super.getInfoProduk();
    }
}