# Module 1: Default Methods in Java Interfaces

## 1. Introduction
Prior to Java 8, interfaces could only contain abstract methods (methods without a body). Any class implementing an interface was forced to provide an implementation for all its methods.

Java 8 introduced **Default Methods**, allowing interfaces to have methods with a concrete (defined) implementation. These are defined using the `default` keyword.

## 2. Why Were Default Methods Introduced?
The primary motivation behind default methods was **Backward Compatibility** and **Interface Retrofitting**.

Imagine a popular library with an interface `Vehicle` implemented by hundreds of different classes across various projects. If the library creators wanted to add a new method `startAlarm()` to the `Vehicle` interface, every single class implementing `Vehicle` would instantly break until the developers provided an implementation for `startAlarm()`.

Default methods elegantly solve this problem. By providing a default implementation in the interface itself, existing classes continue to work without modification, while new classes can choose to override the default behavior if needed.

## 3. Syntax and Basic Example

```java
public interface Vehicle {
    // Abstract method (existing behavior)
    void drive();

    // Default method (new in Java 8)
    default void soundHorn() {
        System.out.println("Beep Beep!");
    }
}
```

```java
public class Car implements Vehicle {
    @Override
    public void drive() {
        System.out.println("Car is moving");
    }
    
    // Note: No need to implement soundHorn(), it is inherited automatically.
}
```

## 4. Real-World Example: The Collection API
The biggest beneficiary of default methods was Java's own `Collection` API. To support Functional Programming (specifically the Stream API), Java needed to add new methods like `stream()` and `forEach()` to core interfaces like `List`, `Set`, and `Collection`.

Instead of breaking millions of lines of legacy enterprise code, Java added them as default methods.

```java
// A simplified look at how forEach was added to java.lang.Iterable
public interface Iterable<T> {
    Iterator<T> iterator();
    
    // Added in Java 8 without breaking old lists and sets
    default void forEach(Consumer<? super T> action) {
        Objects.requireNonNull(action);
        for (T t : this) {
            action.accept(t);
        }
    }
}
```

## 5. Handling Multiple Inheritance (The Diamond Problem)
Because a Java class can implement multiple interfaces, what happens if two interfaces provide a default method with the exact same signature?

```java
public interface Engine {
    default void start() {
        System.out.println("Engine starting...");
    }
}

public interface Radio {
    default void start() {
        System.out.println("Radio playing...");
    }
}
```

If a class `SmartCar` implements both `Engine` and `Radio`, the Java compiler will throw an error because it doesn't know which `start()` method to inherit. This is a variation of the classic "Diamond Problem".

**The Solution:** The implementing class *must* override the method to resolve the ambiguity. It can provide its own completely new implementation, or it can explicitly call one of the interface's default methods using the `super` keyword.

```java
public class SmartCar implements Engine, Radio {
    @Override
    public void start() {
        // Explicitly choosing the Engine's start method
        Engine.super.start();
        
        // And optionally doing something else
        System.out.println("SmartCar dashboard is ready.");
    }
}
```

## 6. Static Methods in Interfaces (Bonus)
Alongside default methods, Java 8 also allowed **static methods** inside interfaces. These are similar to default methods but they belong to the interface itself and cannot be overridden by implementing classes. They are typically used for utility or helper methods.

```java
public interface MathUtil {
    static int add(int a, int b) {
        return a + b;
    }
}
```
*(Called using the interface name: `MathUtil.add(5, 10);`)*

## 7. Key Takeaways
*   **Keyword:** Use `default` to define them in an interface.
*   **Purpose:** Enables adding new features to interfaces (Interface Retrofitting) without breaking existing implementations.
*   **Overriding:** Implementing classes *can* override default methods, but are not *forced* to.
*   **Conflict Resolution:** If multiple interfaces provide the same default method, the implementing class *must* override it to resolve the compilation error.