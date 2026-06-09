package D_Methods.Code;

/**
 * ================================================<br>
 * 📚 TOPIC: STATIC METHODS IN JAVA<br>
 * ================================================<br>
 * <br>
 * 📖 Definition:<br>
 * A Static Method is a method that belongs to the class rather than<br>
 * an object of the class.<br>
 * <br>
 * Static methods can be called directly using the class name or from<br>
 * another static method without creating an object.<br>
 * <br>
 * 💡 Syntax:<br>
 * <br>
 * public static void methodName() {<br>
 * &nbsp;&nbsp;&nbsp;&nbsp;// code<br>
 * }<br>
 * <br>
 * ================================================<br>
 */
public class E_Static_Methods {

    public static void main(String[] args) {

        /*
         * -----------------------------------------------<br>
         * 📌 CALLING STATIC METHODS<br>
         * -----------------------------------------------<br>
         * <br>
         * Since all methods below are static, we can call them<br>
         * directly from the static main() method.<br>
         * <br>
         * No object creation is required.<br>
         * -----------------------------------------------<br>
         */
        displayMessage();

        int result = add(10, 20);

        System.out.println("Addition = " + result);

        showStaticFlow();
    }

    /**
     * ================================================<br>
     * 🔹 What is a Static Method?<br>
     * ================================================<br>
     * <br>
     * A method declared using the static keyword is known as a<br>
     * Static Method.<br>
     * <br>
     * Example:<br>
     * <br>
     * public static void displayMessage()<br>
     * <br>
     * Here:<br>
     * <br>
     * public → Access Modifier<br>
     * static → Static Keyword<br>
     * void → Return Type<br>
     * displayMessage → Method Name<br>
     * <br>
     * ================================================<br>
     */
    public static void displayMessage() {

        System.out.println("Welcome to Static Methods");
    }

    /**
     * ================================================<br>
     * 🔹 Why Static Methods are Used?<br>
     * ================================================<br>
     * <br>
     * Static methods are useful when a task does not depend on<br>
     * object-specific data.<br>
     * <br>
     * 🎯 Advantages:<br>
     * <br>
     * ✅ Can be called without creating objects.<br>
     * ✅ Memory efficient for common utility operations.<br>
     * ✅ Easy access throughout the program.<br>
     * ✅ Suitable for helper or utility methods.<br>
     * <br>
     * Examples:<br>
     * <br>
     * Math.max()<br>
     * Math.min()<br>
     * Math.sqrt()<br>
     * <br>
     * These methods are static methods provided by Java.<br>
     * <br>
     * ================================================<br>


     * ================================================<br>
     * 🔹 Why is main() Static?<br>
     * ================================================<br>
     * <br>
     * Program execution starts from the main() method.<br>
     * <br>
     * When JVM starts executing a Java program, no object of the class<br>
     * exists yet.<br>
     * <br>
     * Therefore, JVM must be able to call main() without creating<br>
     * an object.<br>
     * <br>
     * For this reason, main() is declared static.<br>
     * <br>
     * JVM → main() → Program Starts<br>
     * <br>
     * ================================================<br>


     * ================================================<br>
     * 🔹 Static Method Example With Parameters<br>
     * ================================================<br>
     * <br>
     * This method accepts two numbers and returns their sum.<br>
     * <br>
     * Since the method is static, it can be called directly<br>
     * from main().<br>
     * <br>
     * Example:<br>
     * <br>
     * int result = add(10, 20);<br>
     * <br>
     * ================================================<br>
     *
     * @param a First Number
     * @param b Second Number
     * @return Sum of a and b
     */
    public static int add(int a, int b) {

        return a + b;
    }

    /**
     * ================================================<br>
     * 🔹 Static Method Execution Flow<br>
     * ================================================<br>
     * <br>
     * 📖 Flow:<br>
     * <br>
     * Class Loads<br>
     * &nbsp;&nbsp;&nbsp;&nbsp;↓<br>
     * Static Methods Become Available<br>
     * &nbsp;&nbsp;&nbsp;&nbsp;↓<br>
     * JVM Calls main()<br>
     * &nbsp;&nbsp;&nbsp;&nbsp;↓<br>
     * main() Calls Other Static Methods<br>
     * <br>
     * Since static methods belong to the class,<br>
     * object creation is not required.<br>
     * <br>
     * ================================================<br>
     */
    public static void showStaticFlow() {

        System.out.println("Class Loaded");
        System.out.println("Static Methods Available");
        System.out.println("main() Executed");
    }
}

/*
 * ================================================
 * 📌 QUICK REVISION
 * ================================================
 *
 * 🔹 Static Method
 *      → Belongs to the Class
 *
 * 🔹 Object Required?
 *      → No
 *
 * 🔹 Can main() Call Static Methods?
 *      → Yes
 *
 * 🔹 Why is main() Static?
 *      → JVM can call it without creating objects
 *
 * 🔹 Common Examples
 *      → Math.max()
 *      → Math.min()
 *      → Math.sqrt()
 *
 * ================================================
 */