package Q1100;

import java.util.Scanner;

public class Jojo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        while (t-- > 0) {
            String s = sc.next();
            int consecutive = 0;

            int suffix = 0;
            int prefix = 0;

            int i = 0;
            int j = s.length()-1;
            if (s.charAt(0) == '1' && s.charAt(s.length()-1) == '1') {
                while (i < j && s.charAt(i) == '1') {
                    i++;
                    prefix++;
                }
                while (j > i && s.charAt(j) == '1') {
                    j--;
                    suffix++;
                }
                consecutive = prefix+suffix;
            }
            int len = 0;
            for (int k = 0; k < s.length(); k++) {
                if (s.charAt(k) == '1') {
                    len++;
                }
                else {
                    len = 0;
                }
                consecutive = Math.max(consecutive, len);
            }
            if (consecutive == s.length()) {
                System.out.println(s.length() * s.length());
                continue;
            }
            int best = 0;
            int mul = 1;
            while (consecutive > 0) {
                int curr = consecutive * mul;
                mul++;
                consecutive--;
                best = Math.max(curr, best);
            }

            System.out.println(best);
        }
    }
}
