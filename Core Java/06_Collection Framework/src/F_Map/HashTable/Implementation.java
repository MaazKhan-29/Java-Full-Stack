package F_Map.HashTable;

import java.util.*;

public class Implementation {

    public static void main(String[] args) {

        /*
         * ==========================================================
         *           Methods Inherited from Map
         * ==========================================================
         */

        // All Map methods are available.

        // put(), get(), remove(), containsKey(), containsValue()
        // size(), isEmpty(), clear(), keySet(), values(), entrySet()


        /*
         * ==========================================================
         *         Basic Hashtable Implementation
         * ==========================================================
         */

        // ---------------------------------------------------------
        // Generics
        // ---------------------------------------------------------

        Hashtable<String, Integer> ages = new Hashtable<>();

        ages.put("Rudra", 25);
        ages.put("Haya", 30);
        ages.put("Arman", 28);
        ages.put("Diana", 35);

        System.out.println("Hashtable with Generics");
        System.out.println(ages);


        // ---------------------------------------------------------
        // Null Key and Null Values NOT Allowed
        // ---------------------------------------------------------

        /*
         * ages.put(null, 10);       // NullPointerException
         * ages.put("Key", null);    // NullPointerException
         */

        System.out.println("\nNull Key and Null Values");
        System.out.println("Hashtable does NOT allow null keys or null values.");


        // ---------------------------------------------------------
        // For Each Loop
        // ---------------------------------------------------------

        System.out.println("\nUsing For Each");

        for (Map.Entry<String, Integer> entry : ages.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }


        // ---------------------------------------------------------
        // Iterator
        // ---------------------------------------------------------

        System.out.println("\nUsing Iterator");

        Iterator<Map.Entry<String, Integer>> iterator = ages.entrySet().iterator();

        while (iterator.hasNext()) {
            Map.Entry<String, Integer> entry = iterator.next();
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }


        // ---------------------------------------------------------
        // Legacy Enumeration
        // ---------------------------------------------------------

        System.out.println("\nUsing Enumeration (Legacy)");

        Enumeration<String> keys = ages.keys();

        System.out.println("Keys:");
        while (keys.hasMoreElements()) {
            System.out.println(keys.nextElement());
        }

        Enumeration<Integer> values = ages.elements();

        System.out.println("Values:");
        while (values.hasMoreElements()) {
            System.out.println(values.nextElement());
        }


        /*
         * ==========================================================
         *                     Constructors
         * ==========================================================
         */


        // ---------------------------------------------------------
        // Hashtable()
        // ---------------------------------------------------------

        Hashtable<Integer, String> table1 = new Hashtable<>();

        table1.put(10, "Ten");
        table1.put(20, "Twenty");
        table1.put(30, "Thirty");

        System.out.println("\nHashtable()");
        System.out.println(table1);

        /*
         * Default Capacity  : 11
         * Default LoadFactor: 0.75
         */


        // ---------------------------------------------------------
        // Hashtable(int initialCapacity)
        // ---------------------------------------------------------

        Hashtable<Integer, String> table2 = new Hashtable<>(100);

        table2.put(100, "Hundred");
        table2.put(200, "Two Hundred");

        System.out.println("\nHashtable(int initialCapacity)");
        System.out.println(table2);


        // ---------------------------------------------------------
        // Hashtable(int initialCapacity, float loadFactor)
        // ---------------------------------------------------------

        Hashtable<Integer, String> table3 = new Hashtable<>(100, 0.75f);

        table3.put(1, "One");
        table3.put(2, "Two");

        System.out.println("\nHashtable(int, float)");
        System.out.println(table3);


        // ---------------------------------------------------------
        // Hashtable(Map)
        // ---------------------------------------------------------

        Map<Integer, String> source = new Hashtable<>();

        source.put(10, "Ten");
        source.put(20, "Twenty");
        source.put(30, "Thirty");

        Hashtable<Integer, String> table4 = new Hashtable<>(source);

        System.out.println("\nHashtable(Map)");

        System.out.println("Original Map : " + source);
        System.out.println("Copied Table : " + table4);


        // ---------------------------------------------------------
        // clone()
        // ---------------------------------------------------------

        System.out.println("\nclone()");

        @SuppressWarnings("unchecked")
        Hashtable<String, Integer> cloned = (Hashtable<String, Integer>) ages.clone();

        System.out.println("Original : " + ages);
        System.out.println("Cloned   : " + cloned);


        /*
         * ==========================================================
         *            Thread Safety Demonstration
         * ==========================================================
         */

        System.out.println("\nThread Safety");

        System.out.println("Hashtable is synchronized.");
        System.out.println("All public methods are thread-safe.");
        System.out.println("However, modern Java prefers ConcurrentHashMap.");


        /*
         * ==========================================================
         *              Hashtable Characteristics
         * ==========================================================
         */

        Hashtable<Integer, String> characteristics = new Hashtable<>();

        characteristics.put(30, "Thirty");
        characteristics.put(10, "Ten");
        characteristics.put(40, "Forty");
        characteristics.put(20, "Twenty");

        System.out.println("\nHashtable Characteristics");
        System.out.println(characteristics);

        /*
         * Characteristics
         *
         * ✔ Duplicate keys NOT allowed
         *
         * ✔ Null keys NOT allowed
         *
         * ✔ Null values NOT allowed
         *
         * ✔ Thread-safe (synchronized)
         *
         * ✔ Legacy class
         *
         * ✔ Slower than HashMap
         */


        /*
         * ==========================================================
         *                    Interview Notes
         * ==========================================================
         */

        /*
         * 1. Hashtable is a legacy class from Java 1.0.
         *
         * 2. All public methods are synchronized.
         *
         * 3. Does NOT allow null keys or null values.
         *
         * 4. Default capacity is 11 (not 16 like HashMap).
         *
         * 5. Modern Java prefers ConcurrentHashMap.
         *
         * 6. Average Complexity:
         *
         *    put()    O(1)
         *    get()    O(1)
         *    remove() O(1)
         *
         * 7. Slower than HashMap due to synchronization overhead.
         */

        System.out.println("\nHashtable Implementation Completed.");
    }
}
