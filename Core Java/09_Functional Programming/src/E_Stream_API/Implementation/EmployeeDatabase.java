package E_Stream_API.Implementation;

import java.util.List;

public class EmployeeDatabase {

    public static List<Employee> getEmployees() {

        return List.of(

                new Employee(101, "Maaz", "IT", 85000, 24, "Male", 3, "Mumbai"),

                new Employee(102, "Ali", "HR", 45000, 28, "Male", 5, "Pune"),

                new Employee(103, "Ahmed", "Finance", 70000, 31, "Male", 8, "Delhi"),

                new Employee(104, "Sara", "Marketing", 62000, 26, "Female", 4, "Mumbai"),

                new Employee(105, "Fatima", "IT", 95000, 30, "Female", 7, "Hyderabad"),

                new Employee(106, "Ayaan", "Sales", 55000, 27, "Male", 5, "Bangalore"),

                new Employee(107, "Zoya", "HR", 48000, 25, "Female", 2, "Mumbai"),

                new Employee(108, "Rahul", "Finance", 82000, 35, "Male", 10, "Pune"),

                new Employee(109, "Priya", "Marketing", 67000, 29, "Female", 6, "Delhi"),

                new Employee(110, "Arjun", "IT", 105000, 33, "Male", 9, "Bangalore"),

                new Employee(111, "Sneha", "Sales", 52000, 24, "Female", 3, "Mumbai"),

                new Employee(112, "Vikram", "Finance", 91000, 38, "Male", 12, "Hyderabad"),

                new Employee(113, "Ali", "IT", 78000, 27, "Male", 5, "Pune"),

                new Employee(114, "Aisha", "Marketing", 61000, 26, "Female", 4, "Delhi"),

                new Employee(115, "Rohan", "Sales", 59000, 30, "Male", 7, "Mumbai"),

                new Employee(116, "Neha", "HR", 50000, 29, "Female", 6, "Bangalore"),

                new Employee(117, "Imran", "IT", 88000, 32, "Male", 8, "Hyderabad"),

                new Employee(118, "Kiran", "Finance", 73000, 28, "Female", 5, "Mumbai"),

                new Employee(119, "Sara", "Sales", 56000, 25, "Female", 3, "Pune"),

                new Employee(120, "Omar", "Marketing", 69000, 31, "Male", 7, "Delhi")

        );

    }

}
