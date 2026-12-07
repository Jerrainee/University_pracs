package block7.prac30.task1;

/**
 * Практическая работа № 30. Задание 1.
 * Алгоритмы работы с бинарным деревом (перенесены на Java из листингов 2–7 методички).
 *
 * ДЛЯ ЗАЩИТЫ:
 * Бинарное дерево — рекурсивная структура данных, где каждый узел имеет не более
 * двух потомков (left и right). Почти все базовые алгоритмы над деревом
 * естественно пишутся с помощью рекурсии:
 * - height: 1 + max(height(left), height(right)), сложность O(N).
 * - reverse: меняет местами left и right в каждом узле, сложность O(N).
 * - lookup: поиск значения в бинарном дереве поиска за O(H), где H — высота.
 * - getMaxWidth: находит уровень с максимальным числом узлов.
 * - size: 1 + size(left) + size(right), сложность O(N).
 * - sameTree: поэлементно сравнивает структуру и значения двух деревьев.
 */
public class BinaryTreeOps {

    /**
     * Вычисляет высоту бинарного дерева (листинг 2).
     */
    public static int height(Node root) {
        if (root == null) {
            return 0;
        }
        int h1 = height(root.left);
        int h2 = height(root.right);
        return Math.max(h1, h2) + 1;
    }

    /**
     * Зеркально отражает бинарное дерево (листинг 3).
     * Меняет левого и правого потомка местами у каждого узла.
     */
    public static void reverse(Node root) {
        if (root == null) {
            return;
        }
        Node temp = root.left;
        root.left = root.right;
        root.right = temp;
        reverse(root.left);
        reverse(root.right);
    }

    /**
     * Рекурсивный поиск значения в бинарном поисковом дереве (листинг 4).
     */
    public static boolean lookup(Node node, int target) {
        if (node == null) {
            return false;
        }
        if (target == node.data) {
            return true;
        }
        if (target < node.data) {
            return lookup(node.left, target);
        } else {
            return lookup(node.right, target);
        }
    }

    /**
     * Вычисляет максимальную ширину дерева (наибольшее число узлов на одном уровне, листинг 5).
     */
    public static int getMaxWidth(Node root) {
        int maxWidth = 0;
        int h = height(root);
        // Перебираем все уровни от 1 (корень) до h (листья)
        for (int i = 1; i <= h; i++) {
            int width = getWidth(root, i);
            if (width > maxWidth) {
                maxWidth = width;
            }
        }
        return maxWidth;
    }

    /**
     * Считает количество узлов на заданном уровне level (корень на уровне 1).
     */
    public static int getWidth(Node root, int level) {
        if (root == null) {
            return 0;
        }
        if (level == 1) {
            return 1;
        }
        return getWidth(root.left, level - 1) + getWidth(root.right, level - 1);
    }

    /**
     * Подсчитывает общее количество узлов в дереве (листинг 6).
     */
    public static int size(Node node) {
        if (node == null) {
            return 0;
        }
        return size(node.left) + 1 + size(node.right);
    }

    /**
     * Проверяет, полностью ли совпадают два бинарных дерева по структуре и значениям (листинг 7).
     */
    public static boolean sameTree(Node a, Node b) {
        if (a == null && b == null) {
            return true;
        }
        if (a != null && b != null) {
            return a.data == b.data
                    && sameTree(a.left, b.left)
                    && sameTree(a.right, b.right);
        }
        return false;
    }
}
