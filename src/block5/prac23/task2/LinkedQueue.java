package block5.prac23.task2;

/**
 * Практическая работа № 23. Задание 2.
 * Очередь на связном списке, наследующая AbstractQueue.
 */
public class LinkedQueue extends AbstractQueue {

    private static class Node {
        final Object value;
        Node next;

        Node(Object value) {
            this.value = value;
        }
    }

    private Node head = null;
    private Node tail = null;

    @Override
    protected void enqueueImpl(Object element) {
        Node newNode = new Node(element);
        if (head == null) {
            head = newNode;
        } else {
            tail.next = newNode;
        }
        tail = newNode;
    }

    @Override
    protected Object elementImpl() {
        return head.value;
    }

    @Override
    protected Object dequeueImpl() {
        Object result = head.value;
        head = head.next;
        if (head == null) {
            tail = null;
        }
        return result;
    }

    @Override
    protected void clearImpl() {
        head = null;
        tail = null;
    }
}
