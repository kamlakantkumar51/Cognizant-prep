import java.util.*;
public class ArcticTemperatureTracker {
    static int longestDrop(int[] A, int n) {
        if (n == 0) {
            return 0;
        }
        int max = 1;
        int curr = 1;
        for (int i = 1; i < n; i++) {
            if (A[i] < A[i - 1]) {
                curr++;
            } else {
                curr = 1;
            }
            if (curr > max) {
                max = curr;
            }
        }
        if (max < 3) {
            return 0;
        }
        return max;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] A = new int[n];
        for (int i = 0; i < n; i++) {
            A[i] = sc.nextInt();
        }
        System.out.println(longestDrop(A, n));
    }
}