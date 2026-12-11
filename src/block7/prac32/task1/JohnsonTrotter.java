package block7.prac32.task1;

import java.util.ArrayList;
import java.util.List;

public class JohnsonTrotter {

    private static final int LEFT = -1;
    private static final int RIGHT = 1;

    public static List<int[]> generate(int n) {
        List<int[]> result = new ArrayList<>();
        if (n <= 0) {
            return result;
        }

        int[] perm = new int[n];
        int[] dir = new int[n];

        for (int i = 0; i < n; i++) {
            perm[i] = i + 1;
            dir[i] = LEFT;
        }

        result.add(perm.clone());

        while (true) {
            // наибольший подвижный элемент
            int mobileVal = -1;
            int mobileIdx = -1;

            for (int i = 0; i < n; i++) {
                int nextIdx = i + dir[i];
                if (nextIdx >= 0 && nextIdx < n && perm[i] > perm[nextIdx]) {
                    if (perm[i] > mobileVal) {
                        mobileVal = perm[i];
                        mobileIdx = i;
                    }
                }
            }

            if (mobileIdx == -1) {
                break;
            }

            int swapIdx = mobileIdx + dir[mobileIdx];
            swap(perm, mobileIdx, swapIdx);
            swap(dir, mobileIdx, swapIdx);

            // разворот стрелок > mobileVal
            for (int i = 0; i < n; i++) {
                if (perm[i] > mobileVal) {
                    dir[i] = -dir[i];
                }
            }

            result.add(perm.clone());
        }

        return result;
    }

    private static void swap(int[] arr, int i, int j) {
        int tmp = arr[i];
        arr[i] = arr[j];
        arr[j] = tmp;
    }
}
