import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;

/**
 * MetaspaceAndStringPoolDemo.java
 * Demonstrates String Pool behavior and Metaspace growth.
 */
public class MetaspaceAndStringPoolDemo {

    public static void main(String[] args) throws Exception {
        System.out.println("╔════════════════════════════════════════════════════════════╗");
        System.out.println("║       Method Area, Metaspace & String Pool Demo            ║");
        System.out.println("╚════════════════════════════════════════════════════════════╝\n");

        // PART 1: String Pool Demonstration
        demonstrateStringPool();

        // PART 2: Static Variables live in Method Area / Metaspace
        demonstrateStaticVariables();

        // PART 3: Class Metadata
        demonstrateClassMetadata();

        // PART 4: Metaspace Growth (simulated with class loading)
        demonstrateMetaspaceGrowth();
    }

    private static void demonstrateStringPool() {
        System.out.println("🔤 PART 1: String Pool (String Interning)");
        System.out.println("────────────────────────────────────────────");

        // Literal — goes to String Pool
        String s1 = "hello";
        String s2 = "hello";

        // new String() — heap object, NOT in pool
        String s3 = new String("hello");

        // intern() — adds to pool (or returns existing)
        String s4 = s3.intern();

        System.out.println("   s1 = \"hello\" (literal)");
        System.out.println("   s2 = \"hello\" (literal)");
        System.out.println("   s3 = new String(\"hello\")");
        System.out.println("   s4 = s3.intern()");
        System.out.println();
        System.out.println("   s1 == s2 → " + (s1 == s2) + "  ✅ Same pool reference");
        System.out.println("   s1 == s3 → " + (s1 == s3) + "  ❌ Different objects");
        System.out.println("   s1 == s4 → " + (s1 == s4) + "  ✅ Interned to pool");
        System.out.println("   s1.equals(s3) → " + s1.equals(s3) + "  ✅ Equal values");
        System.out.println();

        // Demonstrate String Pool with many strings
        System.out.println("   Creating 10000 unique strings...");
        List<String> strings = new ArrayList<>();
        for (int i = 0; i < 10000; i++) {
            strings.add("String_" + i);
        }
        System.out.println("   All string literals are interned automatically.");
        System.out.println();
    }

    private static void demonstrateStaticVariables() {
        System.out.println("📦 PART 2: Static Variables (Stored in Method Area)");
        System.out.println("────────────────────────────────────────────");

        System.out.println("   StaticCounter.count = " + StaticCounter.count);
        StaticCounter.increment();
        StaticCounter.increment();
        StaticCounter.increment();
        System.out.println("   After 3 increments: StaticCounter.count = " + StaticCounter.count);
        System.out.println("   Static variables are shared across all instances.");
        System.out.println();
    }

    private static void demonstrateClassMetadata() {
        System.out.println("📋 PART 3: Class Metadata Inspection");
        System.out.println("────────────────────────────────────────────");

        Class<?> clazz = Person.class;

        System.out.println("   Class Name        : " + clazz.getName());
        System.out.println("   Superclass        : " + clazz.getSuperclass().getName());
        System.out.println("   Package           : " + clazz.getPackage().getName());
        System.out.println("   Is Interface      : " + clazz.isInterface());
        System.out.println("   Is Enum           : " + clazz.isEnum());
        System.out.println();

        System.out.println("   Declared Methods:");
        Method[] methods = clazz.getDeclaredMethods();
        for (Method m : methods) {
            System.out.println("      → " + m.getName() + "() — " + m.getReturnType().getSimpleName());
        }
        System.out.println();

        System.out.println("   All this metadata lives in the Method Area / Metaspace!");
        System.out.println();
    }

    private static void demonstrateMetaspaceGrowth() {
        System.out.println("📈 PART 4: Metaspace Growth (Class Loading Simulation)");
        System.out.println("────────────────────────────────────────────");

        Runtime runtime = Runtime.getRuntime();
        long usedBefore = runtime.totalMemory() - runtime.freeMemory();

        System.out.println("   Memory used before: " + formatBytes(usedBefore));
        System.out.println("   (Note: Real Metaspace is off-heap, not visible in Runtime metrics)");
        System.out.println();
        System.out.println("   Each loaded class consumes Metaspace for:");
        System.out.println("      • Class metadata");
        System.out.println("      • Method bytecode");
        System.out.println("      • Constant pool");
        System.out.println("      • Static fields");
        System.out.println();
        System.out.println("   Frameworks like Spring, Hibernate, CGLIB generate");
        System.out.println("   many proxy classes dynamically → Metaspace grows!");
        System.out.println();
        System.out.println("   To monitor real Metaspace usage, use:");
        System.out.println("      • jcmd <pid> VM.metaspace");
        System.out.println("      • JVisualVM → Monitor tab");
        System.out.println("      • -XX:+PrintGCDetails (shows Metaspace GC)");
    }

    private static String formatBytes(long bytes) {
        if (bytes < 1024) return bytes + " B";
        int exp = (int) (Math.log(bytes) / Math.log(1024));
        char unit = "KMGTPE".charAt(exp - 1);
        return String.format("%.2f %sB", bytes / Math.pow(1024, exp), unit);
    }

    // Static class for demonstrating static variables
    static class StaticCounter {
        static int count = 0;

        static void increment() {
            count++;
        }
    }

    // Class for metadata inspection
    static class Person {
        private String name;
        private int age;

        public Person(String name, int age) {
            this.name = name;
            this.age = age;
        }

        public String getName() { return name; }
        public int getAge() { return age; }
        public void setName(String name) { this.name = name; }
        public void setAge(int age) { this.age = age; }
    }
}
