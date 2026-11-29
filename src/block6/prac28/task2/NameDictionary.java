package block6.prac28.task2;

import java.util.HashMap;
import java.util.Map;

public class NameDictionary {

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

    public static int getSameFirstNameCount(HashMap<String, String> map) {
        if (map == null || map.isEmpty()) {
            return 0;
        }

        // подсчет частот
        Map<String, Integer> frequency = new HashMap<>();
        for (String firstName : map.values()) {
            frequency.put(firstName, frequency.getOrDefault(firstName, 0) + 1);
        }

        // сумма дубликатов
        int duplicateCount = 0;
        for (int count : frequency.values()) {
            if (count > 1) {
                duplicateCount += count;
            }
        }
        return duplicateCount;
    }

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

    public static int getSameLastNameCount(HashMap<String, String> map, String lastName) {
        if (map == null || lastName == null) {
            return 0;
        }
        return map.containsKey(lastName.toLowerCase()) ? 1 : 0;
    }
}
