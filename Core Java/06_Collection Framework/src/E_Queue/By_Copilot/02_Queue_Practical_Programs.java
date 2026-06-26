package E_Queue.By_Copilot; /**
 * Queue - Practical Programs
 * 
 * This file contains complete, runnable examples demonstrating all Queue methods
 * with beginner-friendly explanations and real-world use cases.
 * 
 * Topics Covered:
 * 1. Basic Queue Operations
 * 2. Customer Service Queue (Real-world example)
 * 3. Task Processing Queue
 * 4. Priority-based Task Queue
 * 5. Message Queue System
 * 
 * @author Revision Notes
 * @version 1.0
 */

import java.util.Queue;
import java.util.LinkedList;
import java.util.ArrayDeque;
import java.util.PriorityQueue;

// ============================================================================
// PROGRAM 1: Basic Queue Operations
// ============================================================================
class Program1_BasicQueueOperations {
    public static void main(String[] args) {
        System.out.println("========== PROGRAM 1: Basic Queue Operations ==========\n");
        
        // Step 1: Create a Queue
        Queue<Integer> numbers = new LinkedList<>();
        
        // Step 2: Add elements (Insertion at rear)
        System.out.println("Step 1: Adding elements to queue...");
        numbers.add(10);      // Add first element
        numbers.add(20);      // Add second element
        numbers.offer(30);    // Offer third element
        numbers.offer(40);    // Offer fourth element
        
        System.out.println("Queue after additions: " + numbers);
        System.out.println("Queue size: " + numbers.size() + "\n");
        
        // Step 3: View front element without removing
        System.out.println("Step 2: Viewing front element (without removal)...");
        System.out.println("peek() returns: " + numbers.peek());
        System.out.println("element() returns: " + numbers.element());
        System.out.println("Queue unchanged: " + numbers + "\n");
        
        // Step 4: Remove and process elements
        System.out.println("Step 3: Removing and processing elements...");
        while (!numbers.isEmpty()) {
            int front = numbers.poll();
            System.out.println("Removed: " + front + " | Remaining: " + numbers);
        }
        
        // Step 5: Check empty queue
        System.out.println("\nQueue is now empty: " + numbers.isEmpty());
        System.out.println("Trying to poll from empty queue: " + numbers.poll() + "\n");
    }
}

// ============================================================================
// PROGRAM 2: Customer Service Queue (Real-world Example)
// ============================================================================
class Program2_CustomerServiceQueue {
    public static void main(String[] args) {
        System.out.println("========== PROGRAM 2: Customer Service Queue ==========\n");
        
        // Create a queue to manage customers waiting for service
        Queue<Customer> serviceQueue = new ArrayDeque<>();
        
        // Step 1: Customers arrive and join the queue
        System.out.println("=== CUSTOMERS ARRIVING ===");
        serviceQueue.offer(new Customer("Alice", 1001));
        serviceQueue.offer(new Customer("Bob", 1002));
        serviceQueue.offer(new Customer("Charlie", 1003));
        serviceQueue.offer(new Customer("Diana", 1004));
        
        System.out.println("Total customers waiting: " + serviceQueue.size());
        
        // Step 2: Service counter checks who's next (without removing)
        System.out.println("\n=== CHECKING NEXT CUSTOMER ===");
        Customer nextCustomer = serviceQueue.peek();
        System.out.println("Next customer to serve: " + nextCustomer.name + " (ID: " + nextCustomer.id + ")");
        System.out.println("Customers still waiting: " + serviceQueue.size());
        
        // Step 3: Service customers one by one
        System.out.println("\n=== SERVING CUSTOMERS ===");
        while (!serviceQueue.isEmpty()) {
            Customer customer = serviceQueue.poll();  // Remove and serve
            System.out.println("Serving customer: " + customer.name + " (ID: " + customer.id + ")");
            System.out.println("  Remaining in queue: " + serviceQueue.size());
        }
        
        System.out.println("\nAll customers have been served!");
        System.out.println("Queue is empty: " + serviceQueue.isEmpty() + "\n");
    }
}

// ============================================================================
// PROGRAM 3: Task Processing Queue
// ============================================================================
class Program3_TaskProcessingQueue {
    public static void main(String[] args) {
        System.out.println("========== PROGRAM 3: Task Processing Queue ==========\n");
        
        // Create a queue for tasks to be processed
        Queue<Task> taskQueue = new LinkedList<>();
        
        // Step 1: Add tasks
        System.out.println("=== ADDING TASKS ===");
        taskQueue.add(new Task("Download file", "5 minutes"));
        taskQueue.add(new Task("Send email", "2 minutes"));
        taskQueue.add(new Task("Update database", "10 minutes"));
        taskQueue.add(new Task("Generate report", "7 minutes"));
        
        System.out.println("Total tasks queued: " + taskQueue.size() + "\n");
        
        // Step 2: Process tasks FIFO style
        System.out.println("=== PROCESSING TASKS (FIFO) ===");
        int taskNumber = 1;
        while (!taskQueue.isEmpty()) {
            // Check if task exists (using peek)
            Task currentTask = taskQueue.peek();
            if (currentTask != null) {
                System.out.println("Task " + taskNumber + ": " + currentTask.description + 
                                 " (Est. Time: " + currentTask.estimatedTime + ")");
                
                // Remove the task after displaying
                taskQueue.poll();
                System.out.println("  ✓ Task completed!");
                taskNumber++;
            }
        }
        
        System.out.println("\nAll tasks completed successfully!");
        System.out.println("Remaining tasks: " + taskQueue.size() + "\n");
    }
}

// ============================================================================
// PROGRAM 4: Message Queue System
// ============================================================================
class Program4_MessageQueueSystem {
    public static void main(String[] args) {
        System.out.println("========== PROGRAM 4: Message Queue System ==========\n");
        
        // Create a message queue
        Queue<String> messageQueue = new ArrayDeque<>();
        
        // Step 1: Send messages
        System.out.println("=== SENDING MESSAGES ===");
        String[] messages = {
            "User logged in",
            "File uploaded successfully",
            "Payment processed",
            "Email sent to admin",
            "Database backup completed"
        };
        
        for (String msg : messages) {
            messageQueue.offer(msg);
            System.out.println("Message queued: " + msg);
        }
        
        System.out.println("\nTotal messages in queue: " + messageQueue.size() + "\n");
        
        // Step 2: Peek at next message (read without removing)
        System.out.println("=== PEEKING AT NEXT MESSAGE ===");
        String nextMsg = messageQueue.peek();
        System.out.println("Next message to process: " + nextMsg);
        System.out.println("Messages still in queue: " + messageQueue.size() + "\n");
        
        // Step 3: Process all messages
        System.out.println("=== PROCESSING ALL MESSAGES ===");
        int messageCount = 1;
        while (!messageQueue.isEmpty()) {
            String msg = messageQueue.poll();
            System.out.println("[" + messageCount + "] Processing: " + msg);
            messageCount++;
        }
        
        System.out.println("\nQueue is now empty: " + messageQueue.isEmpty() + "\n");
    }
}

// ============================================================================
// PROGRAM 5: Safe vs Unsafe Queue Operations
// ============================================================================
class Program5_SafeVsUnsafeOperations {
    public static void main(String[] args) {
        System.out.println("========== PROGRAM 5: Safe vs Unsafe Operations ==========\n");
        
        // Create a queue
        Queue<Integer> queue = new LinkedList<>();
        
        // Step 1: Add some elements
        queue.offer(100);
        queue.offer(200);
        queue.offer(300);
        
        System.out.println("Initial queue: " + queue + "\n");
        
        // Step 2: UNSAFE methods (throw exceptions)
        System.out.println("=== UNSAFE METHODS (throw exceptions) ===\n");
        
        try {
            System.out.println("Using remove() on queue with elements:");
            int value = queue.remove();  // Safe in this case
            System.out.println("Removed: " + value);
            System.out.println("Queue: " + queue + "\n");
        } catch (Exception e) {
            System.out.println("Exception: " + e.getMessage() + "\n");
        }
        
        // Try with empty queue
        queue.clear();
        System.out.println("Queue is now empty: " + queue);
        
        try {
            System.out.println("Trying remove() on empty queue...");
            queue.remove();  // This will throw exception
        } catch (Exception e) {
            System.out.println("❌ Exception caught: " + e.getClass().getSimpleName() + "\n");
        }
        
        // Step 3: SAFE methods (return null)
        System.out.println("=== SAFE METHODS (return null instead of throwing) ===\n");
        
        System.out.println("Trying poll() on empty queue...");
        Integer result = queue.poll();  // Returns null, no exception
        System.out.println("Result: " + result);
        System.out.println("✓ No exception thrown!\n");
        
        // Add elements back
        queue.offer(400);
        queue.offer(500);
        
        System.out.println("Queue: " + queue);
        System.out.println("Using poll(): " + queue.poll());
        System.out.println("Using peek(): " + queue.peek());
        System.out.println("\n✓ Safe methods recommended for production code!\n");
    }
}

// ============================================================================
// PROGRAM 6: Different Queue Implementations Comparison
// ============================================================================
class Program6_QueueImplementationsComparison {
    public static void main(String[] args) {
        System.out.println("========== PROGRAM 6: Queue Implementations Comparison ==========\n");
        
        // 1. ArrayDeque - Recommended for general use
        System.out.println("1. ArrayDeque Implementation:");
        Queue<String> arrayDeque = new ArrayDeque<>();
        arrayDeque.offer("First");
        arrayDeque.offer("Second");
        arrayDeque.offer("Third");
        System.out.println("   Elements: " + arrayDeque);
        System.out.println("   Peek: " + arrayDeque.peek());
        System.out.println("   Poll: " + arrayDeque.poll());
        System.out.println("   Remaining: " + arrayDeque + "\n");
        
        // 2. LinkedList - When you need List features
        System.out.println("2. LinkedList Implementation:");
        Queue<String> linkedList = new LinkedList<>();
        linkedList.offer("Alpha");
        linkedList.offer("Beta");
        linkedList.offer("Gamma");
        System.out.println("   Elements: " + linkedList);
        System.out.println("   Peek: " + linkedList.peek());
        System.out.println("   Poll: " + linkedList.poll());
        System.out.println("   Remaining: " + linkedList + "\n");
        
        // 3. PriorityQueue - When priority matters
        System.out.println("3. PriorityQueue Implementation:");
        Queue<Integer> priorityQueue = new PriorityQueue<>();
        priorityQueue.offer(50);
        priorityQueue.offer(10);
        priorityQueue.offer(30);
        priorityQueue.offer(20);
        System.out.println("   Elements (not in insertion order): " + priorityQueue);
        System.out.println("   Elements in priority order:");
        while (!priorityQueue.isEmpty()) {
            System.out.println("     Poll: " + priorityQueue.poll());
        }
        System.out.println("\n   Note: PriorityQueue processes smallest first!\n");
    }
}

// ============================================================================
// Helper Classes
// ============================================================================

/**
 * Customer class to represent a customer in the service queue
 */
class Customer {
    String name;
    int id;
    
    Customer(String name, int id) {
        this.name = name;
        this.id = id;
    }
}

/**
 * Task class to represent a task in the task queue
 */
class Task {
    String description;
    String estimatedTime;
    
    Task(String description, String estimatedTime) {
        this.description = description;
        this.estimatedTime = estimatedTime;
    }
}

// ============================================================================
// Main Class - Run All Programs
// ============================================================================

/**
 * Main class to execute all Queue demonstration programs
 * Uncomment the program you want to run
 */
public class QueuePracticalPrograms {
    public static void main(String[] args) {
        // Uncomment the program you want to run:
        
        Program1_BasicQueueOperations.main(null);
        System.out.println("\n" + "=".repeat(80) + "\n");
        
        Program2_CustomerServiceQueue.main(null);
        System.out.println("\n" + "=".repeat(80) + "\n");
        
        Program3_TaskProcessingQueue.main(null);
        System.out.println("\n" + "=".repeat(80) + "\n");
        
        Program4_MessageQueueSystem.main(null);
        System.out.println("\n" + "=".repeat(80) + "\n");
        
        Program5_SafeVsUnsafeOperations.main(null);
        System.out.println("\n" + "=".repeat(80) + "\n");
        
        Program6_QueueImplementationsComparison.main(null);
    }
}

/*
 * QUICK NOTES FOR BEGINNERS:
 * 
 * 1. FIFO Principle:
 *    - First element in = First element out
 *    - Like a real-world queue at a shop
 * 
 * 2. Key Methods:
 *    - add() / offer()  : Insert at rear
 *    - remove() / poll() : Remove from front
 *    - element() / peek() : View front without removing
 * 
 * 3. Safe vs Unsafe:
 *    - Unsafe (Exception): add(), remove(), element()
 *    - Safe (Returns null): offer(), poll(), peek()
 * 
 * 4. When to use which:
 *    - ArrayDeque: General purpose, best performance
 *    - LinkedList: When you need List features too
 *    - PriorityQueue: When priority matters
 * 
 * 5. Real-world uses:
 *    - Print queue management
 *    - Customer service lines
 *    - Task scheduling
 *    - Message processing systems
 *    - Breadth-First Search (BFS) algorithms
 */
