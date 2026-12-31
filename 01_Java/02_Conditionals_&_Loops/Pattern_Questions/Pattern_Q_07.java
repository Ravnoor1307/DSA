package Pattern_Questions;

import java.util.Scanner;

public class Pattern_Q_07 {
    public static void main() {

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of rows : ");
        int rows = sc.nextInt();
        System.out.println("Enter the number of cols : ");
        int cols = sc.nextInt();

        /*
         * * * * * *
         *         *
         *         *
         * * * * * *
         */

        for (int i = 1; i <= rows; i++) {
            for (int j = 1; j <= cols; j++) {

                if (i == 1 || i == rows || j == 1 || j == cols) {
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
