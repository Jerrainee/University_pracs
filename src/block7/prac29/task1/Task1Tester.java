package block7.prac29.task1;

import java.util.Scanner;

public class Task1Tester {
    public static void main(String[] args) {
        String sampleInput =
                "5\n" +
                "0 1 0 0 0\n" +
                "1 0 1 1 0\n" +
                "0 1 0 0 0\n" +
                "0 1 0 0 0\n" +
                "0 0 0 0 0\n";

        Scanner scanner = new Scanner(sampleInput);
        int n = scanner.nextInt();
        int[][] matrix = new int[n][n];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                matrix[i][j] = scanner.nextInt();
            }
        }
        scanner.close();

        int roads = CitiesAndRoads.countRoads(matrix);
        System.out.println("дорог: " + roads);
    }
}
