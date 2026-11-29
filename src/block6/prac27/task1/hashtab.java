package block6.prac27.task1;

import java.util.LinkedList;

public class hashtab {

    private static final int DEFAULT_CAPACITY = 16;

    public static class Entry {
        public String key;
        public String value;

        public Entry(String key, String value) {
            this.key = key;
            this.value = value;
        }
    }

    private LinkedList<Entry>[] table;
    private int size;

    public hashtab() {
        hashtabInit();
    }

    public int hashtabHash(String key) {
        if (key == null) return 0;
        return Math.abs(key.hashCode()) % table.length;
    }

    @SuppressWarnings("unchecked")
    public void hashtabInit() {
        table = new LinkedList[DEFAULT_CAPACITY];
        for (int i = 0; i < DEFAULT_CAPACITY; i++) {
            table[i] = new LinkedList<>();
        }
        size = 0;
    }

    public void hashtabAdd(String key, String value) {
        int index = hashtabHash(key);
        for (Entry entry : table[index]) {
            if (entry.key.equals(key)) {
                entry.value = value; // обновление значения
                return;
            }
        }
        table[index].add(new Entry(key, value));
        size++;
    }

    public String hashtabLookup(String key) {
        int index = hashtabHash(key);
        for (Entry entry : table[index]) {
            if (entry.key.equals(key)) {
                return entry.value;
            }
        }
        return null;
    }

    public boolean hashtabDelete(String key) {
        int index = hashtabHash(key);
        for (Entry entry : table[index]) {
            if (entry.key.equals(key)) {
                table[index].remove(entry);
                size--;
                return true;
            }
        }
        return false;
    }

    public int size() {
        return size;
    }
}
