package block6.prac28.task2;

import java.util.HashMap;

/**
 * Практическая работа № 28. Задание 2.
 * Тестирование класса NameDictionary:
 * создание словаря и подсчет одинаковых имен и фамилий.
 */
public class Task2Tester {
    public static void main(String[] args) {
        HashMap<String, String> map = NameDictionary.createMap();

        int sameFirst = NameDictionary.getSameFirstNameCount(map);
        int sameLast = NameDictionary.getSameLastNameCount(map);

        System.out.println("размер: " + map.size());
        System.out.println("имена: " + sameFirst);
        System.out.println("фамилии: " + sameLast);

        // пример проверки конкретного имени
        int ivanCount = NameDictionary.getSameFirstNameCount(map, "иван");
        System.out.println("иван: " + ivanCount);
    }
}
