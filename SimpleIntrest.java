import java.util.Scanner;

class Loan{
    private double si;
    private double pa;
    private static double ri;
    private double time;

    static{
        ri=2.5;
    }
    void input(){
        Scanner sc=new Scanner(System.in);
        System.out.println("PLease enter the amount of loan required ");
        pa=sc.nextDouble();
        System.out.println("Enter the No of years required to clear the loan ");
        time=sc.nextDouble();
        
    }
    void compute(){
        si=(pa*time*ri)/100.0;
    }
    void display(){
        System.out.println("The Simple intrest is "+si);
        System.out.println("The total amount to be paid is "+(si+pa));
    }
}
public class SimpleIntrest {
    public static void main(String[] args) {
        Loan f1=new Loan();
        Loan f2=new Loan();
        f1.input();
        f1.compute();
        f1.display();

        f2.input();
        f2.compute();
        f2.display();
    }

}
