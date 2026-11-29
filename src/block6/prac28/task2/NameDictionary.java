package block6.prac28.task2;

import java.util.HashMap;
import java.util.Map;

/**
 * Практическая работа № 28. Задание 2.
 * Работа со словарем пар (фамилия, имя) на базе HashMap.
 *
 * ДЛЯ ЗАЩИТЫ:
 * - В ассоциативном массиве HashMap ключи (фамилии) строго уникальны. При попытке
 *   добавить пару с уже существующим ключом старое значение перезаписывается.
 *   Поэтому среди ключей в готовом HashMap дубликатов быть не может (количество одинаковых фамилий = 0).
 * - Значения (имена) могут повторяться. Для подсчета одинаковых имен мы считаем частоту
 *   каждого имени в коллекции map.values().
 *
 * Требования задания:
 * 1. Программа не должна отображать текст на экране (в данном классе нет вывода).
 * 2. Программа не должна считывать значения с клавиатуры.
 * 3. createMap() создает и возвращает HashMap<String, String> из 10 пар.
 * 4. getSameFirstNameCount() возвращает количество людей с одинаковыми именами.
 * 5. getSameLastNameCount() возвращает количество людей с одинаковой фамилией.
 */
public class NameDictionary {

    /**
     * Создает и заполняет словарь из 10 записей (фамилия, имя).
     *
     * @return заполненный HashMap<String, String>
     */
    public static HashMap<String, String> createMap() {
        HashMap<String, String> map = new HashMap<>();
        map.put("иванов", "александр");
        map.put("петров", "иван");
        map.put("сидоров", "алексей");
        map.put("смирнов", "иван");
        map.put("кузнецов", "дмитрий");
        map.put("попов", "александр");
        map.put("васильев", "сергей");
        map.put("павлов", "михаил");
        map.put("семенов", "иван");
        map.put("голубев", "андрей");
        return map;
    }

    /**
     * Подсчитывает общее количество людей, имеющих одинаковые (повторяющиеся) имена.
     *
     * @param map словарь (фамилия, имя)
     * @return количество записей с повторяющимися именами
     */
    public static int getSameFirstNameCount(HashMap<String, String> map) {
        if (map == null || map.isEmpty()) {
            return 0;
        }

        // подсчет частоты каждого имени
        Map<String, Integer> frequency = new HashMap<>();
        for (String firstName : map.values()) {
            frequency.put(firstName, frequency.getOrDefault(firstName, 0) + 1);
        }

        // суммируем всех людей, чье имя встречается больше одного раза
        int duplicateCount = 0;
        for (int count : frequency.values()) {
            if (count > 1) {
                duplicateCount += count;
            }
        }
        return duplicateCount;
    }

    /**
     * Подсчитывает количество людей с заданным именем.
     *
     * @param map  словарь
     * @param name искомое имя
     * @return количество людей с данным именем
     */
    public static int getSameFirstNameCount(HashMap<String, String> map, String name) {
        if (map == null || name == null) {
            return 0;
        }
        int count = 0;
        for (String firstName : map.values()) {
            if (name.equalsIgnoreCase(firstName)) {
                count++;
            }
        }
        return count;
    }

    /**
     * Подсчитывает общее количество людей с одинаковыми фамилиями.
     * В HashMap ключи уникальны, поэтому дубликатов ключей в структуре быть не может.
     *
     * @param map словарь (фамилия, имя)
     * @return количество повторяющихся фамилий (в HashMap всегда 0)
     */
    public static int getSameLastNameCount(HashMap<String, String> map) {
        if (map == null || map.isEmpty()) {
            return 0;
        }

        Map<String, Integer> frequency = new HashMap<>();
        for (String lastName : map.keySet()) {
            frequency.put(lastName, frequency.getOrDefault(lastName, 0) + 1);
        }

        int duplicateCount = 0;
        for (int count : frequency.values()) {
            if (count > 1) {
                duplicateCount += count;
            }
        }
        return duplicateCount;
    }

    /**
     * Подсчитывает количество людей с заданной фамилией.
     * Так как фамилия является ключом, результат может быть 0 или 1.
     *
     * @param map      словарь
     * @param lastName искомая фамилия
     * @return 1 если фамилия есть в словаре, иначе 0
     */
    public static int getSameLastNameCount(HashMap<String, String> map, String lastName) {
        if (map == null || lastName == null) {
            return 0;
        }
        return map.containsKey(lastName.toLowerCase()) ? 1 : 0;
    }
}
