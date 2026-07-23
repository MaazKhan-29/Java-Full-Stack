package A_Stream_API.Implementation;

import java.util.Arrays;
import java.util.List;

public class IntermediateOperations {

    public static void main(String[] args) {

        List<Integer> numbers =
                Arrays.asList(5, 2, 8, 4, 1, 8, 10, 15, 20);

        List<String> names =
                Arrays.asList(
                        "Ali",
                        "Ahmed",
                        "Maaz",
                        "Ayaan",
                        "Ali"
                );

        /*
        ===========================================
                filter()
        ===========================================
         */

        System.out.println("filter()");

        numbers.stream()
                .filter(n -> n > 5)
                .forEach(System.out::println);

        /*
        ===========================================
                map()
        ===========================================
         */

        System.out.println("\nmap()");

        names.stream()
                .map(String::toUpperCase)
                .forEach(System.out::println);

        /*
        ===========================================
                flatMap()
        ===========================================
         */

        System.out.println("\nflatMap()");

        List<List<String>> students =
                Arrays.asList(
                        Arrays.asList("Ali", "Ahmed"),
                        Arrays.asList("Maaz", "Ayaan")
                );

        students.stream()
                .flatMap(List::stream)
                .forEach(System.out::println);

        /*
        ===========================================
                distinct()
        ===========================================
         */

        System.out.println("\ndistinct()");

        names.stream()
                .distinct()
                .forEach(System.out::println);

        /*
        ===========================================
                sorted()
        ===========================================
         */

        System.out.println("\nsorted()");

        numbers.stream()
                .sorted()
                .forEach(System.out::println);

        /*
        ===========================================
                sorted() Descending
        ===========================================
         */

        System.out.println("\nsorted() Descending");

        numbers.stream()
                .sorted((a, b) -> b - a)
                .forEach(System.out::println);

        /*
        ===========================================
                limit()
        ===========================================
         */

        System.out.println("\nlimit()");

        numbers.stream()
                .limit(5)
                .forEach(System.out::println);

        /*
        ===========================================
                skip()
        ===========================================
         */

        System.out.println("\nskip()");

        numbers.stream()
                .skip(3)
                .forEach(System.out::println);

        /*
        ===========================================
                peek()
        ===========================================
         */

        System.out.println("\npeek()");

        numbers.stream()
                .peek(n -> System.out.println("Before : " + n))
                .map(n -> n * 10)
                .peek(n -> System.out.println("After  : " + n))
                .toList();

    }

}