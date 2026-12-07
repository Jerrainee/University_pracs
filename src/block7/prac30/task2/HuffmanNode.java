package block7.prac30.task2;

/**
 * Узел дерева Хаффмана.
 * Реализует Comparable для автоматической сортировки по возрастанию частоты в PriorityQueue.
 */
public class HuffmanNode implements Comparable<HuffmanNode> {
    public final char symbol;
    public final int frequency;
    public final HuffmanNode left;
    public final HuffmanNode right;

    // Конструктор для листа (конкретный символ и его частота)
    public HuffmanNode(char symbol, int frequency) {
        this.symbol = symbol;
        this.frequency = frequency;
        this.left = null;
        this.right = null;
    }

    // Конструктор для внутреннего узла, объединяющего два поддерева
    public HuffmanNode(int frequency, HuffmanNode left, HuffmanNode right) {
        this.symbol = '\0';
        this.frequency = frequency;
        this.left = left;
        this.right = right;
    }

    public boolean isLeaf() {
        return left == null && right == null;
    }

    @Override
    public int compareTo(HuffmanNode other) {
        return Integer.compare(this.frequency, other.frequency);
    }
}
