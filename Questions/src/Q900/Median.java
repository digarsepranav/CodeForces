package Q900;

import java.util.Scanner;

public class Median {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            int n = sc.nextInt();
            int k = sc.nextInt();

            long[] arr = new long[n*k];
            for (int i = 0; i < n*k; i++) {
                arr[i] = sc.nextLong();
            }
            int idx = n*k;
            long ans = 0;
            while (k-- > 0) {
                ans += arr[idx - (n/2 + 1)];
                idx -= (n/2 + 1);
            }
            System.out.println(ans);
        }
    }
}
