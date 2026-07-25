package E_Stream_API.Implementation;

import java.util.IntSummaryStatistics;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

public class CollectorsRealWorldExamples {

    public static void main(String[] args) {

        List<Employee> employees = EmployeeDatabase.getEmployees();

        /*
        ===========================================
                Collectors.toList()
        ===========================================
         */

        System.out.println("Collectors.toList()\n");

        List<String> employeeNames = employees.stream()
                .map(Employee::getName)
                .collect(Collectors.toList());

        System.out.println(employeeNames);

        /*
        ===========================================
                Collectors.toSet()
        ===========================================
         */

        System.out.println("\nCollectors.toSet()\n");

        Set<String> departments = employees.stream()
                .map(Employee::getDepartment)
                .collect(Collectors.toSet());

        System.out.println(departments);

        /*
        ===========================================
                Collectors.toMap()
        ===========================================
         */

        System.out.println("\nCollectors.toMap()\n");

        Map<Integer, String> employeeMap = employees.stream()
                .collect(Collectors.toMap(
                        Employee::getId,
                        Employee::getName
                ));

        employeeMap.forEach((id, name) ->
                System.out.println(id + " -> " + name));

        /*
        ===========================================
                Collectors.groupingBy()
        ===========================================
         */

        System.out.println("\nCollectors.groupingBy()\n");

        Map<String, List<Employee>> groupedByDepartment = employees.stream()
                .collect(Collectors.groupingBy(Employee::getDepartment));

        groupedByDepartment.forEach((department, employeeList) -> {
            System.out.println(department);
            employeeList.forEach(System.out::println);
            System.out.println();
        });

        /*
        ===========================================
                Collectors.partitioningBy()
        ===========================================
         */

        System.out.println("\nCollectors.partitioningBy()\n");

        Map<Boolean, List<Employee>> partitionedEmployees = employees.stream()
                .collect(Collectors.partitioningBy(
                        employee -> employee.getSalary() >= 50000
                ));

        partitionedEmployees.forEach((condition, employeeList) -> {
            System.out.println(condition);
            employeeList.forEach(System.out::println);
            System.out.println();
        });

        /*
        ===========================================
                Collectors.joining()
        ===========================================
         */

        System.out.println("\nCollectors.joining()\n");

        String joinedNames = employees.stream()
                .map(Employee::getName)
                .collect(Collectors.joining(", "));

        System.out.println(joinedNames);

        /*
        ===========================================
                Collectors.counting()
        ===========================================
         */

        System.out.println("\nCollectors.counting()\n");

        Long totalEmployees = employees.stream()
                .collect(Collectors.counting());

        System.out.println("Total Employees : " + totalEmployees);

        /*
        ===========================================
                Collectors.mapping()
        ===========================================
         */

        System.out.println("\nCollectors.mapping()\n");

        List<String> names = employees.stream()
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

        IntSummaryStatistics ageStatistics = employees.stream()
                .collect(Collectors.summarizingInt(Employee::getAge));

        System.out.println(ageStatistics);

        /*
        ===========================================
                Collectors.averagingDouble()
        ===========================================
         */

        System.out.println("\nCollectors.averagingDouble()\n");

        Double averageSalary = employees.stream()
                .collect(Collectors.averagingDouble(Employee::getSalary));

        System.out.println("Average Salary : " + averageSalary);

        /*
        ===========================================
                Collectors.summingDouble()
        ===========================================
         */

        System.out.println("\nCollectors.summingDouble()\n");

        Double totalSalary = employees.stream()
                .collect(Collectors.summingDouble(Employee::getSalary));

        System.out.println("Total Salary : " + totalSalary);

        /*
        ===========================================
                Collectors.maxBy()
        ===========================================
         */

        System.out.println("\nCollectors.maxBy()\n");

        employees.stream()
                .collect(Collectors.maxBy(
                        (e1, e2) ->
                                Double.compare(e1.getSalary(), e2.getSalary())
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
                        (e1, e2) ->
                                Double.compare(e1.getSalary(), e2.getSalary())
                ))
                .ifPresent(System.out::println);

    }

}