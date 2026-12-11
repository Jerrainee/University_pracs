package block7.prac31.task1;

public class TwoThreeNode {
    public boolean isLeaf;
    public ProcessorRecord record;

    public TwoThreeNode[] children;
    public int childCount;
    public int minKey;
    public int key1; // минимум 2-го поддерева
    public int key2; // минимум 3-го поддерева

    public TwoThreeNode(ProcessorRecord record) {
        this.isLeaf = true;
        this.record = record;
        this.minKey = record.key;
    }

    public TwoThreeNode(TwoThreeNode c0, TwoThreeNode c1) {
        this.isLeaf = false;
        this.children = new TwoThreeNode[3];
        this.children[0] = c0;
        this.children[1] = c1;
        this.childCount = 2;
        updateKeys();
    }

    public void updateKeys() {
        if (isLeaf) {
            minKey = record.key;
            return;
        }
        if (childCount > 0) {
            minKey = children[0].minKey;
        }
        if (childCount >= 2) {
            key1 = children[1].minKey;
        }
        if (childCount == 3) {
            key2 = children[2].minKey;
        }
    }

    public String formatLabel() {
        if (isLeaf) {
            return String.valueOf(record.key);
        }
        if (childCount == 2) {
            return key1 + " -";
        }
        return key1 + " " + key2;
    }
}
