package block5.prac23.task2;

import java.util.Objects;

public abstract class AbstractQueue implements Queue {

    protected int size = 0;

    @Override
    public void enqueue(Object element) {
        Objects.requireNonNull(element, "элемент null");
        enqueueImpl(element);
        size++;
    }

    @Override
    public Object element() {
        if (isEmpty()) {
            throw new IllegalStateException("пустая очередь");
        }
        return elementImpl();
    }

    @Override
    public Object dequeue() {
        if (isEmpty()) {
            throw new IllegalStateException("пустая очередь");
        }
        Object result = dequeueImpl();
        size--;
        return result;
    }

    @Override
    public int size() {
        return size;
    }

    @Override
    public boolean isEmpty() {
        return size == 0;
    }

    @Override
    public void clear() {
        clearImpl();
        size = 0;
    }

    // реализация подклассов
    protected abstract void enqueueImpl(Object element);
    protected abstract Object elementImpl();
    protected abstract Object dequeueImpl();
    protected abstract void clearImpl();
}
