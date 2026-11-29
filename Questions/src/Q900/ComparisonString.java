package Q900;

import java.util.Scanner;

public class ComparisonString {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        while (t-- > 0) {
            int n = sc.nextInt();
            String s = sc.next();

            int i = 1;
            int longest = 0;

            while (i < n) {
                int curr = 0;
                while (i < n && s.charAt(i-1) == s.charAt(i)) {
                    curr++;
                    i++;
                }
                i++;
                longest = Math.max(longest, curr);
            }
            System.out.println(longest+2);
        }
    }
}
