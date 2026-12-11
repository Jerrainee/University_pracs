package block7.prac32.task2;

import java.util.Arrays;

public class Task2Tester {
    public static void main(String[] args) {
        int[] unique = {1, 2, 3};
        int count1 = 0;
        System.out.println("без повторов:");
        do {
            count1++;
            System.out.println(count1 + ": " + Arrays.toString(unique));
        } while (LexicographicPermutations.nextSet(unique));

        int[] repeated = {1, 1, 3, 4};
        int count2 = 0;
        System.out.println("с повторами:");
        do {
            count2++;
            System.out.println(count2 + ": " + Arrays.toString(repeated));
        } while (LexicographicPermutations.nextSet(repeated));
    }
}
