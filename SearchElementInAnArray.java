import java.util.*;
public class SearchElementInAnArray {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the value of n");
        int n=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<arr.length;i++){
            System.out.println("Enter the "+i+" Element present in an array");
            arr[i]=sc.nextInt();
        }
        System.out.println("Enter the element to be searched ");
        int key=sc.nextInt();
        boolean keyfound=false;
        for(int i=0;i<arr.length;i++){
            if(arr[i]==key){
                System.out.println("the Element is found at index "+i);
                keyfound=true;
            }
        }
        if(keyfound==false){
            System.out.println("The element is not found in an entire array");
        }
        sc.close();
    }
}
