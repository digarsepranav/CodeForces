package Q900;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class ArrayCloningTechnique {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            int n = sc.nextInt();
            long[] arr = new long[n];
            for (int i = 0; i < n; i++) {
                arr[i] = sc.nextLong();
            }
            Map<Long, Integer> freqMap = new HashMap<>();
            int maxFreq = 0;

            for (long num : arr) {
                int count = freqMap.getOrDefault(num, 0) + 1;
                freqMap.put(num, count);

                if (count > maxFreq) {
                    maxFreq = count;
                }
            }
            int reqSwaps = n - maxFreq;
            if (reqSwaps == 0) {
                System.out.println(0);
            }
            else {
                int total = reqSwaps;
                while (maxFreq < n) {
                    total++;
                    maxFreq *= 2;
                }
                System.out.println(total);
            }
        }
    }
}
