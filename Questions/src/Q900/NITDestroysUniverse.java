package Q900;
import java.util.*;

public class NITDestroysUniverse {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            int n = sc.nextInt();
            int[] arr = new int[n];

            for (int i = 0; i < n; i++) {
                arr[i] = sc.nextInt();
            }

            int count = 0;
            boolean isAll0 = false;
            // remove all preceding 0s
            int i = 0;
            while (i < n && arr[i] == 0) {
                i++;
            }
            if (i == n) {
                isAll0 = true;
            }
            while (i < n) {
                while (i < n && arr[i] != 0) {
                    i++;
                }
                count++;
                while (i < n && arr[i] == 0) {
                    i++;
                }
            }
            if (isAll0) {
                System.out.println(0);
            }
            else if (count == 0 || count == 1) {
                System.out.println(1);
            }
            else {
                System.out.println(2);
            }
        }
    }
}
