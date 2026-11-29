package block5.prac23.task2;

/**
 * Тестирование ArrayQueue и LinkedQueue через интерфейс Queue.
 */
public class Task2Tester {
    public static void main(String[] args) {
        // 1. Тестирование ArrayQueue
        Queue arrayQueue = new ArrayQueue();
        arrayQueue.enqueue("строка 1");
        arrayQueue.enqueue("строка 2");
        System.out.println("массив dequeue: " + arrayQueue.dequeue());
        System.out.println("размер: " + arrayQueue.size());

        // 2. Тестирование LinkedQueue
        Queue linkedQueue = new LinkedQueue();
        linkedQueue.enqueue(100);
        linkedQueue.enqueue(200);
        System.out.println("список dequeue: " + linkedQueue.dequeue());
        System.out.println("размер: " + linkedQueue.size());
    }
}
