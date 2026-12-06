package B_Functional_Interface.C_Built_In_Functional_Interfaces.C_Consumer.A_Consumer;

import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;

/**
 * ============================================================================
 * Consumer<T> Implementation
 * ============================================================================
 *
 * Definition:
 * ----------
 * Consumer<T> is a Built-in Functional Interface that accepts one input
 * and performs an operation without returning any result.
 *
 * Abstract Method:
 * ----------------
 * void accept(T t);
 *
 * Default Method:
 * ---------------
 * Consumer<T> andThen(Consumer<? super T> after);
 *
 * Characteristics:
 * ----------------
 * ✔ Takes One Input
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
         * Example 1 : Print a Message
         * ============================================================
         */

        Consumer<String> printer =
                message -> System.out.println(message);

        System.out.println("Example 1");

        printer.accept("Hello Java");



        /*
         * ============================================================
         * Example 2 : Print Square of a Number
         * ============================================================
         */

        Consumer<Integer> square =
                number -> System.out.println(number * number);

        System.out.println("\nExample 2");

        square.accept(7);



        /*
         * ============================================================
         * Example 3 : Update an Object
         * ============================================================
         */

        Student student = new Student(101, "Alex");

        Consumer<Student> updateName =
                s -> s.setName("John");

        updateName.accept(student);

        System.out.println("\nExample 3");

        System.out.println(student);



        /*
         * ============================================================
         * Example 4 : Method Reference
         * ============================================================
         */

        Consumer<String> display =
                System.out::println;

        System.out.println("\nExample 4");

        display.accept("Method Reference Example");



        /*
         * ============================================================
         * Example 5 : Chaining Consumers
         * ============================================================
         */

        Consumer<String> lower =
                text -> System.out.println(text.toLowerCase());

        Consumer<String> upper =
                text -> System.out.println(text.toUpperCase());

        Consumer<String> combined =
                lower.andThen(upper);

        System.out.println("\nExample 5");

        combined.accept("Java");



        /*
         * ============================================================
         * Example 6 : Using forEach()
         * ============================================================
         */

        List<String> languages =
                Arrays.asList("Java", "Python", "Go", "Rust");

        System.out.println("\nExample 6");

        languages.forEach(System.out::println);



        /*
         * ============================================================
         * Example 7 : Logging
         * ============================================================
         */

        Consumer<String> logger =
                log -> System.out.println("[LOG] " + log);

        System.out.println("\nExample 7");

        logger.accept("User Logged In");



        /*
         * ============================================================
         * Example 8 : Sending Notification
         * ============================================================
         */

        Consumer<User> notification =
                user -> System.out.println(
                        "Notification Sent To : " + user.getName()
                );

        System.out.println("\nExample 8");

        notification.accept(new User("Maaz"));



        /*
         * ============================================================
         * Example 9 : Stream API
         * ============================================================
         */

        System.out.println("\nExample 9");

        languages.stream()
                .filter(language -> language.length() > 3)
                .forEach(System.out::println);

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

    public void setName(String name) {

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
 * User Class
 * ============================================================================
 */

class User {

    private String name;

    public User(String name) {

        this.name = name;

    }

    public String getName() {

        return name;

    }

}