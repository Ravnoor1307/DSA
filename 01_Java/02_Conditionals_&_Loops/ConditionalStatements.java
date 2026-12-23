import java.util.Scanner;

public class ConditionalStatements {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // IF Statement
        System.out.println("Enter Daily Practice : ");
        int daily_practice = sc.nextInt();

        if (daily_practice >= 10) {
            System.out.println("Excelent Work");
        }

        // IF-ELSE Statement

        System.out.println("Enter your Exam Score : ");
        float score = sc.nextFloat();

        if (score >= 50) {
            System.out.println("Pass");
        } else {
            System.out.println("Fail");
        }

        // IF-ELSE-IF Ladder
        System.out.println("Enter the accuracy of your leetcode : ");
        float accuracy = sc.nextFloat();

        if (accuracy >= 90) {
            System.out.println("Excellent");
        } else if (accuracy >= 75) {
            System.out.println("Good");
        } else if (accuracy >= 60) {
            System.out.println("Average");
        } else {
            System.out.println("Needs Improvement");
        }

        // Nested IF-ELSE
        boolean hasSubscription = true;
        int solvedProblems = 220;

        if (hasSubscription) {

            if (solvedProblems >= 200) {
                System.out.println("Unlock Advanced Sheet");
            } else {
                System.out.println("Practice More Problems");
            }

        } else {
            System.out.println("Upgrade to Premium");
        }

        // Ternary Operator
        int streakDays = 35;
        String status = (streakDays >= 30) ? "Consistent" : "Irregular";
        System.out.println(status);

        // Switch Case
        int dayNumber = 3;

        switch (dayNumber) {
            case 1:
                System.out.println("Monday");
                break;

            case 2:
                System.out.println("Tuesday");
                break;

            case 3:
                System.out.println("Wednesday");
                break;

            default:
                System.out.println("Invalid day");
        }

        // Role of Break Keyword
        int level = 2;

        switch (level) {
            case 1:
                System.out.println("Beginner");
            case 2:
                System.out.println("Intermediate");
                break;
            case 3:
                System.out.println("Advanced");
        }

        sc.close();
    }
}
