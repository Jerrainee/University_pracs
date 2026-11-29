package block5.prac23.task1;

/**
 * Тестирование реализаций очереди на массиве (Module, ADT, Class).
 */
public class Task1Tester {
    public static void main(String[] args) {
        // 1. ArrayQueueModule
        ArrayQueueModule.clear();
        ArrayQueueModule.enqueue("первый");
        ArrayQueueModule.enqueue("второй");
        System.out.println("модуль: " + ArrayQueueModule.dequeue());
        System.out.println("размер: " + ArrayQueueModule.size());

        // 2. ArrayQueueADT
        ArrayQueueADT adt = new ArrayQueueADT();
        ArrayQueueADT.enqueue(adt, "элемент1");
        ArrayQueueADT.enqueue(adt, "элемент2");
        System.out.println("adt: " + ArrayQueueADT.dequeue(adt));
        System.out.println("размер: " + ArrayQueueADT.size(adt));

        // 3. ArrayQueue
        ArrayQueue queue = new ArrayQueue();
        queue.enqueue(10);
        queue.enqueue(20);
        System.out.println("класс: " + queue.dequeue());
        System.out.println("размер: " + queue.size());
    }
}
