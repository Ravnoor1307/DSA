import java.util.Scanner;

public class input {
    public static void main(String[] args) {
        // Basic Output
        System.out.println("Welcome to My Website");

        // Difference between print() & println()
        System.out.println("Step 1: Learn");
        System.out.println("Step 2: Practice");

        System.out.print("Phase A ");
        System.out.print("Phase B");
    
        // Formatted Output
        String studentName = "Aman";
        int solvedProblems = 150;

        System.out.printf("Student: %s, Problems Solved: %d", studentName, solvedProblems);
        // %s → placeholder for String
        // %d → placeholder for integer
    
        // Printing Variables and Literals
        int activeUsers = 2500;
        double averageRating = 4.8;

        System.out.println(activeUsers);
        System.out.println(averageRating);
    
        
        // String Concatenation
        String userName = "Riya";
        int contestCount = 12;

        System.out.println("Hello " + userName);
        System.out.println("Contests attempted: " + contestCount);
   

        // Java Input
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter total problems solved: ");
        int problems = sc.nextInt();

        System.out.println("You solved " + problems + " problems.");

        sc.close();


        // Multiple Inputs

        System.out.print("Enter accuracy percentage: ");
        float accuracy = sc.nextFloat();

        System.out.print("Enter platform name: ");
        String platform = sc.next();

        System.out.println("Accuracy: " + accuracy);
        System.out.println("Platform: " + platform);

        sc.close();
 
    }
}
