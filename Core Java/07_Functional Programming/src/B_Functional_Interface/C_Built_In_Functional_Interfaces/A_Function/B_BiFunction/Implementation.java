package B_Functional_Interface.C_Built_In_Functional_Interfaces.A_Function.B_BiFunction;

import java.util.function.BiFunction;
import java.util.function.Function;

/**
 * ============================================================================
 * BiFunction<T, U, R> Implementation
 * ============================================================================
 *
 * Definition:
 * ----------
 * BiFunction<T, U, R> is a Built-in Functional Interface that accepts two
 * input values and returns one output value.
 *
 * Abstract Method:
 * ----------------
 * R apply(T t, U u);
 *
 * Default Method:
 * ---------------
 * <V> BiFunction<T, U, V> andThen(Function<? super R, ? extends V> after);
 *
 * Characteristics:
 * ----------------
 * ✔ Takes Two Inputs
 * ✔ Returns One Output
 * ✔ Used For Data Transformation
 * ✔ Supports Lambda Expressions
 * ✔ Supports Method References
 * ✔ Supports Result Transformation Using andThen()
 *
 * ============================================================================
 */

public class Implementation {

    public static void main(String[] args) {

        /*
         * ============================================================
         * Example 1 : Add Two Numbers
         * ============================================================
         */

        BiFunction<Integer, Integer, Integer> add =
                Integer::sum;

        System.out.println("Example 1");

        System.out.println(add.apply(10, 20));



        /*
         * ============================================================
         * Example 2 : Find Maximum
         * ============================================================
         */

        BiFunction<Integer, Integer, Integer> maximum =
                Math::max;

        System.out.println("\nExample 2");

        System.out.println(maximum.apply(45, 18));



        /*
         * ============================================================
         * Example 3 : Join Two Strings
         * ============================================================
         */

        BiFunction<String, String, String> fullName =
                (firstName, lastName) -> firstName + " " + lastName;

        System.out.println("\nExample 3");

        System.out.println(fullName.apply("Maaz", "Khan"));



        /*
         * ============================================================
         * Example 4 : Create Student Object
         * ============================================================
         */

        BiFunction<String, Integer, Student> studentCreator =
                Student::new;

        Student student = studentCreator.apply("Alex", 22);

        System.out.println("\nExample 4");

        System.out.println(student);



        /*
         * ============================================================
         * Example 5 : Employee -> EmployeeDTO
         * ============================================================
         */

        BiFunction<String, String, Employee> employeeCreator =
                Employee::new;

        Employee employee =
                employeeCreator.apply("John", "IT");

        EmployeeDTO dto = new EmployeeDTO(
                employee.getName(),
                employee.getDepartment()
        );

        System.out.println("\nExample 5");

        System.out.println(dto);



        /*
         * ============================================================
         * Example 6 : Calculate Discount
         * ============================================================
         */

        BiFunction<Double, Double, Double> discount =
                (price, percentage) ->
                        price - (price * percentage / 100);

        System.out.println("\nExample 6");

        System.out.println(discount.apply(5000.0, 15.0));



        /*
         * ============================================================
         * Example 7 : Calculate Total Salary
         * ============================================================
         */

        BiFunction<Double, Double, Double> totalSalary =
                (basicSalary, bonus) ->
                        basicSalary + bonus;

        System.out.println("\nExample 7");

        System.out.println(totalSalary.apply(50000.0, 8000.0));



        /*
         * ============================================================
         * Example 8 : andThen()
         * ============================================================
         */

        BiFunction<Integer, Integer, Integer> multiply =
                (a, b) -> a * b;

        Function<Integer, String> message =
                result -> "Final Result = " + result;

        BiFunction<Integer, Integer, String> finalResult =
                multiply.andThen(message);

        System.out.println("\nExample 8");

        System.out.println(finalResult.apply(12, 5));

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

    @Override
    public String toString() {

        return "Student{name='" + name +
                "', age=" + age + "}";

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

    public String getName() {

        return name;

    }

    public String getDepartment() {

        return department;

    }

}

/*
 * ============================================================================
 * EmployeeDTO Class
 * ============================================================================
 */

class EmployeeDTO {

    private final String name;
    private final String department;

    public EmployeeDTO(String name, String department) {

        this.name = name;
        this.department = department;

    }

    @Override
    public String toString() {

        return "EmployeeDTO{name='" + name +
                "', department='" + department + "'}";

    }

}