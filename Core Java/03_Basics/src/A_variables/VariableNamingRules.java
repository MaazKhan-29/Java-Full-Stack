package A_variables;



public class VariableNamingRules {

    public static void main(String[] args) {

        // Valid variable names
        int age = 25;
        int studentCount = 100;
        int _score = 95;          // Legal but not recommended
        int $total = 500;         // Legal but not recommended
        int gearRatio = 6;

        // Constant naming convention
        final int MAX_SPEED = 120;

        // Printing valid variables
        System.out.println("Age: " + age);
        System.out.println("Student Count: " + studentCount);
        System.out.println("Gear Ratio: " + gearRatio);
        System.out.println("Max Speed: " + MAX_SPEED);

        /*
         * Invalid variable names
         * Uncomment to see compiler errors
         */

        /*
        int 1fast = 50;           // Cannot start with a digit
        int student-count = 40;  // Hyphen not allowed
        int total marks = 100;   // Spaces not allowed
        int for = 5;             // 'for' is a keyword
        int @rate = 10;          // '@' not allowed
        int class = 1;           // Reserved keyword
        */

        // Example showing case-sensitivity
        int number = 10;
        int Number = 20;

        System.out.println("number = " + number);
        System.out.println("Number = " + Number);
    }
}
