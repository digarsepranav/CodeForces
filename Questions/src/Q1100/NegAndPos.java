package Q1100;

import java.util.Scanner;

public class NegAndPos {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            int n = sc.nextInt();
            int[] arr = new int[n];
            long ans = 0;
            int numOfNeg = 0;
            int min = Integer.MAX_VALUE;
            for (int i = 0; i < n; i++) {
                arr[i] = sc.nextInt();
                ans += Math.abs(arr[i]);
                if (arr[i] < 0) {
                    numOfNeg++;
                }
                min = Math.min(Math.abs(arr[i]), min);
            }
            if (numOfNeg % 2 != 0) {
                ans -= min;
                ans -= min;
                System.out.println(ans);
            }
            else {
                System.out.println(ans);
            }
        }
    }
}
