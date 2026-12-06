# Built-in Functional Interfaces Selection Guide

## Introduction

Java provides several Built-in Functional Interfaces in the `java.util.function` package.

Since many of them appear similar, beginners often get confused about which one to use.

This guide helps you select the correct Functional Interface based on your requirement.

---

# Step 1: Do You Need an Input?

```
                 Start
                    │
        ┌───────────┴───────────┐
        │                       │
      No Input               Input Required
        │                       │
        ▼                       ▼
    Supplier                Go to Step 2
```

### Example

Need to generate an OTP.

```java
Supplier<String>
```

Need to create a new object.

```java
Supplier<Student>
```

---

# Step 2: Do You Need to Return a Value?

```
              Input Available
                     │
        ┌────────────┴────────────┐
        │                         │
     No Return               Return Required
        │                         │
        ▼                         ▼
    Consumer                 Go to Step 3
```

### Example

Print a message.

```java
Consumer<String>
```

Save data to a database.

```java
Consumer<Employee>
```

---

# Step 3: Should the Return Value Be Boolean?

```
            Return Required
                   │
       ┌───────────┴───────────┐
       │                       │
    Boolean               Other Value
       │                       │
       ▼                       ▼
  Predicate               Go to Step 4
```

### Example

Check voting eligibility.

```java
Predicate<Integer>
```

Validate email format.

```java
Predicate<String>
```

---

# Step 4: Are Input and Output the Same Type?

```
         Return Other Value
                 │
      ┌──────────┴──────────┐
      │                     │
     Yes                   No
      │                     │
      ▼                     ▼
UnaryOperator          Function
```

### Example

Convert text to uppercase.

```java
UnaryOperator<String>
```

Double a number.

```java
UnaryOperator<Integer>
```

Convert String to Integer.

```java
Function<String, Integer>
```

Convert Employee to EmployeeDTO.

```java
Function<Employee, EmployeeDTO>
```

---

# Step 5: Do You Need Two Inputs?

```
             Two Inputs?
                   │
          ┌────────┴────────┐
          │                 │
         Yes                No
          │
          ▼
     Choose Based on Output
```

---

## Two Inputs + No Return

```
BiConsumer<T, U>
```

Example

```java
(name, age) -> System.out.println(name + " : " + age)
```

---

## Two Inputs + Boolean

```
BiPredicate<T, U>
```

Example

```java
(password, confirmPassword)
```

Returns

```
true

or

false
```

---

## Two Inputs + Return Value

```
BiFunction<T, U, R>
```

Example

```java
(a, b) -> a + b
```

---

## Two Inputs + Same Return Type

```
BinaryOperator<T>
```

Example

```java
(a, b) -> Math.max(a, b)
```

---

# Decision Tree

```
Need Input?
        │
 ┌──────┴──────┐
 │             │
No            Yes
 │             │
 ▼             ▼
Supplier   Need Return?
               │
      ┌────────┴────────┐
      │                 │
     No                Yes
      │                 │
      ▼                 ▼
 Consumer        Boolean?
                      │
             ┌────────┴────────┐
             │                 │
            Yes               No
             │                 │
             ▼                 ▼
        Predicate      Same Output Type?
                             │
                   ┌─────────┴─────────┐
                   │                   │
                  Yes                 No
                   │                   │
                   ▼                   ▼
           UnaryOperator         Function
```

---

# Two-Input Decision Tree

```
Two Inputs?
      │
      ▼
Need Return?
      │
 ┌────┴────┐
 │         │
No        Yes
 │         │
 ▼         ▼
BiConsumer Boolean?
               │
      ┌────────┴────────┐
      │                 │
     Yes               No
      │                 │
      ▼                 ▼
 BiPredicate     Same Output Type?
                      │
             ┌────────┴────────┐
             │                 │
            Yes               No
             │                 │
             ▼                 ▼
      BinaryOperator      BiFunction
```

---

# Quick Selection Table

| Requirement | Interface |
|-------------|-----------|
| Generate a value | Supplier |
| Consume a value | Consumer |
| Validate a value | Predicate |
| Convert one type to another | Function |
| Modify a value while keeping the same type | UnaryOperator |
| Consume two values | BiConsumer |
| Validate two values | BiPredicate |
| Convert two values into one result | BiFunction |
| Operate on two values of the same type | BinaryOperator |

---

# Real-World Examples

| Requirement | Functional Interface |
|-------------|----------------------|
| Generate OTP | Supplier |
| Print Student Details | Consumer |
| Check Age Eligibility | Predicate |
| Convert String → Integer | Function |
| Convert String → Uppercase | UnaryOperator |
| Store Name & Salary | BiConsumer |
| Compare Two Passwords | BiPredicate |
| Add Two Numbers | BiFunction |
| Find Maximum of Two Integers | BinaryOperator |

---

# Common Mistakes

❌ Using `Function` when the output is `boolean`.

✔ Use `Predicate`.

---

❌ Using `Function<T, T>` for same input and output types.

✔ Use `UnaryOperator<T>`.

---

❌ Creating a custom Functional Interface for common operations.

✔ Prefer Java's Built-in Functional Interfaces.

---

❌ Using `BiFunction<T, T, T>` when all types are the same.

✔ Use `BinaryOperator<T>`.

---

# Interview Tips

- First identify:
    - Number of input parameters.
    - Return type.
- Then choose the appropriate Functional Interface.
- Prefer specialized interfaces (`UnaryOperator`, `BinaryOperator`) over generic ones (`Function`, `BiFunction`) when applicable.
- Use Built-in Functional Interfaces instead of creating custom ones for common tasks.

---

# Key Takeaways

- Choose a Functional Interface based on **inputs**, **output**, and **purpose**.
- `Supplier` supplies data.
- `Consumer` consumes data.
- `Predicate` validates data.
- `Function` transforms data.
- `UnaryOperator` and `BinaryOperator` are specialized forms of `Function` and `BiFunction`.
- Understanding the selection process is more valuable than memorizing interface names.