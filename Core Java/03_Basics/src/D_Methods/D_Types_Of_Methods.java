package D_Methods;

/**
 * ================================================<br>
 * 📚 TOPIC: TYPES OF METHODS IN JAVA<br>
 * ================================================<br>
 * <br>
 * 📖 Definition:<br>
 * Java Methods can be classified based on two factors:<br>
 * <br>
 * 1️⃣ Parameters (Input)<br>
 * 2️⃣ Return Value (Output)<br>
 * <br>
 * Using these two factors, methods are divided into four types.<br>
 * <br>
 * 🎯 Types of Methods:<br>
 * <br>
 * ✅Method Without Parameters & Without Return Value<br>
 * ✅Method With Parameters & Without Return Value<br>
 * ✅Method Without Parameters & With Return Value<br>
 * ✅Method With Parameters & With Return Value<br>
 * <br>
 * ================================================<br>
 */
public class D_Types_Of_Methods {

    public static void main(String[] args) {

        /*
         * -----------------------------------------------<br>
         * 📌 TYPE 1 DEMONSTRATION<br>
         * Method Without Parameters & Without Return Value<br>
         * -----------------------------------------------<br>
         */
        sayHello();

        /*
         * -----------------------------------------------<br>
         * 📌 TYPE 2 DEMONSTRATION<br>
         * Method With Parameters & Without Return Value<br>
         * -----------------------------------------------<br>
         */
        greetUser("John");
        greetUser("Michael");

        /*
         * -----------------------------------------------<br>
         * 📌 TYPE 3 DEMONSTRATION<br>
         * Method Without Parameters & With Return Value<br>
         * -----------------------------------------------<br>
         */
        String courseName = getCourseName();

        System.out.println(courseName);

        /*
         * -----------------------------------------------<br>
         * 📌 TYPE 4 DEMONSTRATION<br>
         * Method With Parameters & With Return Value<br>
         * -----------------------------------------------<br>
         */
        int result = add(10, 20);

        System.out.println("Addition = " + result);
    }

    /**
     * ================================================<br>
     * 🔹 TYPE 1 : METHOD WITHOUT PARAMETERS<br>
     * 🔹 AND WITHOUT RETURN VALUE<br>
     * ================================================<br>
     * <br>
     * 📖 Description:<br>
     * This type of method does not accept any input and does not return<br>
     * any value back to the caller.<br>
     * <br>
     * The method simply performs a predefined task whenever it is called.<br>
     * <br>
     * 🎯 Characteristics:<br>
     * <br>
     * ✔ Takes No Input<br>
     * ✔ Returns Nothing<br>
     * ✔ Performs a Fixed Task<br>
     * ✔ Simplest Type of Method<br>
     * <br>
     * 💡 Syntax:<br>
     * <br>
     * returnType methodName() {<br>
     * &nbsp;&nbsp;&nbsp;&nbsp;// code<br>
     * }<br>
     * <br>
     * 💡 Example Call:<br>
     * <br>
     * sayHello();<br>
     * <br>
     * ================================================<br>
     */
    public static void sayHello() {

        System.out.println("Hello Student");
        System.out.println("Welcome to Java Methods");
    }

    /**
     * ================================================<br>
     * 🔹 TYPE 2 : METHOD WITH PARAMETERS<br>
     * 🔹 AND WITHOUT RETURN VALUE<br>
     * ================================================<br>
     * <br>
     * 📖 Description:<br>
     * This method accepts input values from the caller but does not<br>
     * return any value after execution.<br>
     * <br>
     * The output of the method can change depending on the values<br>
     * provided by the caller.<br>
     * <br>
     * 🎯 Characteristics:<br>
     * <br>
     * ✔ Takes Input<br>
     * ✔ Returns Nothing<br>
     * ✔ Output Depends on Input<br>
     * ✔ Useful for Processing User Data<br>
     * <br>
     * 💡 Syntax:<br>
     * <br>
     * returnType methodName(parameterList) {<br>
     * &nbsp;&nbsp;&nbsp;&nbsp;// code<br>
     * }<br>
     * <br>
     * 💡 Example Call:<br>
     * <br>
     * greetUser("John");<br>
     * <br>
     * ================================================<br>
     *
     * @param name Name of the User
     */
    public static void greetUser(String name) {

        System.out.println("Hello " + name);
    }

    /**
     * ================================================<br>
     * 🔹 TYPE 3 : METHOD WITHOUT PARAMETERS<br>
     * 🔹 AND WITH RETURN VALUE<br>
     * ================================================<br>
     * <br>
     * 📖 Description:<br>
     * This method does not take any input but returns a value<br>
     * after completing its execution.<br>
     * <br>
     * The caller can store the returned value inside a variable<br>
     * or use it directly.<br>
     * <br>
     * 🎯 Characteristics:<br>
     * <br>
     * ✔ Takes No Input<br>
     * ✔ Returns a Value<br>
     * ✔ Caller Can Store Returned Value<br>
     * ✔ Useful When Output is Fixed<br>
     * <br>
     * 💡 Example Call:<br>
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

    /**
     * ================================================<br>
     * 🔹 TYPE 4 : METHOD WITH PARAMETERS<br>
     * 🔹 AND WITH RETURN VALUE<br>
     * ================================================<br>
     * <br>
     * 📖 Description:<br>
     * This method accepts input values and returns a result<br>
     * after processing those values.<br>
     * <br>
     * This is the most commonly used type of method in real-world<br>
     * Java applications.<br>
     * <br>
     * 🎯 Characteristics:<br>
     * <br>
     * ✔ Takes Input<br>
     * ✔ Returns a Value<br>
     * ✔ Flexible and Reusable<br>
     * ✔ Most Common Method Type<br>
     * <br>
     * 💡 Example Call:<br>
     * <br>
     * int result = add(10, 20);<br>
     * <br>
     * 🔄 Flow:<br>
     * <br>
     * Argument 10 → Parameter a<br>
     * Argument 20 → Parameter b<br>
     * <br>
     * Processing:<br>
     * <br>
     * return a + b;<br>
     * <br>
     * Returned Value:<br>
     * <br>
     * 30<br>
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
}

/*
 * ================================================
 * 📌 QUICK REVISION
 * ================================================
 *
 * 1️⃣ No Parameters + No Return
 *      sayHello();
 *
 * 2️⃣ Parameters + No Return
 *      greetUser("John");
 *
 * 3️⃣ No Parameters + Return
 *      getCourseName();
 *
 * 4️⃣ Parameters + Return
 *      add(10, 20);
 *
 * ================================================
 */
