package Q1100;

import java.util.HashSet;
import java.util.Scanner;

public class EraseFirstLast {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        while (t-- > 0) {
            int n = sc.nextInt();
            String s = sc.next();
            long ans = 0;
            HashSet<Character> set = new HashSet<>();

            for (int i = 0; i < s.length(); i++) {
                set.add(s.charAt(i));
                ans += set.size();
            }
            System.out.println(ans);
        }
    }
}
