package Q900;

import java.util.Scanner;

public class Luntik {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            int n = sc.nextInt();
            long[] arr = new long[n];
            long num0 = 0;
            long num1 = 0;
            for (int i = 0; i < n; i++) {
                arr[i] = sc.nextLong();
                if (arr[i] == 0) num0++;
                if (arr[i] == 1) num1++;
            }
            System.out.println((long)Math.pow(2, num0) * num1);
        }
    }
}
