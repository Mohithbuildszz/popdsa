package day1;
import java.util.Scanner;

public class CircularSubarray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number of elements: ");
        int n = sc.nextInt();

        int[] nums = new int[n];
        System.out.print("Enter " + n + " elements: ");
        for (int i = 0; i < n; i++) {
            nums[i] = sc.nextInt();
        }

        int total = 0;
        for (int i=0;i<nums.length;i++) {
            total += nums[i];
        }

        int maxii = nums[0];
        int minii = nums[0];
        int max = 0;
        int min = 0;

        for (int i = 0; i < n; i++) {
            max = Math.max(nums[i], max + nums[i]);
            maxii = Math.max(maxii, max);

            min = Math.min(nums[i], min + nums[i]);
            minii = Math.min(minii, min);
        }

        int result = 0;
        if (maxii < 0) {
            result = maxii; //negative no
        } else {
            result = Math.max(maxii, total - minii);
        }

        System.out.println("Maximum Circular Subarray Sum: " + result);
        sc.close();
    }
}
