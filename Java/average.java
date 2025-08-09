import java.util.Scanner;

public class average {
    public static int av(int a, int b, int c){
            int average = (a + b + c)/3;
            return average;
    }
    public static void main(String[] args){
        Scanner s = new Scanner(System.in);
        int a = s.nextInt();
        int b = s.nextInt();
        int c = s.nextInt();

        System.out.println("average:" + av(a,b,c));
        s.close();
    }
}
