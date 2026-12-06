package optional.bestpractices;

import java.util.Optional;
import java.util.OptionalInt;

/**
 * BestPracticesDemo - Optional dos and don'ts
 *
 * Covers:
 * 1. ✅ DO: Use as return type
 * 2. ❌ DON'T: Use as field
 * 3. ❌ DON'T: Use as parameter
 * 4. ❌ DON'T: get() without check
 * 5. ❌ DON'T: Return null from Optional method
 * 6. ✅ DO: Chain operations
 * 7. ✅ DO: Use orElseGet for expensive defaults
 * 8. ✅ DO: Use primitive optionals
 */
public class BestPracticesDemo {

    public static void main(String[] args) {
        System.out.println("========================================");
        System.out.println("   OPTIONAL BEST PRACTICES DEMO");
        System.out.println("========================================\n");

        // ============================================
        // 1. ✅ DO: Use as return type
        // ============================================
        System.out.println("--- 1. ✅ DO: Optional as Return Type ---");

        Optional<String> found = findUserName(1);
        System.out.println("Found user: " + found.orElse("Not found"));

        Optional<String> notFound = findUserName(99);
        System.out.println("Not found:  " + notFound.orElse("Not found") + "\n");


        // ============================================
        // 2. ❌ DON'T: Use as field
        // ============================================
        System.out.println("--- 2. ❌ DON'T: Optional as Field ---");
        System.out.println("❌ BAD:");
        System.out.println("  class User {");
        System.out.println("      private Optional<String> email;  // Don't!");
        System.out.println("  }");
        System.out.println("\n✅ GOOD:");
        System.out.println("  class User {");
        System.out.println("      private String email;  // Plain field");
        System.out.println("      public Optional<String> getEmail() {");
        System.out.println("          return Optional.ofNullable(email);");
        System.out.println("      }");
        System.out.println("  }\n");


        // ============================================
        // 3. ❌ DON'T: Use as parameter
        // ============================================
        System.out.println("--- 3. ❌ DON'T: Optional as Parameter ---");
        System.out.println("❌ BAD:");
        System.out.println("  void process(Optional<String> name) { ... }");
        System.out.println("  process(Optional.of("Alice"));  // Verbose!");
        System.out.println("\n✅ GOOD:");
        System.out.println("  void process(String name) { ... }");
        System.out.println("  void process() { ... }  // Overloaded\n");


        // ============================================
        // 4. ❌ DON'T: get() without check
        // ============================================
        System.out.println("--- 4. ❌ DON'T: get() Without Check ---");

        Optional<String> empty = Optional.empty();
        try {
            String bad = empty.get();  // ❌ DANGEROUS!
        } catch (Exception e) {
            System.out.println("❌ get() on empty: " + e.getClass().getSimpleName());
        }

        // ✅ Safe alternatives
        System.out.println("✅ orElse:       " + empty.orElse("Default"));
        System.out.println("✅ orElseGet:    " + empty.orElseGet(() -> "Lazy Default"));
        System.out.println("✅ orElseThrow:  throws custom exception\n");


        // ============================================
        // 5. ❌ DON'T: Return null from Optional method
        // ============================================
        System.out.println("--- 5. ❌ DON'T: Return null from Optional Method ---");
        System.out.println("❌ BAD:");
        System.out.println("  Optional<String> find() {");
        System.out.println("      if (notFound) return null;  // NEVER!");
        System.out.println("      return Optional.of("value");");
        System.out.println("  }");
        System.out.println("\n✅ GOOD:");
        System.out.println("  Optional<String> find() {");
        System.out.println("      if (notFound) return Optional.empty();");
        System.out.println("      return Optional.of("value");");
        System.out.println("  }\n");


        // ============================================
        // 6. ✅ DO: Chain operations
        // ============================================
        System.out.println("--- 6. ✅ DO: Chain Operations ---");

        String city = findUser(1)
                .filter(u -> u.getAge() >= 18)
                .flatMap(User::getAddress)
                .map(Address::getCity)
                .orElse("Unknown");
        System.out.println("Chained result: " + city + "\n");


        // ============================================
        // 7. ✅ DO: Use orElseGet for expensive defaults
        // ============================================
        System.out.println("--- 7. ✅ DO: Use orElseGet for Expensive Defaults ---");

        System.out.println("❌ BAD - orElse always computes:");
        Optional<String> present = Optional.of("Config");
        String result1 = present.orElse(expensiveOperation());
        System.out.println("  Result: " + result1 + " (expensive op was called!)\n");

        System.out.println("✅ GOOD - orElseGet is lazy:");
        String result2 = present.orElseGet(() -> expensiveOperation());
        System.out.println("  Result: " + result2 + " (expensive op NOT called!)\n");


        // ============================================
        // 8. ✅ DO: Use primitive optionals
        // ============================================
        System.out.println("--- 8. ✅ DO: Use Primitive Optionals ---");

        System.out.println("❌ BAD - Boxing:");
        Optional<Integer> boxed = Optional.of(42);
        System.out.println("  Optional<Integer>: " + boxed);

        System.out.println("\n✅ GOOD - No boxing:");
        OptionalInt primitive = OptionalInt.of(42);
        System.out.println("  OptionalInt: " + primitive);


        System.out.println("\n========================================");
        System.out.println("   END OF BEST PRACTICES DEMO");
        System.out.println("========================================");
    }

    // ✅ Good: Return Optional
    static Optional<String> findUserName(int id) {
        if (id == 1) return Optional.of("Alice");
        return Optional.empty();
    }

    static Optional<User> findUser(int id) {
        if (id == 1) return Optional.of(new User("Alice", 25, new Address("New York")));
        return Optional.empty();
    }

    static String expensiveOperation() {
        System.out.println("    [expensiveOperation() called]");
        return "Expensive Default";
    }
}

class User {
    private String name;
    private int age;
    private Address address;
    User(String n, int a, Address addr) { name = n; age = a; address = addr; }
    int getAge() { return age; }
    Optional<Address> getAddress() { return Optional.ofNullable(address); }
}

class Address {
    private String city;
    Address(String c) { city = c; }
    String getCity() { return city; }
}
