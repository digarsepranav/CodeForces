package Q1000;
import java.util.*;

public class DifferentDivisors {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        while (t-- > 0) {
            int d = sc.nextInt();
            int p = 0;
            for (int i = d+1; i < 100000; i++) {
                if (isPrime(i)) {
                    p = i;
                    break;
                }
            }
            int q = 0;
            for (int j = d+p; j < 100000; j++) {
                if (isPrime(j)) {
                    q = j;
                    break;
                }
            }
            System.out.println((int) Math.min(Math.pow(p, 3), p*q));
        }
    }

    private static boolean isPrime(int j) {
        if (j <= 1) {
            return false;
        }
        for (int i = 2; i*i <= j; i++) {
            if (j % i == 0) {
                return false;
            }
        }
        return true;
    }
}
