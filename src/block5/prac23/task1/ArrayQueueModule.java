package block5.prac23.task1;

import java.util.Objects;

/**
 * Практическая работа № 23. Задание 1.
 * Очередь на циклическом массиве в виде одного синглтон-модуля (статические методы).
 *
 * ИНВАРИАНТ:
 * - size >= 0 && size <= elements.length
 * - elements содержит элементы очереди от индекса head до tail (с циклическим переходом)
 *
 * ПРЕДУСЛОВИЯ (Pre) и ПОСТУСЛОВИЯ (Post) описаны к каждому методу.
 */
public class ArrayQueueModule {

    private static int head = 0;
    private static int tail = 0;
    private static int size = 0;
    private static Object[] elements = new Object[4];

    // Pre: element != null
    // Post: size' = size + 1 && элемент добавлен в конец очереди
    public static void enqueue(Object element) {
        Objects.requireNonNull(element);
        ensureCapacity(size + 1);
        elements[tail] = element;
        tail = (tail + 1) % elements.length;
        size++;
    }

    // Pre: size > 0
    // Post: R = elements[head] && очередь не изменилась
    public static Object element() {
        if (isEmpty()) {
            throw new IllegalStateException("пустая очередь");
        }
        return elements[head];
    }

    // Pre: size > 0
    // Post: R = elements[head] && size' = size - 1 && head' = (head + 1) % len
    public static Object dequeue() {
        if (isEmpty()) {
            throw new IllegalStateException("пустая очередь");
        }
        Object result = elements[head];
        elements[head] = null;
        head = (head + 1) % elements.length;
        size--;
        return result;
    }

    // Post: R = size && очередь не изменилась
    public static int size() {
        return size;
    }

    // Post: R = (size == 0) && очередь не изменилась
    public static boolean isEmpty() {
        return size == 0;
    }

    // Post: size = 0 && head = 0 && tail = 0 && все элементы удалены
    public static void clear() {
        elements = new Object[4];
        head = 0;
        tail = 0;
        size = 0;
    }

    private static void ensureCapacity(int capacity) {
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
