package Q900;

import java.util.Scanner;

public class MakeDivBy2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            long n = sc.nextLong();
            String str = Long.toString(n);

            int[] arr = new int[str.length()];
            for (int i = 0; i < arr.length; i++) {
                arr[i] = str.charAt(i) - '0';
            }
            int j = arr.length - 1;
            boolean found = false;
            int min = Integer.MAX_VALUE;

            while (j >= 0) {
                if(arr[j] == 5) {
                    int i = j-1;
                    while (i >= 0 && (arr[i] != 2 && arr[i] != 7)) {
                        i--;
                    }
                    if (i >= 0) {
                        min = Math.min(min, arr.length-i-2);
                    }
                }
                else if (arr[j] == 0) {
                    int i = j-1;
                    while (i >= 0 && (arr[i] != 0 && arr[i] != 5)) {
                        i--;
                    }
                    if (i >= 0) {
                        min= Math.min(min, arr.length-i-2);
                    }
                }
                j--;
            }
            if (min == Integer.MAX_VALUE) {
                System.out.println(-1);
            }
            else {
                System.out.println(min);
            }
        }
    }
}
