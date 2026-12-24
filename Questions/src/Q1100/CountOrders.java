package Q1100;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;

public class CountOrders {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;

        int t = Integer.parseInt(br.readLine());

        while (t-- > 0) {
            int n = Integer.parseInt(br.readLine());

            int[] a = new int[n];
            int[] b = new int[n];

            st = new StringTokenizer(br.readLine());
            for (int i = 0; i < n; i++) {
                a[i] = Integer.parseInt(st.nextToken());
            }

            st = new StringTokenizer(br.readLine());
            for (int i = 0; i < n; i++) {
                b[i] = Integer.parseInt(st.nextToken());
            }

            Arrays.sort(a);
            Arrays.sort(b);

            reverse(a);
            reverse(b);
            int count = 0;
            long ans = 1;
            int i = 0;

            for (int j = 0; j < n; j++) {
                while (i < n && a[i] > b[j]) {
                    count++;
                    i++;
                }
                if (count <= 0) {
                    ans = 0;
                    break;
                }
                ans = (ans * (count - j)) % 1000000007;
            }
            System.out.println(ans);
        }
    }
    static void reverse(int[] arr) {
        int l = 0, r = arr.length - 1;

        while (l < r) {
            int temp = arr[l];
            arr[l] = arr[r];
            arr[r] = temp;
            l++;
            r--;
        }
    }
}


