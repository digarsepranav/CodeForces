package Q900;
import java.util.*;

public class Palindrome {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            int i = sc.nextInt();
            int k = sc.nextInt();
            String s = sc.next();
            int[] freq = new int[26];
            int oddCount = 0;

            for (int j = 0; j < s.length(); j++) {
                freq[s.charAt(j) - 'a']++;
            }
            for (int j = 0; j < 26; j++) {
                if (freq[j] > 0 && freq[j] % 2 != 0) {
                    oddCount++;
                }
            }
            if (oddCount <= k + 1) {
                System.out.println("YES");
            } else {
                System.out.println("NO");
            }
        }
    }
}
