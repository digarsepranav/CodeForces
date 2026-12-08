package Q900;

import java.util.Scanner;

public class ABBalance {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            String str = sc.next();
            char newChar = str.charAt(0);
            if (str.charAt(0) != str.charAt(str.length()-1)) {
                str = str.substring(0, str.length() - 1) + newChar;
            }
            System.out.println(str);
        }
    }
}
