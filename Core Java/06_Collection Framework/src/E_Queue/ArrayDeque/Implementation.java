
package E_Queue.ArrayDeque;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Spliterator;

/**
 * =============================================================================
 *                          ArrayDeque Implementation
 * =============================================================================
 *
 * Description:
 * -----------------------------------------------------------------------------
 * This class demonstrates the implementation of the most commonly used methods
 * available in Java's ArrayDeque class.
 *
 * ArrayDeque is one of the most efficient implementations of the Deque
 * (Double Ended Queue) interface. It can be used as:
 *
 * ✔ Queue (FIFO)
 * ✔ Deque (Double Ended Queue)
 * ✔ Stack (LIFO)
 *
 * This implementation is specially designed for:
 *
 * • Beginners learning Java Collections Framework
 * • College Practical Revision
 * • DSA Practice
 * • Interview Preparation
 * • GitHub Revision Notes
 *
 * Every method demonstrated in this file contains:
 *
 * ✔ Purpose
 * ✔ Syntax
 * ✔ Return Type
 * ✔ Time Complexity
 * ✔ Important Notes
 * ✔ Working Example
 *
 * =============================================================================
 *
 * Package:
 * E_Queue.ArrayDeque
 *
 * =============================================================================
 */

public class Implementation {

    public static void main(String[] args) {

        /*
         * =====================================================================
         *                 ArrayDeque Object Creation
         * =====================================================================
         */

        /*
         * Constructor 1
         * ------------------------------------------------------------
         * Creates an empty ArrayDeque.
         */

        ArrayDeque<String> deque1 = new ArrayDeque<>();

        System.out.println("Empty Deque : " + deque1);

        /*
         * Constructor 2
         * ------------------------------------------------------------
         * Creates an empty ArrayDeque with the specified
         * initial capacity.
         *
         * Note:
         * Capacity grows automatically whenever required.
         */

        ArrayDeque<Integer> deque2 = new ArrayDeque<>(10);

        System.out.println("Deque with Initial Capacity : " + deque2);

        /*
         * Constructor 3
         * ------------------------------------------------------------
         * Creates a new ArrayDeque containing all elements
         * from another Collection.
         */

        List<String> programmingLanguages =
                List.of("Java", "Python", "C++", "JavaScript");

        ArrayDeque<String> deque3 =
                new ArrayDeque<>(programmingLanguages);

        System.out.println("Deque from Collection : " + deque3);

        /*
         * =====================================================================
         *                    Initial State Demonstration
         * =====================================================================
         */

        ArrayDeque<String> deque = new ArrayDeque<>();

        System.out.println("\n==================================================");
        System.out.println("Initial Deque");
        System.out.println("==================================================");

        System.out.println("Deque : " + deque);
        System.out.println("Size  : " + deque.size());
        System.out.println("Empty : " + deque.isEmpty());

        /*
         * =====================================================================
         *                     Implementation Starts Here
         * =====================================================================
         *
         * The following sections demonstrate every important
         * method available in ArrayDeque.
         *
         * Order of Implementation
         *
         * 1. Queue Methods
         * 2. Front Operations
         * 3. Rear Operations
         * 4. Stack Methods
         * 5. Utility Methods
         * 6. Bulk Operations
         * 7. Traversal Methods
         * 8. Conversion Methods
         * 9. Object Methods
         *
         * =====================================================================
         */



        /*
         * =====================================================================
         *                         Queue Methods
         * =====================================================================
         *
         * Queue follows the FIFO (First In First Out) principle.
         *
         * Insertion  -> Rear (Tail)
         * Removal    -> Front (Head)
         *
         * Queue Flow:
         *
         * Front                                   Rear
         *   │                                      │
         *   ▼                                      ▼
         * +-----+-----+-----+-----+-----+
         * |  A  |  B  |  C  |  D  |  E  |
         * +-----+-----+-----+-----+-----+
         *
         * =====================================================================
         */

        ArrayDeque<String> queue = new ArrayDeque<>();

        /*
         * =====================================================================
         * Method : add(E element)
         * =====================================================================
         *
         * Purpose
         * ---------------------------------------------------------------------
         * Inserts the specified element at the rear (tail) of the queue.
         *
         * Syntax
         * ---------------------------------------------------------------------
         * queue.add(element);
         *
         * Return Type
         * ---------------------------------------------------------------------
         * boolean
         *
         * Time Complexity
         * ---------------------------------------------------------------------
         * Best Case    : O(1)
         * Average Case : O(1)
         * Worst Case   : O(n) (During Internal Resizing)
         *
         * Note
         * ---------------------------------------------------------------------
         * ArrayDeque automatically increases its capacity whenever required.
         */

        System.out.println("\n================ add() ================\n");

        queue.add("Java");
        System.out.println("After add(Java)       : " + queue);

        queue.add("Python");
        System.out.println("After add(Python)     : " + queue);

        queue.add("C++");
        System.out.println("After add(C++)        : " + queue);

        /*
         * Expected Output
         *
         * [Java]
         * [Java, Python]
         * [Java, Python, C++]
         */

        /*
         * =====================================================================
         * Method : offer(E element)
         * =====================================================================
         *
         * Purpose
         * ---------------------------------------------------------------------
         * Inserts the specified element at the rear of the queue.
         *
         * Difference from add()
         * ---------------------------------------------------------------------
         * add()   -> throws exception if insertion fails.
         * offer() -> returns false if insertion fails.
         *
         * Return Type
         * ---------------------------------------------------------------------
         * boolean
         *
         * Time Complexity
         * ---------------------------------------------------------------------
         * Best Case    : O(1)
         * Average Case : O(1)
         * Worst Case   : O(n)
         */

        System.out.println("\n=============== offer() ===============\n");

        queue.offer("JavaScript");

        System.out.println("After offer(JavaScript) : " + queue);

        queue.offer("Go");

        System.out.println("After offer(Go)         : " + queue);

        /*
         * Expected Output
         *
         * [Java, Python, C++, JavaScript]
         * [Java, Python, C++, JavaScript, Go]
         */

        /*
         * =====================================================================
         * Method : element()
         * =====================================================================
         *
         * Purpose
         * ---------------------------------------------------------------------
         * Retrieves the front element of the queue.
         *
         * Important
         * ---------------------------------------------------------------------
         * Does NOT remove the element.
         *
         * Throws
         * ---------------------------------------------------------------------
         * NoSuchElementException
         * if the queue is empty.
         *
         * Time Complexity
         * ---------------------------------------------------------------------
         * O(1)
         */

        System.out.println("\n============== element() ==============\n");

        System.out.println("Front Element : " + queue.element());

        System.out.println("Queue After element() : " + queue);

        /*
         * Expected Output
         *
         * Front Element : Java
         *
         * Queue remains unchanged.
         */

        /*
         * =====================================================================
         * Method : peek()
         * =====================================================================
         *
         * Purpose
         * ---------------------------------------------------------------------
         * Retrieves the front element without removing it.
         *
         * Difference from element()
         * ---------------------------------------------------------------------
         * element() -> throws exception if empty.
         *
         * peek() -> returns null if empty.
         *
         * Time Complexity
         * ---------------------------------------------------------------------
         * O(1)
         */

        System.out.println("\n================ peek() ===============\n");

        System.out.println("Peek Element : " + queue.peek());

        System.out.println("Queue After peek() : " + queue);

        /*
         * Expected Output
         *
         * Peek Element : Java
         *
         * Queue remains unchanged.
         */

        /*
         * =====================================================================
         * Method : remove()
         * =====================================================================
         *
         * Purpose
         * ---------------------------------------------------------------------
         * Removes and returns the front element.
         *
         * Throws
         * ---------------------------------------------------------------------
         * NoSuchElementException
         * if queue is empty.
         *
         * Time Complexity
         * ---------------------------------------------------------------------
         * O(1)
         */

        System.out.println("\n============== remove() ===============\n");

        String removedElement = queue.remove();

        System.out.println("Removed Element : " + removedElement);

        System.out.println("Queue After remove() : " + queue);

        /*
         * Expected Output
         *
         * Removed Element : Java
         *
         * [Python, C++, JavaScript, Go]
         */

        /*
         * =====================================================================
         * Method : poll()
         * =====================================================================
         *
         * Purpose
         * ---------------------------------------------------------------------
         * Removes and returns the front element.
         *
         * Difference from remove()
         * ---------------------------------------------------------------------
         * remove() -> throws exception if queue is empty.
         *
         * poll() -> returns null if queue is empty.
         *
         * Time Complexity
         * ---------------------------------------------------------------------
         * O(1)
         */

        System.out.println("\n=============== poll() ================\n");

        String polledElement = queue.poll();

        System.out.println("Polled Element : " + polledElement);

        System.out.println("Queue After poll() : " + queue);

        /*
         * Expected Output
         *
         * Polled Element : Python
         *
         * [C++, JavaScript, Go]
         */

        /*
         * =====================================================================
         * Queue Method Demonstration Completed
         * =====================================================================
         */

        System.out.println("\n=======================================");
        System.out.println("Final Queue : " + queue);
        System.out.println("Queue Size  : " + queue.size());
        System.out.println("=======================================\n");




        /*
         * =====================================================================
         *                     Front Operations (Deque)
         * =====================================================================
         *
         * These methods perform operations at the FRONT (Head)
         * of the ArrayDeque.
         *
         * Front                               Rear
         *   │                                   │
         *   ▼                                   ▼
         * +-----+-----+-----+-----+-----+
         * |  A  |  B  |  C  |  D  |  E  |
         * +-----+-----+-----+-----+-----+
         *
         * Front Methods
         * --------------------------------------------------------------
         * addFirst()
         * offerFirst()
         * getFirst()
         * peekFirst()
         * removeFirst()
         * pollFirst()
         *
         * =====================================================================
         */

        ArrayDeque<String> frontDeque = new ArrayDeque<>();

        /*
         * =====================================================================
         * Method : addFirst(E element)
         * =====================================================================
         *
         * Purpose
         * --------------------------------------------------------------
         * Inserts the specified element at the FRONT of the deque.
         *
         * Syntax
         * --------------------------------------------------------------
         * frontDeque.addFirst(element);
         *
         * Time Complexity
         * --------------------------------------------------------------
         * Best Case    : O(1)
         * Average Case : O(1)
         * Worst Case   : O(n) (During Internal Resizing)
         */

        System.out.println("\n============ addFirst() ============\n");

        frontDeque.addFirst("Java");
        System.out.println("After addFirst(Java)      : " + frontDeque);

        frontDeque.addFirst("Python");
        System.out.println("After addFirst(Python)    : " + frontDeque);

        frontDeque.addFirst("C++");
        System.out.println("After addFirst(C++)       : " + frontDeque);

        /*
         * Expected Output
         *
         * [Java]
         * [Python, Java]
         * [C++, Python, Java]
         */

        /*
         * =====================================================================
         * Method : offerFirst(E element)
         * =====================================================================
         *
         * Purpose
         * --------------------------------------------------------------
         * Inserts an element at the FRONT of the deque.
         *
         * Difference from addFirst()
         * --------------------------------------------------------------
         * addFirst()   -> throws exception if insertion fails.
         * offerFirst() -> returns false if insertion fails.
         */

        System.out.println("\n=========== offerFirst() ===========\n");

        frontDeque.offerFirst("JavaScript");

        System.out.println("After offerFirst(JavaScript) : " + frontDeque);

        frontDeque.offerFirst("Go");

        System.out.println("After offerFirst(Go)         : " + frontDeque);

        /*
         * Expected Output
         *
         * [Go, JavaScript, C++, Python, Java]
         */

        /*
         * =====================================================================
         * Method : getFirst()
         * =====================================================================
         *
         * Purpose
         * --------------------------------------------------------------
         * Retrieves the first element without removing it.
         *
         * Throws
         * --------------------------------------------------------------
         * NoSuchElementException if deque is empty.
         */

        System.out.println("\n============ getFirst() ============\n");

        System.out.println("First Element : " + frontDeque.getFirst());

        System.out.println("Deque After getFirst() : " + frontDeque);

        /*
         * =====================================================================
         * Method : peekFirst()
         * =====================================================================
         *
         * Purpose
         * --------------------------------------------------------------
         * Retrieves the first element without removing it.
         *
         * Difference from getFirst()
         * --------------------------------------------------------------
         * getFirst()  -> throws exception if deque is empty.
         * peekFirst() -> returns null if deque is empty.
         */

        System.out.println("\n=========== peekFirst() ============\n");

        System.out.println("Peek First : " + frontDeque.peekFirst());

        System.out.println("Deque After peekFirst() : " + frontDeque);

        /*
         * =====================================================================
         * Method : removeFirst()
         * =====================================================================
         *
         * Purpose
         * --------------------------------------------------------------
         * Removes and returns the first element.
         *
         * Throws
         * --------------------------------------------------------------
         * NoSuchElementException if deque is empty.
         */

        System.out.println("\n========== removeFirst() ===========\n");

        String removedFirst = frontDeque.removeFirst();

        System.out.println("Removed Element : " + removedFirst);

        System.out.println("Deque After removeFirst() : " + frontDeque);

        /*
         * Expected Output
         *
         * Removed Element : Go
         *
         * [JavaScript, C++, Python, Java]
         */

        /*
         * =====================================================================
         * Method : pollFirst()
         * =====================================================================
         *
         * Purpose
         * --------------------------------------------------------------
         * Removes and returns the first element.
         *
         * Difference from removeFirst()
         * --------------------------------------------------------------
         * removeFirst() -> throws exception if deque is empty.
         * pollFirst()   -> returns null if deque is empty.
         */

        System.out.println("\n=========== pollFirst() ============\n");

        String polledFirst = frontDeque.pollFirst();

        System.out.println("Polled Element : " + polledFirst);

        System.out.println("Deque After pollFirst() : " + frontDeque);

        /*
         * Expected Output
         *
         * Polled Element : JavaScript
         *
         * [C++, Python, Java]
         */

        /*
         * =====================================================================
         * Front Operation Demonstration Completed
         * =====================================================================
         */

        System.out.println("\n=======================================");
        System.out.println("Final Front Deque : " + frontDeque);
        System.out.println("Deque Size        : " + frontDeque.size());
        System.out.println("=======================================\n");



        /*
         * =====================================================================
         *                     Rear Operations (Deque)
         * =====================================================================
         *
         * These methods perform operations at the REAR (Tail)
         * of the ArrayDeque.
         *
         * Front                               Rear
         *   │                                   │
         *   ▼                                   ▼
         * +-----+-----+-----+-----+-----+
         * |  A  |  B  |  C  |  D  |  E  |
         * +-----+-----+-----+-----+-----+
         *
         * Rear Methods
         * --------------------------------------------------------------
         * addLast()
         * offerLast()
         * getLast()
         * peekLast()
         * removeLast()
         * pollLast()
         *
         * =====================================================================
         */

        ArrayDeque<String> rearDeque = new ArrayDeque<>();

        /*
         * =====================================================================
         * Method : addLast(E element)
         * =====================================================================
         *
         * Purpose
         * --------------------------------------------------------------
         * Inserts the specified element at the REAR (Tail)
         * of the deque.
         *
         * Syntax
         * --------------------------------------------------------------
         * rearDeque.addLast(element);
         *
         * Time Complexity
         * --------------------------------------------------------------
         * Best Case    : O(1)
         * Average Case : O(1)
         * Worst Case   : O(n) (During Internal Resizing)
         */

        System.out.println("\n============ addLast() ============\n");

        rearDeque.addLast("Java");
        System.out.println("After addLast(Java)      : " + rearDeque);

        rearDeque.addLast("Python");
        System.out.println("After addLast(Python)    : " + rearDeque);

        rearDeque.addLast("C++");
        System.out.println("After addLast(C++)       : " + rearDeque);

        /*
         * Expected Output
         *
         * [Java]
         * [Java, Python]
         * [Java, Python, C++]
         */

        /*
         * =====================================================================
         * Method : offerLast(E element)
         * =====================================================================
         *
         * Purpose
         * --------------------------------------------------------------
         * Inserts the specified element at the REAR of the deque.
         *
         * Difference from addLast()
         * --------------------------------------------------------------
         * addLast()   -> throws exception if insertion fails.
         * offerLast() -> returns false if insertion fails.
         */

        System.out.println("\n=========== offerLast() ===========\n");

        rearDeque.offerLast("JavaScript");
        System.out.println("After offerLast(JavaScript) : " + rearDeque);

        rearDeque.offerLast("Go");
        System.out.println("After offerLast(Go)         : " + rearDeque);

        /*
         * Expected Output
         *
         * [Java, Python, C++, JavaScript, Go]
         */

        /*
         * =====================================================================
         * Method : getLast()
         * =====================================================================
         *
         * Purpose
         * --------------------------------------------------------------
         * Retrieves the last element without removing it.
         *
         * Throws
         * --------------------------------------------------------------
         * NoSuchElementException if deque is empty.
         */

        System.out.println("\n============ getLast() ============\n");

        System.out.println("Last Element : " + rearDeque.getLast());

        System.out.println("Deque After getLast() : " + rearDeque);

        /*
         * Expected Output
         *
         * Last Element : Go
         */

        /*
         * =====================================================================
         * Method : peekLast()
         * =====================================================================
         *
         * Purpose
         * --------------------------------------------------------------
         * Retrieves the last element without removing it.
         *
         * Difference from getLast()
         * --------------------------------------------------------------
         * getLast()  -> throws exception if deque is empty.
         * peekLast() -> returns null if deque is empty.
         */

        System.out.println("\n=========== peekLast() ===========\n");

        System.out.println("Peek Last : " + rearDeque.peekLast());

        System.out.println("Deque After peekLast() : " + rearDeque);

        /*
         * Expected Output
         *
         * Peek Last : Go
         */

        /*
         * =====================================================================
         * Method : removeLast()
         * =====================================================================
         *
         * Purpose
         * --------------------------------------------------------------
         * Removes and returns the last element.
         *
         * Throws
         * --------------------------------------------------------------
         * NoSuchElementException if deque is empty.
         */

        System.out.println("\n========== removeLast() ===========\n");

        String removedLast = rearDeque.removeLast();

        System.out.println("Removed Element : " + removedLast);

        System.out.println("Deque After removeLast() : " + rearDeque);

        /*
         * Expected Output
         *
         * Removed Element : Go
         *
         * [Java, Python, C++, JavaScript]
         */

        /*
         * =====================================================================
         * Method : pollLast()
         * =====================================================================
         *
         * Purpose
         * --------------------------------------------------------------
         * Removes and returns the last element.
         *
         * Difference from removeLast()
         * --------------------------------------------------------------
         * removeLast() -> throws exception if deque is empty.
         * pollLast()   -> returns null if deque is empty.
         */

        System.out.println("\n=========== pollLast() ===========\n");

        String polledLast = rearDeque.pollLast();

        System.out.println("Polled Element : " + polledLast);

        System.out.println("Deque After pollLast() : " + rearDeque);

        /*
         * Expected Output
         *
         * Polled Element : JavaScript
         *
         * [Java, Python, C++]
         */

        /*
         * =====================================================================
         * Rear Operation Demonstration Completed
         * =====================================================================
         */

        System.out.println("\n=======================================");
        System.out.println("Final Rear Deque : " + rearDeque);
        System.out.println("Deque Size       : " + rearDeque.size());
        System.out.println("=======================================\n");




        /*
         * =====================================================================
         *                        Stack Methods (LIFO)
         * =====================================================================
         *
         * ArrayDeque can also be used as a Stack.
         *
         * Stack follows the LIFO (Last In First Out) principle.
         *
         * Last Inserted Element
         *          │
         *          ▼
         *      +---------+
         * Top  |    C    |
         *      +---------+
         *      |    B    |
         *      +---------+
         *      |    A    |
         *      +---------+
         *
         * Internally:
         *
         * push()  → addFirst()
         * pop()   → removeFirst()
         * peek()  → peekFirst()
         *
         * Oracle recommends using ArrayDeque instead of
         * the legacy Stack class because it offers better
         * performance and lower synchronization overhead.
         *
         * =====================================================================
         */

        ArrayDeque<String> stackDeque = new ArrayDeque<>();

        /*
         * =====================================================================
         * Method : push(E element)
         * =====================================================================
         *
         * Purpose
         * --------------------------------------------------------------
         * Pushes an element onto the TOP of the stack.
         *
         * Internally Equivalent To
         * --------------------------------------------------------------
         * addFirst(element)
         *
         * Syntax
         * --------------------------------------------------------------
         * stack.push(element);
         *
         * Time Complexity
         * --------------------------------------------------------------
         * Best Case    : O(1)
         * Average Case : O(1)
         * Worst Case   : O(n) (During Internal Resizing)
         */

        System.out.println("\n=============== push() ===============\n");

        stackDeque.push("Java");
        System.out.println("After push(Java)      : " + stackDeque);

        stackDeque.push("Python");
        System.out.println("After push(Python)    : " + stackDeque);

        stackDeque.push("C++");
        System.out.println("After push(C++)       : " + stackDeque);

        stackDeque.push("JavaScript");
        System.out.println("After push(JavaScript): " + stackDeque);

        /*
         * Expected Output
         *
         * [Java]
         * [Python, Java]
         * [C++, Python, Java]
         * [JavaScript, C++, Python, Java]
         */

        /*
         * =====================================================================
         * Method : peek()
         * =====================================================================
         *
         * Purpose
         * --------------------------------------------------------------
         * Retrieves the TOP element without removing it.
         *
         * Internally Equivalent To
         * --------------------------------------------------------------
         * peekFirst()
         *
         * Return Type
         * --------------------------------------------------------------
         * E (Top Element)
         *
         * Returns null if stack is empty.
         *
         * Time Complexity
         * --------------------------------------------------------------
         * O(1)
         */

        System.out.println("\n=============== peek() ===============\n");

        System.out.println("Top Element : " + stackDeque.peek());

        System.out.println("Stack After peek() : " + stackDeque);

        /*
         * Expected Output
         *
         * Top Element : JavaScript
         *
         * Stack remains unchanged.
         */

        /*
         * =====================================================================
         * Method : pop()
         * =====================================================================
         *
         * Purpose
         * --------------------------------------------------------------
         * Removes and returns the TOP element.
         *
         * Internally Equivalent To
         * --------------------------------------------------------------
         * removeFirst()
         *
         * Throws
         * --------------------------------------------------------------
         * NoSuchElementException
         * if the stack is empty.
         *
         * Time Complexity
         * --------------------------------------------------------------
         * O(1)
         */

        System.out.println("\n================ pop() ===============\n");

        String poppedElement = stackDeque.pop();

        System.out.println("Popped Element : " + poppedElement);

        System.out.println("Stack After pop() : " + stackDeque);

        /*
         * Expected Output
         *
         * Popped Element : JavaScript
         *
         * [C++, Python, Java]
         */

        /*
         * =====================================================================
         * Stack Demonstration
         * =====================================================================
         */

        System.out.println("\n========== Stack Demonstration ==========\n");

        ArrayDeque<Integer> demoStack = new ArrayDeque<>();

        demoStack.push(10);
        demoStack.push(20);
        demoStack.push(30);

        System.out.println("Current Stack : " + demoStack);

        System.out.println("Top Element   : " + demoStack.peek());

        System.out.println("Pop           : " + demoStack.pop());

        System.out.println("Stack After Pop : " + demoStack);

        /*
         * Expected Output
         *
         * Current Stack : [30, 20, 10]
         *
         * Top Element   : 30
         *
         * Pop           : 30
         *
         * Stack After Pop : [20, 10]
         */

        /*
         * =====================================================================
         * Internal Mapping Demonstration
         * =====================================================================
         */

        System.out.println("\n======= Stack vs Deque Mapping =======\n");

        ArrayDeque<String> mappingDeque = new ArrayDeque<>();

        /*
         * push() is internally equivalent to addFirst()
         */

        mappingDeque.push("Java");

        System.out.println("After push(Java) : " + mappingDeque);

        mappingDeque.addFirst("Python");

        System.out.println("After addFirst(Python) : " + mappingDeque);

        /*
         * Both methods insert at the FRONT.
         */

        System.out.println("\npeek() : " + mappingDeque.peek());

        System.out.println("peekFirst() : " + mappingDeque.peekFirst());

        /*
         * Both return the same element.
         */

        System.out.println("\npop() : " + mappingDeque.pop());

        System.out.println("removeFirst() : " + mappingDeque.removeFirst());

        /*
         * Both remove from the FRONT.
         */

        /*
         * =====================================================================
         * Stack Method Demonstration Completed
         * =====================================================================
         */

        System.out.println("\n=========================================");
        System.out.println("Final Stack : " + stackDeque);
        System.out.println("Stack Size  : " + stackDeque.size());
        System.out.println("=========================================\n");





        /*
         * =====================================================================
         *                    Utility & Search Methods
         * =====================================================================
         *
         * These methods help perform common operations such as:
         *
         * ✔ Checking size
         * ✔ Checking if deque is empty
         * ✔ Searching elements
         * ✔ Removing specific elements
         * ✔ Clearing the deque
         *
         * =====================================================================
         */

        ArrayDeque<String> utilityDeque = new ArrayDeque<>();

        utilityDeque.add("Java");
        utilityDeque.add("Python");
        utilityDeque.add("C++");
        utilityDeque.add("Java");
        utilityDeque.add("JavaScript");

        System.out.println("\n========== Initial Utility Deque ==========\n");
        System.out.println("Deque : " + utilityDeque);

        /*
         * =====================================================================
         * Method : size()
         * =====================================================================
         *
         * Purpose:
         * Returns the total number of elements present in the deque.
         *
         * Time Complexity:
         * O(1)
         */

        System.out.println("\n=============== size() ===============\n");

        System.out.println("Deque Size : " + utilityDeque.size());

        /*
         * Expected Output
         *
         * Deque Size : 5
         */

        /*
         * =====================================================================
         * Method : isEmpty()
         * =====================================================================
         *
         * Purpose:
         * Checks whether the deque is empty.
         *
         * Time Complexity:
         * O(1)
         */

        System.out.println("\n============= isEmpty() ==============\n");

        System.out.println("Is Empty : " + utilityDeque.isEmpty());

        /*
         * Expected Output
         *
         * false
         */

        /*
         * =====================================================================
         * Method : contains(Object element)
         * =====================================================================
         *
         * Purpose:
         * Checks whether the specified element exists in the deque.
         *
         * Time Complexity:
         * O(n)
         */

        System.out.println("\n============= contains() =============\n");

        System.out.println("Contains Java       : " + utilityDeque.contains("Java"));

        System.out.println("Contains Python     : " + utilityDeque.contains("Python"));

        System.out.println("Contains Kotlin     : " + utilityDeque.contains("Kotlin"));

        /*
         * Expected Output
         *
         * true
         * true
         * false
         */

        /*
         * =====================================================================
         * Method : remove(Object element)
         * =====================================================================
         *
         * Purpose:
         * Removes the FIRST matching element from the deque.
         *
         * Time Complexity:
         * O(n)
         */

        System.out.println("\n========== remove(Object) ============\n");

        System.out.println("Before remove(Object) : " + utilityDeque);

        utilityDeque.remove("Java");

        System.out.println("After remove(Java)    : " + utilityDeque);

        /*
         * Expected Output
         *
         * Before
         * [Java, Python, C++, Java, JavaScript]
         *
         * After
         * [Python, C++, Java, JavaScript]
         */

        /*
         * =====================================================================
         * Difference
         * remove() vs remove(Object)
         * =====================================================================
         *
         * remove()
         * ----------------
         * Removes the FRONT element.
         *
         * remove(Object)
         * ----------------
         * Removes the FIRST matching object.
         */

        /*
         * =====================================================================
         * Method : removeFirstOccurrence(Object)
         * =====================================================================
         */

        ArrayDeque<String> firstOccurrenceDeque = new ArrayDeque<>();

        firstOccurrenceDeque.add("A");
        firstOccurrenceDeque.add("B");
        firstOccurrenceDeque.add("A");
        firstOccurrenceDeque.add("C");

        System.out.println("\n===== removeFirstOccurrence() =====\n");

        System.out.println("Before : " + firstOccurrenceDeque);

        firstOccurrenceDeque.removeFirstOccurrence("A");

        System.out.println("After  : " + firstOccurrenceDeque);

        /*
         * Expected Output
         *
         * Before
         * [A, B, A, C]
         *
         * After
         * [B, A, C]
         */

        /*
         * =====================================================================
         * Method : removeLastOccurrence(Object)
         * =====================================================================
         */

        ArrayDeque<String> lastOccurrenceDeque = new ArrayDeque<>();

        lastOccurrenceDeque.add("A");
        lastOccurrenceDeque.add("B");
        lastOccurrenceDeque.add("A");
        lastOccurrenceDeque.add("C");

        System.out.println("\n====== removeLastOccurrence() ======\n");

        System.out.println("Before : " + lastOccurrenceDeque);

        lastOccurrenceDeque.removeLastOccurrence("A");

        System.out.println("After  : " + lastOccurrenceDeque);

        /*
         * Expected Output
         *
         * Before
         * [A, B, A, C]
         *
         * After
         * [A, B, C]
         */

        /*
         * =====================================================================
         * Method : clear()
         * =====================================================================
         *
         * Purpose:
         * Removes all elements from the deque.
         *
         * Time Complexity:
         * O(n)
         */

        ArrayDeque<String> clearDeque = new ArrayDeque<>();

        clearDeque.add("Java");
        clearDeque.add("Python");
        clearDeque.add("C++");

        System.out.println("\n=============== clear() ==============\n");

        System.out.println("Before Clear : " + clearDeque);

        clearDeque.clear();

        System.out.println("After Clear  : " + clearDeque);

        System.out.println("Size         : " + clearDeque.size());

        System.out.println("Is Empty     : " + clearDeque.isEmpty());

        /*
         * Expected Output
         *
         * []
         *
         * Size : 0
         *
         * true
         */

        /*
         * =====================================================================
         * Utility Method Demonstration Completed
         * =====================================================================
         */

        System.out.println("\n=========================================");
        System.out.println("Final Utility Deque : " + utilityDeque);
        System.out.println("=========================================\n");




        /*
         * =====================================================================
         *                         Bulk Operations
         * =====================================================================
         *
         * Bulk operations perform actions on multiple elements
         * at the same time.
         *
         * Methods Covered
         * --------------------------------------------------------------
         * addAll()
         * containsAll()
         * removeAll()
         * retainAll()
         *
         * =====================================================================
         */

        ArrayDeque<String> bulkDeque = new ArrayDeque<>();

        bulkDeque.add("Java");
        bulkDeque.add("Python");
        bulkDeque.add("C++");

        System.out.println("\n========== Initial Bulk Deque ==========\n");
        System.out.println("Deque : " + bulkDeque);

        /*
         * =====================================================================
         * Method : addAll(Collection)
         * =====================================================================
         *
         * Purpose:
         * Adds all elements from another collection into the deque.
         *
         * Time Complexity:
         * O(n)
         */

        List<String> languages =
                Arrays.asList("JavaScript", "Go", "Rust");

        System.out.println("\n============== addAll() ==============\n");

        System.out.println("Before addAll() : " + bulkDeque);

        bulkDeque.addAll(languages);

        System.out.println("After addAll()  : " + bulkDeque);

        /*
         * Expected Output
         *
         * [Java, Python, C++, JavaScript, Go, Rust]
         */

        /*
         * =====================================================================
         * Method : containsAll(Collection)
         * =====================================================================
         *
         * Purpose:
         * Checks whether all elements of the specified collection
         * are present in the deque.
         *
         * Time Complexity:
         * O(n × m)
         */

        List<String> collection1 =
                Arrays.asList("Java", "Python");

        List<String> collection2 =
                Arrays.asList("Java", "Kotlin");

        System.out.println("\n=========== containsAll() ============\n");

        System.out.println("Collection 1 : " + collection1);

        System.out.println("Exists ? : "
                + bulkDeque.containsAll(collection1));

        System.out.println();

        System.out.println("Collection 2 : " + collection2);

        System.out.println("Exists ? : "
                + bulkDeque.containsAll(collection2));

        /*
         * Expected Output
         *
         * true
         *
         * false
         */

        /*
         * =====================================================================
         * Method : removeAll(Collection)
         * =====================================================================
         *
         * Purpose:
         * Removes every element that is also present
         * in the specified collection.
         *
         * Time Complexity:
         * O(n × m)
         */

        ArrayDeque<String> removeAllDeque =
                new ArrayDeque<>();

        removeAllDeque.add("Java");
        removeAllDeque.add("Python");
        removeAllDeque.add("C++");
        removeAllDeque.add("JavaScript");
        removeAllDeque.add("Go");

        List<String> removeList =
                Arrays.asList("Python", "Go");

        System.out.println("\n============ removeAll() ============\n");

        System.out.println("Before : " + removeAllDeque);

        removeAllDeque.removeAll(removeList);

        System.out.println("After  : " + removeAllDeque);

        /*
         * Expected Output
         *
         * [Java, C++, JavaScript]
         */

        /*
         * =====================================================================
         * Method : retainAll(Collection)
         * =====================================================================
         *
         * Purpose:
         * Keeps only those elements that are present
         * in the specified collection.
         *
         * Time Complexity:
         * O(n × m)
         */

        ArrayDeque<String> retainDeque =
                new ArrayDeque<>();

        retainDeque.add("Java");
        retainDeque.add("Python");
        retainDeque.add("C++");
        retainDeque.add("JavaScript");
        retainDeque.add("Go");

        List<String> retainList =
                Arrays.asList("Java", "C++");

        System.out.println("\n============ retainAll() ============\n");

        System.out.println("Before : " + retainDeque);

        retainDeque.retainAll(retainList);

        System.out.println("After  : " + retainDeque);

        /*
         * Expected Output
         *
         * [Java, C++]
         */

        /*
         * =====================================================================
         * Bulk Operation Demonstration Completed
         * =====================================================================
         */

        System.out.println("\n=========================================");
        System.out.println("Final Bulk Deque : " + bulkDeque);
        System.out.println("=========================================\n");




        /*
         * =====================================================================
         *                  Traversal & Conversion Methods
         * =====================================================================
         *
         * Traversal Methods
         * --------------------------------------------------------------
         * iterator()
         * descendingIterator()
         * forEach()
         *
         * Conversion Methods
         * --------------------------------------------------------------
         * toArray()
         * toArray(T[])
         *
         * =====================================================================
         */

        ArrayDeque<String> traversalDeque = new ArrayDeque<>();

        traversalDeque.add("Java");
        traversalDeque.add("Python");
        traversalDeque.add("C++");
        traversalDeque.add("JavaScript");
        traversalDeque.add("Go");

        System.out.println("\n======= Initial Traversal Deque =======\n");
        System.out.println("Deque : " + traversalDeque);

        /*
         * =====================================================================
         * Method : iterator()
         * =====================================================================
         *
         * Purpose:
         * Traverses the deque from FRONT to REAR.
         *
         * Time Complexity:
         * O(n)
         */

        System.out.println("\n============= iterator() =============\n");

        Iterator<String> iterator = traversalDeque.iterator();

        while (iterator.hasNext()) {
            System.out.println(iterator.next());
        }

        /*
         * Expected Output
         *
         * Java
         * Python
         * C++
         * JavaScript
         * Go
         */

        /*
         * =====================================================================
         * Method : descendingIterator()
         * =====================================================================
         *
         * Purpose:
         * Traverses the deque from REAR to FRONT.
         *
         * Time Complexity:
         * O(n)
         */

        System.out.println("\n======== descendingIterator() ========\n");

        Iterator<String> reverseIterator =
                traversalDeque.descendingIterator();

        while (reverseIterator.hasNext()) {
            System.out.println(reverseIterator.next());
        }

        /*
         * Expected Output
         *
         * Go
         * JavaScript
         * C++
         * Python
         * Java
         */

        /*
         * =====================================================================
         * Method : forEach()
         * =====================================================================
         *
         * Purpose:
         * Executes the given action for every element.
         *
         * Time Complexity:
         * O(n)
         */

        System.out.println("\n============= forEach() ==============\n");

        traversalDeque.forEach(language ->
                System.out.println(language));

        /*
         * Alternative
         *
         * traversalDeque.forEach(System.out::println);
         */

        /*
         * Expected Output
         *
         * Java
         * Python
         * C++
         * JavaScript
         * Go
         */

        /*
         * =====================================================================
         * Method : toArray()
         * =====================================================================
         *
         * Purpose:
         * Converts the deque into an Object array.
         *
         * Return Type:
         * Object[]
         *
         * Time Complexity:
         * O(n)
         */

        System.out.println("\n============= toArray() ==============\n");

        Object[] objectArray = traversalDeque.toArray();

        System.out.println(Arrays.toString(objectArray));

        /*
         * Expected Output
         *
         * [Java, Python, C++, JavaScript, Go]
         */

        /*
         * =====================================================================
         * Method : toArray(T[] array)
         * =====================================================================
         *
         * Purpose:
         * Converts the deque into a typed array.
         *
         * Return Type:
         * T[]
         *
         * Time Complexity:
         * O(n)
         */

        System.out.println("\n=========== toArray(T[]) =============\n");

        String[] stringArray =
                traversalDeque.toArray(new String[0]);

        System.out.println(Arrays.toString(stringArray));

        /*
         * Expected Output
         *
         * [Java, Python, C++, JavaScript, Go]
         */

        /*
         * =====================================================================
         * Traversal Comparison
         * =====================================================================
         */

        System.out.println("\n========== Traversal Comparison ==========\n");

        System.out.println("1. iterator()            -> Front to Rear");

        System.out.println("2. descendingIterator()  -> Rear to Front");

        System.out.println("3. forEach()             -> Front to Rear");

        /*
         * =====================================================================
         * Conversion Comparison
         * =====================================================================
         */

        System.out.println("\n========== Conversion Comparison ==========\n");

        System.out.println("Object Array : "
                + Arrays.toString(objectArray));

        System.out.println("String Array : "
                + Arrays.toString(stringArray));

        /*
         * =====================================================================
         * Traversal & Conversion Demonstration Completed
         * =====================================================================
         */

        System.out.println("\n===========================================");
        System.out.println("Traversal Section Completed Successfully");
        System.out.println("===========================================\n");





        /*
         * =====================================================================
         *                     Object Class Methods
         * =====================================================================
         *
         * ArrayDeque inherits several methods from Object.
         *
         * Methods Covered
         * --------------------------------------------------------------
         * clone()          (Discussion)
         * equals()
         * hashCode()
         * toString()
         * spliterator()
         *
         * =====================================================================
         */

        ArrayDeque<String> objectDeque = new ArrayDeque<>();

        objectDeque.add("Java");
        objectDeque.add("Python");
        objectDeque.add("C++");

        System.out.println("\n========= Initial Object Deque =========\n");
        System.out.println("Deque : " + objectDeque);

        /*
         * =====================================================================
         * Method : clone()
         * =====================================================================
         *
         * ArrayDeque implements Cloneable.
         *
         * However, clone() is NOT exposed as a public method.
         *
         * Therefore, the following code will NOT compile.
         *
         * ArrayDeque<String> copy = objectDeque.clone();
         *
         * If a copy of the deque is required, use the
         * Collection constructor instead.
         */

        System.out.println("\n============== clone() ==============\n");

        ArrayDeque<String> copiedDeque =
                new ArrayDeque<>(objectDeque);

        System.out.println("Original Deque : " + objectDeque);
        System.out.println("Copied Deque   : " + copiedDeque);

        /*
         * =====================================================================
         * Method : equals()
         * =====================================================================
         *
         * Purpose:
         * Compares two objects for equality.
         *
         * Note:
         * ArrayDeque does not override equals().
         * Therefore, Object.equals() is used.
         *
         * It compares object references,
         * not the contents.
         */

        System.out.println("\n============== equals() =============\n");

        ArrayDeque<String> deque4 = new ArrayDeque<>();

        deque4.add("Java");
        deque4.add("Python");

        ArrayDeque<String> deque5 = new ArrayDeque<>();

        deque5.add("Java");
        deque5.add("Python");

        System.out.println("deque1.equals(deque2) : "
                + deque4.equals(deque5));

        System.out.println("deque1 == deque2      : "
                + (deque4 == deque5));

        /*
         * Expected Output
         *
         * false
         * false
         */

        /*
         * =====================================================================
         * Method : hashCode()
         * =====================================================================
         *
         * Purpose:
         * Returns the hash code of the object.
         */

        System.out.println("\n============= hashCode() ============\n");

        System.out.println("HashCode : "
                + objectDeque.hashCode());

        /*
         * =====================================================================
         * Method : toString()
         * =====================================================================
         *
         * Purpose:
         * Returns the string representation of the deque.
         */

        System.out.println("\n============= toString() ============\n");

        System.out.println(objectDeque.toString());

        /*
         * Expected Output
         *
         * [Java, Python, C++]
         */

        /*
         * =====================================================================
         * Method : spliterator()
         * =====================================================================
         *
         * Purpose:
         * Creates a Spliterator for sequential
         * or parallel traversal.
         */

        System.out.println("\n=========== spliterator() ===========\n");

        Spliterator<String> spliterator =
                objectDeque.spliterator();

        spliterator.forEachRemaining(System.out::println);

        /*
         * Expected Output
         *
         * Java
         * Python
         * C++
         */

        /*
         * =====================================================================
         * Object Method Demonstration Completed
         * =====================================================================
         */

        System.out.println("\n=========================================");
        System.out.println("Object Method Demonstration Completed");
        System.out.println("=========================================\n");

        
    }
}

