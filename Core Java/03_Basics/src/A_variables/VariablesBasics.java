package A_variables;

/**
 * This program demonstrates the concept of Variables in Java.<br><br>
 *
 * Variables are named memory locations used to store data that can be
 * accessed and modified during program execution.<br><br>
 *
 * Explanation:<br><br>
 *
 * 1) Variable Declaration<br>
 * &nbsp;&nbsp;&nbsp;&nbsp;- A variable must be declared before it can be used.<br>
 * &nbsp;&nbsp;&nbsp;&nbsp;- Declaration specifies the data type and variable name.<br>
 * &nbsp;&nbsp;&nbsp;&nbsp;- Examples:<br>
 * &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;int a;<br>
 * &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;String name;<br><br>
 *
 * 2) Variable Initialization<br>
 * &nbsp;&nbsp;&nbsp;&nbsp;- Initialization means assigning a value to a variable.<br>
 * &nbsp;&nbsp;&nbsp;&nbsp;- Examples:<br>
 * &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;a = 10;<br>
 * &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;name = "Java";<br><br>
 *
 * 3) Declaration and Initialization Together<br>
 * &nbsp;&nbsp;&nbsp;&nbsp;- A variable can be declared and initialized in a single statement.<br>
 * &nbsp;&nbsp;&nbsp;&nbsp;- Example:<br>
 * &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;int age = 20;<br><br>
 *
 * 4) String Templates (Preview Feature)<br>
 * &nbsp;&nbsp;&nbsp;&nbsp;- String Templates provide a cleaner and more readable way
 * to embed variables directly inside strings.<br>
 * &nbsp;&nbsp;&nbsp;&nbsp;- Variables are inserted using the \{variableName} syntax.<br>
 * &nbsp;&nbsp;&nbsp;&nbsp;- Example:<br>
 * &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;STR."Hello, \{name}. You are \{age} years old."<br><br>
 *
 * 5) Traditional String Concatenation<br>
 * &nbsp;&nbsp;&nbsp;&nbsp;- Strings can also be combined using the '+' operator.<br>
 * &nbsp;&nbsp;&nbsp;&nbsp;- Example:<br>
 * &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;"Hello, " + name + ". You are " + age + " years old."<br><br>
 *
 * 6) Updating Variable Values<br>
 * &nbsp;&nbsp;&nbsp;&nbsp;- The value of a variable can be changed during program execution.<br>
 * &nbsp;&nbsp;&nbsp;&nbsp;- Example:<br>
 * &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;name = "Faisal";<br>
 * &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;age = 25;<br><br>
 *
 * 7) Constants<br>
 * &nbsp;&nbsp;&nbsp;&nbsp;- The 'final' keyword is used to create constants.<br>
 * &nbsp;&nbsp;&nbsp;&nbsp;- Once initialized, a constant value cannot be changed.<br>
 * &nbsp;&nbsp;&nbsp;&nbsp;- Example:<br>
 * &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;final int CONSTANT_VALUE = 3;<br><br>
 *
 * 8) Program Output<br>
 * &nbsp;&nbsp;&nbsp;&nbsp;- The program displays information using variables,
 * String Templates, and String Concatenation.<br>
 * &nbsp;&nbsp;&nbsp;&nbsp;- It also demonstrates the use of constants in Java.<br><br>
 *
 * Key Concepts Covered:<br>
 * &nbsp;&nbsp;&nbsp;&nbsp;- Variables<br>
 * &nbsp;&nbsp;&nbsp;&nbsp;- Data Types<br>
 * &nbsp;&nbsp;&nbsp;&nbsp;- Declaration and Initialization<br>
 * &nbsp;&nbsp;&nbsp;&nbsp;- String Templates<br>
 * &nbsp;&nbsp;&nbsp;&nbsp;- String Concatenation<br>
 * &nbsp;&nbsp;&nbsp;&nbsp;- Constants (final keyword)
 */

public class VariablesBasics {

    public static void main(String[] args) {

        // Variable Declaration
        int a;
        String name;

        // Variable Initialization
        a = 10;
        name = "Java";

        // Declaration + Initialization
        int age = 20;

        // String Template (Java 21 Preview Feature)
        //System.out.println(STR."Hello, \{name}. You are \{age} years old");

        System.out.println("Hello, " + name + ". You are " + age + " years old");

        // Traditional String Concatenation
        System.out.println("Hello, " + name + ". You are " + age + " years old");

        // Your name, your age, your favourite programming language
        name = "Faisal";
        age = 25;
        String language = "Java";

        System.out.println("Hello, " + name + ". You are " + age + " years old. You love " + language + ".");
//        System.out.println(STR."Hello, \{name}. You are \{age} years old. You love \{language}.");

        // Constants
        final int CONSTANT_VALUE = 3;

        System.out.println("Constant Value = " + CONSTANT_VALUE);
    }
}
