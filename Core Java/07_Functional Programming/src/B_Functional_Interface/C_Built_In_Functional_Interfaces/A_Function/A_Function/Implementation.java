package B_Functional_Interface.C_Built_In_Functional_Interfaces.A_Function.A_Function;

import java.util.Arrays;
import java.util.List;
import java.util.function.Function;

/**
 * ============================================================================
 * Function<T, R> Implementation
 * ============================================================================
 *
 * Definition:
 * ----------
 * Function<T, R> is a Built-in Functional Interface that accepts one input
 * and returns one output.
 *
 * Abstract Method:
 * ----------------
 * R apply(T t);
 *
 * Default Methods:
 * ----------------
 * Function<T, V> andThen(Function<? super R, ? extends V> after);
 * Function<V, R> compose(Function<? super V, ? extends T> before);
 *
 * Static Method:
 * --------------
 * Function.identity();
 *
 * Characteristics:
 * ----------------
 * ✔ Takes One Input
 * ✔ Returns One Output
 * ✔ Used For Data Transformation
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
         * Example 1 : String -> Length
         * ============================================================
         */

        Function<String, Integer> length =
                String::length;

        System.out.println("Example 1");

        System.out.println(length.apply("Java"));



        /*
         * ============================================================
         * Example 2 : Integer -> Square
         * ============================================================
         */

        Function<Integer, Integer> square =
                number -> number * number;

        System.out.println("\nExample 2");

        System.out.println(square.apply(8));



        /*
         * ============================================================
         * Example 3 : Student -> Name
         * ============================================================
         */

        Function<Student, String> studentName =
                Student::getName;

        Student student = new Student("Alex", 22);

        System.out.println("\nExample 3");

        System.out.println(studentName.apply(student));



        /*
         * ============================================================
         * Example 4 : Method Reference
         * ============================================================
         */

        Function<String, String> upperCase =
                String::toUpperCase;

        System.out.println("\nExample 4");

        System.out.println(upperCase.apply("java"));



        /*
         * ============================================================
         * Example 5 : andThen()
         * ============================================================
         */

        Function<String, String> trim =
                String::trim;

        Function<String, String> upper =
                String::toUpperCase;

        Function<String, String> trimThenUpper =
                trim.andThen(upper);

        System.out.println("\nExample 5");

        System.out.println(trimThenUpper.apply("   java   "));



        /*
         * ============================================================
         * Example 6 : compose()
         * ============================================================
         */

        Function<String, String> upperThenTrim =
                trim.compose(upper);

        System.out.println("\nExample 6");

        System.out.println(upperThenTrim.apply("   java   "));



        /*
         * ============================================================
         * Example 7 : identity()
         * ============================================================
         */

        Function<String, String> identity =
                Function.identity();

        System.out.println("\nExample 7");

        System.out.println(identity.apply("Java"));



        /*
         * ============================================================
         * Example 8 : Stream API map()
         * ============================================================
         */

        List<String> languages =
                Arrays.asList("java", "python", "go");

        System.out.println("\nExample 8");

        languages.stream()
                .map(String::toUpperCase)
                .forEach(System.out::println);



        /*
         * ============================================================
         * Example 9 : Employee -> EmployeeDTO
         * ============================================================
         */

        Function<Employee, EmployeeDTO> mapper =
                employee -> new EmployeeDTO(
                        employee.getName(),
                        employee.getDepartment()
                );

        Employee employee =
                new Employee("John", "IT");

        EmployeeDTO dto = mapper.apply(employee);

        System.out.println("\nExample 9");

        System.out.println(dto);



        /*
         * ============================================================
         * Example 10 : Celsius -> Fahrenheit
         * ============================================================
         */

        Function<Double, Double> celsiusToFahrenheit =
                celsius -> (celsius * 9 / 5) + 32;

        System.out.println("\nExample 10");

        System.out.println(celsiusToFahrenheit.apply(30.0));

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

    public String getName() {

        return name;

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