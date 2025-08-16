import java.util.*;
public class numbersDivBy100 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        for(int i=1;i<100;i++){
            if(i%3==0){
                System.out.println(i);
            }
        }
        sc.close();
    }
}
