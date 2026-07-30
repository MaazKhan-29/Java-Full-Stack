package optional.retrieving;

import java.util.Optional;

/**
 * RetrievingValuesDemo - Extracting values from Optional
 *
 * Covers:
 * 1. get() - unsafe, avoid
 * 2. orElse() - simple default
 * 3. orElseGet() - lazy default
 * 4. orElseThrow() - required value
 * 5. or() - alternative Optional
 */
public class RetrievingValuesDemo {

    public static void main(String[] args) {
        System.out.println("========================================");
        System.out.println("     RETRIEVING VALUES DEMO");
        System.out.println("========================================\n");

        Optional<String> present = Optional.of("Alice");
        Optional<String> empty = Optional.empty();

        // ============================================
        // 1. get() - UNSAFE, avoid!
        // ============================================
        System.out.println("--- 1. get() - Unsafe ---");
        System.out.println("present.get(): " + present.get());

        System.out.println("empty.get() → throws exception:");
        try {
            empty.get();
        } catch (Exception e) {
            System.out.println("  ❌ Caught: " + e.getClass().getSimpleName() + " - " + e.getMessage());
        }
        System.out.println("⚠️  Avoid get(). Use orElse/orElseGet/orElseThrow instead!\n");


        // ============================================
        // 2. orElse() - Simple default
        // ============================================
        System.out.println("--- 2. orElse() ---");
        System.out.println("present.orElse("Guest"): " + present.orElse("Guest"));
        System.out.println("empty.orElse("Guest"):   " + empty.orElse("Guest"));

        // Note: default is ALWAYS evaluated
        System.out.println("\nNote: orElse always evaluates default:");
        String result = present.orElse(expensiveOperation());
        System.out.println("  Result: " + result + " (expensiveOperation was called even though value exists!)\n");


        // ============================================
        // 3. orElseGet() - Lazy default
        // ============================================
        System.out.println("--- 3. orElseGet() - Lazy ---");
        System.out.println("present.orElseGet(...) → value exists, supplier NOT called:");
        String lazyResult = present.orElseGet(() -> expensiveOperation());
        System.out.println("  Result: " + lazyResult);

        System.out.println("\nempty.orElseGet(...) → value missing, supplier called:");
        String lazyEmpty = empty.orElseGet(() -> expensiveOperation());
        System.out.println("  Result: " + lazyEmpty + "\n");


        // ============================================
        // 4. orElseThrow() - Required value
        // ============================================
        System.out.println("--- 4. orElseThrow() ---");

        System.out.println("present.orElseThrow():");
        try {
            String required = present.orElseThrow();
            System.out.println("  Result: " + required);
        } catch (Exception e) {
            System.out.println("  Exception: " + e.getMessage());
        }

        System.out.println("\nempty.orElseThrow(() -> new RuntimeException(...)):");
        try {
            empty.orElseThrow(() -> new RuntimeException("Value is required!"));
        } catch (RuntimeException e) {
            System.out.println("  ❌ Caught: " + e.getMessage());
        }
        System.out.println();


        // ============================================
        // 5. or() - Alternative Optional (Java 9+)
        // ============================================
        System.out.println("--- 5. or() ---");

        Optional<String> primary = Optional.empty();
        Optional<String> backup = Optional.of("Backup Value");

        Optional<String> orResult = primary.or(() -> backup);
        System.out.println("empty.or(() -> backup): " + orResult);

        Optional<String> presentOr = present.or(() -> backup);
        System.out.println("present.or(() -> backup): " + presentOr + "\n");


        // ============================================
        // Summary
        // ============================================
        System.out.println("--- Summary ---");
        System.out.println("Use orElse()      → Simple, cheap default");
        System.out.println("Use orElseGet()   → Expensive default (lazy)");
        System.out.println("Use orElseThrow() → Value is required");
        System.out.println("Use or()          → Alternative Optional");
        System.out.println("Avoid get()       → Unsafe, throws if empty");


        System.out.println("\n========================================");
        System.out.println("     END OF RETRIEVING VALUES DEMO");
        System.out.println("========================================");
    }

    static String expensiveOperation() {
        System.out.println("  [expensiveOperation() called - doing heavy work...]");
        return "Expensive Default";
    }
}
