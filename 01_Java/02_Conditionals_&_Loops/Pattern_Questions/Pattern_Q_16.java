package Pattern_Questions;

import java.util.Scanner;

public class Pattern_Q_16 {
    public static void main() {

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the value of n : ");
        int n = sc.nextInt();
        
        /*
      1
    1 2 1
  1 2 3 2 1
1 2 3 4 3 2 1
         */

        for(int i = 1; i <= n; i++){
            for(int j = n-i;j >= 1; j--){
                System.out.print("   ");
            }
            for(int k = 1;k <= i;k++){
                System.out.print(" "+k+" ");
            }
            for (int l = i-1; l >= 1; l--){
                System.out.print(" "+l+" ");
            }
        System.out.println();
        }

        sc.close();
    }
}
