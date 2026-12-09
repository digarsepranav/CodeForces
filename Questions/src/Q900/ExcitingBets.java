package Q900;

import java.util.Scanner;

public class ExcitingBets {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        while (t-- > 0) {
            long a = sc.nextLong();
            long b = sc.nextLong();

            if (a == b) {
                System.out.println(0 + " " + 0);
            }
            else {
                if (a < b) {
                    long temp = a;
                    a = b;
                    b = temp;
                }
                long d = Math.abs(a - b);
                long prev = b % d;
                long next = d - b%d;

                long best = Math.min(prev, next);
                System.out.println(d + " " + best);
            }
        }
    }
}
