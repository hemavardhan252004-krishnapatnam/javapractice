/*✅ 14. Remove duplicates from an array. */
import java.util.*;
public class RemoveDuplicates {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the value of n");
        int n=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<arr.length;i++){
            System.out.println("Enter the "+i+ " Element in an array");
            arr[i]=sc.nextInt();
        }
        Arrays.sort(arr);
        System.out.println(arr[0]+" ");
        for(int i=1;i<arr.length;i++){
            if(arr[i]!=arr[i-1]){
                System.out.print(arr[i]+" ");
            }
        }
        sc.close();
    }
}
