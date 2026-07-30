package optional.creating;

import java.util.Optional;

/**
 * CreatingOptionalDemo - All ways to create Optional in Java
 *
 * Covers:
 * 1. Optional.of() - for non-null values
 * 2. Optional.ofNullable() - for possibly null values
 * 3. Optional.empty() - explicit empty
 */
public class CreatingOptionalDemo {

    public static void main(String[] args) {
        System.out.println("========================================");
        System.out.println("      CREATING OPTIONAL DEMO");
        System.out.println("========================================\n");

        // ============================================
        // 1. Optional.of() - Non-null only
        // ============================================
        System.out.println("--- 1. Optional.of() ---");

        Optional<String> name = Optional.of("Alice");
        System.out.println("Optional.of("Alice"): " + name);

        // This will throw NullPointerException!
        System.out.println("Optional.of(null) → throws NPE:");
        try {
            Optional<String> bad = Optional.of(null);
        } catch (NullPointerException e) {
            System.out.println("  ❌ Caught: " + e.getClass().getSimpleName());
        }
        System.out.println();


        // ============================================
        // 2. Optional.ofNullable() - Might be null
        // ============================================
        System.out.println("--- 2. Optional.ofNullable() ---");

        Optional<String> fromValue = Optional.ofNullable("Hello");
        System.out.println("ofNullable("Hello"): " + fromValue);

        Optional<String> fromNull = Optional.ofNullable(null);
        System.out.println("ofNullable(null):      " + fromNull);

        // Simulating database result
        String dbResult = queryDatabase();  // Might return null
        Optional<String> safeResult = Optional.ofNullable(dbResult);
        System.out.println("ofNullable(dbResult):  " + safeResult);
        System.out.println();


        // ============================================
        // 3. Optional.empty() - Explicit empty
        // ============================================
        System.out.println("--- 3. Optional.empty() ---");

        Optional<String> explicitEmpty = Optional.empty();
        System.out.println("Optional.empty(): " + explicitEmpty);

        // Common pattern in methods
        System.out.println("\nfindUser(1):  " + findUser(1));
        System.out.println("findUser(99): " + findUser(99));
        System.out.println();


        // ============================================
        // 4. Comparison Table
        // ============================================
        System.out.println("--- 4. Comparison ---");

        String guaranteed = "Definitely not null";
        String mightBeNull = maybeNull();

        System.out.println("Guaranteed value → Optional.of():         " + Optional.of(guaranteed));
        System.out.println("Might be null    → Optional.ofNullable(): " + Optional.ofNullable(mightBeNull));
        System.out.println("Not found        → Optional.empty():      " + Optional.empty());


        System.out.println("\n========================================");
        System.out.println("      END OF CREATING OPTIONAL DEMO");
        System.out.println("========================================");
    }

    // Simulates a database query that might return null
    static String queryDatabase() {
        return null;  // Simulating no result
    }

    // Method returning Optional
    static Optional<String> findUser(int id) {
        if (id == 1) {
            return Optional.of("Alice");
        }
        return Optional.empty();  // Explicit empty
    }

    // Might return null
    static String maybeNull() {
        return Math.random() > 0.5 ? "Value" : null;
    }
}
