/* ✅ 5. Find the largest of three numbers entered by the user. */
import java.util.*;
public class FindLargestNum {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<arr.length;i++){
            System.out.println("Enter the "+i+" element in an array");
            arr[i]=sc.nextInt();
        }
        int min=arr[0];
        int max=arr[0];
        for(int i=0;i<arr.length;i++){
            if(arr[i]<min){
                min=arr[i];
            }
            if(arr[i]>max){
                max=arr[i];
            }
        }
        System.out.println("The minimum element entered by the user is "+min);
        System.out.println("The maximum element entered by the user is "+max);

        sc.close();
    }
}
