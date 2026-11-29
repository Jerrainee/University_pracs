package block6.prac27.task3;

import block6.prac27.task1.hashtab;

public class Task3Tester {
    public static void main(String[] args) {
        hashtab table = new hashtab();

        table.hashtabAdd("ручка", "синяя");
        table.hashtabAdd("тетрадь", "клетка");
        table.hashtabAdd("линейка", "деревянная");

        System.out.println("поиск: " + table.hashtabLookup("ручка"));

        System.out.println("поиск: " + table.hashtabLookup("карандаш"));

        boolean removedExisting = table.hashtabDelete("тетрадь");
        System.out.println("удалено: " + removedExisting);

        System.out.println("проверка: " + table.hashtabLookup("тетрадь"));

        boolean removedMissing = table.hashtabDelete("ластик");
        System.out.println("удалено: " + removedMissing);
    }
}
