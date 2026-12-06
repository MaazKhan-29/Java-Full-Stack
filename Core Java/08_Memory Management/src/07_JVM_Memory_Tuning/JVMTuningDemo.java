import java.lang.management.GarbageCollectorMXBean;
import java.lang.management.ManagementFactory;
import java.util.List;

/**
 * JVMTuningDemo.java
 * Inspects current JVM tuning parameters and GC configuration.
 */
public class JVMTuningDemo {

    public static void main(String[] args) {
        System.out.println("╔════════════════════════════════════════════════════════════╗");
        System.out.println("║           JVM Memory Tuning — Inspection Demo              ║");
        System.out.println("╚════════════════════════════════════════════════════════════╝\n");

        // 1. Heap Configuration
        printHeapConfig();

        // 2. GC Collectors
        printGCCollectors();

        // 3. System Properties
        printSystemProperties();

        // 4. Tuning Recommendations
        printRecommendations();
    }

    private static void printHeapConfig() {
        System.out.println("📦 HEAP CONFIGURATION");
        System.out.println("────────────────────────────────────────────");

        Runtime runtime = Runtime.getRuntime();

        long maxMemory = runtime.maxMemory();
        long totalMemory = runtime.totalMemory();
        long freeMemory = runtime.freeMemory();
        long usedMemory = totalMemory - freeMemory;

        System.out.println("   Max Heap Size (-Xmx)     : " + formatBytes(maxMemory));
        System.out.println("   Current Total Heap       : " + formatBytes(totalMemory));
        System.out.println("   Used Heap                : " + formatBytes(usedMemory));
        System.out.println("   Free Heap                : " + formatBytes(freeMemory));
        System.out.println();

        // Check if Xms == Xmx
        if (totalMemory == maxMemory) {
            System.out.println("   ✅ -Xms == -Xmx (optimal, no resizing overhead)");
        } else {
            System.out.println("   ⚠️  -Xms != -Xmx (heap will resize, causing GC pauses)");
        }
        System.out.println();
    }

    private static void printGCCollectors() {
        System.out.println("🗑️  GARBAGE COLLECTORS");
        System.out.println("────────────────────────────────────────────");

        List<GarbageCollectorMXBean> gcBeans = ManagementFactory.getGarbageCollectorMXBeans();
        for (GarbageCollectorMXBean gcBean : gcBeans) {
            System.out.println("   Collector: " + gcBean.getName());
            System.out.println("   Collections: " + gcBean.getCollectionCount());
            System.out.println("   Total Time : " + gcBean.getCollectionTime() + " ms");

            // Identify collector type
            String name = gcBean.getName();
            if (name.contains("G1")) {
                System.out.println("   Type       : G1 Garbage Collector");
            } else if (name.contains("Parallel")) {
                System.out.println("   Type       : Parallel Collector");
            } else if (name.contains("CMS")) {
                System.out.println("   Type       : CMS Collector (deprecated)");
            } else if (name.contains("ZGC")) {
                System.out.println("   Type       : Z Garbage Collector");
            } else if (name.contains("Shenandoah")) {
                System.out.println("   Type       : Shenandoah GC");
            } else if (name.contains("Serial")) {
                System.out.println("   Type       : Serial Collector");
            }
            System.out.println();
        }
    }

    private static void printSystemProperties() {
        System.out.println("⚙️  RELEVANT SYSTEM PROPERTIES");
        System.out.println("────────────────────────────────────────────");

        String[] keys = {
            "java.version",
            "java.vm.name",
            "java.vm.vendor",
            "os.name",
            "os.arch",
            "os.version",
            "java.class.path"
        };

        for (String key : keys) {
            String value = System.getProperty(key);
            if (value != null && value.length() > 60) {
                value = value.substring(0, 60) + "...";
            }
            System.out.println("   " + key + " = " + value);
        }
        System.out.println();
    }

    private static void printRecommendations() {
        System.out.println("💡 TUNING RECOMMENDATIONS");
        System.out.println("────────────────────────────────────────────");

        Runtime runtime = Runtime.getRuntime();
        long maxHeap = runtime.maxMemory();
        long maxHeapMB = maxHeap / (1024 * 1024);

        System.out.println("   Based on your current configuration:");
        System.out.println();

        if (maxHeapMB < 512) {
            System.out.println("   • Heap is very small (< 512MB). Consider increasing for production.");
        } else if (maxHeapMB > 32768) {
            System.out.println("   • Heap > 32GB. Compressed OOPs are disabled — pointers use 8 bytes.");
            System.out.println("   • Consider keeping heap ≤ 32GB unless you truly need more.");
        }

        System.out.println("   • Recommended flags for production:");
        System.out.println();
        System.out.println("     # G1 GC (balanced, good for most apps)");
        System.out.println("     java -Xms" + maxHeapMB + "m -Xmx" + maxHeapMB + "m \");
        System.out.println("          -XX:+UseG1GC \");
        System.out.println("          -XX:MaxGCPauseMillis=200 \");
        System.out.println("          -XX:+AlwaysPreTouch \");
        System.out.println("          -jar app.jar");
        System.out.println();

        System.out.println("     # ZGC (ultra-low latency, Java 15+)");
        System.out.println("     java -Xms" + maxHeapMB + "m -Xmx" + maxHeapMB + "m \");
        System.out.println("          -XX:+UseZGC \");
        System.out.println("          -XX:+ZGenerational \");
        System.out.println("          -jar app.jar");
        System.out.println();

        System.out.println("   • Always enable GC logging:");
        System.out.println("     -Xlog:gc*:file=gc.log:time,uptime:filecount=10,filesize=100m");
    }

    private static String formatBytes(long bytes) {
        if (bytes < 1024) return bytes + " B";
        int exp = (int) (Math.log(bytes) / Math.log(1024));
        char unit = "KMGTPE".charAt(exp - 1);
        return String.format("%.2f %sB", bytes / Math.pow(1024, exp), unit);
    }
}
