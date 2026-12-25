package Q1100;

import java.util.Arrays;
import java.util.Scanner;

public class Teleporters {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            long n = sc.nextLong();
            long c = sc.nextLong();
            int[] arr = new int[(int)n];
            for (int i = 0; i < n; i++) {
                arr[i] = sc.nextInt();
                arr[i] = arr[i] + (i+1);
            }
            Arrays.sort(arr);
            long ans = 0;
            for (int i = 0; i < n; i++) {
                if (arr[i] > c) {
                    break;
                }
                c -= arr[i];
                ans++;
            }
            System.out.println(ans);
        }
    }
}
