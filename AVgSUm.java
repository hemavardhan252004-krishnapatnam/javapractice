import java.util.*;
public class AVgSUm {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        int b=sc.nextInt();
        int c=sc.nextInt();
        int d=sc.nextInt();
        int e=sc.nextInt();

        int sum=a+b+c+d+e;
        double avg= sum/5.0;
        System.out.println(avg);
        sc.close();
    }
}
