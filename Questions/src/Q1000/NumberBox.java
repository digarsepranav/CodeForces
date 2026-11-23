package Q1000;
import java.util.*;
public class NumberBox {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            int m = sc.nextInt();
            int n = sc.nextInt();
            int[][] arr = new int[m][n];
            int count = 0;
            int total = 0;
            int smallest = Integer.MAX_VALUE;
            for (int i = 0; i < m; i++) {
                for (int j = 0; j < n; j++) {
                    arr[i][j] = sc.nextInt();
                    total += Math.abs(arr[i][j]);
                    smallest = Math.min(smallest, Math.abs(arr[i][j]));
                    if (arr[i][j] < 0) {
                        count++;
                    }
                }
            }
            if (count % 2 == 0) {
                System.out.println(total);
            }
            else {
                total -= 2*smallest;
                System.out.println(total);
            }
        }
    }
}
