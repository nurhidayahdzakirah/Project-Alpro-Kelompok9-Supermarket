package SupermarketProject;

import java.util.ArrayList;
import java.util.List;

public class Sorting {

    // BUBBLE SORT BERDASARKAN HARGA
    public static List<Produk> bubbleSortByHarga(List<Produk> data) {

        List<Produk> hasil = new ArrayList<>(data);

        int n = hasil.size();

        for (int i = 0; i < n - 1; i++) {

            for (int j = 0; j < n - i - 1; j++) {

                if (hasil.get(j).harga > hasil.get(j + 1).harga) {

                    Produk temp = hasil.get(j);

                    hasil.set(j, hasil.get(j + 1));

                    hasil.set(j + 1, temp);
                }
            }
        }

        return hasil;
    }

    // INSERTION SORT BERDASARKAN NAMA
    public static List<Produk> insertionSortByNama(List<Produk> data) {

        List<Produk> hasil = new ArrayList<>(data);

        for (int i = 1; i < hasil.size(); i++) {

            Produk key = hasil.get(i);

            int j = i - 1;

            while (j >= 0 &&
                    hasil.get(j).nama.compareToIgnoreCase(key.nama) > 0) {

                hasil.set(j + 1, hasil.get(j));

                j--;
            }

            hasil.set(j + 1, key);
        }

        return hasil;
    }

    // INSERTION SORT BERDASARKAN ID
    public static List<Produk> insertionSortById(List<Produk> data) {

        List<Produk> hasil = new ArrayList<>(data);

        for (int i = 1; i < hasil.size(); i++) {

            Produk key = hasil.get(i);

            int j = i - 1;

            while (j >= 0 && hasil.get(j).id > key.id) {

                hasil.set(j + 1, hasil.get(j));

                j--;
            }

            hasil.set(j + 1, key);
        }

        return hasil;
    }

    // MENAMPILKAN DATA PRODUK
    public static void tampilkanHasil(List<Produk> data) {

        System.out.println("\n==============================================================");
        System.out.println("                 DAFTAR PRODUK SUPERMARKET");
        System.out.println("==============================================================");

        System.out.printf("%-5s %-8s %-25s %-15s %-12s %-8s%n",
                "ID", "Kode", "Nama", "Kategori", "Harga", "Stok");

        System.out.println("--------------------------------------------------------------");

        for (Produk p : data) {

            System.out.printf("%-5d %-8s %-25s %-15s Rp%-10d %-8d%n",
                    p.id, p.kode, p.nama, p.kategori, p.harga, p.stok);
        }

        System.out.println("==============================================================");
    }
}
