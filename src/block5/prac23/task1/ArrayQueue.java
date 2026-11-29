package block5.prac23.task1;

import java.util.Objects;

public class ArrayQueue {

    private int head = 0;
    private int tail = 0;
    private int size = 0;
    private Object[] elements = new Object[4];

    public void enqueue(Object element) {
        Objects.requireNonNull(element);
        ensureCapacity(size + 1);
        elements[tail] = element;
        tail = (tail + 1) % elements.length; // кольцевой сдвиг
        size++;
    }

    public Object element() {
        if (isEmpty()) {
            throw new IllegalStateException("пустая очередь");
        }
        return elements[head];
    }

    public Object dequeue() {
        if (isEmpty()) {
            throw new IllegalStateException("пустая очередь");
        }
        Object result = elements[head];
        elements[head] = null;
        head = (head + 1) % elements.length;
        size--;
        return result;
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public void clear() {
        elements = new Object[4];
        head = 0;
        tail = 0;
        size = 0;
    }

    private void ensureCapacity(int capacity) {
        if (capacity > elements.length) {
            Object[] newElements = new Object[elements.length * 2];
            for (int i = 0; i < size; i++) {
                newElements[i] = elements[(head + i) % elements.length];
            }
            elements = newElements;
            head = 0;
            tail = size;
        }
    }
}
