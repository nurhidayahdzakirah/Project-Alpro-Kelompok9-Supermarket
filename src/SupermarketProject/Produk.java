package SupermarketProject;

public class Produk {
    public int id;
    public String kode;
    public String nama;
    public String kategori;
    public int harga;
    public int stok;
    public int terjual;

    public Produk(int id, String kode, String nama, String kategori, int harga, int stok, int terjual) {
        this.id = id;
        this.kode = kode;
        this.nama = nama;
        this.kategori = kategori;
        this.harga = harga;
        this.stok = stok;
        this.terjual = terjual;
    }
}
