# Functional Interfaces in Java

> Understanding the foundation of lambda expressions in Java.

---

## Table of Contents

- [What is a Functional Interface?](#what-is-a-functional-interface)
- [The `@FunctionalInterface` Annotation](#the-functionalinterface-annotation)
- [Rules & Constraints](#rules--constraints)
- [Creating Custom Functional Interfaces](#creating-custom-functional-interfaces)
- [Default and Static Methods](#default-and-static-methods)
- [Common Examples](#common-examples)
- [Quick Reference](#quick-reference)

---

## What is a Functional Interface?

A **Functional Interface** is an interface that contains **exactly one abstract method**. It can have any number of `default` and `static` methods.

Functional interfaces are the **target type** for lambda expressions and method references. When you write a lambda, the compiler matches it to a functional interface.

```java
// This is a functional interface
public interface Runnable {
    void run();  // Only ONE abstract method
}

// This is also a functional interface
public interface Comparator<T> {
    int compare(T o1, T o2);  // Only ONE abstract method
}
```

### Why Do We Need Them?

Lambda expressions don't have a type by themselves. They need a **target type** — and that target type is always a functional interface.

```java
// The lambda () -> System.out.println("Hello") 
// is assigned to the functional interface Runnable
Runnable task = () -> System.out.println("Hello");
```

---

## The `@FunctionalInterface` Annotation

The `@FunctionalInterface` annotation is **optional** but **highly recommended**. It serves two purposes:

1. **Documentation** — Clearly signals the interface is meant for lambdas
2. **Compiler Check** — Prevents accidental addition of a second abstract method

```java
@FunctionalInterface
public interface Calculator {
    int operate(int a, int b);
}
```

### What Happens If You Break the Rule?

```java
@FunctionalInterface
public interface BrokenInterface {
    void methodOne();
    void methodTwo();  // ❌ Compilation Error!
                       // "Multiple non-overriding abstract methods found"
}
```

---

## Rules & Constraints

| Rule | Description |
|------|-------------|
| **One Abstract Method** | Must contain exactly one abstract method |
| **Default Methods OK** | Can have any number of `default` methods |
| **Static Methods OK** | Can have any number of `static` methods |
| **Object Methods OK** | Methods from `Object` class (like `toString()`) don't count |
| **Inheritance** | An interface extending a functional interface remains functional IF it doesn't add new abstract methods |

### Object Methods Don't Count

```java
@FunctionalInterface
public interface CustomInterface {
    void doWork();  // The ONE abstract method

    // These don't count toward the abstract method limit
    String toString();        // From Object
    boolean equals(Object o); // From Object
    int hashCode();           // From Object
}
```

### Inheriting Functional Interfaces

```java
@FunctionalInterface
public interface BaseOperation {
    int calculate(int a, int b);
}

// Still functional - no new abstract method added
@FunctionalInterface
public interface AdvancedOperation extends BaseOperation {
    default void printResult(int result) {
        System.out.println("Result: " + result);
    }
}
```

---

## Creating Custom Functional Interfaces

### Example 1: Simple Calculator

```java
@FunctionalInterface
public interface Calculator {
    int operate(int a, int b);
}

// Usage
Calculator add = (a, b) -> a + b;
Calculator subtract = (a, b) -> a - b;
Calculator multiply = (a, b) -> a * b;

System.out.println(add.operate(10, 5));      // 15
System.out.println(subtract.operate(10, 5)); // 5
System.out.println(multiply.operate(10, 5));  // 50
```

### Example 2: String Transformer

```java
@FunctionalInterface
public interface StringTransformer {
    String transform(String input);
}

// Usage
StringTransformer toUpper = s -> s.toUpperCase();
StringTransformer addPrefix = s -> "Mr. " + s;

System.out.println(toUpper.transform("john"));     // JOHN
System.out.println(addPrefix.transform("Smith"));  // Mr. Smith
```

### Example 3: Validator with Generics

```java
@FunctionalInterface
public interface Validator<T> {
    boolean isValid(T item);
}

// Usage
Validator<String> notEmpty = s -> s != null && !s.isEmpty();
Validator<Integer> isPositive = n -> n > 0;

System.out.println(notEmpty.isValid("Hello"));   // true
System.out.println(isPositive.isValid(-5));      // false
```

---

## Default and Static Methods

Functional interfaces can include `default` and `static` methods without breaking the contract.

```java
@FunctionalInterface
public interface Calculator {

    // The single abstract method
    int operate(int a, int b);

    // Default method - doesn't break functional interface rule
    default void printOperation(String name, int a, int b) {
        System.out.println(name + "(" + a + ", " + b + ") = " + operate(a, b));
    }

    // Static helper method
    static Calculator constant(int value) {
        return (a, b) -> value;
    }
}

// Usage
Calculator add = (a, b) -> a + b;
add.printOperation("Addition", 5, 3);  // Addition(5, 3) = 8

Calculator alwaysTen = Calculator.constant(10);
System.out.println(alwaysTen.operate(1, 2));  // 10
```

---

## Common Examples

### Runnable

```java
@FunctionalInterface
public interface Runnable {
    void run();
}

// Usage
Runnable task = () -> System.out.println("Running...");
new Thread(task).start();
```

### Comparator

```java
@FunctionalInterface
public interface Comparator<T> {
    int compare(T o1, T o2);
}

// Usage
Comparator<String> byLength = (s1, s2) -> s1.length() - s2.length();
```

### ActionListener

```java
@FunctionalInterface
public interface ActionListener {
    void actionPerformed(ActionEvent e);
}

// Usage
button.addActionListener(e -> {
    System.out.println("Button clicked!");
});
```

---

## Quick Reference

```java
// Functional Interface Definition
@FunctionalInterface
public interface MyInterface {
    ReturnType methodName(Parameters...);  // Exactly ONE abstract method

    // Optional: default methods
    default void defaultMethod() { }

    // Optional: static methods
    static void staticMethod() { }
}

// Key Points to Remember
// ✓ Exactly 1 abstract method
// ✓ Any number of default/static methods
// ✓ Object class methods don't count
// ✓ @FunctionalInterface annotation is optional but recommended
// ✓ Lambda expressions target functional interfaces
```

---

## Resources

- [Java Documentation - Functional Interfaces](https://docs.oracle.com/javase/8/docs/api/java/lang/FunctionalInterface.html)

---

## License

This documentation is provided as-is for educational purposes.
