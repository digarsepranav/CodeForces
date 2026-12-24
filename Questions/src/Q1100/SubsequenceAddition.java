package Q1100;

import java.util.Arrays;
import java.util.Scanner;

public class SubsequenceAddition {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-- > 0) {
            int n = sc.nextInt();
            int[] arr = new int[n];
            for (int i = 0; i < n; i++) {
                arr[i] = sc.nextInt();
            }
            Arrays.sort(arr);
            if (arr[0] != 1) {
                System.out.println("NO");
            } else {
                long sum = 1;
                boolean is = true;
                for (int i = 1; i < arr.length; i++) {
                    if (sum < arr[i]) {
                        is = false;
                        break;
                    }
                    sum += arr[i];
                }
                if (is) {
                    System.out.println("YES");
                } else {
                    System.out.println("NO");
                }
            }
        }
    }
}
