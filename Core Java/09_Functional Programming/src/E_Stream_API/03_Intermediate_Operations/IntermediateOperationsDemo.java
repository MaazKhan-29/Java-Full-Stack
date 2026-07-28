package intermediate;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/**
 * IntermediateOperationsDemo - All intermediate operations in Java Streams
 *
 * Covers:
 * 1. filter()    - Keep elements matching a condition
 * 2. map()       - Transform each element
 * 3. flatMap()   - Flatten nested structures
 * 4. distinct()  - Remove duplicates
 * 5. sorted()    - Sort elements
 * 6. peek()      - Debug/inspect elements
 * 7. limit()     - Keep first n elements
 * 8. skip()      - Skip first n elements
 * 9. Chaining multiple operations
 */
public class IntermediateOperationsDemo {

    public static void main(String[] args) {
        System.out.println("========================================");
        System.out.println("   INTERMEDIATE OPERATIONS DEMO");
        System.out.println("========================================\n");

        // ============================================
        // 1. FILTER
        // ============================================
        System.out.println("--- 1. filter() ---");
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);

        System.out.println("Original: " + numbers);

        // Filter even numbers
        List<Integer> evens = numbers.stream()
                .filter(n -> n % 2 == 0)
                .collect(Collectors.toList());
        System.out.println("Even numbers: " + evens);

        // Filter numbers > 5
        List<Integer> greaterThan5 = numbers.stream()
                .filter(n -> n > 5)
                .collect(Collectors.toList());
        System.out.println("Numbers > 5: " + greaterThan5);

        // Filter strings
        List<String> names = Arrays.asList("A", "Bob", "Charlie", "Di", "Eve", "Frank");
        List<String> longNames = names.stream()
                .filter(s -> s.length() > 3)
                .collect(Collectors.toList());
        System.out.println("Names > 3 chars: " + longNames);
        System.out.println();


        // ============================================
        // 2. MAP
        // ============================================
        System.out.println("--- 2. map() ---");
        List<String> fruits = Arrays.asList("apple", "banana", "cherry");

        System.out.println("Original: " + fruits);

        // Convert to uppercase
        List<String> upperFruits = fruits.stream()
                .map(String::toUpperCase)
                .collect(Collectors.toList());
        System.out.println("Uppercase: " + upperFruits);

        // Get lengths
        List<Integer> lengths = fruits.stream()
                .map(String::length)
                .collect(Collectors.toList());
        System.out.println("Lengths: " + lengths);

        // Map to objects
        List<Person> people = names.stream()
                .filter(s -> s.length() > 2)
                .map(name -> new Person(name, name.length() * 10))
                .collect(Collectors.toList());
        System.out.println("People objects: " + people);
        System.out.println();


        // ============================================
        // 3. FLATMAP
        // ============================================
        System.out.println("--- 3. flatMap() ---");

        // Flatten nested lists
        List<List<Integer>> nestedLists = Arrays.asList(
                Arrays.asList(1, 2, 3),
                Arrays.asList(4, 5, 6),
                Arrays.asList(7, 8, 9)
        );
        System.out.println("Nested: " + nestedLists);

        List<Integer> flattened = nestedLists.stream()
                .flatMap(List::stream)
                .collect(Collectors.toList());
        System.out.println("Flattened: " + flattened);

        // Get all characters from words
        List<String> words = Arrays.asList("Hello", "World");
        System.out.println("Words: " + words);

        List<String> characters = words.stream()
                .flatMap(word -> word.chars().mapToObj(c -> String.valueOf((char) c)))
                .collect(Collectors.toList());
        System.out.println("All characters: " + characters);

        // Multiple lists of names
        List<List<String>> groups = Arrays.asList(
                Arrays.asList("Alice", "Bob"),
                Arrays.asList("Charlie", "David"),
                Arrays.asList("Eve", "Frank")
        );
        List<String> allNames = groups.stream()
                .flatMap(List::stream)
                .collect(Collectors.toList());
        System.out.println("All names from groups: " + allNames);
        System.out.println();


        // ============================================
        // 4. DISTINCT
        // ============================================
        System.out.println("--- 4. distinct() ---");
        List<Integer> duplicates = Arrays.asList(1, 2, 2, 3, 3, 3, 4, 5, 5, 5, 5);
        System.out.println("With duplicates: " + duplicates);

        List<Integer> unique = duplicates.stream()
                .distinct()
                .collect(Collectors.toList());
        System.out.println("Unique: " + unique);

        List<String> duplicateWords = Arrays.asList("apple", "banana", "apple", "cherry", "banana", "date");
        System.out.println("Words with duplicates: " + duplicateWords);

        List<String> uniqueWords = duplicateWords.stream()
                .distinct()
                .collect(Collectors.toList());
        System.out.println("Unique words: " + uniqueWords);
        System.out.println();


        // ============================================
        // 5. SORTED
        // ============================================
        System.out.println("--- 5. sorted() ---");
        List<String> unsorted = Arrays.asList("Banana", "Apple", "Cherry", "Date", "Elderberry");
        System.out.println("Original: " + unsorted);

        // Natural order
        List<String> naturalSort = unsorted.stream()
                .sorted()
                .collect(Collectors.toList());
        System.out.println("Natural sort: " + naturalSort);

        // Reverse order
        List<String> reverseSort = unsorted.stream()
                .sorted(Comparator.reverseOrder())
                .collect(Collectors.toList());
        System.out.println("Reverse sort: " + reverseSort);

        // Sort by length
        List<String> lengthSort = unsorted.stream()
                .sorted(Comparator.comparing(String::length))
                .collect(Collectors.toList());
        System.out.println("Sort by length: " + lengthSort);

        // Sort by length descending, then alphabetically
        List<String> complexSort = unsorted.stream()
                .sorted(Comparator.comparing(String::length)
                        .reversed()
                        .thenComparing(Comparator.naturalOrder()))
                .collect(Collectors.toList());
        System.out.println("Complex sort (length desc, then alpha): " + complexSort);

        // Sort numbers
        List<Integer> randomNumbers = Arrays.asList(45, 12, 78, 3, 67, 23);
        List<Integer> sortedNumbers = randomNumbers.stream()
                .sorted()
                .collect(Collectors.toList());
        System.out.println("Sorted numbers: " + sortedNumbers);
        System.out.println();


        // ============================================
        // 6. PEEK
        // ============================================
        System.out.println("--- 6. peek() - Debugging ---");
        List<Integer> peekNumbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
        System.out.println("Tracing pipeline with peek():");

        List<Integer> peekResult = peekNumbers.stream()
                .peek(n -> System.out.println("  [SOURCE] " + n))
                .filter(n -> n % 2 == 0)
                .peek(n -> System.out.println("  [AFTER FILTER] " + n))
                .map(n -> n * 10)
                .peek(n -> System.out.println("  [AFTER MAP] " + n))
                .collect(Collectors.toList());

        System.out.println("Final result: " + peekResult);
        System.out.println();


        // ============================================
        // 7. LIMIT
        // ============================================
        System.out.println("--- 7. limit() ---");
        List<Integer> limitNumbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);

        System.out.println("Original: " + limitNumbers);

        List<Integer> first5 = limitNumbers.stream()
                .limit(5)
                .collect(Collectors.toList());
        System.out.println("First 5: " + first5);

        // Limit infinite stream
        System.out.println("First 10 even numbers (from infinite stream):");
        List<Integer> first10Evens = Stream.iterate(0, n -> n + 2)
                .limit(10)
                .collect(Collectors.toList());
        System.out.println("  " + first10Evens);
        System.out.println();


        // ============================================
        // 8. SKIP
        // ============================================
        System.out.println("--- 8. skip() ---");
        System.out.println("Original: " + limitNumbers);

        List<Integer> skip5 = limitNumbers.stream()
                .skip(5)
                .collect(Collectors.toList());
        System.out.println("Skip first 5: " + skip5);

        // Pagination pattern
        System.out.println("Pagination example (page 2, size 3):");
        List<Integer> page2 = limitNumbers.stream()
                .skip(3)   // Skip page 1
                .limit(3)  // Take page 2
                .collect(Collectors.toList());
        System.out.println("  Page 2: " + page2);
        System.out.println();


        // ============================================
        // 9. CHAINING OPERATIONS
        // ============================================
        System.out.println("--- 9. Chaining Multiple Operations ---");
        List<String> messyData = Arrays.asList(
                "alice", "BOB", "charlie", "dave", "Eve", "Frank",
                "alice", "BOB", "grace", "Heidi"
        );
        System.out.println("Original messy data: " + messyData);

        // Complex pipeline
        List<String> processed = messyData.stream()
                .filter(s -> s.length() > 3)           // Keep names > 3 chars
                .map(String::toLowerCase)               // Convert to lowercase
                .distinct()                             // Remove duplicates
                .sorted()                               // Sort alphabetically
                .limit(5)                               // Take first 5
                .collect(Collectors.toList());

        System.out.println("After filter(>3) → map(lower) → distinct → sorted → limit(5):");
        System.out.println("  " + processed);
        System.out.println();


        // ============================================
        // PRACTICE EXERCISE SOLUTIONS
        // ============================================
        System.out.println("--- PRACTICE EXERCISES ---");

        // Exercise 1: Filter odd, square, sort descending
        System.out.println("Exercise 1: Odd numbers squared, sorted descending:");
        List<Integer> ex1 = numbers.stream()
                .filter(n -> n % 2 != 0)
                .map(n -> n * n)
                .sorted(Comparator.reverseOrder())
                .collect(Collectors.toList());
        System.out.println("  " + ex1);

        // Exercise 2: Split sentences, flatten, unique, sort
        System.out.println("Exercise 2: Words from sentences:");
        List<String> sentences = Arrays.asList(
                "Hello World",
                "World of Java",
                "Java Streams are powerful"
        );
        List<String> allWords = sentences.stream()
                .flatMap(sentence -> Arrays.stream(sentence.split(" ")))
                .map(String::toLowerCase)
                .distinct()
                .sorted()
                .collect(Collectors.toList());
        System.out.println("  " + allWords);

        // Exercise 3: Pagination
        System.out.println("Exercise 3: Pagination (page 3, size 4):");
        List<Integer> bigList = IntStream.rangeClosed(1, 20)
                .boxed()
                .collect(Collectors.toList());
        List<Integer> page = getPage(bigList, 3, 4);
        System.out.println("  Page 3: " + page);


        System.out.println("\n========================================");
        System.out.println("   END OF INTERMEDIATE OPERATIONS DEMO");
        System.out.println("========================================");
    }

    // Pagination helper method
    public static <T> List<T> getPage(List<T> list, int pageNumber, int pageSize) {
        return list.stream()
                .skip((long) (pageNumber - 1) * pageSize)
                .limit(pageSize)
                .collect(Collectors.toList());
    }
}

// Helper class for demo
class Person {
    private String name;
    private int age;

    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    @Override
    public String toString() {
        return name + "(" + age + ")";
    }
}
