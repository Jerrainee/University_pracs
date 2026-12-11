package block7.prac30.task3;

import java.util.Stack;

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
                return 2; // дубликат ключа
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

    public boolean delete(int item) {
        Node parent = null;
        Node z = root;

        while (z != null && z.data != item) {
            parent = z;
            if (item > z.data) {
                z = z.right;
            } else {
                z = z.left;
            }
        }

        if (z == null) {
            return false;
        }

        Node replacement;
        if (z.right == null) {
            replacement = z.left; // нет правого потомка
        } else {
            Node y = z.right;
            if (y.left == null) {
                y.left = z.left; // у правого нет левого
                replacement = y;
            } else {
                // преемник справа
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

    // нерекурсивный обход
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

    public boolean isBST() {
        return isBSTUtil(root, Integer.MIN_VALUE, Integer.MAX_VALUE);
    }

    // проверка границ [min, max]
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

    // удаление снизу вверх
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
