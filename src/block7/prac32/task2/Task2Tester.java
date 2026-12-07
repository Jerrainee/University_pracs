package block7.prac32.task2;

import java.util.Arrays;

/**
 * Практическая работа № 32.
 * Тестирование лексикографических перестановок:
 * 1. Без повторений для {1, 2, 3} -> 3! = 6 вариантов.
 * 2. С повторениями для {1, 1, 3, 4} -> 4! / 2! = 12 вариантов (пример из методички).
 */
public class Task2Tester {
    public static void main(String[] args) {
        int[] unique = {1, 2, 3};
        int count1 = 0;
        System.out.println("без повторов:");
        do {
            count1++;
            System.out.println(count1 + ": " + Arrays.toString(unique));
        } while (LexicographicPermutations.nextSet(unique));

        // Массив из примера методички: a[1] = 1 -> {1, 1, 3, 4}
        int[] repeated = {1, 1, 3, 4};
        int count2 = 0;
        System.out.println("с повторами:");
        do {
            count2++;
            System.out.println(count2 + ": " + Arrays.toString(repeated));
        } while (LexicographicPermutations.nextSet(repeated));
    }
}
