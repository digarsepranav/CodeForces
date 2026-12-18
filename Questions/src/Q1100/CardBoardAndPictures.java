package Q1100;

import java.util.Scanner;

public class CardBoardAndPictures {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        while (t-- > 0) {
            long n = sc.nextLong();
            long c = sc.nextLong();
            long[] arr = new long[(int)n];
            for (int i = 0; i < n; i++) {
                arr[i] = sc.nextLong();
            }
            long l = 1;
            long h = (long) 1e+9;

            long ans = 0;

            while (l <= h) {
                long mid = l + (h-l)/2;
                if (isValid(mid, arr, c)) {
                    ans = mid;
                    l = mid + 1;
                }
                else {
                    h = mid - 1;
                }
            }
            System.out.println(ans);
        }
    }
    private static boolean isValid(long mid, long[]arr, long c) {
        long w = 0;
        for (int i = 0; i < arr.length; i++) {
            w += (arr[i] + (2 * mid)) * (arr[i] + (2 * mid));
            if (w > c) {
                return false;
            }
        }
        return w <= c;
    }
}
























