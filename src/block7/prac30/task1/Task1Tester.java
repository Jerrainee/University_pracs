package block7.prac30.task1;

public class Task1Tester {
    public static void main(String[] args) {
        Node tree1 = new Node(4,
                new Node(2, new Node(1), new Node(3)),
                new Node(6, new Node(5), new Node(7))
        );

        Node tree2 = new Node(4,
                new Node(2, new Node(1), new Node(3)),
                new Node(6, new Node(5), new Node(7))
        );

        System.out.println("высота: " + BinaryTreeOps.height(tree1));
        System.out.println("ширина: " + BinaryTreeOps.getMaxWidth(tree1));
        System.out.println("размер: " + BinaryTreeOps.size(tree1));
        System.out.println("поиск: " + BinaryTreeOps.lookup(tree1, 5));
        System.out.println("поиск: " + BinaryTreeOps.lookup(tree1, 99));
        System.out.println("совпадают: " + BinaryTreeOps.sameTree(tree1, tree2));

        BinaryTreeOps.reverse(tree1);
        System.out.println("после реверса: " + BinaryTreeOps.sameTree(tree1, tree2));
    }
}
