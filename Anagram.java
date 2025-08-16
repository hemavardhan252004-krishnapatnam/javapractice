/* ✅ 17. Check if two strings are anagrams. */
import java.util.*;
public class Anagram {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        String str1=new String();
        System.out.println("Enter the string 1");
        str1=sc.nextLine();
        str1=str1.toLowerCase();
        String str2=new String();
        System.out.println("Enter the Second String to check If both are Anagram or not ");
        str2=sc.nextLine();
        str2=str2.toLowerCase();
        
        if(str1.length()!=str2.length()){
            System.out.println("They both are not anagrams ");
        }else{
            char[] arr1=str1.toCharArray();
            char[] arr2=str2.toCharArray();

            Arrays.sort(arr1);
            Arrays.sort(arr2);
            boolean isanagram=Arrays.equals(arr1, arr2);
            if(isanagram){
                System.out.println("Both the Strings Are anagrams ");
            }else{
                System.out.println("Both the Strings Are not an anagrams ");
            }
        }
        sc.close();
    }
}
