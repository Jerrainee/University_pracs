package block7.prac30.task3;

import java.util.Stack;

/**
 * Практическая работа № 30 (часть 2). Задание 3.
 * Бинарное поисковое дерево (BST — Binary Search Tree), переписанное с Си на Java.
 *
 * ДЛЯ ЗАЩИТЫ:
 * Свойства BST для каждого узла X:
 * 1. Все значения в левом поддереве СТРОГО МЕНЬШЕ значения X (left < X).
 * 2. Все значения в правом поддереве СТРОГО БОЛЬШЕ значения X (right > X).
 * 3. Симметричный обход (in-order: левое -> узел -> правое) выводит все элементы
 *    в строго отсортированном по возрастанию порядке.
 *
 * Сложность операций (поиска, вставки, удаления):
 * - В сбалансированном дереве: O(log N).
 * - В вырожденном дереве (если вставлять уже отсортированные числа): O(N),
 *   поскольку дерево вытягивается в линейный связный список.
 *
 * Три случая удаления узла Z:
 * а) У Z нет правого потомка (z.right == null): заменяем Z на его левое поддерево z.left.
 * б) У правого потомка Y = z.right нет левого потомка (y.left == null): ставим Y на место Z,
 *    передавая ему левое поддерево Z (y.left = z.left).
 * в) Общий случай (два потомка и у правого потомка есть левый): ищем преемника (successor) —
 *    самый левый (наименьший) узел X в правом поддереве Z, и ставим X на место Z.
 */
public class BinarySearchTree {

    public static class Node {
        public int data;
        public Node left;
        public Node right;

        public Node(int data) {
            this.data = data;
        }
    }

    private Node root;
    private int count;

    public BinarySearchTree() {
        this.root = null;
        this.count = 0;
    }

    /**
     * Поиск узла в дереве (листинг 3).
     * Возвращает true, если ключ найден, иначе false.
     */
    public boolean binSearch(int item) {
        Node current = root;
        while (current != null) {
            if (item == current.data) {
                return true;
            } else if (item > current.data) {
                current = current.right;
            } else {
                current = current.left;
            }
        }
        return false;
    }

    /**
     * Вставка нового элемента в BST (листинг 4).
     * Возвращает 1 — успешно вставлен, 2 — такой элемент уже существует.
     */
    public int insert(int item) {
        if (root == null) {
            root = new Node(item);
            count++;
            return 1;
        }

        Node current = root;
        Node parent = null;

        while (current != null) {
            if (item == current.data) {
                return 2; // дубликаты в BST не вставляются
            }
            parent = current;
            if (item > current.data) {
                current = current.right;
            } else {
                current = current.left;
            }
        }

        Node newNode = new Node(item);
        if (item > parent.data) {
            parent.right = newNode;
        } else {
            parent.left = newNode;
        }
        count++;
        return 1;
    }

    /**
     * Удаление узла из BST с разбором всех 3 случаев (листинг 5).
     * Возвращает true, если узел найден и удален, иначе false.
     */
    public boolean delete(int item) {
        Node parent = null;
        Node z = root;

        // 1. Поиск удаляемого узла z и его родителя parent
        while (z != null && z.data != item) {
            parent = z;
            if (item > z.data) {
                z = z.right;
            } else {
                z = z.left;
            }
        }

        if (z == null) {
            return false; // элемент не найден
        }

        // 2. Определяем узел replacement, который встанет на место удаляемого z
        Node replacement;
        if (z.right == null) {
            // Вариант (a): нет правого поддерева -> заменяем левым
            replacement = z.left;
        } else {
            Node y = z.right;
            if (y.left == null) {
                // Вариант (b): у правого потомка y нет левого сына -> ставим y
                y.left = z.left;
                replacement = y;
            } else {
                // Вариант (c): ищем наименьший узел x в правом поддереве
                Node xParent = y;
                Node x = y.left;
                while (x.left != null) {
                    xParent = x;
                    x = x.left;
                }
                xParent.left = x.right;
                x.left = z.left;
                x.right = z.right;
                replacement = x;
            }
        }

        // 3. Прикрепляем replacement к родителю удаленного узла (или делаем новым корнем)
        if (parent == null) {
            root = replacement;
        } else if (parent.left == z) {
            parent.left = replacement;
        } else {
            parent.right = replacement;
        }

        count--;
        return true;
    }

    /**
     * Рекурсивный симметричный обход (in-order) всего дерева (листинг 6).
     */
    public void walk() {
        walkNode(root);
        System.out.println();
    }

    private void walkNode(Node node) {
        if (node == null) {
            return;
        }
        walkNode(node.left);
        System.out.print(node.data + " ");
        walkNode(node.right);
    }

    /**
     * Нерекурсивный обход дерева с использованием явного стека (листинг 8).
     */
    public void traverse() {
        Stack<Node> stack = new Stack<>();
        Node current = root;

        while (true) {
            while (current != null) {
                stack.push(current);
                current = current.left;
            }
            if (stack.isEmpty()) {
                break;
            }
            current = stack.pop();
            System.out.print(current.data + " ");
            current = current.right;
        }
        System.out.println();
    }

    /**
     * Поиск минимального элемента (крайний левый узел, листинг 10).
     */
    public Integer treeMinimum() {
        if (root == null) {
            return null;
        }
        Node current = root;
        while (current.left != null) {
            current = current.left;
        }
        return current.data;
    }

    /**
     * Поиск максимального элемента (крайний правый узел, листинг 10).
     */
    public Integer treeMaximum() {
        if (root == null) {
            return null;
        }
        Node current = root;
        while (current.right != null) {
            current = current.right;
        }
        return current.data;
    }

    /**
     * Проверка, удовлетворяет ли дерево условию бинарного поискового дерева (листинг 11).
     */
    public boolean isBST() {
        return isBSTUtil(root, Integer.MIN_VALUE, Integer.MAX_VALUE);
    }

    private boolean isBSTUtil(Node node, int min, int max) {
        if (node == null) {
            return true;
        }
        if (node.data < min || node.data > max) {
            return false;
        }
        return isBSTUtil(node.left, min, node.data - 1)
                && isBSTUtil(node.right, node.data + 1, max);
    }

    /**
     * Полное удаление дерева с обнулением ссылок от листьев к корню (листинг 9).
     */
    public void destroy() {
        destroyNode(root);
        root = null;
        count = 0;
    }

    private void destroyNode(Node node) {
        if (node == null) {
            return;
        }
        destroyNode(node.left);
        destroyNode(node.right);
        node.left = null;
        node.right = null;
    }

    public int size() {
        return count;
    }
}
