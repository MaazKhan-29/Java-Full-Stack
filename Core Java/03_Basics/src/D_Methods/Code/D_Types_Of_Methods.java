package D_Methods.Code;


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


    public static void sayHello() {

        System.out.println("Hello Student");
        System.out.println("Welcome to Java Methods");
    }


    public static void greetUser(String name) {

        System.out.println("Hello " + name);
    }


    public static String getCourseName() {

        return "Java Programming";
    }


    public static int add(int a, int b) {

        return a + b;
    }
}

