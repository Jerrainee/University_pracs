package block6.prac27.task1;

/**
 * Практическая работа № 27. Задание 1.
 * Тестирование базовых функций хеш-таблицы (hashtab):
 * - hashtabInit
 * - hashtabAdd
 * - hashtabLookup
 * - hashtabDelete
 *
 * ДЛЯ ЗАЩИТЫ:
 * Хеш-таблица использует массив списков (цепочек).
 * Хеш-код вычисляется через key.hashCode(), затем берется остаток от деления
 * на размер таблицы для получения индекса ячейки (бакета).
 */
public class Task1Tester {
    public static void main(String[] args) {
        hashtab table = new hashtab();

        // добавление элементов
        table.hashtabAdd("яблоко", "фрукт");
        table.hashtabAdd("морковь", "овощ");

        // поиск элементов
        System.out.println("поиск: " + table.hashtabLookup("яблоко"));
        System.out.println("поиск: " + table.hashtabLookup("морковь"));

        // удаление элемента
        boolean deleted = table.hashtabDelete("яблоко");
        System.out.println("удалено: " + deleted);
        System.out.println("поиск: " + table.hashtabLookup("яблоко"));
    }
}
