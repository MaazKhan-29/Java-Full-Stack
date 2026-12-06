import java.lang.management.*;
import java.util.*;

/**
 * ProfilingAndMonitoringDemo.java
 * Demonstrates programmatic access to JVM monitoring data.
 * (Equivalent to what JVisualVM/JConsole show)
 */
public class ProfilingAndMonitoringDemo {

    public static void main(String[] args) throws InterruptedException {
        System.out.println("╔════════════════════════════════════════════════════════════╗");
        System.out.println("║      Profiling & Monitoring — Programmatic Access          ║");
        System.out.println("╚════════════════════════════════════════════════════════════╝\n");

        // 1. Memory Pools
        printMemoryPools();

        // 2. GC Information
        printGCInfo();

        // 3. Thread Information
        printThreadInfo();

        // 4. Compilation Info
        printCompilationInfo();

        // 5. Class Loading
        printClassLoadingInfo();

        // 6. Simulate some activity for monitoring
        System.out.println("\n🔄 Simulating workload for monitoring...");
        simulateWorkload();
    }

    private static void printMemoryPools() {
        System.out.println("📦 MEMORY POOLS");
        System.out.println("────────────────────────────────────────────");

        List<MemoryPoolMXBean> pools = ManagementFactory.getMemoryPoolMXBeans();
        for (MemoryPoolMXBean pool : pools) {
            MemoryUsage usage = pool.getUsage();
            System.out.println("   Pool: " + pool.getName());
            System.out.println("      Type     : " + pool.getType());
            System.out.println("      Used     : " + formatBytes(usage.getUsed()));
            System.out.println("      Committed: " + formatBytes(usage.getCommitted()));
            System.out.println("      Max      : " + formatBytes(usage.getMax()));
            System.out.println();
        }
    }

    private static void printGCInfo() {
        System.out.println("🗑️  GARBAGE COLLECTORS");
        System.out.println("────────────────────────────────────────────");

        List<GarbageCollectorMXBean> gcBeans = ManagementFactory.getGarbageCollectorMXBeans();
        for (GarbageCollectorMXBean gc : gcBeans) {
            System.out.println("   Name       : " + gc.getName());
            System.out.println("   Collections: " + gc.getCollectionCount());
            System.out.println("   Total Time : " + gc.getCollectionTime() + " ms");
            System.out.println("   Memory Pools: " + String.join(", ", gc.getMemoryPoolNames()));
            System.out.println();
        }
    }

    private static void printThreadInfo() {
        System.out.println("🧵 THREADS");
        System.out.println("────────────────────────────────────────────");

        ThreadMXBean threadMXBean = ManagementFactory.getThreadMXBean();
        System.out.println("   Thread Count     : " + threadMXBean.getThreadCount());
        System.out.println("   Peak Thread Count: " + threadMXBean.getPeakThreadCount());
        System.out.println("   Daemon Threads   : " + threadMXBean.getDaemonThreadCount());
        System.out.println("   Total Started    : " + threadMXBean.getTotalStartedThreadCount());

        // Check for deadlocks
        long[] deadlockedIds = threadMXBean.findDeadlockedThreads();
        if (deadlockedIds != null && deadlockedIds.length > 0) {
            System.out.println("   ⚠️  DEADLOCK DETECTED! Threads: " + Arrays.toString(deadlockedIds));
        } else {
            System.out.println("   ✅ No deadlocks detected");
        }
        System.out.println();
    }

    private static void printCompilationInfo() {
        System.out.println("⚡ JIT COMPILATION");
        System.out.println("────────────────────────────────────────────");

        CompilationMXBean compilation = ManagementFactory.getCompilationMXBean();
        System.out.println("   JIT Compiler : " + compilation.getName());
        System.out.println("   Total Compile Time: " + compilation.getTotalCompilationTime() + " ms");
        System.out.println();
    }

    private static void printClassLoadingInfo() {
        System.out.println("📚 CLASS LOADING");
        System.out.println("────────────────────────────────────────────");

        ClassLoadingMXBean classLoading = ManagementFactory.getClassLoadingMXBean();
        System.out.println("   Loaded Classes   : " + classLoading.getLoadedClassCount());
        System.out.println("   Total Loaded     : " + classLoading.getTotalLoadedClassCount());
        System.out.println("   Unloaded Classes : " + classLoading.getUnloadedClassCount());
        System.out.println();
    }

    private static void simulateWorkload() throws InterruptedException {
        List<byte[]> memoryHog = new ArrayList<>();

        for (int i = 0; i < 5; i++) {
            // Allocate some memory
            memoryHog.add(new byte[1024 * 1024 * 2]); // 2MB

            // Create some threads
            Thread t = new Thread(() -> {
                try {
                    Thread.sleep(2000);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }, "Worker-" + i);
            t.start();

            System.out.println("   Iteration " + (i + 1) + ": Allocated 2MB, started thread " + t.getName());
            Thread.sleep(500);
        }

        System.out.println();
        System.out.println("   ✅ Workload simulation complete!");
        System.out.println("   Run this with JVisualVM or jconsole to see live metrics.");
        System.out.println();
        System.out.println("   Try these commands while this app is running:");
        System.out.println("      jcmd <pid> VM.version");
        System.out.println("      jstat -gc <pid> 1000");
        System.out.println("      jmap -histo <pid>");
        System.out.println("      jstack <pid>");
    }

    private static String formatBytes(long bytes) {
        if (bytes < 0 || bytes < 1024) return bytes + " B";
        int exp = (int) (Math.log(bytes) / Math.log(1024));
        char unit = "KMGTPE".charAt(exp - 1);
        return String.format("%.2f %sB", bytes / Math.pow(1024, exp), unit);
    }
}
