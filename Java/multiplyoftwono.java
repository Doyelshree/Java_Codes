import java.util.*;

public class multiplyoftwono {

    public static int product(int a, int b){
        int product = a * b;
        return product;
    }

    public static void main(String[] args){
        Scanner s = new Scanner(System.in);
        int a = s.nextInt();
        int b = s.nextInt();
        System.out.println("Product: " + product(a,b));
        s.close();
    }
}