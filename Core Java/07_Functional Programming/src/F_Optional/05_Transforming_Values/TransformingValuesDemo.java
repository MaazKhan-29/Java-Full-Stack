package optional.transforming;

import java.util.Optional;

/**
 * TransformingValuesDemo - map, flatMap, filter on Optional
 *
 * Covers:
 * 1. map() - transform value
 * 2. flatMap() - avoid nested Optionals
 * 3. filter() - conditional keep
 * 4. Chaining operations
 */
public class TransformingValuesDemo {

    public static void main(String[] args) {
        System.out.println("========================================");
        System.out.println("    TRANSFORMING VALUES DEMO");
        System.out.println("========================================\n");

        Optional<String> name = Optional.of("Alice");
        Optional<String> empty = Optional.empty();

        // ============================================
        // 1. map()
        // ============================================
        System.out.println("--- 1. map() ---");

        Optional<String> upper = name.map(String::toUpperCase);
        System.out.println("map(toUpperCase): " + upper);

        Optional<Integer> length = name.map(String::length);
        System.out.println("map(length): " + length);

        Optional<Integer> emptyMap = empty.map(String::length);
        System.out.println("empty.map(length): " + emptyMap + "\n");


        // ============================================
        // 2. flatMap()
        // ============================================
        System.out.println("--- 2. flatMap() ---");

        // Without flatMap → nested Optional!
        Optional<Optional<String>> nested = name.map(n -> Optional.of(n.toUpperCase()));
        System.out.println("map (nested): " + nested);

        // With flatMap → flattened!
        Optional<String> flat = name.flatMap(n -> Optional.of(n.toUpperCase()));
        System.out.println("flatMap (flat): " + flat + "\n");

        // Real-world: chaining Optional-returning methods
        System.out.println("Chaining with flatMap:");
        String city = findUser(1)
                .flatMap(User::getAddress)
                .map(Address::getCity)
                .orElse("Unknown");
        System.out.println("  User 1 city: " + city);

        String noCity = findUser(99)
                .flatMap(User::getAddress)
                .map(Address::getCity)
                .orElse("Unknown");
        System.out.println("  User 99 city: " + noCity + "\n");


        // ============================================
        // 3. filter()
        // ============================================
        System.out.println("--- 3. filter() ---");

        Optional<String> longName = name.filter(n -> n.length() > 3);
        System.out.println("filter(length > 3): " + longName);

        Optional<String> veryLong = name.filter(n -> n.length() > 10);
        System.out.println("filter(length > 10): " + veryLong);

        Optional<String> emptyFilter = empty.filter(n -> n.length() > 3);
        System.out.println("empty.filter(...): " + emptyFilter + "\n");


        // ============================================
        // 4. Chaining Operations
        // ============================================
        System.out.println("--- 4. Chaining Operations ---");

        // Complex chain
        String result = findUserById(1)
                .filter(user -> user.getAge() >= 18)
                .flatMap(User::getAddress)
                .map(Address::getCity)
                .map(String::toUpperCase)
                .orElse("Unknown");
        System.out.println("Complex chain (user 1): " + result);

        String noResult = findUserById(2)
                .filter(user -> user.getAge() >= 18)
                .flatMap(User::getAddress)
                .map(Address::getCity)
                .orElse("Unknown");
        System.out.println("Complex chain (user 2): " + noResult + "\n");


        // ============================================
        // 5. Before vs After Optional Chain
        // ============================================
        System.out.println("--- 5. Null-Safe Deep Navigation ---");

        // Before: Pyramid of doom
        User user = findUserById(1).orElse(null);
        String oldWay = "Unknown";
        if (user != null) {
            Address addr = user.getAddress().orElse(null);
            if (addr != null) {
                String city = addr.getCity();
                if (city != null) {
                    oldWay = city.toUpperCase();
                }
            }
        }
        System.out.println("Old way (pyramid): " + oldWay);

        // After: Clean chain
        String newWay = findUserById(1)
                .flatMap(User::getAddress)
                .map(Address::getCity)
                .map(String::toUpperCase)
                .orElse("Unknown");
        System.out.println("New way (chain):   " + newWay);


        System.out.println("\n========================================");
        System.out.println("    END OF TRANSFORMING VALUES DEMO");
        System.out.println("========================================");
    }

    static Optional<User> findUser(int id) {
        if (id == 1) return Optional.of(new User("Alice", 25, new Address("New York")));
        return Optional.empty();
    }

    static Optional<User> findUserById(int id) {
        if (id == 1) return Optional.of(new User("Alice", 25, new Address("New York")));
        if (id == 2) return Optional.of(new User("Bob", 16, new Address("Boston")));
        return Optional.empty();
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
