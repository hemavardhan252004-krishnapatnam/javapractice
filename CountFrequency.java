import java.util.*;
public class CountFrequency {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the String to count the frequency ");
        String str=sc.nextLine();
        str=str.toLowerCase();
        int[] arr1=new int[26];
        Arrays.fill(arr1,0);

        for(int i=0;i<str.length();i++){
            char ch=str.charAt(i);
            if(ch>='a'&&ch<='z'){
                arr1[ch-'a']++;
            }
        }
        System.out.println("THe character frequiencies are: ");
        for(int i=0;i<arr1.length;i++){
            if(arr1[i]>0){
                System.out.println((char)('a' + i) + " : " + arr1[i]+" ");
            }
        }
        sc.close();
        
    }
}
