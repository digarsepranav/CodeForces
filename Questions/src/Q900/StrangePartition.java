package Q900;

import java.util.Scanner;

public class StrangePartition {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        while (t-- > 0) {
            int n = sc.nextInt();
            long x = sc.nextLong();

            int[] arr = new int[n];
            long sum = 0;
            long max = 0;
            for (int i = 0; i < n; i++) {
                arr[i] = sc.nextInt();
                sum += arr[i];

                max += (long) Math.ceil((double) arr[i] /x);
            }
            long min = (long) Math.ceil((double) sum /x);
            System.out.println(min + " " + max);
        }
    }
}
