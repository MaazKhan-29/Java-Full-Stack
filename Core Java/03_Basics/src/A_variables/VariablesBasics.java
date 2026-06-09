package A_variables;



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
