
import java.util.*;

public class flowersbloom {

    // Find maximum blooming day
    static int max(int[] bloomDay) {
        int maximum = bloomDay[0];

        for (int i = 0; i < bloomDay.length; i++) {
            maximum = Math.max(maximum, bloomDay[i]);
        }

        return maximum;
    }

    // Check whether m bouquets can be made in given day
    static boolean canMake(int[] bloomDay, int m, int k, int day) {
        int flowers = 0;
        int bouquets = 0;

        for (int i = 0; i < bloomDay.length; i++) {

            if (bloomDay[i] <= day) {
                flowers++;

                if (flowers == k) {
                    bouquets++;
                    flowers = 0;
                }
            } 
            else {
                flowers = 0;
            }
        }

        return bouquets >= m;
    }

    // Binary Search on Answer
    static int minDays(int[] bloomDay, int m, int k) {

        if ((long) m * k > bloomDay.length) {
            return -1;
        }

        int low = 1;
        int high = max(bloomDay);
        int ans = -1;

        while (low <= high) {

            int mid = low + (high - low) / 2;

            if (canMake(bloomDay, m, k, mid)) {
                ans = mid;
                high = mid - 1;
            } 
            else {
                low = mid + 1;
            }
        }

        return ans;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        int[] bloomDay = new int[n];

        for (int i = 0; i < n; i++) {
            bloomDay[i] = sc.nextInt();
        }

        int m = sc.nextInt();
        int k = sc.nextInt();

        System.out.println(minDays(bloomDay, m, k));

        sc.close();
    }
}
