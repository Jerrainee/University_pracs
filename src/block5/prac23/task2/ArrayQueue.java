package block5.prac23.task2;

/**
 * Практическая работа № 23. Задание 2.
 * Очередь на циклическом массиве, наследующая AbstractQueue.
 */
public class ArrayQueue extends AbstractQueue {

    private int head = 0;
    private int tail = 0;
    private Object[] elements = new Object[4];

    @Override
    protected void enqueueImpl(Object element) {
        ensureCapacity(size + 1);
        elements[tail] = element;
        tail = (tail + 1) % elements.length;
    }

    @Override
    protected Object elementImpl() {
        return elements[head];
    }

    @Override
    protected Object dequeueImpl() {
        Object result = elements[head];
        elements[head] = null;
        head = (head + 1) % elements.length;
        return result;
    }

    @Override
    protected void clearImpl() {
        elements = new Object[4];
        head = 0;
        tail = 0;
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
