package block7.prac32.task2;

public class LexicographicPermutations {

    public static boolean nextSet(int[] a) {
        int n = a.length;
        int j = n - 2;

        // >= исключает дубликаты
        while (j != -1 && a[j] >= a[j + 1]) {
            j--;
        }
        if (j == -1) {
            return false;
        }

        int k = n - 1;
        while (a[j] >= a[k]) {
            k--;
        }

        swap(a, j, k);

        // разворот убывающего хвоста
        int l = j + 1;
        int r = n - 1;
        while (l < r) {
            swap(a, l++, r--);
        }

        return true;
    }

    private static void swap(int[] a, int i, int j) {
        int s = a[i];
        a[i] = a[j];
        a[j] = s;
    }
}
