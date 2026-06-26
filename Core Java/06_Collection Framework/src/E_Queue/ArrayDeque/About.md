# ArrayDeque in Java

`ArrayDeque` is a resizable array implementation of the **Deque (Double Ended Queue)** interface in the Java Collection Framework. It allows insertion, deletion, and retrieval of elements from **both the front and the rear** efficiently.

Unlike a normal `Queue`, which follows the **FIFO (First In, First Out)** principle, an `ArrayDeque` provides the flexibility to work as both a **Queue** and a **Stack**. This makes it one of the most versatile collection classes in Java.

`ArrayDeque` was introduced in **Java 6** and is generally preferred over the legacy `Stack` class and, in many cases, `LinkedList` when implementing queue or stack operations.

---

# Table of Contents

1. Introduction
2. Why ArrayDeque?
3. Key Features
4. Class Hierarchy
5. Interface Hierarchy
6. Internal Working
7. Memory Representation
8. Circular Array Concept
9. Constructors
10. Time Complexity
11. Advantages
12. Limitations
13. When to Use
14. Method Categories
15. ArrayDeque vs LinkedList
16. ArrayDeque vs Stack
17. Interview Questions
18. Summary

---

# Why ArrayDeque?

Before Java 6, developers commonly used:

- `Stack` for LIFO operations
- `LinkedList` for Queue and Deque operations

Both had certain drawbacks.

### Problems with Stack

- It is a legacy class.
- It extends `Vector`, making all methods synchronized.
- Synchronization introduces unnecessary overhead in single-threaded applications.
- Slower compared to modern alternatives.

### Problems with LinkedList

- Every element requires a separate node.
- Higher memory consumption due to node references.
- Poor cache locality.
- Slightly slower for queue and stack operations.

To overcome these limitations, Java introduced **ArrayDeque**.

It provides:

- Faster insertion and deletion.
- Lower memory overhead.
- Better CPU cache performance.
- Support for both Queue and Stack operations.

---

# Key Features

- Implements the `Deque` interface.
- Can be used as a Queue (FIFO).
- Can be used as a Stack (LIFO).
- Supports insertion and deletion from both ends.
- Maintains insertion order.
- Automatically resizes when required.
- Does **not** allow `null` elements.
- Not synchronized (not thread-safe).
- Faster than the legacy `Stack` class.
- Usually faster than `LinkedList` for queue and stack operations.

---

# Class Hierarchy

```text
                Object
                   │
                   ▼
        AbstractCollection<E>
                   │
                   ▼
          AbstractQueue<E>
                   │
                   ▼
             ArrayDeque<E>
```

---

# Implemented Interfaces

```text
Iterable<E>
      │
      ▼
Collection<E>
      │
      ▼
Queue<E>
      │
      ▼
Deque<E>
```

Additionally,

- Serializable
- Cloneable

---

# What is Deque?

Deque stands for **Double Ended Queue**.

Unlike a normal Queue, where insertion happens at the rear and removal happens from the front, a Deque allows operations at **both ends**.

```text
        Front                           Rear

          │                               │
          ▼                               ▼

+------------------------------------------------+
|  A  |  B  |  C  |  D  |  E  |
+------------------------------------------------+

Can Insert Here ✔
Can Remove Here ✔

Can Insert Here ✔
Can Remove Here ✔
```

This flexibility allows an `ArrayDeque` to behave as:

- Queue
- Deque
- Stack

---

# Internal Working

Internally, `ArrayDeque` uses a **Resizable Circular Array**.

Unlike an ordinary array where elements are shifted during insertion or deletion, `ArrayDeque` maintains two pointers:

- Head
- Tail

These pointers move around the array in a circular manner.

```text
               Head
                │
                ▼

+----+----+----+----+----+----+----+----+
| D  | E  |    |    |    | A  | B  | C  |
+----+----+----+----+----+----+----+----+

                              ▲
                              │
                             Tail
```

When either pointer reaches the last index, it wraps around to index `0`.

This is known as a **Circular Array**.

---

# Memory Representation

Suppose we insert four elements.

```java
ArrayDeque<String> deque = new ArrayDeque<>();

deque.add("A");
deque.add("B");
deque.add("C");
deque.add("D");
```

Memory representation:

```text
                Head
                  │
                  ▼

+------+------+------+------+------+------+------+------+
|  A   |  B   |  C   |  D   |      |      |      |      |
+------+------+------+------+------+------+------+------+

                               ▲
                               │
                              Tail
```

When the first element is removed, no shifting occurs.

Instead, only the Head pointer moves.

```text
                    Head
                      │
                      ▼

+------+------+------+------+------+------+------+------+
|  A   |  B   |  C   |  D   |      |      |      |      |
+------+------+------+------+------+------+------+------+

                               ▲
                               │
                              Tail
```

Although `A` still exists in the array temporarily, it is no longer considered part of the deque because the Head pointer has moved.

This approach avoids unnecessary shifting of elements.

---

# Circular Array Concept

Consider the following situation.

```text
Capacity = 8

+----+----+----+----+----+----+----+----+
| A  | B  | C  | D  | E  |    |    |    |
+----+----+----+----+----+----+----+----+
```

After removing three elements:

```text
+----+----+----+----+----+----+----+----+
| A  | B  | C  | D  | E  |    |    |    |
+----+----+----+----+----+----+----+----+

Head → D
```

Now inserting another element doesn't shift existing elements.

Instead, insertion wraps around.

```text
+----+----+----+----+----+----+----+----+
| F  | B  | C  | D  | E  |    |    |    |
+----+----+----+----+----+----+----+----+

Head → D

Tail → F
```

This circular arrangement makes insertion and deletion highly efficient.

---

# Why is ArrayDeque Fast?

There are several reasons.

- No element shifting during normal insertion/removal.
- Constant-time operations at both ends.
- Better CPU cache locality than linked structures.
- Less memory overhead compared to `LinkedList`.
- Dynamic resizing instead of fixed-size arrays.

These optimizations make `ArrayDeque` one of the fastest general-purpose implementations for Queue and Stack operations.

---

# Constructors

## 1. Default Constructor

Creates an empty deque.

```java
ArrayDeque<String> deque = new ArrayDeque<>();
```

---

## 2. Constructor with Initial Capacity

Creates an empty deque with sufficient initial capacity.

```java
ArrayDeque<Integer> deque = new ArrayDeque<>(20);
```

---

## 3. Constructor from Collection

Creates a deque containing all elements of another collection.

```java
List<String> list = List.of("Java", "Python", "C++");

ArrayDeque<String> deque = new ArrayDeque<>(list);
```

---

# Time Complexity Overview

| Operation | Complexity |
|-----------|------------|
| Insertion at Front | O(1) |
| Insertion at Rear | O(1) |
| Removal from Front | O(1) |
| Removal from Rear | O(1) |
| Peek | O(1) |
| Search | O(n) |
| Traversal | O(n) |
| Clear | O(n) |

> **Note:** During internal resizing, insertion may temporarily take **O(n)** time because elements need to be copied into a larger array. However, since resizing happens infrequently, the average insertion time remains **O(1)** (amortized).

---

# Advantages

- Very fast Queue implementation.
- Excellent Stack implementation.
- Supports operations at both ends.
- Better performance than `Stack`.
- Lower memory overhead than `LinkedList`.
- Automatic capacity expansion.
- Simple API.
- Recommended by Oracle for stack usage.

---

# Limitations

- Does not support random index access.
- Does not allow `null` elements.
- Not thread-safe.
- Middle insertion/removal is inefficient.
- Resizing occasionally requires copying elements.

---

# When Should You Use ArrayDeque?

Use `ArrayDeque` when you need:

- A Queue implementation.
- A Stack implementation.
- A Deque implementation.
- Fast insertion/removal from both ends.
- Better performance than `Stack`.
- Better memory efficiency than `LinkedList`.

Avoid using it when:

- Random index access is required.
- Thread safety is mandatory.
- Frequent middle insertions or deletions are needed.

---

## Next Part

In **Part 2**, we'll cover all **Queue Methods** with:

- Purpose
- Syntax
- Parameters
- Return Value
- Time Complexity
- Example
- Output
- Important Notes


# Queue Methods

`ArrayDeque` fully implements the **Queue** interface, allowing it to behave as a **First In, First Out (FIFO)** data structure.

In a Queue:

- Elements are inserted from the **Rear (Tail)**.
- Elements are removed from the **Front (Head)**.

```text
                Rear (Insertion)
                      │
                      ▼

        +-----------------------------+
Front → |  A  |  B  |  C  |  D  |  E  |
        +-----------------------------+
          ▲
          │
     Removal Happens Here
```

---

# Queue Method Summary

| Method | Description | Empty Queue Behavior |
|---------|-------------|----------------------|
| add(E e) | Inserts an element at the rear | Throws Exception (capacity-restricted queues) |
| offer(E e) | Inserts an element at the rear | Returns `false` if insertion fails |
| element() | Retrieves the front element | Throws `NoSuchElementException` |
| peek() | Retrieves the front element | Returns `null` |
| remove() | Removes the front element | Throws `NoSuchElementException` |
| poll() | Removes the front element | Returns `null` |

---

# 1. add(E element)

## Purpose

Adds the specified element to the **rear (tail)** of the queue.

This is the standard insertion method provided by the `Queue` interface.

---

## Syntax

```java
deque.add(element);
```

---

## Parameters

| Parameter | Description |
|-----------|-------------|
| element | The element to be inserted into the queue. |

---

## Returns

```java
boolean
```

Returns `true` if the element is successfully added.

---

## Exceptions

- `IllegalStateException`
    - If insertion fails in a capacity-restricted queue.

> **Note:** `ArrayDeque` grows dynamically, so this exception is generally not encountered in normal usage.

---

## Time Complexity

| Best | Average | Worst |
|------|----------|--------|
| O(1) | O(1) | O(n)* |

> `*` Worst case occurs only during internal resizing.

---

## Example

```java
ArrayDeque<String> deque = new ArrayDeque<>();

deque.add("Java");
deque.add("Python");
deque.add("C++");

System.out.println(deque);
```

### Output

```text
[Java, Python, C++]
```

---

## Visualization

Before

```text
Front

(empty)
```

After

```text
Front

Java → Python → C++
                ↑
              Rear
```

---

## Important Notes

- Inserts at the rear.
- Maintains insertion order.
- Preferred when failure should throw an exception.
- Returns `true` after successful insertion.

---

# 2. offer(E element)

## Purpose

Inserts an element at the rear of the queue.

Unlike `add()`, this method does **not throw an exception** when insertion fails. Instead, it returns `false`.

---

## Syntax

```java
deque.offer(element);
```

---

## Parameters

| Parameter | Description |
|-----------|-------------|
| element | Element to be inserted. |

---

## Returns

```java
boolean
```

- `true` → Insertion successful.
- `false` → Insertion failed.

---

## Time Complexity

| Best | Average | Worst |
|------|----------|--------|
| O(1) | O(1) | O(n)* |

---

## Example

```java
ArrayDeque<String> deque = new ArrayDeque<>();

deque.offer("Java");
deque.offer("Python");
deque.offer("C++");

System.out.println(deque);
```

### Output

```text
[Java, Python, C++]
```

---

## Visualization

```text
Before

Front

Java → Python

After

Front

Java → Python → C++
                ↑
              Rear
```

---

## Important Notes

- Recommended Queue insertion method.
- Safer for capacity-restricted queues.
- Does not throw insertion exceptions.

---

# add() vs offer()

| Feature | add() | offer() |
|----------|--------|----------|
| Inserts Element | ✅ | ✅ |
| Return Type | boolean | boolean |
| Failure | Throws Exception | Returns false |
| ArrayDeque Behavior | Same | Same |
| Preferred | General Collection | Queue Programming |

> Since `ArrayDeque` automatically resizes, both methods behave almost identically in practice.

---

# 3. element()

## Purpose

Retrieves the **front element** without removing it.

---

## Syntax

```java
deque.element();
```

---

## Returns

Returns the front element.

---

## Exception

```text
NoSuchElementException
```

Thrown if the deque is empty.

---

## Time Complexity

| Best | Average | Worst |
|------|----------|--------|
| O(1) | O(1) | O(1) |

---

## Example

```java
ArrayDeque<String> deque = new ArrayDeque<>();

deque.add("Java");
deque.add("Python");
deque.add("C++");

System.out.println(deque.element());

System.out.println(deque);
```

### Output

```text
Java
[Java, Python, C++]
```

---

## Visualization

```text
Front

Java → Python → C++

element()

↓

Returns

Java

Queue remains unchanged.
```

---

## Important Notes

- Does not remove the element.
- Throws an exception if the queue is empty.

---

# 4. peek()

## Purpose

Returns the front element without removing it.

If the deque is empty, it simply returns `null`.

---

## Syntax

```java
deque.peek();
```

---

## Returns

Front element.

Returns `null` if empty.

---

## Time Complexity

| Best | Average | Worst |
|------|----------|--------|
| O(1) | O(1) | O(1) |

---

## Example

```java
ArrayDeque<String> deque = new ArrayDeque<>();

deque.add("Java");
deque.add("Python");

System.out.println(deque.peek());

System.out.println(deque);
```

### Output

```text
Java
[Java, Python]
```

---

## Important Notes

- Does not remove the element.
- Safer than `element()`.
- No exception is thrown for an empty deque.

---

# element() vs peek()

| Feature | element() | peek() |
|----------|-----------|---------|
| Removes Element | ❌ | ❌ |
| Empty Queue | Exception | null |
| Return Type | E | E |
| Recommended | Rarely | Yes |

---

# 5. remove()

## Purpose

Removes and returns the front element.

---

## Syntax

```java
deque.remove();
```

---

## Returns

Removed element.

---

## Exception

```text
NoSuchElementException
```

if the deque is empty.

---

## Time Complexity

| Best | Average | Worst |
|------|----------|--------|
| O(1) | O(1) | O(1) |

---

## Example

```java
ArrayDeque<String> deque = new ArrayDeque<>();

deque.add("Java");
deque.add("Python");
deque.add("C++");

System.out.println(deque.remove());

System.out.println(deque);
```

### Output

```text
Java
[Python, C++]
```

---

## Visualization

Before

```text
Front

Java → Python → C++
```

After

```text
Front

Python → C++
```

---

## Important Notes

- Removes the front element.
- Throws an exception if empty.

---

# 6. poll()

## Purpose

Removes and returns the front element.

Returns `null` if the deque is empty.

---

## Syntax

```java
deque.poll();
```

---

## Returns

Removed element.

Returns `null` if empty.

---

## Time Complexity

| Best | Average | Worst |
|------|----------|--------|
| O(1) | O(1) | O(1) |

---

## Example

```java
ArrayDeque<String> deque = new ArrayDeque<>();

deque.add("Java");
deque.add("Python");
deque.add("C++");

System.out.println(deque.poll());

System.out.println(deque);
```

### Output

```text
Java
[Python, C++]
```

---

## Important Notes

- Safer than `remove()`.
- Never throws an exception for an empty deque.
- Preferred in most Queue implementations.

---

# remove() vs poll()

| Feature | remove() | poll() |
|----------|----------|---------|
| Removes Element | ✅ | ✅ |
| Empty Queue | Exception | null |
| Recommended | Rarely | Yes |
| Return Type | E | E |

---

# Quick Revision

| Method | Adds | Removes | Returns Front | Empty Queue |
|---------|------|----------|---------------|-------------|
| add() | ✅ | ❌ | ❌ | Exception (capacity-restricted queues) |
| offer() | ✅ | ❌ | ❌ | false |
| element() | ❌ | ❌ | ✅ | Exception |
| peek() | ❌ | ❌ | ✅ | null |
| remove() | ❌ | ✅ | ✅ | Exception |
| poll() | ❌ | ✅ | ✅ | null |

> **Remember:** In modern Queue programming, `offer()`, `peek()`, and `poll()` are generally preferred because they handle failure conditions gracefully without throwing exceptions.



# Deque Methods

Unlike a normal `Queue`, which allows insertion at the rear and removal from the front, a **Deque (Double Ended Queue)** allows insertion, deletion, and retrieval of elements from **both ends**.

Because `ArrayDeque` implements the `Deque` interface, it provides additional methods to work directly with the **front (head)** and **rear (tail)** of the collection.

---

# Deque Operations

A Deque supports operations at both ends.

```text
                    FRONT (Head)
                         │
                         ▼

        +--------------------------------------+
        |  A  |  B  |  C  |  D  |  E  |
        +--------------------------------------+

                         ▲
                         │
                    REAR (Tail)
```

You can:

- Insert at Front ✔
- Remove from Front ✔
- Peek Front ✔

AND

- Insert at Rear ✔
- Remove from Rear ✔
- Peek Rear ✔

---

# Front Operation Methods

| Method | Description |
|----------|-------------|
| addFirst(E e) | Inserts an element at the front |
| offerFirst(E e) | Inserts an element at the front |
| getFirst() | Retrieves the first element |
| peekFirst() | Retrieves the first element safely |
| removeFirst() | Removes the first element |
| pollFirst() | Removes the first element safely |

---

# Rear Operation Methods

| Method | Description |
|----------|-------------|
| addLast(E e) | Inserts an element at the rear |
| offerLast(E e) | Inserts an element at the rear |
| getLast() | Retrieves the last element |
| peekLast() | Retrieves the last element safely |
| removeLast() | Removes the last element |
| pollLast() | Removes the last element safely |

---

# Front Operations

---

# 1. addFirst(E element)

## Purpose

Inserts an element at the **front (head)** of the deque.

---

## Syntax

```java
deque.addFirst(element);
```

---

## Parameters

| Parameter | Description |
|-----------|-------------|
| element | Element to insert at the front |

---

## Returns

No value is returned.

Throws an exception if insertion fails (capacity-restricted implementations).

---

## Time Complexity

| Best | Average | Worst |
|------|----------|--------|
| O(1) | O(1) | O(n)* |

---

## Example

```java
ArrayDeque<String> deque = new ArrayDeque<>();

deque.addFirst("B");
deque.addFirst("A");

System.out.println(deque);
```

### Output

```text
[A, B]
```

---

## Visualization

Before

```text
Front

B
```

After

```text
Front

A → B
```

---

## Important Notes

- Inserts at the beginning.
- Existing elements shift logically, not physically.
- Usually completes in constant time.

---

# 2. offerFirst(E element)

## Purpose

Inserts an element at the front.

Unlike `addFirst()`, this method returns `false` if insertion fails instead of throwing an exception.

---

## Syntax

```java
deque.offerFirst(element);
```

---

## Example

```java
ArrayDeque<Integer> deque = new ArrayDeque<>();

deque.offerFirst(20);
deque.offerFirst(10);

System.out.println(deque);
```

### Output

```text
[10, 20]
```

---

## Time Complexity

```text
O(1)
```

---

## Important Notes

- Safer insertion method.
- Preferred in Queue/Deque programming.

---

# addFirst() vs offerFirst()

| Feature | addFirst() | offerFirst() |
|----------|------------|---------------|
| Insert Front | ✅ | ✅ |
| Failure | Exception | false |
| Preferred | Rarely | Yes |

---

# 3. getFirst()

## Purpose

Returns the first element without removing it.

---

## Syntax

```java
deque.getFirst();
```

---

## Returns

First element.

---

## Exception

```text
NoSuchElementException
```

If deque is empty.

---

## Example

```java
ArrayDeque<String> deque = new ArrayDeque<>();

deque.add("Java");
deque.add("Python");

System.out.println(deque.getFirst());
```

### Output

```text
Java
```

---

## Time Complexity

```text
O(1)
```

---

# 4. peekFirst()

## Purpose

Returns the first element without removing it.

Returns `null` if deque is empty.

---

## Syntax

```java
deque.peekFirst();
```

---

## Example

```java
ArrayDeque<String> deque = new ArrayDeque<>();

deque.add("Java");
deque.add("Python");

System.out.println(deque.peekFirst());
```

### Output

```text
Java
```

---

## Important Notes

- Safe alternative to `getFirst()`.
- Never throws an exception for an empty deque.

---

# getFirst() vs peekFirst()

| Feature | getFirst() | peekFirst() |
|----------|------------|-------------|
| Removes Element | ❌ | ❌ |
| Empty Deque | Exception | null |
| Recommended | Rarely | Yes |

---

# 5. removeFirst()

## Purpose

Removes and returns the first element.

---

## Syntax

```java
deque.removeFirst();
```

---

## Example

```java
ArrayDeque<String> deque = new ArrayDeque<>();

deque.add("A");
deque.add("B");
deque.add("C");

System.out.println(deque.removeFirst());

System.out.println(deque);
```

### Output

```text
A
[B, C]
```

---

## Time Complexity

```text
O(1)
```

---

# 6. pollFirst()

## Purpose

Removes and returns the first element.

Returns `null` if deque is empty.

---

## Syntax

```java
deque.pollFirst();
```

---

## Example

```java
ArrayDeque<String> deque = new ArrayDeque<>();

deque.add("A");
deque.add("B");
deque.add("C");

System.out.println(deque.pollFirst());

System.out.println(deque);
```

### Output

```text
A
[B, C]
```

---

## Important Notes

- Safer than `removeFirst()`.
- Recommended in most applications.

---

# removeFirst() vs pollFirst()

| Feature | removeFirst() | pollFirst() |
|----------|---------------|-------------|
| Removes Element | ✅ | ✅ |
| Empty Deque | Exception | null |
| Recommended | Rarely | Yes |

---

# Quick Revision (Front Operations)

| Method | Inserts | Removes | Returns | Empty Deque |
|----------|----------|----------|----------|--------------|
| addFirst() | ✅ | ❌ | ❌ | Exception |
| offerFirst() | ✅ | ❌ | ❌ | false |
| getFirst() | ❌ | ❌ | First | Exception |
| peekFirst() | ❌ | ❌ | First | null |
| removeFirst() | ❌ | ✅ | First | Exception |
| pollFirst() | ❌ | ✅ | First | null |



# Rear Operations

The rear (tail) of a deque is the end where elements are usually inserted in Queue operations. Since `ArrayDeque` implements the `Deque` interface, it also allows direct insertion, retrieval, and removal from the rear.

```text
                Front (Head)
                     │
                     ▼

      +--------------------------------------+
      |  A  |  B  |  C  |  D  |  E  |
      +--------------------------------------+

                                   ▲
                                   │
                              Rear (Tail)
```

The following methods operate specifically on the **rear** of the deque.

---

# 1. addLast(E element)

## Purpose

Inserts the specified element at the **rear (tail)** of the deque.

---

## Syntax

```java
deque.addLast(element);
```

---

## Parameters

| Parameter | Description |
|-----------|-------------|
| element | Element to be inserted at the rear |

---

## Returns

This method does not return any value.

---

## Exceptions

- `IllegalStateException`
    - If insertion fails in a capacity-restricted deque.

> **Note:** Since `ArrayDeque` automatically grows, this exception is rarely encountered.

---

## Time Complexity

| Best | Average | Worst |
|------|----------|--------|
| O(1) | O(1) | O(n)* |

> Worst case occurs only during internal resizing.

---

## Example

```java
ArrayDeque<String> deque = new ArrayDeque<>();

deque.addLast("A");
deque.addLast("B");
deque.addLast("C");

System.out.println(deque);
```

### Output

```text
[A, B, C]
```

---

## Visualization

Before

```text
Front

A → B
```

After

```text
Front

A → B → C
          ↑
        Rear
```

---

## Important Notes

- Inserts at the rear.
- Same behavior as `add()` for `ArrayDeque`.
- Maintains insertion order.

---

# 2. offerLast(E element)

## Purpose

Inserts an element at the rear of the deque.

Unlike `addLast()`, this method returns `false` instead of throwing an exception if insertion fails.

---

## Syntax

```java
deque.offerLast(element);
```

---

## Parameters

| Parameter | Description |
|-----------|-------------|
| element | Element to insert at the rear |

---

## Returns

```java
boolean
```

- `true` → Successful insertion
- `false` → Insertion failed

---

## Time Complexity

```text
O(1)
```

---

## Example

```java
ArrayDeque<Integer> deque = new ArrayDeque<>();

deque.offerLast(10);
deque.offerLast(20);
deque.offerLast(30);

System.out.println(deque);
```

### Output

```text
[10, 20, 30]
```

---

## Important Notes

- Safe insertion method.
- Recommended over `addLast()` in generic deque programming.

---

# addLast() vs offerLast()

| Feature | addLast() | offerLast() |
|----------|-----------|-------------|
| Insert at Rear | ✅ | ✅ |
| Failure | Exception | false |
| Preferred | Rarely | Yes |

---

# 3. getLast()

## Purpose

Retrieves the last element without removing it.

---

## Syntax

```java
deque.getLast();
```

---

## Returns

Returns the last element.

---

## Exception

```text
NoSuchElementException
```

Thrown if the deque is empty.

---

## Time Complexity

```text
O(1)
```

---

## Example

```java
ArrayDeque<String> deque = new ArrayDeque<>();

deque.add("Java");
deque.add("Python");
deque.add("C++");

System.out.println(deque.getLast());
```

### Output

```text
C++
```

---

## Visualization

```text
Front

Java → Python → C++
                 ↑
              Returned
```

---

## Important Notes

- Does not remove the last element.
- Throws an exception if the deque is empty.

---

# 4. peekLast()

## Purpose

Returns the last element without removing it.

If the deque is empty, it returns `null`.

---

## Syntax

```java
deque.peekLast();
```

---

## Returns

Returns the last element.

Returns `null` if the deque is empty.

---

## Time Complexity

```text
O(1)
```

---

## Example

```java
ArrayDeque<String> deque = new ArrayDeque<>();

deque.add("Java");
deque.add("Python");
deque.add("C++");

System.out.println(deque.peekLast());
```

### Output

```text
C++
```

---

## Important Notes

- Safe version of `getLast()`.
- Never throws an exception for an empty deque.

---

# getLast() vs peekLast()

| Feature | getLast() | peekLast() |
|----------|-----------|------------|
| Removes Element | ❌ | ❌ |
| Empty Deque | Exception | null |
| Recommended | Rarely | Yes |

---

# 5. removeLast()

## Purpose

Removes and returns the last element from the deque.

---

## Syntax

```java
deque.removeLast();
```

---

## Returns

Returns the removed element.

---

## Exception

```text
NoSuchElementException
```

Thrown if the deque is empty.

---

## Time Complexity

```text
O(1)
```

---

## Example

```java
ArrayDeque<String> deque = new ArrayDeque<>();

deque.add("Java");
deque.add("Python");
deque.add("C++");

System.out.println(deque.removeLast());

System.out.println(deque);
```

### Output

```text
C++
[Java, Python]
```

---

## Visualization

Before

```text
Front

Java → Python → C++
```

After

```text
Front

Java → Python
```

---

## Important Notes

- Removes the last element.
- Throws an exception if the deque is empty.

---

# 6. pollLast()

## Purpose

Removes and returns the last element.

Returns `null` if the deque is empty.

---

## Syntax

```java
deque.pollLast();
```

---

## Returns

Returns the removed element.

Returns `null` if the deque is empty.

---

## Time Complexity

```text
O(1)
```

---

## Example

```java
ArrayDeque<String> deque = new ArrayDeque<>();

deque.add("Java");
deque.add("Python");
deque.add("C++");

System.out.println(deque.pollLast());

System.out.println(deque);
```

### Output

```text
C++
[Java, Python]
```

---

## Important Notes

- Safer than `removeLast()`.
- Recommended for most applications.

---

# removeLast() vs pollLast()

| Feature | removeLast() | pollLast() |
|----------|--------------|------------|
| Removes Element | ✅ | ✅ |
| Empty Deque | Exception | null |
| Recommended | Rarely | Yes |

---

# Quick Revision (Rear Operations)

| Method | Inserts | Removes | Returns | Empty Deque |
|----------|----------|----------|----------|--------------|
| addLast() | ✅ | ❌ | ❌ | Exception |
| offerLast() | ✅ | ❌ | ❌ | false |
| getLast() | ❌ | ❌ | Last | Exception |
| peekLast() | ❌ | ❌ | Last | null |
| removeLast() | ❌ | ✅ | Last | Exception |
| pollLast() | ❌ | ✅ | Last | null |

---

# Front vs Rear Operations

| Front Methods | Rear Methods |
|---------------|--------------|
| addFirst() | addLast() |
| offerFirst() | offerLast() |
| getFirst() | getLast() |
| peekFirst() | peekLast() |
| removeFirst() | removeLast() |
| pollFirst() | pollLast() |

---

# Complete Deque Revision Table

| Method | Front | Rear | Safe Version |
|----------|-------|------|--------------|
| Insert | addFirst() | addLast() | offerFirst(), offerLast() |
| Retrieve | getFirst() | getLast() | peekFirst(), peekLast() |
| Remove | removeFirst() | removeLast() | pollFirst(), pollLast() |

> **Remember:** Whenever possible, prefer the **offer**, **peek**, and **poll** family of methods because they handle failure conditions gracefully without throwing exceptions.



# Stack Methods

Although the name suggests that `ArrayDeque` is only a **Deque (Double Ended Queue)**, it can also be used as a **Stack**.

In fact, **Oracle recommends using `ArrayDeque` instead of the legacy `Stack` class** for most stack implementations because it provides better performance and lower synchronization overhead.

---

# What is a Stack?

A **Stack** follows the **LIFO (Last In, First Out)** principle.

This means:

- The **last element inserted** is the **first element removed**.

```text
            Top
             │
             ▼
        +---------+
        |    C    | ← Removed First
        +---------+
        |    B    |
        +---------+
        |    A    |
        +---------+
```

Real-life examples include:

- Stack of plates
- Browser Back button
- Undo/Redo operations
- Function call stack
- Expression evaluation

---

# Stack Methods in ArrayDeque

| Method | Description |
|---------|-------------|
| push(E e) | Inserts an element at the top of the stack |
| pop() | Removes and returns the top element |
| peek() | Returns the top element without removing it |

> **Note:** In `ArrayDeque`, the **top of the stack is the front (head)** of the deque.

---

# Stack Visualization

```text
push("A")
push("B")
push("C")

            Top
             │
             ▼
        +---------+
        |    C    |
        +---------+
        |    B    |
        +---------+
        |    A    |
        +---------+
```

Calling

```java
pop();
```

removes **C** first.

---

# 1. push(E element)

## Purpose

Pushes an element onto the top of the stack.

Internally, this method behaves exactly like `addFirst()`.

---

## Syntax

```java
deque.push(element);
```

---

## Parameters

| Parameter | Description |
|-----------|-------------|
| element | Element to be pushed onto the stack |

---

## Returns

No value is returned.

---

## Time Complexity

| Best | Average | Worst |
|------|----------|--------|
| O(1) | O(1) | O(n)* |

> Worst case occurs only during internal resizing.

---

## Example

```java
ArrayDeque<String> stack = new ArrayDeque<>();

stack.push("Java");
stack.push("Python");
stack.push("C++");

System.out.println(stack);
```

### Output

```text
[C++, Python, Java]
```

---

## Visualization

Before

```text
Top

Python
Java
```

After

```text
Top

C++
Python
Java
```

---

## Important Notes

- Inserts at the front.
- Behaves exactly like `addFirst()`.
- Used to implement Stack behavior.

---

# 2. pop()

## Purpose

Removes and returns the top element of the stack.

Internally, this method behaves like `removeFirst()`.

---

## Syntax

```java
stack.pop();
```

---

## Returns

Returns the removed element.

---

## Exception

```text
NoSuchElementException
```

Thrown if the stack is empty.

---

## Time Complexity

```text
O(1)
```

---

## Example

```java
ArrayDeque<String> stack = new ArrayDeque<>();

stack.push("Java");
stack.push("Python");
stack.push("C++");

System.out.println(stack.pop());

System.out.println(stack);
```

### Output

```text
C++
[Python, Java]
```

---

## Visualization

Before

```text
Top

C++
Python
Java
```

After

```text
Top

Python
Java
```

---

## Important Notes

- Removes the top element.
- Throws an exception if the stack is empty.

---

# 3. peek()

## Purpose

Returns the top element without removing it.

Internally, `peek()` retrieves the first element of the deque.

---

## Syntax

```java
stack.peek();
```

---

## Returns

Returns the top element.

Returns `null` if the stack is empty.

---

## Time Complexity

```text
O(1)
```

---

## Example

```java
ArrayDeque<String> stack = new ArrayDeque<>();

stack.push("Java");
stack.push("Python");
stack.push("C++");

System.out.println(stack.peek());

System.out.println(stack);
```

### Output

```text
C++
[C++, Python, Java]
```

---

## Important Notes

- Does not remove the top element.
- Returns `null` if the stack is empty.

---

# Stack Operation Flow

```java
ArrayDeque<Integer> stack = new ArrayDeque<>();

stack.push(10);
stack.push(20);
stack.push(30);

System.out.println(stack);

System.out.println(stack.peek());

System.out.println(stack.pop());

System.out.println(stack);
```

### Output

```text
[30, 20, 10]
30
30
[20, 10]
```

---

# Internal Mapping

One interesting fact is that Stack methods are simply wrappers around Deque methods.

| Stack Method | Equivalent Deque Method |
|--------------|-------------------------|
| push() | addFirst() |
| pop() | removeFirst() |
| peek() | peekFirst() |

Because of this, `ArrayDeque` does not maintain a separate stack internally.

---

# ArrayDeque vs Stack

| Feature | ArrayDeque | Stack |
|----------|------------|-------|
| Introduced | Java 6 | Java 1.0 |
| Internal Structure | Dynamic Circular Array | Vector |
| Synchronization | ❌ No | ✅ Yes |
| Performance | Faster | Slower |
| Recommended | ✅ Yes | ❌ Legacy |
| Memory Usage | Lower | Higher |

---

# Why Oracle Recommends ArrayDeque?

Oracle recommends `ArrayDeque` instead of `Stack` because:

- It is **not synchronized**, avoiding unnecessary overhead in single-threaded applications.
- It provides **better overall performance**.
- It uses a **dynamic circular array**, improving cache locality.
- It is part of the modern Collections Framework design.

Unless you specifically require the legacy `Stack` API or synchronization, `ArrayDeque` is generally the preferred choice.

---

# Quick Revision

| Method | Description | Empty Stack |
|---------|-------------|-------------|
| push() | Inserts at the top | Exception (capacity-restricted implementations) |
| pop() | Removes the top element | Exception |
| peek() | Returns the top element | null |

---

# Queue vs Stack in ArrayDeque

| Queue | Stack |
|--------|--------|
| FIFO | LIFO |
| add() / offer() | push() |
| remove() / poll() | pop() |
| peek() | peek() |

---

# Queue vs Deque vs Stack

| Feature | Queue | Deque | Stack |
|----------|-------|-------|-------|
| Insert Front | ❌ | ✅ | ✅ (push) |
| Insert Rear | ✅ | ✅ | ❌ |
| Remove Front | ✅ | ✅ | ✅ (pop) |
| Remove Rear | ❌ | ✅ | ❌ |
| Access Front | ✅ | ✅ | ✅ (peek) |
| Access Rear | ❌ | ✅ | ❌ |

---

> **Interview Tip:**  
> `push()`, `pop()`, and `peek()` are **not unique implementations** inside `ArrayDeque`. They simply delegate to `addFirst()`, `removeFirst()`, and `peekFirst()` respectively. Understanding this relationship makes it much easier to remember how `ArrayDeque` works internally.




# Utility & Search Methods

Apart from Queue, Deque, and Stack operations, `ArrayDeque` provides several utility methods that help in checking the size, verifying whether the deque is empty, searching for elements, clearing the deque, and removing specific elements.

These methods are frequently used in real-world applications and coding interviews.

---

# Utility Method Summary

| Method | Description |
|----------|-------------|
| size() | Returns the number of elements in the deque |
| isEmpty() | Checks whether the deque is empty |
| contains(Object o) | Checks whether an element exists |
| clear() | Removes all elements |
| remove(Object o) | Removes the first matching element |
| removeFirstOccurrence(Object o) | Removes the first occurrence |
| removeLastOccurrence(Object o) | Removes the last occurrence |

---

# 1. size()

## Purpose

Returns the total number of elements currently present in the deque.

---

## Syntax

```java
deque.size();
```

---

## Returns

```java
int
```

Number of elements stored in the deque.

---

## Time Complexity

```text
O(1)
```

---

## Example

```java
ArrayDeque<String> deque = new ArrayDeque<>();

deque.add("Java");
deque.add("Python");
deque.add("C++");

System.out.println(deque.size());
```

### Output

```text
3
```

---

## Visualization

```text
Front

Java → Python → C++

Total Elements = 3
```

---

## Important Notes

- Returns only the current number of elements.
- Does not indicate the internal capacity of the deque.

---

# 2. isEmpty()

## Purpose

Checks whether the deque contains any elements.

---

## Syntax

```java
deque.isEmpty();
```

---

## Returns

```java
boolean
```

- `true` → Deque is empty
- `false` → Deque contains elements

---

## Time Complexity

```text
O(1)
```

---

## Example

```java
ArrayDeque<Integer> deque = new ArrayDeque<>();

System.out.println(deque.isEmpty());

deque.add(10);

System.out.println(deque.isEmpty());
```

### Output

```text
true
false
```

---

## Important Notes

Instead of writing:

```java
if (deque.size() == 0)
```

Prefer:

```java
if (deque.isEmpty())
```

It is cleaner and improves code readability.

---

# size() vs isEmpty()

| Feature | size() | isEmpty() |
|----------|---------|-----------|
| Return Type | int | boolean |
| Returns Count | ✅ | ❌ |
| Checks Empty | Indirectly | ✅ |
| Recommended for Empty Check | ❌ | ✅ |

---

# 3. contains(Object element)

## Purpose

Checks whether the specified element exists in the deque.

---

## Syntax

```java
deque.contains(element);
```

---

## Parameters

| Parameter | Description |
|-----------|-------------|
| element | Element to search for |

---

## Returns

```java
boolean
```

- `true` → Element found
- `false` → Element not found

---

## Time Complexity

```text
O(n)
```

---

## Why O(n)?

`ArrayDeque` does not support random indexing or hashing.

It searches elements one by one from the front until it finds a match.

---

## Example

```java
ArrayDeque<String> deque = new ArrayDeque<>();

deque.add("Java");
deque.add("Python");
deque.add("C++");

System.out.println(deque.contains("Python"));

System.out.println(deque.contains("JavaScript"));
```

### Output

```text
true
false
```

---

## Visualization

Searching for **Python**

```text
Java → Python → C++

        ✓ Found
```

---

## Important Notes

- Uses the `equals()` method to compare objects.
- Case-sensitive for `String` objects.
- Stops searching once the first match is found.

---

# 4. clear()

## Purpose

Removes all elements from the deque.

After calling this method, the deque becomes empty.

---

## Syntax

```java
deque.clear();
```

---

## Returns

Nothing.

---

## Time Complexity

```text
O(n)
```

---

## Example

```java
ArrayDeque<String> deque = new ArrayDeque<>();

deque.add("Java");
deque.add("Python");
deque.add("C++");

deque.clear();

System.out.println(deque);

System.out.println(deque.isEmpty());
```

### Output

```text
[]
true
```

---

## Visualization

Before

```text
Java → Python → C++
```

After

```text
(empty)
```

---

## Important Notes

- Removes every element.
- Size becomes zero.
- Internal array may still exist and be reused.

---

# 5. remove(Object element)

## Purpose

Removes the **first matching element** from the deque.

Unlike `remove()`, this method removes a specific object instead of removing the front element.

---

## Syntax

```java
deque.remove(element);
```

---

## Returns

```java
boolean
```

- `true` → Element removed
- `false` → Element not found

---

## Time Complexity

```text
O(n)
```

---

## Example

```java
ArrayDeque<String> deque = new ArrayDeque<>();

deque.add("Java");
deque.add("Python");
deque.add("C++");

deque.remove("Python");

System.out.println(deque);
```

### Output

```text
[Java, C++]
```

---

## Important Notes

- Removes only the first matching element.
- Uses the `equals()` method for comparison.
- Returns `false` if the element is not present.

---

# remove() Overloading

Many beginners confuse these two methods.

| Method | Purpose |
|----------|----------|
| remove() | Removes the first element (Queue operation) |
| remove(Object o) | Removes a specific element |

Example

```java
deque.remove();
```

Removes

```text
Front Element
```

Whereas

```java
deque.remove("Java");
```

Removes

```text
Specific Object
```

---

# 6. removeFirstOccurrence(Object element)

## Purpose

Removes the first occurrence of the specified element.

---

## Syntax

```java
deque.removeFirstOccurrence(element);
```

---

## Returns

```java
boolean
```

---

## Time Complexity

```text
O(n)
```

---

## Example

```java
ArrayDeque<String> deque = new ArrayDeque<>();

deque.add("Java");
deque.add("Python");
deque.add("Java");
deque.add("C++");

deque.removeFirstOccurrence("Java");

System.out.println(deque);
```

### Output

```text
[Python, Java, C++]
```

---

## Visualization

Before

```text
Java → Python → Java → C++
```

After

```text
Python → Java → C++
```

---

## Important Notes

Only the first matching element is removed.

---

# 7. removeLastOccurrence(Object element)

## Purpose

Removes the last occurrence of the specified element.

---

## Syntax

```java
deque.removeLastOccurrence(element);
```

---

## Returns

```java
boolean
```

---

## Time Complexity

```text
O(n)
```

---

## Example

```java
ArrayDeque<String> deque = new ArrayDeque<>();

deque.add("Java");
deque.add("Python");
deque.add("Java");
deque.add("C++");

deque.removeLastOccurrence("Java");

System.out.println(deque);
```

### Output

```text
[Java, Python, C++]
```

---

## Visualization

Before

```text
Java → Python → Java → C++
```

After

```text
Java → Python → C++
```

---

## removeFirstOccurrence() vs removeLastOccurrence()

| Method | Removes |
|----------|----------|
| removeFirstOccurrence() | First matching element |
| removeLastOccurrence() | Last matching element |

---

# Utility Method Comparison

| Method | Return Type | Complexity |
|----------|-------------|------------|
| size() | int | O(1) |
| isEmpty() | boolean | O(1) |
| contains() | boolean | O(n) |
| clear() | void | O(n) |
| remove(Object) | boolean | O(n) |
| removeFirstOccurrence() | boolean | O(n) |
| removeLastOccurrence() | boolean | O(n) |

---

# Quick Revision

| Method | Purpose |
|----------|----------|
| size() | Returns total elements |
| isEmpty() | Checks whether deque is empty |
| contains() | Searches an element |
| clear() | Removes all elements |
| remove(Object) | Removes a specific element |
| removeFirstOccurrence() | Removes first matching element |
| removeLastOccurrence() | Removes last matching element |

---

> **Interview Tip:**  
> There are **two different `remove()` methods** in `ArrayDeque`:
>
> - `remove()` → Removes the **front element** (Queue operation).
> - `remove(Object o)` → Removes the **first matching object**.
>
> Understanding this method overloading is a common interview question and helps avoid confusion while coding.



# Bulk Operations

Bulk operations allow you to perform actions on **multiple elements** at once instead of processing one element at a time.

These methods are inherited from the **Collection** interface.

---

# Bulk Method Summary

| Method | Description |
|----------|-------------|
| addAll(Collection<? extends E> c) | Adds all elements from another collection |
| containsAll(Collection<?> c) | Checks if all elements exist |
| removeAll(Collection<?> c) | Removes all matching elements |
| retainAll(Collection<?> c) | Keeps only the matching elements |

---

# 1. addAll(Collection<? extends E> collection)

## Purpose

Adds all elements from the specified collection into the deque.

The elements are inserted in the same order as they appear in the given collection.

---

## Syntax

```java
deque.addAll(collection);
```

---

## Parameters

| Parameter | Description |
|-----------|-------------|
| collection | Collection containing elements to add |

---

## Returns

```java
boolean
```

Returns `true` if the deque changes after adding the elements.

---

## Time Complexity

```text
O(n)
```

where **n** is the number of elements being added.

---

## Example

```java
ArrayDeque<String> deque = new ArrayDeque<>();

deque.add("Java");
deque.add("Python");

List<String> list = List.of("C++", "JavaScript");

deque.addAll(list);

System.out.println(deque);
```

### Output

```text
[Java, Python, C++, JavaScript]
```

---

## Visualization

Before

```text
Deque

Java → Python
```

Collection

```text
C++
JavaScript
```

After

```text
Java → Python → C++ → JavaScript
```

---

# 2. containsAll(Collection<?> collection)

## Purpose

Checks whether the deque contains **every element** of the specified collection.

---

## Syntax

```java
deque.containsAll(collection);
```

---

## Returns

```java
boolean
```

- `true` → All elements exist
- `false` → At least one element is missing

---

## Time Complexity

```text
O(n × m)
```

where

- n = elements in deque
- m = elements in collection

---

## Example

```java
ArrayDeque<String> deque = new ArrayDeque<>();

deque.add("Java");
deque.add("Python");
deque.add("C++");

List<String> list = List.of("Java", "Python");

System.out.println(deque.containsAll(list));
```

### Output

```text
true
```

---

## Important Notes

The order of elements does **not** matter.

Only their existence is checked.

---

# 3. removeAll(Collection<?> collection)

## Purpose

Removes all elements that are present in the specified collection.

---

## Syntax

```java
deque.removeAll(collection);
```

---

## Returns

```java
boolean
```

Returns `true` if any element is removed.

---

## Time Complexity

```text
O(n × m)
```

---

## Example

```java
ArrayDeque<String> deque = new ArrayDeque<>();

deque.add("Java");
deque.add("Python");
deque.add("C++");
deque.add("JavaScript");

List<String> removeList = List.of("Python", "JavaScript");

deque.removeAll(removeList);

System.out.println(deque);
```

### Output

```text
[Java, C++]
```

---

## Visualization

Before

```text
Java → Python → C++ → JavaScript
```

Remove

```text
Python
JavaScript
```

After

```text
Java → C++
```

---

# 4. retainAll(Collection<?> collection)

## Purpose

Removes every element **except** those present in the specified collection.

Think of this as filtering the deque.

---

## Syntax

```java
deque.retainAll(collection);
```

---

## Returns

```java
boolean
```

Returns `true` if the deque changes.

---

## Time Complexity

```text
O(n × m)
```

---

## Example

```java
ArrayDeque<String> deque = new ArrayDeque<>();

deque.add("Java");
deque.add("Python");
deque.add("C++");
deque.add("JavaScript");

List<String> retainList = List.of("Java", "C++");

deque.retainAll(retainList);

System.out.println(deque);
```

### Output

```text
[Java, C++]
```

---

## Visualization

Before

```text
Java → Python → C++ → JavaScript
```

Keep

```text
Java
C++
```

After

```text
Java → C++
```

---

# Bulk Method Comparison

| Method | Purpose |
|----------|----------|
| addAll() | Add all elements |
| containsAll() | Check all elements |
| removeAll() | Remove matching elements |
| retainAll() | Keep matching elements |

---

# Traversal Methods

Traversal methods are used to visit every element stored inside the deque.

---

# Traversal Method Summary

| Method | Direction |
|----------|-----------|
| iterator() | Front → Rear |
| descendingIterator() | Rear → Front |
| forEach() | Front → Rear |

---

# 1. iterator()

## Purpose

Traverses elements from **front to rear**.

---

## Example

```java
ArrayDeque<String> deque = new ArrayDeque<>();

deque.add("A");
deque.add("B");
deque.add("C");

Iterator<String> iterator = deque.iterator();

while (iterator.hasNext()) {
    System.out.println(iterator.next());
}
```

### Output

```text
A
B
C
```

---

# 2. descendingIterator()

## Purpose

Traverses elements from **rear to front**.

---

## Example

```java
ArrayDeque<String> deque = new ArrayDeque<>();

deque.add("A");
deque.add("B");
deque.add("C");

Iterator<String> iterator = deque.descendingIterator();

while (iterator.hasNext()) {
    System.out.println(iterator.next());
}
```

### Output

```text
C
B
A
```

---

# 3. forEach()

## Purpose

Executes the given action for every element.

---

## Example

```java
ArrayDeque<String> deque = new ArrayDeque<>();

deque.add("Java");
deque.add("Python");
deque.add("C++");

deque.forEach(System.out::println);
```

### Output

```text
Java
Python
C++
```

---

# Traversal Comparison

| Method | Direction |
|----------|-----------|
| iterator() | Front → Rear |
| descendingIterator() | Rear → Front |
| forEach() | Front → Rear |

---

# Conversion Methods

Conversion methods transform the deque into an array.

---

# 1. toArray()

## Purpose

Converts the deque into an `Object[]`.

---

## Example

```java
ArrayDeque<String> deque = new ArrayDeque<>();

deque.add("Java");
deque.add("Python");

Object[] array = deque.toArray();

System.out.println(Arrays.toString(array));
```

### Output

```text
[Java, Python]
```

---

# 2. toArray(T[] array)

## Purpose

Converts the deque into a typed array.

---

## Example

```java
ArrayDeque<String> deque = new ArrayDeque<>();

deque.add("Java");
deque.add("Python");

String[] array = deque.toArray(new String[0]);

System.out.println(Arrays.toString(array));
```

### Output

```text
[Java, Python]
```

---

# Object Methods

`ArrayDeque` inherits several methods from `Object`.

---

# clone()

Creates a shallow copy of the deque.

```java
ArrayDeque<String> copy =
        deque.clone();
```

---

# equals()

Compares two objects for equality.

```java
deque1.equals(deque2);
```

---

# hashCode()

Returns the hash code of the deque.

```java
deque.hashCode();
```

---

# toString()

Returns the string representation of the deque.

```java
System.out.println(deque);
```

Output

```text
[Java, Python, C++]
```

---

# spliterator()

Creates a `Spliterator` for parallel traversal.

```java
Spliterator<String> sp = deque.spliterator();
```

---

# Complete Method Categories

```text
Queue Methods
────────────────────────────
add()
offer()
remove()
poll()
element()
peek()

Deque Methods
────────────────────────────
addFirst()
offerFirst()
getFirst()
peekFirst()
removeFirst()
pollFirst()

addLast()
offerLast()
getLast()
peekLast()
removeLast()
pollLast()

Stack Methods
────────────────────────────
push()
pop()
peek()

Utility Methods
────────────────────────────
size()
isEmpty()
contains()
clear()

Search Methods
────────────────────────────
remove(Object)
removeFirstOccurrence()
removeLastOccurrence()

Bulk Operations
────────────────────────────
addAll()
containsAll()
removeAll()
retainAll()

Traversal
────────────────────────────
iterator()
descendingIterator()
forEach()

Conversion
────────────────────────────
toArray()
toArray(T[])

Object Methods
────────────────────────────
clone()
equals()
hashCode()
toString()
spliterator()
```

---

# Final Summary

`ArrayDeque` is one of the most versatile and efficient collection classes in the Java Collection Framework.

It combines the capabilities of:

- Queue (FIFO)
- Deque (Double Ended Queue)
- Stack (LIFO)

into a single implementation backed by a **dynamic circular array**.

For most modern Java applications involving queue or stack operations, `ArrayDeque` is generally the preferred choice because it offers:

- Excellent performance
- Low memory overhead
- Constant-time insertion and removal at both ends
- Dynamic resizing
- Clean and easy-to-use API

Whether you are preparing for **DSA**, **Java interviews**, or building real-world applications, understanding `ArrayDeque` provides a solid foundation for working with linear data structures in Java.