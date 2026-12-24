package Q1100;

import java.util.Scanner;

public class SortSubarray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        while(t-- > 0) {
            int n = sc.nextInt();
            int[] a = new int[n];
            int[] b = new int[n];

            for (int i =0;i < n; i++) {
                a[i] = sc.nextInt();
            }
            for (int i = 0; i < n; i++) {
                b[i] = sc.nextInt();
            }
            int ai = 0;
            while (ai < n && a[ai] == b[ai]) {
                ai++;
            }
            if (ai >= n) {
                System.out.println(1 + " " + (n));
            }
            else {
                int bi = n-1;

                while (bi >= 0 && a[bi] == b[bi]) {
                    bi--;
                }

                while (ai-1 >= 0 && b[ai-1] <= b[ai]) {
                    ai--;
                }
                while (bi < n-1 && b[bi] <= b[bi+1]) {
                    bi++;
                }
                System.out.println((ai+1) + " " + (bi+1));
            }
        }
    }
}
