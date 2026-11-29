package block6.prac28.task3;

import java.util.LinkedList;

/**
 * Практическая работа № 28. Задание 3.
 * Хеш-таблица с вещественными ключами (Double).
 *
 * ДЛЯ ЗАЩИТЫ:
 * Хеш-функция реализована методом умножения (Р. Седжвик, 1995, с. 575):
 * h(k) = floor(M * ((k * A) mod 1)),
 * где:
 * - k — ключ (вещественное число, Double),
 * - M — размер таблицы (количество бакетов),
 * - A — константа золотого сечения (sqrt(5) - 1) / 2 ≈ 0.6180339887,
 *   предложенная Д. Кнутом для наилучшего рассеивания ключей,
 * - ((k * A) mod 1) — дробная часть произведения (k * A).
 *
 * Разрешение коллизий:
 * Используется метод цепочек (chaining) — каждая ячейка таблицы хранит
 * связный список пар (ключ, значение).
 */
public class RealHashTable {

    // константа золотого сечения по Кнуту / Седжвику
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

    /**
     * Хеш-функция умножения для вещественного ключа (Седжвик, с. 575).
     *
     * @param key вещественный ключ
     * @return индекс ячейки таблицы
     */
    public int hash(Double key) {
        if (key == null) {
            return 0;
        }
        // произведение ключа на константу золотого сечения
        double product = Math.abs(key) * A;
        // выделение дробной части
        double fractional = product - Math.floor(product);
        // приведение к диапазону [0, table.length - 1]
        int index = (int) (table.length * fractional);
        return Math.min(index, table.length - 1);
    }

    /**
     * Вставка или обновление значения по вещественному ключу.
     */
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

    /**
     * Поиск значения по вещественному ключу.
     *
     * @param key ключ
     * @return значение или null при отсутствии
     */
    public String get(Double key) {
        int index = hash(key);
        for (Entry entry : table[index]) {
            if (entry.key.equals(key)) {
                return entry.value;
            }
        }
        return null;
    }

    /**
     * Удаление записи по ключу.
     *
     * @param key ключ
     * @return true, если запись была найдена и удалена
     */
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
