package block7.prac30.task1;

public class BinaryTreeOps {

    public static int height(Node root) {
        if (root == null) {
            return 0;
        }
        int h1 = height(root.left);
        int h2 = height(root.right);
        return Math.max(h1, h2) + 1;
    }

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

    public static int getMaxWidth(Node root) {
        int maxWidth = 0;
        int h = height(root);
        for (int i = 1; i <= h; i++) {
            int width = getWidth(root, i);
            if (width > maxWidth) {
                maxWidth = width;
            }
        }
        return maxWidth;
    }

    // узлы на уровне
    public static int getWidth(Node root, int level) {
        if (root == null) {
            return 0;
        }
        if (level == 1) {
            return 1;
        }
        return getWidth(root.left, level - 1) + getWidth(root.right, level - 1);
    }

    public static int size(Node node) {
        if (node == null) {
            return 0;
        }
        return size(node.left) + 1 + size(node.right);
    }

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
