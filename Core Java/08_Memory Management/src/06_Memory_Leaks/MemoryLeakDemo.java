import java.lang.ref.SoftReference;
import java.lang.ref.WeakReference;
import java.util.*;

/**
 * MemoryLeakDemo.java
 * Demonstrates common memory leak patterns and their fixes.
 */
public class MemoryLeakDemo {

    public static void main(String[] args) throws InterruptedException {
        System.out.println("╔════════════════════════════════════════════════════════════╗");
        System.out.println("║           Memory Leaks — Patterns & Fixes Demo             ║");
        System.out.println("╚════════════════════════════════════════════════════════════╝\n");

        demonstrateStaticCollectionLeak();
        demonstrateWeakHashMapFix();
        demonstrateInnerClassLeak();
        demonstrateReferenceTypes();
        demonstrateThreadLocalRisk();
    }

    private static void demonstrateStaticCollectionLeak() {
        System.out.println("💥 PATTERN 1: Static Collection Leak");
        System.out.println("────────────────────────────────────────────");

        System.out.println("   ❌ BAD: static Map that grows forever");
        System.out.println("   private static Map<String, Object> cache = new HashMap<>();");
        System.out.println("   cache.put(key, value); // Never removed!");
        System.out.println();

        System.out.println("   ✅ FIX 1: Use WeakHashMap (auto-cleanup)");
        System.out.println("   ✅ FIX 2: Use bounded cache (Guava, Caffeine)");
        System.out.println("   ✅ FIX 3: Implement TTL / LRU eviction");
        System.out.println();
    }

    private static void demonstrateWeakHashMapFix() {
        System.out.println("🔧 FIX: WeakHashMap Auto-Cleanup");
        System.out.println("────────────────────────────────────────────");

        WeakHashMap<Object, String> weakMap = new WeakHashMap<>();

        Object key1 = new Object();
        Object key2 = new Object();
        weakMap.put(key1, "Value1");
        weakMap.put(key2, "Value2");

        System.out.println("   Map size before GC: " + weakMap.size());

        key1 = null; // Dereference key1
        System.gc();

        System.out.println("   Map size after GC (key1 dereferenced): " + weakMap.size());
        System.out.println("   → WeakHashMap removed entry automatically!");
        System.out.println();
    }

    private static void demonstrateInnerClassLeak() {
        System.out.println("💥 PATTERN 2: Inner Class Holding Outer Reference");
        System.out.println("────────────────────────────────────────────");

        System.out.println("   ❌ BAD: Non-static inner class");
        System.out.println("   public class Outer {");
        System.out.println("       private byte[] hugeData = new byte[100MB];");
        System.out.println("       public class Inner { } // Holds Outer.this!");
        System.out.println("   }");
        System.out.println();

        Outer outer = new Outer();
        Outer.Inner inner = outer.createInner();

        // Even if we null out 'outer', inner still holds reference!
        System.out.println("   Even if 'outer' is nulled, 'inner' keeps Outer alive!");
        System.out.println();

        System.out.println("   ✅ FIX: Use static nested class");
        System.out.println("   public static class Inner { } // No outer reference");
        System.out.println();
    }

    private static void demonstrateReferenceTypes() {
        System.out.println("🔗 Reference Types for Leak Prevention");
        System.out.println("────────────────────────────────────────────");

        // Strong Reference
        Object strong = new Object();
        System.out.println("   Strong Reference: Never collected while reachable");

        // Soft Reference (cache-friendly)
        SoftReference<byte[]> softRef = new SoftReference<>(new byte[1024 * 1024]);
        System.out.println("   SoftReference: Collected only when memory is low");
        System.out.println("   Ideal for: Image caches, computed data caches");

        // Weak Reference
        Object target = new Object();
        WeakReference<Object> weakRef = new WeakReference<>(target);
        System.out.println("   WeakReference: Collected at next GC cycle");
        System.out.println("   Ideal for: Listener lists, canonical mappings");

        target = null;
        System.gc();
        System.out.println("   After GC, weakRef.get() = " + weakRef.get());
        System.out.println();
    }

    private static void demonstrateThreadLocalRisk() {
        System.out.println("⚠️  PATTERN 3: ThreadLocal in Thread Pools");
        System.out.println("────────────────────────────────────────────");

        System.out.println("   ❌ BAD: ThreadLocal without remove()");
        System.out.println("   private static ThreadLocal<byte[]> buffer =");
        System.out.println("       ThreadLocal.withInitial(() -> new byte[10MB]);");
        System.out.println();
        System.out.println("   In a thread pool, threads are reused.");
        System.out.println("   ThreadLocal data persists across tasks!");
        System.out.println();

        System.out.println("   ✅ FIX: Always call remove()");
        System.out.println("   try {");
        System.out.println("       byte[] buf = buffer.get();");
        System.out.println("       // use buffer");
        System.out.println("   } finally {");
        System.out.println("       buffer.remove(); // CRITICAL!");
        System.out.println("   }");
        System.out.println();
    }

    // Demonstrates inner class leak
    static class Outer {
        private byte[] hugeData = new byte[1024 * 1024]; // 1MB

        // Non-static inner class holds reference to Outer
        public class Inner {
            public void doSomething() {
                System.out.println("   Inner can access Outer data");
            }
        }

        public Inner createInner() {
            return new Inner();
        }
    }
}
