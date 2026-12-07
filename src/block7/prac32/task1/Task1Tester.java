package block7.prac32.task1;

import java.util.Arrays;
import java.util.List;

/**
 * Практическая работа № 32. Задание 1.
 * Тестирование генерации перестановок алгоритмом Джонсона–Троттера.
 */
public class Task1Tester {
    public static void main(String[] args) {
        int n = 3;
        List<int[]> perms = JohnsonTrotter.generate(n);

        System.out.println("всего: " + perms.size());
        for (int i = 0; i < perms.size(); i++) {
            System.out.println((i + 1) + ": " + Arrays.toString(perms.get(i)));
        }

        // Проверка количества перестановок для N = 4 (должно быть 4! = 24)
        List<int[]> perms4 = JohnsonTrotter.generate(4);
        System.out.println("всего: " + perms4.size());
    }
}
