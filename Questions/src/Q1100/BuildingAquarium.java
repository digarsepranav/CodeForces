package Q1100;

import java.util.Scanner;

public class BuildingAquarium {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            int n = sc.nextInt();
            int x = sc.nextInt();
            int[] arr = new int[n];
            int max = 0;
            for (int i = 0; i < n; i++) {
                arr[i] = sc.nextInt();
                max = Math.max(arr[i], max);
            }

            int l = 0;
            int h = x+max;
            int ans = 0;

            while (l <= h) {
                int mid = l + (h - l) / 2;
                if (canDo(arr, mid, x)) {
                    ans = mid;
                    l = mid + 1;
                }
                else {
                    h = mid - 1;
                }
            }
            System.out.println(ans);
        }
    }

    private static boolean canDo(int[] arr, int mid, int x) {
        int currWater = 0;

        for (int i = 0; i < arr.length; i++) {
            if (currWater > x) return false;
            if (arr[i] <= mid) {
                currWater += mid - arr[i];
            }
        }
        return currWater <= x;
    }
}
