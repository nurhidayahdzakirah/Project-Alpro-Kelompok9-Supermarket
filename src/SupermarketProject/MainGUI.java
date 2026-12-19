package SupermarketProject;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.text.NumberFormat;
import java.util.*;
import java.util.List;

public class MainGUI extends JFrame {

    private static final Color WARNA_HEADER    = new Color(236, 179, 198); // Soft blush pink
    private static final Color WARNA_SIDEBAR   = new Color(252, 245, 236); // Soft cream
    private static final Color WARNA_BTN_MENU  = new Color(247, 224, 232); // Soft pink
    private static final Color WARNA_BTN_AKTIF = new Color(147, 197, 253); // Soft powder blue
    private static final Color WARNA_BG        = new Color(255, 250, 243); // Warm cream
    private static final Color WARNA_KARTU     = new Color(255, 253, 250); // Warm white
    private static final Color WARNA_TEKS      = new Color(51, 56, 76);    // Dark slate
    private static final Color WARNA_BIRU_BTN  = new Color(108, 160, 220); // Soft blue
    private static final Color WARNA_BIRU_ALT  = new Color(125, 176, 214); // Soft sky blue
    private static final Color WARNA_PINK_BTN  = new Color(219, 134, 162); // Soft rose pink
    private static final Color WARNA_MAUVE_BTN = new Color(196, 138, 172); // Soft mauve pink
    private static final Color WARNA_TAUPE_BTN = new Color(148, 138, 156); // Warm taupe
    private static final Color WARNA_INFO      = new Color(68, 110, 162);  // Readable soft blue

    private static final Font FONT_JUDUL    = new Font("SansSerif", Font.BOLD, 18);
    private static final Font FONT_SUBJUDUL = new Font("SansSerif", Font.BOLD, 14);
    private static final Font FONT_BIASA    = new Font("SansSerif", Font.PLAIN, 13);
    private static final Font FONT_MONO     = new Font("Monospaced", Font.PLAIN, 12);

    private static final NumberFormat RUPIAH = NumberFormat.getInstance(new Locale("id", "ID"));

    private final List<Produk> daftarProduk = new ArrayList<>(DataProduk.getDaftarAwal());
    private final SupermarketBST bst = new SupermarketBST();
    private final DenahGraph denah = new DenahGraph();

    private final CardLayout cardLayout = new CardLayout();
    private final JPanel panelKonten = new JPanel(cardLayout);
    private final List<JButton> menuButtons = new ArrayList<>();
    private final JLabel lblStatus = new JLabel("Siap digunakan");

    private DefaultTableModel modelProdukUtama, modelSort, modelSearch, modelBST;
    private JLabel lblTotalUtama;
    private JComboBox<String> cmbHuffmanProduk;
    private JLabel lblHasilBST;

    public MainGUI() {
        for (Produk p : daftarProduk) {
            bst.insert(p);
        }

        setTitle("Sistem Pengelolaan Supermarket — Project ALPRO");
        setSize(1080, 660);
        setMinimumSize(new Dimension(920, 560));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        add(buatHeader(), BorderLayout.NORTH);
        add(buatSidebar(), BorderLayout.WEST);

        panelKonten.setBackground(WARNA_BG);
        panelKonten.add(buatPanelDataProduk(), "DATA");
        panelKonten.add(buatPanelSorting(), "SORT");
        panelKonten.add(buatPanelSearching(), "SEARCH");
        panelKonten.add(buatPanelBST(), "BST");
        panelKonten.add(buatPanelGreedy(), "GREEDY");
        panelKonten.add(buatPanelHuffman(), "HUFFMAN");
        panelKonten.add(buatPanelGraph(), "GRAPH");
        add(panelKonten, BorderLayout.CENTER);

        JPanel footer = new JPanel(new BorderLayout());
        footer.setBackground(new Color(245, 235, 228));
        footer.setBorder(new EmptyBorder(6, 14, 6, 14));
        lblStatus.setFont(new Font("SansSerif", Font.PLAIN, 12));
        lblStatus.setForeground(new Color(51, 65, 85));
        footer.add(lblStatus, BorderLayout.WEST);
        add(footer, BorderLayout.SOUTH);

        pilihMenu(0, "DATA");
    }

    private JPanel buatHeader() {
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(WARNA_HEADER);
        header.setBorder(new EmptyBorder(14, 20, 14, 20));

        JLabel title = new JLabel("SISTEM PENGELOLAAN SUPERMARKET");
        title.setFont(new Font("SansSerif", Font.BOLD, 20));
        title.setForeground(new Color(55, 48, 72));

        JLabel subtitle = new JLabel("Project Algoritma & Pemrograman  •  Sorting, Searching, BST, Greedy, Huffman, Graph");
        subtitle.setFont(new Font("SansSerif", Font.PLAIN, 12));
        subtitle.setForeground(new Color(88, 76, 104));

        JPanel kiri = new JPanel(new GridLayout(2, 1, 0, 2));
        kiri.setOpaque(false);
        kiri.add(title);
        kiri.add(subtitle);
        header.add(kiri, BorderLayout.WEST);
        return header;
    }

    private JPanel buatSidebar() {
        JPanel sidebar = new JPanel();
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));
        sidebar.setBackground(WARNA_SIDEBAR);
        sidebar.setPreferredSize(new Dimension(210, 0));
        sidebar.setBorder(new EmptyBorder(16, 10, 16, 10));

        String[][] items = {
            {"Data Produk", "DATA"},
            {"Sorting (Manual)", "SORT"},
            {"Searching", "SEARCH"},
            {"Binary Search Tree", "BST"},
            {"Greedy Algorithm", "GREEDY"},
            {"Huffman Coding", "HUFFMAN"},
            {"Graph Denah", "GRAPH"}
        };

        for (int i = 0; i < items.length; i++) {
            final int idx = i;
            final String card = items[i][1];
            JButton btn = new JButton(items[i][0]);
            btn.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));
            btn.setAlignmentX(Component.LEFT_ALIGNMENT);
            btn.setHorizontalAlignment(SwingConstants.LEFT);
            btn.setFont(new Font("SansSerif", Font.BOLD, 13));
            btn.setForeground(WARNA_TEKS);
            btn.setBackground(WARNA_BTN_MENU);
            btn.setFocusPainted(false);
            btn.setBorder(new EmptyBorder(8, 14, 8, 14));
            btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
            btn.addActionListener(e -> pilihMenu(idx, card));
            menuButtons.add(btn);
            sidebar.add(btn);
            sidebar.add(Box.createRigidArea(new Dimension(0, 8)));
        }

        sidebar.add(Box.createVerticalGlue());
        JButton btnKeluar = new JButton("Keluar");
        btnKeluar.setMaximumSize(new Dimension(Integer.MAX_VALUE, 38));
        btnKeluar.setAlignmentX(Component.LEFT_ALIGNMENT);
        btnKeluar.setFont(new Font("SansSerif", Font.BOLD, 13));
        btnKeluar.setForeground(Color.WHITE);
        btnKeluar.setBackground(new Color(210, 122, 132));
        btnKeluar.setFocusPainted(false);
        btnKeluar.setBorder(new EmptyBorder(8, 14, 8, 14));
        btnKeluar.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btnKeluar.addActionListener(e -> dispose());
        sidebar.add(btnKeluar);
        return sidebar;
    }

    private void pilihMenu(int idx, String cardName) {
        for (int i = 0; i < menuButtons.size(); i++) {
            menuButtons.get(i).setBackground(i == idx ? WARNA_BTN_AKTIF : WARNA_BTN_MENU);
        }
        cardLayout.show(panelKonten, cardName);
        lblStatus.setText("Menu aktif: " + menuButtons.get(idx).getText() + "  •  Total produk: " + daftarProduk.size());
    }

    private DefaultTableModel buatModelTabelProduk() {
        return new DefaultTableModel(new String[]{"ID", "Kode", "Nama Produk", "Kategori", "Harga", "Stok", "Terjual"}, 0) {
            @Override
            public boolean isCellEditable(int row, int col) { return false; }
        };
    }

    private JTable buatTabelProduk(DefaultTableModel model) {
        JTable tabel = new JTable(model);
        tabel.setFont(FONT_BIASA);
        tabel.setRowHeight(26);
        tabel.getTableHeader().setFont(new Font("SansSerif", Font.BOLD, 12));
        tabel.getTableHeader().setBackground(new Color(219, 234, 254));
        tabel.getTableHeader().setForeground(WARNA_TEKS);
        tabel.setSelectionBackground(new Color(252, 224, 235));
        tabel.setSelectionForeground(WARNA_TEKS);
        tabel.setGridColor(new Color(238, 228, 218));

        DefaultTableCellRenderer tengah = new DefaultTableCellRenderer();
        tengah.setHorizontalAlignment(SwingConstants.CENTER);
        DefaultTableCellRenderer kanan = new DefaultTableCellRenderer();
        kanan.setHorizontalAlignment(SwingConstants.RIGHT);

        tabel.getColumnModel().getColumn(0).setPreferredWidth(50);
        tabel.getColumnModel().getColumn(0).setCellRenderer(tengah);
        tabel.getColumnModel().getColumn(1).setPreferredWidth(70);
        tabel.getColumnModel().getColumn(1).setCellRenderer(tengah);
        tabel.getColumnModel().getColumn(2).setPreferredWidth(210);
        tabel.getColumnModel().getColumn(3).setPreferredWidth(115);
        tabel.getColumnModel().getColumn(4).setPreferredWidth(110);
        tabel.getColumnModel().getColumn(4).setCellRenderer(kanan);
        tabel.getColumnModel().getColumn(5).setPreferredWidth(60);
        tabel.getColumnModel().getColumn(5).setCellRenderer(tengah);
        tabel.getColumnModel().getColumn(6).setPreferredWidth(70);
        tabel.getColumnModel().getColumn(6).setCellRenderer(tengah);
        return tabel;
    }

    private void isiTabel(DefaultTableModel model, List<Produk> list) {
        model.setRowCount(0);
        for (Produk p : list) {
            model.addRow(new Object[]{
                p.id, p.kode, p.nama, p.kategori,
                "Rp " + RUPIAH.format(p.harga), p.stok, p.terjual
            });
        }
    }

    private JButton buatTombolAksi(String teks, Color warna) {
        JButton b = new JButton(teks);
        b.setFont(new Font("SansSerif", Font.BOLD, 12));
        b.setForeground(Color.WHITE);
        b.setBackground(warna);
        b.setFocusPainted(false);
        b.setBorder(new EmptyBorder(8, 14, 8, 14));
        b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return b;
    }

    private JPanel buatWrapperHalaman(String judul, String deskripsi) {
        JPanel p = new JPanel(new BorderLayout(0, 12));
        p.setBackground(WARNA_BG);
        p.setBorder(new EmptyBorder(18, 20, 18, 20));
        JPanel head = new JPanel(new GridLayout(2, 1, 0, 2));
        head.setOpaque(false);
        JLabel lblJ = new JLabel(judul);
        lblJ.setFont(FONT_JUDUL);
        lblJ.setForeground(WARNA_TEKS);
        JLabel lblD = new JLabel(deskripsi);
        lblD.setFont(FONT_BIASA);
        lblD.setForeground(new Color(100, 116, 139));
        head.add(lblJ);
        head.add(lblD);
        p.add(head, BorderLayout.NORTH);
        return p;
    }

    private List<Produk> getInorderProdukDariBST() {
        String output = tangkapInorderBST();
        List<Produk> hasil = new ArrayList<>();
        for (String baris : output.split("R")) {
            baris = baris.trim();
            if (baris.startsWith("ID:")) {
                int end = baris.indexOf('|');
                String idStr = (end > 0 ? baris.substring(3, end) : baris.substring(3)).trim();
                try {
                    Produk p = bst.search(Integer.parseInt(idStr));
                    if (p != null) hasil.add(p);
                } catch (NumberFormatException ignored) { }
            }
        }
        return hasil;
    }

    private String tangkapInorderBST() {
        PrintStream outAsli = System.out;
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        try (PrintStream ps = new PrintStream(baos, true, StandardCharsets.UTF_8)) {
            System.setOut(ps);
            bst.inorder();
        } finally {
            System.setOut(outAsli);
        }
        return baos.toString(StandardCharsets.UTF_8);
    }

    private JPanel buatPanelDataProduk() {
        JPanel panel = buatWrapperHalaman("Data Produk Supermarket",
                "Menampilkan seluruh katalog produk dari DataProduk.java dan fitur tambah produk baru.");

        modelProdukUtama = buatModelTabelProduk();
        isiTabel(modelProdukUtama, daftarProduk);
        JTable tabel = buatTabelProduk(modelProdukUtama);

        JPanel toolbar = new JPanel(new BorderLayout());
        toolbar.setOpaque(false);
        lblTotalUtama = new JLabel("Total Data: " + daftarProduk.size() + " produk");
        lblTotalUtama.setFont(FONT_SUBJUDUL);
        lblTotalUtama.setForeground(WARNA_TEKS);

        JPanel tombolKanan = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        tombolKanan.setOpaque(false);
        JButton btnRefresh = buatTombolAksi("Muat Ulang", WARNA_TAUPE_BTN);
        btnRefresh.addActionListener(e -> {
            isiTabel(modelProdukUtama, daftarProduk);
            lblTotalUtama.setText("Total Data: " + daftarProduk.size() + " produk");
        });
        JButton btnTambah = buatTombolAksi("+ Tambah Produk", WARNA_PINK_BTN);
        btnTambah.addActionListener(e -> bukaDialogTambahProduk());
        tombolKanan.add(btnRefresh);
        tombolKanan.add(btnTambah);

        toolbar.add(lblTotalUtama, BorderLayout.WEST);
        toolbar.add(tombolKanan, BorderLayout.EAST);

        JPanel kartu = new JPanel(new BorderLayout(0, 10));
        kartu.setBackground(WARNA_KARTU);
        kartu.setBorder(new EmptyBorder(14, 14, 14, 14));
        kartu.add(toolbar, BorderLayout.NORTH);
        kartu.add(new JScrollPane(tabel), BorderLayout.CENTER);
        panel.add(kartu, BorderLayout.CENTER);
        return panel;
    }

    private void bukaDialogTambahProduk() {
        JTextField tfId = new JTextField();
        JTextField tfKode = new JTextField();
        JTextField tfNama = new JTextField();
        JComboBox<String> cbKat = new JComboBox<>(new String[]{
            "Sembako", "Minuman", "Makanan", "Kebersihan", "Rumah Tangga"
        });
        JTextField tfHarga = new JTextField();
        JTextField tfStok = new JTextField();
        JTextField tfTerjual = new JTextField("0");

        JPanel form = new JPanel(new GridLayout(7, 2, 8, 8));
        form.add(new JLabel("ID Produk (unik):")); form.add(tfId);
        form.add(new JLabel("Kode Produk:"));      form.add(tfKode);
        form.add(new JLabel("Nama Produk:"));      form.add(tfNama);
        form.add(new JLabel("Kategori:"));         form.add(cbKat);
        form.add(new JLabel("Harga (Rp):"));       form.add(tfHarga);
        form.add(new JLabel("Stok Awal:"));        form.add(tfStok);
        form.add(new JLabel("Jumlah Terjual:"));   form.add(tfTerjual);

        int res = JOptionPane.showConfirmDialog(this, form, "Tambah Produk Baru",
                JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
        if (res != JOptionPane.OK_OPTION) return;

        try {
            int id = Integer.parseInt(tfId.getText().trim());
            if (bst.search(id) != null) {
                JOptionPane.showMessageDialog(this, "ID " + id + " sudah ada!", "Gagal", JOptionPane.ERROR_MESSAGE);
                return;
            }
            String kode = tfKode.getText().trim();
            String nama = tfNama.getText().trim();
            String kat = (String) cbKat.getSelectedItem();
            int harga = Integer.parseInt(tfHarga.getText().trim());
            int stok = Integer.parseInt(tfStok.getText().trim());
            int terjual = Integer.parseInt(tfTerjual.getText().trim());

            if (kode.isEmpty() || nama.isEmpty() || harga <= 0 || stok < 0 || terjual < 0) {
                JOptionPane.showMessageDialog(this, "Pastikan semua kolom terisi valid.", "Validasi", JOptionPane.WARNING_MESSAGE);
                return;
            }

            Produk baru = new Produk(id, kode, nama, kat, harga, stok, terjual);
            daftarProduk.add(baru);
            bst.insert(baru);

            isiTabel(modelProdukUtama, daftarProduk);
            isiTabel(modelSort, daftarProduk);
            isiTabel(modelSearch, daftarProduk);
            lblTotalUtama.setText("Total Data: " + daftarProduk.size() + " produk");
            if (cmbHuffmanProduk != null) {
                cmbHuffmanProduk.addItem(id + " - " + nama);
            }
            if (modelBST != null) {
                isiTabel(modelBST, getInorderProdukDariBST());
            }
            lblStatus.setText("Produk \"" + nama + "\" ditambahkan ke daftar & BST.");
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "ID, Harga, Stok, dan Terjual harus berupa angka.", "Input Salah", JOptionPane.ERROR_MESSAGE);
        }
    }

    private JPanel buatPanelSorting() {
        JPanel panel = buatWrapperHalaman("Sorting Produk (Algoritma Manual)",
                "Menggunakan Sorting.java: Bubble Sort (Harga) dan Insertion Sort (Nama & ID).");

        modelSort = buatModelTabelProduk();
        isiTabel(modelSort, daftarProduk);
        JTable tabel = buatTabelProduk(modelSort);

        JLabel lblInfo = new JLabel("Pilih metode pengurutan di atas.");
        lblInfo.setFont(FONT_BIASA);
        lblInfo.setForeground(WARNA_INFO);

        JPanel bar = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 6));
        bar.setOpaque(false);

        JButton bHarga = buatTombolAksi("Bubble Sort: Harga", WARNA_BIRU_BTN);
        bHarga.addActionListener(e -> {
            isiTabel(modelSort, Sorting.bubbleSortByHarga(daftarProduk));
            lblInfo.setText("Hasil: Bubble Sort berdasarkan Harga (Termurah -> Termahal)");
        });

        JButton bNama = buatTombolAksi("Insertion Sort: Nama (A-Z)", WARNA_PINK_BTN);
        bNama.addActionListener(e -> {
            isiTabel(modelSort, Sorting.insertionSortByNama(daftarProduk));
            lblInfo.setText("Hasil: Insertion Sort berdasarkan Nama Produk (A -> Z)");
        });

        JButton bId = buatTombolAksi("Insertion Sort: ID", WARNA_BIRU_ALT);
        bId.addActionListener(e -> {
            isiTabel(modelSort, Sorting.insertionSortById(daftarProduk));
            lblInfo.setText("Hasil: Insertion Sort berdasarkan ID Produk");
        });

        JButton bReset = buatTombolAksi("Reset", WARNA_TAUPE_BTN);
        bReset.addActionListener(e -> {
            isiTabel(modelSort, daftarProduk);
            lblInfo.setText("Menampilkan urutan data awal.");
        });

        bar.add(bHarga);
        bar.add(bNama);
        bar.add(bId);
        bar.add(bReset);

        JPanel atas = new JPanel(new BorderLayout(0, 4));
        atas.setOpaque(false);
        atas.add(bar, BorderLayout.NORTH);
        atas.add(lblInfo, BorderLayout.SOUTH);

        JPanel kartu = new JPanel(new BorderLayout(0, 10));
        kartu.setBackground(WARNA_KARTU);
        kartu.setBorder(new EmptyBorder(14, 14, 14, 14));
        kartu.add(atas, BorderLayout.NORTH);
        kartu.add(new JScrollPane(tabel), BorderLayout.CENTER);
        panel.add(kartu, BorderLayout.CENTER);
        return panel;
    }

    private JPanel buatPanelSearching() {
        JPanel panel = buatWrapperHalaman("Searching Produk",
                "Menggunakan Searching.java: Linear Search (Kode Produk) dan Binary Search (ID Produk).");

        modelSearch = buatModelTabelProduk();
        isiTabel(modelSearch, daftarProduk);
        JTable tabel = buatTabelProduk(modelSearch);

        JTextField tfQuery = new JTextField(18);
        tfQuery.setFont(FONT_BIASA);
        JLabel lblHasil = new JLabel("Masukkan Kode (contoh: MYK01) atau ID (contoh: 113).");
        lblHasil.setFont(FONT_BIASA);
        lblHasil.setForeground(WARNA_INFO);

        JPanel bar = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 6));
        bar.setOpaque(false);
        bar.add(new JLabel("Kode / ID:"));
        bar.add(tfQuery);

        JButton bKode = buatTombolAksi("Linear: Kode", WARNA_BIRU_BTN);
        bKode.addActionListener(e -> {
            String kode = tfQuery.getText().trim();
            Produk found = Searching.linearSearchByKode(daftarProduk, kode);
            if (found != null) {
                isiTabel(modelSearch, Collections.singletonList(found));
                lblHasil.setText("Linear Search: Kode \"" + kode + "\" ditemukan (" + found.nama + ").");
            } else {
                isiTabel(modelSearch, Collections.emptyList());
                lblHasil.setText("Linear Search: Kode \"" + kode + "\" tidak ditemukan.");
            }
        });

        JButton bBin = buatTombolAksi("Binary: ID", WARNA_PINK_BTN);
        bBin.addActionListener(e -> {
            try {
                int id = Integer.parseInt(tfQuery.getText().trim());
                Produk found = Searching.binarySearchById(daftarProduk, id);
                if (found != null) {
                    isiTabel(modelSearch, Collections.singletonList(found));
                    lblHasil.setText("Binary Search: ID " + id + " ditemukan (" + found.nama + ").");
                } else {
                    isiTabel(modelSearch, Collections.emptyList());
                    lblHasil.setText("Binary Search: ID " + id + " tidak ditemukan.");
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Untuk Binary Search, masukkan ID berupa angka.", "Format ID", JOptionPane.WARNING_MESSAGE);
            }
        });

        JButton bReset = buatTombolAksi("Tampilkan Semua", WARNA_TAUPE_BTN);
        bReset.addActionListener(e -> {
            isiTabel(modelSearch, daftarProduk);
            lblHasil.setText("Menampilkan seluruh " + daftarProduk.size() + " produk.");
        });

        bar.add(bKode);
        bar.add(bBin);
        bar.add(bReset);

        JPanel atas = new JPanel(new BorderLayout(0, 4));
        atas.setOpaque(false);
        atas.add(bar, BorderLayout.NORTH);
        atas.add(lblHasil, BorderLayout.SOUTH);

        JPanel kartu = new JPanel(new BorderLayout(0, 10));
        kartu.setBackground(WARNA_KARTU);
        kartu.setBorder(new EmptyBorder(14, 14, 14, 14));
        kartu.add(atas, BorderLayout.NORTH);
        kartu.add(new JScrollPane(tabel), BorderLayout.CENTER);
        panel.add(kartu, BorderLayout.CENTER);
        return panel;
    }

    private JPanel buatPanelBST() {
        JPanel panel = buatWrapperHalaman("Binary Search Tree (BST)",
                "Menggunakan SupermarketBST.java: Search, Inorder Traversal, Predecessor, dan Successor.");

        modelBST = buatModelTabelProduk();
        isiTabel(modelBST, getInorderProdukDariBST());
        JTable tabel = buatTabelProduk(modelBST);

        JTextField tfId = new JTextField(8);
        tfId.setFont(FONT_BIASA);

        lblHasilBST = new JLabel("Inorder Traversal BST (terurut berdasarkan ID).");
        lblHasilBST.setFont(FONT_BIASA);
        lblHasilBST.setForeground(WARNA_INFO);

        JPanel bar = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 6));
        bar.setOpaque(false);
        bar.add(new JLabel("ID Produk:"));
        bar.add(tfId);

        JButton bSearch = buatTombolAksi("Search ID", WARNA_BIRU_BTN);
        bSearch.addActionListener(e -> jalankanAksiBST(tfId, "SEARCH"));

        JButton bInorder = buatTombolAksi("Inorder Traversal", WARNA_BIRU_ALT);
        bInorder.addActionListener(e -> {
            isiTabel(modelBST, getInorderProdukDariBST());
            lblHasilBST.setText("Inorder Traversal BST: menampilkan seluruh produk terurut berdasarkan ID.");
        });

        JButton bPred = buatTombolAksi("Predecessor", WARNA_PINK_BTN);
        bPred.addActionListener(e -> jalankanAksiBST(tfId, "PRED"));

        JButton bSucc = buatTombolAksi("Successor", WARNA_MAUVE_BTN);
        bSucc.addActionListener(e -> jalankanAksiBST(tfId, "SUCC"));

        bar.add(bSearch);
        bar.add(bInorder);
        bar.add(bPred);
        bar.add(bSucc);

        JPanel atas = new JPanel(new BorderLayout(0, 4));
        atas.setOpaque(false);
        atas.add(bar, BorderLayout.NORTH);
        atas.add(lblHasilBST, BorderLayout.SOUTH);

        JPanel kartu = new JPanel(new BorderLayout(0, 10));
        kartu.setBackground(WARNA_KARTU);
        kartu.setBorder(new EmptyBorder(14, 14, 14, 14));
        kartu.add(atas, BorderLayout.NORTH);
        kartu.add(new JScrollPane(tabel), BorderLayout.CENTER);
        panel.add(kartu, BorderLayout.CENTER);
        return panel;
    }

    private void jalankanAksiBST(JTextField tfId, String mode) {
        try {
            int id = Integer.parseInt(tfId.getText().trim());
            Produk hasil;
            String label;
            if (mode.equals("SEARCH")) {
                hasil = bst.search(id);
                label = "Search ID " + id;
            } else if (mode.equals("PRED")) {
                hasil = bst.predecessor(id);
                label = "Predecessor dari ID " + id;
            } else {
                hasil = bst.successor(id);
                label = "Successor dari ID " + id;
            }
            if (hasil != null) {
                isiTabel(modelBST, Collections.singletonList(hasil));
                lblHasilBST.setText(label + ": [" + hasil.id + "] " + hasil.nama + " (Rp " + RUPIAH.format(hasil.harga) + ")");
            } else {
                isiTabel(modelBST, Collections.emptyList());
                lblHasilBST.setText(label + ": tidak ditemukan.");
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Masukkan ID berupa angka bulat (contoh: 113).", "Input ID", JOptionPane.WARNING_MESSAGE);
        }
    }

    private JPanel buatPanelGreedy() {
        JPanel panel = buatWrapperHalaman("Greedy Algorithm",
                "Menggunakan Greedy.java: Rekomendasi Paket Budget dan Perhitungan Kembalian Kasir.");

        JPanel grid = new JPanel(new GridLayout(1, 2, 14, 0));
        grid.setOpaque(false);

        JPanel kartuKiri = new JPanel(new BorderLayout(0, 10));
        kartuKiri.setBackground(WARNA_KARTU);
        kartuKiri.setBorder(new EmptyBorder(14, 14, 14, 14));

        JTextField tfBudget = new JTextField("50000", 10);
        JButton btnPaket = buatTombolAksi("Hitung Paket", WARNA_BIRU_BTN);
        JPanel formKiri = new JPanel(new FlowLayout(FlowLayout.LEFT, 6, 4));
        formKiri.setOpaque(false);
        formKiri.add(new JLabel("Budget (Rp):"));
        formKiri.add(tfBudget);
        formKiri.add(btnPaket);

        JTextArea areaPaket = new JTextArea();
        areaPaket.setEditable(false);
        areaPaket.setFont(FONT_MONO);
        areaPaket.setMargin(new Insets(8, 8, 8, 8));

        btnPaket.addActionListener(e -> {
            try {
                int budget = Integer.parseInt(tfBudget.getText().trim());
                areaPaket.setText(Greedy.buatPaketBudget(budget));
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Budget harus berupa angka.", "Input Salah", JOptionPane.WARNING_MESSAGE);
            }
        });

        JPanel headKiri = new JPanel(new BorderLayout(0, 6));
        headKiri.setOpaque(false);
        JLabel jk = new JLabel("Paket Belanja Sesuai Budget");
        jk.setFont(FONT_SUBJUDUL);
        jk.setForeground(WARNA_TEKS);
        headKiri.add(jk, BorderLayout.NORTH);
        headKiri.add(formKiri, BorderLayout.SOUTH);
        kartuKiri.add(headKiri, BorderLayout.NORTH);
        kartuKiri.add(new JScrollPane(areaPaket), BorderLayout.CENTER);

        JPanel kartuKanan = new JPanel(new BorderLayout(0, 10));
        kartuKanan.setBackground(WARNA_KARTU);
        kartuKanan.setBorder(new EmptyBorder(14, 14, 14, 14));

        JTextField tfTotal = new JTextField("63500", 8);
        JTextField tfBayar = new JTextField("100000", 8);
        JButton btnKembali = buatTombolAksi("Hitung Kembalian", WARNA_PINK_BTN);

        JPanel formKanan = new JPanel(new GridLayout(3, 2, 6, 6));
        formKanan.setOpaque(false);
        formKanan.add(new JLabel("Total Belanja (Rp):")); formKanan.add(tfTotal);
        formKanan.add(new JLabel("Uang Dibayar (Rp):"));  formKanan.add(tfBayar);
        formKanan.add(new JLabel(""));                      formKanan.add(btnKembali);

        JTextArea areaKembali = new JTextArea();
        areaKembali.setEditable(false);
        areaKembali.setFont(FONT_MONO);
        areaKembali.setMargin(new Insets(8, 8, 8, 8));

        btnKembali.addActionListener(e -> {
            try {
                int total = Integer.parseInt(tfTotal.getText().trim());
                int bayar = Integer.parseInt(tfBayar.getText().trim());
                areaKembali.setText(Greedy.hitungKembalian(total, bayar));
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Nominal harus berupa angka.", "Input Salah", JOptionPane.WARNING_MESSAGE);
            }
        });

        JPanel headKanan = new JPanel(new BorderLayout(0, 8));
        headKanan.setOpaque(false);
        JLabel jr = new JLabel("Kembalian Kasir (Coin Change)");
        jr.setFont(FONT_SUBJUDUL);
        jr.setForeground(WARNA_TEKS);
        headKanan.add(jr, BorderLayout.NORTH);
        headKanan.add(formKanan, BorderLayout.SOUTH);
        kartuKanan.add(headKanan, BorderLayout.NORTH);
        kartuKanan.add(new JScrollPane(areaKembali), BorderLayout.CENTER);

        grid.add(kartuKiri);
        grid.add(kartuKanan);
        panel.add(grid, BorderLayout.CENTER);
        return panel;
    }

    private JPanel buatPanelHuffman() {
        JPanel panel = buatWrapperHalaman("Huffman Coding",
                "Menggunakan HuffmanCoding.java: Pembentukan pohon, kode biner, dan rasio kompresi.");

        cmbHuffmanProduk = new JComboBox<>();
        cmbHuffmanProduk.addItem("SEMUA - Seluruh Kode & Kategori Produk");
        for (Produk p : Sorting.insertionSortById(daftarProduk)) {
            cmbHuffmanProduk.addItem(p.id + " - " + p.nama);
        }

        JButton btnEncode = buatTombolAksi("Bangun Tree & Encode", WARNA_PINK_BTN);
        JPanel bar = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 6));
        bar.setOpaque(false);
        bar.add(new JLabel("Sumber Data:"));
        bar.add(cmbHuffmanProduk);
        bar.add(btnEncode);

        DefaultTableModel modelHuff = new DefaultTableModel(
                new String[]{"Karakter", "Frekuensi", "Kode Huffman"}, 0) {
            @Override
            public boolean isCellEditable(int r, int c) { return false; }
        };
        JTable tabelHuff = new JTable(modelHuff);
        tabelHuff.setFont(FONT_MONO);
        tabelHuff.setRowHeight(22);
        tabelHuff.getTableHeader().setBackground(new Color(219, 234, 254));
        tabelHuff.setSelectionBackground(new Color(252, 224, 235));

        JTextArea areaHasil = new JTextArea(7, 40);
        areaHasil.setEditable(false);
        areaHasil.setLineWrap(true);
        areaHasil.setFont(FONT_MONO);
        areaHasil.setMargin(new Insets(8, 8, 8, 8));

        btnEncode.addActionListener(e -> {
            String teks;
            if (cmbHuffmanProduk.getSelectedIndex() == 0) {
                StringBuilder sb = new StringBuilder();
                for (Produk p : daftarProduk) {
                    sb.append(p.kode).append(":").append(p.kategori).append(";");
                }
                teks = sb.toString();
            } else {
                String sel = (String) cmbHuffmanProduk.getSelectedItem();
                int id = Integer.parseInt(sel.split(" - ")[0]);
                Produk p = bst.search(id);
                if (p == null) return;
                teks = p.kode + " - " + p.nama + " (" + p.kategori + ")";
            }

            HuffmanCoding hc = new HuffmanCoding();
            hc.buildTree(teks);
            String encoded = hc.encode(teks);

            modelHuff.setRowCount(0);
            for (Map.Entry<Character, Integer> entry : hc.freqMap.entrySet()) {
                char c = entry.getKey();
                modelHuff.addRow(new Object[]{
                    c == ' ' ? "' '" : String.valueOf(c),
                    entry.getValue(),
                    hc.codeMap.get(c)
                });
            }

            int bitAsli = teks.length() * 8;
            int bitHuff = encoded.length();
            double rasio = (1.0 - (double) bitHuff / bitAsli) * 100.0;

            areaHasil.setText(
                "Data Asli      : " + teks + "\n"
                + "Ukuran ASCII   : " + bitAsli + " bit (" + teks.length() + " karakter x 8 bit)\n"
                + "Ukuran Huffman : " + bitHuff + " bit\n"
                + "Penghematan    : " + String.format("%.2f%%", rasio) + "\n\n"
                + "Hasil Encode Biner:\n" + encoded
            );
        });

        JSplitPane split = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT,
                new JScrollPane(tabelHuff), new JScrollPane(areaHasil));
        split.setDividerLocation(340);

        JPanel kartu = new JPanel(new BorderLayout(0, 10));
        kartu.setBackground(WARNA_KARTU);
        kartu.setBorder(new EmptyBorder(14, 14, 14, 14));
        kartu.add(bar, BorderLayout.NORTH);
        kartu.add(split, BorderLayout.CENTER);
        panel.add(kartu, BorderLayout.CENTER);
        return panel;
    }

    private JPanel buatPanelGraph() {
        JPanel panel = buatWrapperHalaman("Graph — Denah Lorong Supermarket",
                "Menggunakan DenahGraph.java: Penelusuran BFS dan Rute Terpendek Dijkstra.");

        JComboBox<String> cbAsal = new JComboBox<>(denah.namaZona);
        JComboBox<String> cbTujuan = new JComboBox<>(denah.namaZona);
        cbTujuan.setSelectedIndex(7); // Gudang

        JButton btnBFS = buatTombolAksi("Jalankan BFS", WARNA_PINK_BTN);
        JButton btnDijkstra = buatTombolAksi("Rute Terpendek (Dijkstra)", WARNA_BIRU_BTN);

        JPanel bar = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 6));
        bar.setOpaque(false);
        bar.add(new JLabel("Zona Asal:"));
        bar.add(cbAsal);
        bar.add(new JLabel("Zona Tujuan:"));
        bar.add(cbTujuan);
        bar.add(btnBFS);
        bar.add(btnDijkstra);

        JTextArea areaGraph = new JTextArea();
        areaGraph.setEditable(false);
        areaGraph.setFont(FONT_MONO);
        areaGraph.setMargin(new Insets(10, 10, 10, 10));

        StringBuilder info = new StringBuilder("Daftar Zona Supermarket (9 Vertex):\n");
        for (int i = 0; i < denah.namaZona.length; i++) {
            info.append(String.format("  [%d] %s\n", i, denah.namaZona[i]));
        }
        info.append("\nPilih zona asal dan tujuan lalu klik Jalankan BFS atau Rute Terpendek (Dijkstra).");
        areaGraph.setText(info.toString());

        btnBFS.addActionListener(e -> areaGraph.setText(denah.bfs(cbAsal.getSelectedIndex())));
        btnDijkstra.addActionListener(e -> areaGraph.setText(
                denah.dijkstra(cbAsal.getSelectedIndex(), cbTujuan.getSelectedIndex())));

        JPanel kartu = new JPanel(new BorderLayout(0, 10));
        kartu.setBackground(WARNA_KARTU);
        kartu.setBorder(new EmptyBorder(14, 14, 14, 14));
        kartu.add(bar, BorderLayout.NORTH);
        kartu.add(new JScrollPane(areaGraph), BorderLayout.CENTER);
        panel.add(kartu, BorderLayout.CENTER);
        return panel;
    }

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName());
        } catch (Exception ignored) { }
        SwingUtilities.invokeLater(() -> new MainGUI().setVisible(true));
    }
}
