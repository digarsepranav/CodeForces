package Q1000;
import java.util.*;

public class Torches {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        while (t-- > 0) {
            long x = sc.nextLong();
            long y = sc.nextLong();
            long k = sc.nextLong();

            long need = k * y + k - 1;
            long t1 = (need + (x - 2)) / (x - 1);
            long t2 = k;

            System.out.println(t1 + t2);
        }
    }
}
