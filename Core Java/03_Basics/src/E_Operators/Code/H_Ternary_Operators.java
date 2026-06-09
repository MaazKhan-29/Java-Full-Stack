package E_Operators.Code;


public class H_Ternary_Operators {

    public static void main(String[] args) {

        // Example 1 : Adult or Minor
        int age = 20;

        String ageResult =
                (age >= 18) ? "Adult" : "Minor";

        System.out.println("Age Check = " + ageResult);

        // Example 2 : Maximum of Two Numbers
        int a = 10;
        int b = 20;

        int max =
                (a > b) ? a : b;

        System.out.println("Maximum Number = " + max);

        // Example 3 : Even or Odd
        int number = 8;

        String evenOdd =
                (number % 2 == 0) ? "Even" : "Odd";

        System.out.println("Number Type = " + evenOdd);
    }
}