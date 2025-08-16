/* ✅ 12. Sort an array in ascending order. */
import java.util.*;
public class SortAnArray {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the value of n: ");
        int n=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<arr.length;i++){
            System.out.println("Enter the "+i+" Element present in an array ");
            arr[i]=sc.nextInt();
        }
        for(int i=1;i<arr.length;i++){
            for(int j=0;j<arr.length;j++){
                if ((arr[i]<arr[j])) {
                    int temp=arr[i];
                    arr[i]=arr[j];
                    arr[j]=temp;  
                }
            }
        }
        System.out.println("The array after sorting is ");
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
        sc.close();
    }
}
