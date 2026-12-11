package block7.prac30.task3;

public class Task3Tester {
    public static void main(String[] args) {
        BinarySearchTree bst = new BinarySearchTree();

        int[] values = {50, 30, 70, 20, 40, 60, 80, 10, 35, 65};
        for (int v : values) {
            bst.insert(v);
        }

        System.out.println("размер: " + bst.size());
        System.out.println("bst: " + bst.isBST());
        System.out.println("минимум: " + bst.treeMinimum());
        System.out.println("максимум: " + bst.treeMaximum());

        System.out.print("обход: ");
        bst.walk();

        boolean deleted = bst.delete(30);
        System.out.println("удалено: " + deleted);

        System.out.print("стек: ");
        bst.traverse();
        System.out.println("поиск: " + bst.binSearch(30));

        bst.destroy();
        System.out.println("размер: " + bst.size());
    }
}
