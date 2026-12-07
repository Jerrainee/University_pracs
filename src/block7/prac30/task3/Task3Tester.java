package block7.prac30.task3;

/**
 * Практическая работа № 30 (часть 2). Задание 3.
 * Тестирование BST по заданию методички:
 * 1. Создать BST из 10 узлов и распечатать содержимое.
 * 2. Удалить один узел.
 * 3. Повторно распечатать для проверки удаления.
 * 4. Полностью удалить дерево (destroy).
 */
public class Task3Tester {
    public static void main(String[] args) {
        BinarySearchTree bst = new BinarySearchTree();

        // 1. Вставка 10 узлов в дерево
        int[] values = {50, 30, 70, 20, 40, 60, 80, 10, 35, 65};
        for (int v : values) {
            bst.insert(v);
        }

        System.out.println("размер: " + bst.size());
        System.out.println("bst: " + bst.isBST());
        System.out.println("минимум: " + bst.treeMinimum());
        System.out.println("максимум: " + bst.treeMaximum());

        // Печать содержимого дерева (рекурсивный и нерекурсивный обходы)
        System.out.print("обход: ");
        bst.walk();

        // 2. Удаление узла (например, 30 — узел с двумя потомками)
        boolean deleted = bst.delete(30);
        System.out.println("удалено: " + deleted);

        // 3. Повторная распечатка нерекурсивным методом traverse()
        System.out.print("стек: ");
        bst.traverse();
        System.out.println("поиск: " + bst.binSearch(30));

        // 4. Полное удаление дерева
        bst.destroy();
        System.out.println("размер: " + bst.size());
    }
}
