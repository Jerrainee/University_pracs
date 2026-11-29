package block6.prac28.task1;

import java.util.HashSet;
import java.util.TreeSet;

/**
 * Практическая работа № 28. Задание 1.
 * Тестирование преобразования HashSet в TreeSet.
 */
public class Task1Tester {
    public static void main(String[] args) {
        HashSet<String> hashSet = new HashSet<>();
        hashSet.add("банан");
        hashSet.add("яблоко");
        hashSet.add("апельсин");
        hashSet.add("груша");
        hashSet.add("киви");

        // выводим исходный HashSet (порядок не гарантируется)
        System.out.println("хэшсет: " + hashSet);

        // преобразуем в TreeSet (элементы будут отсортированы по алфавиту)
        TreeSet<String> treeSet = HashSetToTreeSet.convert(hashSet);
        System.out.println("трисет: " + treeSet);
    }
}
