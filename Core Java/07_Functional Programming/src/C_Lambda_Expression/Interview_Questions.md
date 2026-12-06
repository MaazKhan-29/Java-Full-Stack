# Lambda Expression - Interview Questions

This document contains frequently asked interview questions on Lambda Expressions, ranging from beginner to advanced level.

---

# Beginner Level

## 1. What is a Lambda Expression?

A Lambda Expression is a concise way to implement the single abstract method of a Functional Interface.

It was introduced in Java 8 to reduce boilerplate code and support Functional Programming.

---

## 2. Why were Lambda Expressions introduced?

Before Java 8, developers used Anonymous Classes for one-time implementations.

Although useful, Anonymous Classes required a lot of unnecessary boilerplate code.

Lambda Expressions simplify these implementations by allowing developers to write only the method body.

---

## 3. What is the syntax of a Lambda Expression?

```java
(parameters) -> { body }
```

Example

```java
(a, b) -> a + b
```

---

## 4. Can a Lambda Expression exist without a Functional Interface?

No.

A Lambda Expression always targets a Functional Interface because the compiler must know which abstract method it is implementing.

---

## 5. Which Java version introduced Lambda Expressions?

Java 8.

---

## 6. Which operator is used in Lambda Expressions?

The `->` operator.

It is called the **Lambda Operator**.

---

## 7. What is a Functional Interface?

A Functional Interface is an interface containing exactly one abstract method.

Lambda Expressions can only be used with Functional Interfaces.

---

## 8. Can Lambda Expressions have multiple parameters?

Yes.

```java
(a, b) -> a + b
```

---

## 9. Can Lambda Expressions return values?

Yes.

```java
(a, b) -> a + b
```

The return keyword is optional for a single expression.

---

## 10. Can Lambda Expressions have multiple statements?

Yes.

```java
(a, b) -> {

    int sum = a + b;

    return sum;

};
```

---

# Intermediate Level

## 11. Difference between Anonymous Class and Lambda Expression?

| Anonymous Class | Lambda Expression |
|-----------------|-------------------|
| Introduced in Java 1.1 | Introduced in Java 8 |
| Creates an anonymous class | Implements a Functional Interface's abstract method |
| More boilerplate | Less boilerplate |
| Can extend classes | Cannot extend classes |
| Can implement any interface | Works only with Functional Interfaces |

---

## 12. Does a Lambda Expression create a separate class?

No.

It uses the JVM's `invokedynamic` mechanism instead of generating a separate anonymous class.

---

## 13. What is `invokedynamic`?

`invokedynamic` is a JVM instruction introduced in Java 7.

Java 8 uses it to efficiently implement Lambda Expressions at runtime.

---

## 14. What is Type Inference?

Type Inference allows the compiler to determine parameter types automatically.

Instead of

```java
(int a, int b) -> a + b
```

developers usually write

```java
(a, b) -> a + b
```

---

## 15. What are effectively final variables?

Variables whose values are assigned only once.

They can be accessed inside Lambda Expressions.

Example

```java
int x = 10;

Runnable r = () -> System.out.println(x);
```

Valid because `x` is never modified.

---

## 16. Why must captured variables be effectively final?

Because local variables are stored on the stack.

The Lambda may execute after the enclosing method has finished.

To ensure consistency, Java captures the variable's value instead of allowing later modifications.

---

## 17. Can a Lambda Expression access instance variables?

Yes.

It can access:

- Instance variables
- Static variables
- Final variables
- Effectively final local variables

---

## 18. Can Lambda Expressions throw exceptions?

Yes.

However, checked exceptions must be declared or handled according to the Functional Interface's method signature.

---

## 19. Can constructors be written inside Lambda Expressions?

No.

Lambda Expressions only provide the implementation of an abstract method.

---

## 20. Can Lambda Expressions override multiple methods?

No.

A Lambda implements exactly one abstract method.

---

# Advanced Level

## 21. What does `this` refer to inside a Lambda Expression?

Inside a Lambda Expression,

`this`

refers to the enclosing class object.

Unlike Anonymous Classes, Lambdas do not create a new `this` context.

---

## 22. What does `this` refer to inside an Anonymous Class?

It refers to the Anonymous Class object itself.

---

## 23. Are Lambda Expressions objects?

Not directly.

A Lambda Expression is an expression.

At runtime, the JVM creates an object implementing the target Functional Interface.

---

## 24. Can Lambda Expressions extend a class?

No.

They work only with Functional Interfaces.

---

## 25. Can Lambda Expressions implement multiple interfaces?

No.

Each Lambda targets exactly one Functional Interface.

---

## 26. Can Lambda Expressions be serialized?

Only if the target Functional Interface extends `Serializable`.

Otherwise, no.

---

## 27. Can Lambda Expressions have generic parameters?

Yes.

Example

```java
Function<String, Integer> length = str -> str.length();
```

---

## 28. Which is faster: Anonymous Class or Lambda Expression?

Generally, Lambda Expressions are more efficient because they use `invokedynamic` instead of generating additional anonymous class files.

---

## 29. Are Lambda Expressions thread-safe?

A Lambda itself is not inherently thread-safe.

Thread safety depends on whether the code inside the Lambda accesses shared mutable state.

---

## 30. Where are Lambda Expressions commonly used?

- Stream API
- Collections Framework
- Comparator
- Runnable
- ExecutorService
- CompletableFuture
- Event Handling
- Custom Functional Interfaces

---

# Common Coding Questions

## Q1. Write a Lambda Expression to add two numbers.

```java
(a, b) -> a + b
```

---

## Q2. Write a Lambda Expression to print "Hello".

```java
() -> System.out.println("Hello");
```

---

## Q3. Write a Comparator using Lambda.

```java
Comparator<Integer> comparator = (a, b) -> a - b;
```

---

## Q4. Convert this Anonymous Class into a Lambda.

Anonymous Class

```java
Runnable r = new Runnable() {

    @Override
    public void run() {
        System.out.println("Running...");
    }

};
```

Lambda

```java
Runnable r = () -> System.out.println("Running...");
```

---

# Frequently Asked One-Liners

### Can Lambda Expressions replace Anonymous Classes?

Only when the Anonymous Class implements a Functional Interface.

---

### Can Lambda Expressions replace normal classes?

No.

---

### Can Lambda Expressions have constructors?

No.

---

### Can Lambda Expressions have fields?

No.

---

### Which operator is used in Method References?

`::`

---

### Which operator is used in Lambda Expressions?

`->`

---

### Can Lambda Expressions work with interfaces having two abstract methods?

No.

Only Functional Interfaces are supported.

---

# Interview Tips

- Explain **why** Lambda Expressions were introduced before discussing syntax.
- Mention **Functional Interfaces** whenever talking about Lambdas.
- Be prepared to explain **invokedynamic**, **Type Inference**, and **effectively final variables**.
- Know the difference between **Anonymous Classes** and **Lambda Expressions**.
- Understand how **Method References** relate to Lambda Expressions.

---

# Key Takeaways

- Lambda Expressions simplify implementations of Functional Interfaces.
- They reduce boilerplate code and improve readability.
- They rely on `invokedynamic` for efficient runtime implementation.
- Understanding their internal working helps answer advanced interview questions confidently.