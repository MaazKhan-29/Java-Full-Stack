package F_Map.A_HashMap;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Spliterator;

/**
 * =============================================================================
 *                           HashMap Implementation
 * =============================================================================
 *
 * Description
 * -----------------------------------------------------------------------------
 * This class demonstrates the implementation of the most commonly used methods
 * available in Java's HashMap class.
 *
 * HashMap stores data in the form of Key-Value pairs.
 *
 * It provides average O(1) time complexity for:
 *
 * ✔ put()
 * ✔ get()
 * ✔ remove()
 *
 * Internally HashMap uses:
 *
 * ✔ Hashing
 * ✔ Bucket Array
 * ✔ Linked List (Collision Handling)
 * ✔ Red-Black Tree (Java 8+)
 *
 * This implementation is specially designed for:
 *
 * ✔ Java Collection Framework Revision
 * ✔ DSA Practice
 * ✔ Interview Preparation
 * ✔ College Practical
 * ✔ GitHub Learning Repository
 *
 * Every demonstrated method includes:
 *
 * ✔ Purpose
 * ✔ Time Complexity
 * ✔ Beginner Friendly Comments
 * ✔ Practical Example
 * ✔ Expected Output
 *
 * =============================================================================
 */

public class Implementation {

    /**
     * Prints a formatted section heading.
     *
     * @param title Section Title
     */
    private static void printSection(String title) {

        System.out.println();
        System.out.println("==================================================");
        System.out.println(title);
        System.out.println("==================================================");

    }

    /**
     * Prints a formatted sub-section heading.
     *
     * @param title Sub Section Title
     */
    private static void printSubSection(String title) {

        System.out.println();
        System.out.println("------------------------------");
        System.out.println(title);
        System.out.println("------------------------------");

    }

    public static void main(String[] args) {

        /*
         * =====================================================================
         *                 HashMap Object Creation
         * =====================================================================
         */

        printSection("HashMap Constructors");

        /*
         * ---------------------------------------------------------------------
         * Constructor 1
         * Creates an Empty HashMap
         * ---------------------------------------------------------------------
         *
         * Initial Capacity : 16
         * Load Factor      : 0.75
         */

        HashMap<Integer, String> map1 = new HashMap<>();

        System.out.println("Default Constructor");
        System.out.println(map1);

        /*
         * Output
         *
         * {}
         */

        /*
         * ---------------------------------------------------------------------
         * Constructor 2
         * Creates HashMap with Initial Capacity
         * ---------------------------------------------------------------------
         */

        HashMap<Integer, String> map2 =
                new HashMap<>(32);

        System.out.println();
        System.out.println("Constructor with Capacity");
        System.out.println(map2);

        /*
         * ---------------------------------------------------------------------
         * Constructor 3
         * Creates HashMap with Initial Capacity
         * and Load Factor
         * ---------------------------------------------------------------------
         */

        HashMap<Integer, String> map3 =
                new HashMap<>(32, 0.75f);

        System.out.println();
        System.out.println("Constructor with Capacity and Load Factor");
        System.out.println(map3);

        /*
         * ---------------------------------------------------------------------
         * Constructor 4
         * Creates HashMap from another Map
         * ---------------------------------------------------------------------
         */

        Map<Integer, String> studentMap =
                Map.of(
                        101, "Aman",
                        102, "Riya",
                        103, "Kabir"
                );

        HashMap<Integer, String> map4 =
                new HashMap<>(studentMap);

        System.out.println();
        System.out.println("Constructor from Existing Map");
        System.out.println(map4);

        /*
         * =====================================================================
         *                 Initial Demonstration
         * =====================================================================
         */

        printSection("Initial Demonstration");

        HashMap<Integer, String> students =
                new HashMap<>();

        System.out.println("Initially");

        System.out.println("Map      : " + students);

        System.out.println("Size     : " + students.size());

        System.out.println("Is Empty : " + students.isEmpty());

        /*
         * =====================================================================
         * Basic Preview
         * =====================================================================
         *
         * We insert a few entries only to understand
         * the Key-Value representation.
         *
         * Detailed implementation of put()
         * will be covered in the next section.
         */

        students.put(101, "Aman");
        students.put(102, "Riya");
        students.put(103, "Kabir");

        printSubSection("After Inserting Entries");

        System.out.println(students);

        /*
         * Possible Output
         *
         * {101=Aman, 102=Riya, 103=Kabir}
         *
         * Note:
         * HashMap does NOT guarantee insertion order.
         * The displayed order may vary.
         */

        /*
         * =====================================================================
         * Understanding Key-Value Pair
         * =====================================================================
         */

        printSection("Understanding Key-Value Pair");

        System.out.println("Key   : 101");
        System.out.println("Value : " + students.get(101));

        System.out.println();

        System.out.println("Key   : 102");
        System.out.println("Value : " + students.get(102));

        /*
         * =====================================================================
         * Implementation Starts Here
         * =====================================================================
         *
         * Order of Implementation
         *
         * 1. Basic Methods
         * 2. Search Methods
         * 3. Update Methods
         * 4. Traversal
         * 5. Bulk Operations
         * 6. Java 8 Methods
         * 7. Object Methods
         *
         * =====================================================================
         */


        /*
         * =====================================================================
         *                       Basic HashMap Methods
         * =====================================================================
         *
         * Methods Covered
         * --------------------------------------------------------------
         * put()
         * putIfAbsent()
         * get()
         * getOrDefault()
         *
         * =====================================================================
         */

        HashMap<Integer, String> studentMap2 = new HashMap<>();

        /*
         * =====================================================================
         * Method : put(K key, V value)
         * =====================================================================
         *
         * Purpose
         * --------------------------------------------------------------
         * Inserts a key-value pair into the HashMap.
         *
         * If the key already exists,
         * its old value is replaced with the new value.
         *
         * Return Value
         * --------------------------------------------------------------
         * First Insertion
         *      -> returns null
         *
         * Existing Key
         *      -> returns previous value
         *
         * Time Complexity
         * --------------------------------------------------------------
         * Average : O(1)
         * Worst   : O(log n)
         */

        printSection("put()");

        System.out.println("Initial Map");
        System.out.println(studentMap2);

        System.out.println();

        String previousValue;

        previousValue = studentMap2.put(101, "Aman");

        System.out.println("Inserted : 101 -> Aman");
        System.out.println("Previous Value : " + previousValue);
        System.out.println(studentMap2);

        previousValue = studentMap2.put(102, "Riya");

        System.out.println();

        System.out.println("Inserted : 102 -> Riya");
        System.out.println("Previous Value : " + previousValue);
        System.out.println(studentMap2);

        previousValue = studentMap2.put(103, "Kabir");

        System.out.println();

        System.out.println("Inserted : 103 -> Kabir");
        System.out.println("Previous Value : " + previousValue);
        System.out.println(studentMap2);

        /*
         * Updating an Existing Key
         */

        System.out.println();

        previousValue = studentMap2.put(102, "Neha");

        System.out.println("Updating Existing Key");

        System.out.println("Previous Value : "
                + previousValue);

        System.out.println(studentMap2);

        /*
         * Output
         *
         * {101=Aman,102=Neha,103=Kabir}
         */

        /*
         * =====================================================================
         * Duplicate Keys
         * =====================================================================
         *
         * HashMap never stores duplicate keys.
         *
         * Existing value is replaced.
         */

        printSubSection("Duplicate Key Demonstration");

        HashMap<Integer, String> duplicateMap =
                new HashMap<>();

        duplicateMap.put(1, "Java");

        duplicateMap.put(1, "Python");

        duplicateMap.put(1, "C++");

        System.out.println(duplicateMap);

        /*
         * Output
         *
         * {1=C++}
         */

        /*
         * =====================================================================
         * Null Key & Null Value
         * =====================================================================
         */

        printSubSection("Null Key and Null Values");

        HashMap<Integer, String> nullMap =
                new HashMap<>();

        nullMap.put(null, "Admin");

        nullMap.put(1, null);

        nullMap.put(2, null);

        System.out.println(nullMap);

        /*
         * Output
         *
         * {null=Admin,1=null,2=null}
         *
         * HashMap allows:
         *
         * ✔ One null key
         * ✔ Multiple null values
         */

        /*
         * =====================================================================
         * Method : putIfAbsent(K key, V value)
         * =====================================================================
         *
         * Purpose
         * --------------------------------------------------------------
         * Inserts the key-value pair only if
         * the key does NOT already exist.
         *
         * Existing values are never overwritten.
         *
         * Time Complexity
         * --------------------------------------------------------------
         * Average : O(1)
         */

        printSection("putIfAbsent()");

        HashMap<Integer, String> employeeMap =
                new HashMap<>();

        employeeMap.put(101, "Aman");

        System.out.println("Before");

        System.out.println(employeeMap);

        employeeMap.putIfAbsent(101, "Rahul");

        employeeMap.putIfAbsent(102, "Riya");

        System.out.println();

        System.out.println("After putIfAbsent");

        System.out.println(employeeMap);

        /*
         * Output
         *
         * 101 remains Aman
         *
         * 102 is inserted
         */

        /*
         * =====================================================================
         * Method : get(Object key)
         * =====================================================================
         *
         * Purpose
         * --------------------------------------------------------------
         * Returns the value associated
         * with the specified key.
         *
         * Returns null
         * if the key is not found.
         *
         * Time Complexity
         * --------------------------------------------------------------
         * Average : O(1)
         */

        printSection("get()");

        System.out.println("Complete Map");

        System.out.println(employeeMap);

        System.out.println();

        System.out.println("Key 101 : "
                + employeeMap.get(101));

        System.out.println("Key 102 : "
                + employeeMap.get(102));

        System.out.println("Key 999 : "
                + employeeMap.get(999));

        /*
         * Output
         *
         * Aman
         *
         * Riya
         *
         * null
         */

        /*
         * =====================================================================
         * Method : getOrDefault(Object key, V defaultValue)
         * =====================================================================
         *
         * Purpose
         * --------------------------------------------------------------
         * Returns the mapped value.
         *
         * If the key is absent,
         * returns the specified default value.
         *
         * Time Complexity
         * --------------------------------------------------------------
         * Average : O(1)
         */

        printSection("getOrDefault()");

        System.out.println(
                employeeMap.getOrDefault(
                        101,
                        "Not Found"
                )
        );

        System.out.println(
                employeeMap.getOrDefault(
                        999,
                        "Not Found"
                )
        );

        /*
         * Output
         *
         * Aman
         *
         * Not Found
         */

        /*
         * =====================================================================
         * Summary
         * =====================================================================
         */

        printSection("Basic Methods Summary");

        System.out.println("Current Map");

        System.out.println(employeeMap);

        System.out.println();

        System.out.println("Total Entries : "
                + employeeMap.size());

        System.out.println("Contains Key 101 : "
                + employeeMap.containsKey(101));

        System.out.println("Contains Key 999 : "
                + employeeMap.containsKey(999));




        /*
         * =====================================================================
         *                Removal & Update Methods
         * =====================================================================
         *
         * Methods Covered
         * --------------------------------------------------------------
         * remove(key)
         * remove(key, value)
         * replace(key, value)
         * replace(key, oldValue, newValue)
         *
         * =====================================================================
         */

        HashMap<Integer, String> employeeMap2 = new HashMap<>();

        employeeMap2.put(101, "Aman");
        employeeMap2.put(102, "Riya");
        employeeMap2.put(103, "Kabir");
        employeeMap2.put(104, "Neha");

        printSection("Initial Employee Map");

        System.out.println(employeeMap2);

        /*
         * =====================================================================
         * Method : remove(Object key)
         * =====================================================================
         *
         * Purpose
         * --------------------------------------------------------------
         * Removes the mapping associated with the specified key.
         *
         * Return Value
         * --------------------------------------------------------------
         * Existing Key
         *      -> Returns removed value
         *
         * Missing Key
         *      -> Returns null
         *
         * Time Complexity
         * --------------------------------------------------------------
         * Average : O(1)
         * Worst   : O(log n)
         */

        printSection("remove(key)");

        String removedValue = employeeMap2.remove(102);

        System.out.println("Removed Value : " + removedValue);

        System.out.println(employeeMap2);

        /*
         * Removing a key that does not exist
         */

        removedValue = employeeMap2.remove(999);

        System.out.println();

        System.out.println("Removing Non Existing Key");

        System.out.println("Returned Value : " + removedValue);

        System.out.println(employeeMap2);

        /*
         * =====================================================================
         * Method : remove(Object key, Object value)
         * =====================================================================
         *
         * Purpose
         * --------------------------------------------------------------
         * Removes the entry only if BOTH
         * the key and value match.
         *
         * Return Value
         * --------------------------------------------------------------
         * true  -> Entry removed
         *
         * false -> No removal
         */

        printSection("remove(key, value)");

        System.out.println("Before");

        System.out.println(employeeMap2);

        boolean removed;

        removed = employeeMap2.remove(101, "Aman");

        System.out.println();

        System.out.println("remove(101, \"Aman\")");

        System.out.println("Removed : " + removed);

        System.out.println(employeeMap2);

        removed = employeeMap.remove(103, "Rahul");

        System.out.println();

        System.out.println("remove(103, \"Rahul\")");

        System.out.println("Removed : " + removed);

        System.out.println(employeeMap2);

        /*
         * =====================================================================
         * Method : replace(K key, V value)
         * =====================================================================
         *
         * Purpose
         * --------------------------------------------------------------
         * Replaces the value only if
         * the key already exists.
         *
         * Difference from put()
         * --------------------------------------------------------------
         * put()
         *      -> Inserts if absent
         *
         * replace()
         *      -> Does NOT insert
         */

        employeeMap2.put(101, "Aman");
        employeeMap.put(102, "Riya");

        printSection("replace(key, value)");

        System.out.println("Before");

        System.out.println(employeeMap2);

        String oldValue;

        oldValue = employeeMap2.replace(101, "Rahul");

        System.out.println();

        System.out.println("Old Value : " + oldValue);

        System.out.println(employeeMap2);

        /*
         * Trying to replace a key that doesn't exist
         */

        oldValue = employeeMap2.replace(999, "Unknown");

        System.out.println();

        System.out.println("Replacing Missing Key");

        System.out.println("Returned Value : " + oldValue);

        System.out.println(employeeMap2);

        /*
         * =====================================================================
         * Method : replace(K key,
         *                   V oldValue,
         *                   V newValue)
         * =====================================================================
         *
         * Purpose
         * --------------------------------------------------------------
         * Replaces the value only if
         * BOTH key and old value match.
         *
         * Return Value
         * --------------------------------------------------------------
         * true  -> Replacement Successful
         *
         * false -> Replacement Failed
         */

        printSection("replace(key, oldValue, newValue)");

        System.out.println("Before");

        System.out.println(employeeMap2);

        boolean replaced;

        replaced = employeeMap2.replace(
                101,
                "Rahul",
                "Ankit"
        );

        System.out.println();

        System.out.println(
                "replace(101, Rahul, Ankit)"
        );

        System.out.println("Success : " + replaced);

        System.out.println(employeeMap2);

        replaced = employeeMap2.replace(
                102,
                "Unknown",
                "Sakshi"
        );

        System.out.println();

        System.out.println(
                "replace(102, Unknown, Sakshi)"
        );

        System.out.println("Success : " + replaced);

        System.out.println(employeeMap2);

        /*
         * =====================================================================
         * Difference between put() and replace()
         * =====================================================================
         */

        printSection("put() vs replace()");

        HashMap<Integer, String> demoMap =
                new HashMap<>();

        demoMap.put(1, "Java");

        /*
         * put() inserts new keys.
         */

        demoMap.put(2, "Python");

        /*
         * replace() updates only existing keys.
         */

        demoMap.replace(2, "C++");

        /*
         * This will do nothing because
         * key 3 does not exist.
         */

        demoMap.replace(3, "JavaScript");

        System.out.println(demoMap);

        /*
         * Output
         *
         * {1=Java, 2=C++}
         */

        /*
         * =====================================================================
         * Summary
         * =====================================================================
         */

        printSection("Update Methods Summary");

        System.out.println(demoMap);

        System.out.println();

        System.out.println(
                "replace() updates only existing keys."
        );

        System.out.println(
                "put() inserts new keys if absent."
        );

        System.out.println(
                "remove(key,value) performs conditional removal."
        );



        /*
         * =====================================================================
         *                 Utility & Search Methods
         * =====================================================================
         *
         * Methods Covered
         * --------------------------------------------------------------
         * containsKey()
         * containsValue()
         * size()
         * isEmpty()
         * clear()
         *
         * =====================================================================
         */

        HashMap<Integer, String> studentMap3 = new HashMap<>();

        studentMap3.put(101, "Aman");
        studentMap3.put(102, "Riya");
        studentMap3.put(103, "Kabir");
        studentMap3.put(104, "Neha");

        printSection("Initial Student Map");

        System.out.println(studentMap3);

        /*
         * =====================================================================
         * Method : containsKey(Object key)
         * =====================================================================
         *
         * Purpose
         * --------------------------------------------------------------
         * Checks whether the specified key exists in the HashMap.
         *
         * Return Value
         * --------------------------------------------------------------
         * true  -> Key exists
         * false -> Key does not exist
         *
         * Time Complexity
         * --------------------------------------------------------------
         * Average : O(1)
         * Worst   : O(log n)
         */

        printSection("containsKey()");

        System.out.println("Contains Key 101 : "
                + studentMap3.containsKey(101));

        System.out.println("Contains Key 105 : "
                + studentMap3.containsKey(105));

        /*
         * =====================================================================
         * Method : containsValue(Object value)
         * =====================================================================
         *
         * Purpose
         * --------------------------------------------------------------
         * Checks whether the specified value exists in the HashMap.
         *
         * Return Value
         * --------------------------------------------------------------
         * true  -> Value exists
         * false -> Value does not exist
         *
         * Time Complexity
         * --------------------------------------------------------------
         * O(n)
         *
         * Reason:
         * HashMap is optimized for searching by KEY,
         * not by VALUE.
         */

        printSection("containsValue()");

        System.out.println("Contains Value Aman : "
                + studentMap3.containsValue("Aman"));

        System.out.println("Contains Value Rahul : "
                + studentMap3.containsValue("Rahul"));

        /*
         * =====================================================================
         * containsKey() vs containsValue()
         * =====================================================================
         */

        printSubSection("containsKey() vs containsValue()");

        System.out.println("containsKey()");

        System.out.println("Average Complexity : O(1)");

        System.out.println();

        System.out.println("containsValue()");

        System.out.println("Complexity : O(n)");

        /*
         * Why?
         *
         * Keys are hashed.
         *
         * Values are NOT hashed.
         *
         * Therefore,
         * HashMap can directly locate a key
         * but must search every value.
         */

        /*
         * =====================================================================
         * Method : size()
         * =====================================================================
         *
         * Purpose
         * --------------------------------------------------------------
         * Returns the number of key-value mappings.
         *
         * Time Complexity
         * --------------------------------------------------------------
         * O(1)
         */

        printSection("size()");

        System.out.println("Student Map");

        System.out.println(studentMap3);

        System.out.println();

        System.out.println("Total Entries : "
                + studentMap3.size());

        /*
         * =====================================================================
         * Method : isEmpty()
         * =====================================================================
         *
         * Purpose
         * --------------------------------------------------------------
         * Checks whether the HashMap contains
         * any key-value mappings.
         *
         * Time Complexity
         * --------------------------------------------------------------
         * O(1)
         */

        printSection("isEmpty()");

        System.out.println("Student Map Empty : "
                + studentMap3.isEmpty());

        HashMap<Integer, String> emptyMap =
                new HashMap<>();

        System.out.println("New Map Empty : "
                + emptyMap.isEmpty());

        /*
         * =====================================================================
         * Method : clear()
         * =====================================================================
         *
         * Purpose
         * --------------------------------------------------------------
         * Removes every key-value pair
         * from the HashMap.
         *
         * Time Complexity
         * --------------------------------------------------------------
         * O(n)
         */

        printSection("clear()");

        HashMap<Integer, String> clearMap =
                new HashMap<>(studentMap3);

        System.out.println("Before clear()");

        System.out.println(clearMap);

        System.out.println();

        clearMap.clear();

        System.out.println("After clear()");

        System.out.println(clearMap);

        System.out.println();

        System.out.println("Size : "
                + clearMap.size());

        System.out.println("Empty : "
                + clearMap.isEmpty());

        /*
         * =====================================================================
         * Practical Example
         * =====================================================================
         */

        printSection("Practical Example");

        HashMap<String, Integer> marks =
                new HashMap<>();

        marks.put("Aman", 85);
        marks.put("Riya", 92);
        marks.put("Kabir", 78);

        /*
         * Checking before retrieving
         * avoids unexpected null values.
         */

        if (marks.containsKey("Aman")) {

            System.out.println(
                    "Marks : "
                            + marks.get("Aman")
            );

        }

        if (!marks.containsKey("Rahul")) {

            System.out.println(
                    "Rahul does not exist."
            );

        }

        /*
         * =====================================================================
         * Best Practices
         * =====================================================================
         */

        printSection("Best Practices");

        System.out.println(
                "✔ Use containsKey() instead of containsValue() whenever possible."
        );

        System.out.println(
                "✔ containsKey() is significantly faster."
        );

        System.out.println(
                "✔ Use isEmpty() instead of size() == 0 for readability."
        );

        System.out.println(
                "✔ Use clear() when all mappings should be removed."
        );

        /*
         * =====================================================================
         * Summary
         * =====================================================================
         */

        printSection("Utility Methods Summary");

        System.out.println("containsKey()");

        System.out.println("Average Complexity : O(1)");

        System.out.println();

        System.out.println("containsValue()");

        System.out.println("Complexity : O(n)");

        System.out.println();

        System.out.println("size()");

        System.out.println("Complexity : O(1)");

        System.out.println();

        System.out.println("isEmpty()");

        System.out.println("Complexity : O(1)");

        System.out.println();

        System.out.println("clear()");

        System.out.println("Complexity : O(n)");



        /*
         * =====================================================================
         *                  Collection View Methods
         * =====================================================================
         *
         * Methods Covered
         * --------------------------------------------------------------
         * keySet()
         * values()
         * entrySet()
         *
         * These methods return "views" of the HashMap.
         *
         * Any modification made to the HashMap is reflected
         * in these views, and vice versa (where supported).
         *
         * =====================================================================
         */

        HashMap<Integer, String> studentMap4 = new HashMap<>();

        studentMap4.put(101, "Aman");
        studentMap4.put(102, "Riya");
        studentMap4.put(103, "Kabir");
        studentMap4.put(104, "Neha");

        printSection("Initial HashMap");

        System.out.println(studentMap4);

        /*
         * =====================================================================
         * Method : keySet()
         * =====================================================================
         *
         * Purpose
         * --------------------------------------------------------------
         * Returns a Set containing all keys
         * present in the HashMap.
         *
         * Return Type
         * --------------------------------------------------------------
         * Set<K>
         *
         * Time Complexity
         * --------------------------------------------------------------
         * O(1)
         *
         * (Returns a view, not a copy.)
         */

        printSection("keySet()");

        System.out.println("Keys");

        System.out.println(studentMap4.keySet());

        /*
         * Iterating through Keys
         */

        printSubSection("Iterating using keySet()");

        for (Integer key : studentMap4.keySet()) {

            System.out.println(key);

        }

        /*
         * Accessing values using keys
         */

        printSubSection("Key and Value using keySet()");

        for (Integer key : studentMap4.keySet()) {

            System.out.println(
                    key +
                            " -> " +
                            studentMap4.get(key)
            );

        }

        /*
         * Note:
         * Every iteration performs
         * an additional get() lookup.
         */

        /*
         * =====================================================================
         * Method : values()
         * =====================================================================
         *
         * Purpose
         * --------------------------------------------------------------
         * Returns a Collection containing
         * all values stored in the HashMap.
         *
         * Return Type
         * --------------------------------------------------------------
         * Collection<V>
         *
         * Duplicate values are allowed.
         */

        printSection("values()");

        System.out.println("Values");

        System.out.println(studentMap4.values());

        /*
         * Iterating through values
         */

        printSubSection("Iterating using values()");

        for (String value : studentMap4.values()) {

            System.out.println(value);

        }

        /*
         * =====================================================================
         * Method : entrySet()
         * =====================================================================
         *
         * Purpose
         * --------------------------------------------------------------
         * Returns a Set containing
         * all key-value pairs.
         *
         * Return Type
         * --------------------------------------------------------------
         * Set<Map.Entry<K,V>>
         *
         * Recommended method
         * for iterating through HashMap.
         */

        printSection("entrySet()");

        System.out.println(studentMap4.entrySet());

        /*
         * Iterating using entrySet()
         */

        printSubSection("Iterating using entrySet()");

        for (Map.Entry<Integer, String> entry
                : studentMap4.entrySet()) {

            System.out.println(
                    entry.getKey() +
                            " -> " +
                            entry.getValue()
            );

        }

        /*
         * entrySet() provides direct access
         * to both key and value.
         *
         * No additional lookup is required.
         */

        /*
         * =====================================================================
         * keySet() vs entrySet()
         * =====================================================================
         */

        printSection("keySet() vs entrySet()");

        System.out.println("Using keySet()");

        for (Integer key : studentMap4.keySet()) {

            System.out.println(
                    key +
                            " -> " +
                            studentMap4.get(key)
            );

        }

        System.out.println();

        System.out.println("Using entrySet()");

        for (Map.Entry<Integer, String> entry
                : studentMap.entrySet()) {

            System.out.println(
                    entry.getKey() +
                            " -> " +
                            entry.getValue()
            );

        }

        /*
         * Why entrySet() is preferred?
         *
         * keySet()
         * -----------------------------
         * Key
         * ↓
         * get(key)
         * ↓
         * Value
         *
         * Additional lookup required.
         *
         * entrySet()
         * -----------------------------
         * Key + Value together.
         *
         * Faster and more efficient.
         */

        /*
         * =====================================================================
         * Demonstrating View Behaviour
         * =====================================================================
         */

        printSection("View Behaviour");

        System.out.println("Original Map");

        System.out.println(studentMap4);

        System.out.println();

        System.out.println("Key View");

        System.out.println(studentMap4.keySet());

        /*
         * Add new mapping
         */

        studentMap4.put(105, "Rahul");

        System.out.println();

        System.out.println("After Adding 105");

        System.out.println(studentMap4.keySet());

        /*
         * Notice:
         * keySet() is automatically updated.
         */

        /*
         * =====================================================================
         * Removing using keySet()
         * =====================================================================
         *
         * Since keySet() is backed by the map,
         * removing a key from keySet()
         * also removes the mapping.
         */

        printSection("Removing using keySet()");

        System.out.println("Before");

        System.out.println(studentMap4);

        studentMap4.keySet().remove(105);

        System.out.println();

        System.out.println("After Removing Key 105");

        System.out.println(studentMap4);

        /*
         * =====================================================================
         * Removing using entrySet()
         * =====================================================================
         */

        printSection("Removing using entrySet()");

        HashMap<Integer, String> demoMap2 =
                new HashMap<>();

        demoMap2.put(1, "Java");
        demoMap2.put(2, "Python");
        demoMap2.put(3, "C++");

        System.out.println("Before");

        System.out.println(demoMap2);

        Iterator<Map.Entry<Integer, String>> iterator =
                demoMap2.entrySet().iterator();

        while (iterator.hasNext()) {

            Map.Entry<Integer, String> entry =
                    iterator.next();

            if (entry.getKey() == 2) {

                iterator.remove();

            }

        }

        System.out.println();

        System.out.println("After");

        System.out.println(demoMap2);

        /*
         * =====================================================================
         * Summary
         * =====================================================================
         */

        printSection("Collection Views Summary");

        System.out.println("keySet()");

        System.out.println("Returns : Set of Keys");

        System.out.println();

        System.out.println("values()");

        System.out.println("Returns : Collection of Values");

        System.out.println();

        System.out.println("entrySet()");

        System.out.println("Returns : Set of Key-Value Pairs");

        System.out.println();

        System.out.println("Recommended for Iteration");

        System.out.println("✔ entrySet()");



        /*
         * =====================================================================
         *                      HashMap Traversal Techniques
         * =====================================================================
         *
         * Techniques Covered
         * --------------------------------------------------------------
         * 1. Enhanced for loop
         * 2. Iterator
         * 3. forEach()
         * 4. Lambda Expression
         * 5. Method Reference
         * 6. Spliterator
         *
         * =====================================================================
         */

        HashMap<Integer, String> studentMap5 = new HashMap<>();

        studentMap5.put(101, "Aman");
        studentMap5.put(102, "Riya");
        studentMap5.put(103, "Kabir");
        studentMap5.put(104, "Neha");

        printSection("Initial HashMap");

        System.out.println(studentMap5);

        /*
         * =====================================================================
         * Traversal 1 : Enhanced For Loop
         * =====================================================================
         *
         * Recommended when:
         * Read-only iteration is required.
         */

        printSection("Enhanced For Loop");

        for (Map.Entry<Integer, String> entry : studentMap5.entrySet()) {

            System.out.println(
                    entry.getKey() +
                            " -> " +
                            entry.getValue()
            );

        }

        /*
         * =====================================================================
         * Traversal 2 : Iterator
         * =====================================================================
         *
         * Recommended when:
         * Elements need to be removed safely
         * during iteration.
         */

        printSection("Iterator");

        Iterator<Map.Entry<Integer, String>> iterator2 =
                studentMap5.entrySet().iterator();

        while (iterator2.hasNext()) {

            Map.Entry<Integer, String> entry =
                    iterator2.next();

            System.out.println(
                    entry.getKey() +
                            " -> " +
                            entry.getValue()
            );

        }

        /*
         * =====================================================================
         * Iterator Removal
         * =====================================================================
         */

        printSubSection("Iterator Remove");

        HashMap<Integer, String> iteratorMap =
                new HashMap<>(studentMap5);

        Iterator<Map.Entry<Integer, String>> removeIterator =
                iteratorMap.entrySet().iterator();

        while (removeIterator.hasNext()) {

            Map.Entry<Integer, String> entry =
                    removeIterator.next();

            if (entry.getKey() == 102) {

                removeIterator.remove();

            }

        }

        System.out.println(iteratorMap);

        /*
         * Iterator is the safest way
         * to remove elements while iterating.
         */

        /*
         * =====================================================================
         * Traversal 3 : forEach()
         * =====================================================================
         *
         * Introduced in Java 8.
         *
         * Recommended for
         * clean and readable code.
         */

        printSection("forEach()");

        studentMap5.forEach(

                (key, value) ->

                        System.out.println(
                                key +
                                        " -> " +
                                        value
                        )

        );

        /*
         * =====================================================================
         * Traversal 4 : Lambda Expression
         * =====================================================================
         */

        printSection("Lambda Expression");

        studentMap5.forEach(

                (id, name) ->

                        System.out.println(
                                "Roll No : "
                                        + id +
                                        " Name : "
                                        + name
                        )

        );

        /*
         * =====================================================================
         * Traversal 5 : Method Reference
         * =====================================================================
         */

        printSection("Method Reference");

        studentMap5.entrySet()

                .forEach(System.out::println);

        /*
         * Output
         *
         * 101=Aman
         * 102=Riya
         * ...
         */

        /*
         * =====================================================================
         * Traversal 6 : Spliterator
         * =====================================================================
         *
         * Spliterator was introduced
         * in Java 8.
         *
         * It supports sequential as well
         * as parallel traversal.
         */

        printSection("Spliterator");

        Spliterator<Map.Entry<Integer, String>> spliterator =
                studentMap5.entrySet().spliterator();

        spliterator.forEachRemaining(

                entry ->

                        System.out.println(
                                entry.getKey()
                                        + " -> "
                                        + entry.getValue()
                        )

        );

        /*
         * =====================================================================
         * Spliterator Characteristics
         * =====================================================================
         */

        printSubSection("Spliterator Characteristics");

        Spliterator<Map.Entry<Integer, String>> split =
                studentMap5.entrySet().spliterator();

        System.out.println(
                "Estimated Size : "
                        + split.estimateSize()
        );

        System.out.println(
                "Characteristics : "
                        + split.characteristics()
        );

        /*
         * =====================================================================
         * Traversal Comparison
         * =====================================================================
         */

        printSection("Traversal Comparison");

        System.out.println();

        System.out.println("Enhanced For");

        System.out.println("✔ Simple");

        System.out.println("✔ Readable");

        System.out.println();

        System.out.println("Iterator");

        System.out.println("✔ Safe Removal");

        System.out.println();

        System.out.println("forEach()");

        System.out.println("✔ Java 8");

        System.out.println("✔ Cleaner Code");

        System.out.println();

        System.out.println("Method Reference");

        System.out.println("✔ Shortest Syntax");

        System.out.println();

        System.out.println("Spliterator");

        System.out.println("✔ Parallel Processing");

        /*
         * =====================================================================
         * Best Practices
         * =====================================================================
         */

        printSection("Best Practices");

        System.out.println(
                "✔ Prefer entrySet() for traversal."
        );

        System.out.println(
                "✔ Use Iterator when removing entries."
        );

        System.out.println(
                "✔ Use forEach() for modern Java code."
        );

        System.out.println(
                "✔ Use Method Reference for simple printing."
        );

        System.out.println(
                "✔ Use Spliterator for advanced or parallel processing."
        );

        /*
         * =====================================================================
         * Traversal Summary
         * =====================================================================
         */

        printSection("Traversal Summary");

        System.out.println(
                "Enhanced For  -> Simple Iteration"
        );

        System.out.println(
                "Iterator      -> Safe Removal"
        );

        System.out.println(
                "forEach()     -> Modern Java"
        );

        System.out.println(
                "Method Ref    -> Concise Syntax"
        );

        System.out.println(
                "Spliterator   -> Parallel Traversal"
        );




        /*
         * =====================================================================
         *                     Java 8 Map Methods
         * =====================================================================
         *
         * Methods Covered
         * --------------------------------------------------------------
         * replaceAll()
         * compute()
         * computeIfAbsent()
         * computeIfPresent()
         * merge()
         *
         * Introduced in Java 8
         *
         * =====================================================================
         */

        HashMap<Integer, Integer> marksMap = new HashMap<>();

        marksMap.put(101, 80);
        marksMap.put(102, 90);
        marksMap.put(103, 75);

        printSection("Initial HashMap");

        System.out.println(marksMap);

        /*
         * =====================================================================
         * Method : replaceAll()
         * =====================================================================
         *
         * Purpose
         * --------------------------------------------------------------
         * Replaces every value using the given function.
         *
         * Time Complexity
         * --------------------------------------------------------------
         * O(n)
         */

        printSection("replaceAll()");

        System.out.println("Before");

        System.out.println(marksMap);

        /*
         * Add 5 bonus marks to every student.
         */

        marksMap.replaceAll(

                (rollNo, markss) -> markss + 5

        );

        System.out.println();

        System.out.println("After");

        System.out.println(marksMap);

        /*
         * Output
         *
         * {101=85,102=95,103=80}
         */

        /*
         * =====================================================================
         * Method : compute()
         * =====================================================================
         *
         * Purpose
         * --------------------------------------------------------------
         * Computes a new value for the given key.
         *
         * If the key is absent,
         * the function receives null.
         */

        printSection("compute()");

        HashMap<String, Integer> salaryMap =
                new HashMap<>();

        salaryMap.put("Aman", 40000);

        System.out.println("Before");

        System.out.println(salaryMap);

        salaryMap.compute(

                "Aman",

                (name, salary) -> salary + 5000

        );

        System.out.println();

        System.out.println("After Salary Increment");

        System.out.println(salaryMap);

        /*
         * Creating a new key
         */

        salaryMap.compute(

                "Rahul",

                (name, salary) ->

                        salary == null ? 30000 : salary

        );

        System.out.println();

        System.out.println(salaryMap);

        /*
         * =====================================================================
         * Method : computeIfAbsent()
         * =====================================================================
         *
         * Purpose
         * --------------------------------------------------------------
         * Computes a value only if
         * the key is absent.
         */

        printSection("computeIfAbsent()");

        HashMap<String, Integer> employeeMap3 =
                new HashMap<>();

        employeeMap3.put("Aman", 100);

        System.out.println("Before");

        System.out.println(employeeMap3);

        employeeMap3.computeIfAbsent(

                "Riya",

                name -> 200

        );

        employeeMap3.computeIfAbsent(

                "Aman",

                name -> 500

        );

        System.out.println();

        System.out.println("After");

        System.out.println(employeeMap3);

        /*
         * Aman remains unchanged.
         *
         * Riya is inserted.
         */

        /*
         * =====================================================================
         * Method : computeIfPresent()
         * =====================================================================
         *
         * Purpose
         * --------------------------------------------------------------
         * Computes a new value only if
         * the key already exists.
         */

        printSection("computeIfPresent()");

        System.out.println("Before");

        System.out.println(employeeMap3);

        employeeMap3.computeIfPresent(

                "Aman",

                (key, value) -> value + 50

        );

        employeeMap3.computeIfPresent(

                "Kabir",

                (key, value) -> value + 50

        );

        System.out.println();

        System.out.println("After");

        System.out.println(employeeMap3);

        /*
         * Aman updated.
         *
         * Kabir ignored because
         * key does not exist.
         */

        /*
         * =====================================================================
         * Method : merge()
         * =====================================================================
         *
         * Purpose
         * --------------------------------------------------------------
         * Merges an existing value
         * with a new value.
         *
         * If key does not exist,
         * inserts the new value.
         */

        printSection("merge()");

        HashMap<String, Integer> scoreMap =
                new HashMap<>();

        scoreMap.put("Java", 50);

        System.out.println("Before");

        System.out.println(scoreMap);

        /*
         * Existing key
         */

        scoreMap.merge(

                "Java",

                10,

                Integer::sum

        );

        /*
         * New key
         */

        scoreMap.merge(

                "Python",

                30,

                Integer::sum

        );

        System.out.println();

        System.out.println("After");

        System.out.println(scoreMap);

        /*
         * Output
         *
         * Java = 60
         *
         * Python = 30
         */

        /*
         * =====================================================================
         * Practical Example
         * =====================================================================
         *
         * Frequency Counter
         */

        printSection("Frequency Counter using merge()");

        HashMap<String, Integer> frequency =
                new HashMap<>();

        String[] fruits = {

                "Apple",

                "Banana",

                "Apple",

                "Orange",

                "Banana",

                "Apple"

        };

        for (String fruit : fruits) {

            frequency.merge(

                    fruit,

                    1,

                    Integer::sum

            );

        }

        System.out.println(frequency);

        /*
         * Output
         *
         * Apple = 3
         * Banana = 2
         * Orange = 1
         */

        /*
         * =====================================================================
         * Java 8 Methods Comparison
         * =====================================================================
         */

        printSection("Comparison");

        System.out.println("replaceAll()");

        System.out.println("Updates every value.");

        System.out.println();

        System.out.println("compute()");

        System.out.println("Always executes.");

        System.out.println();

        System.out.println("computeIfAbsent()");

        System.out.println("Executes only if key is absent.");

        System.out.println();

        System.out.println("computeIfPresent()");

        System.out.println("Executes only if key exists.");

        System.out.println();

        System.out.println("merge()");

        System.out.println("Combines old and new values.");

        /*
         * =====================================================================
         * Best Practices
         * =====================================================================
         */

        printSection("Best Practices");

        System.out.println(
                "✔ Use computeIfAbsent() for lazy initialization."
        );

        System.out.println(
                "✔ Use computeIfPresent() for conditional updates."
        );

        System.out.println(
                "✔ Use merge() for counters and frequency maps."
        );

        System.out.println(
                "✔ Use replaceAll() for bulk value updates."
        );

        /*
         * =====================================================================
         * Summary
         * =====================================================================
         */

        printSection("Java 8 Methods Summary");

        System.out.println("replaceAll()        -> Update all values");

        System.out.println("compute()           -> Always compute");

        System.out.println("computeIfAbsent()   -> Insert if missing");

        System.out.println("computeIfPresent()  -> Update if present");

        System.out.println("merge()             -> Combine values");


        /*
         * =====================================================================
         *                      Object Methods
         * =====================================================================
         *
         * Methods Covered
         * --------------------------------------------------------------
         * equals()
         * hashCode()
         * clone()
         * toString()
         *
         * =====================================================================
         */

        HashMap<Integer, String> map6 = new HashMap<>();

        map6.put(101, "Aman");
        map6.put(102, "Riya");
        map6.put(103, "Kabir");

        printSection("Initial HashMap");

        System.out.println(map6);

        /*
         * =====================================================================
         * Method : equals(Object obj)
         * =====================================================================
         *
         * Purpose
         * --------------------------------------------------------------
         * Compares two HashMaps.
         *
         * Returns true only if:
         *
         * ✔ Same keys
         * ✔ Same values
         * ✔ Same mappings
         *
         * Order does NOT matter.
         *
         * Time Complexity
         * --------------------------------------------------------------
         * O(n)
         */

        printSection("equals()");

        HashMap<Integer, String> map7 = new HashMap<>();

        map7.put(103, "Kabir");
        map7.put(102, "Riya");
        map7.put(101, "Aman");

        System.out.println("Map 6");

        System.out.println(map6);

        System.out.println();

        System.out.println("Map 7");

        System.out.println(map7);

        System.out.println();

        System.out.println("Equal : " + map6.equals(map7));

        /*
         * Even though insertion order is different,
         * equals() returns true because
         * mappings are identical.
         */

        /*
         * =====================================================================
         * Method : hashCode()
         * =====================================================================
         *
         * Purpose
         * --------------------------------------------------------------
         * Returns the hash code of the entire HashMap.
         *
         * Equal maps produce
         * equal hash codes.
         */

        printSection("hashCode()");

        System.out.println("Map6 HashCode");

        System.out.println(map6.hashCode());

        System.out.println();

        System.out.println("Map7 HashCode");

        System.out.println(map7.hashCode());

        /*
         * =====================================================================
         * Method : clone()
         * =====================================================================
         *
         * Purpose
         * --------------------------------------------------------------
         * Creates a shallow copy
         * of the HashMap.
         *
         * Return Type
         * --------------------------------------------------------------
         * Object
         *
         * Note:
         * clone() returns Object,
         * so type casting is required.
         */

        printSection("clone()");

        @SuppressWarnings("unchecked")
        HashMap<Integer, String> clonedMap =
                (HashMap<Integer, String>) map6.clone();

        System.out.println("Original");

        System.out.println(map6);

        System.out.println();

        System.out.println("Clone");

        System.out.println(clonedMap);

        /*
         * Modifying clone
         */

        clonedMap.put(104, "Neha");

        System.out.println();

        System.out.println("Original After Clone Modified");

        System.out.println(map6);

        System.out.println();

        System.out.println("Modified Clone");

        System.out.println(clonedMap);

        /*
         * Original map remains unchanged.
         *
         * Note:
         * clone() creates a shallow copy.
         *
         * Keys and values themselves
         * are NOT cloned.
         */

        /*
         * =====================================================================
         * Method : toString()
         * =====================================================================
         *
         * Purpose
         * --------------------------------------------------------------
         * Returns the String representation
         * of the HashMap.
         */

        printSection("toString()");

        String mapString = map6.toString();

        System.out.println(mapString);

        /*
         * Output
         *
         * {101=Aman,102=Riya,103=Kabir}
         *
         * Order is not guaranteed.
         */

        /*
         * =====================================================================
         * Demonstration
         * =====================================================================
         */

        printSection("Object Method Demonstration");

        System.out.println("equals()");

        System.out.println(map6.equals(map7));

        System.out.println();

        System.out.println("hashCode()");

        System.out.println(map6.hashCode());

        System.out.println();

        System.out.println("clone()");

        System.out.println(clonedMap);

        System.out.println();

        System.out.println("toString()");

        System.out.println(map6);

        /*
         * =====================================================================
         * Object Methods Summary
         * =====================================================================
         */

        printSection("Object Methods Summary");

        System.out.println("equals()");

        System.out.println("Compares mappings.");

        System.out.println();

        System.out.println("hashCode()");

        System.out.println("Returns map hash code.");

        System.out.println();

        System.out.println("clone()");

        System.out.println("Creates shallow copy.");

        System.out.println();

        System.out.println("toString()");

        System.out.println("Returns String representation.");

        /*
         * =====================================================================
         * HashMap Implementation Completed
         * =====================================================================
         */

        printSection("HashMap Implementation Completed");

        System.out.println("Constructors");

        System.out.println("✔ Demonstrated");

        System.out.println();

        System.out.println("Basic Methods");

        System.out.println("✔ Demonstrated");

        System.out.println();

        System.out.println("Update Methods");

        System.out.println("✔ Demonstrated");

        System.out.println();

        System.out.println("Search Methods");

        System.out.println("✔ Demonstrated");

        System.out.println();

        System.out.println("Collection Views");

        System.out.println("✔ Demonstrated");

        System.out.println();

        System.out.println("Traversal");

        System.out.println("✔ Demonstrated");

        System.out.println();

        System.out.println("Java 8 Methods");

        System.out.println("✔ Demonstrated");

        System.out.println();

        System.out.println("Object Methods");

        System.out.println("✔ Demonstrated");

        System.out.println();

        System.out.println(
                "HashMap Implementation Completed Successfully."
        );

    }
}