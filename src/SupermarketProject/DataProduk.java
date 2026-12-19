package SupermarketProject;

import java.util.ArrayList;
import java.util.List;

public class DataProduk {
    public static List<Produk> getDaftarAwal() {
        List<Produk> list = new ArrayList<>();
        list.add(new Produk(113, "MYK01", "Minyak Goreng 2L",        "Sembako",      34000,  45, 180));
        list.add(new Produk(106, "BRS01", "Beras Premium 5kg",       "Sembako",      74000,  30, 210));
        list.add(new Produk(119, "SBN01", "Sabun Mandi Cair 450ml",  "Kebersihan",   26000,  50, 140));
        list.add(new Produk(103, "GLP01", "Gula Pasir 1kg",          "Sembako",      17500,  60, 195));
        list.add(new Produk(109, "MIE01", "Mie Instan Goreng 5pcs",  "Makanan",      15500,  90, 320));
        list.add(new Produk(116, "KCP01", "Kecap Manis 550ml",       "Makanan",      22000,  40, 130));
        list.add(new Produk(122, "DTJ01", "Deterjen Bubuk 800g",     "Kebersihan",   21500,  55, 165));
        list.add(new Produk(101, "AIR01", "Air Mineral 600ml",       "Minuman",       3500, 150, 410));
        list.add(new Produk(104, "TLR01", "Telur Ayam 1kg",          "Sembako",      29000,  35, 240));
        list.add(new Produk(107, "SSU01", "Susu UHT Full Cream 1L",  "Minuman",      19500,  48, 175));
        list.add(new Produk(111, "TEH01", "Teh Celup 25pcs",         "Minuman",       8500,  80, 150));
        list.add(new Produk(114, "KPI01", "Kopi Instan 10sachet",    "Minuman",      16000,  70, 230));
        list.add(new Produk(117, "SAU01", "Saus Sambal 335ml",       "Makanan",      14000,  42, 115));
        list.add(new Produk(120, "SMP01", "Sampo Anti Ketombe",      "Kebersihan",   28000,  38, 110));
        list.add(new Produk(124, "TSU01", "Tisu Wajah 250sheet",     "Rumah Tangga", 15000,  65, 190));
        list.add(new Produk(102, "GRM01", "Garam Halus 500g",        "Sembako",       5000, 100, 160));
        list.add(new Produk(105, "TPG01", "Tepung Terigu 1kg",       "Sembako",      12500,  55, 135));
        list.add(new Produk(108, "RTI01", "Roti Tawar Kupas",        "Makanan",      18000,  25, 160));
        list.add(new Produk(110, "KJU01", "Keju Cheddar 165g",       "Makanan",      23500,  28,  95));
        list.add(new Produk(112, "MRG01", "Margarin Serbaguna 200g", "Sembako",       9500,  62, 145));
        list.add(new Produk(115, "BSK01", "Biskuit Cokelat 130g",    "Makanan",      11000,  75, 205));
        list.add(new Produk(118, "JUS01", "Jus Jeruk Kemasan 1L",    "Minuman",      24000,  32,  85));
        list.add(new Produk(121, "PST01", "Pasta Gigi 190g",         "Kebersihan",   16500,  58, 170));
        list.add(new Produk(123, "NYK01", "Obat Nyamuk Semprot",     "Rumah Tangga", 36000,  20,  75));
        list.add(new Produk(125, "SRD01", "Sarden Kaleng 425g",      "Makanan",      25000,  36, 105));
        return list;
    }
}
