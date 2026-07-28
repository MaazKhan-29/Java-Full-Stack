package introduction;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/**
 * IntroductionDemo - Understanding Streams in Java
 *
 * This file demonstrates:
 * 1. Basic Stream Pipeline
 * 2. Streams don't modify source
 * 3. Streams are consumable (one-time use)
 * 4. Lazy Evaluation
 * 5. Stream vs Collection comparison
 */
public class IntroductionDemo {

    public static void main(String[] args) {
        System.out.println("========================================");
        System.out.println("    JAVA STREAM API - INTRODUCTION");
        System.out.println("========================================\n");

        // ============================================
        // EXAMPLE 1: Basic Stream Pipeline
        // ============================================
        System.out.println("--- EXAMPLE 1: Basic Stream Pipeline ---");
        List<String> names = Arrays.asList("Alice", "Bob", "Charlie", "David", "Eve");

        System.out.println("Original names: " + names);

        List<String> result = names.stream()           // Source
                .filter(name -> name.length() > 3)     // Intermediate: keep names > 3 chars
                .map(String::toUpperCase)              // Intermediate: convert to uppercase
                .sorted()                              // Intermediate: sort alphabetically
                .collect(Collectors.toList());         // Terminal: collect to list

        System.out.println("After filter(>3) + map(UPPER) + sorted: " + result);
        System.out.println();


        // ============================================
        // EXAMPLE 2: Streams Don't Modify Source
        // ============================================
        System.out.println("--- EXAMPLE 2: Streams Don't Modify Source ---");
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5);

        System.out.println("Original numbers: " + numbers);

        List<Integer> doubled = numbers.stream()
                .map(n -> n * 2)
                .collect(Collectors.toList());

        System.out.println("After doubling:   " + doubled);
        System.out.println("Original still:   " + numbers + "  <-- UNCHANGED!");
        System.out.println();


        // ============================================
        // EXAMPLE 3: Streams Are Consumable (One-Time Use)
        // ============================================
        System.out.println("--- EXAMPLE 3: Streams Are Consumable ---");
        Stream<String> stream = names.stream();

        System.out.println("First terminal operation (forEach):");
        stream.forEach(name -> System.out.println("  " + name));

        System.out.println("Trying second operation on same stream...");
        try {
            stream.filter(s -> s.length() > 3);  // This will throw exception!
        } catch (IllegalStateException e) {
            System.out.println("  ❌ Exception: " + e.getMessage());
        }
        System.out.println();


        // ============================================
        // EXAMPLE 4: Lazy Evaluation
        // ============================================
        System.out.println("--- EXAMPLE 4: Lazy Evaluation ---");
        List<String> lazyNames = Arrays.asList("Alice", "Bob", "Charlie");

        System.out.println("Creating stream with filter + map...");
        Stream<String> lazyStream = lazyNames.stream()
                .filter(name -> {
                    System.out.println("  [FILTER] Checking: " + name);
                    return name.length() > 3;
                })
                .map(name -> {
                    System.out.println("  [MAP] Transforming: " + name);
                    return name.toUpperCase();
                });

        System.out.println("Stream created! Nothing executed yet.\n");
        System.out.println("Now calling terminal operation (collect)...");

        List<String> lazyResult = lazyStream.collect(Collectors.toList());
        System.out.println("Result: " + lazyResult);
        System.out.println();


        // ============================================
        // EXAMPLE 5: Stream vs Collection - External vs Internal Iteration
        // ============================================
        System.out.println("--- EXAMPLE 5: External vs Internal Iteration ---");
        List<String> fruits = Arrays.asList("Apple", "Banana", "Cherry");

        // External Iteration (Collection style)
        System.out.println("External Iteration (for-each loop):");
        for (String fruit : fruits) {
            System.out.println("  " + fruit);
        }

        // Internal Iteration (Stream style)
        System.out.println("Internal Iteration (stream forEach):");
        fruits.stream().forEach(fruit -> System.out.println("  " + fruit));
        System.out.println();


        // ============================================
        // EXAMPLE 6: Practice Exercise Solution
        // ============================================
        System.out.println("--- EXAMPLE 6: Practice - Even numbers doubled ---");
        List<Integer> practiceNumbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);

        System.out.println("Original: " + practiceNumbers);

        List<Integer> evenDoubled = practiceNumbers.stream()
                .filter(n -> n % 2 == 0)      // Keep even numbers
                .map(n -> n * 2)               // Double them
                .collect(Collectors.toList()); // Collect result

        System.out.println("Even numbers doubled: " + evenDoubled);
        System.out.println();


        // ============================================
        // EXAMPLE 7: Using peek() for Debugging
        // ============================================
        System.out.println("--- EXAMPLE 7: Using peek() for Debugging ---");
        List<Integer> debugNumbers = Arrays.asList(1, 2, 3, 4, 5);

        System.out.println("Pipeline with peek() between operations:");
        List<Integer> debugResult = debugNumbers.stream()
                .peek(n -> System.out.println("  [SOURCE] " + n))
                .filter(n -> n % 2 == 0)
                .peek(n -> System.out.println("  [AFTER FILTER] " + n))
                .map(n -> n * 10)
                .peek(n -> System.out.println("  [AFTER MAP] " + n))
                .collect(Collectors.toList());

        System.out.println("Final result: " + debugResult);
        System.out.println();


        System.out.println("========================================");
        System.out.println("    END OF INTRODUCTION DEMO");
        System.out.println("========================================");
    }
}
