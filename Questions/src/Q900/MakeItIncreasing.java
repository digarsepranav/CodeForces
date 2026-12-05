package Q900;
import java.util.*;

public class MakeItIncreasing {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            int n = sc.nextInt();
            long[] arr = new long[n];
            for (int i = 0; i < n; i++) {
                arr[i] = sc.nextLong();
            }
            boolean is = false;
            int operations = 0;
            for (int j = n-1; j > 0; j--) {
                while (arr[j-1] >= arr[j]) {
                    arr[j-1] = arr[j-1] / 2;
                    operations++;
                    if (arr[j-1] == 0 && arr[j] == 0) {
                        is = true;
                        break;
                    }
                }
            }
            if (is) {
                System.out.println(-1);
            }
            else {
                System.out.println(operations);
            }
        }
    }
}
