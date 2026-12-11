package block7.prac29.task2;

public class FloydWarshall {

    // условная бесконечность
    public static final int INF = 1000 * 1000 * 1000;

    public static int[][] findAllPairsShortestPaths(int[][] weights) {
        int n = weights.length;
        int[][] g = new int[n][n];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (weights[i][j] == 0) {
                    g[i][j] = INF;
                } else {
                    g[i][j] = weights[i][j];
                }
            }
        }

        // внешний цикл по k
        for (int k = 0; k < n; k++) {
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {
                    if (g[i][k] < INF && g[k][j] < INF) {
                        g[i][j] = Math.min(g[i][j], g[i][k] + g[k][j]);
                    }
                }
            }
        }

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (g[i][j] == INF) {
                    g[i][j] = 0;
                }
            }
        }

        return g;
    }
}
