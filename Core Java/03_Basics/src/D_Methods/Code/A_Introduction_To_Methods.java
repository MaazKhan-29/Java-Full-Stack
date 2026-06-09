package D_Methods.Code;


public class A_Introduction_To_Methods {

    public static void main(String[] args) {

        /*
         * =========================================================================================<br>
         * 📌 Method Call Example<br>
         * =========================================================================================<br>
         * <br>
         * The following statement calls the greet() method.<br>
         * Once called, program execution jumps to the method definition,<br>
         * executes the statements inside it, and returns back here.<br>
         * =========================================================================================<br>
         */
        greet();
    }

    /**
     * =============================================================================================<br>
     * 🔹 Method Name : greet<br>
     * 🔹 Return Type : void<br>
     * 🔹 Parameters  : None<br>
     * <br>
     * Purpose:<br>
     * Prints a welcome message on the console.<br>
     * <br>
     * This is one of the simplest examples of a Java method.<br>
     * It performs a predefined task whenever called.<br>
     * <br>
     * Method Signature:<br>
     * private static void greet()<br>
     * <br>
     * =============================================================================================<br>
     */
    private static void greet() {

        System.out.println("Welcome to Java Methods");
    }
}
