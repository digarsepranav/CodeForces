package Q1100;

import java.util.Scanner;

public class LiHua {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            int n = sc.nextInt();
            int k = sc.nextInt();
            int[][] arr = new int[n][n];
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {
                    arr[i][j] = sc.nextInt();
                }
            }
            int diff = 0;
            for (int i = 0; i < (int)Math.ceil((double)n / 2); i++) {
                for (int j = 0; j < n; j++) {
                    if (arr[i][j] != arr[n-i-1][n-j-1]) {
                        diff++;
                    }
                }
            }
            boolean isOdd = false;
            if (k % 2 != 0) {
                isOdd = true;
            }
            if (diff > k) {
                System.out.println("NO");
            }

            else {
                if (n % 2 != 0) {
                    System.out.println("YES");
                }
                else if (diff % 2 == k % 2) {
                    System.out.println("YES");
                }
                else {
                    System.out.println("NO");
                }
            }
        }
    }
}
