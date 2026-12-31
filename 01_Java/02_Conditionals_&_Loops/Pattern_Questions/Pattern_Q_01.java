package Pattern_Questions;
import java.util.Scanner;


public class Pattern_Q_01 {
    public static void main(){

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of rows : ");
        int rows = sc.nextInt();
        System.out.println("Enter the number of columns : ");
        int columns = sc.nextInt();

        /*
            * * * *
            * * * *
            * * * *
            * * * *
        */

        for (int i = 1; i <= rows; i++){
            for (int j = 1; j <= columns; j++){
                System.out.print(" * ");
            }
            System.out.println();
        }

        sc.close();
    }
}
