# Java Queue Interface

## What is Queue?

`Queue` is a child interface of the `Collection` interface.

It represents a collection of elements that are typically processed in **FIFO (First In First Out)** order.

FIFO means the **first element inserted into the queue is the first element removed** from the queue.

```java
public interface Queue<E> extends Collection<E>
```

---

# Queue Hierarchy

```text
Iterable
    ↑
Collection
    ↑
   Queue
 ┌────┼──────────────┐
 ↓    ↓              ↓
Deque PriorityQueue BlockingQueue
  ↑
ArrayDeque
  ↑
LinkedList
```

> **Note:** `BlockingQueue` is mainly used in multithreading and concurrent programming. It will be covered separately later.

---

# Features of Queue

* Follows FIFO (First In First Out)
* Ordered Collection
* Typically inserts elements at the rear
* Typically removes elements from the front
* Allows Duplicate Elements
* Dynamic Size
* Supports Generics
* Most implementations do **not** support random access (index-based access)
* Can be traversed using Iterator, Enhanced For Loop, forEach() and Stream API

---

# Types of Queue Implementations

## 1. ArrayDeque

### Description

* Most commonly used Queue implementation
* Internally uses a resizable array
* Faster than LinkedList for Queue operations
* Maintains insertion order
* Does not allow null elements
* Recommended for general-purpose Queue implementation

### Example

```java
Queue<Integer> queue = new ArrayDeque<>();
```

---

## 2. LinkedList

### Description

* Implements both `List` and `Deque`
* Can also be used as a Queue
* Internally uses a Doubly Linked List
* Maintains insertion order
* Allows null elements
* Suitable when LinkedList features are also required

### Example

```java
Queue<Integer> queue = new LinkedList<>();
```

---

## 3. PriorityQueue

### Description

* Stores elements according to their priority
* Does **not** maintain insertion order
* By default, the smallest element has the highest priority
* Internally implemented using a Binary Heap
* Does not allow null elements
* Commonly used for scheduling and priority-based processing

### Example

```java
Queue<Integer> queue = new PriorityQueue<>();
```

---

# Difference Between Queue Implementations

| Feature                   | ArrayDeque    | LinkedList                    | PriorityQueue                 |
| ------------------------- | ------------- | ----------------------------- | ----------------------------- |
| Data Structure            | Dynamic Array | Doubly Linked List            | Binary Heap                   |
| Maintains Insertion Order | Yes           | Yes                           | No                            |
| Processing Order          | FIFO          | FIFO                          | Priority Based                |
| Duplicate Elements        | Yes           | Yes                           | Yes                           |
| Null Elements             | No            | Yes                           | No                            |
| Random Access             | No            | Yes (via List methods)        | No                            |
| Performance               | Fast          | Moderate                      | Fast                          |
| Recommended               | ✅ Yes         | When List features are needed | For Priority-based processing |

---

# Methods Inherited from Collection

Since `Queue` extends the `Collection` interface, it inherits all Collection methods.

```java
add()
addAll()

remove(Object)
removeAll()
retainAll()

contains()
containsAll()

size()
isEmpty()

clear()

iterator()

toArray()
toArray(T[])

stream()
parallelStream()

equals()
hashCode()
```

> **Note:** These methods are inherited from `Collection` and are common to most Collection Framework interfaces.

---

# Additional Methods Provided by Queue

Queue provides several methods that are **not available in the Collection interface**.

These methods are specifically designed for queue operations such as inserting, removing, and accessing the front element.

```java
add()
offer()

remove()
poll()

element()
peek()
```

---

## Difference Between Queue Specific Methods

| Operation      | Exception Version | Safe Version |
| -------------- | ----------------- | ------------ |
| Insert         | `add()`           | `offer()`    |
| Remove         | `remove()`        | `poll()`     |
| Retrieve Front | `element()`       | `peek()`     |

### Recommended Methods

For most applications, prefer using the safe methods because they avoid exceptions when the queue is empty or insertion fails.

```java
offer()

poll()

peek()
```

These methods return `false` or `null` instead of throwing an exception, making them safer for general-purpose programming.

---

## 1. add()

Inserts the specified element into the queue.

If the element cannot be inserted due to capacity restrictions, this method throws an exception.

### Syntax

```java
boolean add(E e)
```

### Example

```java
queue.add(10);
```

---

## 2. offer()

Inserts the specified element into the queue.

Unlike `add()`, it returns `false` instead of throwing an exception if insertion fails.

### Syntax

```java
boolean offer(E e)
```

### Example

```java
queue.offer(20);
```

---

## 3. remove()

Removes and returns the front element of the queue.

If the queue is empty, it throws a `NoSuchElementException`.

### Syntax

```java
E remove()
```

### Example

```java
queue.remove();
```

---

## 4. poll()

Removes and returns the front element of the queue.

Unlike `remove()`, it returns `null` if the queue is empty.

### Syntax

```java
E poll()
```

### Example

```java
queue.poll();
```

---

## 5. element()

Returns the front element of the queue without removing it.

If the queue is empty, it throws a `NoSuchElementException`.

### Syntax

```java
E element()
```

### Example

```java
queue.element();
```

---

## 6. peek()

Returns the front element of the queue without removing it.

Unlike `element()`, it returns `null` if the queue is empty.

### Syntax

```java
E peek()
```

### Example

```java
queue.peek();
```

---

# Exception Methods vs Safe Methods

Queue provides two versions for most operations.

| Operation    | Exception Version | Safe Version |
| ------------ | ----------------- | ------------ |
| Insert       | `add()`           | `offer()`    |
| Remove       | `remove()`        | `poll()`     |
| Access Front | `element()`       | `peek()`     |

### Which Should You Use?

For most real-world applications, the safe methods are recommended.

```java
offer()
poll()
peek()
```

These methods avoid unnecessary exceptions and make programs more robust.

---

# Ways to Traverse a Queue

## 1. Enhanced For Loop

The simplest way to traverse a Queue.

```java
for(Integer value : queue)
{
    System.out.println(value);
}
```

> **Recommended:** Best when you only need to read the elements.

---

## 2. Iterator

Returns an `Iterator` object for sequential traversal.

```java
Iterator<Integer> it = queue.iterator();

while(it.hasNext())
{
    System.out.println(it.next());
}
```

> **Recommended:** Useful when removing elements while iterating.

---

## 3. forEach()

Executes the given action for every element.

```java
queue.forEach(System.out::println);
```

> Introduced in **Java 8**.

---

## 4. toArray()

Converts the Queue into an array.

```java
Object[] arr = queue.toArray();

for(Object value : arr)
{
    System.out.println(value);
}
```

---

## 5. Stream

Traverses the Queue using Java Stream API.

```java
queue.stream().forEach(System.out::println);
```

---

# Queue Recommendations

| Requirement               | Recommended Implementation        |
| ------------------------- | --------------------------------- |
| Normal Queue Operations   | ArrayDeque                        |
| Queue + List Features     | LinkedList                        |
| Priority Based Processing | PriorityQueue                     |
| Thread Safe Queue         | BlockingQueue *(Not Covered Yet)* |

---

# Time Complexity

| Operation  | ArrayDeque | LinkedList | PriorityQueue |
| ---------- | ---------- | ---------- | ------------- |
| add()      | O(1)       | O(1)       | O(log n)      |
| offer()    | O(1)       | O(1)       | O(log n)      |
| remove()   | O(1)       | O(1)       | O(log n)      |
| poll()     | O(1)       | O(1)       | O(log n)      |
| peek()     | O(1)       | O(1)       | O(1)          |
| element()  | O(1)       | O(1)       | O(1)          |
| contains() | O(n)       | O(n)       | O(n)          |
| size()     | O(1)       | O(1)       | O(1)          |

---

# When to Use Which Queue?

## Use **ArrayDeque** when:

* Implementing a normal Queue
* Best performance is required
* FIFO behavior is needed
* General-purpose Queue implementation

---

## Use **LinkedList** when:

* You also need List operations
* Frequent insertions and deletions are required
* Working with both Queue and List in the same program

---

## Use **PriorityQueue** when:

* Elements should be processed according to priority
* Implementing scheduling algorithms
* Solving graph algorithms (e.g., Dijkstra's Algorithm)
* Building task schedulers or priority-based systems


---

# Interview Questions

### Q1. What is Queue?

A `Queue` is an interface in the Java Collection Framework that follows the **FIFO (First In First Out)** principle.

---

### Q2. Which interface does Queue extend?

```java
Collection
```

---

### Q3. What does FIFO mean?

FIFO stands for **First In First Out**.

The first element inserted into the queue is the first element removed.

---

### Q4. Does Queue maintain insertion order?

It depends on the implementation.

* **ArrayDeque** → Yes
* **LinkedList** → Yes
* **PriorityQueue** → No (maintains priority order)

---

### Q5. Does Queue allow duplicate elements?

Yes.

Most Queue implementations allow duplicate elements.

---

### Q6. Can Queue store null values?

It depends on the implementation.

* **ArrayDeque** → No
* **PriorityQueue** → No
* **LinkedList** → Yes

---

### Q7. Why can't we create an object of Queue?

Because `Queue` is an **interface**.

Objects must be created using one of its implementing classes.

Example:

```java
Queue<Integer> queue = new ArrayDeque<>();
```

---

### Q8. Which Queue implementation is recommended for normal Queue operations?

```java
ArrayDeque
```

---

### Q9. Which Queue implementation stores elements according to priority?

```java
PriorityQueue
```

---

### Q10. Does PriorityQueue maintain insertion order?

No.

It maintains **priority order**.

---

### Q11. What is the difference between `add()` and `offer()`?

| add()                                  | offer()                            |
| -------------------------------------- | ---------------------------------- |
| Throws an exception if insertion fails | Returns `false` if insertion fails |

---

### Q12. What is the difference between `remove()` and `poll()`?

| remove()                                  | poll()                               |
| ----------------------------------------- | ------------------------------------ |
| Throws an exception if the queue is empty | Returns `null` if the queue is empty |

---

### Q13. What is the difference between `element()` and `peek()`?

| element()                                 | peek()                               |
| ----------------------------------------- | ------------------------------------ |
| Throws an exception if the queue is empty | Returns `null` if the queue is empty |

---

### Q14. Which Queue implementation is internally based on a Binary Heap?

```java
PriorityQueue
```

---

### Q15. Can Queue be traversed using Iterator?

Yes.

Queue supports:

* Enhanced For Loop
* Iterator
* forEach()
* Stream API
* toArray()

---

### Q16. Does Queue support random access using an index?

No.

Queue does not provide methods like `get(index)`.

---

### Q17. Which Queue implementation also implements List?

```java
LinkedList
```

---

### Q18. Which Queue implementation provides the best performance for general-purpose Queue operations?

```java
ArrayDeque
```

---

# Quick Revision

### Queue

* Child interface of `Collection`
* Follows FIFO (First In First Out)
* Ordered processing of elements
* Supports Generics
* Allows duplicate elements
* Dynamic in size

---

### Common Queue Implementations

* ArrayDeque
* LinkedList
* PriorityQueue

---

### Queue Specific Methods

```java
add()
offer()

remove()
poll()

element()
peek()
```

---

### Safe Methods

```java
offer()

poll()

peek()
```

These methods are generally preferred because they return `false` or `null` instead of throwing exceptions.

---

### Recommended Implementation

| Requirement          | Implementation |
| -------------------- | -------------- |
| Normal Queue         | ArrayDeque     |
| Queue + List         | LinkedList     |
| Priority Based Queue | PriorityQueue  |

---

# Summary

* `Queue` is an interface in the Java Collection Framework.
* It extends the `Collection` interface.
* Most Queue implementations follow the **FIFO (First In First Out)** principle.
* `PriorityQueue` is an exception because it processes elements according to priority.
* `ArrayDeque` is the preferred implementation for general-purpose Queue operations.
* Queue provides six additional methods beyond those inherited from `Collection`:

    * `add()`
    * `offer()`
    * `remove()`
    * `poll()`
    * `element()`
    * `peek()`
* Queue can be traversed using `Iterator`, Enhanced For Loop, `forEach()`, `toArray()`, and the Stream API.
* Understanding the differences between Queue implementations helps in selecting the right implementation for different use cases.
