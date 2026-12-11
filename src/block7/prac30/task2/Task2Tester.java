package block7.prac30.task2;

import java.util.LinkedHashMap;
import java.util.Map;

public class Task2Tester {
    public static void main(String[] args) {
        Map<Character, Integer> frequencies = new LinkedHashMap<>();
        frequencies.put('a', 12);
        frequencies.put('b', 4);
        frequencies.put('c', 15);
        frequencies.put('d', 8);
        frequencies.put('e', 25);

        HuffmanNode root = HuffmanCoding.buildTree(frequencies);
        Map<Character, String> codes = HuffmanCoding.buildCodes(root);

        for (Map.Entry<Character, String> entry : codes.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }

        String encoded = HuffmanCoding.encode("bcd", codes);
        System.out.println("код: " + encoded);
    }
}
