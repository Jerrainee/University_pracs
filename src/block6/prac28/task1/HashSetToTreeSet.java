package block6.prac28.task1;

import java.util.HashSet;
import java.util.TreeSet;

public class HashSetToTreeSet {

    // сортировка через TreeSet
    public static <T> TreeSet<T> convert(HashSet<T> hashSet) {
        if (hashSet == null) {
            return new TreeSet<>();
        }
        return new TreeSet<>(hashSet);
    }
}
