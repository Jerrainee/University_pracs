package block7.prac30.task2;

import java.util.HashMap;
import java.util.Map;
import java.util.PriorityQueue;

/**
 * Практическая работа № 30. Задание 2.
 * Реализация алгоритма Хаффмана для оптимального префиксного кодирования (сжатия данных).
 *
 * ДЛЯ ЗАЩИТЫ:
 * Алгоритм Хаффмана (David Huffman) строит двоичное дерево с минимальной взвешенной
 * суммой длин путей от корня до листьев (что дает минимальную длину закодированной строки):
 * 1. Для каждого символа создается листовой узел с его частотой, все узлы кладутся в min-кучу (PriorityQueue).
 * 2. Пока в очереди более 1 узла:
 *    - извлекаем два узла с НАИМЕНЬШИМИ частотами (left и right),
 *    - создаем новый родительский узел с суммой их частот (left.frequency + right.frequency),
 *    - возвращаем новый узел обратно в PriorityQueue.
 * 3. Последний оставшийся узел — корень дерева Хаффмана.
 * 4. Обход дерева: шаг влево добавляет бит '0', шаг вправо — бит '1'.
 *    Чем чаще встречается символ, тем ближе к корню он находится и тем короче его код!
 *    Префиксное свойство: ни один код не является префиксом другого (коды лежат только в листьях),
 *    поэтому закодированный битовый поток декодируется однозначно без разделителей.
 */
public class HuffmanCoding {

    /**
     * Строит дерево Хаффмана по таблице частот символов.
     */
    public static HuffmanNode buildTree(Map<Character, Integer> frequencies) {
        PriorityQueue<HuffmanNode> pq = new PriorityQueue<>();

        for (Map.Entry<Character, Integer> entry : frequencies.entrySet()) {
            pq.add(new HuffmanNode(entry.getKey(), entry.getValue()));
        }

        // На каждом шаге объединяем 2 дерева с минимальными суммарными частотами
        while (pq.size() > 1) {
            HuffmanNode left = pq.poll();
            HuffmanNode right = pq.poll();
            HuffmanNode parent = new HuffmanNode(left.frequency + right.frequency, left, right);
            pq.add(parent);
        }

        return pq.poll();
    }

    /**
     * Формирует таблицу соответствия "символ -> битовый код".
     */
    public static Map<Character, String> buildCodes(HuffmanNode root) {
        Map<Character, String> codes = new HashMap<>();
        generateCodes(root, "", codes);
        return codes;
    }

    private static void generateCodes(HuffmanNode node, String prefix, Map<Character, String> codes) {
        if (node == null) {
            return;
        }
        if (node.isLeaf()) {
            // Если в алфавите всего 1 символ, даем ему код "0"
            codes.put(node.symbol, prefix.isEmpty() ? "0" : prefix);
            return;
        }
        generateCodes(node.left, prefix + "0", codes);
        generateCodes(node.right, prefix + "1", codes);
    }

    /**
     * Кодирует исходную строку с помощью таблицы кодов Хаффмана.
     */
    public static String encode(String text, Map<Character, String> codes) {
        StringBuilder sb = new StringBuilder();
        for (char c : text.toCharArray()) {
            sb.append(codes.get(c));
        }
        return sb.toString();
    }
}
