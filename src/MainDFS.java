import java.util.Stack;

public class MainDFS {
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

        pencarianDFS(graf, nodeAwal, target);
    }

    public static void pencarianDFS(int[][] graf, int start, int target) {
        System.out.println("=== PROSES DFS ===");

        boolean[] visit = new boolean[10];
        Stack<Integer> stack = new Stack<>();

        stack.push(start);

        while (!stack.isEmpty()) {
            int current = stack.pop();

            if (!visit[current]) {
                visit[current] = true;
                System.out.print("Mengunjungi: a" + current);

                if (current == target) {
                    System.out.println(" Node a" + target + " berhasil ditemukan.");
                    return;
                } else {
                    System.out.println();
                }

                for (int i = 9; i >= 0; i--) {
                    if (graf[current][i] == 1 && !visit[i]) {
                        stack.push(i);
                    }
                }
            }
        }
        System.out.println("Node target tidak ditemukan di dalam graf.");
    }
}