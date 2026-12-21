public class Variables {
    void main(){
        // Create // Declare a variable
        int age;
        age = 25;
        System.out.println(age);

        // Define or Initialize a variable
        int number = 10;
        System.out.println(number);

        // Case Sensitive
        int myVariable = 5;
        System.out.println("My Variable : " + myVariable);
        int MyVariable = 10;
        System.out.println("My Variable : " + MyVariable);

        // Starting with a letter, underscore, or dollar sign
        int _myVariable = 15;   
        System.out.println("My Variable : " + _myVariable);

        int $myVariable = 20;
        System.out.println("My Variable : " + $myVariable);

        int myVariable2 = 25;
        System.out.println("My Variable : " + myVariable2);

        int MYVARIABLE = 30;
        System.out.println("My Variable : " + MYVARIABLE);


        // Subsequent characters can be letters, digits, underscores, or dollar signs
        int myVariable3 = 35;
        System.out.println("My Variable : " + myVariable3);

        // Reserved words cannot be used as variable names
        // int int = 40; // This would cause a compilation error
        // int float = 45; // This would cause a compilation error
        // int class = 50; // This would cause a compilation error

        // Length of variable names
        int a = 55; 
        System.out.println("My Variable : " + a);
        int veryLongVariableNameThatIsStillValid = 60;
        System.out.println("My Variable : " + veryLongVariableNameThatIsStillValid);

        // Camel Case and Snake Case
        int camelCaseVariable = 65;
        System.out.println("My Variable : " + camelCaseVariable);

        int snake_case_variable = 70;
        System.out.println("My Variable : " + snake_case_variable);

        // Constant Variables
        final int CONSTANT_VARIABLE = 75;
        System.out.println("My Variable : " + CONSTANT_VARIABLE);

        
    }
}
