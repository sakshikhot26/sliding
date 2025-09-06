import java.io.*;
import java.util.*;

class SlidingWindowMaximumSimple {
    public static List<Integer> maxSlidingWindow(int[] arr, int k) {
        List<Integer> res = new ArrayList<>();
        int n = arr.length;

        for (int i = 0; i <= n - k; i++) {
            int max = arr[i];
            for (int j = 1; j < k; j++) {
                if (arr[i + j] > max) {
                    max = arr[i + j];
                }
            }
            res.add(max);
        }

        return res;
    }

    public static void main(String[] args) {
        int[] arr = {1, 3, -1, -3, 5, 3, 6, 7};
        int k = 3;
        System.out.println(maxSlidingWindow(arr, k));
    }
}
