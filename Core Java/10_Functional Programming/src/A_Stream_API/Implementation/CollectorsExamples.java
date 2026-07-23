package A_Stream_API.Implementation;

import java.util.IntSummaryStatistics;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

public class CollectorsExamples {

    public static void main(String[] args) {

        List<Employee> employees = EmployeeDatabase.getEmployees();

        /*
        ===========================================
                Collectors.toList()
        ===========================================
         */

        System.out.println("Collectors.toList()\n");

        List<String> employeeNames =
                employees.stream()
                        .map(Employee::getName)
                        .collect(Collectors.toList());

        System.out.println(employeeNames);

        /*
        ===========================================
                Collectors.toSet()
        ===========================================
         */

        System.out.println("\nCollectors.toSet()\n");

        Set<String> departments =
                employees.stream()
                        .map(Employee::getDepartment)
                        .collect(Collectors.toSet());

        System.out.println(departments);

        /*
        ===========================================
                Collectors.toMap()
        ===========================================
         */

        System.out.println("\nCollectors.toMap()\n");

        Map<Integer, String> employeeMap =
                employees.stream()
                        .collect(Collectors.toMap(
                                Employee::getId,
                                Employee::getName
                        ));

        System.out.println(employeeMap);

        /*
        ===========================================
                Collectors.groupingBy()
        ===========================================
         */

        System.out.println("\nCollectors.groupingBy()\n");

        Map<String, List<Employee>> groupedByDepartment =
                employees.stream()
                        .collect(Collectors.groupingBy(
                                Employee::getDepartment
                        ));

        groupedByDepartment.forEach((department, employeeList) -> {
            System.out.println(department + " -> " + employeeList);
        });

        /*
        ===========================================
                Collectors.partitioningBy()
        ===========================================
         */

        System.out.println("\nCollectors.partitioningBy()\n");

        Map<Boolean, List<Employee>> partitionedEmployees =
                employees.stream()
                        .collect(Collectors.partitioningBy(
                                employee -> employee.getSalary() >= 50000
                        ));

        partitionedEmployees.forEach((key, value) -> {
            System.out.println(key + " -> " + value);
        });

        /*
        ===========================================
                Collectors.joining()
        ===========================================
         */

        System.out.println("\nCollectors.joining()\n");

        String allEmployeeNames =
                employees.stream()
                        .map(Employee::getName)
                        .collect(Collectors.joining(", "));

        System.out.println(allEmployeeNames);

        /*
        ===========================================
                Collectors.counting()
        ===========================================
         */

        System.out.println("\nCollectors.counting()\n");

        Long totalEmployees =
                employees.stream()
                        .collect(Collectors.counting());

        System.out.println(totalEmployees);

        /*
        ===========================================
                Collectors.mapping()
        ===========================================
         */

        System.out.println("\nCollectors.mapping()\n");

        List<String> names =
                employees.stream()
                        .collect(Collectors.mapping(
                                Employee::getName,
                                Collectors.toList()
                        ));

        System.out.println(names);

        /*
        ===========================================
                Collectors.summarizingInt()
        ===========================================
         */

        System.out.println("\nCollectors.summarizingInt()\n");

        IntSummaryStatistics statistics =
                employees.stream()
                        .collect(Collectors.summarizingInt(
                                Employee::getAge
                        ));

        System.out.println(statistics);

        /*
        ===========================================
                Collectors.averagingDouble()
        ===========================================
         */

        System.out.println("\nCollectors.averagingDouble()\n");

        Double averageSalary =
                employees.stream()
                        .collect(Collectors.averagingDouble(
                                Employee::getSalary
                        ));

        System.out.println(averageSalary);

        /*
        ===========================================
                Collectors.summingDouble()
        ===========================================
         */

        System.out.println("\nCollectors.summingDouble()\n");

        Double totalSalary =
                employees.stream()
                        .collect(Collectors.summingDouble(
                                Employee::getSalary
                        ));

        System.out.println(totalSalary);

        /*
        ===========================================
                Collectors.maxBy()
        ===========================================
         */

        System.out.println("\nCollectors.maxBy()\n");

        employees.stream()
                .collect(Collectors.maxBy(
                        (e1, e2) -> Double.compare(e1.getSalary(), e2.getSalary())
                ))
                .ifPresent(System.out::println);

        /*
        ===========================================
                Collectors.minBy()
        ===========================================
         */

        System.out.println("\nCollectors.minBy()\n");

        employees.stream()
                .collect(Collectors.minBy(
                        (e1, e2) -> Double.compare(e1.getSalary(), e2.getSalary())
                ))
                .ifPresent(System.out::println);

    }

}



