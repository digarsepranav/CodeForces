package Contest;

import java.util.Arrays;
import java.util.Scanner;

public class GrapeFruit {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        while (t-- > 0) {
            int n = sc.nextInt();
            int k = sc.nextInt();
            int p = sc.nextInt();
            int[] arr = new int[n];
            for (int i = 0; i < n; i++) {
                arr[i] = sc.nextInt();
            }
            Arrays.sort(arr);

            long ans = 0;

            int idx = 0;
            while (idx < n) {
                int i = idx;
                long curr = 0;
                while (i < n && i < k+idx) {
                    curr += arr[i++];
                }
                if (i == k+idx) {
                    ans += Math.max(curr, p);
                }
                else {
                    ans += curr;
                }
                idx = i;
            }
            System.out.println(ans);
        }
    }
}
