package terminal;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/**
 * TerminalOperationsDemo - All terminal operations in Java Streams
 *
 * Covers:
 * 1. forEach()      - Action on each element
 * 2. collect()      - Gather into collection (basic)
 * 3. reduce()       - Combine into single result
 * 4. min() / max()  - Find min/max element
 * 5. count()        - Count elements
 * 6. Match ops      - anyMatch, allMatch, noneMatch
 * 7. Find ops       - findFirst, findAny
 * 8. toArray()      - Convert to array
 * 9. iterator()     - Get iterator
 */
public class TerminalOperationsDemo {

    public static void main(String[] args) {
        System.out.println("========================================");
        System.out.println("     TERMINAL OPERATIONS DEMO");
        System.out.println("========================================\n");

        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
        List<String> names = Arrays.asList("Alice", "Bob", "Charlie", "David", "Eve");

        // ============================================
        // 1. forEach
        // ============================================
        System.out.println("--- 1. forEach() ---");
        System.out.println("Printing names:");
        names.stream().forEach(name -> System.out.println("  " + name));

        System.out.println("With custom action:");
        names.stream().forEach(name -> System.out.println("  Hello, " + name + "!"));
        System.out.println();


        // ============================================
        // 2. collect (Basic - detailed in 05_Collectors)
        // ============================================
        System.out.println("--- 2. collect() - Basic ---");

        // To List
        List<String> listResult = names.stream()
                .filter(s -> s.length() > 3)
                .collect(Collectors.toList());
        System.out.println("To List: " + listResult);

        // To Set
        Set<String> setResult = names.stream()
                .map(String::toUpperCase)
                .collect(Collectors.toSet());
        System.out.println("To Set: " + setResult);

        // To specific collection
        LinkedList<String> linkedListResult = names.stream()
                .collect(Collectors.toCollection(LinkedList::new));
        System.out.println("To LinkedList: " + linkedListResult);

        // Joining strings
        String joined = names.stream().collect(Collectors.joining(", "));
        System.out.println("Joined: "" + joined + """);

        // Joining with prefix/suffix
        String withBrackets = names.stream()
                .collect(Collectors.joining(", ", "[", "]"));
        System.out.println("With brackets: " + withBrackets);
        System.out.println();


        // ============================================
        // 3. reduce
        // ============================================
        System.out.println("--- 3. reduce() ---");
        System.out.println("Numbers: " + numbers);

        // Sum without identity (returns Optional)
        Optional<Integer> sumOptional = numbers.stream()
                .reduce((a, b) -> a + b);
        System.out.println("Sum (Optional): " + sumOptional);

        // Sum with identity
        Integer sum = numbers.stream()
                .reduce(0, (a, b) -> a + b);
        System.out.println("Sum (with identity): " + sum);

        // Product
        Integer product = numbers.stream()
                .reduce(1, (a, b) -> a * b);
        System.out.println("Product: " + product);

        // Concatenate strings
        String concatenated = names.stream()
                .reduce("", (a, b) -> a + b);
        System.out.println("Concatenated: "" + concatenated + """);

        // Find longest name using reduce
        Optional<String> longestName = names.stream()
                .reduce((name1, name2) -> name1.length() > name2.length() ? name1 : name2);
        System.out.println("Longest name: " + longestName);

        // Parallel reduce with combiner
        Integer parallelSum = numbers.parallelStream()
                .reduce(0,
                        (partialSum, number) -> partialSum + number,
                        (sum1, sum2) -> sum1 + sum2);
        System.out.println("Parallel sum: " + parallelSum);
        System.out.println();


        // ============================================
        // 4. min / max
        // ============================================
        System.out.println("--- 4. min() / max() ---");
        List<Integer> randomNumbers = Arrays.asList(45, 12, 78, 3, 67, 23, 91, 5);
        System.out.println("Numbers: " + randomNumbers);

        Optional<Integer> min = randomNumbers.stream().min(Integer::compareTo);
        Optional<Integer> max = randomNumbers.stream().max(Integer::compareTo);
        System.out.println("Min: " + min);
        System.out.println("Max: " + max);

        // With custom objects
        System.out.println("Names: " + names);
        Optional<String> longest = names.stream()
                .max(Comparator.comparing(String::length));
        Optional<String> shortest = names.stream()
                .min(Comparator.comparing(String::length));
        System.out.println("Longest name: " + longest);
        System.out.println("Shortest name: " + shortest);
        System.out.println();


        // ============================================
        // 5. count
        // ============================================
        System.out.println("--- 5. count() ---");
        long totalCount = names.stream().count();
        System.out.println("Total names: " + totalCount);

        long longNameCount = names.stream()
                .filter(s -> s.length() > 3)
                .count();
        System.out.println("Names > 3 chars: " + longNameCount);

        long evenCount = numbers.stream()
                .filter(n -> n % 2 == 0)
                .count();
        System.out.println("Even numbers: " + evenCount);
        System.out.println();


        // ============================================
        // 6. Match Operations
        // ============================================
        System.out.println("--- 6. Match Operations ---");
        List<Integer> evenNumbers = Arrays.asList(2, 4, 6, 8, 10);
        List<Integer> mixedNumbers = Arrays.asList(1, 3, 5, 8, 10);

        System.out.println("Even numbers: " + evenNumbers);
        System.out.println("Mixed numbers: " + mixedNumbers);

        // anyMatch
        boolean anyEven = mixedNumbers.stream().anyMatch(n -> n % 2 == 0);
        System.out.println("anyMatch even in mixed: " + anyEven);

        // allMatch
        boolean allEven = evenNumbers.stream().allMatch(n -> n % 2 == 0);
        boolean allEvenMixed = mixedNumbers.stream().allMatch(n -> n % 2 == 0);
        System.out.println("allMatch even in evens: " + allEven);
        System.out.println("allMatch even in mixed: " + allEvenMixed);

        // noneMatch
        boolean noNegative = evenNumbers.stream().noneMatch(n -> n < 0);
        boolean noOdd = evenNumbers.stream().noneMatch(n -> n % 2 != 0);
        System.out.println("noneMatch negative in evens: " + noNegative);
        System.out.println("noneMatch odd in evens: " + noOdd);

        // Short-circuiting demo
        System.out.println("\nShort-circuiting demo (allMatch on mixed):");
        boolean allPositive = mixedNumbers.stream()
                .peek(n -> System.out.println("  Checking: " + n))
                .allMatch(n -> n > 0);
        System.out.println("All positive: " + allPositive);
        System.out.println();


        // ============================================
        // 7. Find Operations
        // ============================================
        System.out.println("--- 7. Find Operations ---");
        System.out.println("Names: " + names);

        // findFirst
        Optional<String> first = names.stream().findFirst();
        System.out.println("findFirst: " + first);

        // findAny
        Optional<String> any = names.stream().findAny();
        System.out.println("findAny: " + any);

        // With filter
        Optional<String> firstLong = names.stream()
                .filter(s -> s.length() > 4)
                .findFirst();
        System.out.println("First name > 4 chars: " + firstLong);

        // With orElse
        String startsWithZ = names.stream()
                .filter(s -> s.startsWith("Z"))
                .findFirst()
                .orElse("Not found");
        System.out.println("First name starting with Z: " + startsWithZ);

        // findFirst vs findAny in parallel stream
        System.out.println("\nParallel stream findAny:");
        Optional<Integer> parallelAny = IntStream.range(1, 100000)
                .boxed()
                .parallel()
                .filter(n -> n % 2 == 0)
                .findAny();
        System.out.println("  findAny (parallel): " + parallelAny);
        System.out.println();


        // ============================================
        // 8. toArray
        // ============================================
        System.out.println("--- 8. toArray() ---");

        // Object array
        Object[] objArray = names.stream().toArray();
        System.out.println("Object array: " + Arrays.toString(objArray));

        // Typed array
        String[] strArray = names.stream().toArray(String[]::new);
        System.out.println("String array: " + Arrays.toString(strArray));

        // With filter
        String[] longNamesArray = names.stream()
                .filter(s -> s.length() > 3)
                .toArray(String[]::new);
        System.out.println("Long names array: " + Arrays.toString(longNamesArray));

        // IntStream to int array
        int[] intArray = IntStream.range(1, 6).toArray();
        System.out.println("int array: " + Arrays.toString(intArray));
        System.out.println();


        // ============================================
        // 9. iterator
        // ============================================
        System.out.println("--- 9. iterator() ---");
        Iterator<String> iterator = names.stream().iterator();
        System.out.println("Using iterator:");
        while (iterator.hasNext()) {
            System.out.println("  " + iterator.next());
        }
        System.out.println();


        // ============================================
        // PRACTICE EXERCISE SOLUTIONS
        // ============================================
        System.out.println("--- PRACTICE EXERCISES ---");

        // Exercise 1: Sum, product, min, max, average
        System.out.println("Exercise 1 - Statistics:");
        List<Integer> statsNumbers = Arrays.asList(10, 20, 30, 40, 50);
        int exSum = statsNumbers.stream().reduce(0, Integer::sum);
        int exProduct = statsNumbers.stream().reduce(1, (a, b) -> a * b);
        OptionalInt exMin = statsNumbers.stream().mapToInt(Integer::intValue).min();
        OptionalInt exMax = statsNumbers.stream().mapToInt(Integer::intValue).max();
        double exAvg = statsNumbers.stream().mapToInt(Integer::intValue).average().orElse(0);
        System.out.println("  Sum: " + exSum);
        System.out.println("  Product: " + exProduct);
        System.out.println("  Min: " + exMin);
        System.out.println("  Max: " + exMax);
        System.out.println("  Average: " + exAvg);

        // Exercise 2: Match operations
        System.out.println("\nExercise 2 - Match checks:");
        List<Integer> checkNumbers = Arrays.asList(5, 10, 15, 20, 25);
        System.out.println("  any negative: " + checkNumbers.stream().anyMatch(n -> n < 0));
        System.out.println("  all positive: " + checkNumbers.stream().allMatch(n -> n > 0));
        System.out.println("  none zero: " + checkNumbers.stream().noneMatch(n -> n == 0));

        // Exercise 3: Find first name starting with "C"
        System.out.println("\nExercise 3 - Find first starting with 'C':");
        String foundName = names.stream()
                .filter(s -> s.startsWith("C"))
                .findFirst()
                .orElse("Not found");
        System.out.println("  Result: " + foundName);


        System.out.println("\n========================================");
        System.out.println("     END OF TERMINAL OPERATIONS DEMO");
        System.out.println("========================================");
    }
}
