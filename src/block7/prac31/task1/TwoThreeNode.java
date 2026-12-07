package block7.prac31.task1;

/**
 * Узел 2-3 дерева.
 *
 * ДЛЯ ЗАЩИТЫ:
 * В данной реализации (листовое 2-3 дерево по методичке № 31):
 * - Данные (записи ProcessorRecord) хранятся ТОЛЬКО в листьях (isLeaf == true).
 * - Внутренние узлы имеют 2 или 3 потомка (children[0..childCount-1]).
 * - Внутренний узел хранит два направляющих ключа:
 *   key1 — минимальный ключ во 2-м поддереве (children[1]);
 *   key2 — минимальный ключ в 3-м поддереве (children[2]), если childCount == 3.
 * - minKey — минимальный ключ во всем поддереве данного узла (нужен для быстрого обновления ключей предков).
 */
public class TwoThreeNode {
    public boolean isLeaf;
    public ProcessorRecord record;

    public TwoThreeNode[] children;
    public int childCount;
    public int minKey;
    public int key1;
    public int key2;

    // Создание листового узла
    public TwoThreeNode(ProcessorRecord record) {
        this.isLeaf = true;
        this.record = record;
        this.minKey = record.key;
    }

    // Создание внутреннего узла с 2 потомками
    public TwoThreeNode(TwoThreeNode c0, TwoThreeNode c1) {
        this.isLeaf = false;
        this.children = new TwoThreeNode[3];
        this.children[0] = c0;
        this.children[1] = c1;
        this.childCount = 2;
        updateKeys();
    }

    /**
     * Пересчитывает minKey, key1 и key2 по текущим дочерним узлам.
     */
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

    /**
     * Строковое представление вершины по условию команды L:
     * - для листа: только ключ;
     * - для внутреннего узла с 2 сыновьями: "key1 -";
     * - для внутреннего узла с 3 сыновьями: "key1 key2".
     */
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
