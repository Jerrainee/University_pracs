package block6.prac27.task4;

import java.util.PriorityQueue;

/**
 * Практическая работа № 27. Задание 4.
 * Создание очереди с приоритетом (PriorityQueue) из 10 элементов.
 * Извлечение и вывод значений нескольких элементов.
 *
 * ДЛЯ ЗАЩИТЫ:
 * PriorityQueue в Java реализована на основе двоичной кучи (binary min-heap).
 * Элементы автоматически упорядочиваются по приоритету (по умолчанию в порядке возрастания).
 * - вставка элемента: O(log n)
 * - извлечение вершины с минимальным значением (poll): O(log n)
 * - просмотр вершины (peek): O(1)
 */
public class Task4Tester {
    public static void main(String[] args) {
        // очередь с приоритетом (натуральный порядок, наименьший приоритет извлекается первым)
        PriorityQueue<Integer> pq = new PriorityQueue<>();

        // добавляем 10 элементов с различными приоритетами
        int[] elements = {45, 12, 89, 7, 34, 99, 23, 56, 3, 67};
        for (int elem : elements) {
            pq.add(elem);
        }

        System.out.println("размер: " + pq.size());

        // извлекаем и выводим первые 5 элементов по приоритету
        for (int i = 0; i < 5; i++) {
            Integer item = pq.poll();
            System.out.println("извлечено: " + item);
        }

        System.out.println("осталось: " + pq.size());
    }
}
