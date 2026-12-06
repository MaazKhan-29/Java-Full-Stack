package B_Functional_Interface.C_Built_In_Functional_Interfaces.B_Predicate.A_Predicate;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.Predicate;

/**
 * ============================================================================
 * Predicate<T> Implementation
 * ============================================================================
 *
 * Definition:
 * ----------
 * Predicate<T> is a Built-in Functional Interface that accepts one input
 * and returns a boolean value.
 *
 * Abstract Method:
 * ----------------
 * boolean test(T t);
 *
 * Default Methods:
 * ----------------
 * Predicate<T> and(Predicate<? super T> other);
 * Predicate<T> or(Predicate<? super T> other);
 * Predicate<T> negate();
 *
 * Static Method:
 * --------------
 * Predicate.isEqual(Object targetRef);
 *
 * Characteristics:
 * ----------------
 * ✔ Takes One Input
 * ✔ Returns boolean
 * ✔ Used For Validation
 * ✔ Used For Filtering
 * ✔ Used With Stream API
 * ✔ Supports Lambda Expressions
 * ✔ Supports Method References
 *
 * ============================================================================
 */

public class Implementation {

    public static void main(String[] args) {

        /*
         * ============================================================
         * Example 1 : Even Number
         * ============================================================
         */

        Predicate<Integer> isEven =
                number -> number % 2 == 0;

        System.out.println("Example 1");

        System.out.println(isEven.test(10));
        System.out.println(isEven.test(15));



        /*
         * ============================================================
         * Example 2 : Eligible To Vote
         * ============================================================
         */

        Predicate<Integer> canVote =
                age -> age >= 18;

        System.out.println("\nExample 2");

        System.out.println(canVote.test(20));
        System.out.println(canVote.test(15));



        /*
         * ============================================================
         * Example 3 : String Validation
         * ============================================================
         */

        Predicate<String> isEmpty =
                String::isEmpty;

        System.out.println("\nExample 3");

        System.out.println(isEmpty.test(""));
        System.out.println(isEmpty.test("Java"));



        /*
         * ============================================================
         * Example 4 : Object Validation
         * ============================================================
         */

        Predicate<Student> isAdult =
                student -> student.getAge() >= 18;

        System.out.println("\nExample 4");

        System.out.println(isAdult.test(new Student("Alex", 22)));
        System.out.println(isAdult.test(new Student("John", 15)));



        /*
         * ============================================================
         * Example 5 : and()
         * ============================================================
         */

        Predicate<Integer> positive =
                number -> number > 0;

        Predicate<Integer> even =
                number -> number % 2 == 0;

        Predicate<Integer> positiveAndEven =
                positive.and(even);

        System.out.println("\nExample 5");

        System.out.println(positiveAndEven.test(20));
        System.out.println(positiveAndEven.test(-20));
        System.out.println(positiveAndEven.test(11));



        /*
         * ============================================================
         * Example 6 : or()
         * ============================================================
         */

        Predicate<Integer> zero =
                number -> number == 0;

        Predicate<Integer> positiveOrZero =
                positive.or(zero);

        System.out.println("\nExample 6");

        System.out.println(positiveOrZero.test(0));
        System.out.println(positiveOrZero.test(10));
        System.out.println(positiveOrZero.test(-5));



        /*
         * ============================================================
         * Example 7 : negate()
         * ============================================================
         */

        Predicate<Integer> odd =
                even.negate();

        System.out.println("\nExample 7");

        System.out.println(odd.test(9));
        System.out.println(odd.test(20));



        /*
         * ============================================================
         * Example 8 : isEqual()
         * ============================================================
         */

        Predicate<String> javaLanguage =
                Predicate.isEqual("Java");

        System.out.println("\nExample 8");

        System.out.println(javaLanguage.test("Java"));
        System.out.println(javaLanguage.test("Python"));



        /*
         * ============================================================
         * Example 9 : removeIf()
         * ============================================================
         */

        List<Integer> numbers =
                new ArrayList<>(Arrays.asList(10, 15, 20, 25, 30));

        numbers.removeIf(isEven);

        System.out.println("\nExample 9");

        System.out.println(numbers);



        /*
         * ============================================================
         * Example 10 : Stream API filter()
         * ============================================================
         */

        List<String> languages =
                Arrays.asList("Java", "Go", "Python", "Rust");

        System.out.println("\nExample 10");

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

    private final String name;
    private final int age;

    public Student(String name, int age) {

        this.name = name;
        this.age = age;

    }

    public int getAge() {

        return age;

    }

    @Override
    public String toString() {

        return "Student{name='" + name +
                "', age=" + age + "}";

    }

}