# 05 - Collectors

> The `Collectors` utility class provides ready-made collectors for common aggregation operations. This is one of the **most important** topics in Stream API.

---

## Table of Contents

- [toList / toSet](#tolist--toset)
- [toMap](#tomap)
- [groupingBy](#groupingby)
- [partitioningBy](#partitioningby)
- [joining](#joining)
- [counting](#counting)
- [summing / averaging](#summing--averaging)
- [maxBy / minBy](#maxby--minby)
- [mapping](#mapping)
- [collectingAndThen](#collectingandthen)
- [teeing](#teeing)
- [Nested Collectors](#nested-collectors)

---

## toList / toSet

**Purpose:** Collect stream elements into a `List` or `Set`.

```java
List<String> names = Arrays.asList("Alice", "Bob", "Charlie", "Alice");

// To List (preserves order, allows duplicates)
List<String> list = names.stream()
    .collect(Collectors.toList());
// ["Alice", "Bob", "Charlie", "Alice"]

// To Set (no duplicates, no guaranteed order)
Set<String> set = names.stream()
    .collect(Collectors.toSet());
// ["Alice", "Bob", "Charlie"]

// To specific collection type
LinkedHashSet<String> linkedSet = names.stream()
    .collect(Collectors.toCollection(LinkedHashSet::new));
```

---

## toMap

**Purpose:** Collect stream elements into a `Map`.

```java
List<Person> people = Arrays.asList(
    new Person("Alice", 25),
    new Person("Bob", 30),
    new Person("Charlie", 35)
);

// Simple toMap (key = name, value = age)
Map<String, Integer> nameToAge = people.stream()
    .collect(Collectors.toMap(Person::getName, Person::getAge));
// {Alice=25, Bob=30, Charlie=35}

// With merge function (handle duplicate keys)
List<String> words = Arrays.asList("apple", "banana", "apricot");
Map<Character, String> firstCharMap = words.stream()
    .collect(Collectors.toMap(
        s -> s.charAt(0),           // key extractor
        s -> s,                      // value extractor
        (existing, replacement) -> existing + ", " + replacement  // merge function
    ));
// {a=apple, apricot, b=banana}

// With specific Map implementation
Map<String, Integer> treeMap = people.stream()
    .collect(Collectors.toMap(
        Person::getName,
        Person::getAge,
        (a, b) -> a,               // merge function
        TreeMap::new               // map supplier
    ));
```

---

## groupingBy

**Purpose:** Group elements by a classifier function. Returns `Map<K, List<T>>`.

```java
List<String> names = Arrays.asList("Alice", "Bob", "Charlie", "David", "Eve", "Frank");

// Group by first character
Map<Character, List<String>> byFirstChar = names.stream()
    .collect(Collectors.groupingBy(s -> s.charAt(0)));
// {A=[Alice], B=[Bob], C=[Charlie], D=[David], E=[Eve], F=[Frank]}

// Group by length
Map<Integer, List<String>> byLength = names.stream()
    .collect(Collectors.groupingBy(String::length));
// {3=[Bob, Eve], 5=[Alice, David, Frank], 7=[Charlie]}

// With downstream collector
Map<Integer, Long> countByLength = names.stream()
    .collect(Collectors.groupingBy(String::length, Collectors.counting()));
// {3=2, 5=3, 7=1}

// Grouping with mapping
Map<Integer, List<String>> upperByLength = names.stream()
    .collect(Collectors.groupingBy(
        String::length,
        Collectors.mapping(String::toUpperCase, Collectors.toList())
    ));

// Grouping with specific Map type
Map<Integer, Set<String>> setByLength = names.stream()
    .collect(Collectors.groupingBy(
        String::length,
        TreeMap::new,                    // Map supplier
        Collectors.toSet()               // Downstream collector
    ));
```

### Advanced Grouping

```java
List<Employee> employees = getEmployees();

// Group by department, then by age category
Map<String, Map<String, List<Employee>>> nested = employees.stream()
    .collect(Collectors.groupingBy(
        Employee::getDepartment,
        Collectors.groupingBy(e -> e.getAge() >= 30 ? "Senior" : "Junior")
    ));

// Group by department, get average salary
Map<String, Double> avgSalaryByDept = employees.stream()
    .collect(Collectors.groupingBy(
        Employee::getDepartment,
        Collectors.averagingInt(Employee::getSalary)
    ));

// Group by department, get names only
Map<String, List<String>> namesByDept = employees.stream()
    .collect(Collectors.groupingBy(
        Employee::getDepartment,
        Collectors.mapping(Employee::getName, Collectors.toList())
    ));
```

---

## partitioningBy

**Purpose:** Special case of `groupingBy` that partitions into two groups based on a Predicate. Returns `Map<Boolean, List<T>>`.

```java
List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);

// Partition into even and odd
Map<Boolean, List<Integer>> evenOdd = numbers.stream()
    .collect(Collectors.partitioningBy(n -> n % 2 == 0));
// {false=[1, 3, 5, 7, 9], true=[2, 4, 6, 8, 10]}

// With downstream collector
Map<Boolean, Long> countEvenOdd = numbers.stream()
    .collect(Collectors.partitioningBy(
        n -> n % 2 == 0,
        Collectors.counting()
    ));
// {false=5, true=5}

// Partition names by length > 4
Map<Boolean, List<String>> longShortNames = names.stream()
    .collect(Collectors.partitioningBy(s -> s.length() > 4));
```

> **Difference:** `groupingBy` can create any number of groups. `partitioningBy` always creates exactly 2 groups (true/false).

---

## joining

**Purpose:** Concatenate stream elements into a single String.

```java
List<String> words = Arrays.asList("Hello", "World", "Java");

// Simple join
String joined = words.stream().collect(Collectors.joining());
// "HelloWorldJava"

// Join with delimiter
String withComma = words.stream().collect(Collectors.joining(", "));
// "Hello, World, Java"

// Join with delimiter, prefix, and suffix
String fancy = words.stream().collect(Collectors.joining(", ", "[", "]"));
// "[Hello, World, Java]"
```

---

## counting

**Purpose:** Count elements in a group.

```java
List<String> names = Arrays.asList("Alice", "Bob", "Charlie", "David");

long count = names.stream().collect(Collectors.counting());
// 4

// Usually better to use stream.count() directly
long directCount = names.stream().count();
```

> **Note:** `Collectors.counting()` is mainly useful as a downstream collector in `groupingBy`.

---

## summing / averaging

**Purpose:** Calculate sum or average of numeric values.

```java
List<Person> people = getPeople();

// Summing
int totalAge = people.stream()
    .collect(Collectors.summingInt(Person::getAge));

// Averaging
double avgAge = people.stream()
    .collect(Collectors.averagingInt(Person::getAge));

// For double values
double totalSalary = people.stream()
    .collect(Collectors.summingDouble(Person::getSalary));
```

---

## maxBy / minBy

**Purpose:** Find max/min element based on a Comparator.

```java
List<String> names = Arrays.asList("Alice", "Bob", "Charlie");

// Longest name
Optional<String> longest = names.stream()
    .collect(Collectors.maxBy(Comparator.comparing(String::length)));

// Shortest name
Optional<String> shortest = names.stream()
    .collect(Collectors.minBy(Comparator.comparing(String::length)));
```

---

## mapping

**Purpose:** Apply a mapping function before collecting. Used as a downstream collector.

```java
List<Person> people = getPeople();

// Get list of names from people
List<String> names = people.stream()
    .collect(Collectors.mapping(Person::getName, Collectors.toList()));

// Group by department, collect uppercase names
Map<String, List<String>> upperNamesByDept = people.stream()
    .collect(Collectors.groupingBy(
        Person::getDepartment,
        Collectors.mapping(
            p -> p.getName().toUpperCase(),
            Collectors.toList()
        )
    ));
```

---

## collectingAndThen

**Purpose:** Apply an additional transformation after collecting.

```java
List<String> names = Arrays.asList("Alice", "Bob", "Charlie");

// Collect to list, then make it unmodifiable
List<String> unmodifiable = names.stream()
    .collect(Collectors.collectingAndThen(
        Collectors.toList(),
        Collections::unmodifiableList
    ));

// Collect to set, then get size
Integer uniqueCount = names.stream()
    .collect(Collectors.collectingAndThen(
        Collectors.toSet(),
        Set::size
    ));
```

---

## teeing

**Purpose:** Apply two collectors simultaneously and merge their results. (Java 12+)

```java
List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5);

// Get both sum and count in one pass
Result result = numbers.stream()
    .collect(Collectors.teeing(
        Collectors.summingInt(i -> i),    // First collector
        Collectors.counting(),             // Second collector
        (sum, count) -> new Result(sum, count)  // Merger
    ));
// Result{sum=15, count=5}
```

---

## Nested Collectors

Combine multiple collectors for complex aggregations.

```java
List<Employee> employees = getEmployees();

// Group by department, then:
//   - Count employees
//   - Get average salary
//   - Get list of names
Map<String, DepartmentStats> stats = employees.stream()
    .collect(Collectors.groupingBy(
        Employee::getDepartment,
        Collectors.collectingAndThen(
            Collectors.toList(),
            list -> new DepartmentStats(
                list.size(),
                list.stream().mapToInt(Employee::getSalary).average().orElse(0),
                list.stream().map(Employee::getName).collect(Collectors.toList())
            )
        )
    ));
```

---

## Quick Reference Table

| Collector | Purpose | Example |
|-----------|---------|---------|
| `toList()` | Collect to List | `.collect(Collectors.toList())` |
| `toSet()` | Collect to Set | `.collect(Collectors.toSet())` |
| `toCollection(Supplier)` | Collect to specific collection | `.collect(Collectors.toCollection(LinkedList::new))` |
| `toMap(keyFn, valueFn)` | Collect to Map | `.collect(Collectors.toMap(k, v))` |
| `toMap(k, v, mergeFn)` | Collect to Map with merge | `.collect(Collectors.toMap(k, v, (a,b)->a))` |
| `groupingBy(classifier)` | Group by key | `.collect(Collectors.groupingBy(String::length))` |
| `groupingBy(classifier, downstream)` | Group with aggregation | `.collect(Collectors.groupingBy(k, Collectors.counting()))` |
| `partitioningBy(predicate)` | Partition into 2 groups | `.collect(Collectors.partitioningBy(n -> n > 10))` |
| `joining()` | Concatenate strings | `.collect(Collectors.joining())` |
| `joining(delimiter)` | Join with delimiter | `.collect(Collectors.joining(", "))` |
| `joining(delim, prefix, suffix)` | Join with prefix/suffix | `.collect(Collectors.joining(", ", "[", "]"))` |
| `counting()` | Count elements | `.collect(Collectors.counting())` |
| `summingInt(fn)` | Sum of int values | `.collect(Collectors.summingInt(Person::getAge))` |
| `averagingInt(fn)` | Average of int values | `.collect(Collectors.averagingInt(Person::getAge))` |
| `maxBy(comparator)` | Max element | `.collect(Collectors.maxBy(Comparator.naturalOrder()))` |
| `minBy(comparator)` | Min element | `.collect(Collectors.minBy(Comparator.naturalOrder()))` |
| `mapping(fn, collector)` | Map then collect | `.collect(Collectors.mapping(String::toUpperCase, toList()))` |
| `collectingAndThen` | Post-process result | `.collect(collectingAndThen(toList(), Collections::unmodifiableList))` |
| `teeing(c1, c2, merger)` | Two collectors at once | `.collect(teeing(counting(), summingInt(i->i), Result::new))` |

---

## Practice Exercises

1. Given a list of words, group them by their first character and count how many words start with each character.
2. Partition a list of integers into even and odd, then find the sum of each partition.
3. Given a list of employees, group by department and find the highest-paid employee in each department.
4. Join a list of strings with a custom format: `"Item1 | Item2 | Item3"`.
5. Use `teeing` to calculate both the sum and the average of a list of numbers in a single pass.

---

## Next Topic

→ [06 - Primitive Streams](../06_Primitive_Streams/README.md)

---

## Resources

- [Java Collectors Documentation](https://docs.oracle.com/javase/8/docs/api/java/util/stream/Collectors.html)

---

## License

This documentation is provided as-is for educational purposes.
