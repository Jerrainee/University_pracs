package block6.prac27.task1;

import java.util.LinkedList;

/**
 * Практическая работа № 27. Задание 1.
 * Реализация хеш-таблицы с разрешением коллизий методом цепочек (chaining).
 *
 * ДЛЯ ЗАЩИТЫ:
 * Хеш-таблица — это ассоциативный массив (словарь), сопоставляющий ключи со значениями.
 * Хеш-функция преобразует строковый ключ в целочисленный индекс бакета (ячейки массива).
 * При возникновении коллизии (когда разные ключи имеют один и тот же индекс)
 * элементы помещаются в связный список (цепочку) внутри данного бакета.
 */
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

    // Хеш-функция
    public int hashtabHash(String key) {
        if (key == null) return 0;
        return Math.abs(key.hashCode()) % table.length;
    }

    // Инициализация таблицы
    @SuppressWarnings("unchecked")
    public void hashtabInit() {
        table = new LinkedList[DEFAULT_CAPACITY];
        for (int i = 0; i < DEFAULT_CAPACITY; i++) {
            table[i] = new LinkedList<>();
        }
        size = 0;
    }

    // Добавление элемента
    public void hashtabAdd(String key, String value) {
        int index = hashtabHash(key);
        for (Entry entry : table[index]) {
            if (entry.key.equals(key)) {
                entry.value = value; // обновление при совпадении ключа
                return;
            }
        }
        table[index].add(new Entry(key, value));
        size++;
    }

    // Поиск элемента по ключу
    public String hashtabLookup(String key) {
        int index = hashtabHash(key);
        for (Entry entry : table[index]) {
            if (entry.key.equals(key)) {
                return entry.value;
            }
        }
        return null;
    }

    // Удаление элемента по ключу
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
