package Q900;

import java.util.Scanner;

public class OddGrasshopper {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            long x = sc.nextLong();
            long d = sc.nextLong();
            long ans = x;
            if (x % 2 == 0) {
                if (d % 4 == 0) ans += 0;
                else if (d % 4 == 1) ans += -d;
                else if (d % 4 == 2) ans += 1;
                else ans += d+1;
            }
            else {
                if (d % 4 == 0) ans += 0;
                else if (d % 4 == 1) ans += d;
                else if (d % 4 == 2) ans -= 1;
                else ans -= d+1;
            }
            System.out.println(ans);
        }
    }
}
