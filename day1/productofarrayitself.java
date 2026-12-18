
package day1;

import java.util.*;

public class productofarrayitself  {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
System.out.print("enter the n:");
        int n = sc.nextInt();
        int[] arr = new int[n];
        int[] ans = new int[n];
System.out.print("enter the n of arr1:");

        for(int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int prefix = 1;
        int suffix = 1;

        for(int i = 0; i < n; i++) {
            ans[i] = prefix;
            prefix *= arr[i];
        }


        for(int i = n - 1; i >= 0; i--) {
            ans[i] *= suffix;
            suffix *= arr[i];
        }

        for(int i = 0; i < n; i++) {
            System.out.print(ans[i] + " ");
        }
    }
}
