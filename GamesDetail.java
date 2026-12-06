package Pertemuan9;

public class GamesDetail extends Produk {
    public int waktuMain;

    public GamesDetail(int waktuMain, String judul, String penulis) {
        super(judul, penulis);
        this.waktuMain = waktuMain;
    }

    @Override
    public String getInfoProduk() {
        return "Games: " + super.getInfoProduk() + " ~ " + this.waktuMain + " Jam.";
    }
}