package F_Map.IdentityHashMap;

import java.util.*;

public class Implementation {

    public static void main(String[] args) {

        /*
         * ==========================================================
         *         IdentityHashMap vs HashMap Comparison
         * ==========================================================
         */

        // ---------------------------------------------------------
        // HashMap uses equals() and hashCode()
        // ---------------------------------------------------------

        HashMap<String, Integer> hashMap = new HashMap<>();

        String key1 = new String("Java");
        String key2 = new String("Java");

        hashMap.put(key1, 1);
        hashMap.put(key2, 2);    // Same content -> replaces value

        System.out.println("HashMap (uses equals())");
        System.out.println("Size : " + hashMap.size());
        System.out.println("Value: " + hashMap.get("Java"));

        /*
         * key1.equals(key2) is true
         * Therefore, HashMap treats them as the same key.
         *
         * Size = 1
         * Value = 2 (replaced)
         */


        // ---------------------------------------------------------
        // IdentityHashMap uses == (reference equality)
        // ---------------------------------------------------------

        IdentityHashMap<String, Integer> identityMap = new IdentityHashMap<>();

        String key3 = new String("Java");
        String key4 = new String("Java");

        identityMap.put(key3, 1);
        identityMap.put(key4, 2);    // Different reference -> new entry

        System.out.println("\nIdentityHashMap (uses ==)");
        System.out.println("Size : " + identityMap.size());
        System.out.println("Map  : " + identityMap);

        /*
         * key3 == key4 is false
         * Therefore, IdentityHashMap treats them as different keys.
         *
         * Size = 2
         * Both entries are stored.
         */


        // ---------------------------------------------------------
        // Multiple Null Keys
        // ---------------------------------------------------------

        System.out.println("\nMultiple Null Keys");

        IdentityHashMap<String, Integer> nullMap = new IdentityHashMap<>();

        // In IdentityHashMap, null == null is true
        // But each null reference is treated as the same key
        // Actually, only one null key is allowed because
        // all null references are equal with ==

        nullMap.put(null, 1);
        nullMap.put(null, 2);    // Replaces because null == null

        System.out.println("Null Map Size : " + nullMap.size());
        System.out.println("Null Map      : " + nullMap);


        /*
         * ==========================================================
         *                     Constructors
         * ==========================================================
         */


        // ---------------------------------------------------------
        // IdentityHashMap()
        // ---------------------------------------------------------

        IdentityHashMap<Integer, String> map1 = new IdentityHashMap<>();

        map1.put(10, "Ten");
        map1.put(20, "Twenty");

        System.out.println("\nIdentityHashMap()");
        System.out.println(map1);


        // ---------------------------------------------------------
        // IdentityHashMap(int expectedMaxSize)
        // ---------------------------------------------------------

        IdentityHashMap<Integer, String> map2 = new IdentityHashMap<>(100);

        map2.put(100, "Hundred");
        map2.put(200, "Two Hundred");

        System.out.println("\nIdentityHashMap(int expectedMaxSize)");
        System.out.println(map2);


        // ---------------------------------------------------------
        // IdentityHashMap(Map)
        // ---------------------------------------------------------

        Map<Integer, String> source = new HashMap<>();

        source.put(10, "Ten");
        source.put(20, "Twenty");

        IdentityHashMap<Integer, String> map3 = new IdentityHashMap<>(source);

        System.out.println("\nIdentityHashMap(Map)");
        System.out.println(map3);


        /*
         * ==========================================================
         *              IdentityHashMap Characteristics
         * ==========================================================
         */

        System.out.println("\nIdentityHashMap Characteristics");

        System.out.println("- Uses reference equality (==) for keys");
        System.out.println("- Uses System.identityHashCode()");
        System.out.println("- Not synchronized");
        System.out.println("- Rarely used in general applications");
        System.out.println("- Useful for serialization and object graphs");


        /*
         * ==========================================================
         *                    Interview Notes
         * ==========================================================
         */

        /*
         * 1. IdentityHashMap uses == instead of equals().
         *
         * 2. IdentityHashMap uses System.identityHashCode().
         *
         * 3. Allows one null key (null == null is true).
         *
         * 4. Not synchronized.
         *
         * 5. Useful when reference equality is required.
         */

        System.out.println("\nIdentityHashMap Implementation Completed.");
    }
}
