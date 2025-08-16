/* ✅ 19. Rotate an array by k positions. */
import java.util.*;
public class RotteAnArray {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the length of an array ");
        int n=sc.nextInt();
        int[] arr=new int[n];

        for(int i=0;i<arr.length;i++){
            System.out.println("Enter the "+i+" Element in an array ");
            arr[i]=sc.nextInt();
        }
        System.out.println("Enter the array rotation index ");
        int rotatevalue=sc.nextInt();
        rotatevalue=rotatevalue%n;

        int arr1[]=new int[arr.length];
        int index=0;
        for(int i=rotatevalue;i<arr.length;i++){
            arr1[index]=arr[i];
            index++;
        }
        for(int i=0;i<rotatevalue;i++){
            arr1[index]=arr[i];
            index++;
        }
        System.out.println("the Array after rotation is ");
        for(int num:arr1){
            System.out.print(num+" ");
        }
        sc.close();
    }
}
