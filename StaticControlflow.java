
public class StaticControlflow {
    static int a;
    static int b;
    static{
        System.out.println(a);
        System.out.println("Static block");
        a=10;b=20;
        System.out.println(a);
        System.out.println(b);
    }
    static void display(){
        System.out.println("Static void diplay method");
        System.out.println(a);
        System.out.println(b);
    }
    public static void main(String[] args) {
        display();
        System.out.println("Main method");
    }

}
