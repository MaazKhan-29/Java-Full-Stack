package D_Methods;

/**
 * ================================================<br>
 * 📚 TOPIC: PARAMETERS, ARGUMENTS AND RETURN TYPE IN JAVA<br>
 * ================================================<br>
 * <br>
 * 🔹 Before Understanding Methods Completely, We Must Understand:<br>
 * <br>
 * ✅ Parameters<br>
 * ✅ Arguments<br>
 * ✅ Return Type<br>
 * ✅ return Keyword<br>
 * <br>
 * These concepts define how data enters and exits a method.<br>
 * <br>
 * ================================================<br>
 */
public class C_Parameters_Arguments_And_Return_Type {

    public static void main(String[] args) {

        /*
         * -----------------------------------------------<br>
         * 📌 PARAMETERS AND ARGUMENTS EXAMPLE<br>
         * -----------------------------------------------<br>
         * <br>
         * Here we are passing values to the method.<br>
         * <br>
         * 10 and 20 are Arguments.<br>
         * <br>
         * These values will be received by parameters a and b.<br>
         * -----------------------------------------------<br>
         */
        addNumbers(10, 20);

        /*
         * -----------------------------------------------<br>
         * 📌 RETURN TYPE EXAMPLE<br>
         * -----------------------------------------------<br>
         * <br>
         * The method calculateSum() returns an integer value.<br>
         * <br>
         * The returned value is stored inside the variable result.<br>
         * -----------------------------------------------<br>
         */
        int result = calculateSum(50, 25);

        System.out.println("Returned Result = " + result);

        /*
         * -----------------------------------------------<br>
         * 📌 STRING RETURN TYPE EXAMPLE<br>
         * -----------------------------------------------<br>
         * <br>
         * The method returns a String value which is stored inside<br>
         * the variable message.<br>
         * -----------------------------------------------<br>
         */
        String message = getCourseName();

        System.out.println(message);
    }

    /**
     * ================================================<br>
     * 🔹 What are Parameters?<br>
     * ================================================<br>
     * <br>
     * Parameters are variables declared inside a method declaration.<br>
     * <br>
     * They act as placeholders that receive values when the method<br>
     * is called.<br>
     * <br>
     * Example:<br>
     * <br>
     * addNumbers(int a, int b)<br>
     * <br>
     * Here:<br>
     * <br>
     * a → Parameter<br>
     * b → Parameter<br>
     * <br>
     * Parameters are also called Formal Parameters.<br>
     * <br>
     * ================================================<br>
     *
     * @param a First Number
     * @param b Second Number
     */
    public static void addNumbers(int a, int b) {

        System.out.println("Addition = " + (a + b));
    }

    /**
     * ================================================<br>
     * 🔹 What are Arguments?<br>
     * ================================================<br>
     * <br>
     * Arguments are actual values passed during a method call.<br>
     * <br>
     * Example:<br>
     * <br>
     * addNumbers(10, 20);<br>
     * <br>
     * Here:<br>
     * <br>
     * 10 → Argument<br>
     * 20 → Argument<br>
     * <br>
     * Arguments are also called Actual Parameters.<br>
     * <br>
     * Flow:<br>
     * <br>
     * Argument 10 → Parameter a<br>
     * Argument 20 → Parameter b<br>
     * <br>
     * ================================================<br>


     * ================================================<br>
     * 🔹 Difference Between Parameters and Arguments<br>
     * ================================================<br>
     * <br>
     * Parameters:<br>
     * &nbsp;&nbsp;&nbsp;&nbsp;Declared in method definition.<br>
     * &nbsp;&nbsp;&nbsp;&nbsp;Act as placeholders.<br>
     * &nbsp;&nbsp;&nbsp;&nbsp;Receive incoming values.<br>
     * <br>
     * Arguments:<br>
     * &nbsp;&nbsp;&nbsp;&nbsp;Passed during method call.<br>
     * &nbsp;&nbsp;&nbsp;&nbsp;Provide actual data.<br>
     * &nbsp;&nbsp;&nbsp;&nbsp;Assigned to parameters.<br>
     * <br>
     * Example:<br>
     * <br>
     * calculateSum(50, 25);<br>
     * <br>
     * 50 and 25 → Arguments<br>
     * a and b → Parameters<br>
     * <br>
     * ================================================<br>


     * ================================================<br>
     * 🔹 What is Return Type?<br>
     * ================================================<br>
     * <br>
     * The Return Type specifies what kind of value a method sends back<br>
     * to the caller after execution.<br>
     * <br>
     * Common Return Types:<br>
     * <br>
     * void &nbsp;&nbsp;&nbsp;&nbsp;→ Returns nothing.<br>
     * int &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;→ Returns integer value.<br>
     * double &nbsp;&nbsp;&nbsp;→ Returns decimal value.<br>
     * boolean → Returns true or false.<br>
     * String &nbsp;&nbsp;&nbsp;→ Returns text value.<br>
     * <br>
     * ================================================<br>


     * ================================================<br>
     * 🔹 return Keyword<br>
     * ================================================<br>
     * <br>
     * The return keyword is used to send a value back to the caller.<br>
     * <br>
     * Once a return statement executes, the method immediately stops<br>
     * and control goes back to the calling statement.<br>
     * <br>
     * Example:<br>
     * <br>
     * return a + b;<br>
     * <br>
     * ================================================<br>
     *
     * @param a First Number
     * @param b Second Number
     * @return Sum of a and b
     */
    public static int calculateSum(int a, int b) {

        return a + b;
    }

    /**
     * ================================================<br>
     * 🔹 String Return Type Example<br>
     * ================================================<br>
     * <br>
     * This method returns a String value.<br>
     * <br>
     * The caller can store the returned value inside a variable<br>
     * or directly print it.<br>
     * <br>
     * Example:<br>
     * <br>
     * String course = getCourseName();<br>
     * <br>
     * ================================================<br>
     *
     * @return Course Name
     */
    public static String getCourseName() {

        return "Java Programming";
    }
}