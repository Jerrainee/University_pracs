package block7.prac32.task1;

import java.util.ArrayList;
import java.util.List;

/**
 * Практическая работа № 32. Задание 1.
 * Алгоритм генерации перестановок Джонсона–Троттера (Steinhaus–Johnson–Trotter).
 *
 * ДЛЯ ЗАЩИТЫ:
 * Главная особенность алгоритма Джонсона–Троттера:
 * каждая следующая перестановка получается из предыдущей обменом ТОЛЬКО ДВУХ
 * соседних элементов (минимальное изменение, код Грея для перестановок).
 *
 * Понятие подвижного элемента:
 * Каждому числу от 1 до N сопоставляется направление стрелки:
 * - LEFT (-1) — смотрит влево;
 * - RIGHT (+1) — смотрит вправо.
 * Изначально массив заполнен [1, 2, ..., N], и все стрелки смотрят ВЛЕВО (-1).
 *
 * Элемент называется ПОДВИЖНЫМ (mobile), если соседний элемент в направлении его стрелки
 * существует (не выходит за пределы массива) и СТРОГО МЕНЬШЕ его самого.
 *
 * Шаги алгоритма (повторяются, пока есть хотя бы один подвижный элемент):
 * 1. Находим НАИБОЛЬШИЙ подвижный элемент m и его индекс pos.
 * 2. Меняем m местами с соседом, на которого указывает его стрелка (также меняем их направления).
 * 3. У всех элементов, которые СТРОГО БОЛЬШЕ m, меняем направление стрелки на противоположное.
 * 4. Сохраняем (выводим) получившуюся перестановку.
 *
 * Всего генерируется ровно N! перестановок, время на каждую перестановку — O(N).
 */
public class JohnsonTrotter {

    private static final int LEFT = -1;
    private static final int RIGHT = 1;

    /**
     * Генерирует все перестановки чисел 1..n методом Джонсона–Троттера.
     *
     * @param n количество элементов
     * @return список всех перестановок
     */
    public static List<int[]> generate(int n) {
        List<int[]> result = new ArrayList<>();
        if (n <= 0) {
            return result;
        }

        int[] perm = new int[n];
        int[] dir = new int[n];

        // Инициализация: числа 1..n и все направления влево (-1)
        for (int i = 0; i < n; i++) {
            perm[i] = i + 1;
            dir[i] = LEFT;
        }

        result.add(perm.clone());

        while (true) {
            // 1. Ищем наибольший подвижный элемент
            int mobileVal = -1;
            int mobileIdx = -1;

            for (int i = 0; i < n; i++) {
                int nextIdx = i + dir[i];
                if (nextIdx >= 0 && nextIdx < n && perm[i] > perm[nextIdx]) {
                    if (perm[i] > mobileVal) {
                        mobileVal = perm[i];
                        mobileIdx = i;
                    }
                }
            }

            // Если подвижных элементов не осталось — все N! перестановок получены
            if (mobileIdx == -1) {
                break;
            }

            // 2. Меняем подвижный элемент с соседом по направлению его стрелки
            int swapIdx = mobileIdx + dir[mobileIdx];
            swap(perm, mobileIdx, swapIdx);
            swap(dir, mobileIdx, swapIdx);

            // 3. Инвертируем направление всех элементов, которые больше mobileVal
            for (int i = 0; i < n; i++) {
                if (perm[i] > mobileVal) {
                    dir[i] = -dir[i];
                }
            }

            // 4. Фиксируем новую перестановку
            result.add(perm.clone());
        }

        return result;
    }

    private static void swap(int[] arr, int i, int j) {
        int tmp = arr[i];
        arr[i] = arr[j];
        arr[j] = tmp;
    }
}
