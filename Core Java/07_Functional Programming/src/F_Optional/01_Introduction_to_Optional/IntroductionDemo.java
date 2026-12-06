package optional.introduction;

import java.util.Optional;

/**
 * IntroductionDemo - Understanding Optional in Java
 *
 * Covers:
 * 1. The NullPointerException problem
 * 2. What is Optional?
 * 3. Optional as return type
 * 4. Before vs After Optional
 */
public class IntroductionDemo {

    public static void main(String[] args) {
        System.out.println("========================================");
        System.out.println("     OPTIONAL - INTRODUCTION");
        System.out.println("========================================\n");

        // ============================================
        // 1. The NPE Problem
        // ============================================
        System.out.println("--- 1. The NullPointerException Problem ---");
        String nullName = null;
        try {
            int length = nullName.length();  // 💥 NPE!
        } catch (NullPointerException e) {
            System.out.println("Caught NPE: " + e.getMessage());
        }

        // Defensive null check (verbose!)
        String result = (nullName != null) ? nullName.toUpperCase() : "Unknown";
        System.out.println("With null check: " + result + "\n");


        // ============================================
        // 2. What is Optional?
        // ============================================
        System.out.println("--- 2. What is Optional? ---");

        // Optional with value
        Optional<String> present = Optional.of("Alice");
        System.out.println("Optional.of("Alice"): " + present);

        // Optional empty
        Optional<String> empty = Optional.empty();
        System.out.println("Optional.empty(): " + empty);

        // Optional that might be null
        String maybeNull = null;
        Optional<String> nullable = Optional.ofNullable(maybeNull);
        System.out.println("Optional.ofNullable(null): " + nullable + "\n");


        // ============================================
        // 3. Before vs After Optional
        // ============================================
        System.out.println("--- 3. Before vs After Optional ---");

        // BEFORE: Nested null checks
        System.out.println("BEFORE (nested null checks):");
        User user = findUserOldWay(1);
        if (user != null) {
            Address address = user.getAddress();
            if (address != null) {
                String city = address.getCity();
                if (city != null) {
                    System.out.println("  City: " + city.toUpperCase());
                } else {
                    System.out.println("  City: Unknown");
                }
            } else {
                System.out.println("  City: Unknown");
            }
        } else {
            System.out.println("  City: Unknown");
        }

        // AFTER: Clean Optional chaining
        System.out.println("\nAFTER (Optional chaining):");
        Optional<User> optUser = findUserNewWay(1);
        String city = optUser
                .flatMap(User::getAddress)
                .map(Address::getCity)
                .map(String::toUpperCase)
                .orElse("Unknown");
        System.out.println("  City: " + city + "\n");


        // ============================================
        // 4. Optional as Return Type
        // ============================================
        System.out.println("--- 4. Optional as Return Type ---");

        // Good: Returning Optional
        Optional<String> foundName = findNameById(1);
        System.out.println("Found name: " + foundName.orElse("Not found"));

        Optional<String> notFound = findNameById(999);
        System.out.println("Not found: " + notFound.orElse("Not found"));


        System.out.println("\n========================================");
        System.out.println("     END OF INTRODUCTION DEMO");
        System.out.println("========================================");
    }

    // Old way - returns null (dangerous!)
    static User findUserOldWay(int id) {
        if (id == 1) {
            return new User("Alice", new Address("New York"));
        }
        return null;
    }

    // New way - returns Optional (safe!)
    static Optional<User> findUserNewWay(int id) {
        if (id == 1) {
            return Optional.of(new User("Alice", new Address("New York")));
        }
        return Optional.empty();
    }

    // Good practice: return Optional
    static Optional<String> findNameById(int id) {
        if (id == 1) return Optional.of("Alice");
        return Optional.empty();
    }
}

// Helper classes
class User {
    private String name;
    private Address address;
    User(String name, Address address) { this.name = name; this.address = address; }
    Optional<Address> getAddress() { return Optional.ofNullable(address); }
}

class Address {
    private String city;
    Address(String city) { this.city = city; }
    String getCity() { return city; }
}
