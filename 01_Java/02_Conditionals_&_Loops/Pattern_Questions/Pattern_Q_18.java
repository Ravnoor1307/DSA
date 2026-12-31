package Pattern_Questions;

import java.util.Scanner;

public class Pattern_Q_18 {
    public static void main() {

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the value of n : ");
        int n = sc.nextInt();
        
        /*
1
2 3
4 5 6
7 8 9 10
11 12 13 14 15
         */

int num = 1;
        for(int i = 1; i <= n; i++){
            for(int k = 1;k <= i;k++){
                System.out.print(" "+num+" ");
                num ++ ;
            }
        System.out.println();
        }

        sc.close();
    }
}
