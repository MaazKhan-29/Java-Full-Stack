package E_Operators.Code;



public class F_Unary_Operators {

    public static void main(String[] args) {

        int x = 5;

        // Unary Plus
        System.out.println("Unary Plus (+x) = " + (+x));

        // Unary Minus
        System.out.println("Unary Minus (-x) = " + (-x));

        // Pre Increment
        System.out.println("Pre Increment (++x) = " + (++x));

        // Reset Value
        x = 5;

        // Post Increment
        System.out.println("Post Increment (x++) = " + (x++));
        System.out.println("Value After Post Increment = " + x);

        // Reset Value
        x = 5;

        // Pre Decrement
        System.out.println("Pre Decrement (--x) = " + (--x));

        // Reset Value
        x = 5;

        // Post Decrement
        System.out.println("Post Decrement (x--) = " + (x--));
        System.out.println("Value After Post Decrement = " + x);

        // Logical NOT
        boolean isActive = true;
        System.out.println("Logical NOT (!true) = " + (!isActive));
    }
}