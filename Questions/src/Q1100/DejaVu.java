package Q1100;

import java.util.Scanner;

public class DejaVu {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            int n = sc.nextInt();
            int q = sc.nextInt();
            int[] a = new int[n];
            int[] x = new int[q];

            for (int i = 0; i < n; i++) {
                a[i] = sc.nextInt();
            }
            for (int i = 0; i < q; i++) {
                x[i] = sc.nextInt();
            }
            int currq = 31;
            for (int i = 0; i < q; i++) {
                if (currq <= x[i]) {
                    continue;
                }
                currq = x[i];
                for (int j = 0; j < n; j++) {
                    int cQuer = (int) Math.pow(2, currq);
                    if (a[j] % cQuer == 0) {
                        a[j] = a[j] + (int) Math.pow(2, currq-1);
                    }
                }
            }
            for (int i = 0; i < n; i++) {
                System.out.print(a[i] + " ");
            }
            System.out.println();
        }
    }
}
