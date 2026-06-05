package D_Methods;

/**
 * =================================================================================================<br>
 * 📚 TOPIC: INTRODUCTION TO METHODS IN JAVA<br>
 * =================================================================================================<br>
 * <br>
 * 🔹 What is a Method?<br>
 * A Method is a block of code that performs a specific task.<br>
 * It helps us organize code into reusable units so that the same logic<br>
 * can be executed multiple times without rewriting it.<br>
 * <br>
 * Think of a method as a machine:<br>
 * &nbsp;&nbsp;&nbsp;&nbsp;Input → Processing → Output<br>
 * <br>
 * -------------------------------------------------------------------------------------------------<br>
 * 🎯 Why Methods are Used?<br>
 * -------------------------------------------------------------------------------------------------<br>
 * <br>
 * ✅ Code Reusability<br>
 * &nbsp;&nbsp;&nbsp;&nbsp;Write code once and use it multiple times.<br>
 * <br>
 * ✅ Better Readability<br>
 * &nbsp;&nbsp;&nbsp;&nbsp;Large programs become easier to understand.<br>
 * <br>
 * ✅ Easy Maintenance<br>
 * &nbsp;&nbsp;&nbsp;&nbsp;Changes are required at one location only.<br>
 * <br>
 * ✅ Modularity<br>
 * &nbsp;&nbsp;&nbsp;&nbsp;Programs can be divided into smaller manageable parts.<br>
 * <br>
 * ✅ Reduced Duplication<br>
 * &nbsp;&nbsp;&nbsp;&nbsp;Avoids writing the same code repeatedly.<br>
 * <br>
 * -------------------------------------------------------------------------------------------------<br>
 * 🔄 Method Execution Flow<br>
 * -------------------------------------------------------------------------------------------------<br>
 * <br>
 * main()<br>
 * &nbsp;&nbsp;&nbsp;&nbsp;│<br>
 * &nbsp;&nbsp;&nbsp;&nbsp;▼<br>
 * Method Call<br>
 * &nbsp;&nbsp;&nbsp;&nbsp;│<br>
 * &nbsp;&nbsp;&nbsp;&nbsp;▼<br>
 * Method Executes<br>
 * &nbsp;&nbsp;&nbsp;&nbsp;│<br>
 * &nbsp;&nbsp;&nbsp;&nbsp;▼<br>
 * Result Produced<br>
 * &nbsp;&nbsp;&nbsp;&nbsp;│<br>
 * &nbsp;&nbsp;&nbsp;&nbsp;▼<br>
 * Control Returns Back<br>
 * <br>
 * -------------------------------------------------------------------------------------------------<br>
 * 📝 Real Life Example<br>
 * -------------------------------------------------------------------------------------------------<br>
 * <br>
 * Imagine a Calculator.<br>
 * <br>
 * Addition Operation = Method<br>
 * Subtraction Operation = Method<br>
 * Multiplication Operation = Method<br>
 * Division Operation = Method<br>
 * <br>
 * Whenever required, we simply call the desired operation.<br>
 * <br>
 * =================================================================================================<br>
 */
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
