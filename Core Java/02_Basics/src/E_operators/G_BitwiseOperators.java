package E_operators;

/**
 ====================================================
 BITWISE OPERATORS IN JAVA
 ====================================================

 Study : Bitwise Operators (&, |, ^, ~, <<, >>, >>>) in Java

 🔹 What Are Bitwise Operators?

 Bitwise Operators perform operations directly on
 the binary representation (bits) of numbers.

 These operators work bit-by-bit instead of working
 on the entire number at once.

 Example:

 int a = 5;     // 0101
 int b = 3;     // 0011


 ====================================================
 1) Bitwise AND Operator (&)
 ====================================================

 Purpose:
 Returns 1 only when both bits are 1.

 Example:

 5 = 0101
 3 = 0011
 ---------
 & = 0001

 Output:
 1


 ====================================================
 2) Bitwise OR Operator (|)
 ====================================================

 Purpose:
 Returns 1 if at least one bit is 1.

 Example:

 5 = 0101
 3 = 0011
 ---------
 | = 0111

 Output:
 7


 ====================================================
 3) Bitwise XOR Operator (^)
 ====================================================

 Purpose:
 Returns 1 when bits are different.

 Example:

 5 = 0101
 3 = 0011
 ---------
 ^ = 0110

 Output:
 6


 ====================================================
 4) Bitwise Complement Operator (~)
 ====================================================

 Purpose:
 Flips all bits (0 becomes 1 and 1 becomes 0).

 Example:

 ~5

 Output:
 -6

 Note:
 Java uses 2's complement representation for negative numbers.


 How 6 appears here ?

 Step 1: Write 5 in binary
 5  =  0101

 Step 2: Apply ~ (Flip every bit: 0->1, 1->0)
 ~5  =  1010   <-- Starts with '1', so Java knows it is NEGATIVE (-)

 Step 3: How Java reads the value of 1010 (2's Complement)
 1010
 Flip bits again  ->  0101  (which is 5)
 Add 1            ->  +  1
 ------
 0110  (which is 6)

 Result: Combine the minus sign from Step 2 + the 6 from Step 3 = -6


 What if we got +ve ?

 Step 1: Write -6 in binary (from earlier)
 -6  =  1010   <-- Starts with '1' (Negative)

 Step 2: Apply ~ (Flip every bit: 1->0, 0->1)
 ~(-6) = 0101   <-- Starts with '0', so Java knows it is POSITIVE (+)

 Step 3: How Java reads 0101
 Because it starts with '0', Java does NOT do 2's complement.
 It just reads the binary normally:
 0101  =  5

 Result: Combine the plus sign from Step 2 + the 5 from Step 3 = +5



 ====================================================
 5) Left Shift Operator (<<)
 ====================================================

 Purpose:
 Shifts bits to the left.

 Syntax:
 number << positions

 Example:

 5 << 1

 Output:
 10

 Working -

 Step 1: Write 5 in binary (using place values: 8  4  2  1)
 5       =   0  1  0  1    (4 + 1 = 5)

 Step 2: Shift every bit 1 place to the LEFT (<< 1)
 - Drop the leftmost '0'
 - Move '1  0  1' one step left
 - Fill the empty rightmost spot with '0'

 0  1  0  1
  /  /  /
 1  0  1  0  <-- New '0' added on the right

 Step 3: Read the new binary value (8  4  2  1)
 1010    =   8 + 0 + 2 + 0  =  10

 Result: 5 << 1 = 10



 ====================================================
 6) Signed Right Shift Operator (>>)
 ====================================================

 Purpose:
 Shifts bits to the right.

 Syntax:
 number >> positions

 Example:

 10 >> 1

 Output:
 5


 ====================================================
 7) Unsigned Right Shift Operator (>>>)
 ====================================================

 Purpose:
 Shifts bits to the right and fills
 leftmost bits with 0.

 Syntax:
 number >>> positions

 Example:

 20 >>> 2

 Output:
 5

 Right Shift Operator (>>) & Unsigned Right Shift Operator (>>>)
 Above 2 are same ?

 No, they are only the same for positive numbers — they behave completely differently on negative numbers.

 /*
 * =====================================================================
 * BITWISE RIGHT SHIFT IN JAVA: (>>) vs (>>>)
 * =====================================================================
 * RULE: Java 'int' = 32 bits. Leftmost bit is SIGN BIT (0 = +, 1 = -).
 *
 * ---------------------------------------------------------------------
 * 1. SIGNED RIGHT SHIFT (>>) -> Copies Sign Bit (0 or 1)
 *    Formula: number / (2^n)
 * ---------------------------------------------------------------------
 * Example A: 12 >> 2
 *   1. Binary of 12 : 0000...0000 1100  (Sign bit = 0)
 *   2. Shift 2 right: __00...0000 0011  (Right '00' dropped)
 *   3. Fill with '0': 0000...0000 0011  -> Result = 3
 *
 * Example B: -12 >> 2
 *   1. +12 binary   : 0000...0000 1100
 *   2. 1's Comp     : 1111...1111 0011  (Invert bits)
 *   3. 2's Comp(-12): 1111...1111 0100  (Add 1 | Sign bit = 1)
 *   4. Shift 2 right: __11...1111 1101  (Right '00' dropped)
 *   5. Fill with '1': 1111...1111 1101  (Keeps negative sign)
 *   6. Decode       : Invert(0000...0010) + 1 = 3 -> Result = -3
 *
 * ---------------------------------------------------------------------
 * 2. UNSIGNED RIGHT SHIFT (>>>) -> Always Fills '0' (Ignores Sign)
 * ---------------------------------------------------------------------
 * Example A: 12 >>> 2
 *   1. Binary of 12 : 0000...0000 1100
 *   2. Shift & fill 0: 0000...0000 0011 -> Result = 3 (Same as >>)
 *
 * Example B: -12 >>> 2
 *   1. -12 binary   : 1111...1111 0100  (From 2's comp above)
 *   2. Shift 2 right: __11...1111 1101  (Right '00' dropped)
 *   3. Fill with '0': 0011...1111 1101  (Sign bit becomes 0 -> Positive!)
 *   4. Result       : 1073741821        (Huge positive number)
 *
 * ---------------------------------------------------------------------
 * SUMMARY:
 * (>>)  -> Left mein Sign Bit (0 ya 1) bharo -> Sign same rehta hai.
 * (>>>) -> Left mein hamesha '0' bharo     -> Negative positive ban jata hai.
 * =====================================================================
 */

 */

public class G_BitwiseOperators {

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