package Contest.fifteenDec;

import java.util.Scanner;

public class Q1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        while (t-- > 0) {
            int n = sc.nextInt();
            long x = sc.nextLong();

            long sum = 0;
            long max = 0;
            long extra = x;

            for (int i = 0; i < n; i++) {
                long a = sc.nextLong();

                max = Math.max(max, a);
                sum += max;

                extra += Math.max(0, x - max);

                long ans = sum + Math.max(extra, Math.max(x, max));

                System.out.print(ans + " ");
            }

            System.out.println();
        }
    }
}