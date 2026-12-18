package day1;

import java.util.Scanner;

public class maxproductprefixsuffix {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int n = sc.nextInt();

        if (n <= 0) {
            System.out.println("Array size must be greater than 0.");
            sc.close();
            return;
        }

        int arr[] = new int[n];
        System.out.print("Enter " + n + " space-separated numbers: ");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int prefix = 1;
        int suffix = 1;
        int maxProd = Integer.MIN_VALUE;

        for (int i = 0; i < n; i++) {
            // Reset to 1 if the previous product hit 0
            if (prefix == 0) prefix = 1;
            if (suffix == 0) suffix = 1;

            prefix *= arr[i];          // Left-to-right product
            suffix *= arr[n - -1 - i];  // Right-to-left product

            maxProd = Math.max(maxProd, Math.max(prefix, suffix));
        }

        System.out.println("Maximum Subarray Product: " + maxProd);
        sc.close();
    }
}
