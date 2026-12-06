package optional.checking;

import java.util.Optional;

/**
 * CheckingPresenceDemo - Checking if Optional has a value
 *
 * Covers:
 * 1. isPresent()
 * 2. isEmpty()
 * 3. ifPresent()
 * 4. ifPresentOrElse()
 * 5. Anti-pattern: isPresent + get
 */
public class CheckingPresenceDemo {

    public static void main(String[] args) {
        System.out.println("========================================");
        System.out.println("    CHECKING VALUE PRESENCE DEMO");
        System.out.println("========================================\n");

        Optional<String> present = Optional.of("Alice");
        Optional<String> empty = Optional.empty();

        // ============================================
        // 1. isPresent()
        // ============================================
        System.out.println("--- 1. isPresent() ---");
        System.out.println("present.isPresent(): " + present.isPresent());
        System.out.println("empty.isPresent():   " + empty.isPresent());
        System.out.println();


        // ============================================
        // 2. isEmpty() (Java 11+)
        // ============================================
        System.out.println("--- 2. isEmpty() ---");
        System.out.println("present.isEmpty(): " + present.isEmpty());
        System.out.println("empty.isEmpty():   " + empty.isEmpty());
        System.out.println();


        // ============================================
        // 3. ifPresent()
        // ============================================
        System.out.println("--- 3. ifPresent() ---");

        System.out.println("With value:");
        present.ifPresent(name -> System.out.println("  Hello, " + name + "!"));

        System.out.println("Without value:");
        empty.ifPresent(name -> System.out.println("  Hello, " + name + "!"));
        System.out.println("  (nothing printed)\n");


        // ============================================
        // 4. ifPresentOrElse() (Java 9+)
        // ============================================
        System.out.println("--- 4. ifPresentOrElse() ---");

        System.out.println("With value:");
        present.ifPresentOrElse(
                name -> System.out.println("  Welcome, " + name + "!"),
                () -> System.out.println("  Guest user")
        );

        System.out.println("Without value:");
        empty.ifPresentOrElse(
                name -> System.out.println("  Welcome, " + name + "!"),
                () -> System.out.println("  Guest user")
        );
        System.out.println();


        // ============================================
        // 5. Anti-Pattern: isPresent + get
        // ============================================
        System.out.println("--- 5. Anti-Pattern vs Good Practice ---");

        // ❌ BAD: isPresent + get (verbose!)
        System.out.println("❌ BAD - isPresent + get:");
        Optional<String> optName = Optional.of("Bob");
        if (optName.isPresent()) {
            System.out.println("  Name: " + optName.get());
        } else {
            System.out.println("  Name: Unknown");
        }

        // ✅ GOOD: ifPresentOrElse
        System.out.println("\n✅ GOOD - ifPresentOrElse:");
        optName.ifPresentOrElse(
                name -> System.out.println("  Name: " + name),
                () -> System.out.println("  Name: Unknown")
        );

        // ✅ GOOD: orElse
        System.out.println("\n✅ GOOD - orElse:");
        String name = optName.orElse("Unknown");
        System.out.println("  Name: " + name);


        System.out.println("\n========================================");
        System.out.println("    END OF CHECKING PRESENCE DEMO");
        System.out.println("========================================");
    }
}
