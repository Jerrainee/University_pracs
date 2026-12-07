package block7.prac30.task2;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Практическая работа № 30. Задание 2.
 * Тестирование алгоритма Хаффмана на частотах из методички:
 * a: 12, b: 4, c: 15, d: 8, e: 25.
 */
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

        // Кодирование тестового сообщения "bcd" из методички
        String encoded = HuffmanCoding.encode("bcd", codes);
        System.out.println("код: " + encoded);
    }
}
