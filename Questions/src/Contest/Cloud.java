package Contest;

import java.util.Scanner;

public class Cloud {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            int n = sc.nextInt();
            String s = sc.next();


            boolean hasAlt = false;
                for (int i = 1; i < n; i++) {
                    if (s.charAt(i-1) == s.charAt(i)) {
                        hasAlt = true;
                        break;
                    }
            }
            if (hasAlt && n%2 == 0) {
                System.out.println("YES");
            }
            else {
                System.out.println("NO");
            }
        }
    }
}
