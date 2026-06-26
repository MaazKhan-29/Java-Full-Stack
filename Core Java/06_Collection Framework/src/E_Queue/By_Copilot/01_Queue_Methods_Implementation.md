# Queue Methods - Complete Implementation Guide

## Overview
This guide provides detailed code implementation of all Queue methods with beginner-friendly explanations.

---

# Table of Contents
1. [Insertion Methods](#insertion-methods)
2. [Removal Methods](#removal-methods)
3. [Retrieval Methods](#retrieval-methods)
4. [Common Collection Methods](#common-collection-methods)
5. [Practical Examples](#practical-examples)

---

# Insertion Methods

## 1. add(E e) - Add Element to Queue

### Purpose
Inserts an element at the rear of the queue. If the insertion fails, it throws an exception.

### Method Signature
```java
boolean add(E e)
```

### Return Value
- Returns `true` if the element was added successfully
- Throws `IllegalStateException` if the element cannot be added due to capacity

### Code Implementation
```java
import java.util.Queue;
import java.util.LinkedList;

public class QueueAddExample {
    public static void main(String[] args) {
        // Create a Queue using LinkedList implementation
        Queue<Integer> queue = new LinkedList<>();
        
        // Add elements to the queue
        queue.add(10);  // Adds 10 at the rear
        queue.add(20);  // Adds 20 at the rear
        queue.add(30);  // Adds 30 at the rear
        
        System.out.println("Queue after adding elements: " + queue);
        // Output: Queue after adding elements: [10, 20, 30]
    }
}
```

### Key Points
- Elements are added at the **rear** of the queue
- This method follows the FIFO principle
- If queue is at capacity (rare with standard implementations), throws exception

### Step-by-Step Explanation
```
Initial Queue: []
After add(10): [10]          <- 10 added at rear
After add(20): [10, 20]      <- 20 added at rear
After add(30): [10, 20, 30]  <- 30 added at rear
```

---

## 2. offer(E e) - Add Element Safely

### Purpose
Inserts an element at the rear of the queue safely. Returns `false` instead of throwing an exception if insertion fails.

### Method Signature
```java
boolean offer(E e)
```

### Return Value
- Returns `true` if the element was successfully added
- Returns `false` if the element cannot be added (does NOT throw exception)

### Code Implementation
```java
import java.util.Queue;
import java.util.ArrayDeque;

public class QueueOfferExample {
    public static void main(String[] args) {
        // Create a Queue using ArrayDeque (does not allow null)
        Queue<String> queue = new ArrayDeque<>();
        
        // Using offer() to add elements safely
        boolean result1 = queue.offer("Apple");   // Returns true
        boolean result2 = queue.offer("Banana");  // Returns true
        boolean result3 = queue.offer("Cherry");  // Returns true
        
        System.out.println("Queue: " + queue);
        System.out.println("Result of offer('Apple'): " + result1);  // true
        
        // offer() is safer because it doesn't throw exceptions
        // even in edge cases
        if (queue.offer("Date")) {
            System.out.println("Successfully added Date");
        }
    }
}
```

### Key Points
- **Safer than `add()`** because it returns `false` instead of throwing exception
- No exception is thrown on failure
- **Recommended method** for production code
- Elements are added at the **rear**

### When to Use
- Use `offer()` in most cases instead of `add()`
- Better for handling edge cases gracefully

---

# Removal Methods

## 3. remove() - Remove Front Element (Exception Version)

### Purpose
Removes and returns the front element of the queue. Throws an exception if the queue is empty.

### Method Signature
```java
E remove()
```

### Return Value
- Returns the front element of the queue
- Throws `NoSuchElementException` if the queue is empty

### Code Implementation
```java
import java.util.Queue;
import java.util.LinkedList;
import java.util.NoSuchElementException;

public class QueueRemoveExample {
    public static void main(String[] args) {
        Queue<Integer> queue = new LinkedList<>();
        
        // Add elements to the queue
        queue.add(100);
        queue.add(200);
        queue.add(300);
        
        System.out.println("Original Queue: " + queue);
        // Output: Original Queue: [100, 200, 300]
        
        // Remove and print elements from front
        int frontElement1 = queue.remove();  // Returns 100, removes from front
        System.out.println("Removed: " + frontElement1);  // 100
        System.out.println("Queue after remove(): " + queue);  // [200, 300]
        
        int frontElement2 = queue.remove();  // Returns 200
        System.out.println("Removed: " + frontElement2);  // 200
        System.out.println("Queue: " + queue);  // [300]
        
        int frontElement3 = queue.remove();  // Returns 300
        System.out.println("Removed: " + frontElement3);  // 300
        System.out.println("Queue: " + queue);  // []
        
        // This will throw an exception because queue is empty
        try {
            queue.remove();  // Throws NoSuchElementException
        } catch (NoSuchElementException e) {
            System.out.println("Exception: Queue is empty!");
        }
    }
}
```

### Step-by-Step Explanation
```
Queue: [100, 200, 300]
         ↑ (front)
After remove(): [200, 300]  <- 100 removed from front
After remove(): [300]       <- 200 removed from front
After remove(): []          <- 300 removed from front
Next remove(): ❌ Exception (queue is empty)
```

### Key Points
- Removes from the **front** (head) of the queue
- Follows FIFO principle
- Throws exception if queue is empty
- Not recommended for production code (unsafe)

---

## 4. poll() - Remove Front Element Safely

### Purpose
Removes and returns the front element of the queue. Returns `null` if the queue is empty (no exception).

### Method Signature
```java
E poll()
```

### Return Value
- Returns the front element and removes it
- Returns `null` if the queue is empty (no exception thrown)

### Code Implementation
```java
import java.util.Queue;
import java.util.ArrayDeque;

public class QueuePollExample {
    public static void main(String[] args) {
        Queue<String> queue = new ArrayDeque<>();
        
        // Add some elements
        queue.add("Task1");
        queue.add("Task2");
        queue.add("Task3");
        
        System.out.println("Original Queue: " + queue);
        
        // poll() is safer - doesn't throw exception if empty
        String task1 = queue.poll();  // Returns "Task1", removes it
        System.out.println("Processed: " + task1);  // Task1
        System.out.println("Remaining Queue: " + queue);  // [Task2, Task3]
        
        String task2 = queue.poll();  // Returns "Task2"
        System.out.println("Processed: " + task2);  // Task2
        
        String task3 = queue.poll();  // Returns "Task3"
        System.out.println("Processed: " + task3);  // Task3
        
        // poll() returns null when queue is empty (no exception!)
        String noTask = queue.poll();  // Returns null
        System.out.println("No more tasks: " + noTask);  // null
        
        // Safe way to check and process
        if (queue.poll() != null) {
            System.out.println("More tasks to process");
        } else {
            System.out.println("Queue is empty - no more tasks");
        }
    }
}
```

### Step-by-Step Explanation
```
Queue: [Task1, Task2, Task3]
         ↑ (front)
After poll(): [Task2, Task3]  <- Task1 removed, returned
After poll(): [Task3]         <- Task2 removed, returned
After poll(): []              <- Task3 removed, returned
Next poll(): null             <- Queue empty, returns null (✓ safe!)
```

### Key Points
- Removes from the **front**
- Returns `null` if queue is empty (safe)
- **Recommended method** for production use
- No exception throwing - better for error handling

### When to Use poll() vs remove()
```java
// Use poll() - Safer
Integer element = queue.poll();
if (element != null) {
    processElement(element);
}

// Avoid remove() unless you know queue is not empty
try {
    Integer element = queue.remove();
} catch (NoSuchElementException e) {
    // Handle error
}
```

---

# Retrieval Methods

## 5. element() - Get Front Element (Exception Version)

### Purpose
Returns the front element of the queue without removing it. Throws an exception if the queue is empty.

### Method Signature
```java
E element()
```

### Return Value
- Returns the front element without removing it
- Throws `NoSuchElementException` if the queue is empty

### Code Implementation
```java
import java.util.Queue;
import java.util.LinkedList;
import java.util.NoSuchElementException;

public class QueueElementExample {
    public static void main(String[] args) {
        Queue<Integer> queue = new LinkedList<>();
        
        // Add elements
        queue.add(50);
        queue.add(60);
        queue.add(70);
        
        System.out.println("Queue: " + queue);
        
        // element() returns front without removing
        int front1 = queue.element();  // Returns 50, doesn't remove
        System.out.println("Front element: " + front1);  // 50
        System.out.println("Queue after element(): " + queue);  // [50, 60, 70] - unchanged!
        
        // Call again - same element returned
        int front2 = queue.element();  // Returns 50 again
        System.out.println("Front element: " + front2);  // 50
        System.out.println("Queue still: " + queue);  // [50, 60, 70]
        
        // Now remove the front element
        queue.remove();  // Removes 50
        System.out.println("Queue after remove(): " + queue);  // [60, 70]
        
        // element() now returns next front element
        int newFront = queue.element();  // Returns 60
        System.out.println("New front: " + newFront);  // 60
        
        // What happens with empty queue?
        queue.clear();  // Empty the queue
        try {
            queue.element();  // Throws NoSuchElementException
        } catch (NoSuchElementException e) {
            System.out.println("Exception: Queue is empty!");
        }
    }
}
```

### Important Difference: element() vs remove()
```java
Queue<Integer> queue = new LinkedList<>();
queue.add(10);
queue.add(20);

// Using element() - doesn't remove
System.out.println(queue.element());  // Prints: 10
System.out.println(queue);             // Queue: [10, 20] - still there!

// Using remove() - removes the element
System.out.println(queue.remove());   // Prints: 10
System.out.println(queue);             // Queue: [20] - removed!
```

### Key Points
- **Does NOT remove** the element from queue
- Just lets you see the front element
- Throws exception if queue is empty
- Useful for checking without modifying

---

## 6. peek() - Get Front Element Safely

### Purpose
Returns the front element of the queue without removing it. Returns `null` if the queue is empty (no exception).

### Method Signature
```java
E peek()
```

### Return Value
- Returns the front element without removing it
- Returns `null` if the queue is empty (no exception)

### Code Implementation
```java
import java.util.Queue;
import java.util.ArrayDeque;

public class QueuePeekExample {
    public static void main(String[] args) {
        Queue<String> queue = new ArrayDeque<>();
        
        // Add elements
        queue.add("Priority1");
        queue.add("Priority2");
        queue.add("Priority3");
        
        // peek() - check front without removing (safe)
        String front1 = queue.peek();  // Returns "Priority1", doesn't remove
        System.out.println("Front task: " + front1);  // Priority1
        System.out.println("Queue after peek(): " + queue);  // [Priority1, Priority2, Priority3]
        
        // peek() again - same element
        String front2 = queue.peek();  // Returns "Priority1" again
        System.out.println("Still front: " + front2);  // Priority1
        
        // Use peek() to check if we should process
        if (queue.peek() != null) {
            System.out.println("Next task to process: " + queue.peek());
        }
        
        // Now actually remove the front
        queue.poll();  // Removes Priority1
        System.out.println("Queue after poll(): " + queue);  // [Priority2, Priority3]
        
        // peek() now shows next front
        String newFront = queue.peek();  // Returns "Priority2"
        System.out.println("New front: " + newFront);  // Priority2
        
        // What about empty queue?
        queue.clear();  // Empty the queue
        
        String result = queue.peek();  // Returns null (no exception!)
        System.out.println("Peek on empty queue: " + result);  // null
        
        // Safe checking
        if (queue.peek() == null) {
            System.out.println("Queue is empty!");
        }
    }
}
```

### Practical Real-World Example
```java
public class TaskScheduler {
    private Queue<Task> tasks = new ArrayDeque<>();
    
    // Safe way to check if there are tasks
    public void scheduleNextTask() {
        // Using peek() - safe check without removing
        Task nextTask = tasks.peek();
        
        if (nextTask != null) {
            // Task exists - process it
            System.out.println("Processing: " + nextTask);
            tasks.poll();  // Now remove it
        } else {
            // No tasks - do nothing
            System.out.println("No tasks to process");
        }
    }
}
```

### Key Points
- **Does NOT remove** the element
- Returns `null` if queue is empty (safe)
- **Recommended method** for checking front element
- Perfect for conditional processing

---

# Common Collection Methods

## 7. size()

Returns the number of elements in the queue.

```java
Queue<Integer> queue = new LinkedList<>();
queue.add(10);
queue.add(20);
queue.add(30);

int count = queue.size();  // Returns 3
System.out.println("Queue size: " + count);  // 3
```

---

## 8. isEmpty()

Returns `true` if the queue contains no elements.

```java
Queue<Integer> queue = new LinkedList<>();

boolean empty1 = queue.isEmpty();  // true
System.out.println("Is queue empty? " + empty1);  // true

queue.add(100);

boolean empty2 = queue.isEmpty();  // false
System.out.println("Is queue empty? " + empty2);  // false
```

---

## 9. clear()

Removes all elements from the queue.

```java
Queue<String> queue = new LinkedList<>();
queue.add("A");
queue.add("B");
queue.add("C");

System.out.println("Before clear: " + queue);  // [A, B, C]
queue.clear();
System.out.println("After clear: " + queue);   // []
```

---

## 10. contains(Object)

Returns `true` if the queue contains the specified element.

```java
Queue<String> queue = new LinkedList<>();
queue.add("Red");
queue.add("Green");
queue.add("Blue");

boolean hasRed = queue.contains("Red");    // true
boolean hasYellow = queue.contains("Yellow");  // false

System.out.println("Contains 'Red': " + hasRed);      // true
System.out.println("Contains 'Yellow': " + hasYellow); // false
```

---

# Practical Examples

## Example 1: Simple Queue Operations

```java
import java.util.Queue;
import java.util.LinkedList;

public class SimpleQueueExample {
    public static void main(String[] args) {
        // Create queue for a print queue system
        Queue<String> printQueue = new LinkedList<>();
        
        // Add print jobs
        printQueue.offer("Document1.pdf");
        printQueue.offer("Document2.pdf");
        printQueue.offer("Document3.pdf");
        printQueue.offer("Document4.pdf");
        
        System.out.println("Print Queue: " + printQueue);
        System.out.println("Queue size: " + printQueue.size());
        
        // Process print jobs (FIFO order)
        while (!printQueue.isEmpty()) {
            String job = printQueue.poll();  // Get and remove front job
            System.out.println("Printing: " + job);
        }
        
        System.out.println("All jobs printed!");
        System.out.println("Queue empty: " + printQueue.isEmpty());
    }
}

// Output:
// Print Queue: [Document1.pdf, Document2.pdf, Document3.pdf, Document4.pdf]
// Queue size: 4
// Printing: Document1.pdf
// Printing: Document2.pdf
// Printing: Document3.pdf
// Printing: Document4.pdf
// All jobs printed!
// Queue empty: true
```

---

## Example 2: Bank Customer Queue

```java
import java.util.Queue;
import java.util.ArrayDeque;

public class BankQueueExample {
    public static void main(String[] args) {
        // Create a queue for bank customers
        Queue<String> customerQueue = new ArrayDeque<>();
        
        // Customers arrive and join the queue
        System.out.println("=== Customers arriving ===");
        customerQueue.offer("Customer-001");
        customerQueue.offer("Customer-002");
        customerQueue.offer("Customer-003");
        customerQueue.offer("Customer-004");
        
        System.out.println("Total customers waiting: " + customerQueue.size());
        
        // Check who's next without removing them
        System.out.println("\n=== Checking next customer ===");
        String nextCustomer = customerQueue.peek();
        System.out.println("Next customer: " + nextCustomer);
        System.out.println("Customers still in queue: " + customerQueue.size());
        
        // Serve customers one by one
        System.out.println("\n=== Serving customers ===");
        while (!customerQueue.isEmpty()) {
            String customer = customerQueue.poll();  // Remove and serve
            System.out.println("Serving: " + customer);
        }
        
        System.out.println("\nAll customers served!");
    }
}

// Output:
// === Customers arriving ===
// Total customers waiting: 4
// 
// === Checking next customer ===
// Next customer: Customer-001
// Customers still in queue: 4
// 
// === Serving customers ===
// Serving: Customer-001
// Serving: Customer-002
// Serving: Customer-003
// Serving: Customer-004
// 
// All customers served!
```

---

## Example 3: Complete Queue Methods Demo

```java
import java.util.Queue;
import java.util.LinkedList;

public class CompleteQueueMethodsDemo {
    public static void main(String[] args) {
        Queue<Integer> queue = new LinkedList<>();
        
        System.out.println("=== Queue Methods Demo ===\n");
        
        // INSERTION METHODS
        System.out.println("1. INSERTION METHODS");
        System.out.println("Using add() and offer():");
        queue.add(10);           // Add 10
        queue.offer(20);         // Offer 20
        queue.add(30);           // Add 30
        System.out.println("Queue after insertions: " + queue);
        System.out.println("Size: " + queue.size() + "\n");
        
        // RETRIEVAL METHODS (without removal)
        System.out.println("2. RETRIEVAL METHODS (without removal)");
        System.out.println("Using peek() to see front: " + queue.peek());
        System.out.println("Using element() to see front: " + queue.element());
        System.out.println("Queue unchanged: " + queue + "\n");
        
        // REMOVAL METHODS
        System.out.println("3. REMOVAL METHODS");
        System.out.println("Using poll() to remove front: " + queue.poll());
        System.out.println("Queue after poll(): " + queue);
        
        System.out.println("Using remove() to remove front: " + queue.remove());
        System.out.println("Queue after remove(): " + queue + "\n");
        
        // OTHER METHODS
        System.out.println("4. OTHER METHODS");
        System.out.println("isEmpty(): " + queue.isEmpty());
        System.out.println("contains(30): " + queue.contains(30));
        
        queue.add(40);
        queue.add(50);
        System.out.println("After adding 40, 50: " + queue);
        System.out.println("size(): " + queue.size());
        
        System.out.println("Clearing queue...");
        queue.clear();
        System.out.println("Queue after clear(): " + queue);
        System.out.println("isEmpty(): " + queue.isEmpty());
    }
}

// Output:
// === Queue Methods Demo ===
// 
// 1. INSERTION METHODS
// Using add() and offer():
// Queue after insertions: [10, 20, 30]
// Size: 3
// 
// 2. RETRIEVAL METHODS (without removal)
// Using peek() to see front: 10
// Using element() to see front: 10
// Queue unchanged: [10, 20, 30]
// 
// 3. REMOVAL METHODS
// Using poll() to remove front: 10
// Queue after poll(): [20, 30]
// Using remove() to remove front: 20
// Queue after remove(): [30]
// 
// 4. OTHER METHODS
// isEmpty(): false
// contains(30): true
// After adding 40, 50: [30, 40, 50]
// size(): 3
// Clearing queue...: []
// isEmpty(): true
```

---

# Quick Reference Table

| Method | Purpose | Returns | If Empty | Safe? |
|--------|---------|---------|----------|-------|
| **add()** | Insert at rear | `true` | Exception | ❌ |
| **offer()** | Insert at rear | `true/false` | `false` | ✅ |
| **remove()** | Remove from front | Element | Exception | ❌ |
| **poll()** | Remove from front | Element/null | `null` | ✅ |
| **element()** | Get front | Element | Exception | ❌ |
| **peek()** | Get front | Element/null | `null` | ✅ |
| **size()** | Get count | int | - | ✅ |
| **isEmpty()** | Check if empty | boolean | - | ✅ |
| **clear()** | Remove all | void | - | ✅ |
| **contains()** | Check existence | boolean | - | ✅ |

---

# Best Practices

## 1. Prefer Safe Methods
```java
// ✅ Good - uses safe methods
Integer value = queue.poll();
if (value != null) {
    process(value);
}

// ❌ Avoid - throws exceptions
try {
    Integer value = queue.remove();
} catch (NoSuchElementException e) {
    // Handle error
}
```

## 2. Use Meaningful Checks
```java
// ✅ Good
if (!queue.isEmpty()) {
    String nextTask = queue.peek();
}

// ✅ Also good
String nextTask = queue.peek();
if (nextTask != null) {
    process(nextTask);
}
```

## 3. Choose Right Implementation
```java
// For general purpose
Queue<Integer> queue = new ArrayDeque<>();

// When you need List features too
Queue<Integer> queue = new LinkedList<>();

// When priority matters
Queue<Integer> queue = new PriorityQueue<>();
```

---

# Summary

- **add()** and **offer()**: Insert elements at rear
- **remove()** and **poll()**: Remove from front
- **element()** and **peek()**: Get front without removing
- **Prefer safe methods**: offer(), poll(), peek()
- **FIFO Processing**: First in, first out
- **Use isEmpty()**: Before operations that assume non-empty queue
