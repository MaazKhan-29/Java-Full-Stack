package A_Stream_API.Implementation;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

public class TerminalOperations {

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
                    forEach()
        ===========================================
         */

        System.out.println("forEach()");

        names.stream()
                .forEach(System.out::println);

        /*
        ===========================================
                  forEachOrdered()
        ===========================================
         */

        System.out.println("\nforEachOrdered()");

        names.parallelStream()
                .forEachOrdered(System.out::println);

        /*
        ===========================================
                     collect()
        ===========================================
         */

        System.out.println("\ncollect()");

        List<String> filteredNames =
                names.stream()
                        .filter(name -> name.startsWith("A"))
                        .toList();

        System.out.println(filteredNames);

        /*
        ===========================================
                      count()
        ===========================================
         */

        System.out.println("\ncount()");

        long total =
                numbers.stream()
                        .count();

        System.out.println(total);

        /*
        ===========================================
                      reduce()
        ===========================================
         */

        System.out.println("\nreduce()");

        int sum =
                numbers.stream()
                        .reduce(0, Integer::sum);

        System.out.println(sum);

        /*
        ===========================================
                      max()
        ===========================================
         */

        System.out.println("\nmax()");

        Optional<Integer> max =
                numbers.stream()
                        .max(Integer::compareTo);

        max.ifPresent(System.out::println);

        /*
        ===========================================
                      min()
        ===========================================
         */

        System.out.println("\nmin()");

        Optional<Integer> min =
                numbers.stream()
                        .min(Integer::compareTo);

        min.ifPresent(System.out::println);

        /*
        ===========================================
                  findFirst()
        ===========================================
         */

        System.out.println("\nfindFirst()");

        Optional<Integer> first =
                numbers.stream()
                        .filter(n -> n > 5)
                        .findFirst();

        first.ifPresent(System.out::println);

        /*
        ===========================================
                   findAny()
        ===========================================
         */

        System.out.println("\nfindAny()");

        Optional<Integer> any =
                numbers.parallelStream()
                        .filter(n -> n > 5)
                        .findAny();

        any.ifPresent(System.out::println);

        /*
        ===========================================
                    anyMatch()
        ===========================================
         */

        System.out.println("\nanyMatch()");

        boolean anyEven =
                numbers.stream()
                        .anyMatch(n -> n % 2 == 0);

        System.out.println(anyEven);

        /*
        ===========================================
                    allMatch()
        ===========================================
         */

        System.out.println("\nallMatch()");

        boolean allPositive =
                numbers.stream()
                        .allMatch(n -> n > 0);

        System.out.println(allPositive);

        /*
        ===========================================
                    noneMatch()
        ===========================================
         */

        System.out.println("\nnoneMatch()");

        boolean noneNegative =
                numbers.stream()
                        .noneMatch(n -> n < 0);

        System.out.println(noneNegative);

        /*
        ===========================================
                     toArray()
        ===========================================
         */

        System.out.println("\ntoArray()");

        Object[] array =
                names.stream()
                        .toArray();

        System.out.println(Arrays.toString(array));

        /*
        ===========================================
                Complex Stream Pipeline
        ===========================================
         */

        System.out.println("\nComplex Example");

        List<String> result =
                names.stream()
                        .filter(name -> name.length() > 3)
                        .map(String::toUpperCase)
                        .distinct()
                        .sorted(Comparator.reverseOrder())
                        .toList();

        System.out.println(result);

    }

}