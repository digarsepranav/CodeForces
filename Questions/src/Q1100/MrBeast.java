package Q1100;

import java.util.ArrayList;
import java.util.Scanner;

public class MrBeast {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        while(t-- > 0) {
            int n = sc.nextInt();
            int[] arr = new int[n];
            long[] ps = new long[n];
            for (int i = 0; i < n; i++) {
                arr[i] = sc.nextInt();
            }
            ps[0] = arr[0];
            for (int i = 1; i < n; i++) {
                ps[i] = ps[i-1] + arr[i];
            }
            long ans = 0;
            for (int k = 1; k < n; k++) {
                if (n % k != 0) continue;

                long max = Long.MIN_VALUE;
                long min = Long.MAX_VALUE;

                for (int j = k-1; j < n; j+=k) {
                    long sum = ps[j] - (j >= k ? ps[j-k] : 0);
                    max = Math.max(sum, max);
                    min = Math.min(sum, min);
                }
                ans = Math.max(ans, max-min);
            }
            System.out.println(ans);
        }
    }
}
