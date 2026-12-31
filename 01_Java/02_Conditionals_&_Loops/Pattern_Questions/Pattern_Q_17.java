package Pattern_Questions;

import java.util.Scanner;

public class Pattern_Q_17 {
    public static void main() {

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the value of n : ");
        int n = sc.nextInt();
        
        /*
      1
    2 2 2
  3 3 3 3 3
4 4 4 4 4 4 4
         */

int num = 1;
        for(int i = 1; i <= n; i++){
            for(int j = n-i;j >= 1; j--){
                System.out.print("   ");
            }
            for(int k = 1;k <= 2*i-1;k++){
                System.out.print(" "+num+" ");
            }
            num ++ ;
        System.out.println();
        }

        sc.close();
    }
}
