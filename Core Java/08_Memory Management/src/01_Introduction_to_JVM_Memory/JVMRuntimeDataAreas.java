import java.lang.management.ManagementFactory;
import java.lang.management.MemoryMXBean;
import java.lang.management.MemoryUsage;

/**
 * JVMRuntimeDataAreas.java
 * Demonstrates inspecting JVM memory areas at runtime.
 */
public class JVMRuntimeDataAreas {

    public static void main(String[] args) {
        System.out.println("╔════════════════════════════════════════════════════════════╗");
        System.out.println("║        JVM Runtime Data Areas — Inspection Demo            ║");
        System.out.println("╚════════════════════════════════════════════════════════════╝\n");

        // 1. Heap Memory Info
        MemoryMXBean memoryMXBean = ManagementFactory.getMemoryMXBean();
        MemoryUsage heapUsage = memoryMXBean.getHeapMemoryUsage();

        System.out.println("📦 HEAP MEMORY:");
        System.out.println("   Initial : " + formatBytes(heapUsage.getInit()));
        System.out.println("   Used    : " + formatBytes(heapUsage.getUsed()));
        System.out.println("   Committed: " + formatBytes(heapUsage.getCommitted()));
        System.out.println("   Max     : " + formatBytes(heapUsage.getMax()));
        System.out.println();

        // 2. Non-Heap Memory (Metaspace + Code Cache + etc.)
        MemoryUsage nonHeapUsage = memoryMXBean.getNonHeapMemoryUsage();
        System.out.println("📁 NON-HEAP MEMORY (Metaspace, Code Cache, etc.):");
        System.out.println("   Initial : " + formatBytes(nonHeapUsage.getInit()));
        System.out.println("   Used    : " + formatBytes(nonHeapUsage.getUsed()));
        System.out.println("   Committed: " + formatBytes(nonHeapUsage.getCommitted()));
        System.out.println("   Max     : " + formatBytes(nonHeapUsage.getMax()));
        System.out.println();

        // 3. Runtime Info
        Runtime runtime = Runtime.getRuntime();
        System.out.println("⚙️  RUNTIME INFO:");
        System.out.println("   Available Processors: " + runtime.availableProcessors());
        System.out.println("   Free Memory         : " + formatBytes(runtime.freeMemory()));
        System.out.println("   Total Memory        : " + formatBytes(runtime.totalMemory()));
        System.out.println("   Max Memory          : " + formatBytes(runtime.maxMemory()));
        System.out.println();

        // 4. Stack Trace to show Stack Frames
        System.out.println("🥞 STACK TRACE (shows stack frames):");
        methodA();

        // 5. Thread Info
        System.out.println();
        System.out.println("🧵 THREAD INFO:");
        Thread currentThread = Thread.currentThread();
        System.out.println("   Thread Name : " + currentThread.getName());
        System.out.println("   Thread ID   : " + currentThread.getId());
        System.out.println("   Stack Depth : " + currentThread.getStackTrace().length);
    }

    private static void methodA() {
        methodB();
    }

    private static void methodB() {
        methodC();
    }

    private static void methodC() {
        StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
        for (int i = 0; i < stackTrace.length; i++) {
            System.out.println("   Frame [" + i + "]: " + stackTrace[i]);
        }
    }

    private static String formatBytes(long bytes) {
        if (bytes < 1024) return bytes + " B";
        int exp = (int) (Math.log(bytes) / Math.log(1024));
        char unit = "KMGTPE".charAt(exp - 1);
        return String.format("%.2f %sB", bytes / Math.pow(1024, exp), unit);
    }
}
