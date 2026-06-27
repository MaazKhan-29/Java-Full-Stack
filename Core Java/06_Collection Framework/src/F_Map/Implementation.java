package F_Map;

import java.util.*;

public class Implementation {

    public static void main(String[] args) {

        // =====================================================
        // Map Interface Methods Demonstration
        // =====================================================

        Map<String, Integer> map = new HashMap<>();

        // put()
        // Inserts or updates a key-value pair.

        System.out.println("put()");

        map.put("Alice", 25);
        map.put("Bob", 30);
        map.put("Charlie", 35);
        map.put("Diana", 40);

        System.out.println("Map : " + map);

        // Duplicate key -> updates the value
        map.put("Alice", 26);

        System.out.println("After updating Alice : " + map);

        // get()
        // Returns the value associated with the given key.

        System.out.println("\nget()");

        System.out.println("Alice's Age : " + map.get("Alice"));
        System.out.println("Bob's Age   : " + map.get("Bob"));
        System.out.println("Unknown Key : " + map.get("Unknown"));

        // containsKey()
        // Checks if the given key exists.

        System.out.println("\ncontainsKey()");

        System.out.println("Contains 'Alice' : " + map.containsKey("Alice"));
        System.out.println("Contains 'Eve'   : " + map.containsKey("Eve"));

        // containsValue()
        // Checks if the given value exists.

        System.out.println("\ncontainsValue()");

        System.out.println("Contains Value 30 : " + map.containsValue(30));
        System.out.println("Contains Value 99 : " + map.containsValue(99));

        // size()
        // Returns the number of key-value pairs.

        System.out.println("\nsize()");

        System.out.println("Size : " + map.size());

        // isEmpty()
        // Checks if the map is empty.

        System.out.println("\nisEmpty()");

        System.out.println("Is Empty : " + map.isEmpty());

        // remove()
        // Removes the key-value pair for the given key.

        System.out.println("\nremove()");

        System.out.println("Before remove : " + map);

        map.remove("Diana");

        System.out.println("After remove('Diana') : " + map);

        // keySet()
        // Returns a Set of all keys.

        System.out.println("\nkeySet()");

        Set<String> keys = map.keySet();

        System.out.println("Keys : " + keys);

        // values()
        // Returns a Collection of all values.

        System.out.println("\nvalues()");

        Collection<Integer> values = map.values();

        System.out.println("Values : " + values);

        // entrySet()
        // Returns a Set of all key-value pairs.

        System.out.println("\nentrySet()");

        for (Map.Entry<String, Integer> entry : map.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }

        // putIfAbsent()
        // Inserts only if the key is not already present.

        System.out.println("\nputIfAbsent()");

        map.putIfAbsent("Bob", 99);      // Will not update (Bob exists)
        map.putIfAbsent("Eve", 22);        // Will insert (Eve does not exist)

        System.out.println("Map : " + map);

        // replace()
        // Replaces the value for a given key.

        System.out.println("\nreplace()");

        map.replace("Charlie", 36);

        System.out.println("After replace('Charlie', 36) : " + map);

        // getOrDefault()
        // Returns the value or a default if the key is not found.

        System.out.println("\ngetOrDefault()");

        System.out.println("Age of Frank (or default 0) : " + map.getOrDefault("Frank", 0));
        System.out.println("Age of Alice (or default 0) : " + map.getOrDefault("Alice", 0));

        // clear()
        // Removes all key-value pairs.

        System.out.println("\nclear()");

        Map<String, Integer> tempMap = new HashMap<>(map);

        System.out.println("Before clear : " + tempMap);

        tempMap.clear();

        System.out.println("After clear  : " + tempMap);

        // =====================================================
        // Java 8+ Methods
        // =====================================================

        // forEach()
        // Performs an action for each entry.

        System.out.println("\nforEach()");

        map.forEach((key, value) -> System.out.println(key + " = " + value));

        // compute()
        // Computes a new value for the given key.

        System.out.println("\ncompute()");

        Map<String, Integer> computeMap = new HashMap<>(map);

        computeMap.compute("Alice", (k, v) -> v == null ? 1 : v + 1);

        System.out.println("After compute : " + computeMap);

        // computeIfAbsent()
        // Computes a value only if the key is absent.

        System.out.println("\ncomputeIfAbsent()");

        computeMap.computeIfAbsent("Grace", k -> 28);

        System.out.println("After computeIfAbsent : " + computeMap);

        // computeIfPresent()
        // Computes a new value only if the key is present.

        System.out.println("\ncomputeIfPresent()");

        computeMap.computeIfPresent("Alice", (k, v) -> v + 5);

        System.out.println("After computeIfPresent : " + computeMap);

        // merge()
        // Merges the existing value with a new value.

        System.out.println("\nmerge()");

        Map<String, Integer> mergeMap = new HashMap<>();

        mergeMap.put("Alice", 10);

        mergeMap.merge("Alice", 5, Integer::sum);
        mergeMap.merge("Bob", 20, Integer::sum);

        System.out.println("After merge : " + mergeMap);

        // =====================================================
        // Ways to Traverse a Map
        // =====================================================

        Map<String, Integer> traverseMap = new HashMap<>();

        traverseMap.put("One", 1);
        traverseMap.put("Two", 2);
        traverseMap.put("Three", 3);

        System.out.println("\nTraversal Map : " + traverseMap);

        // =====================================================
        // Enhanced For Loop with Entry Set
        // =====================================================

        System.out.println("\nUsing Enhanced For Loop (Entry Set)");

        for (Map.Entry<String, Integer> entry : traverseMap.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }

        // =====================================================
        // Enhanced For Loop with Key Set
        // =====================================================

        System.out.println("\nUsing Enhanced For Loop (Key Set)");

        for (String key : traverseMap.keySet()) {
            System.out.println(key + " -> " + traverseMap.get(key));
        }

        // =====================================================
        // Iterator on Entry Set
        // =====================================================

        System.out.println("\nUsing Iterator on Entry Set");

        Iterator<Map.Entry<String, Integer>> iterator = traverseMap.entrySet().iterator();

        while (iterator.hasNext()) {
            Map.Entry<String, Integer> entry = iterator.next();
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }

        // =====================================================
        // forEach() with Lambda
        // =====================================================

        System.out.println("\nUsing forEach() with Lambda");

        traverseMap.forEach((key, value) -> System.out.println(key + " -> " + value));

        // =====================================================
        // Stream
        // =====================================================

        System.out.println("\nUsing Stream");

        traverseMap.entrySet().stream().forEach(entry ->
                System.out.println(entry.getKey() + " -> " + entry.getValue()));

        // =====================================================
        // Map.of() and Map.copyOf() (Java 9+)
        // =====================================================

        // Map.of()
        // Creates an immutable Map.

        System.out.println("\nMap.of()");

        Map<String, Integer> immutableMap = Map.of(
                "A", 1,
                "B", 2,
                "C", 3
        );

        System.out.println("Immutable Map : " + immutableMap);

        // immutableMap.put("D", 4);      // UnsupportedOperationException

        // Map.copyOf()
        // Creates an immutable copy of another Map.

        System.out.println("\nMap.copyOf()");

        Map<String, Integer> copy = Map.copyOf(traverseMap);

        System.out.println("Original : " + traverseMap);
        System.out.println("Copy     : " + copy);

        // copy.put("Four", 4);           // UnsupportedOperationException

        // =====================================================
        // Custom Object as Value
        // =====================================================

        Map<Integer, Student> studentMap = new HashMap<>();

        studentMap.put(1, new Student("Alice", 20));
        studentMap.put(2, new Student("Bob", 21));
        studentMap.put(3, new Student("Charlie", 22));

        System.out.println("\nCustom Object as Value");

        studentMap.forEach((id, student) ->
                System.out.println("ID: " + id + ", " + student));

        // =====================================================
        // Map Characteristics Summary
        // =====================================================

        System.out.println("\nMap Characteristics Summary");

        System.out.println("- Stores key-value pairs");
        System.out.println("- Keys are unique");
        System.out.println("- Values can be duplicated");
        System.out.println("- Does NOT extend Collection");
        System.out.println("- Fast key-based lookup");

        // =====================================================
        // Interview Notes
        // =====================================================

        /*
         * 1. Map does NOT extend Collection.
         *
         * 2. Keys are unique; values can be duplicated.
         *
         * 3. HashMap allows one null key and multiple null values.
         *
         * 4. HashMap uses hashCode() and equals() for key comparison.
         *
         * 5. TreeMap does NOT allow null keys.
         *
         * 6. Hashtable is legacy and synchronized.
         *
         * 7. ConcurrentHashMap is preferred for thread safety.
         *
         * 8. Default HashMap capacity is 16, load factor is 0.75.
         *
         * 9. entrySet() provides the most efficient way to traverse.
         *
         * 10. Map.of() and Map.copyOf() create immutable maps.
         */

        System.out.println("\nMap Implementation Completed.");
    }
}

/*
 * =====================================================
 * Custom Class
 * =====================================================
 */

class Student {

    String name;
    int age;

    Student(String name, int age) {
        this.name = name;
        this.age = age;
    }

    @Override
    public String toString() {
        return "Student{" +
                "name='" + name + '\'' +
                ", age=" + age +
                '}';
    }
}
