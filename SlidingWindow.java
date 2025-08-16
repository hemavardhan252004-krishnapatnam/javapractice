/* ✅ 20. Find all pairs in an array whose sum is equal to a given number. */
import java.util.*;
public class SlidingWindow {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the size of an Array ");
        int n=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<n;i++){
            System.out.println("Enter the "+i+" Element in an array");
            arr[i]=sc.nextInt();
        }
        System.out.println("Enter the value of sum you need to findout in the array");
        int sum=sc.nextInt();
        boolean isarrsum=false;
        for(int i=0;i<arr.length;i++){
            for(int j=i+1;j<n;j++){
                if(arr[i]+arr[j]==sum){
                    System.out.println("the array sum fount at index "+"( "+arr[i]+","+arr[j]+" )");
                    System.out.println("In indexes "+(i+","+j));
                    isarrsum=true;
                }  
            }
        }
        if(isarrsum){
            System.out.println("pairs found");
        }else{
            System.out.println("no pairs found");
        }
        sc.close();
    }
}
