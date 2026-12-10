package Q900;

import java.util.Scanner;

public class AliceAndBob {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            String s = sc.next();
            int n0 = 0;
            int n1 = 0;
            for (int i = 0; i < s.length(); i++) {
                char ch = s.charAt(i);

                if (ch == '0') {
                    n0++;
                }
                else  {
                    n1++;
                }
            }
            if (n0 == 0 || n1 == 0) {
                System.out.println("NET");
            }
            else {
                int bothMin = Math.min(n0, n1);
                if (bothMin % 2 != 0) {
                    System.out.println("DA");
                }
                else {
                    System.out.println("NET");
                }
            }
        }
    }
}
