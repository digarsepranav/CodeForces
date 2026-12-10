package Q900;

import java.util.Scanner;

public class Multiply2Divide6 {
    public static void main(String[] args) {
        // *2 /2*3

        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        while (t-- >  0) {
            long n = sc.nextLong();
            int count_2 = 0;
            int count_3 = 0;

            while (n > 0 && n % 3 == 0)  {
                count_3++;
                n /= 3;
            }
            while(n > 0 && n%2 == 0) {
                count_2++;
                n/=2;
            }
            if(n > 1 || count_2 > count_3) {
                System.out.println(-1);
            }
            else {
                System.out.println(count_3 + (count_3 - count_2));
            }
        }
    }
}
