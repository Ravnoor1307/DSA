package Pattern_Questions;

import java.util.Scanner;

public class Pattern_Q_23 {
    public static void main() {

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the value of n : ");
        int n = sc.nextInt();
        
        /*
          1
          1 1
          1 2 1
          1 3 3 1
          1 4 6 4 1
         */

        for (int i = 0; i < n; i++) {
            int c = 1; // C(i, 0) is always 1
            for (int j = 0; j <= i; j++) {
                System.out.print(c);
                if (j < i) System.out.print(" ");
                c = c * (i - j) / (j + 1); // compute next value using loop
            }
            System.out.println();
        }
        sc.close();
    }
}
