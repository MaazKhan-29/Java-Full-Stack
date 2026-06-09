package E_Operators.Code;



public class C_Relational_Operators {

    public static void main(String[] args) {

        int a = 10;
        int b = 5;

        // Equal To
        boolean equal = (a == b);
        System.out.println("Equal To (10 == 5) = " + equal);

        // Not Equal To
        boolean notEqual = (a != b);
        System.out.println("Not Equal To (10 != 5) = " + notEqual);

        // Greater Than
        boolean greaterThan = (a > b);
        System.out.println("Greater Than (10 > 5) = " + greaterThan);

        // Less Than
        boolean lessThan = (a < b);
        System.out.println("Less Than (10 < 5) = " + lessThan);

        // Greater Than or Equal To
        boolean greaterThanEqual = (a >= b);
        System.out.println("Greater Than or Equal To (10 >= 5) = " + greaterThanEqual);

        // Less Than or Equal To
        boolean lessThanEqual = (a <= b);
        System.out.println("Less Than or Equal To (10 <= 5) = " + lessThanEqual);
    }
}