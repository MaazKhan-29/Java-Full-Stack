# Method References in Java

> A concise way to refer to methods as lambda expressions.

---

## Table of Contents

- [What are Method References?](#what-are-method-references)
- [Types of Method References](#types-of-method-references)
  - [Static Method Reference](#1-static-method-reference)
  - [Instance Method on Specific Object](#2-instance-method-on-specific-object)
  - [Instance Method on Arbitrary Object](#3-instance-method-on-arbitrary-object-of-a-type)
  - [Constructor Reference](#4-constructor-reference)
- [Method Reference vs Lambda](#method-reference-vs-lambda)
- [Common Use Cases](#common-use-cases)
- [Limitations](#limitations)
- [Quick Reference](#quick-reference)

---

## What are Method References?

Method references are **shorthand notations** for lambda expressions that simply call an existing method. They make the code more readable and concise.

They use the `::` operator to separate the **class/object** from the **method name**.

```java
// Lambda
list.forEach(s -> System.out.println(s));

// Method Reference (shorter, cleaner)
list.forEach(System.out::println);
```

> **When to use:** Use method references when a lambda does nothing but call an existing method. Use lambdas when you need to perform additional logic.

---

## Types of Method References

### 1. Static Method Reference

**Syntax:** `ClassName::staticMethodName`

**When to use:** When you want to call a static method of a class.

```java
// Lambda
Function<String, Integer> parse = s -> Integer.parseInt(s);

// Method Reference
Function<String, Integer> parse = Integer::parseInt;

// More examples
Function<Double, Double> sqrt = Math::sqrt;
System.out.println(sqrt.apply(16.0));  // 4.0

BiFunction<Integer, Integer, Integer> max = Math::max;
System.out.println(max.apply(10, 20));  // 20
```

**Real-world example:**

```java
List<String> numbers = Arrays.asList("1", "2", "3");

// Convert strings to integers
List<Integer> ints = numbers.stream()
    .map(Integer::parseInt)  // Static method reference
    .collect(Collectors.toList());
// [1, 2, 3]
```

---

### 2. Instance Method on Specific Object

**Syntax:** `objectReference::instanceMethodName`

**When to use:** When you want to call an instance method on a specific, known object.

```java
String prefix = "Mr. ";

// Lambda
Function<String, String> addPrefix = s -> prefix.concat(s);

// Method Reference
Function<String, String> addPrefix = prefix::concat;

System.out.println(addPrefix.apply("Smith"));  // Mr. Smith
```

**Real-world example:**

```java
// Using System.out.println as a Consumer
List<String> names = Arrays.asList("Alice", "Bob");

// The object is System.out, the method is println
names.forEach(System.out::println);
// Alice
// Bob
```

**Another example:**

```java
LocalDate today = LocalDate.now();

// Lambda
Supplier<LocalDate> supplier = () -> today.plusDays(1);

// Method Reference
Supplier<LocalDate> tomorrow = today::plusDays;  // Wait - this won't work directly!
// Actually, we need a function that takes the days parameter:
UnaryOperator<LocalDate> addOneDay = today::plusDays;  // ❌ Type mismatch

// Correct approach - use a lambda or different interface
Function<Long, LocalDate> addDays = today::plusDays;
System.out.println(addDays.apply(1L));  // Tomorrow's date
```

---

### 3. Instance Method on Arbitrary Object of a Type

**Syntax:** `ClassName::instanceMethodName`

**When to use:** When you want to call an instance method on the **first parameter** of the lambda. The method is called on the object that is passed as input.

```java
// Lambda
Function<String, Integer> length = s -> s.length();

// Method Reference
Function<String, Integer> length = String::length;

System.out.println(length.apply("Hello"));  // 5
```

**How it works:**

The compiler transforms `String::length` into a lambda like `(String s) -> s.length()`. The `String` object (parameter) becomes the receiver of the `length()` method call.

**More examples:**

```java
// String methods
Function<String, String> toUpper = String::toUpperCase;
Function<String, Integer> strLength = String::length;
Predicate<String> isEmpty = String::isEmpty;

// List methods
Function<List<String>, Integer> listSize = List::size;

// Object methods
Function<Object, String> toStr = Object::toString;
Predicate<Object> isNull = Objects::isNull;
Predicate<Object> nonNull = Objects::nonNull;
```

**Real-world example:**

```java
List<String> names = Arrays.asList("alice", "bob", "charlie");

// Convert to uppercase
List<String> upperNames = names.stream()
    .map(String::toUpperCase)  // Instance method on arbitrary String
    .collect(Collectors.toList());
// [ALICE, BOB, CHARLIE]

// Check if empty
List<String> nonEmpty = names.stream()
    .filter(Predicate.not(String::isEmpty))  // Java 11+
    .collect(Collectors.toList());
```

---

### 4. Constructor Reference

**Syntax:** `ClassName::new`

**When to use:** When you want to create a new object using a constructor.

```java
// No-arg constructor
Supplier<List<String>> listSupplier = () -> new ArrayList<>();
Supplier<List<String>> listSupplier = ArrayList::new;

List<String> list = listSupplier.get();
```

**With parameters:**

```java
// One-arg constructor
Function<String, Integer> constructor = Integer::new;  // Uses String constructor
Integer num = constructor.apply("42");
System.out.println(num);  // 42

// Another example
Function<String, StringBuilder> builder = StringBuilder::new;
StringBuilder sb = builder.apply("Hello");
```

**Array constructors:**

```java
// Create int arrays
IntFunction<int[]> arrayCreator = int[]::new;
int[] arr = arrayCreator.apply(5);  // Array of size 5

// Generic array
Function<Integer, String[]> strArrayCreator = String[]::new;
String[] strArr = strArrayCreator.apply(10);  // Array of size 10
```

**Real-world example:**

```java
// Convert list of names to list of Person objects
List<String> names = Arrays.asList("Alice", "Bob");

class Person {
    private String name;
    public Person(String name) { this.name = name; }
    public String getName() { return name; }
}

List<Person> people = names.stream()
    .map(Person::new)  // Constructor reference
    .collect(Collectors.toList());
```

---

## Method Reference vs Lambda

| Scenario | Use Method Reference | Use Lambda |
|----------|---------------------|------------|
| Just calling an existing method | ✅ Yes | — |
| Need to manipulate parameters | — | ✅ Yes |
| Multiple operations in body | — | ✅ Yes |
| Need to handle exceptions | — | ✅ Yes |
| Need to use local variables | — | ✅ Yes |

### Examples

```java
List<String> names = Arrays.asList("Alice", "Bob", "Charlie");

// ✅ Method Reference - clean and simple
names.forEach(System.out::println);

// ✅ Lambda - when you need extra logic
names.forEach(s -> System.out.println("Name: " + s));

// ✅ Method Reference - existing method call
names.stream().map(String::toUpperCase);

// ✅ Lambda - parameter manipulation
names.stream().map(s -> s.substring(0, 3));
```

---

## Common Use Cases

### 1. Stream Operations

```java
List<String> names = Arrays.asList("alice", "BOB", "Charlie");

List<String> result = names.stream()
    .filter(Predicate.not(String::isEmpty))     // Static-like: Objects::nonNull
    .map(String::trim)                         // Arbitrary object
    .map(String::toLowerCase)                    // Arbitrary object
    .sorted(String::compareTo)                   // Arbitrary object
    .collect(Collectors.toList());
```

### 2. Comparator Building

```java
List<Person> people = getPeople();

// Sort by name
people.sort(Comparator.comparing(Person::getName));

// Sort by age descending
people.sort(Comparator.comparing(Person::getAge).reversed());

// Sort by department, then by salary descending
people.sort(Comparator.comparing(Person::getDepartment)
                      .thenComparing(Person::getSalary, Comparator.reverseOrder()));
```

### 3. Factory Patterns

```java
// Map of constructors
Map<String, Supplier<Shape>> shapeFactory = new HashMap<>();
shapeFactory.put("circle", Circle::new);
shapeFactory.put("rectangle", Rectangle::new);

Shape circle = shapeFactory.get("circle").get();
```

### 4. Event Handlers

```java
// JavaFX / Swing
button.setOnAction(System.out::println);  // Print the event

textField.setOnKeyPressed(event -> {
    if (event.getCode() == KeyCode.ENTER) {
        submitForm();
    }
});
```

---

## Limitations

### 1. Cannot Use for Methods with Multiple Statements

```java
// ❌ Cannot use method reference
list.forEach(s -> {
    System.out.println(s);
    System.out.println(s.length());
});

// Must use lambda for multiple statements
```

### 2. Type Inference Can Be Tricky

```java
// ❌ Ambiguous - which constructor?
// Function<String, Integer> f = Integer::new;  // OK - one String param
// But this can be confusing with overloaded constructors
```

### 3. Cannot Reference Methods with Checked Exceptions Easily

```java
// If readFile throws IOException, this won't compile cleanly
// list.stream().map(this::readFile)  // Problematic

// Solution: Use lambda with try-catch or wrapper method
list.stream().map(s -> {
    try {
        return readFile(s);
    } catch (IOException e) {
        throw new RuntimeException(e);
    }
});
```

---

## Quick Reference

```java
// Type 1: Static Method
ClassName::staticMethod
Integer::parseInt
Math::max
Objects::isNull

// Type 2: Instance Method on Specific Object
objectRef::methodName
System.out::println
"prefix"::concat

// Type 3: Instance Method on Arbitrary Object
ClassName::instanceMethod
String::toUpperCase
String::length
List::size
Object::toString

// Type 4: Constructor
ClassName::new
ArrayList::new
StringBuilder::new
Integer::new
String[]::new
int[]::new
```

---

## Resources

- [Java Documentation - Method References](https://docs.oracle.com/javase/tutorial/java/javaOO/methodreferences.html)

---

## License

This documentation is provided as-is for educational purposes.
