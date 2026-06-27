package F_Map.EnumMap;

import java.util.*;

public class Implementation {

    public static void main(String[] args) {

        /*
         * ==========================================================
         *         Basic EnumMap Implementation
         * ==========================================================
         */

        // Define an enum for demonstration
        // (In real code, define this enum outside the class)

        // ---------------------------------------------------------
        // EnumMap with Enum Class Constructor
        // ---------------------------------------------------------

        EnumMap<Day, String> schedule = new EnumMap<>(Day.class);

        schedule.put(Day.MONDAY, "Working Day");
        schedule.put(Day.TUESDAY, "Working Day");
        schedule.put(Day.WEDNESDAY, "Working Day");
        schedule.put(Day.THURSDAY, "Working Day");
        schedule.put(Day.FRIDAY, "Working Day");
        schedule.put(Day.SATURDAY, "Weekend");
        schedule.put(Day.SUNDAY, "Weekend");

        System.out.println("EnumMap Schedule");
        System.out.println(schedule);

        /*
         * Note:
         *
         * Entries are displayed in NATURAL ENUM ORDER,
         * not insertion order.
         *
         * SUNDAY, MONDAY, TUESDAY, WEDNESDAY, THURSDAY, FRIDAY, SATURDAY
         */


        // ---------------------------------------------------------
        // get() and put()
        // ---------------------------------------------------------

        System.out.println("\nget()");

        System.out.println("Monday    : " + schedule.get(Day.MONDAY));
        System.out.println("Sunday    : " + schedule.get(Day.SUNDAY));
        System.out.println("Wednesday : " + schedule.get(Day.WEDNESDAY));


        // ---------------------------------------------------------
        // containsKey() and containsValue()
        // ---------------------------------------------------------

        System.out.println("\ncontainsKey() and containsValue()");

        System.out.println("Contains MONDAY : " + schedule.containsKey(Day.MONDAY));
        System.out.println("Contains 'Weekend' : " + schedule.containsValue("Weekend"));


        // ---------------------------------------------------------
        // Null Key NOT Allowed
        // ---------------------------------------------------------

        System.out.println("\nNull Key");
        System.out.println("EnumMap does NOT allow null keys.");
        // schedule.put(null, "Null Day");    // NullPointerException


        // ---------------------------------------------------------
        // Null Values Allowed
        // ---------------------------------------------------------

        System.out.println("\nNull Values");

        schedule.put(Day.FRIDAY, null);
        System.out.println(schedule);


        // ---------------------------------------------------------
        // Traversal
        // ---------------------------------------------------------

        System.out.println("\nTraversal");

        for (Map.Entry<Day, String> entry : schedule.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }


        // ---------------------------------------------------------
        // EnumMap(Map) Constructor
        // ---------------------------------------------------------

        EnumMap<Day, String> anotherSchedule = new EnumMap<>(schedule);

        System.out.println("\nEnumMap(EnumMap)");
        System.out.println(anotherSchedule);


        // ---------------------------------------------------------
        // EnumMap from another Map
        // ---------------------------------------------------------

        Map<Day, String> source = new HashMap<>();

        source.put(Day.MONDAY, "Work");
        source.put(Day.TUESDAY, "Work");
        source.put(Day.WEDNESDAY, "Work");

        EnumMap<Day, String> fromMap = new EnumMap<>(source);

        System.out.println("\nEnumMap(Map)");
        System.out.println(fromMap);


        /*
         * ==========================================================
         *              EnumMap Characteristics
         * ==========================================================
         */

        System.out.println("\nEnumMap Characteristics");

        System.out.println("- Keys must be enum constants");
        System.out.println("- Internally uses an array");
        System.out.println("- Very fast operations: O(1)");
        System.out.println("- Memory efficient");
        System.out.println("- Maintains natural enum order");
        System.out.println("- Does NOT allow null keys");
        System.out.println("- Allows null values");


        /*
         * ==========================================================
         *                    Interview Notes
         * ==========================================================
         */

        /*
         * 1. EnumMap is optimized for enum keys.
         *
         * 2. Internally uses an array indexed by enum ordinal.
         *
         * 3. All operations are O(1).
         *
         * 4. Maintains natural enum order.
         *
         * 5. More efficient than HashMap for enum keys.
         *
         * 6. Does NOT allow null keys.
         */

        System.out.println("\nEnumMap Implementation Completed.");
    }
}


/*
 * ==========================================================
 *                  Enum Definition
 * ==========================================================
 */

enum Day {
    SUNDAY, MONDAY, TUESDAY, WEDNESDAY, THURSDAY, FRIDAY, SATURDAY
}
