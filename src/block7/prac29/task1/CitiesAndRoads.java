package block7.prac29.task1;

public class CitiesAndRoads {

    public static int countRoads(int[][] matrix) {
        if (matrix == null) {
            return 0;
        }

        int n = matrix.length;
        int roads = 0;

        // выше главной диагонали
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                if (matrix[i][j] == 1) {
                    roads++;
                }
            }
        }

        return roads;
    }
}
