package E_Operators.Code;


public class E_Assignment_Operators {

    public static void main(String[] args) {

        int x = 10;

        // Assignment
        x = 10;
        System.out.println("Assignment (=) : " + x);

        // Add and Assign
        x += 5;
        System.out.println("Add and Assign (+=) : " + x);

        // Subtract and Assign
        x -= 3;
        System.out.println("Subtract and Assign (-=) : " + x);

        // Multiply and Assign
        x *= 2;
        System.out.println("Multiply and Assign (*=) : " + x);

        // Divide and Assign
        x /= 4;
        System.out.println("Divide and Assign (/=) : " + x);

        // Modulus and Assign
        x %= 3;
        System.out.println("Modulus and Assign (%=) : " + x);
    }
}