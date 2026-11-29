package block5.prac23.task2;

public class Task2Tester {
    public static void main(String[] args) {
        Queue arrayQueue = new ArrayQueue();
        arrayQueue.enqueue("строка 1");
        arrayQueue.enqueue("строка 2");
        System.out.println("массив dequeue: " + arrayQueue.dequeue());
        System.out.println("размер: " + arrayQueue.size());

        Queue linkedQueue = new LinkedQueue();
        linkedQueue.enqueue(100);
        linkedQueue.enqueue(200);
        System.out.println("список dequeue: " + linkedQueue.dequeue());
        System.out.println("размер: " + linkedQueue.size());
    }
}
