package SupermarketProject;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Greedy {

    public static String buatPaketBudget(int budget) {

        List<Produk> daftarProduk = new ArrayList<>(
                DataProduk.getDaftarAwal()
        );

        daftarProduk.sort(
                Comparator.comparingInt(p -> p.harga)
        );

        StringBuilder hasil = new StringBuilder();

        int sisaBudget = budget;
        int totalBelanja = 0;
        int jumlahProduk = 0;

        hasil.append("=== REKOMENDASI PAKET BUDGET ===\n");
        hasil.append("Budget: Rp").append(budget).append("\n\n");

        for (Produk produk : daftarProduk) {

            if (produk.stok <= 0) {
                continue;
            }

            int jumlah = sisaBudget / produk.harga;

            if (jumlah > produk.stok) {
                jumlah = produk.stok;
            }

            if (jumlah > 0) {

                int subtotal = jumlah * produk.harga;

                hasil.append(produk.nama)
                        .append(" x ")
                        .append(jumlah)
                        .append(" = Rp")
                        .append(subtotal)
                        .append("\n");

                totalBelanja += subtotal;
                sisaBudget -= subtotal;
                jumlahProduk += jumlah;
            }
        }

        hasil.append("\nTotal Produk: ")
                .append(jumlahProduk);

        hasil.append("\nTotal Belanja: Rp")
                .append(totalBelanja);

        hasil.append("\nSisa Budget: Rp")
                .append(sisaBudget);

        return hasil.toString();
    }

    public static String hitungKembalian(
            int totalBelanja, int uangBayar) {

        StringBuilder hasil = new StringBuilder();

        hasil.append("=== PERHITUNGAN KEMBALIAN ===\n");

        if (uangBayar < totalBelanja) {
            hasil.append("Uang pembayaran tidak mencukupi!");
            return hasil.toString();
        }

        int kembalian = uangBayar - totalBelanja;

        hasil.append("Total Belanja: Rp")
                .append(totalBelanja).append("\n");

        hasil.append("Uang Bayar: Rp")
                .append(uangBayar).append("\n");

        hasil.append("Total Kembalian: Rp")
                .append(kembalian).append("\n\n");

        int[] pecahan = {
                100000, 50000, 20000, 10000,
                5000, 2000, 1000, 500, 200, 100
        };

        hasil.append("Rincian Kembalian:\n");

        for (int uang : pecahan) {

            int jumlah = kembalian / uang;

            if (jumlah > 0) {

                hasil.append("Rp")
                        .append(uang)
                        .append(" x ")
                        .append(jumlah)
                        .append("\n");

                kembalian %= uang;
            }
        }

        return hasil.toString();
    }
}
