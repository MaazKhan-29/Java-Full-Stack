# 09 - Real World Examples

> Practical scenarios where Optional shines in real applications.

---

## Table of Contents

- [Repository Pattern](#repository-pattern)
- [Configuration Reader](#configuration-reader)
- [Null-Safe Chaining](#null-safe-chaining)
- [API Response Handling](#api-response-handling)
- [Best Practice Summary](#best-practice-summary)

---

## Repository Pattern

The most common use case — database/repository methods returning Optional.

```java
public interface UserRepository {
    Optional<User> findById(Long id);
    Optional<User> findByEmail(String email);
    List<User> findAll();
}

// Service layer
public class UserService {
    private UserRepository repository;

    public User getUserOrThrow(Long id) {
        return repository.findById(id)
            .orElseThrow(() -> new UserNotFoundException(id));
    }

    public String getUserEmail(Long id) {
        return repository.findById(id)
            .map(User::getEmail)
            .orElse("no-email@example.com");
    }

    public void updateEmail(Long id, String newEmail) {
        repository.findById(id).ifPresent(user -> {
            user.setEmail(newEmail);
            repository.save(user);
        });
    }
}
```

---

## Configuration Reader

Reading config values that might not exist.

```java
public class ConfigReader {
    private Properties properties;

    public Optional<String> getString(String key) {
        return Optional.ofNullable(properties.getProperty(key));
    }

    public OptionalInt getInt(String key) {
        String value = properties.getProperty(key);
        if (value == null) return OptionalInt.empty();
        try {
            return OptionalInt.of(Integer.parseInt(value));
        } catch (NumberFormatException e) {
            return OptionalInt.empty();
        }
    }

    // Usage
    int timeout = config.getInt("connection.timeout")
        .orElse(30);  // Default 30 seconds

    String host = config.getString("server.host")
        .orElse("localhost");
}
```

---

## Null-Safe Chaining

Deep object navigation without NPE.

```java
// Before: Pyramid of doom
String city = null;
if (user != null) {
    Address addr = user.getAddress();
    if (addr != null) {
        city = addr.getCity();
    }
}

// After: Clean Optional chain
String city = Optional.ofNullable(user)
    .flatMap(User::getAddress)
    .map(Address::getCity)
    .orElse("Unknown");
```

---

## API Response Handling

Handling potentially null API responses.

```java
public class ApiClient {
    public Optional<UserProfile> fetchProfile(String userId) {
        try {
            Response response = httpClient.get("/users/" + userId);
            if (response.getStatus() == 404) {
                return Optional.empty();
            }
            return Optional.of(response.getBodyAs(UserProfile.class));
        } catch (Exception e) {
            return Optional.empty();
        }
    }
}

// Usage
String displayName = apiClient.fetchProfile("123")
    .map(UserProfile::getDisplayName)
    .map(name -> name.trim())
    .filter(name -> !name.isEmpty())
    .orElse("Anonymous User");
```

---

## Best Practice Summary

```java
// ✅ Repository returns Optional
Optional<User> user = userRepo.findById(id);

// ✅ Service handles absence
User u = user.orElseThrow(() -> new NotFoundException());

// ✅ Chain transformations
String city = user
    .flatMap(User::getAddress)
    .map(Address::getCity)
    .orElse("Unknown");

// ✅ Config with default
int timeout = config.getInt("timeout").orElse(30);

// ✅ API response handling
String name = api.fetch(id)
    .map(User::getName)
    .orElse("Anonymous");
```

---

## End of Optional Section

Congratulations! You've completed the Optional learning path.

**Key Takeaways:**
1. Optional is for **return types** only
2. Never return `null` from Optional methods
3. Avoid `get()` — use `orElse`, `orElseGet`, `orElseThrow`
4. Chain `map`, `filter`, `flatMap` for clean code
5. Use primitive optionals (`OptionalInt`, etc.) for numbers

---

## Resources

- [Java Optional Documentation](https://docs.oracle.com/javase/8/docs/api/java/util/Optional.html)

---

## License

This documentation is provided as-is for educational purposes.
