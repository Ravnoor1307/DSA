package Pattern_Questions;

import java.util.Scanner;

public class Pattern_Q_15 {
    public static void main() {

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the value of n : ");
        int n = sc.nextInt();
        
        /*
        1
        1 2
        1 2 3
        1 2 3 4
        1 2 3 4 5
         */

        for(int i = 1; i <= n; i++){
            for (int j = 1; j <= i; j++){
                System.out.print(j);
            }
        System.out.println();
        }

        sc.close();
    }
}
