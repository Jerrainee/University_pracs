package block7.prac30.task1;

/**
 * Узел бинарного дерева.
 *
 * ДЛЯ ЗАЩИТЫ:
 * Каждый узел хранит целое значение (data) и две ссылки:
 * на левое поддерево (left) и правое поддерево (right).
 * Если дочернего узла нет, соответствующая ссылка равна null.
 */
public class Node {
    public int data;
    public Node left;
    public Node right;

    public Node(int data) {
        this.data = data;
    }

    public Node(int data, Node left, Node right) {
        this.data = data;
        this.left = left;
        this.right = right;
    }
}
