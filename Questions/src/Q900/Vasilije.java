package Q900;
import java.util.*;

public class Vasilije {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        while (t-- > 0) {
            long n = sc.nextLong();
            long k = sc.nextLong();
            long x = sc.nextLong();

            long minVal = k*(k+1) / 2;
            long maxVal = k*(2*n-k+1) / 2;

            if (x >= minVal && x <= maxVal) {
                System.out.println("YES");
            }
            else {
                System.out.println("NO");
            }
        }
    }
}
