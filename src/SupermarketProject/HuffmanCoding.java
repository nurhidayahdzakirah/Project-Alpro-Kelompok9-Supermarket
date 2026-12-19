package SupermarketProject;

import java.util.*;

public class HuffmanCoding {

    public Map<Character, Integer> freqMap = new LinkedHashMap<>();
    public Map<Character, String> codeMap = new LinkedHashMap<>();

    private Node root;

    private static class Node {
        char karakter;
        int frekuensi;
        Node kiri, kanan;
        char karakterTerkecil;

        Node(char karakter, int frekuensi) {
            this.karakter = karakter;
            this.frekuensi = frekuensi;
            this.karakterTerkecil = karakter;
        }

        Node(Node kiri, Node kanan) {
            this.karakter = '\0';
            this.frekuensi = kiri.frekuensi + kanan.frekuensi;
            this.kiri = kiri;
            this.kanan = kanan;
            this.karakterTerkecil =
                    (char) Math.min(kiri.karakterTerkecil,
                            kanan.karakterTerkecil);
        }

        boolean isLeaf() {
            return kiri == null && kanan == null;
        }
    }

    public void buildTree(String teks) {

        freqMap.clear();
        codeMap.clear();
        root = null;

        if (teks == null || teks.isEmpty()) {
            return;
        }

        for (char c : teks.toCharArray()) {
            freqMap.put(c, freqMap.getOrDefault(c, 0) + 1);
        }

        PriorityQueue<Node> antrian = new PriorityQueue<>(
                Comparator.comparingInt((Node n) -> n.frekuensi)
                        .thenComparingInt(n -> n.karakterTerkecil)
        );

        for (Map.Entry<Character, Integer> entry : freqMap.entrySet()) {
            antrian.add(new Node(entry.getKey(), entry.getValue()));
        }

        while (antrian.size() > 1) {

            Node kiri = antrian.poll();
            Node kanan = antrian.poll();

            Node gabungan = new Node(kiri, kanan);
            antrian.add(gabungan);
        }

        root = antrian.poll();

        buatKode(root, "");
    }

    private void buatKode(Node node, String kode) {

        if (node == null) {
            return;
        }

        if (node.isLeaf()) {
            codeMap.put(
                    node.karakter,
                    kode.isEmpty() ? "0" : kode
            );
            return;
        }

        buatKode(node.kiri, kode + "0");
        buatKode(node.kanan, kode + "1");
    }

    public String encode(String teks) {

        if (teks == null || teks.isEmpty()) {
            return "";
        }

        if (root == null) {
            buildTree(teks);
        }

        StringBuilder hasil = new StringBuilder();

        for (char c : teks.toCharArray()) {
            hasil.append(codeMap.get(c));
        }

        return hasil.toString();
    }
}
