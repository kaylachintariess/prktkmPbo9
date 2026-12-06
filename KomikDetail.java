package Pertemuan9;

public class KomikDetail extends Produk {
    public int jumlahHalaman;

    public KomikDetail(int jumlahHalaman, String judul, String penulis) {
        super(judul, penulis);
        this.jumlahHalaman = jumlahHalaman;
    }

    @Override
    public String getInfoProduk() {
        return "Komik : " + super.getInfoProduk() + " - " + this.jumlahHalaman + " Halaman.";
    }
}