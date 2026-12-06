# Lambda Expression Syntax

A Lambda Expression consists of three main parts:

```java
(parameters) -> { body }
```

```
(parameters)   ->   { body }
      │              │
      │              └── Method implementation
      │
      └──────────────── Parameters of the abstract method
```

The `->` symbol is called the **Lambda Operator**.

It separates the **parameter list** from the **implementation**.

---

# General Syntax

```java
(parameters) -> {

    // Statements

};
```

---

# Syntax Components

## 1. Parameters

The parameters are the inputs of the abstract method.

```java
(int a, int b)
```

or

```java
(a, b)
```

The compiler can often determine the data types automatically using **Type Inference**.

---

## 2. Lambda Operator (`->`)

The arrow operator separates:

- Parameters
- Method implementation

Example:

```java
(a, b) -> a + b
```

---

## 3. Body

The body contains the implementation of the abstract method.

Example:

```java
() -> {

    System.out.println("Hello");

}
```

---

# Different Lambda Syntaxes

## 1. No Parameter

```java
() -> System.out.println("Hello");
```

Used when the abstract method accepts no arguments.

---

## 2. One Parameter

```java
name -> System.out.println(name);
```

Parentheses are optional when there is only one parameter.

It can also be written as:

```java
(name) -> System.out.println(name);
```

Both are valid.

---

## 3. Multiple Parameters

```java
(a, b) -> System.out.println(a + b);
```

Parentheses are mandatory when there are multiple parameters.

---

# Single Statement Body

When the body contains only one statement, curly braces can be omitted.

```java
x -> System.out.println(x);
```

---

# Multiple Statements

When there are multiple statements, curly braces are required.

```java
(a, b) -> {

    int sum = a + b;

    System.out.println(sum);

};
```

---

# Returning a Value

If the body has a single expression, Java automatically returns the value.

```java
(a, b) -> a + b
```

Equivalent to

```java
(a, b) -> {

    return a + b;

};
```

---

# Type Inference

Java automatically determines parameter types in most cases.

Instead of

```java
(int a, int b) -> a + b
```

developers usually write

```java
(a, b) -> a + b
```

The compiler already knows the parameter types from the Functional Interface.

---

# Valid Examples

### No Parameter

```java
() -> System.out.println("Welcome");
```

---

### One Parameter

```java
name -> System.out.println(name);
```

---

### Two Parameters

```java
(a, b) -> System.out.println(a + b);
```

---

### Returning a Value

```java
(a, b) -> a + b
```

---

### Multiple Statements

```java
(a, b) -> {

    int sum = a + b;

    System.out.println(sum);

    return sum;

};
```

---

# Invalid Examples

## Missing Parentheses

```java
a, b -> a + b
```

❌ Invalid

Correct

```java
(a, b) -> a + b
```

---

## Missing Curly Braces

```java
(a, b) ->

int sum = a + b;

return sum;
```

❌ Invalid

Correct

```java
(a, b) -> {

    int sum = a + b;

    return sum;

};
```

---

# Syntax Evolution

## Normal Class

```java
class GreetingImpl implements Greeting {

    @Override
    public void greet() {

        System.out.println("Hello");

    }

}
```

↓

## Anonymous Class

```java
Greeting g = new Greeting() {

    @Override
    public void greet() {

        System.out.println("Hello");

    }

};
```

↓

## Lambda Expression

```java
Greeting g = () -> System.out.println("Hello");
```

Notice how each step removes unnecessary boilerplate while keeping the behavior the same.

---

# Quick Rules

- `()` are required for zero or multiple parameters.
- Parentheses are optional for one parameter.
- `->` separates parameters from the implementation.
- Curly braces are optional for a single statement.
- Curly braces are required for multiple statements.
- `return` is optional for a single expression.
- Lambda Expressions work only with Functional Interfaces.

---

# Key Takeaways

- A Lambda Expression consists of parameters, the lambda operator, and a body.
- Java supports concise syntax through type inference.
- The syntax can often be shortened without changing behavior.
- Understanding the syntax makes writing Stream API code much easier.