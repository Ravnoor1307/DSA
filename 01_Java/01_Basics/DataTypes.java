public class DataTypes {
    static void main() {
        
        // Numeric DT - short, byte, int, long, float, double
        short shortVar = 10;
        byte byteVar = 20;
        int intVar = 30;
        long longVar = 40L;
        float floatVar = 50.5f;
        double doubleVar = 60.6;

        System.out.println("Short Variable : " + shortVar);
        System.out.println("Byte Variable : " + byteVar);   
        System.out.println("Integer Variable : " + intVar);
        System.out.println("Long Variable : " + longVar);
        System.out.println("Float Variable : " + floatVar);
        System.out.println("Double Variable : " + doubleVar);

        // Other - Char, Boolean
        char charVar = 'A';
        boolean booleanVar = true;

        System.out.println("Character Variable : " + charVar);
        System.out.println("Boolean Variable : " + booleanVar);

        // Type Conversion
        int intValue = 100;

        // Implicit Conversion (Widening)
        long longValue = intValue; // int to long

        System.out.println("Implicit Conversion (int to long) : " + longValue);

        // Explicit Conversion (Narrowing)
        double doubleValue = 100.5;
        int intValueFromDouble = (int) doubleValue; // double to int
        System.out.println("Explicit Conversion (double to int) : " + intValueFromDouble);
        
    }
}
