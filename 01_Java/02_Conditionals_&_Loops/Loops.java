import java.util.Scanner;

public class Loops {
    public static void main() {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the value of n : ");
        int n = sc.nextInt();

        // FOR Loop Example : 1
        for (int day = 1; day <= n; day++) {
            System.out.println(day);
        }

        // FOR Loop Example : 2
        for (int value = 2; value <= n; value += 2) {
            System.out.println(value);
        }

        // FOR Loop Example : 3
        for (int attempt = 1; attempt <= n; attempt++) {
            System.out.println("Keep practicing on CodeHelp ONE");
        }

        System.out.println("\n\n\n");

        // While Loop Example : 1
        int count = 0;
        while (count <= 5) {
            System.out.println(count);
            count++;
        }

        // WHILE Loop Example : 2
        int modulesLeft = 4;

        while (modulesLeft >= 1) {
            System.out.println("Modules left: " + modulesLeft);
            modulesLeft--;
        }

        // DO-WHILE Loop Example : 1
        int revisionRound = 1;

        do {
            System.out.println("Revision Round: " + revisionRound);
            revisionRound++;
        } while (revisionRound <= 3);

        // DO-WHILE Loop Example : 2
        int score = 10;

        do {
            System.out.println("This runs once.");
            score++;
        } while (score > 50);

        // Infinite Loops Example : 1

        // while (true) {
        //     System.out.println("This keeps running forever");
        // }

        // Infinite Loops Example : 2
        // for (;;) {
        //     System.out.println("Infinite loop");
        // }

        // Nested Loops
       for (int row = 1; row <= 3; row++) {
            for (int col = 1; col <= 3; col++) {
                System.out.print("* ");
            }
            System.out.println();
        }
 

        // Break in Loops
        for (int testCase = 1; testCase <= 6; testCase++) {
            if (testCase == 4) {
                break;
            }
            System.out.println(testCase);
        }
 

        // Continue in Loops
        for (int day = 1; day <= 5; day++) {
            if (day == 3) {
                continue;
            }
            System.out.println(day);
        }
 

        sc.close();

    }
}
