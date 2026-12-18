package day1;
import java.util.Scanner;;
public class kadensalgo {
    public static void main (String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter array size: ");
        int n = sc.nextInt();
        int arr[] = new int[n];
        System.out.print("Enter " + n + " elements: ");
        for(int i=0;i<n;i++)
        {
            arr[i] = sc.nextInt();
        } 
        int m = arr.length;
        int max  = arr[0];
        int sum = arr[0];
        for(int i=1;i<m;i++){
            max = Math.max(arr[i],arr[i]+ max );
            sum = Math.max(max,sum);
        }
        System.out.print(sum);
    }
}
