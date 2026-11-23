package Q1000;
import java.util.*;

public class ValeriiAgainstEve {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            int n = sc.nextInt();
            int[] arr = new int[n];
            HashSet<Integer> set = new HashSet<>();

            boolean isFound = false;

            for (int i = 0; i < n; i++) {
                arr[i] = sc.nextInt();
                if (set.contains(arr[i])) {
                    isFound = true;
                    System.out.println("YES");
                    break;
                }
                else {
                    set.add(arr[i]);
                }
            }
            if (!isFound) {
                System.out.println("NO");
            }
        }
    }
}
