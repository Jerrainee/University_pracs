package block6.prac27.task3;

import block6.prac27.task1.hashtab;

/**
 * Практическая работа № 27. Задание 3.
 * Демонстрация поиска элемента по ключу (hashtabLookup) и удаления элемента (hashtabDelete).
 *
 * ДЛЯ ЗАЩИТЫ:
 * 1. Поиск (lookup): хеш-функция вычисляет индекс ячейки массива за O(1),
 *    затем в списке просматриваются элементы цепочки. В среднем сложность O(1).
 * 2. Удаление (delete): находится ячейка за O(1), элемент удаляется из списка за O(L),
 *    где L — длина цепочки (при хорошей хеш-функции L близко к 1).
 */
public class Task3Tester {
    public static void main(String[] args) {
        hashtab table = new hashtab();

        // заполнение тестовыми данными
        table.hashtabAdd("ручка", "синяя");
        table.hashtabAdd("тетрадь", "клетка");
        table.hashtabAdd("линейка", "деревянная");

        // 1. успешный поиск
        System.out.println("поиск: " + table.hashtabLookup("ручка"));

        // 2. поиск несуществующего ключа
        System.out.println("поиск: " + table.hashtabLookup("карандаш"));

        // 3. удаление существующего элемента
        boolean removedExisting = table.hashtabDelete("тетрадь");
        System.out.println("удалено: " + removedExisting);

        // 4. проверка после удаления
        System.out.println("проверка: " + table.hashtabLookup("тетрадь"));

        // 5. удаление несуществующего элемента
        boolean removedMissing = table.hashtabDelete("ластик");
        System.out.println("удалено: " + removedMissing);
    }
}
