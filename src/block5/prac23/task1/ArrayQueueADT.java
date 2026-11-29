package block5.prac23.task1;

import java.util.Objects;

/**
 * Практическая работа № 23. Задание 1.
 * Очередь как абстрактный тип данных (ADT) с явной передачей ссылки на экземпляр.
 *
 * ИНВАРИАНТ:
 * - queue.size >= 0 && queue.size <= queue.elements.length
 */
public class ArrayQueueADT {

    private int head = 0;
    private int tail = 0;
    private int size = 0;
    private Object[] elements = new Object[4];

    // Pre: queue != null && element != null
    // Post: queue.size' = queue.size + 1
    public static void enqueue(ArrayQueueADT queue, Object element) {
        Objects.requireNonNull(queue);
        Objects.requireNonNull(element);
        ensureCapacity(queue, queue.size + 1);
        queue.elements[queue.tail] = element;
        queue.tail = (queue.tail + 1) % queue.elements.length;
        queue.size++;
    }

    // Pre: queue != null && queue.size > 0
    // Post: R = queue.elements[queue.head]
    public static Object element(ArrayQueueADT queue) {
        Objects.requireNonNull(queue);
        if (isEmpty(queue)) {
            throw new IllegalStateException("пустая очередь");
        }
        return queue.elements[queue.head];
    }

    // Pre: queue != null && queue.size > 0
    // Post: R = queue.elements[queue.head] && queue.size' = queue.size - 1
    public static Object dequeue(ArrayQueueADT queue) {
        Objects.requireNonNull(queue);
        if (isEmpty(queue)) {
            throw new IllegalStateException("пустая очередь");
        }
        Object result = queue.elements[queue.head];
        queue.elements[queue.head] = null;
        queue.head = (queue.head + 1) % queue.elements.length;
        queue.size--;
        return result;
    }

    // Pre: queue != null
    // Post: R = queue.size
    public static int size(ArrayQueueADT queue) {
        Objects.requireNonNull(queue);
        return queue.size;
    }

    // Pre: queue != null
    // Post: R = (queue.size == 0)
    public static boolean isEmpty(ArrayQueueADT queue) {
        Objects.requireNonNull(queue);
        return queue.size == 0;
    }

    // Pre: queue != null
    // Post: queue.size = 0 && очищена
    public static void clear(ArrayQueueADT queue) {
        Objects.requireNonNull(queue);
        queue.elements = new Object[4];
        queue.head = 0;
        queue.tail = 0;
        queue.size = 0;
    }

    private static void ensureCapacity(ArrayQueueADT queue, int capacity) {
        if (capacity > queue.elements.length) {
            Object[] newElements = new Object[queue.elements.length * 2];
            for (int i = 0; i < queue.size; i++) {
                newElements[i] = queue.elements[(queue.head + i) % queue.elements.length];
            }
            queue.elements = newElements;
            queue.head = 0;
            queue.tail = queue.size;
        }
    }
}
