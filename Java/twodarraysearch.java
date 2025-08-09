import java.util.Scanner;

public class twodarraysearch {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int rows = sc.nextInt();
        int cols = sc.nextInt();

        int a[][] = new int[rows][cols];

        for(int i = 0; i<rows; i++){
            for(int j = 0; j<cols; j++){
                a[i][j] = sc.nextInt();
            }
        }
        System.out.println("Given Matrix:");

        for(int i = 0; i<rows; i++){
            for(int j = 0; j<cols; j++){
                System.out.print(a[i][j] + " ");//not println
            }
            System.out.println();
        }

        int x = sc.nextInt();
        for( int i = 0; i<rows; i++){
            for(int j = 0; j<cols; j++){
                if(a[i][j]==x){
                    System.out.println("The number " + x + " is present at indices " + "[" + i + "]" + "[" + j + "]");
                }
            }
        }
        sc.close();
    }
}
