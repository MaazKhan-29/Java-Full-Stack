package E_Operators.Code;


public class B_Arithmetic_Operators {

    public static void main(String[] args) {

        int a = 10;
        int b = 5;

        // Addition
        int addition = a + b;
        System.out.println("Addition (10 + 5) = " + addition);

        // Subtraction
        int subtraction = a - b;
        System.out.println("Subtraction (10 - 5) = " + subtraction);

        // Multiplication
        int multiplication = a * b;
        System.out.println("Multiplication (10 * 5) = " + multiplication);

        // Division
        int division = a / b;
        System.out.println("Division (10 / 5) = " + division);

        // Integer Division
        int integerDivision = 10 / 3;
        System.out.println("Integer Division (10 / 3) = " + integerDivision);

        // Decimal Division
        double decimalDivision = (double) 10 / 3;
        System.out.println("Decimal Division (10 / 3) = " + decimalDivision);

        // Modulus
        int modulus = 10 % 3;
        System.out.println("Modulus (10 % 3) = " + modulus);
    }
}

