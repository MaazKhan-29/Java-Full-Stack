package creating;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.*;
import java.util.regex.Pattern;
import java.util.stream.IntStream;
import java.util.stream.LongStream;
import java.util.stream.Stream;

/**
 * CreatingStreamsDemo - All ways to create a Stream in Java
 *
 * Covers:
 * 1. From Collections
 * 2. From Arrays
 * 3. From Values
 * 4. From Range
 * 5. From Iterate
 * 6. From Generate
 * 7. From I/O (Files)
 * 8. From String
 * 9. Other ways (Builder, Concat, Optional)
 */
public class CreatingStreamsDemo {

    public static void main(String[] args) throws IOException {
        System.out.println("========================================");
        System.out.println("      CREATING STREAMS IN JAVA");
        System.out.println("========================================\n");

        // ============================================
        // 1. FROM COLLECTIONS
        // ============================================
        System.out.println("--- 1. From Collections ---");
        List<String> fruits = Arrays.asList("Apple", "Banana", "Cherry", "Date");
        Set<Integer> numbers = new HashSet<>(Arrays.asList(10, 20, 30));

        System.out.println("From List:");
        fruits.stream().forEach(f -> System.out.println("  " + f));

        System.out.println("From Set:");
        numbers.stream().forEach(n -> System.out.println("  " + n));

        System.out.println("From Queue (LinkedList):");
        Queue<String> queue = new LinkedList<>(Arrays.asList("First", "Second", "Third"));
        queue.stream().forEach(q -> System.out.println("  " + q));
        System.out.println();


        // ============================================
        // 2. FROM ARRAYS
        // ============================================
        System.out.println("--- 2. From Arrays ---");
        String[] stringArray = {"Java", "Python", "C++", "JavaScript"};
        int[] intArray = {10, 20, 30, 40, 50};
        double[] doubleArray = {1.1, 2.2, 3.3};

        System.out.println("From String Array:");
        Arrays.stream(stringArray).forEach(s -> System.out.println("  " + s));

        System.out.println("From int Array (IntStream):");
        Arrays.stream(intArray).forEach(i -> System.out.println("  " + i));

        System.out.println("From double Array (DoubleStream):");
        Arrays.stream(doubleArray).forEach(d -> System.out.println("  " + d));

        // Partial array stream
        System.out.println("From array index 1 to 3:");
        Arrays.stream(stringArray, 1, 3).forEach(s -> System.out.println("  " + s));
        System.out.println();


        // ============================================
        // 3. FROM VALUES
        // ============================================
        System.out.println("--- 3. From Values ---");
        System.out.println("Stream.of multiple values:");
        Stream.of("One", "Two", "Three").forEach(s -> System.out.println("  " + s));

        System.out.println("Stream.of single value:");
        Stream.of("Solo").forEach(s -> System.out.println("  " + s));

        System.out.println("Stream.empty():");
        long emptyCount = Stream.empty().count();
        System.out.println("  Count of empty stream: " + emptyCount);

        System.out.println("Stream.ofNullable (Java 9+):");
        String nullableValue = null;
        Stream.ofNullable(nullableValue).forEach(s -> System.out.println("  " + s));
        System.out.println("  (Nothing printed because value is null)");
        System.out.println();


        // ============================================
        // 4. FROM RANGE
        // ============================================
        System.out.println("--- 4. From Range ---");
        System.out.println("IntStream.range(1, 5) - EXCLUSIVE end:");
        IntStream.range(1, 5).forEach(i -> System.out.print(i + " "));
        System.out.println();

        System.out.println("IntStream.rangeClosed(1, 5) - INCLUSIVE end:");
        IntStream.rangeClosed(1, 5).forEach(i -> System.out.print(i + " "));
        System.out.println();

        System.out.println("LongStream.range(1, 5):");
        LongStream.range(1, 5).forEach(i -> System.out.print(i + " "));
        System.out.println();

        // Sum of 1 to 100 using range
        int sum = IntStream.rangeClosed(1, 100).sum();
        System.out.println("Sum of 1 to 100: " + sum);
        System.out.println();


        // ============================================
        // 5. FROM ITERATE
        // ============================================
        System.out.println("--- 5. From Iterate ---");
        System.out.println("Even numbers using iterate + limit:");
        Stream.iterate(0, n -> n + 2)
                .limit(6)
                .forEach(n -> System.out.print(n + " "));
        System.out.println();

        System.out.println("Powers of 2:");
        Stream.iterate(1, n -> n * 2)
                .limit(8)
                .forEach(n -> System.out.print(n + " "));
        System.out.println();

        System.out.println("Iterate with predicate (Java 9+):");
        // Stream.iterate(0, n -> n <= 20, n -> n + 5)  // Java 9+
        // For Java 8 compatibility, using limit:
        Stream.iterate(0, n -> n + 5)
                .limit(5)
                .forEach(n -> System.out.print(n + " "));
        System.out.println("\n");


        // ============================================
        // 6. FROM GENERATE
        // ============================================
        System.out.println("--- 6. From Generate ---");
        System.out.println("5 Random numbers:");
        Stream.generate(Math::random)
                .limit(5)
                .forEach(n -> System.out.printf("  %.4f%n", n));

        System.out.println("5 Random integers (1-100):");
        Stream.generate(() -> new Random().nextInt(100) + 1)
                .limit(5)
                .forEach(n -> System.out.println("  " + n));

        System.out.println("Constant value stream:");
        Stream.generate(() -> "Repeat")
                .limit(3)
                .forEach(s -> System.out.println("  " + s));
        System.out.println();


        // ============================================
        // 7. FROM I/O (FILES)
        // ============================================
        System.out.println("--- 7. From I/O (Files) ---");

        // Create a temporary file for demo
        Path tempFile = Files.createTempFile("demo", ".txt");
        Files.write(tempFile, Arrays.asList(
                "Hello Java Stream",
                "This is line two",
                "Java is awesome",
                "Streams are powerful"
        ));

        System.out.println("Reading file lines:");
        try (Stream<String> lines = Files.lines(tempFile)) {
            lines.forEach(line -> System.out.println("  " + line));
        }

        System.out.println("Lines containing 'Java':");
        try (Stream<String> lines = Files.lines(tempFile)) {
            long javaCount = lines.filter(line -> line.contains("Java")).count();
            System.out.println("  Count: " + javaCount);
        }

        // Clean up
        Files.deleteIfExists(tempFile);
        System.out.println();


        // ============================================
        // 8. FROM STRING
        // ============================================
        System.out.println("--- 8. From String ---");
        String text = "Hello";

        System.out.println("String chars() as IntStream:");
        text.chars().forEach(c -> System.out.print(c + " "));
        System.out.println();

        System.out.println("String chars() converted to Characters:");
        text.chars()
                .mapToObj(c -> (char) c)
                .forEach(c -> System.out.print(c + " "));
        System.out.println();

        System.out.println("Split string by space:");
        Pattern.compile(" ")
                .splitAsStream("Hello World Java Streams")
                .forEach(word -> System.out.println("  " + word));

        System.out.println("Split CSV string by comma:");
        Pattern.compile(",")
                .splitAsStream("Apple,Banana,Cherry,Date")
                .forEach(fruit -> System.out.println("  " + fruit));
        System.out.println();


        // ============================================
        // 9. OTHER WAYS
        // ============================================
        System.out.println("--- 9. Other Ways ---");

        System.out.println("Stream Builder:");
        Stream.<String>builder()
                .add("First")
                .add("Second")
                .add("Third")
                .build()
                .forEach(s -> System.out.println("  " + s));

        System.out.println("Concatenated Streams:");
        Stream<String> s1 = Stream.of("A", "B");
        Stream<String> s2 = Stream.of("C", "D");
        Stream.concat(s1, s2).forEach(s -> System.out.print(s + " "));
        System.out.println();

        System.out.println("From Optional (Java 9+):");
        Optional<String> opt = Optional.of("OptionalValue");
        // opt.stream().forEach(v -> System.out.println("  " + v));  // Java 9+
        opt.ifPresent(v -> System.out.println("  " + v));  // Java 8 compatible
        System.out.println();


        // ============================================
        // BONUS: PRACTICE EXERCISE - Fibonacci
        // ============================================
        System.out.println("--- BONUS: Fibonacci Sequence ---");
        System.out.println("First 20 Fibonacci numbers:");
        Stream.iterate(new int[]{0, 1}, f -> new int[]{f[1], f[0] + f[1]})
                .limit(20)
                .map(f -> f[0])
                .forEach(n -> System.out.print(n + " "));
        System.out.println("\n");


        System.out.println("========================================");
        System.out.println("      END OF CREATING STREAMS DEMO");
        System.out.println("========================================");
    }
}
