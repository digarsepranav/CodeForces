package Q1100;

import java.util.Scanner;

public class Lunatic {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        while (t-- > 0) {
            int n = sc.nextInt();
            int[] arr = new int[n];
            for (int i = 0; i< n; i++) {
                arr[i] = sc.nextInt();
            }
            long ans = 0;
            for (int i = 0; i < n/2; i++) {
                long diff = Math.abs(arr[i] - arr[n-i-1]);
                ans = gcd(ans, diff);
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
