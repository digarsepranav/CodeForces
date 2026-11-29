package Q900;

import java.util.Scanner;

public class OddQueries {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        while (t-- > 0) {
            int n = sc.nextInt();
            int q = sc.nextInt();
            long[] arr = new long[n];
            long[] prefix = new long[n];
            for (int i = 0; i < n; i++) {
                arr[i] = sc.nextLong();
            }
            prefix[0] = arr[0];
            for (int i = 1; i < prefix.length; i++) {
                prefix[i] = prefix[i-1] + arr[i];
            }
            while(q--> 0) {
                int l = sc.nextInt()-1;
                int r = sc.nextInt()-1;
                long v = sc.nextLong();

                long sum = prefix[prefix.length-1];
                long left = prefix[r];
                long right = (l == 0) ? 0 : prefix[l-1];
                long newSum = (sum - (left - right)) + v * (r-l+1);
                if (newSum % 2 != 0) {
                    System.out.println("YES");
                }
                else {
                    System.out.println("NO");
                }
            }
        }
    }
}
