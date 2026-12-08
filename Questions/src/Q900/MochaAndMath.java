package Q900;

import java.util.Scanner;

public class MochaAndMath {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            int n = sc.nextInt();
            int[] arr = new int[n];
            for (int i = 0; i < n; i++) {
                arr[i] = sc.nextInt();
            }
            int and = arr[0];
            for (int i = 1; i < n; i++) {
                and &= arr[i];
            }
            System.out.println(and);
        }
    }
}
