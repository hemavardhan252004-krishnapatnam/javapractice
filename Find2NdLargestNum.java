/*✅ 18. Find the second largest element in an array. */
import java.util.*;
public class Find2NdLargestNum {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the value of n:");
        int n=sc.nextInt();
        int arr[]=new int[n];
        for(int i=0;i<arr.length;i++){
            System.out.println("Enter the "+i+" Element in an array");
            arr[i]=sc.nextInt();
        }
        int first=Integer.MIN_VALUE;
        int second=Integer.MIN_VALUE;

        for(int num: arr){
            if(num>first){
                second=first;
                first=num;
            }else if(num>second&& num!=first){
                num=second;
            }
        }

        if(second==Integer.MIN_VALUE){
            System.out.println("There is no second largest element present in an array");
        }else{
            System.out.println("The second largest element in an array is "+second);
        }
        
        sc.close();
    }
}
