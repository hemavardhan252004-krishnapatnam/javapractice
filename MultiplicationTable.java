/*✅ 8. Print multiplication table of a number (e.g., 5 × 1 ... 5 × 10). */
import java.util.*;
public class MultiplicationTable {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the value of n: ");
        int n=sc.nextInt();
        for(int i=1;i<=10;i++){
            System.out.println((n)+"  X  "+i+"  =  "+(n*i));
        }
        sc.close();
    }
}
