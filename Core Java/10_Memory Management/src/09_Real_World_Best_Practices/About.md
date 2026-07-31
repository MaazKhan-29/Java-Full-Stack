# 09 — Real World Best Practices

## 📖 Overview

This section consolidates practical techniques to write memory-efficient Java code. These patterns reduce GC pressure, prevent leaks, and improve application performance in production environments.

---

## 🏗️ Best Practices Overview

```
┌─────────────────────────────────────────────────────────────┐
│              MEMORY-EFFICIENT CODING PATTERNS                │
├─────────────────────────────────────────────────────────────┤
│                                                              │
│  1. Object Pooling          → Reuse expensive objects        │
│  2. String Handling         → StringBuilder, intern wisely   │
│  3. Collection Sizing       → Pre-size to avoid resizing     │
│  4. Try-With-Resources      → Auto-close resources           │
│  5. Primitive Types         → Avoid boxed types in loops     │
│  6. Lazy Initialization     → Create only when needed        │
│  7. WeakHashMap             → Auto-cleanup caches            │
│  8. Off-Heap Memory         → Direct ByteBuffers             │
│  9. Streaming               → Process data without loading   │
│ 10. Final Fields            → Enable compiler optimizations  │
│                                                              │
└─────────────────────────────────────────────────────────────┘
```

---

## 🔑 Detailed Best Practices

### 1. Object Pooling

**When to use**: Expensive objects (database connections, thread pools, parsers, regex Patterns)

```java
// ❌ BAD: Creating new parser every time
public void parse(String xml) {
    DocumentBuilder builder = DocumentBuilderFactory.newInstance().newDocumentBuilder();
    // ... parse
}

// ✅ GOOD: Pool or reuse parsers
private static final ThreadLocal<DocumentBuilder> PARSER_POOL =
    ThreadLocal.withInitial(() -> {
        try {
            return DocumentBuilderFactory.newInstance().newDocumentBuilder();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    });

public void parse(String xml) {
    DocumentBuilder builder = PARSER_POOL.get();
    // ... parse
}
```

### 2. String Handling

```java
// ❌ BAD: String concatenation in loops
String result = "";
for (String s : list) {
    result += s + ","; // Creates new String each iteration!
}

// ✅ GOOD: Use StringBuilder
StringBuilder sb = new StringBuilder();
for (String s : list) {
    sb.append(s).append(",");
}
String result = sb.toString();

// ✅ GOOD: Pre-size StringBuilder if you know approximate size
StringBuilder sb = new StringBuilder(estimatedSize);
```

### 3. Collection Sizing

```java
// ❌ BAD: Default sizing causes multiple resize operations
List<String> list = new ArrayList<>(); // Default capacity = 10
for (int i = 0; i < 10000; i++) {
    list.add("item" + i); // Resizes at 10, 15, 22, 33, 50, 75...
}

// ✅ GOOD: Pre-size collections
List<String> list = new ArrayList<>(10000);
Map<String, String> map = new HashMap<>(expectedSize * 2); // Load factor = 0.75
Set<String> set = new HashSet<>(expectedSize);
```

### 4. Try-With-Resources

```java
// ❌ BAD: Manual resource management (easy to forget close())
BufferedReader br = new BufferedReader(new FileReader("file.txt"));
try {
    String line;
    while ((line = br.readLine()) != null) {
        process(line);
    }
} finally {
    br.close(); // What if this throws? Original exception lost!
}

// ✅ GOOD: try-with-resources (auto-close, suppressed exceptions)
try (BufferedReader br = new BufferedReader(new FileReader("file.txt"))) {
    String line;
    while ((line = br.readLine()) != null) {
        process(line);
    }
} // br.close() called automatically

// ✅ GOOD: Multiple resources
try (InputStream in = new FileInputStream("in.txt");
     OutputStream out = new FileOutputStream("out.txt")) {
    // ... copy data
}
```

### 5. Primitive Types vs Boxed Types

```java
// ❌ BAD: Autoboxing in tight loops
Long sum = 0L;
for (int i = 0; i < 1000000; i++) {
    sum += i; // Autoboxing: Long.valueOf(sum + i) — creates objects!
}

// ✅ GOOD: Use primitives
long sum = 0L;
for (int i = 0; i < 1000000; i++) {
    sum += i; // No objects created
}

// ❌ BAD: Map with boxed keys
Map<Integer, String> map = new HashMap<>();

// ✅ GOOD: Specialized primitive collections (Trove, Eclipse Collections, FastUtil)
TIntObjectMap<String> map = new TIntObjectHashMap<>(); // No boxing!
```

### 6. Lazy Initialization

```java
// ❌ BAD: Eager initialization (wastes memory if never used)
private final HeavyObject heavy = new HeavyObject();

// ✅ GOOD: Lazy initialization with double-checked locking
private volatile HeavyObject heavy;

public HeavyObject getHeavy() {
    if (heavy == null) {
        synchronized (this) {
            if (heavy == null) {
                heavy = new HeavyObject();
            }
        }
    }
    return heavy;
}

// ✅ GOOD: Java 8+ Holder idiom (no synchronization overhead)
private static class Holder {
    static final HeavyObject INSTANCE = new HeavyObject();
}
public HeavyObject getHeavy() {
    return Holder.INSTANCE;
}
```

### 7. Streaming Large Data

```java
// ❌ BAD: Loading entire file into memory
List<String> lines = Files.readAllLines(Paths.get("huge.log")); // OOM risk!

// ✅ GOOD: Stream processing
try (Stream<String> lines = Files.lines(Paths.get("huge.log"))) {
    lines.filter(line -> line.contains("ERROR"))
         .forEach(this::process);
} // Memory usage stays constant regardless of file size
```

### 8. Off-Heap Memory (Direct ByteBuffers)

```java
// ✅ GOOD: Direct buffer for I/O operations (avoids JVM heap copy)
ByteBuffer directBuffer = ByteBuffer.allocateDirect(1024 * 1024); // 1MB off-heap

// Use with NIO channels
FileChannel channel = new FileInputStream("file.dat").getChannel();
channel.read(directBuffer);

// ⚠️  Direct buffers are not GC-managed! Must call:
// ((DirectBuffer) directBuffer).cleaner().clean();
```

### 9. WeakHashMap for Caches

```java
// ✅ GOOD: Cache that auto-cleans when keys are no longer used
WeakHashMap<String, byte[]> imageCache = new WeakHashMap<>();

public byte[] getImage(String path) {
    return imageCache.computeIfAbsent(path, this::loadImage);
}
// When no other references to 'path' exist, entry is auto-removed
```

### 10. Final Fields

```java
// ✅ GOOD: final enables optimizations
public class Point {
    private final int x;
    private final int y;

    public Point(int x, int y) {
        this.x = x;
        this.y = y;
    }
    // JIT can inline, eliminate bounds checks, etc.
}
```

---

## ⚡ Quick Checklist

| Practice | Impact | Effort |
|----------|--------|--------|
| Use `StringBuilder` in loops | High | Low |
| Pre-size collections | Medium | Low |
| `try-with-resources` | High (prevents leaks) | Low |
| Primitives over boxed types | High in hot loops | Low |
| Object pooling | High for heavy objects | Medium |
| Streaming large files | Critical (prevents OOM) | Low |
| `WeakHashMap` for caches | Prevents leaks | Low |
| Lazy initialization | Reduces startup memory | Medium |
| Final fields | JIT optimizations | Low |
| Off-heap buffers | Reduces GC pressure | Medium |

---

## 🎯 Common Interview Questions

1. **String vs StringBuilder vs StringBuffer?** — String: immutable; StringBuilder: mutable, not thread-safe; StringBuffer: mutable, thread-safe (slower).
2. **Why pre-size ArrayList?** — Avoids array copy on resize; each resize copies all elements.
3. **When to use try-with-resources?** — Any time you acquire a resource that implements `AutoCloseable`.
4. **Difference between allocate() and allocateDirect()?** — `allocate()`: on-heap; `allocateDirect()`: off-heap, faster for I/O, not GC-managed.
