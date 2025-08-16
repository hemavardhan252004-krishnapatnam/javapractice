/*✅ 7. Check if a string is a palindrome. */
import java.util.*;
public class Palindrome {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String str=new String();
        str=sc.nextLine();
        String temp="";
        for(int i=str.length()-1;i>=0;i--){
            temp=temp+str.charAt(i);
        }
        System.out.println(temp);
        if(str.equals(temp)){
            System.out.println("The entered string is an palindrome");
        }else{
            System.out.println("The entered string is not an palindrome");
        }
        sc.close();
    }
}