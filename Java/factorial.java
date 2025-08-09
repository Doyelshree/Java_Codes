import java.util.Scanner;

public class factorial {
    public static int fact(int n){
        int fact=1;
        for(int i = n;i >= 1;i--){
            fact = fact*i; 
        }
        return fact;
    }
    public static void main(String[] args){
        Scanner s = new Scanner(System.in);
        int n = s.nextInt();
        System.out.println("Factorial:" + fact(n));
        s.close();
    }
}
