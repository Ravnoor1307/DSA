package Pattern_Questions;

import java.util.Scanner;

public class Pattern_Q_13 {
    public static void main() {

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the value of n : ");
        int n = sc.nextInt();
        
        /*
        *             *
        * *         * *
        * * *     * * *
        * * * * * * * *
        * * * * * * * *
        * * *     * * *
        * *         * *
        *             *
         */

        for(int i = 1;i <= n;i++){
            for(int j = 1;j <= i;j++){
                System.out.print(" * ");
            }
            for(int k = 1; k <= 2*(n-i); k++){
                System.out.print("   ");
            }
            for(int l = 1; l <= i; l++){
                System.out.print(" * ");
            }
            
            System.out.println();
        }

        for(int i = n-1;i >= 1;i--){
            for(int j = i;j >= 1;j--){
                System.out.print(" * ");
            }
            for(int k = 2*(n-i); k >= 1; k--){
                System.out.print("   ");
            }
            for(int l = i; l >= 1; l--){
                System.out.print(" * ");
            }
            
            System.out.println();
        }

        sc.close();
    }
}
