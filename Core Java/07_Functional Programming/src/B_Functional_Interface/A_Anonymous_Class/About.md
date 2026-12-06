# Anonymous Class

## Introduction

An **Anonymous Class** is a class **without a name** that is declared and instantiated at the same time.

It is mainly used when an object is required for **one-time use**, eliminating the need to create a separate class.

Anonymous Classes were introduced in **Java 1.1** to reduce the number of small implementation classes and make the code more concise.

---

# Why Was Anonymous Class Introduced?

Before Java 1.1, implementing an interface or extending a class required creating a separate class.

Example:

```java
interface Greeting {
    void greet();
}

class GreetingImpl implements Greeting {

    @Override
    public void greet() {
        System.out.println("Hello");
    }

}

public class Main {

    public static void main(String[] args) {

        Greeting g = new GreetingImpl();
        g.greet();

    }

}
```

Although the implementation is used only once, a separate class (`GreetingImpl`) must still be created.

This increases:

- Number of classes
- Boilerplate code
- Maintenance effort

To solve this problem, Java introduced **Anonymous Classes**.

---

# Definition

An **Anonymous Class** is a local class that **has no name** and is created **at the time of object creation**.

It is generally used for **single-use implementations** of:

- Interfaces
- Abstract Classes
- Concrete Classes

---

# Characteristics

- Has no class name.
- Created and instantiated in a single statement.
- Used for one-time implementations.
- Cannot have constructors because it has no name.
- Can access members of the enclosing class.
- Can access local variables that are **final or effectively final**.
- Can extend only one class.
- Can implement only one interface at a time.

---

# Where Can Anonymous Classes Be Used?

Anonymous Classes can be created using:

## 1. Interface

```java
new InterfaceName() {
    // Implementation
};
```

---

## 2. Abstract Class

```java
new AbstractClassName() {
    // Implementation
};
```

---

## 3. Concrete Class

```java
new ClassName() {
    // Override methods
};
```

---

# Advantages

- No need to create a separate implementation class.
- Suitable for one-time use.
- Reduces the number of small classes.
- Improves code locality by keeping the implementation close to where it is used.

---

# Limitations

- Cannot declare constructors.
- Difficult to reuse.
- Less readable for large implementations.
- Not suitable for complex business logic.
- Every new Anonymous Class creates a new class behind the scenes.

---

# Common Use Cases

Anonymous Classes are commonly used with:

- Runnable
- Comparator
- Event Listeners
- Timers
- Callbacks
- Functional Interfaces (before Java 8)

---

# Anonymous Class vs Normal Class

| Normal Class | Anonymous Class |
|---------------|-----------------|
| Has a class name | No class name |
| Can be reused | Generally single-use |
| Constructor allowed | No constructor |
| Separate source code | Declared where needed |
| Better for large implementations | Better for short implementations |

---

# Relationship with Lambda Expression

Before Java 8, Anonymous Classes were the preferred way to provide one-time implementations of Functional Interfaces.

Example:

```java
Runnable r = new Runnable() {

    @Override
    public void run() {
        System.out.println("Running...");
    }

};
```

Java 8 introduced **Lambda Expressions**, allowing the same implementation to be written more concisely.

```java
Runnable r = () -> System.out.println("Running...");
```

Thus, Lambda Expressions can be viewed as a more concise alternative to Anonymous Classes **when working with Functional Interfaces**.

---

# Interview Points

- Anonymous Classes were introduced in Java 1.1.
- They are classes without names.
- They are created and instantiated simultaneously.
- They are intended for one-time use.
- They can extend one class or implement one interface.
- They cannot have constructors.
- Lambda Expressions replace Anonymous Classes only for Functional Interfaces.

---

# Key Takeaways

- Anonymous Classes reduce the need for small implementation classes.
- They are ideal for one-time implementations.
- They are widely used with interfaces, abstract classes, and event handling.
- Understanding Anonymous Classes makes it much easier to understand Lambda Expressions.