package block7.prac29.task2;

import java.io.PrintWriter;
import java.util.Scanner;

/**
 * Практическая работа № 29.
 * Тестирование алгоритма Флойда–Уоршелла с использованием Scanner и PrintWriter.
 */
public class Task2Tester {
    public static void main(String[] args) {
        String sampleInput =
                "4\n" +
                "0 5 0 10\n" +
                "0 0 3 0\n" +
                "0 0 0 1\n" +
                "0 0 0 0\n";

        Scanner scanner = new Scanner(sampleInput);
        PrintWriter printWriter = new PrintWriter(System.out);

        int vertexCount = scanner.nextInt();
        int[][] weights = new int[vertexCount][vertexCount];
        for (int i = 0; i < vertexCount; i++) {
            for (int j = 0; j < vertexCount; j++) {
                weights[i][j] = scanner.nextInt();
            }
        }

        int[][] result = FloydWarshall.findAllPairsShortestPaths(weights);

        printWriter.println("матрица путей:");
        for (int i = 0; i < vertexCount; i++) {
            for (int j = 0; j < vertexCount; j++) {
                printWriter.print(result[i][j] + " ");
            }
            printWriter.println();
        }

        scanner.close();
        printWriter.close();
    }
}
