package optional.withstreams;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * OptionalWithStreamsDemo - Optional inside Stream pipelines
 *
 * Covers:
 * 1. Stream<Optional<T>> handling
 * 2. Filtering empty Optionals
 * 3. flatMap with Optional
 * 4. findFirst/findAny return Optional
 */
public class OptionalWithStreamsDemo {

    public static void main(String[] args) {
        System.out.println("========================================");
        System.out.println("   OPTIONAL WITH STREAMS DEMO");
        System.out.println("========================================\n");

        List<Optional<String>> optionals = Arrays.asList(
                Optional.of("Alice"),
                Optional.empty(),
                Optional.of("Bob"),
                Optional.empty(),
                Optional.of("Charlie")
        );

        // ============================================
        // 1. Stream of Optionals - Java 9+ way
        // ============================================
        System.out.println("--- 1. flatMap(Optional::stream) - Java 9+ ---");

        List<String> names = optionals.stream()
                .flatMap(Optional::stream)
                .collect(Collectors.toList());
        System.out.println("Unwrapped: " + names + "\n");


        // ============================================
        // 2. Java 8 equivalent
        // ============================================
        System.out.println("--- 2. Java 8 Equivalent ---");

        List<String> namesJava8 = optionals.stream()
                .filter(Optional::isPresent)
                .map(Optional::get)
                .collect(Collectors.toList());
        System.out.println("Unwrapped (Java 8): " + namesJava8 + "\n");


        // ============================================
        // 3. Find cities for users
        // ============================================
        System.out.println("--- 3. Optional in Stream Pipeline ---");

        List<Integer> userIds = Arrays.asList(1, 2, 3, 4, 5);

        List<String> cities = userIds.stream()
                .map(OptionalWithStreamsDemo::findUser)
                .flatMap(opt -> opt.map(List::of).orElse(List.of()).stream()) // Java 8 compatible
                .map(User::getCity)
                .collect(Collectors.toList());
        System.out.println("Cities found: " + cities + "\n");


        // ============================================
        // 4. findFirst / findAny return Optional
        // ============================================
        System.out.println("--- 4. Stream Operations Returning Optional ---");

        List<String> allNames = Arrays.asList("Alice", "Bob", "Charlie", "David");

        Optional<String> firstLong = allNames.stream()
                .filter(s -> s.length() > 4)
                .findFirst();
        System.out.println("findFirst(length > 4): " + firstLong);

        Optional<String> anyB = allNames.stream()
                .filter(s -> s.startsWith("B"))
                .findAny();
        System.out.println("findAny(startsWith B): " + anyB);

        List<Integer> numbers = Arrays.asList(45, 12, 78, 3, 67);
        Optional<Integer> min = numbers.stream().min(Integer::compareTo);
        Optional<Integer> max = numbers.stream().max(Integer::compareTo);
        System.out.println("min: " + min + ", max: " + max);

        Optional<Integer> sum = numbers.stream().reduce(Integer::sum);
        System.out.println("reduce sum: " + sum + "\n");


        // ============================================
        // 5. Sum optional integers
        // ============================================
        System.out.println("--- 5. Sum Optional Integers ---");

        List<Optional<Integer>> optNumbers = Arrays.asList(
                Optional.of(10),
                Optional.empty(),
                Optional.of(20),
                Optional.empty(),
                Optional.of(30)
        );

        int total = optNumbers.stream()
                .flatMap(opt -> opt.map(Arrays::asList).orElse(Arrays.asList()).stream())
                .mapToInt(Integer::intValue)
                .sum();
        System.out.println("Sum of present values: " + total + "\n");


        // ============================================
        // 6. Optional.stream() (Java 9+)
        // ============================================
        System.out.println("--- 6. Optional.stream() Demo ---");
        System.out.println("Optional.of("Hello").stream() → Stream[Hello]");
        System.out.println("Optional.empty().stream()     → Stream[]");
        System.out.println("Useful for: list.stream().map(this::find).flatMap(Optional::stream)");


        System.out.println("\n========================================");
        System.out.println("   END OF OPTIONAL WITH STREAMS DEMO");
        System.out.println("========================================");
    }

    static Optional<User> findUser(int id) {
        if (id == 1) return Optional.of(new User("Alice", "New York"));
        if (id == 3) return Optional.of(new User("Charlie", "Boston"));
        if (id == 5) return Optional.of(new User("Eve", "Chicago"));
        return Optional.empty();
    }
}

class User {
    private String name;
    private String city;
    User(String n, String c) { name = n; city = c; }
    String getCity() { return city; }
}
