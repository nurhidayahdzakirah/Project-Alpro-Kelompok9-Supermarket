package SupermarketProject;

import java.util.*;

public class DenahGraph {

    public String[] namaZona = {
            "Pintu Masuk",
            "Kasir",
            "Sembako",
            "Minuman",
            "Makanan",
            "Kebersihan",
            "Rumah Tangga",
            "Gudang",
            "Pintu Keluar"
    };

    private int[][] graph = {
            {0, 2, 4, 0, 0, 0, 0, 0, 0},
            {2, 0, 3, 2, 0, 0, 0, 0, 4},
            {4, 3, 0, 2, 3, 0, 0, 0, 0},
            {0, 2, 2, 0, 2, 3, 0, 0, 0},
            {0, 0, 3, 2, 0, 2, 3, 0, 0},
            {0, 0, 0, 3, 2, 0, 2, 3, 0},
            {0, 0, 0, 0, 3, 2, 0, 2, 3},
            {0, 0, 0, 0, 0, 3, 2, 0, 2},
            {0, 4, 0, 0, 0, 0, 3, 2, 0}
    };

    public String bfs(int asal) {

        if (asal < 0 || asal >= namaZona.length) {
            return "Zona asal tidak valid.";
        }

        boolean[] dikunjungi = new boolean[namaZona.length];
        Queue<Integer> antrian = new LinkedList<>();

        StringBuilder hasil = new StringBuilder();

        antrian.add(asal);
        dikunjungi[asal] = true;

        hasil.append("Urutan penelusuran BFS:\n");

        while (!antrian.isEmpty()) {

            int sekarang = antrian.poll();

            hasil.append(namaZona[sekarang]).append("\n");

            for (int i = 0; i < namaZona.length; i++) {

                if (graph[sekarang][i] > 0 && !dikunjungi[i]) {

                    dikunjungi[i] = true;
                    antrian.add(i);
                }
            }
        }

        return hasil.toString();
    }

    public String dijkstra(int asal, int tujuan) {

        int n = namaZona.length;

        if (asal < 0 || asal >= n ||
                tujuan < 0 || tujuan >= n) {
            return "Zona asal atau tujuan tidak valid.";
        }

        int[] jarak = new int[n];
        int[] sebelumnya = new int[n];
        boolean[] dikunjungi = new boolean[n];

        Arrays.fill(jarak, Integer.MAX_VALUE);
        Arrays.fill(sebelumnya, -1);

        jarak[asal] = 0;

        for (int i = 0; i < n; i++) {

            int sekarang = -1;

            for (int j = 0; j < n; j++) {

                if (!dikunjungi[j] &&
                        (sekarang == -1 ||
                                jarak[j] < jarak[sekarang])) {

                    sekarang = j;
                }
            }

            if (sekarang == -1 ||
                    jarak[sekarang] == Integer.MAX_VALUE) {
                break;
            }

            dikunjungi[sekarang] = true;

            for (int j = 0; j < n; j++) {

                if (graph[sekarang][j] > 0 &&
                        !dikunjungi[j]) {

                    int jarakBaru =
                            jarak[sekarang] + graph[sekarang][j];

                    if (jarakBaru < jarak[j]) {

                        jarak[j] = jarakBaru;
                        sebelumnya[j] = sekarang;
                    }
                }
            }
        }

        if (jarak[tujuan] == Integer.MAX_VALUE) {
            return "Tidak ada jalur menuju zona tujuan.";
        }

        List<Integer> rute = new ArrayList<>();

        int sekarang = tujuan;

        while (sekarang != -1) {
            rute.add(sekarang);
            sekarang = sebelumnya[sekarang];
        }

        Collections.reverse(rute);

        StringBuilder hasil = new StringBuilder();

        hasil.append("RUTE TERPENDEK DI SUPERMARKET\n\n");

        for (int i = 0; i < rute.size(); i++) {

            hasil.append(namaZona[rute.get(i)]);

            if (i < rute.size() - 1) {
                hasil.append(" -> ");
            }
        }

        hasil.append("\n\nTotal Jarak: ")
                .append(jarak[tujuan])
                .append(" satuan");

        return hasil.toString();
    }
}
