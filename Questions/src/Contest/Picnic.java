package Contest;

import java.util.HashSet;
import java.util.Scanner;

public class Picnic {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            int n = sc.nextInt();
            int a = sc.nextInt();
            int b = sc.nextInt();
            HashSet<Integer> set1 = new HashSet<>();
            HashSet<Integer> set2 = new HashSet<>();
            for (int i = 0; i < 22; i++) {
                if (set1.contains((a*i) % n)) {
                    break;
                }
                set1.add((a*i) % n);
            }
            for (int i = 0; i < 22; i++) {
                if (set2.contains((b*i) % n)) {
                    break;
                }
                set2.add((b*i) % n);
            }
            long intersectionCount = set1.stream()
                    .filter(set2::contains)
                    .count();
            System.out.println(intersectionCount);
        }
    }
}
