package F_Map;

import java.util.*;

/*
 * Map Interface
 *
 * Map stores data as Key-Value pairs.
 *
 * Key
 * ----
 * Must be unique.
 *
 * Value
 * -----
 * Duplicate values are allowed.
 *
 * Unlike List, Set and Queue,
 * Map does NOT extend Collection.
 *
 * Common Implementations
 *
 * • HashMap
 * • LinkedHashMap
 * • TreeMap
 * • Hashtable
 */

public class Implementation {

    static void main() {

        // =====================================================
        // Map Hierarchy
        // =====================================================

        /*
         * Unlike List, Set and Queue,
         * Map is NOT a child interface of Collection.
         *
         * Collection
         *
         *        Map
         */




        // =====================================================
        // Basic Map Implementation
        // =====================================================

        /*
         * Map stores data as
         *
         * Key -> Value
         */

        Map<Integer, String> students =
                new HashMap<>();

        students.put(101, "Alice");
        students.put(102, "Bob");
        students.put(103, "Charlie");

        System.out.println("Basic Map");

        System.out.println(students);

        /*
         * Output
         *
         * {101=Alice, 102=Bob, 103=Charlie}
         */




        // =====================================================
        // HashMap
        // =====================================================

        /*
         * Most commonly used implementation.
         *
         * Does NOT maintain insertion order.
         *
         * Allows
         *
         * ✔ One null key
         *
         * ✔ Multiple null values
         */

        Map<Integer, String> hashMap =
                new HashMap<>();

        hashMap.put(1, "Java");
        hashMap.put(2, "Python");
        hashMap.put(3, "C++");

        System.out.println("\nHashMap");

        System.out.println(hashMap);




        // =====================================================
        // LinkedHashMap
        // =====================================================

        /*
         * Maintains insertion order.
         */

        Map<Integer, String> linkedMap =
                new LinkedHashMap<>();

        linkedMap.put(3, "Three");
        linkedMap.put(1, "One");
        linkedMap.put(2, "Two");

        System.out.println("\nLinkedHashMap");

        System.out.println(linkedMap);

        /*
         * Output
         *
         * {3=Three, 1=One, 2=Two}
         *
         * Insertion order is preserved.
         */




        // =====================================================
        // TreeMap
        // =====================================================

        /*
         * Stores entries according to
         * natural ordering of keys.
         */

        Map<Integer, String> treeMap =
                new TreeMap<>();

        treeMap.put(30, "Thirty");
        treeMap.put(10, "Ten");
        treeMap.put(20, "Twenty");

        System.out.println("\nTreeMap");

        System.out.println(treeMap);

        /*
         * Output
         *
         * {10=Ten, 20=Twenty, 30=Thirty}
         */




        // =====================================================
        // Hashtable
        // =====================================================

        /*
         * Legacy Map implementation.
         *
         * Thread Safe.
         *
         * Does NOT allow null keys
         * or null values.
         */

        Map<Integer, String> table =
                new Hashtable<>();

        table.put(1, "HTML");
        table.put(2, "CSS");
        table.put(3, "JavaScript");

        System.out.println("\nHashtable");

        System.out.println(table);

        /*
         * Uncommenting below lines
         * throws NullPointerException.
         */

        // table.put(null, "Java");

        // table.put(4, null);


        // =====================================================
        // Map Specific Methods
        // =====================================================


        // -----------------------------------------------------
        // put()
        // -----------------------------------------------------

        Map<Integer, String> putDemo = new HashMap<>();

        System.out.println("\nput()");

        putDemo.put(101, "Alice");
        putDemo.put(102, "Bob");
        putDemo.put(103, "Charlie");

        System.out.println(putDemo);

        // Note:
        // Inserts a key-value pair into the map.
        //
        // If the key already exists,
        // its value is replaced.



        // -----------------------------------------------------
        // putIfAbsent()
        // -----------------------------------------------------

        Map<Integer, String> putIfAbsentDemo = new HashMap<>();

        putIfAbsentDemo.put(101, "Alice");

        System.out.println("\nputIfAbsent()");

        putIfAbsentDemo.putIfAbsent(101, "Bob");

        putIfAbsentDemo.putIfAbsent(102, "Charlie");

        System.out.println(putIfAbsentDemo);

        // Note:
        // Inserts a key-value pair
        // only if the key is absent.



        // -----------------------------------------------------
        // get()
        // -----------------------------------------------------

        Map<Integer, String> getDemo = new HashMap<>();

        getDemo.put(1, "Java");
        getDemo.put(2, "Python");
        getDemo.put(3, "C++");

        System.out.println("\nget()");

        System.out.println(getDemo.get(2));

        // Note:
        // Returns the value
        // associated with the specified key.
        //
        // Returns null if the key
        // does not exist.



        // -----------------------------------------------------
        // getOrDefault()
        // -----------------------------------------------------

        Map<Integer, String> defaultDemo = new HashMap<>();

        defaultDemo.put(1, "HTML");
        defaultDemo.put(2, "CSS");

        System.out.println("\ngetOrDefault()");

        System.out.println(defaultDemo.getOrDefault(2, "Not Found"));

        System.out.println(defaultDemo.getOrDefault(10, "Not Found"));

        // Note:
        // Returns the specified default value
        // if the key is not found.



        // -----------------------------------------------------
        // remove(Object key)
        // -----------------------------------------------------

        Map<Integer, String> removeDemo = new HashMap<>();

        removeDemo.put(1, "Apple");
        removeDemo.put(2, "Banana");
        removeDemo.put(3, "Mango");

        System.out.println("\nremove(key)");

        System.out.println("Before : " + removeDemo);

        removeDemo.remove(2);

        System.out.println("After  : " + removeDemo);

        // Note:
        // Removes the mapping
        // associated with the given key.



        // -----------------------------------------------------
        // remove(Object key, Object value)
        // -----------------------------------------------------

        Map<Integer, String> removePairDemo = new HashMap<>();

        removePairDemo.put(1, "Java");
        removePairDemo.put(2, "Python");

        System.out.println("\nremove(key, value)");

        removePairDemo.remove(2, "Python");

        System.out.println(removePairDemo);

        // Note:
        // Removes the entry only if
        // both key and value match.



        // -----------------------------------------------------
        // replace(key, value)
        // -----------------------------------------------------

        Map<Integer, String> replaceDemo = new HashMap<>();

        replaceDemo.put(101, "Alice");

        System.out.println("\nreplace(key, value)");

        replaceDemo.replace(101, "David");

        System.out.println(replaceDemo);

        // Note:
        // Replaces the value
        // of an existing key.



        // -----------------------------------------------------
        // replace(key, oldValue, newValue)
        // -----------------------------------------------------

        Map<Integer, String> replaceOldDemo = new HashMap<>();

        replaceOldDemo.put(1, "Java");

        System.out.println("\nreplace(key, oldValue, newValue)");

        replaceOldDemo.replace(1,
                "Java",
                "Spring Boot");

        System.out.println(replaceOldDemo);

        // Note:
        // Replaces the value only if
        // oldValue matches.



        // -----------------------------------------------------
        // replaceAll()
        // -----------------------------------------------------

        Map<Integer, String> replaceAllDemo =
                new HashMap<>();

        replaceAllDemo.put(1, "java");
        replaceAllDemo.put(2, "python");
        replaceAllDemo.put(3, "spring");

        System.out.println("\nreplaceAll()");

        replaceAllDemo.replaceAll(
                (key, value) -> value.toUpperCase());

        System.out.println(replaceAllDemo);

        // Note:
        // Replaces every value
        // using the given function.



        // -----------------------------------------------------
        // containsKey()
        // -----------------------------------------------------

        Map<Integer, String> containsKeyDemo =
                new HashMap<>();

        containsKeyDemo.put(1, "Java");
        containsKeyDemo.put(2, "Python");

        System.out.println("\ncontainsKey()");

        System.out.println(
                containsKeyDemo.containsKey(2));

        System.out.println(
                containsKeyDemo.containsKey(5));

        // Note:
        // Checks whether
        // the specified key exists.



        // -----------------------------------------------------
        // containsValue()
        // -----------------------------------------------------

        Map<Integer, String> containsValueDemo =
                new HashMap<>();

        containsValueDemo.put(1, "Java");
        containsValueDemo.put(2, "Python");

        System.out.println("\ncontainsValue()");

        System.out.println(
                containsValueDemo.containsValue("Python"));

        System.out.println(
                containsValueDemo.containsValue("C++"));

        // Note:
        // Checks whether
        // the specified value exists.



        // -----------------------------------------------------
        // putAll()
        // -----------------------------------------------------

        Map<Integer, String> source =
                new HashMap<>();

        source.put(1, "Java");
        source.put(2, "Python");

        Map<Integer, String> destination =
                new HashMap<>();

        destination.put(3, "Spring");

        System.out.println("\nputAll()");

        System.out.println("Before : " + destination);

        destination.putAll(source);

        System.out.println("After  : " + destination);

        // Note:
        // Copies all mappings
        // from one Map to another.



        // -----------------------------------------------------
        // size()
        // -----------------------------------------------------

        System.out.println("\nsize()");

        System.out.println(destination.size());



        // -----------------------------------------------------
        // isEmpty()
        // -----------------------------------------------------

        System.out.println("\nisEmpty()");

        System.out.println(destination.isEmpty());



        // -----------------------------------------------------
        // clear()
        // -----------------------------------------------------

        Map<Integer, String> clearDemo =
                new HashMap<>();

        clearDemo.put(1, "One");
        clearDemo.put(2, "Two");

        System.out.println("\nclear()");

        System.out.println("Before : " + clearDemo);

        clearDemo.clear();

        System.out.println("After  : " + clearDemo);

        // Note:
        // Removes all mappings
        // from the Map.



        // =====================================================
        // Map Traversal
        // =====================================================

        Map<Integer, String> employeeMap =
                new HashMap<>();

        employeeMap.put(101, "Alice");
        employeeMap.put(102, "Bob");
        employeeMap.put(103, "Charlie");
        employeeMap.put(104, "David");



        // -----------------------------------------------------
        // keySet()
        // -----------------------------------------------------

        System.out.println("\nkeySet()");

        System.out.println(employeeMap.keySet());

        // Note:
        // Returns a Set containing all keys.
        //
        // Return Type:
        // Set<K>



        // -----------------------------------------------------
        // values()
        // -----------------------------------------------------

        System.out.println("\nvalues()");

        System.out.println(employeeMap.values());

        // Note:
        // Returns a Collection containing
        // all values.
        //
        // Duplicate values are allowed.



        // -----------------------------------------------------
        // entrySet()
        // -----------------------------------------------------

        System.out.println("\nentrySet()");

        System.out.println(employeeMap.entrySet());

        // Note:
        // Returns a Set containing
        // all key-value pairs.
        //
        // Return Type:
        // Set<Map.Entry<K,V>>



        // -----------------------------------------------------
        // Traversing using keySet()
        // -----------------------------------------------------

        System.out.println("\nTraversal using keySet()");

        for (Integer key : employeeMap.keySet()) {

            System.out.println(
                    key + " -> " + employeeMap.get(key));

        }

        // Note:
        // First retrieves keys,
        // then fetches values using get().
        //
        // Less efficient than entrySet()
        // because get() is called repeatedly.



        // -----------------------------------------------------
        // Traversing using values()
        // -----------------------------------------------------

        System.out.println("\nTraversal using values()");

        for (String value : employeeMap.values()) {

            System.out.println(value);

        }

        // Note:
        // Only values are available.
        // Keys cannot be accessed.



        // -----------------------------------------------------
        // Traversing using entrySet()
        // -----------------------------------------------------

        System.out.println("\nTraversal using entrySet()");

        for (Map.Entry<Integer, String> entry
                : employeeMap.entrySet()) {

            System.out.println(
                    entry.getKey()
                            + " -> "
                            + entry.getValue());

        }

        // Note:
        // Recommended approach.
        //
        // Provides direct access
        // to both key and value.



        // -----------------------------------------------------
        // Traversing using Iterator
        // -----------------------------------------------------

        System.out.println("\nIterator");

        Iterator<Map.Entry<Integer, String>> iterator =
                employeeMap.entrySet().iterator();

        while (iterator.hasNext()) {

            Map.Entry<Integer, String> entry =
                    iterator.next();

            System.out.println(
                    entry.getKey()
                            + " -> "
                            + entry.getValue());

        }

        // Note:
        // Useful when removing entries
        // while iterating.



        // -----------------------------------------------------
        // forEach()
        // -----------------------------------------------------

        System.out.println("\nforEach()");

        employeeMap.forEach(
                (key, value) ->
                        System.out.println(key + " -> " + value));

        // Note:
        // Introduced in Java 8.
        //
        // Recommended for simple traversal.



        // =====================================================
        // Traversal Comparison
        // =====================================================

        /*
         * keySet()
         *
         * Best when only keys are needed.
         *
         * -----------------------------------
         *
         * values()
         *
         * Best when only values are needed.
         *
         * -----------------------------------
         *
         * entrySet()
         *
         * Best when both keys and values
         * are required.
         *
         * Recommended approach.
         *
         * -----------------------------------
         *
         * Iterator
         *
         * Best when removing entries
         * during traversal.
         *
         * -----------------------------------
         *
         * forEach()
         *
         * Cleanest Java 8 approach.
         */

        // =====================================================
        // Java 8 Map Methods
        // =====================================================


        // -----------------------------------------------------
        // compute()
        // -----------------------------------------------------

        Map<Integer, Integer> computeDemo =
                new HashMap<>();

        computeDemo.put(1, 10);
        computeDemo.put(2, 20);
        computeDemo.put(3, 30);

        System.out.println("\ncompute()");

        System.out.println("Before : " + computeDemo);

        computeDemo.compute(2,
                (key, value) -> value * 2);

        System.out.println("After  : " + computeDemo);

        // Note:
        // Computes a new value for the specified key.
        // If the key exists, its value is updated.



        // -----------------------------------------------------
        // computeIfAbsent()
        // -----------------------------------------------------

        Map<Integer, String> computeIfAbsentDemo =
                new HashMap<>();

        computeIfAbsentDemo.put(1, "Java");

        System.out.println("\ncomputeIfAbsent()");

        computeIfAbsentDemo.computeIfAbsent(
                2,
                key -> "Python");

        computeIfAbsentDemo.computeIfAbsent(
                1,
                key -> "Spring");

        System.out.println(computeIfAbsentDemo);

        // Note:
        // Executes only when
        // the key does not exist.



        // -----------------------------------------------------
        // computeIfPresent()
        // -----------------------------------------------------

        Map<Integer, Integer> computeIfPresentDemo =
                new HashMap<>();

        computeIfPresentDemo.put(1, 100);

        System.out.println("\ncomputeIfPresent()");

        computeIfPresentDemo.computeIfPresent(
                1,
                (key, value) -> value + 50);

        computeIfPresentDemo.computeIfPresent(
                2,
                (key, value) -> value + 50);

        System.out.println(computeIfPresentDemo);

        // Note:
        // Executes only if
        // the key already exists.



        // -----------------------------------------------------
        // merge()
        // -----------------------------------------------------

        Map<String, Integer> mergeDemo =
                new HashMap<>();

        mergeDemo.put("Apple", 10);

        System.out.println("\nmerge()");

        mergeDemo.merge(
                "Apple",
                5,
                Integer::sum);

        mergeDemo.merge(
                "Banana",
                8,
                Integer::sum);

        System.out.println(mergeDemo);

        // Note:
        // If the key exists,
        // combines the old and new values.
        //
        // Otherwise,
        // inserts the new key-value pair.



        // =====================================================
        // Reference Type Demonstration
        // =====================================================

        /*
         * Interface Reference
         *
         * Can access only methods
         * declared in the Map interface.
         */

        Map<Integer, String> mapReference =
                new HashMap<>();

        mapReference.put(1, "Java");

        mapReference.get(1);

        mapReference.containsKey(1);

        // mapReference.clone(); // ❌ Not Available



        /*
         * HashMap Reference
         *
         * Can access methods from
         * Map as well as HashMap.
         */

        HashMap<Integer, String> hashReference =
                new HashMap<>();

        hashReference.put(1, "Java");

        hashReference.clone();

        hashReference.putIfAbsent(
                2,
                "Python");



        /*
         * LinkedHashMap Reference
         */

        LinkedHashMap<Integer, String> linkedReference =
                new LinkedHashMap<>();

        linkedReference.put(1, "One");

        linkedReference.put(2, "Two");



        /*
         * TreeMap Reference
         */

        TreeMap<Integer, String> treeReference =
                new TreeMap<>();

        treeReference.put(10, "Ten");

        treeReference.put(20, "Twenty");

        treeReference.firstEntry();

        treeReference.lastEntry();



        /*
         * Hashtable Reference
         */

        Hashtable<Integer, String> tableReference =
                new Hashtable<>();

        tableReference.put(1, "HTML");

        tableReference.put(2, "CSS");



        // Note:
        //
        // Interface Reference
        // Recommended because implementation
        // can easily be changed.
        //
        // Example
        //
        // Map<Integer,String> map =
        // new HashMap<>();
        //
        // can later become
        //
        // Map<Integer,String> map =
        // new TreeMap<>();
        //
        // without changing the remaining code.



        /*
         * ==========================================================
         * HashMap Internal Working
         * ==========================================================
         *
         * put(key, value)
         *        │
         *        ▼
         * hashCode()
         *        │
         *        ▼
         * Bucket Index
         *        │
         *        ▼
         * Collision?
         *     │      │
         *    No     Yes
         *     │       │
         *     ▼       ▼
         * Insert   Linked List
         *              │
         *              ▼
         *       Red Black Tree
         *      (Java 8 onwards)
         *
         * Note:
         * HashMap uses hashing to
         * provide fast insertion,
         * searching and deletion.
         */



        /*
         * ==========================================================
         *               Map Implementation Comparison
         * ==========================================================
         */

        /*
         * ----------------------------------------------------------
         * HashMap
         * ----------------------------------------------------------
         *
         * ✔ Fastest general-purpose Map.
         * ✔ Does NOT maintain insertion order.
         * ✔ Allows one null key.
         * ✔ Allows multiple null values.
         * ✔ Internally uses Hash Table.
         */

        /*
         * ----------------------------------------------------------
         * LinkedHashMap
         * ----------------------------------------------------------
         *
         * ✔ Maintains insertion order.
         * ✔ Slightly slower than HashMap.
         * ✔ Allows one null key.
         * ✔ Allows multiple null values.
         */

        /*
         * ----------------------------------------------------------
         * TreeMap
         * ----------------------------------------------------------
         *
         * ✔ Stores entries in sorted order.
         * ✔ Implemented using Red-Black Tree.
         * ✔ Does NOT allow null keys.
         * ✔ Allows multiple null values.
         */

        /*
         * ----------------------------------------------------------
         * Hashtable
         * ----------------------------------------------------------
         *
         * ✔ Thread Safe.
         * ✔ Synchronized.
         * ✔ Does NOT allow null keys.
         * ✔ Does NOT allow null values.
         * ✔ Legacy Class.
         */



        /*
         * ==========================================================
         *               Which Map Should You Use?
         * ==========================================================
         */

        /*
         * Normal Purpose
         * --------------------
         * Use HashMap
         *
         * Need Insertion Order
         * --------------------
         * Use LinkedHashMap
         *
         * Need Sorted Keys
         * ----------------
         * Use TreeMap
         *
         * Thread Safe Map
         * ----------------
         * Use Hashtable
         * (or ConcurrentHashMap in modern applications)
         */



        /*
         * ==========================================================
         *                 Time Complexity
         * ==========================================================
         *
         * +----------------------+-----------+---------------+-----------+
         * | Operation            | HashMap   | LinkedHashMap | TreeMap   |
         * +----------------------+-----------+---------------+-----------+
         * | put()               | O(1)      | O(1)          | O(log n)  |
         * | get()               | O(1)      | O(1)          | O(log n)  |
         * | remove()            | O(1)      | O(1)          | O(log n)  |
         * | containsKey()       | O(1)      | O(1)          | O(log n)  |
         * | containsValue()     | O(n)      | O(n)          | O(n)      |
         * | size()              | O(1)      | O(1)          | O(1)      |
         * | isEmpty()           | O(1)      | O(1)          | O(1)      |
         * +----------------------+-----------+---------------+-----------+
         */



        /*
         * ==========================================================
         *                  Interview Questions
         * ==========================================================
         */

        /*
         * Q1.
         * What is Map?
         *
         * A data structure that stores
         * Key-Value pairs.
         */


        /*
         * Q2.
         * Does Map extend Collection?
         *
         * No.
         */


        /*
         * Q3.
         * Can Map contain duplicate keys?
         *
         * No.
         */


        /*
         * Q4.
         * Can Map contain duplicate values?
         *
         * Yes.
         */


        /*
         * Q5.
         * Difference between HashMap and Hashtable?
         *
         * HashMap
         * Not synchronized.
         * Allows null.
         *
         * Hashtable
         * Synchronized.
         * Does not allow null.
         */


        /*
         * Q6.
         * Difference between HashMap and LinkedHashMap?
         *
         * HashMap
         * No insertion order.
         *
         * LinkedHashMap
         * Maintains insertion order.
         */


        /*
         * Q7.
         * Difference between HashMap and TreeMap?
         *
         * HashMap
         * Hash Table.
         *
         * TreeMap
         * Red Black Tree.
         */


        /*
         * Q8.
         * Which Map implementation is fastest?
         *
         * HashMap.
         */


        /*
         * Q9.
         * Which Map implementation maintains sorted keys?
         *
         * TreeMap.
         */


        /*
         * Q10.
         * Which Map implementation is thread safe?
         *
         * Hashtable.
         */


        /*
         * ==========================================================
         *             Exists in Java but Not Covered Yet
         *
         *               ├──────────────────────────────────────────────
         *               │
         *               ├── 🆕 ConcurrentHashMap
         *               ├── 🆕 ConcurrentSkipListMap
         *               ├── 🆕 WeakHashMap
         *               ├── 🆕 IdentityHashMap
         *               ├── 🆕 EnumMap
         *               ├── 🆕 NavigableMap
         *               ├── 🆕 SortedMap
         *               └── 🆕 Properties
         *
         * ==========================================================
         */



        /*
         * ==========================================================
         *               Methods Inherited from Object
         *
         *               ├──────────────────────────────────────────────
         *               │
         *               ├── 🆕 toString()
         *               ├── 🆕 getClass()
         *               ├── 🆕 wait()
         *               ├── 🆕 wait(long timeout)
         *               ├── 🆕 wait(long timeout, int nanos)
         *               ├── 🆕 notify()
         *               ├── 🆕 notifyAll()
         *               ├── 🆕 clone() (protected)
         *               ├── 🆕 equals(Object)
         *               ├── 🆕 hashCode()
         *               ├── 🆕 finalize() (Deprecated)
         *               └── 🆕 registerNatives() (Native, Internal - Ignore)
         *
         * ==========================================================
         */

    }

}