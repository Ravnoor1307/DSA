package Pattern_Questions;

import java.util.Scanner;

public class Pattern_Q_26 {
    public static void main() {

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the value of n : ");
        int n = sc.nextInt();

        /*
        1   2   3   4
        12  13  14  5
        11  16  15  6
        10  9   8   7
         */

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                int value = spiralValue(i, j, n);
                System.out.print(value);
                System.out.print("\t");
            }
            System.out.println();
        }
        sc.close();
    }

    static int spiralValue(int i, int j, int n) {
        int ring = Math.min(Math.min(i, j), Math.min(n - 1 - i, n - 1 - j));
        int side = n - 2 * ring;
        int top = ring, left = ring;
        int bottom = n - 1 - ring, right = n - 1 - ring;
        int start = n * n - side * side + 1;

        int offset;
        if (i == top) {
            offset = j - left;
        } else if (j == right) {
            offset = (side - 1) + (i - top);
        } else if (i == bottom) {
            offset = 2 * (side - 1) + (right - j);
        } else { // j == left
            offset = 3 * (side - 1) + (bottom - i);
        }

        return start + offset;

    }
    
}