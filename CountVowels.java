/* ✅ 6. Count vowels in a string. */
import java.util.*;
public class CountVowels {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String str=new String();
        str=sc.nextLine();
        str=str.toLowerCase();
        int count=0;
        for(int i=0;i<str.length();i++){
            char ch=str.charAt(i);
            if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u'){
                count++;
            }
        }
        System.out.println(" The no of vowels in a string are "+count);
        sc.close();
    }
}
