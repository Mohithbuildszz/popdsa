import java.util.Scanner;

public class kokobs {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Read number of piles
        if (!sc.hasNextInt()) return;
        int n = sc.nextInt();

        // Read pile sizes
        int[] piles = new int[n];
        for (int i = 0; i < n; i++) {
            piles[i] = sc.nextInt();
        }

        // Read total hours available
        int h = sc.nextInt();

        Solution sol = new Solution();
        System.out.println(sol.minEatingSpeed(piles, h));

        sc.close();
    }

    public int minEatingSpeed(int[] piles, int h) {
        int low = 1;
        int high = maxx(piles);

        while (low <= high) {
            int mid = low + (high - low) / 2;
            long total = totalSum(piles, mid);

            if (total <= h) {
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }
        return low;
    }

    private int maxx(int[] piles) {
        int maxi = Integer.MIN_VALUE;
        for (int pile : piles) {
            maxi = Math.max(pile, maxi);
        }
        return maxi;
    }

    private long totalSum(int[] piles, int speed) {
        long total = 0;
        for (int pile : piles) {
            total += (long) Math.ceil((double) pile / speed);
        }
        return total;
    }
}
