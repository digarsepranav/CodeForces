package Q1100;

import java.util.Scanner;

public class Quests {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();
        while (t-- > 0) {
            int n = sc.nextInt();
            int k = sc.nextInt();
            int[] a = new int[n];
            int[] b = new int[n];

            for (int i = 0; i < n; i++) {
                a[i] = sc.nextInt();
            }
            for (int i = 0; i < n; i++) {
                b[i] = sc.nextInt();
            }
            long ans = 0;
            int sum = 0;
            int maxi = 0;
            for (int i = 0; i < Math.min(n, k); i++) {
                sum += a[i];
                maxi = Math.max(maxi, b[i]);
                long current = sum + (long) (k - i - 1) * maxi;
                ans = Math.max(current, ans);
            }
            System.out.println(ans);
        }
    }
}
