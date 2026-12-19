package SupermarketProject;

import java.util.List;

public class Searching {

    // LINEAR SEARCH BERDASARKAN KODE PRODUK
    public static Produk linearSearchByKode(List<Produk> data, String kode) {

        for (int i = 0; i < data.size(); i++) {

            Produk p = data.get(i);

            if (p.kode.equalsIgnoreCase(kode)) {

                return p;
            }
        }

        return null;
    }

    // BINARY SEARCH BERDASARKAN ID PRODUK
    public static Produk binarySearchById(List<Produk> data, int id) {

        // Mengurutkan data berdasarkan ID terlebih dahulu
        List<Produk> hasil = Sorting.insertionSortById(data);

        int kiri = 0;

        int kanan = hasil.size() - 1;

        while (kiri <= kanan) {

            int tengah = kiri + (kanan - kiri) / 2;

            Produk p = hasil.get(tengah);

            if (p.id == id) {

                return p;

            } else if (p.id < id) {

                kiri = tengah + 1;

            } else {

                kanan = tengah - 1;
            }
        }

        return null;
    }

    // MENAMPILKAN HASIL PENCARIAN
    public static void tampilkanProduk(Produk p) {

        if (p != null) {

            System.out.println("\n========== PRODUK DITEMUKAN ==========");

            System.out.println("ID       : " + p.id);
            System.out.println("Kode     : " + p.kode);
            System.out.println("Nama     : " + p.nama);
            System.out.println("Kategori : " + p.kategori);
            System.out.println("Harga    : Rp" + p.harga);
            System.out.println("Stok     : " + p.stok);
            System.out.println("Terjual  : " + p.terjual);

            System.out.println("======================================");

        } else {

            System.out.println("\nProduk tidak ditemukan!");
        }
    }
}
