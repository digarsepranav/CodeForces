package Q900;
import java.util.*;

public class XorToMake0 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        while (t-- > 0) {
            int n = sc.nextInt();
            int[] arr = new int[n];
            for (int i = 0; i < n; i++) {
                arr[i] = sc.nextInt();
            }
            int a = n-1;
            if ((n % 2) == 0) {
                System.out.println(2);
                System.out.print(1 + " " + n);
                System.out.println();
                System.out.print(1 + " " + n);
            }else {
                System.out.println(4);
                System.out.print(1 + " " + a);
                System.out.println();
                System.out.print(1 + " " + a);
                System.out.println();
                System.out.print(a + " " + n);
                System.out.println();
                System.out.print(a + " " + n);
            }
            System.out.println();
        }
    }
}
