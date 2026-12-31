package Pattern_Questions;

import java.util.Scanner;

public class Pattern_Q_20 {
    public static void main() {

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the value of n : ");
        int n = sc.nextInt();
        
        /*
A B C D E
A B C D
A B C
A B
A
         */


        for(int i = n; i >= 1; i--){
            for(char k = 'A';k < 'A'+i;k++){
                System.out.print(" "+k+" ");
            }
            
        System.out.println();
        }

        sc.close();
    }
}
