package block5.prac22.task3;

public class FoolproofStack {

    private final double[] array;
    private int top;
    private final int capacity;

    public FoolproofStack(int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("неверный размер");
        }
        this.capacity = capacity;
        this.array = new double[capacity];
        this.top = -1;
    }

    public void push(double value) {
        if (top == capacity - 1) {
            throw new IllegalStateException("стек переполнен");
        }
        array[++top] = value;
    }

    public double pop() {
        if (isEmpty()) {
            throw new IllegalStateException("пустой стек");
        }
        return array[top--];
    }

    public boolean isEmpty() {
        return top == -1;
    }

    public int size() {
        return top + 1;
    }
}
