package Q900;

import java.util.Scanner;

public class JellyFish {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        while (t-- > 0) {
            long a = sc.nextLong();
            long b = sc.nextLong();
            long n = sc.nextLong();
            long[] arr = new long[Math.toIntExact(n)];
            for (int i = 0; i < n; i++) {
                arr[i] = sc.nextLong();
            }

            long ans = 0;
            for (int i = 0; i < n; i++) {
                ans += Math.min(arr[i], a-1);
            }
            ans += b;
            System.out.println(ans);
        }
    }
}
