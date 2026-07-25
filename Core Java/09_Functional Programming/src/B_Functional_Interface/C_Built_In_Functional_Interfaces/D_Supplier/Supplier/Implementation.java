package B_Functional_Interface.C_Built_In_Functional_Interfaces.D_Supplier.Supplier;

import java.time.LocalDateTime;
import java.util.Random;
import java.util.function.Supplier;

/**
 * ============================================================================
 * Supplier<T> Implementation
 * ============================================================================
 *
 * Definition:
 * ----------
 * Supplier<T> is a Built-in Functional Interface that supplies (provides)
 * a value without taking any input.
 *
 * Abstract Method:
 * ----------------
 * T get();
 *
 * Characteristics:
 * ----------------
 * ✔ Takes No Input
 * ✔ Returns One Value
 * ✔ Can Be Implemented Using Lambda Expressions
 * ✔ Supports Method References
 * ✔ Commonly Used For Lazy Initialization
 *
 * ============================================================================
 */

public class Implementation {

    public static void main(String[] args) {

        /*
         * ============================================================
         * Example 1 : Returning a Constant Value
         * ============================================================
         */

        Supplier<String> greeting = () -> "Hello Java";

        System.out.println("Example 1");
        System.out.println(greeting.get());



        /*
         * ============================================================
         * Example 2 : Returning a Number
         * ============================================================
         */

        Supplier<Integer> luckyNumber = () -> 7;

        System.out.println("\nExample 2");
        System.out.println(luckyNumber.get());



        /*
         * ============================================================
         * Example 3 : Generate Random Number
         * ============================================================
         */

        Random random = new Random();

        Supplier<Integer> randomNumber =
                () -> random.nextInt(100);

        System.out.println("\nExample 3");

        System.out.println(randomNumber.get());
        System.out.println(randomNumber.get());
        System.out.println(randomNumber.get());



        /*
         * ============================================================
         * Example 4 : Current Date and Time
         * ============================================================
         */

        Supplier<LocalDateTime> currentTime =
                () -> LocalDateTime.now();

        System.out.println("\nExample 4");

        System.out.println(currentTime.get());



        /*
         * ============================================================
         * Example 5 : Creating an Object
         * ============================================================
         */

        Supplier<Student> studentSupplier =
                () -> new Student(101, "Maaz");

        Student student = studentSupplier.get();

        System.out.println("\nExample 5");

        System.out.println(student);



        /*
         * ============================================================
         * Example 6 : Default Value
         * ============================================================
         */

        Supplier<String> defaultCountry =
                () -> "India";

        System.out.println("\nExample 6");

        System.out.println(defaultCountry.get());



        /*
         * ============================================================
         * Example 7 : Method Reference
         * ============================================================
         */

        Supplier<Double> randomValue = Math::random;

        System.out.println("\nExample 7");

        System.out.println(randomValue.get());



        /*
         * ============================================================
         * Example 8 : Object Constructor Reference
         * ============================================================
         */

        Supplier<StringBuilder> builder =
                StringBuilder::new;

        StringBuilder sb = builder.get();

        sb.append("Java");

        System.out.println("\nExample 8");

        System.out.println(sb);



        /*
         * ============================================================
         * Example 9 : Lazy Object Creation
         * ============================================================
         */

        Supplier<DatabaseConnection> connection =
                DatabaseConnection::new;

        System.out.println("\nExample 9");

        DatabaseConnection db = connection.get();

        db.connect();

    }
}

/*
 * ============================================================================
 * Student Class
 * ============================================================================
 */

class Student {

    private int id;
    private String name;

    public Student(int id, String name) {

        this.id = id;
        this.name = name;

    }

    @Override
    public String toString() {

        return "Student{id=" + id +
                ", name='" + name + "'}";

    }

}

/*
 * ============================================================================
 * DatabaseConnection Class
 * ============================================================================
 */

class DatabaseConnection {

    public DatabaseConnection() {

        System.out.println("Database Object Created");

    }

    public void connect() {

        System.out.println("Connected Successfully");

    }

}