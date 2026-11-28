package Q900;

import java.util.Arrays;
import java.util.Scanner;

public class BalancedRound {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        while (t-- > 0) {
            long n = sc.nextLong();
            long k = sc.nextLong();
            long[] arr = new long[Math.toIntExact(n)];

            for (int i = 0; i < n; i++) {
                arr[i] = sc.nextLong();
            }
            Arrays.sort(arr);
            int longest = 0;
            int i = 0;
            while (i < n) {
                int curr = 0;
                while (i < n-1 && Math.abs(arr[i] - arr[i+1]) <= k) {
                    i++;
                    curr++;
                }
                i++;
                longest = Math.max(longest, curr);
            }
            System.out.println(n - longest - 1);
        }
    }
}
