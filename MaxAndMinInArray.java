/* ✅ 11. Find the maximum and minimum in an array of integers. */
import java.util.*;
public class MaxAndMinInArray {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter the value of n");
        int n=sc.nextInt();
        int[] arr= new int[n];

        for(int i=0;i<arr.length;i++){
            System.out.println("Enter the "+i+" Element in an array");
            arr[i]=sc.nextInt();
        }
        int max=arr[0];
        int min=arr[0];
        for(int i=0;i<arr.length;i++){
            if ((arr[i]>max)) {
                max=arr[i];
            }
            if(arr[i]<min){
                min=arr[i];
            }
        }
        System.out.println("The least element in an array is "+min);
        System.out.println("The highest element in an array is "+max);
        sc.close();

    }
}
