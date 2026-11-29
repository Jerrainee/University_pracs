package block6.prac28.task1;

import java.util.HashSet;
import java.util.TreeSet;

/**
 * Практическая работа № 28. Задание 1.
 * Преобразование структуры данных HashSet в структуру TreeSet.
 *
 * ДЛЯ ЗАЩИТЫ:
 * - HashSet основан на хеш-таблице (HashMap). Он не гарантирует порядок элементов,
 *   но операции добавления, поиска и удаления выполняются в среднем за O(1).
 * - TreeSet основан на красно-черном сбалансированном дереве поиска (TreeMap).
 *   Элементы в нем автоматически отсортированы в естественном порядке (Comparable)
 *   или с использованием переданного Comparator.
 * - При передаче HashSet в конструктор new TreeSet<>(hashSet) все элементы
 *   вставляются в дерево, что упорядочивает их. Сложность преобразования — O(N log N).
 */
public class HashSetToTreeSet {

    /**
     * Преобразует HashSet в отсортированный TreeSet.
     *
     * @param hashSet исходное хеш-множество
     * @param <T>     тип элементов
     * @return отсортированное множество TreeSet
     */
    public static <T> TreeSet<T> convert(HashSet<T> hashSet) {
        if (hashSet == null) {
            return new TreeSet<>();
        }
        return new TreeSet<>(hashSet);
    }
}
