package Pattern_Questions;

import java.util.Scanner;

public class Pattern_Q_24 {
    public static void main() {

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the value of n : ");
        int n = sc.nextInt();

        /*
         * * * * * * *
           * * * * *
             * * *
               *
             * * *
            * * * * *
          * * * * * * *
         */

        for (int i = n; i > 0; i--) {
            for (int k = n - i; k >= 1; k--) {
                System.out.print("   ");
            }
            for (int j = 2 * i - 1; j >= 1; j--) {
                System.out.print(" * ");
            }
            System.out.println();
        }
        for (int i = 2; i <= n; i++) {
            for (int k = n - i; k >= 1; k--) {
                System.out.print("   ");
            }
            for (int j = 1; j <= 2 * i - 1; j++) {
                System.out.print(" * ");
            }
            System.out.println();
        }
        sc.close();
    }
}
