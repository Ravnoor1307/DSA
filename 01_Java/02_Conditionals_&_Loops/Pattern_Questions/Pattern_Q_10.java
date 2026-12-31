package Pattern_Questions;

import java.util.Scanner;

public class Pattern_Q_10 {
    public static void main() {

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the value of n : ");
        int n = sc.nextInt();
        
        /*
                *
              *   *
            *       *
          *           *
        * * * * * * * * *
         */

        for (int i = 1; i <= n; i++) {
            for (int j = n-i;j >= 1;j--){
                System.out.print("   ");
                
            }
            for (int k = 1; k <= 2*i -1; k++) {
                if((k == 1) || (k == 2*i-1) || (i == n)){
                    System.out.print(" * ");
                }else{
                    System.out.print("   ");
                }
            }
            System.out.println();
        }

        sc.close();
    }
}
