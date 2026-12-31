package Pattern_Questions;

import java.util.Scanner;

public class Pattern_Q_08 {
    public static void main() {

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the value of n : ");
        int n = sc.nextInt();
        
        /*
        *
        * *
        *   *
        *     *
        * * * * *
         */

        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) {

                if (i == 1 || i == n || j == 1 || j == i) {
                    System.out.print(" * ");
                } else {
                    System.out.print("   ");
                }
            }
            System.out.println();
        }

        sc.close();
    }
}
