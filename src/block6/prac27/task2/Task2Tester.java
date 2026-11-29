package block6.prac27.task2;

import block6.prac27.task1.hashtab;

public class Task2Tester {
    public static void main(String[] args) {
        hashtab table = new hashtab();

        String[][] data = {
                {"москва", "столица"},
                {"казань", "город"},
                {"пермь", "город"},
                {"уфа", "город"},
                {"самара", "город"},
                {"сочи", "курорт"},
                {"тула", "город"},
                {"омск", "город"},
                {"томск", "город"},
                {"псков", "город"}
        };

        for (String[] pair : data) {
            table.hashtabAdd(pair[0], pair[1]);
        }

        System.out.println("размер: " + table.size());

        for (String[] pair : data) {
            System.out.println(pair[0] + ": " + table.hashtabLookup(pair[0]));
        }
    }
}
