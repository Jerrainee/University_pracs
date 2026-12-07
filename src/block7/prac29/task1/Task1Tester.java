package block7.prac29.task1;

import java.util.Scanner;

/**
 * Практическая работа № 29. Задача 1.
 * Тестирование подсчета дорог на примере из методички (N = 5 -> ответ 3)
 * с использованием Scanner (как показано в практической работе).
 */
public class Task1Tester {
    public static void main(String[] args) {
        // Тестовые входные данные из таблицы примера в методичке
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
