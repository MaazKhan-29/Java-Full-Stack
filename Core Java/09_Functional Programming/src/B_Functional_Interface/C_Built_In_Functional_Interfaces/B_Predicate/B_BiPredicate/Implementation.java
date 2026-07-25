package B_Functional_Interface.C_Built_In_Functional_Interfaces.B_Predicate.B_BiPredicate;

import java.util.function.BiPredicate;

/**
 * ============================================================================
 * BiPredicate<T, U> Implementation
 * ============================================================================
 *
 * Definition:
 * ----------
 * BiPredicate<T, U> is a Built-in Functional Interface that accepts two input
 * values and returns a boolean result.
 *
 * Abstract Method:
 * ----------------
 * boolean test(T t, U u);
 *
 * Default Methods:
 * ----------------
 * BiPredicate<T, U> and(BiPredicate<? super T, ? super U> other);
 * BiPredicate<T, U> or(BiPredicate<? super T, ? super U> other);
 * BiPredicate<T, U> negate();
 *
 * Characteristics:
 * ----------------
 * ✔ Takes Two Inputs
 * ✔ Returns boolean
 * ✔ Used For Validation
 * ✔ Used For Comparison
 * ✔ Supports Lambda Expressions
 * ✔ Supports Method References
 *
 * ============================================================================
 */

public class Implementation {

    public static void main(String[] args) {

        /*
         * ============================================================
         * Example 1 : Compare Two Numbers
         * ============================================================
         */

        BiPredicate<Integer, Integer> isGreater =
                (a, b) -> a > b;

        System.out.println("Example 1");

        System.out.println(isGreater.test(20, 10));
        System.out.println(isGreater.test(10, 20));



        /*
         * ============================================================
         * Example 2 : Password Confirmation
         * ============================================================
         */

        BiPredicate<String, String> passwordMatches =
                String::equals;

        System.out.println("\nExample 2");

        System.out.println(passwordMatches.test("java123", "java123"));
        System.out.println(passwordMatches.test("java123", "python123"));



        /*
         * ============================================================
         * Example 3 : Student Eligibility
         * ============================================================
         */

        BiPredicate<Student, Integer> isEligible =
                (student, minimumMarks) ->
                        student.getMarks() >= minimumMarks;

        System.out.println("\nExample 3");

        Student alex = new Student("Alex", 82);

        System.out.println(isEligible.test(alex, 75));
        System.out.println(isEligible.test(alex, 90));



        /*
         * ============================================================
         * Example 4 : Object Comparison
         * ============================================================
         */

        BiPredicate<Employee, Employee> sameDepartment =
                (emp1, emp2) ->
                        emp1.getDepartment().equals(emp2.getDepartment());

        System.out.println("\nExample 4");

        Employee e1 = new Employee("John", "IT");
        Employee e2 = new Employee("Emma", "IT");
        Employee e3 = new Employee("David", "HR");

        System.out.println(sameDepartment.test(e1, e2));
        System.out.println(sameDepartment.test(e1, e3));



        /*
         * ============================================================
         * Example 5 : and()
         * ============================================================
         */

        BiPredicate<Integer, Integer> positiveNumbers =
                (a, b) -> a > 0 && b > 0;

        BiPredicate<Integer, Integer> firstGreater =
                (a, b) -> a > b;

        BiPredicate<Integer, Integer> positiveAndGreater =
                positiveNumbers.and(firstGreater);

        System.out.println("\nExample 5");

        System.out.println(positiveAndGreater.test(20, 10));
        System.out.println(positiveAndGreater.test(-20, 10));
        System.out.println(positiveAndGreater.test(5, 10));



        /*
         * ============================================================
         * Example 6 : or()
         * ============================================================
         */

        BiPredicate<Integer, Integer> equalNumbers =
                Integer::equals;

        BiPredicate<Integer, Integer> greaterOrEqual =
                firstGreater.or(equalNumbers);

        System.out.println("\nExample 6");

        System.out.println(greaterOrEqual.test(20, 10));
        System.out.println(greaterOrEqual.test(10, 10));
        System.out.println(greaterOrEqual.test(5, 10));



        /*
         * ============================================================
         * Example 7 : negate()
         * ============================================================
         */

        BiPredicate<String, String> passwordsDifferent =
                passwordMatches.negate();

        System.out.println("\nExample 7");

        System.out.println(passwordsDifferent.test("java", "python"));
        System.out.println(passwordsDifferent.test("java", "java"));



        /*
         * ============================================================
         * Example 8 : Username Validation
         * ============================================================
         */

        BiPredicate<String, String> login =
                (username, password) ->
                        username.equals("admin")
                                && password.equals("1234");

        System.out.println("\nExample 8");

        System.out.println(login.test("admin", "1234"));
        System.out.println(login.test("guest", "1234"));

    }

}

/*
 * ============================================================================
 * Student Class
 * ============================================================================
 */

class Student {

    private final String name;
    private final int marks;

    public Student(String name, int marks) {

        this.name = name;
        this.marks = marks;

    }

    public int getMarks() {

        return marks;

    }

}

/*
 * ============================================================================
 * Employee Class
 * ============================================================================
 */

class Employee {

    private final String name;
    private final String department;

    public Employee(String name, String department) {

        this.name = name;
        this.department = department;

    }

    public String getDepartment() {

        return department;

    }

}