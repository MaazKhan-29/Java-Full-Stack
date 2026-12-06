# 06 — Memory Leaks

## 📖 Overview

A **memory leak** occurs when objects are no longer needed but remain referenced, preventing the Garbage Collector from reclaiming them. Over time, this causes heap memory to grow until `OutOfMemoryError` is thrown. In Java, leaks are caused by **unintentional object retention**, not by forgetting to free memory (as in C/C++).

---

## 🏗️ How Memory Leaks Happen

```
┌─────────────────────────────────────────────────────────────┐
│              MEMORY LEAK LIFECYCLE                           │
├─────────────────────────────────────────────────────────────┤
│                                                              │
│  1. Object created                                           │
│       ↓                                                      │
│  2. Object used for its intended purpose                     │
│       ↓                                                      │
│  3. Object no longer needed by application logic             │
│       ↓                                                      │
│  4. BUT: Some reference still points to it!                  │
│       ↓                                                      │
│  5. GC cannot reclaim it → Memory leak                       │
│       ↓                                                      │
│  6. Repeat → Heap grows → OutOfMemoryError                   │
│                                                              │
└─────────────────────────────────────────────────────────────┘
```

---

## 🔑 Common Causes of Memory Leaks

### 1. Static Collections
```java
public class Cache {
    // DANGER: Static map lives for the entire JVM lifetime!
    private static final Map<String, Object> cache = new HashMap<>();

    public void add(String key, Object value) {
        cache.put(key, value); // Never removed = leak!
    }
}
```
**Fix**: Use `WeakHashMap`, bounded caches (Guava Cache, Caffeine), or explicit cleanup.

### 2. Unremoved Listeners / Observers
```java
public class EventBus {
    private List<Listener> listeners = new ArrayList<>();

    public void register(Listener l) {
        listeners.add(l); // Forgot to unregister!
    }
}
```
**Fix**: Always unregister in `finally` blocks or use `WeakReference` listeners.

### 3. Inner Classes Holding Outer Class Reference
```java
public class Outer {
    private byte[] hugeData = new byte[1024 * 1024 * 100]; // 100MB

    public class Inner { } // Implicitly holds Outer.this reference!

    public Inner createInner() {
        return new Inner(); // Keeps hugeData alive!
    }
}
```
**Fix**: Use `static` nested classes when possible.

### 4. Unclosed Resources
```java
public void readFile(String path) {
    InputStream is = new FileInputStream(path);
    // Forgot to close! → Native memory leak + file descriptor leak
}
```
**Fix**: Use `try-with-resources`.

### 5. ThreadLocal Abuse
```java
public class BadThreadLocal {
    private static final ThreadLocal<byte[]> buffer =
        ThreadLocal.withInitial(() -> new byte[1024 * 1024 * 10]); // 10MB
}
```
**Fix**: Always call `threadLocal.remove()` when done, especially in thread pools.

### 6. String.intern() in Java 6
```java
// Java 6: String Pool in PermGen (fixed size)
String huge = new String(new char[1000000]).intern(); // Consumes PermGen!
```
**Fix**: Avoid interning large/dynamic strings; use deduplication libraries.

### 7. Custom ClassLoaders
```java
// Frameworks that create ClassLoaders per deployment
// Old ClassLoader + classes + static data = leak if not dereferenced
```
**Fix**: Ensure ClassLoaders are garbage collectible.

---

## 🔧 Reference Types for Leak Prevention

| Reference Type | GC Behavior | Use Case |
|----------------|-------------|----------|
| **Strong** | Never collected | Default, normal usage |
| **Soft** | Collected when memory low | Caches (survive GC, collected before OOM) |
| **Weak** | Collected at next GC | Listener lists, canonicalization |
| **Phantom** | Collected, but after finalize | Post-mortem cleanup, resource tracking |

```java
// SoftReference for cache
SoftReference<byte[]> cache = new SoftReference<>(new byte[1024 * 1024]);
byte[] data = cache.get(); // null if GC collected it

// WeakReference for listeners
WeakReference<MyListener> weakListener = new WeakReference<>(listener);
```

---

## 🛠️ Detection Tools

| Tool | Purpose |
|------|---------|
| **Heap Dump** (`jmap -dump`) | Snapshot of all objects in heap |
| **Eclipse MAT** | Analyze heap dumps, find leak suspects |
| **VisualVM** | Monitor heap growth over time |
| **YourKit / JProfiler** | Commercial profiling with leak detection |

---

## ⚡ Quick Facts

- **Memory leaks in Java** = unintentional object retention, not missing `free()`
- **Static fields** are the #1 cause of leaks (live for JVM lifetime)
- **ThreadLocal** in thread pools is dangerous (threads are reused)
- **Heap dumps** + **MAT** is the best way to find leaks
- **WeakHashMap** auto-removes entries when keys are no longer strongly referenced

---

## 🎯 Common Interview Questions

1. **Can Java have memory leaks?** — Yes, via unintentional object retention.
2. **How to find a memory leak?** — Heap dump → analyze dominator tree → find largest retained sizes.
3. **Difference between Soft and Weak references?** — Soft: collected when memory low; Weak: collected at next GC.
4. **Why is ThreadLocal dangerous?** — Threads in pools are reused; ThreadLocal values persist across tasks.
