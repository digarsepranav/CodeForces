package Q900;

import java.util.Scanner;

public class MakeAP {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            long a = sc.nextInt();
            long b = sc.nextInt();
            long c = sc.nextInt();

            // c1 :
            long xa = 2*b - c;
            long xb = a + c;
            long xc = 2*b - a;
            if (xa > 0 && (xa%a) == 0) {
                System.out.println("YES");
            }
            else if (xb % 2 == 0 && (xb/2)%b == 0) {
                System.out.println("YES");
            }
            else if (xc > 0 && (xc % c) == 0) {
                System.out.println("YES");
            }
            else {
                System.out.println("NO");
            }
        }
    }
}
