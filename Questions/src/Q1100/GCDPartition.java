package Q1100;

import java.util.Scanner;

public class GCDPartition {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        while (t-- > 0) {
            int n = sc.nextInt();
            long[] arr = new long[n];
            long max = 0;

            for (int i = 0; i < n; i++) {
                arr[i] = sc.nextLong();
                max += arr[i];
            }

            long[] prefix = new long[n];
            prefix[0] = arr[0];

            for (int i = 1; i < n; i++) {
                prefix[i] = arr[i] + prefix[i - 1];
            }

            long ans = 0;

            for (int i = n - 2; i >= 0; i--) {
                ans = Math.max(gcd(prefix[i], max - prefix[i]), ans);
            }

            System.out.println(ans);
        }
    }

    private static long gcd(long a, long b) {
        while (b != 0) {
            long temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }
}
