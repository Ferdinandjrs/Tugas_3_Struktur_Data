import java.util.LinkedList;
import java.util.Queue;

public class MainBFS {
    public static void main(String[] args) {
        int[][] graf = new int[10][10];

        graf[0][1] = 1; graf[0][2] = 1;
        graf[1][0] = 1; graf[1][3] = 1; graf[1][4] = 1;
        graf[2][0] = 1; graf[2][5] = 1; graf[2][6] = 1;
        graf[3][1] = 1; graf[3][7] = 1;
        graf[4][1] = 1; graf[4][8] = 1;
        graf[5][2] = 1; graf[5][9] = 1;
        graf[6][2] = 1;
        graf[7][3] = 1;
        graf[8][4] = 1;
        graf[9][5] = 1;

        int nodeAwal = 0;
        int target = 5;

        pencarianBFS(graf, nodeAwal, target);
    }

    public static void pencarianBFS(int[][] graf, int start, int target) {
        System.out.println("=== PROSES PENCARIAN BFS ===");

        boolean[] dikunjungi = new boolean[10];
        Queue<Integer> queue = new LinkedList<>();

        dikunjungi[start] = true;
        queue.add(start);

        while (!queue.isEmpty()) {
            int curr = queue.poll();
            System.out.print("Mengunjungi: a" + curr);

            if (curr == target) {
                System.out.println(" Node a" + target + " berhasil ditemukan.");
                return;
            } else {
                System.out.println();
            }

            for (int i = 0; i < 10; i++) {
                if (graf[curr][i] == 1 && !dikunjungi[i]) {
                    dikunjungi[i] = true;
                    queue.add(i);
                }
            }
        }
        System.out.println("Node target tidak ditemukan di dalam graf.");
    }
}