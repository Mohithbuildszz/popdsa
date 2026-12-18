import java.util.*;

public class shipSum {

    public static int maxWeight(int[] weights) {
        int max = Integer.MIN_VALUE;
        int n = weights.length;
        for (int i = 0; i < n; i++) {
            max = Math.max(max, weights[i]);
        }
        return max;
    }

    public static int sumWeight(int[] weights) {
        int sum = 0;

        for (int i = 0; i < weights.length; i++) {
            sum += weights[i];
        }

        return sum;
    }

    public static boolean canShip(int[] weights, int days, int capacity) {
        int dayCount = 1;
        int currentWeight = 0;

        for (int i = 0; i < weights.length; i++) {

            if (currentWeight + weights[i] > capacity) {
                dayCount++;
                currentWeight = 0;
            }

            currentWeight += weights[i];
        }

        return dayCount <= days;
    }

    public static int shipWithinDays(int[] weights, int days) {
        int left = maxWeight(weights);
        int right = sumWeight(weights);
        int ans = right;

        while (left <= right) {
            int mid = left + (right - left) / 2;

            if (canShip(weights, days, mid)) {
                ans = mid;
                right = mid - 1;
            } else {
                left = mid + 1;
            }
        }

        return ans;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] weights = new int[n];

        for (int i = 0; i < n; i++) {
            weights[i] = sc.nextInt();
        }

        int days = sc.nextInt();

        System.out.println(shipWithinDays(weights, days));

        sc.close();
    }
}