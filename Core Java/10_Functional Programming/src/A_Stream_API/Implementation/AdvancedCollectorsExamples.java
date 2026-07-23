package A_Stream_API.Implementation;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class AdvancedCollectorsExamples {

    public static void main(String[] args) {

        List<Employee> employees = EmployeeDatabase.getEmployees();

        /*
        =========================================================
                groupingBy() + counting()
        =========================================================
         */

        System.out.println("Employees Count Department Wise\n");

        Map<String, Long> employeeCount =
                employees.stream()
                        .collect(Collectors.groupingBy(
                                Employee::getDepartment,
                                Collectors.counting()
                        ));

        employeeCount.forEach((department, count) ->
                System.out.println(department + " -> " + count));

        /*
        =========================================================
                groupingBy() + averagingDouble()
        =========================================================
         */

        System.out.println("\nAverage Salary Department Wise\n");

        Map<String, Double> averageSalary =
                employees.stream()
                        .collect(Collectors.groupingBy(
                                Employee::getDepartment,
                                Collectors.averagingDouble(Employee::getSalary)
                        ));

        averageSalary.forEach((department, salary) ->
                System.out.println(department + " -> " + salary));

        /*
        =========================================================
                groupingBy() + summingDouble()
        =========================================================
         */

        System.out.println("\nTotal Salary Department Wise\n");

        Map<String, Double> totalSalary =
                employees.stream()
                        .collect(Collectors.groupingBy(
                                Employee::getDepartment,
                                Collectors.summingDouble(Employee::getSalary)
                        ));

        totalSalary.forEach((department, salary) ->
                System.out.println(department + " -> " + salary));

        /*
        =========================================================
                groupingBy() + mapping()
        =========================================================
         */

        System.out.println("\nEmployee Names Department Wise\n");

        Map<String, List<String>> employeeNames =
                employees.stream()
                        .collect(Collectors.groupingBy(
                                Employee::getDepartment,
                                Collectors.mapping(
                                        Employee::getName,
                                        Collectors.toList()
                                )
                        ));

        employeeNames.forEach((department, names) -> {
            System.out.println(department);
            names.forEach(System.out::println);
            System.out.println();
        });

        /*
        =========================================================
                partitioningBy()
        =========================================================
         */

        System.out.println("Salary >= 50000\n");

        Map<Boolean, List<Employee>> partition =
                employees.stream()
                        .collect(Collectors.partitioningBy(
                                employee -> employee.getSalary() >= 50000
                        ));

        partition.forEach((condition, employeeList) -> {
            System.out.println(condition);

            employeeList.forEach(System.out::println);

            System.out.println();
        });

        /*
        =========================================================
                collectingAndThen()
        =========================================================
         */

        System.out.println("Total Number of Departments\n");

        Integer totalDepartments =
                employees.stream()
                        .map(Employee::getDepartment)
                        .distinct()
                        .collect(Collectors.collectingAndThen(
                                Collectors.toList(),
                                List::size
                        ));

        System.out.println(totalDepartments);

    }

}