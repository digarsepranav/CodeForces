package Q1100;

import java.util.Scanner;

public class twoDTravelling {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            int n = sc.nextInt();
            int k = sc.nextInt();
            int a = sc.nextInt() - 1;
            int b = sc.nextInt() - 1;
            long[][] arr = new long[n][2];
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < 2; j++) {
                    arr[i][j] = sc.nextLong();
                }
            }

            if (k == 0) {
                long manhattan = Math.abs((arr[a][0] - arr[b][0])) + Math.abs((arr[a][1] - arr[b][1]));
                System.out.println(manhattan);
            } else {
                long minA = Long.MAX_VALUE;
                long minB = Long.MAX_VALUE;

                for (int j = 0; j < k; j++) {
                    minA = Math.min(minA, Math.abs(arr[a][0] - arr[j][0]) + Math.abs(arr[a][1] - arr[j][1]));
                    minB = Math.min(minB, Math.abs(arr[b][0] - arr[j][0]) + Math.abs(arr[b][1] - arr[j][1]));
                }
                long manhattan = Math.abs((arr[a][0] - arr[b][0])) + Math.abs((arr[a][1] - arr[b][1]));
                System.out.println(Math.min(manhattan, minA + minB));
            }
        }
    }
}
