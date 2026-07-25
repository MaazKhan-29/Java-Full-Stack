# Lambda Expression Implementation

A Lambda Expression provides the implementation of the single abstract method of a Functional Interface.

This chapter demonstrates how Lambda Expressions are used in different scenarios, from basic examples to real-world applications.

---

# Example 1: No Parameter

## Functional Interface

```java
@FunctionalInterface
interface Greeting {

    void greet();

}
```

## Lambda Expression

```java
public class Main {

    public static void main(String[] args) {

        Greeting greeting = () -> System.out.println("Hello, Java!");

        greeting.greet();

    }

}
```

### Output

```
Hello, Java!
```

---

# Example 2: One Parameter

## Functional Interface

```java
@FunctionalInterface
interface Message {

    void print(String name);

}
```

## Lambda Expression

```java
public class Main {

    public static void main(String[] args) {

        Message message = name -> System.out.println("Welcome " + name);

        message.print("Maaz");

    }

}
```

### Output

```
Welcome Maaz
```

---

# Example 3: Multiple Parameters

## Functional Interface

```java
@FunctionalInterface
interface Addition {

    int add(int a, int b);

}
```

## Lambda Expression

```java
public class Main {

    public static void main(String[] args) {

        Addition addition = (a, b) -> a + b;

        System.out.println(addition.add(10, 20));

    }

}
```

### Output

```
30
```

---

# Example 4: Multiple Statements

```java
Addition addition = (a, b) -> {

    System.out.println("Adding Numbers...");

    return a + b;

};

System.out.println(addition.add(15, 25));
```

### Output

```
Adding Numbers...
40
```

---

# Example 5: Runnable

Before Java 8:

```java
Runnable runnable = new Runnable() {

    @Override
    public void run() {
        System.out.println("Thread Running...");
    }

};
```

Using Lambda:

```java
Runnable runnable = () -> System.out.println("Thread Running...");

new Thread(runnable).start();
```

---

# Example 6: Comparator

Before Java 8:

```java
Comparator<Integer> comparator = new Comparator<Integer>() {

    @Override
    public int compare(Integer a, Integer b) {
        return a - b;
    }

};
```

Using Lambda:

```java
Comparator<Integer> comparator = (a, b) -> a - b;
```

---

# Example 7: Sorting a List

```java
import java.util.*;

public class Main {

    public static void main(String[] args) {

        List<Integer> numbers = Arrays.asList(40, 10, 30, 20);

        numbers.sort((a, b) -> a - b);

        System.out.println(numbers);

    }

}
```

### Output

```
[10, 20, 30, 40]
```

---

# Example 8: forEach()

```java
import java.util.*;

public class Main {

    public static void main(String[] args) {

        List<String> names = Arrays.asList("Ali", "John", "Sara");

        names.forEach(name -> System.out.println(name));

    }

}
```

### Output

```
Ali
John
Sara
```

---

# Example 9: Filtering Even Numbers

```java
import java.util.*;

public class Main {

    public static void main(String[] args) {

        List<Integer> numbers = Arrays.asList(1,2,3,4,5,6);

        numbers.stream()
               .filter(n -> n % 2 == 0)
               .forEach(System.out::println);

    }

}
```

### Output

```
2
4
6
```

This example demonstrates how Lambda Expressions are commonly used with the Stream API.

---

# Example 10: Real-World Scenario

Suppose an e-commerce application needs to calculate the total price after applying a discount.

```java
@FunctionalInterface
interface Discount {

    double apply(double price);

}
```

```java
public class Main {

    public static void main(String[] args) {

        Discount discount = price -> price * 0.90;

        System.out.println(discount.apply(1000));

    }

}
```

### Output

```
900.0
```

---

# Common Applications

Lambda Expressions are frequently used with:

- Stream API
- Collections Framework
- Comparator
- Runnable
- Event Handling
- Executor Framework
- CompletableFuture
- Custom Functional Interfaces

---

# Implementation Evolution

```
Separate Class
        │
        ▼
Anonymous Class
        │
        ▼
Lambda Expression
        │
        ▼
Method Reference
        │
        ▼
Stream API
```

Each stage reduces boilerplate and improves readability while keeping the behavior unchanged.

---

# Key Takeaways

- Lambda Expressions provide concise implementations of Functional Interfaces.
- They eliminate unnecessary boilerplate code.
- They are widely used throughout modern Java APIs.
- Mastering Lambda Expressions is essential before learning Method References and the Stream API.