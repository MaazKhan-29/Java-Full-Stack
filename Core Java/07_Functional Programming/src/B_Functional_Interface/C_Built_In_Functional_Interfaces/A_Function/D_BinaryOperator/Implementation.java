package B_Functional_Interface.C_Built_In_Functional_Interfaces.A_Function.D_BinaryOperator;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.function.BinaryOperator;
import java.util.function.BiFunction;
import java.util.function.Function;

/**
 * ============================================================================
 * BinaryOperator<T> Implementation
 * ============================================================================
 *
 * Definition:
 * ----------
 * BinaryOperator<T> is a specialization of BiFunction<T, T, T>.
 * It accepts two inputs of the same type and returns one output of the same type.
 *
 * Abstract Method (Inherited):
 * ----------------------------
 * T apply(T t1, T t2);
 *
 * Inherited Method:
 * -----------------
 * andThen()
 *
 * Static Methods:
 * ---------------
 * maxBy()
 * minBy()
 *
 * Characteristics:
 * ----------------
 * ✔ Takes Two Inputs
 * ✔ Returns Same Type
 * ✔ Supports Lambda Expressions
 * ✔ Supports Method References
 * ✔ Commonly Used With Stream.reduce()
 *
 * ============================================================================
 */

public class Implementation {

    public static void main(String[] args) {

        /*
         * ============================================================
         * Example 1 : Addition
         * ============================================================
         */

        BinaryOperator<Integer> add =
                Integer::sum;

        System.out.println("Example 1");

        System.out.println(add.apply(10, 20));



        /*
         * ============================================================
         * Example 2 : Multiplication
         * ============================================================
         */

        BinaryOperator<Integer> multiply =
                (a, b) -> a * b;

        System.out.println("\nExample 2");

        System.out.println(multiply.apply(6, 8));



        /*
         * ============================================================
         * Example 3 : Maximum
         * ============================================================
         */

        BinaryOperator<Integer> maximum =
                Math::max;

        System.out.println("\nExample 3");

        System.out.println(maximum.apply(40, 70));



        /*
         * ============================================================
         * Example 4 : Minimum
         * ============================================================
         */

        BinaryOperator<Integer> minimum =
                Math::min;

        System.out.println("\nExample 4");

        System.out.println(minimum.apply(40, 70));



        /*
         * ============================================================
         * Example 5 : String Concatenation
         * ============================================================
         */

        BinaryOperator<String> fullName =
                (firstName, lastName) ->
                        firstName + " " + lastName;

        System.out.println("\nExample 5");

        System.out.println(fullName.apply("Maaz", "Khan"));



        /*
         * ============================================================
         * Example 6 : Merge Employee
         * ============================================================
         */

        BinaryOperator<Employee> mergeEmployee =
                (emp1, emp2) ->
                        new Employee(
                                emp1.getName(),
                                emp2.getDepartment()
                        );

        Employee employee1 =
                new Employee("Alex", "Developer");

        Employee employee2 =
                new Employee("John", "Team Lead");

        System.out.println("\nExample 6");

        System.out.println(
                mergeEmployee.apply(employee1, employee2)
        );



        /*
         * ============================================================
         * Example 7 : andThen()
         * ============================================================
         */

        Function<Integer, String> resultMessage =
                result -> "Result = " + result;

        BiFunction<Integer, Integer, String> finalResult =
                add.andThen(resultMessage);

        System.out.println("\nExample 7");

        System.out.println(finalResult.apply(15, 25));



        /*
         * ============================================================
         * Example 8 : maxBy()
         * ============================================================
         */

        BinaryOperator<Employee> seniorEmployee =
                BinaryOperator.maxBy(
                        Comparator.comparing(Employee::getSalary)
                );

        Employee employee3 =
                new Employee("Emma", "Developer", 75000);

        Employee employee4 =
                new Employee("David", "Manager", 90000);

        System.out.println("\nExample 8");

        System.out.println(
                seniorEmployee.apply(employee3, employee4)
        );



        /*
         * ============================================================
         * Example 9 : minBy()
         * ============================================================
         */

        BinaryOperator<Employee> juniorEmployee =
                BinaryOperator.minBy(
                        Comparator.comparing(Employee::getSalary)
                );

        System.out.println("\nExample 9");

        System.out.println(
                juniorEmployee.apply(employee3, employee4)
        );



        /*
         * ============================================================
         * Example 10 : Stream API reduce()
         * ============================================================
         */

        List<Integer> numbers =
                Arrays.asList(10, 20, 30, 40, 50);

        int sum = numbers.stream()
                .reduce(0, Integer::sum);

        System.out.println("\nExample 10");

        System.out.println(sum);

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
    private double salary;

    public Employee(String name, String department) {

        this.name = name;
        this.department = department;
    }

    public Employee(String name,
                    String department,
                    double salary) {

        this.name = name;
        this.department = department;
        this.salary = salary;
    }

    public String getName() {

        return name;
    }

    public String getDepartment() {

        return department;
    }

    public double getSalary() {

        return salary;
    }

    @Override
    public String toString() {

        return "Employee{name='" + name +
                "', department='" + department +
                "', salary=" + salary + "}";

    }

}