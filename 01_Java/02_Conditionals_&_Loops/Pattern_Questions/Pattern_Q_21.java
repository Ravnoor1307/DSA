package Pattern_Questions;

import java.util.Scanner;

public class Pattern_Q_21 {
    public static void main() {

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the value of n : ");
        int n = sc.nextInt();
        
        /*
      A
    A B A
  A B C B A
A B C D C B A
         */

        for(int i = 1; i <= n; i++){
            for (int j = n-i; j >= 1;j--){
                System.out.print("   ");
            }
            for(char k = 'A';k < 'A'+i;k++){
                System.out.print(" "+k+" ");
            }
            
            for(char l = (char)('A' + i -2); l >= 'A';l--){
                System.out.print(" "+l+" ");
            }
        System.out.println();
        }

        sc.close();
    }
}
