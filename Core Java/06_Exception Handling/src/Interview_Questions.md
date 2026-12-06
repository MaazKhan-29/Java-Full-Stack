# Java Exception Handling Interview Questions

## Table of Contents

- Basic Level
- Intermediate Level
- Advanced Level
- Scenario-Based Questions
- Frequently Asked Questions

---

# Basic Level

## 1. What is an Exception in Java?

An exception is an event that occurs during program execution and disrupts the normal flow of the program.

---

## 2. What is Exception Handling?

Exception Handling is a mechanism that allows developers to detect, handle, and recover from runtime errors without terminating the application abruptly.

---

## 3. What is the difference between an Error and an Exception?

| Error | Exception |
|--------|-----------|
| Serious JVM problem | Recoverable problem |
| Cannot usually be handled | Can be handled |
| Caused by JVM | Caused by application or external resources |
| Example: OutOfMemoryError | Example: IOException |

---

## 4. What is the purpose of the `try` block?

The `try` block contains code that might throw an exception.

---

## 5. Can a `try` block exist without a `catch` block?

Yes.

A `try` block can be followed by a `finally` block without a `catch` block.

Example:

```java
try {
    // code
}
finally {
    // cleanup
}
```

---

## 6. Can a `catch` block exist without a `try` block?

No.

Every `catch` block must be associated with a `try` block.

---

## 7. Can a `try` block exist without a `finally` block?

Yes.

---

## 8. Is the `finally` block always executed?

Yes, except in cases like:

- JVM shutdown
- `System.exit()`
- Fatal JVM crash

---

## 9. What is the difference between `throw` and `throws`?

| throw | throws |
|--------|---------|
| Used to explicitly throw an exception | Used to declare exceptions |
| Inside method body | Method declaration |
| Throws one exception object | Can declare multiple exceptions |

---

## 10. What is Exception Propagation?

If an exception is not handled in the current method, it is automatically passed to the calling method.

---

# Intermediate Level

## 11. What are Checked Exceptions?

Checked exceptions are verified by the compiler and must be handled or declared.

Examples:

- IOException
- SQLException
- InterruptedException

---

## 12. What are Unchecked Exceptions?

Unchecked exceptions occur during runtime and inherit from RuntimeException.

Examples:

- NullPointerException
- ArithmeticException
- NumberFormatException

---

## 13. Why are Runtime Exceptions called Unchecked Exceptions?

Because the compiler does not verify whether they are handled.

---

## 14. What is Multi-Catch?

Multi-Catch allows multiple exception types to be handled using a single catch block.

```java
catch(IOException | SQLException e)
```

---

## 15. What is Nested Try-Catch?

A try block inside another try block.

---

## 16. What is Try-With-Resources?

A feature introduced in Java 7 that automatically closes resources implementing the AutoCloseable interface.

---

## 17. What is a Custom Exception?

A user-defined exception created by extending Exception or RuntimeException.

---

## 18. Why should we avoid catching generic `Exception`?

Because it hides the actual exception type and makes debugging more difficult.

---

## 19. Why should we avoid empty catch blocks?

Because exceptions are silently ignored, making bugs difficult to detect.

---

## 20. Which exceptions should be logged?

All unexpected exceptions should be logged with meaningful messages instead of being ignored.

---

# Advanced Level

## 21. Can we have multiple catch blocks?

Yes.

Java executes only the first matching catch block.

---

## 22. Can finally block modify the return value?

Yes.

Although possible, it is considered bad practice because it reduces code readability.

---

## 23. Can constructors throw exceptions?

Yes.

Constructors can throw checked or unchecked exceptions.

---

## 24. Can static blocks throw exceptions?

Static blocks cannot throw checked exceptions directly.

---

## 25. Can main() throw exceptions?

Yes.

```java
public static void main(String[] args) throws Exception
```

---

## 26. What happens if no catch block matches?

The exception propagates to the caller.

If nobody handles it, the JVM terminates the program.

---

## 27. Which class is the root of the Exception Hierarchy?

Throwable

---

## 28. What are the direct subclasses of Throwable?

- Error
- Exception

---

## 29. Should we catch Error?

Generally, No.

Errors represent serious JVM problems.

---

## 30. Which exception is thrown when dividing by zero?

ArithmeticException

---

# Scenario-Based Questions

## Q1.

Why shouldn't we use Exception Handling for normal program flow?

### Answer

Exceptions are expensive because creating exception objects and stack traces consumes additional memory and CPU time.

Exception handling should only be used for exceptional situations.

---

## Q2.

Which is better?

```java
catch(Exception e)
```

or

```java
catch(IOException e)
```

### Answer

Specific exceptions should always be preferred.

They improve readability and make debugging easier.

---

## Q3.

Which block executes first?

```java
try
catch
finally
```

### Answer

Execution order:

```
try
↓

catch (if exception occurs)
↓

finally
```

---

## Q4.

When should we create a Custom Exception?

### Answer

Create custom exceptions whenever application-specific business rules need meaningful error reporting.

Example:

- InvalidAgeException
- InsufficientBalanceException
- InvalidTransactionException

---

# Frequently Asked Questions

- What is Exception Handling?
- Explain Java Exception Hierarchy.
- Difference between Error and Exception.
- Difference between Checked and Unchecked Exceptions.
- Difference between throw and throws.
- Explain finally block.
- Explain try-with-resources.
- Explain Exception Propagation.
- Explain Custom Exceptions.
- Why should we avoid catching generic Exception?
- Why should we avoid empty catch blocks?
- What are Runtime Exceptions?
- What is Multi-Catch?
- What is Nested Try-Catch?