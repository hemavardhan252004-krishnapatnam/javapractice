class Demo{
    static int a;
    static int b;

    static{
        System.out.println("Static block");
        
    }
    static void display(){
        System.out.println("Static method");
        System.out.println(a);
        System.out.println(b);
    }
    int x;
    int y;
    {
        x=10;
        y=20;
        System.out.println("Non static java block");
    }
    public Demo(){
        System.out.println("Constructor ");
    }
    void display1(){
        System.out.println("Non static method");
        System.out.println(x);
        System.out.println(y);
    }

}
public class Static {
    public static void main(String[] args) {
        Demo.display();
        Demo d=new Demo();
        d.display1();
    }
}