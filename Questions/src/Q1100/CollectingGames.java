package Q1100;

import java.util.Arrays;
import java.util.Scanner;

public class CollectingGames {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();
        while (t-- > 0) {
            int n = sc.nextInt();
            long[][] a = new long[n][2];
            for (int i = 0; i < n; i++) {
                a[i][0] = sc.nextLong();
                a[i][1] = i;
            }
            Arrays.sort(a, (x, y) -> Integer.compare((int) x[0], (int) y[0]));

            long[] prefix = new long[n];
            prefix[0] = a[0][0];
            for (int i = 1; i < n; i++) {
                prefix[i] = prefix[i-1] + a[i][0];
            }

            long[] ans = new long[n];
            ans[n-1] = n-1;
            for (int i = n-2; i >= 0; i--) {
                if (prefix[i] >= a[i+1][0]) {
                    ans[i] = ans[i+1];
                }
                else {
                    ans[i] = i;
                }
            }
            long[] res = new long[n];
            for (int i = 0; i < n; i++) {
                res[(int)a[i][1]] = ans[i];
            }
            for (long i : res) {
                System.out.print(i + " ");
            }
            System.out.println();
        }
    }
}
