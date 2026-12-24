package Q1100;

import java.util.Arrays;
import java.util.Scanner;

public class MaximumSum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        while (t-- > 0) {
            int n = sc.nextInt();
            int k = sc.nextInt();

            int[] arr = new int[n];
            for (int i = 0; i < n; i++) {
                arr[i] = sc.nextInt();
            }
            Arrays.sort(arr);
            long[] ps = new long[n];
            ps[0] = arr[0];

            for (int i = 1; i < n; i++) {
                ps[i] = ps[i-1] + arr[i];
            }
            long ans = 0;
            for (int i = 0; i <= k; i++) {
                // take 2 from first:
                long two = 0;
                if (i > 0) {
                    two = ps[2*i-1];
                }
                long one = 0;
                if (k-i > 0) {
                    one = ps[n-1] - ps[n-(k-i)-1];
                }
                ans = Math.max(ans, ps[n-1] - (one + two));
            }
            System.out.println(ans);
        }
    }
}
