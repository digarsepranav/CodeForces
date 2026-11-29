package Q900;

import java.util.ArrayList;
import java.util.Scanner;

public class PermutationSwap {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        while (t-- > 0) {
            int n = sc.nextInt();
            int[] arr = new int[n];
            int[] gcd = new int[n];

            for (int i = 0; i < n; i++) {
                arr[i] = sc.nextInt();
                gcd[i] = Math.abs(i-arr[i]+1);
            }

            int g = 0;
            for (int x : gcd) {
                g = gcd(g, x);
            }
            System.out.println(g);
        }
    }
    private static int gcd(int a, int b) {
        while (b != 0) {
            int rem = a % b;
            a = b;
            b = rem;
        }
        return a;
    }
}
