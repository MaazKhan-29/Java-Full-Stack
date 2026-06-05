package D_Methods;

/**
 * =======================================================<br>
 * 📚 TOPIC: METHOD DECLARATION AND SYNTAX IN JAVA<br>
 * =======================================================<br>
 * <br>
 * 🔹 What is Method Declaration?<br>
 * Method Declaration is the process of defining a method by specifying<br>
 * its access modifier, return type, method name, parameters, and body.<br>
 * <br>
 * A method declaration tells the compiler:<br>
 * &nbsp;&nbsp;&nbsp;&nbsp;✔ What the method is called<br>
 * &nbsp;&nbsp;&nbsp;&nbsp;✔ What type of value it returns<br>
 * &nbsp;&nbsp;&nbsp;&nbsp;✔ What inputs it accepts<br>
 * &nbsp;&nbsp;&nbsp;&nbsp;✔ What task it performs<br>
 * <br>
 * -----------------------------------------------------------<br>
 * 🏗 General Syntax of a Method<br>
 * -----------------------------------------------------------<br>
 * <br>
 * access_modifier static return_type methodName(parameters) {<br>
 * &nbsp;&nbsp;&nbsp;&nbsp;// Method Body<br>
 * }<br>
 * <br>
 * Example:<br>
 * <br>
 * public static void displayMessage() {<br>
 * &nbsp;&nbsp;&nbsp;&nbsp;System.out.println("Hello Java");<br>
 * }<br>
 * <br>
 * -------------------------------------------------------------------------------------------------<br>
 * 📝 Components of a Method Declaration<br>
 * -------------------------------------------------------------------------------------------------<br>
 * <br>
 * public static void displayMessage() { }<br>
 * <br>
 * public &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;→ Access Modifier<br>
 * static &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;→ Static Keyword<br>
 * void &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;→ Return Type<br>
 * displayMessage → Method Name<br>
 * () &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;→ Parameter List<br>
 * { } &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;→ Method Body<br>
 * <br>
 * =================================================================================================<br>
 */
public class B_Method_Declaration_And_Syntax {

    public static void main(String[] args) {

        /*
         * ========================================================================<br>
         * 📌 Calling the Method<br>
         * ========================================================================<br>
         * <br>
         * Before a method can execute, it must be called.<br>
         * The following statement invokes the method.<br>
         * ========================================================================<br>
         */
        displayMessage();
    }

    /**
     * ==========================================================<br>
     * 🔹 Access Modifier : public<br>
     * ==========================================================<br>
     * <br>
     * The access modifier controls from where a method can be accessed.<br>
     * <br>
     * Common Access Modifiers:<br>
     * <br>
     * public &nbsp;&nbsp;&nbsp;&nbsp;→ Accessible from anywhere.<br>
     * private &nbsp;&nbsp;&nbsp;→ Accessible only inside the same class.<br>
     * protected → Accessible within package and subclasses.<br>
     * default &nbsp;&nbsp;&nbsp;→ Accessible within the same package.<br>
     * <br>
     * ==========================================================<br>


     * ==========================================================<br>
     * 🔹 Static Keyword : static<br>
     * ==========================================================<br>
     * <br>
     * The static keyword makes the method belong to the class<br>
     * instead of an object.<br>
     * <br>
     * Because displayMessage() is static, we can call it directly<br>
     * from the static main() method.<br>
     * <br>
     * ==========================================================<br>


     * ==========================================================<br>
     * 🔹 Return Type : void<br>
     * ==========================================================<br>
     * <br>
     * The return type specifies what value the method sends back<br>
     * to the caller.<br>
     * <br>
     * Common Return Types:<br>
     * <br>
     * void &nbsp;&nbsp;&nbsp;&nbsp;→ Returns nothing.<br>
     * int &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;→ Returns integer value.<br>
     * double &nbsp;&nbsp;&nbsp;→ Returns decimal value.<br>
     * boolean → Returns true or false.<br>
     * String &nbsp;&nbsp;&nbsp;→ Returns text value.<br>
     * <br>
     * ==========================================================<br>


     * ==========================================================<br>
     * 🔹 Method Name : displayMessage<br>
     * ==========================================================<br>
     * <br>
     * The method name is used to identify and call a method.<br>
     * <br>
     * Naming Rules:<br>
     * <br>
     * ✔ Must start with a letter, '_' or '$'.<br>
     * ✔ Cannot contain spaces.<br>
     * ✔ Should follow camelCase convention.<br>
     * ✔ Name should describe the method's purpose.<br>
     * <br>
     * Examples:<br>
     * <br>
     * calculateSum()<br>
     * printDetails()<br>
     * getName()<br>
     * displayMessage()<br>
     * <br>
     * ==========================================================<br>


     * ==========================================================<br>
     * 🔹 Parameters : ()<br>
     * ==========================================================<br>
     * <br>
     * Parameters represent input values accepted by a method.<br>
     * <br>
     * In this example:<br>
     * <br>
     * displayMessage()<br>
     * <br>
     * No parameters are present.<br>
     * Therefore, the method does not require any input.<br>
     * <br>
     * ==========================================================<br>

     * ==========================================================<br>
     * 🔹 Method Body : { }<br>
     * ==========================================================<br>
     * <br>
     * The method body contains the actual statements that execute<br>
     * when the method is called.<br>
     * <br>
     * Everything written inside the curly braces belongs to the method.<br>
     * <br>
     * ==========================================================<br>

     * ==========================================================<br>
     * 🔹 Complete Method Example<br>
     * ==========================================================<br>
     * <br>
     * Method Signature:<br>
     * public static void displayMessage()<br>
     * <br>
     * Breakdown:<br>
     * <br>
     * public &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;→ Access Modifier<br>
     * static &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;→ Static Keyword<br>
     * void &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;→ Return Type<br>
     * displayMessage → Method Name<br>
     * () &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;→ Parameters<br>
     * { } &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;→ Method Body<br>
     * <br>
     * ==========================================================<br>
     */
    public static void displayMessage() {

        System.out.println("Welcome to Method Declaration in Java");
    }
}
