package Pattern_Questions;

import java.util.Scanner;

public class Pattern_Q_22 {
    public static void main() {

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the value of n : ");
        int n = sc.nextInt();
        /*
          E
          E D
          E D C
          E D C B
          E D C B A
         */

        for (int i = 0; i < n; i++) {
            for (int j = 0; j <= i; j++) {
                char ch = (char) ('E' - j);
                System.out.print(ch);
                if (j < i) {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
        sc.close();
    }
}
