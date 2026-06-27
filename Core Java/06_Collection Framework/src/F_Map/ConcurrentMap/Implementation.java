package F_Map.ConcurrentMap;

import java.util.*;
import java.util.concurrent.*;

public class Implementation {

    public static void main(String[] args) {

        /*
         * ==========================================================
         *         ConcurrentMap Methods Demonstration
         * ==========================================================
         */

        ConcurrentMap<String, Integer> map = new ConcurrentHashMap<>();

        map.put("Alice", 25);
        map.put("Bob", 30);
        map.put("Charlie", 35);

        System.out.println("ConcurrentMap");
        System.out.println(map);


        // ---------------------------------------------------------
        // putIfAbsent()
        // ---------------------------------------------------------

        System.out.println("\nputIfAbsent()");

        Integer aliceValue = map.putIfAbsent("Alice", 99);
        System.out.println("putIfAbsent('Alice', 99) : " + aliceValue);
        // Returns 25 because Alice already exists

        Integer dianaValue = map.putIfAbsent("Diana", 40);
        System.out.println("putIfAbsent('Diana', 40) : " + dianaValue);
        // Returns null because Diana was inserted

        System.out.println("Map : " + map);


        // ---------------------------------------------------------
        // remove(key, value)
        // ---------------------------------------------------------

        System.out.println("\nremove(key, value)");

        boolean removed1 = map.remove("Alice", 99);   // Alice=25, not 99
        System.out.println("remove('Alice', 99) : " + removed1);

        boolean removed2 = map.remove("Alice", 25);   // Alice=25
        System.out.println("remove('Alice', 25) : " + removed2);

        System.out.println("Map : " + map);


        // ---------------------------------------------------------
        // replace(key, value)
        // ---------------------------------------------------------

        System.out.println("\nreplace(key, value)");

        Integer oldValue = map.replace("Bob", 40);
        System.out.println("replace('Bob', 40) : Old Value = " + oldValue);

        System.out.println("Map : " + map);


        // ---------------------------------------------------------
        // replace(key, oldValue, newValue)
        // ---------------------------------------------------------

        System.out.println("\nreplace(key, oldValue, newValue)");

        boolean replaced1 = map.replace("Bob", 40, 50);   // Bob=40
        System.out.println("replace('Bob', 40, 50) : " + replaced1);

        boolean replaced2 = map.replace("Bob", 99, 60);   // Bob=50, not 99
        System.out.println("replace('Bob', 99, 60) : " + replaced2);

        System.out.println("Map : " + map);


        // ---------------------------------------------------------
        // compute()
        // ---------------------------------------------------------

        System.out.println("\ncompute()");

        map.compute("Charlie", (k, v) -> v == null ? 1 : v + 10);
        System.out.println("After compute('Charlie', v + 10) : " + map);


        // ---------------------------------------------------------
        // computeIfAbsent()
        // ---------------------------------------------------------

        System.out.println("\ncomputeIfAbsent()");

        map.computeIfAbsent("Eve", k -> 28);
        System.out.println("After computeIfAbsent('Eve', 28) : " + map);


        // ---------------------------------------------------------
        // computeIfPresent()
        // ---------------------------------------------------------

        System.out.println("\ncomputeIfPresent()");

        map.computeIfPresent("Frank", (k, v) -> v + 1);   // Frank does not exist
        System.out.println("After computeIfPresent('Frank') : " + map);

        map.computeIfPresent("Eve", (k, v) -> v + 2);
        System.out.println("After computeIfPresent('Eve', v + 2) : " + map);


        // ---------------------------------------------------------
        // merge()
        // ---------------------------------------------------------

        System.out.println("\nmerge()");

        map.merge("Eve", 5, Integer::sum);
        System.out.println("After merge('Eve', 5, sum) : " + map);

        map.merge("Grace", 100, Integer::sum);   // Grace does not exist
        System.out.println("After merge('Grace', 100, sum) : " + map);


        // ---------------------------------------------------------
        // Null Key and Null Values NOT Allowed
        // ---------------------------------------------------------

        System.out.println("\nNull Key and Null Values");
        System.out.println("ConcurrentMap does NOT allow null keys or null values.");

        // map.put(null, 10);        // NullPointerException
        // map.put("Key", null);     // NullPointerException


        // ---------------------------------------------------------
        // Thread Safety Demonstration
        // ---------------------------------------------------------

        System.out.println("\nThread Safety");

        System.out.println("ConcurrentMap is thread-safe.");
        System.out.println("Atomic operations eliminate race conditions.");
        System.out.println("Uses fine-grained locking for better performance.");


        /*
         * ==========================================================
         *              ConcurrentMap Characteristics
         * ==========================================================
         */

        System.out.println("\nConcurrentMap Characteristics");

        System.out.println("- Thread-safe without full locking");
        System.out.println("- Atomic compound operations");
        System.out.println("- No null keys or null values");
        System.out.println("- Better performance than Hashtable");
        System.out.println("- Fine-grained locking (segment or bucket level)");


        /*
         * ==========================================================
         *                    Interview Notes
         * ==========================================================
         */

        /*
         * 1. ConcurrentMap extends Map.
         *
         * 2. Implemented by ConcurrentHashMap.
         *
         * 3. Provides atomic operations:
         *    putIfAbsent()
         *    remove(key, value)
         *    replace(key, value)
         *    replace(key, oldValue, newValue)
         *    compute()
         *    computeIfAbsent()
         *    computeIfPresent()
         *    merge()
         *
         * 4. Does NOT allow null keys or null values.
         *
         * 5. Better concurrent performance than Hashtable.
         */

        System.out.println("\nConcurrentMap Implementation Completed.");
    }
}
