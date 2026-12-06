# Functional Interface Implementation

A Functional Interface can be implemented in multiple ways. As Java evolved, newer implementation techniques were introduced to reduce boilerplate code and improve readability.

---

# Evolution of Implementation

```text
Concrete Class
      ↓
Anonymous Class
      ↓
Lambda Expression
      ↓
Method Reference
```

---

# 1. Using a Concrete Class

A separate class is created that implements the Functional Interface.

### Example

```java
@FunctionalInterface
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

### Advantages

- Easy to understand.
- Suitable for reusable implementations.

### Disadvantages

- Requires creating an extra class.
- Increases boilerplate code.

---

# 2. Using an Anonymous Class

Instead of creating a separate class, Java allows creating an unnamed class directly while creating the object.

### Example

```java
Greeting g = new Greeting() {

    @Override
    public void greet() {
        System.out.println("Hello");
    }

};
```

### Advantages

- No separate class required.
- Useful for one-time implementations.

### Disadvantages

- Still verbose.
- Difficult to read for larger implementations.

> **Note:** Anonymous Classes are covered in detail in the **Anonymous_Class** topic.

---

# 3. Using a Lambda Expression

Java 8 introduced Lambda Expressions to remove unnecessary boilerplate code.

### Example

```java
Greeting g = () -> System.out.println("Hello");
```

### Advantages

- Short and concise.
- Easy to read.
- Ideal for Functional Interfaces.

### Disadvantages

- Works only with Functional Interfaces.

> **Note:** Lambda Expressions are covered in detail in the **Lambda_Expression** folder.

---

# 4. Using a Method Reference

If a Lambda Expression only calls an existing method, it can often be replaced with a Method Reference.

### Example

```java
Greeting g = Main::printGreeting;
```

```java
public static void printGreeting() {
    System.out.println("Hello");
}
```

### Advantages

- Even shorter than Lambda.
- Improves readability.

### Disadvantages

- Can only be used in specific situations.

> **Note:** Method References are covered in detail in the **Lambda_Expression/Method_Reference.md** topic.

---

# Comparison

| Implementation | Extra Class | Boilerplate | Readability | Java Version |
|----------------|------------|------------|------------|-------------|
| Concrete Class | ✅ Yes | High | Medium | Java 1 |
| Anonymous Class | ❌ No | Medium | Medium | Java 1.1 |
| Lambda Expression | ❌ No | Low | High | Java 8 |
| Method Reference | ❌ No | Very Low | Very High | Java 8 |

---

# Key Takeaways

- A Functional Interface can be implemented in multiple ways.
- Java gradually reduced boilerplate code through new implementation techniques.
- Lambda Expressions and Method References require a Functional Interface.
- Understanding the evolution from Concrete Class → Anonymous Class → Lambda → Method Reference helps in understanding modern Java development.