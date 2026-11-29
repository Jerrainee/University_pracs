package block5.prac23.task1;

public class Task1Tester {
    public static void main(String[] args) {
        ArrayQueueModule.clear();
        ArrayQueueModule.enqueue("первый");
        ArrayQueueModule.enqueue("второй");
        System.out.println("модуль: " + ArrayQueueModule.dequeue());
        System.out.println("размер: " + ArrayQueueModule.size());

        ArrayQueueADT adt = new ArrayQueueADT();
        ArrayQueueADT.enqueue(adt, "элемент1");
        ArrayQueueADT.enqueue(adt, "элемент2");
        System.out.println("adt: " + ArrayQueueADT.dequeue(adt));
        System.out.println("размер: " + ArrayQueueADT.size(adt));

        ArrayQueue queue = new ArrayQueue();
        queue.enqueue(10);
        queue.enqueue(20);
        System.out.println("класс: " + queue.dequeue());
        System.out.println("размер: " + queue.size());
    }
}
