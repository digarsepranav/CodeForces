package Q900;

import java.util.Scanner;

public class ThreeIndices {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        while (t-- > 0) {
            int n = sc.nextInt();
            int[] arr = new int[n];

            for (int i = 0; i < n; i++) {
                arr[i] = sc.nextInt();
            }
            int i = 0, j= 0, k = 0;
            boolean isValid = false;

            for (int m = 1; m < arr.length - 1; m++) {
                if (arr[m] > arr[m-1] && arr[m] > arr[m+1]) {
                    i = m;
                    j = m+1;
                    k = m+2;
                    isValid = true;
                    break;
                }
            }
            if (isValid) {
                System.out.println("YES");
                System.out.println(i + " " + j + " "+ k);
            }
            else {
                System.out.println("NO");
            }
        }
    }
}
