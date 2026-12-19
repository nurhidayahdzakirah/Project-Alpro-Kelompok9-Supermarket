# Project Algoritma Pemrograman  Sistem Pengelolaan Supermarket 
Proyek mata kuliah **Algoritma dan Pemrograman** berbasis **Java Swing** dengan struktur modular per algoritma dan antarmuka bertema soft pink, soft blue, dan cream.

## Struktur File
- `Produk.java` — Model data produk (`id`, `kode`, `nama`, `kategori`, `harga`, `stok`, `terjual`).
- `DataProduk.java` — 25 data *dummy* produk supermarket.
- `Sorting.java` — Algoritma *Sorting* manual: **Bubble Sort** (Harga) dan **Insertion Sort** (Nama & ID).
- `Searching.java` — **Linear Search** (Kode Produk) dan **Binary Search** (ID Produk).
- `SupermarketBST.java` — **Binary Search Tree** (*Search*, *Inorder Traversal*, *Predecessor*, dan *Successor*).
- `Greedy.java` — Rekomendasi paket belanja sesuai *budget* dan perhitungan kembalian kasir (pecahan Rupiah).
- `HuffmanCoding.java` — Pembentukan pohon Huffman, tabel frekuensi/kode biner, *encoding*, dan rasio kompresi.
- `DenahGraph.java` — Representasi denah 9 zona lorong supermarket dengan **BFS** dan **Dijkstra**.
- `MainGUI.java` — Antarmuka utama berbasis Java Swing.

## Cara Menjalankan
Pastikan seluruh file berada di dalam folder `SupermarketProject`, lalu buka terminal di **folder induk** (di luar folder `SupermarketProject`) dan jalankan:

```bash
javac SupermarketProject/*.java
java SupermarketProject.MainGUI
