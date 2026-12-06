import java.util.ArrayList;
import java.util.List;

/**
 * HeapMemoryDemo.java
 * Demonstrates object allocation in heap and promotion behavior.
 * Run with: -Xms32m -Xmx32m -Xmn16m -XX:+PrintGCDetails
 */
public class HeapMemoryDemo {

    // Each byte array is ~1MB
    private static final int OBJECT_SIZE = 1024 * 1024; // 1 MB

    public static void main(String[] args) throws InterruptedException {
        System.out.println("╔════════════════════════════════════════════════════════════╗");
        System.out.println("║              Heap Memory — Allocation Demo                 ║");
        System.out.println("╚════════════════════════════════════════════════════════════╝\n");

        Runtime runtime = Runtime.getRuntime();

        // Show initial heap state
        printHeapInfo("Initial State", runtime);

        // Phase 1: Allocate objects in Eden
        System.out.println("\n📦 Phase 1: Allocating 5 objects (~5MB) in Eden...");
        List<byte[]> objects = new ArrayList<>();
        for (int i = 0; i < 5; i++) {
            objects.add(new byte[OBJECT_SIZE]);
            System.out.println("   Created object " + (i + 1));
        }
        printHeapInfo("After 5 allocations", runtime);

        // Phase 2: Allocate more to trigger Minor GC
        System.out.println("\n📦 Phase 2: Allocating 15 more objects to pressure Eden...");
        for (int i = 0; i < 15; i++) {
            objects.add(new byte[OBJECT_SIZE]);
            System.out.println("   Created object " + (i + 6));
        }
        printHeapInfo("After 20 allocations", runtime);

        // Phase 3: Clear references to allow GC
        System.out.println("\n🗑️  Phase 3: Clearing half the references...");
        for (int i = 0; i < objects.size() / 2; i++) {
            objects.set(i, null);
        }
        System.gc(); // Hint to GC (may be ignored)
        Thread.sleep(500);
        printHeapInfo("After clearing references + System.gc()", runtime);

        // Phase 4: Large object allocation (may go directly to Old Gen)
        System.out.println("\n📦 Phase 4: Allocating a large object (8MB)...");
        byte[] largeObject = new byte[8 * OBJECT_SIZE];
        printHeapInfo("After large object allocation", runtime);

        // Phase 5: Create memory pressure
        System.out.println("\n📦 Phase 5: Creating more objects to trigger promotion...");
        List<byte[]> longLived = new ArrayList<>();
        for (int i = 0; i < 10; i++) {
            longLived.add(new byte[OBJECT_SIZE]);
            // Keep references alive across GC cycles
            System.gc();
            Thread.sleep(100);
        }
        printHeapInfo("After creating long-lived objects", runtime);

        System.out.println("\n✅ Demo complete!");
    }

    private static void printHeapInfo(String label, Runtime runtime) {
        long total = runtime.totalMemory();
        long free = runtime.freeMemory();
        long used = total - free;
        long max = runtime.maxMemory();

        System.out.println("\n📊 [" + label + "]");
        System.out.println("   Total Memory : " + formatBytes(total));
        System.out.println("   Free Memory  : " + formatBytes(free));
        System.out.println("   Used Memory  : " + formatBytes(used));
        System.out.println("   Max Memory   : " + formatBytes(max));
    }

    private static String formatBytes(long bytes) {
        if (bytes < 1024) return bytes + " B";
        int exp = (int) (Math.log(bytes) / Math.log(1024));
        char unit = "KMGTPE".charAt(exp - 1);
        return String.format("%.2f %sB", bytes / Math.pow(1024, exp), unit);
    }
}
