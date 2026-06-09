package E_Operators.Code;



public class G_Bitwise_Operators {

    public static void main(String[] args) {

        int a = 5;
        int b = 3;

        // Bitwise AND
        System.out.println("Bitwise AND (5 & 3) = " + (a & b));

        // Bitwise OR
        System.out.println("Bitwise OR (5 | 3) = " + (a | b));

        // Bitwise XOR
        System.out.println("Bitwise XOR (5 ^ 3) = " + (a ^ b));

        // Bitwise Complement
        System.out.println("Bitwise Complement (~5) = " + (~a));

        // Left Shift
        System.out.println("Left Shift (5 << 1) = " + (a << 1));

        // Right Shift
        System.out.println("Right Shift (10 >> 1) = " + (10 >> 1));

        // Unsigned Right Shift
        System.out.println("Unsigned Right Shift (20 >>> 2) = " + (20 >>> 2));
    }
}