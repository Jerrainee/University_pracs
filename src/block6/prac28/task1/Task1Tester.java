package block6.prac28.task1;

import java.util.HashSet;
import java.util.TreeSet;

public class Task1Tester {
    public static void main(String[] args) {
        HashSet<String> hashSet = new HashSet<>();
        hashSet.add("банан");
        hashSet.add("яблоко");
        hashSet.add("апельсин");
        hashSet.add("груша");
        hashSet.add("киви");

        System.out.println("хэшсет: " + hashSet);

        TreeSet<String> treeSet = HashSetToTreeSet.convert(hashSet);
        System.out.println("трисет: " + treeSet);
    }
}
