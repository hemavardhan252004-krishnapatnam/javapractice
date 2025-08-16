/* ✅ 10. Create a simple calculator (switch-case) for +, −, ×, ÷  */
import java.util.*;
public class SimpleCalci {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int m=sc.nextInt();
        char ch;
        do{
            System.out.println("Enter the operator like '+' or '-' or '*' or '/' ");
            ch=sc.next().charAt(0);
        }while(ch!='+'&&ch!='-'&&ch!='*'&&ch!='/');
        
        int res;
        switch (ch) {
            case '+':
                res=n+m;
                System.out.println(res);
                break;
            case '-':
                res=n-m;
                System.out.println(res);
                break;
            case '*':
                res=n*m;
                System.out.println(res);
                break;
            case '/':
                res=n/m;
                System.out.println(res);
            default:
               break;
        }
        sc.close();
        
    }
}
