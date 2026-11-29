package block6.prac28.task3;

import java.util.LinkedList;

public class RealHashTable {

    // золотое сечение
    private static final double A = (Math.sqrt(5.0) - 1.0) / 2.0;
    private static final int DEFAULT_CAPACITY = 16;

    public static class Entry {
        public Double key;
        public String value;

        public Entry(Double key, String value) {
            this.key = key;
            this.value = value;
        }
    }

    private LinkedList<Entry>[] table;
    private int size;

    @SuppressWarnings("unchecked")
    public RealHashTable(int capacity) {
        table = new LinkedList[capacity];
        for (int i = 0; i < capacity; i++) {
            table[i] = new LinkedList<>();
        }
        size = 0;
    }

    public RealHashTable() {
        this(DEFAULT_CAPACITY);
    }

    // метод умножения
    public int hash(Double key) {
        if (key == null) {
            return 0;
        }
        double product = Math.abs(key) * A;
        double fractional = product - Math.floor(product); // дробная часть
        int index = (int) (table.length * fractional);
        return Math.min(index, table.length - 1);
    }

    public void put(Double key, String value) {
        int index = hash(key);
        for (Entry entry : table[index]) {
            if (entry.key.equals(key)) {
                entry.value = value;
                return;
            }
        }
        table[index].add(new Entry(key, value));
        size++;
    }

    public String get(Double key) {
        int index = hash(key);
        for (Entry entry : table[index]) {
            if (entry.key.equals(key)) {
                return entry.value;
            }
        }
        return null;
    }

    public boolean remove(Double key) {
        int index = hash(key);
        for (Entry entry : table[index]) {
            if (entry.key.equals(key)) {
                table[index].remove(entry);
                size--;
                return true;
            }
        }
        return false;
    }

    public boolean containsKey(Double key) {
        return get(key) != null;
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }
}
