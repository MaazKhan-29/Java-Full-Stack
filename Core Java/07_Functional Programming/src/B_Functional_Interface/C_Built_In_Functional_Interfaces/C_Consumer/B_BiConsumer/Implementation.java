package B_Functional_Interface.C_Built_In_Functional_Interfaces.C_Consumer.B_BiConsumer;

import java.util.HashMap;
import java.util.Map;
import java.util.function.BiConsumer;

/**
 * ============================================================================
 * BiConsumer<T, U> Implementation
 * ============================================================================
 *
 * Definition:
 * ----------
 * BiConsumer<T, U> is a Built-in Functional Interface that accepts two input
 * values and performs an action without returning any result.
 *
 * Abstract Method:
 * ----------------
 * void accept(T t, U u);
 *
 * Default Method:
 * ---------------
 * BiConsumer<T, U> andThen(BiConsumer<? super T, ? super U> after);
 *
 * Characteristics:
 * ----------------
 * ✔ Takes Two Inputs
 * ✔ Returns Nothing
 * ✔ Performs an Action
 * ✔ Supports Lambda Expressions
 * ✔ Supports Method References
 * ✔ Supports Chaining Using andThen()
 *
 * ============================================================================
 */

public class Implementation {

    public static void main(String[] args) {

        /*
         * ============================================================
         * Example 1 : Print Name and Age
         * ============================================================
         */

        BiConsumer<String, Integer> student =
                (name, age) -> System.out.println(name + " : " + age);

        System.out.println("Example 1");

        student.accept("Alex", 21);



        /*
         * ============================================================
         * Example 2 : Add Two Numbers
         * ============================================================
         */

        BiConsumer<Integer, Integer> addition =
                (a, b) -> System.out.println("Sum = " + (a + b));

        System.out.println("\nExample 2");

        addition.accept(10, 20);



        /*
         * ============================================================
         * Example 3 : Update Student Object
         * ============================================================
         */

        Student student1 = new Student();

        BiConsumer<Student, String> updateName =
                Student::setName;

        updateName.accept(student1, "Maaz");

        System.out.println("\nExample 3");

        System.out.println(student1);



        /*
         * ============================================================
         * Example 4 : Method Reference
         * ============================================================
         */

        BiConsumer<String, String> printer =
                Implementation::printDetails;

        System.out.println("\nExample 4");

        printer.accept("Java", "Backend");



        /*
         * ============================================================
         * Example 5 : Chaining Using andThen()
         * ============================================================
         */

        BiConsumer<String, Integer> first =
                (name, marks) -> System.out.println("Student : " + name);

        BiConsumer<String, Integer> second =
                (name, marks) -> System.out.println("Marks : " + marks);

        BiConsumer<String, Integer> combined =
                first.andThen(second);

        System.out.println("\nExample 5");

        combined.accept("Alex", 95);



        /*
         * ============================================================
         * Example 6 : Processing Map Entries
         * ============================================================
         */

        Map<String, Integer> students = new HashMap<>();

        students.put("Alex", 85);
        students.put("John", 92);
        students.put("Emma", 88);

        System.out.println("\nExample 6");

        students.forEach(
                (name, marks) ->
                        System.out.println(name + " -> " + marks)
        );



        /*
         * ============================================================
         * Example 7 : Logging
         * ============================================================
         */

        BiConsumer<String, String> logger =
                (user, action) ->
                        System.out.println("[LOG] " + user + " : " + action);

        System.out.println("\nExample 7");

        logger.accept("Admin", "Deleted Record");



        /*
         * ============================================================
         * Example 8 : Sending Notification
         * ============================================================
         */

        BiConsumer<User, String> notification =
                (user, message) ->
                        System.out.println(
                                "Notification Sent To "
                                        + user.getName()
                                        + " : "
                                        + message
                        );

        System.out.println("\nExample 8");

        notification.accept(
                new User("Maaz"),
                "Welcome to the Portal"
        );

    }

    /*
     * ============================================================
     * Helper Method
     * ============================================================
     */

    public static void printDetails(String course, String role) {

        System.out.println(course + " - " + role);

    }

}

/*
 * ============================================================================
 * Student Class
 * ============================================================================
 */

class Student {

    private String name;

    public void setName(String name) {

        this.name = name;

    }

    @Override
    public String toString() {

        return "Student{name='" + name + "'}";

    }

}

/*
 * ============================================================================
 * User Class
 * ============================================================================
 */

class User {

    private final String name;

    public User(String name) {

        this.name = name;

    }

    public String getName() {

        return name;

    }

}