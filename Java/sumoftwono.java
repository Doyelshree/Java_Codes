import java.util.*;

public class sumoftwono {

    public static void sum(int a, int b){
        int sum1 = 0;
        sum1 = a + b;
        System.out.println(sum1);
    }

    public static void main(String[] args){
        Scanner s = new Scanner(System.in);
        int a = s.nextInt();
        int b = s.nextInt();
        sum(a,b);
        s.close();
    }
}