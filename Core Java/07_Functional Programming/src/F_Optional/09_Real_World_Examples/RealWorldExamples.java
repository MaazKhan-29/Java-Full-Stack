package optional.realworld;

import java.util.*;
import java.util.stream.Collectors;

/**
 * RealWorldExamples - Practical Optional usage patterns
 *
 * Scenarios:
 * 1. Repository Pattern
 * 2. Configuration Reader
 * 3. Null-Safe Chaining
 * 4. API Response Handling
 */
public class RealWorldExamples {

    public static void main(String[] args) {
        System.out.println("========================================");
        System.out.println("    OPTIONAL REAL WORLD EXAMPLES");
        System.out.println("========================================\n");

        UserRepository repo = new UserRepository();
        ConfigReader config = new ConfigReader();

        // ============================================
        // 1. Repository Pattern
        // ============================================
        System.out.println("--- 1. Repository Pattern ---");

        UserService service = new UserService(repo);

        System.out.println("Get user 1: " + service.getUserOrThrow(1L));
        System.out.println("Get email 1: " + service.getUserEmail(1L));

        System.out.println("Update email for user 1:");
        service.updateEmail(1L, "alice.new@example.com");
        System.out.println("New email: " + service.getUserEmail(1L));

        System.out.println("User 99 not found:");
        try {
            service.getUserOrThrow(99L);
        } catch (RuntimeException e) {
            System.out.println("  " + e.getMessage());
        }
        System.out.println();


        // ============================================
        // 2. Configuration Reader
        // ============================================
        System.out.println("--- 2. Configuration Reader ---");

        System.out.println("Host: " + config.getString("server.host").orElse("localhost"));
        System.out.println("Port: " + config.getInt("server.port").orElse(8080));
        System.out.println("Timeout: " + config.getInt("connection.timeout").orElse(30));
        System.out.println("Missing key: " + config.getString("missing.key").orElse("default-value"));
        System.out.println();


        // ============================================
        // 3. Null-Safe Chaining
        // ============================================
        System.out.println("--- 3. Null-Safe Deep Navigation ---");

        User userWithAddress = repo.findById(1L).orElse(null);
        User userWithoutAddress = repo.findById(2L).orElse(null);

        // Old way
        System.out.println("Old way (null checks):");
        String cityOld = getCityOldWay(userWithAddress);
        System.out.println("  User 1 city: " + cityOld);

        // New way
        System.out.println("\nNew way (Optional chain):");
        String cityNew = getCityNewWay(userWithAddress);
        System.out.println("  User 1 city: " + cityNew);

        String cityMissing = getCityNewWay(userWithoutAddress);
        System.out.println("  User 2 city: " + cityMissing + "\n");


        // ============================================
        // 4. API Response Handling
        // ============================================
        System.out.println("--- 4. API Response Handling ---");

        ApiClient api = new ApiClient();

        String displayName = api.fetchProfile("123")
                .map(UserProfile::getDisplayName)
                .map(String::trim)
                .filter(name -> !name.isEmpty())
                .orElse("Anonymous User");
        System.out.println("Profile 123: " + displayName);

        String missingProfile = api.fetchProfile("999")
                .map(UserProfile::getDisplayName)
                .orElse("Anonymous User");
        System.out.println("Profile 999: " + missingProfile + "\n");


        // ============================================
        // 5. Summary
        // ============================================
        System.out.println("--- Key Patterns ---");
        System.out.println("1. Repository.findById() → Optional<Entity>");
        System.out.println("2. Service.orElseThrow() → Required entity");
        System.out.println("3. Config.getX().orElse(default) → With fallback");
        System.out.println("4. Optional chain → Null-safe navigation");
        System.out.println("5. API.map().orElse() → Safe response handling");


        System.out.println("\n========================================");
        System.out.println("    END OF REAL WORLD EXAMPLES");
        System.out.println("========================================");
    }

    // Old way: nested null checks
    static String getCityOldWay(User user) {
        if (user != null) {
            Address addr = user.getAddress().orElse(null);
            if (addr != null) {
                return addr.getCity();
            }
        }
        return "Unknown";
    }

    // New way: Optional chain
    static String getCityNewWay(User user) {
        return Optional.ofNullable(user)
                .flatMap(User::getAddress)
                .map(Address::getCity)
                .orElse("Unknown");
    }
}

// ===== Repository Pattern =====
class UserRepository {
    private Map<Long, User> users = new HashMap<>();

    UserRepository() {
        users.put(1L, new User(1L, "Alice", "alice@example.com",
                new Address("New York", "USA")));
        users.put(2L, new User(2L, "Bob", "bob@example.com", null));
    }

    Optional<User> findById(Long id) {
        return Optional.ofNullable(users.get(id));
    }

    Optional<User> findByEmail(String email) {
        return users.values().stream()
                .filter(u -> u.getEmail().equals(email))
                .findFirst();
    }

    void save(User user) {
        users.put(user.getId(), user);
    }
}

class UserService {
    private UserRepository repo;
    UserService(UserRepository repo) { this.repo = repo; }

    User getUserOrThrow(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new RuntimeException("User " + id + " not found"));
    }

    String getUserEmail(Long id) {
        return repo.findById(id)
                .map(User::getEmail)
                .orElse("no-email@example.com");
    }

    void updateEmail(Long id, String newEmail) {
        repo.findById(id).ifPresent(user -> {
            user.setEmail(newEmail);
            repo.save(user);
        });
    }
}

// ===== Config Reader =====
class ConfigReader {
    private Properties props = new Properties();

    ConfigReader() {
        props.setProperty("server.host", "api.example.com");
        props.setProperty("server.port", "8080");
    }

    Optional<String> getString(String key) {
        return Optional.ofNullable(props.getProperty(key));
    }

    OptionalInt getInt(String key) {
        String value = props.getProperty(key);
        if (value == null) return OptionalInt.empty();
        try {
            return OptionalInt.of(Integer.parseInt(value));
        } catch (NumberFormatException e) {
            return OptionalInt.empty();
        }
    }
}

// ===== API Client =====
class ApiClient {
    Optional<UserProfile> fetchProfile(String userId) {
        if ("999".equals(userId)) return Optional.empty();  // Not found
        return Optional.of(new UserProfile("  John Doe  "));
    }
}

// ===== Domain Models =====
class User {
    private Long id;
    private String name;
    private String email;
    private Address address;

    User(Long id, String name, String email, Address address) {
        this.id = id; this.name = name; this.email = email; this.address = address;
    }

    Long getId() { return id; }
    String getEmail() { return email; }
    Optional<Address> getAddress() { return Optional.ofNullable(address); }
    void setEmail(String email) { this.email = email; }

    @Override
    public String toString() { return name + "(" + id + ")"; }
}

class Address {
    private String city;
    private String country;
    Address(String city, String country) { this.city = city; this.country = country; }
    String getCity() { return city; }
}

class UserProfile {
    private String displayName;
    UserProfile(String name) { this.displayName = name; }
    String getDisplayName() { return displayName; }
}
