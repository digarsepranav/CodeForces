package Q900;
import java.util.*;

public class Maniak {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            int n = sc.nextInt();
            int[] arr = new int[n];
            for (int i = 0; i < n; i++) {
                arr[i] = sc.nextInt();
            }
            int ans = 0;
            // c1
            for (int i = 1; i < n; i++) {
                ans = Math.max(arr[i]-arr[0], ans);
            }
            // c2
            for (int i = 0; i < n-1; i++) {
                ans = Math.max(arr[n-1] - arr[i], ans);
            }
            // c3
            for (int i = 0; i < n-1; i++) {
                ans = Math.max(arr[i+1] - arr[i], ans);
            }
            System.out.println(ans);
        }
    }
}
