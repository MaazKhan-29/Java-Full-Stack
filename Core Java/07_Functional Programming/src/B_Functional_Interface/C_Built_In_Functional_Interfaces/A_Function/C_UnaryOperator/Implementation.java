package B_Functional_Interface.C_Built_In_Functional_Interfaces.A_Function.C_UnaryOperator;

import java.util.Arrays;
import java.util.List;
import java.util.function.Function;
import java.util.function.UnaryOperator;

/**
 * ============================================================================
 * UnaryOperator<T> Implementation
 * ============================================================================
 *
 * Definition:
 * ----------
 * UnaryOperator<T> is a specialization of Function<T, T>.
 * It accepts one input and returns one output of the same type.
 *
 * Abstract Method (Inherited):
 * ----------------------------
 * T apply(T t);
 *
 * Inherited Methods:
 * ------------------
 * compose()
 * andThen()
 * identity()
 *
 * Characteristics:
 * ----------------
 * ✔ Takes One Input
 * ✔ Returns Same Type
 * ✔ Used For Transformation
 * ✔ Supports Lambda Expressions
 * ✔ Supports Method References
 * ✔ Supports Function Composition
 *
 * ============================================================================
 */

public class Implementation {

    public static void main(String[] args) {

        /*
         * ============================================================
         * Example 1 : Convert To Uppercase
         * ============================================================
         */

        UnaryOperator<String> upperCase =
                String::toUpperCase;

        System.out.println("Example 1");

        System.out.println(upperCase.apply("java"));



        /*
         * ============================================================
         * Example 2 : Trim Spaces
         * ============================================================
         */

        UnaryOperator<String> trim =
                String::trim;

        System.out.println("\nExample 2");

        System.out.println(trim.apply("   Hello Java   "));



        /*
         * ============================================================
         * Example 3 : Square Number
         * ============================================================
         */

        UnaryOperator<Integer> square =
                number -> number * number;

        System.out.println("\nExample 3");

        System.out.println(square.apply(9));



        /*
         * ============================================================
         * Example 4 : Increase Salary
         * ============================================================
         */

        UnaryOperator<Double> incrementSalary =
                salary -> salary * 1.10;

        System.out.println("\nExample 4");

        System.out.println(incrementSalary.apply(50000.0));



        /*
         * ============================================================
         * Example 5 : Update Employee
         * ============================================================
         */

        UnaryOperator<Employee> promote =
                employee -> {
                    employee.setDepartment("Senior Developer");
                    return employee;
                };

        Employee employee =
                new Employee("Alex", "Developer");

        promote.apply(employee);

        System.out.println("\nExample 5");

        System.out.println(employee);



        /*
         * ============================================================
         * Example 6 : compose()
         * ============================================================
         */

        UnaryOperator<String> addHello =
                value -> value + " Hello";

        UnaryOperator<String> upper =
                String::toUpperCase;

        Function<String, String> composeExample =
                addHello.compose(upper);

        System.out.println("\nExample 6");

        System.out.println(composeExample.apply("java"));



        /*
         * ============================================================
         * Example 7 : andThen()
         * ============================================================
         */

        Function<String, String> andThenExample =
                addHello.andThen(upper);

        System.out.println("\nExample 7");

        System.out.println(andThenExample.apply("java"));



        /*
         * ============================================================
         * Example 8 : identity()
         * ============================================================
         */

        UnaryOperator<String> identity =
                UnaryOperator.identity();

        System.out.println("\nExample 8");

        System.out.println(identity.apply("Java Programming"));



        /*
         * ============================================================
         * Example 9 : Stream API
         * ============================================================
         */

        List<String> languages =
                Arrays.asList("java", "python", "go");

        System.out.println("\nExample 9");

        languages.stream()
                .map(String::toUpperCase)
                .forEach(System.out::println);



        /*
         * ============================================================
         * Example 10 : Username Normalization
         * ============================================================
         */

        UnaryOperator<String> normalizeUsername =
                username -> username.trim().toLowerCase();

        System.out.println("\nExample 10");

        System.out.println(
                normalizeUsername.apply("   MaAz_KhAn   ")
        );

    }

}

/*
 * ============================================================================
 * Employee Class
 * ============================================================================
 */

class Employee {

    private final String name;
    private String department;

    public Employee(String name, String department) {

        this.name = name;
        this.department = department;

    }

    public void setDepartment(String department) {

        this.department = department;

    }

    @Override
    public String toString() {

        return "Employee{name='" + name +
                "', department='" + department + "'}";

    }

}