package Pattern_Questions;

import java.util.Scanner;

public class Pattern_Q_19 {
    public static void main() {

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the value of n : ");
        int n = sc.nextInt();
        
        /*
A
A B
A B C
A B C D
A B C D E
         */


        for(int i = 1; i <= n; i++){
            for(char k = 'A';k < 'A'+i;k++){
                System.out.print(" "+k+" ");
            }
            
        System.out.println();
        }

        sc.close();
    }
}
