package block7.prac31.task1;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class TwoThreeTree {

    private TwoThreeNode root;

    public boolean isEmpty() {
        return root == null;
    }

    public ProcessorRecord search(int key) {
        TwoThreeNode current = root;
        while (current != null && !current.isLeaf) {
            if (key < current.key1) {
                current = current.children[0];
            } else if (current.childCount == 2 || key < current.key2) {
                current = current.children[1];
            } else {
                current = current.children[2];
            }
        }
        if (current != null && current.record.key == key) {
            return current.record;
        }
        return null;
    }

    public boolean insert(ProcessorRecord record) {
        if (search(record.key) != null) {
            return false;
        }

        TwoThreeNode newLeaf = new TwoThreeNode(record);

        if (root == null) {
            root = newLeaf;
            return true;
        }

        if (root.isLeaf) {
            if (newLeaf.minKey < root.minKey) {
                root = new TwoThreeNode(newLeaf, root);
            } else {
                root = new TwoThreeNode(root, newLeaf);
            }
            return true;
        }

        TwoThreeNode splitNode = insertRec(root, newLeaf);
        if (splitNode != null) {
            root = new TwoThreeNode(root, splitNode); // рост высоты вверх
        }
        return true;
    }

    private TwoThreeNode insertRec(TwoThreeNode node, TwoThreeNode newLeaf) {
        if (node.children[0].isLeaf) {
            return insertChildIntoNode(node, newLeaf);
        }

        int targetIdx;
        if (newLeaf.minKey < node.key1) {
            targetIdx = 0;
        } else if (node.childCount == 2 || newLeaf.minKey < node.key2) {
            targetIdx = 1;
        } else {
            targetIdx = 2;
        }

        TwoThreeNode splitChild = insertRec(node.children[targetIdx], newLeaf);
        node.updateKeys();

        if (splitChild != null) {
            return insertChildIntoNode(node, splitChild);
        }
        return null;
    }

    private TwoThreeNode insertChildIntoNode(TwoThreeNode node, TwoThreeNode newChild) {
        List<TwoThreeNode> list = new ArrayList<>(4);
        for (int i = 0; i < node.childCount; i++) {
            list.add(node.children[i]);
        }

        int pos = 0;
        while (pos < list.size() && list.get(pos).minKey < newChild.minKey) {
            pos++;
        }
        list.add(pos, newChild);

        if (list.size() <= 3) {
            for (int i = 0; i < list.size(); i++) {
                node.children[i] = list.get(i);
            }
            node.childCount = list.size();
            node.updateKeys();
            return null;
        }

        // расщепление 4 потомков
        node.children[0] = list.get(0);
        node.children[1] = list.get(1);
        node.children[2] = null;
        node.childCount = 2;
        node.updateKeys();

        return new TwoThreeNode(list.get(2), list.get(3));
    }

    public boolean delete(int key) {
        if (root == null) {
            return false;
        }
        if (root.isLeaf) {
            if (root.record.key == key) {
                root = null;
                return true;
            }
            return false;
        }

        boolean removed = deleteRec(root, key);
        if (!removed) {
            return false;
        }

        if (!root.isLeaf && root.childCount == 1) {
            root = root.children[0]; // уменьшение высоты
        }
        return true;
    }

    private boolean deleteRec(TwoThreeNode node, int key) {
        if (node.children[0].isLeaf) {
            int foundIdx = -1;
            for (int i = 0; i < node.childCount; i++) {
                if (node.children[i].record.key == key) {
                    foundIdx = i;
                    break;
                }
            }
            if (foundIdx == -1) {
                return false;
            }
            removeChildAt(node, foundIdx);
            node.updateKeys();
            return true;
        }

        int idx;
        if (key < node.key1) {
            idx = 0;
        } else if (node.childCount == 2 || key < node.key2) {
            idx = 1;
        } else {
            idx = 2;
        }

        if (!deleteRec(node.children[idx], key)) {
            return false;
        }

        TwoThreeNode child = node.children[idx];
        if (child.childCount == 1) {
            rebalanceChild(node, idx);
        }
        node.updateKeys();
        return true;
    }

    private void rebalanceChild(TwoThreeNode parent, int idx) {
        TwoThreeNode child = parent.children[idx];

        // переливание от левого
        if (idx > 0 && parent.children[idx - 1].childCount == 3) {
            TwoThreeNode leftSib = parent.children[idx - 1];
            child.children[1] = child.children[0];
            child.children[0] = leftSib.children[2];
            child.childCount = 2;
            leftSib.children[2] = null;
            leftSib.childCount = 2;
            leftSib.updateKeys();
            child.updateKeys();
            return;
        }

        // переливание от правого
        if (idx + 1 < parent.childCount && parent.children[idx + 1].childCount == 3) {
            TwoThreeNode rightSib = parent.children[idx + 1];
            child.children[1] = rightSib.children[0];
            child.childCount = 2;
            removeChildAt(rightSib, 0);
            rightSib.updateKeys();
            child.updateKeys();
            return;
        }

        // слияние с левым
        if (idx > 0) {
            TwoThreeNode leftSib = parent.children[idx - 1];
            leftSib.children[2] = child.children[0];
            leftSib.childCount = 3;
            leftSib.updateKeys();
            removeChildAt(parent, idx);
            return;
        }

        // слияние с правым
        TwoThreeNode rightSib = parent.children[1];
        rightSib.children[2] = rightSib.children[1];
        rightSib.children[1] = rightSib.children[0];
        rightSib.children[0] = child.children[0];
        rightSib.childCount = 3;
        rightSib.updateKeys();
        removeChildAt(parent, 0);
    }

    private void removeChildAt(TwoThreeNode node, int idx) {
        for (int i = idx; i < node.childCount - 1; i++) {
            node.children[i] = node.children[i + 1];
        }
        node.children[node.childCount - 1] = null;
        node.childCount--;
    }

    public void printLevelsBottomUp() {
        if (root == null) {
            System.out.println("пусто");
            return;
        }

        List<List<String>> levels = new ArrayList<>();
        Queue<TwoThreeNode> queue = new LinkedList<>();
        queue.add(root);

        while (!queue.isEmpty()) {
            int levelSize = queue.size();
            List<String> currentLevel = new ArrayList<>();
            for (int i = 0; i < levelSize; i++) {
                TwoThreeNode node = queue.poll();
                currentLevel.add(node.formatLabel());
                if (!node.isLeaf) {
                    for (int c = 0; c < node.childCount; c++) {
                        queue.add(node.children[c]);
                    }
                }
            }
            levels.add(currentLevel);
        }

        for (int i = levels.size() - 1; i >= 0; i--) {
            System.out.println(String.join(", ", levels.get(i)));
        }
    }

    public void printPostOrder() {
        if (root == null) {
            System.out.println("пусто");
            return;
        }
        List<String> out = new ArrayList<>();
        collectPostOrder(root, out);
        System.out.println(String.join(", ", out));
    }

    private void collectPostOrder(TwoThreeNode node, List<String> out) {
        if (node == null) {
            return;
        }
        if (!node.isLeaf) {
            for (int i = 0; i < node.childCount; i++) {
                collectPostOrder(node.children[i], out);
            }
        }
        out.add(node.formatLabel());
    }

    public List<ProcessorRecord> getAllRecords() {
        List<ProcessorRecord> records = new ArrayList<>();
        collectLeaves(root, records);
        return records;
    }

    private void collectLeaves(TwoThreeNode node, List<ProcessorRecord> records) {
        if (node == null) {
            return;
        }
        if (node.isLeaf) {
            records.add(node.record);
            return;
        }
        for (int i = 0; i < node.childCount; i++) {
            collectLeaves(node.children[i], records);
        }
    }
}
