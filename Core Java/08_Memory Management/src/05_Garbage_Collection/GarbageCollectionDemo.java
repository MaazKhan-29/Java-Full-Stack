import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

/**
 * GarbageCollectionDemo.java
 * Demonstrates object lifecycle, GC eligibility, and reference types.
 * Run with: -Xms16m -Xmx16m -XX:+PrintGCDetails
 */
public class GarbageCollectionDemo {

    private static final int OBJECT_SIZE = 1024 * 1024; // 1 MB

    public static void main(String[] args) throws InterruptedException {
        System.out.println("╔════════════════════════════════════════════════════════════╗");
        System.out.println("║           Garbage Collection — Deep Dive Demo              ║");
        System.out.println("╚════════════════════════════════════════════════════════════╝\n");

        // PART 1: Object Lifecycle & GC Eligibility
        demonstrateObjectLifecycle();

        // PART 2: Reference Types
        demonstrateReferenceTypes();

        // PART 3: GC Under Pressure
        demonstrateGCPressure();

        // PART 4: finalize() behavior (deprecated but still works)
        demonstrateFinalize();
    }

    private static void demonstrateObjectLifecycle() {
        System.out.println("🔄 PART 1: Object Lifecycle & GC Eligibility");
        System.out.println("────────────────────────────────────────────");

        // Object is reachable
        Object obj = new Object();
        System.out.println("   Object created and referenced: obj = new Object()");
        System.out.println("   → Object is REACHABLE (not eligible for GC)");

        // Nullify reference
        obj = null;
        System.out.println("   obj = null;");
        System.out.println("   → Object is now UNREACHABLE (eligible for GC)");
        System.out.println("   → GC will reclaim it on next cycle");
        System.out.println();

        // Island of isolation
        System.out.println("   Island of Isolation Example:");
        Node a = new Node("A");
        Node b = new Node("B");
        a.next = b;
        b.next = a;
        System.out.println("   a → b → a (circular reference)");
        a = null;
        b = null;
        System.out.println("   a = null; b = null;");
        System.out.println("   → Both objects eligible for GC despite circular reference!");
        System.out.println("   → GC uses reachability from roots, not reference counting");
        System.out.println();
    }

    private static void demonstrateReferenceTypes() {
        System.out.println("🔗 PART 2: Reference Types");
        System.out.println("────────────────────────────────────────────");

        // Strong Reference (default)
        Object strongRef = new Object();
        System.out.println("   Strong Reference: Object strongRef = new Object()");
        System.out.println("   → Object kept alive as long as reference exists");
        System.out.println("   → Never collected while reachable");
        System.out.println();

        // Weak Reference
        Object target = new Object();
        WeakReference<Object> weakRef = new WeakReference<>(target);
        System.out.println("   WeakReference: new WeakReference<>(target)");
        System.out.println("   → Object collected at next GC if only weak refs exist");
        System.out.println("   weakRef.get() before null: " + (weakRef.get() != null ? "present" : "null"));

        target = null;
        System.gc();
        System.out.println("   target = null; System.gc();");
        System.out.println("   weakRef.get() after GC: " + (weakRef.get() != null ? "present" : "null"));
        System.out.println("   → WeakReference is perfect for caches!");
        System.out.println();
    }

    private static void demonstrateGCPressure() throws InterruptedException {
        System.out.println("💥 PART 3: GC Under Memory Pressure");
        System.out.println("────────────────────────────────────────────");

        Runtime runtime = Runtime.getRuntime();
        List<byte[]> objects = new ArrayList<>();

        System.out.println("   Allocating objects until GC is triggered...");
        System.out.println("   (Watch for GC log output if -XX:+PrintGCDetails is set)");
        System.out.println();

        for (int i = 0; i < 20; i++) {
            long freeBefore = runtime.freeMemory();
            objects.add(new byte[OBJECT_SIZE]);
            long freeAfter = runtime.freeMemory();

            if (freeAfter > freeBefore) {
                System.out.println("   Object " + (i + 1) + ": GC likely ran! (free memory increased)");
                System.out.println("      Free before: " + formatBytes(freeBefore));
                System.out.println("      Free after : " + formatBytes(freeAfter));
            }
        }

        System.out.println();
        System.out.println("   Total objects created: " + objects.size());
        System.out.println("   Memory pressure forces JVM to run GC cycles.");
        System.out.println();
    }

    private static void demonstrateFinalize() throws InterruptedException {
        System.out.println("⚠️  PART 4: finalize() Behavior (Deprecated since Java 9)");
        System.out.println("────────────────────────────────────────────");

        System.out.println("   Creating objects with finalize()...");
        for (int i = 0; i < 3; i++) {
            new FinalizableObject("Object-" + i);
        }

        System.out.println("   Dereferencing all objects...");
        System.gc();
        Thread.sleep(1000); // Give GC time to run

        System.out.println();
        System.out.println("   ⚠️  Note: finalize() is unpredictable and slow.");
        System.out.println("   ✅ Use try-with-resources or Cleaner instead!");
    }

    private static String formatBytes(long bytes) {
        if (bytes < 1024) return bytes + " B";
        int exp = (int) (Math.log(bytes) / Math.log(1024));
        char unit = "KMGTPE".charAt(exp - 1);
        return String.format("%.2f %sB", bytes / Math.pow(1024, exp), unit);
    }

    static class Node {
        String name;
        Node next;

        Node(String name) {
            this.name = name;
        }
    }

    static class FinalizableObject {
        private String name;

        FinalizableObject(String name) {
            this.name = name;
        }

        @Override
        protected void finalize() throws Throwable {
            System.out.println("   finalize() called for: " + name);
            super.finalize();
        }
    }
}
