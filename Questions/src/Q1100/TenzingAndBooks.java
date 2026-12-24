package Q1100;

import java.util.Scanner;

public class TenzingAndBooks {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        while (t-- > 0) {
            int n = sc.nextInt();
            int x = sc.nextInt();

            int ans = 0;

            for (int i = 0; i < 3; i++) {
                boolean valid = true;

                for (int j = 0; j < n; j++) {
                    int val = sc.nextInt();

                    if ((val | x) == x && valid) {
                        ans |= val;
                    }
                    else {
                        valid = false;
                    }
                }
            }
            System.out.println((ans == x) ? "Yes" : "No");
        }
    }
}
