package Q1100;

import java.util.Scanner;

public class YarikAndArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        while (t-- > 0) {
            int n = sc.nextInt();
            int[] arr = new int[n];
            for (int i = 0; i < n; i++) {
                arr[i] = sc.nextInt();
            }
            int[] dp = new int[n];
            int ans = arr[0];
            dp[0] = arr[0];
            int parity = Math.abs(arr[0]) % 2;

            for (int i = 1; i < n; i++) {
                int currParity = Math.abs(arr[i] % 2);
                if (parity != currParity) {
                    dp[i] = Math.max(arr[i], dp[i-1] + arr[i]);
                }
                else {
                    dp[i] = arr[i];
                }
                parity = currParity;
                ans = Math.max(ans, dp[i]);
            }
            System.out.println(ans);
        }
    }
}
