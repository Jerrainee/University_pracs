package block6.prac27.task4;

import java.util.PriorityQueue;

public class Task4Tester {
    public static void main(String[] args) {
        // min-куча (возрастание)
        PriorityQueue<Integer> pq = new PriorityQueue<>();

        int[] elements = {45, 12, 89, 7, 34, 99, 23, 56, 3, 67};
        for (int elem : elements) {
            pq.add(elem);
        }

        System.out.println("размер: " + pq.size());

        for (int i = 0; i < 5; i++) {
            Integer item = pq.poll();
            System.out.println("извлечено: " + item);
        }

        System.out.println("осталось: " + pq.size());
    }
}
