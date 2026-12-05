package Q900;
import java.util.*;

public class DeletiveEditing {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            String s1 = sc.next();
            String s2 = sc.next();


            int l = s1.length()-1;
            int k = s2.length()-1;

            boolean canDo = true;
            HashMap<Character, Integer> mp = new HashMap<>();
            for (int j = 0; j < s2.length(); j++) {
                mp.put(s2.charAt(j), mp.getOrDefault(s2.charAt(j), 0) +1);
            }

            while (k >= 0 && l >= 0) {
                if (s1.charAt(l) != s2.charAt(k) && mp.containsKey(s1.charAt(l))) {
                    canDo = false;
                    break;
                }
                else if (s1.charAt(l) == s2.charAt(k)) {
                    mp.put(s2.charAt(k), mp.getOrDefault(s2.charAt(k), 0) - 1);
                    if (mp.get(s2.charAt(k)) == 0) {
                        mp.remove(s2.charAt(k));
                    }
                    k--;
                    l--;
                }
                else {
                    l--;
                }
            }
            if (!canDo || k >= 0) {
                System.out.println("NO");
            }
            else {
                System.out.println("YES");
            }
        }
    }
}
