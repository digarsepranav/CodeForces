package Q900;

import java.util.Scanner;

public class Mainak {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            int n = sc.nextInt();
            int[] arr = new int[n];
            for (int i = 0; i < n; i++) {
                arr[i] = sc.nextInt();
            }
            int ans = 0;
            // c1 :
            for (int i = 1; i < n; i++) {
                ans = Math.max(ans, arr[i-1]- arr[i]);
            }
            // c2 :
            int findMax = 0;
            for (int i = 1; i < n; i++) {
                findMax = Math.max(findMax, arr[i]);
            }
            ans = Math.max(ans, findMax - arr[0]);

            // c3
            int findMin = Integer.MAX_VALUE;
            for (int i = 0; i < n-1; i++) {
                findMin = Math.min(findMin, arr[i]);
            }
            ans = Math.max(ans, arr[n-1]-findMin);
            System.out.println(ans);
        }
    }
}
