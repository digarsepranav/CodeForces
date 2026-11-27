package Q900;
import java.util.*;

public class Forked {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] dir =  {
                {-1, -1}, {-1, 1},
                {1, -1}, {1, 1}
        };;

        int t = sc.nextInt();
        while (t-- > 0) {
            HashSet<String> set = new HashSet<>();
            int gi = sc.nextInt();
            int gj = sc.nextInt();
            int ki = sc.nextInt();
            int kj = sc.nextInt();
            int qi = sc.nextInt();
            int qj = sc.nextInt();

            Set<String> king = new HashSet<>();
            Set<String> queen = new HashSet<>();

            for (int[] d : dir) {
                // Positions around king
                king.add((ki + d[0] * gi) + " " + (kj + d[1] * gj));
                king.add((ki + d[0] * gj) + " " + (kj + d[1] * gi));

                // Positions around queen
                queen.add((qi + d[0] * gi) + " " + (qj + d[1] * gj));
                queen.add((qi + d[0] * gj) + " " + (qj + d[1] * gi));
            }

            king.retainAll(queen);
            System.out.println(king.size());
        }
    }
}
