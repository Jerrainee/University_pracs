package block5.prac23.task1;

import java.util.Objects;

/**
 * Практическая работа № 23. Задание 1.
 * Очередь на циклическом массиве в виде ООП-класса (неявная передача ссылки this).
 *
 * ИНВАРИАНТ:
 * - size >= 0 && size <= elements.length
 */
public class ArrayQueue {

    private int head = 0;
    private int tail = 0;
    private int size = 0;
    private Object[] elements = new Object[4];

    // Pre: element != null
    // Post: size' = size + 1
    public void enqueue(Object element) {
        Objects.requireNonNull(element);
        ensureCapacity(size + 1);
        elements[tail] = element;
        tail = (tail + 1) % elements.length;
        size++;
    }

    // Pre: size > 0
    // Post: R = elements[head]
    public Object element() {
        if (isEmpty()) {
            throw new IllegalStateException("пустая очередь");
        }
        return elements[head];
    }

    // Pre: size > 0
    // Post: R = elements[head] && size' = size - 1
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
