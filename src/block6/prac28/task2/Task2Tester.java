package block6.prac28.task2;

import java.util.HashMap;

public class Task2Tester {
    public static void main(String[] args) {
        HashMap<String, String> map = NameDictionary.createMap();

        int sameFirst = NameDictionary.getSameFirstNameCount(map);
        int sameLast = NameDictionary.getSameLastNameCount(map);

        System.out.println("размер: " + map.size());
        System.out.println("имена: " + sameFirst);
        System.out.println("фамилии: " + sameLast);

        int ivanCount = NameDictionary.getSameFirstNameCount(map, "иван");
        System.out.println("иван: " + ivanCount);
    }
}
