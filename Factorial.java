/*✅ 9. Compute factorial of a number using a loop. */
import java.util.*;
public class Factorial {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        long n=sc.nextLong();
        long fact=1;
        for(int i=1;i<n;i++){
            fact=fact*i;
        }
        System.out.println("The factorial of an nummber is "+fact);
    }
}
