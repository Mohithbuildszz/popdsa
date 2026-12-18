package day1;
import java.util.*;
class Solution {
    public int[] runningSum(int[] nums) {
        for(int i = 1; i < nums.length; i++) {
            nums[i] += nums[i-1];
        }
        return nums;
    }
}
class runningSum{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("enter the input n:");
         int n = sc.nextInt();
         int[] arr = new int[n];
           System.out.print("enter the input n element:");
         for(int i=0;i<n;i++){
            arr[i] = sc.nextInt();
         }
   Solution sol = new Solution();
   int[] result = sol.runningSum(arr);
   System.out.println(Arrays.toString(result));
    }
}