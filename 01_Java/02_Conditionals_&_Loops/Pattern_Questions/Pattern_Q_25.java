package Pattern_Questions;

import java.util.Scanner;

public class Pattern_Q_25 {
    public static void main() {

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the value of n : ");
        int n = sc.nextInt();

        /*
            *       *
          *   *   *   *
        *       *       *
         */

        int rows = 3;           // fixed zigzag depth
        int period = 2 * (rows - 1);
        int cols = n;            // total columns = n, one star per column

        for (int r = 0; r < rows; r++) {
            for (int j = 0; j < cols; j++) {
                int pos = j % period;
                int rowForCol;
                if (pos < rows) {
                    rowForCol = pos;
                } else {
                    rowForCol = period - pos;
                }

                if (rowForCol == r) {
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
