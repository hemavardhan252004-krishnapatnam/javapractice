import java.util.*;
public class Merge2Arrays {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter the Length of an Array1");
        int n=sc.nextInt();
        System.out.println("Enter the length of array2 ");
        int m=sc.nextInt();
        int arr[]=new int[n];
        int arr1[]=new int[m];
        int arr2[]=new int[arr.length+arr1.length];
        for(int i=0;i<arr.length;i++){
            System.out.println("Enter the first array "+i+" element ");
            arr[i]=sc.nextInt();
        }
        for(int i=0;i<arr1.length;i++){
            System.out.println("Enter the 2nd Array "+i+" element");
            arr1[i]=sc.nextInt();
        }
        for(int i=0;i<arr.length;i++){
            arr2[i]=arr[i];
        }
        for(int i=0;i<arr1.length;i++){
            arr2[arr.length+i]=arr1[i];
        }
        System.out.println("The array after merging two arrays is ");
        for(int i=0;i<arr2.length;i++){
            System.out.print(arr2[i]+" ");
        }
        sc.close();
    }
}
