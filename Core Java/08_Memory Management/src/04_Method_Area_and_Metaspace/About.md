# 04 — Method Area and Metaspace

## 📖 Overview

The **Method Area** stores class-level data: class structures, method and constructor code, static variables, runtime constant pool, and field data. In Java 8+, the Method Area is implemented as **Metaspace**, which uses native (off-heap) memory instead of the JVM heap.

---

## 🏗️ Evolution: PermGen → Metaspace

```
┌─────────────────────────────────────────────────────────────┐
│              JAVA 7 AND EARLIER (PermGen)                    │
├─────────────────────────────────────────────────────────────┤
│                                                              │
│  ┌─────────────────────────────────────────────────────┐   │
│  │                    HEAP MEMORY                       │   │
│  │  ┌─────────────────────────────────────────────┐    │   │
│  │  │           PERMGEN (Permanent Generation)     │    │   │
│  │  │  - Class metadata                            │    │   │
│  │  │  - Method bytecode                           │    │   │
│  │  │  - Static variables                          │    │   │
│  │  │  - String Pool (interned strings)            │    │   │
│  │  │  - Constant pool                             │    │   │
│  │  │                                              │    │   │
│  │  │  ❌ Fixed size: -XX:MaxPermSize=128m         │    │   │
│  │  │  ❌ OutOfMemoryError: PermGen space          │    │   │
│  │  └─────────────────────────────────────────────┘    │   │
│  │  ┌─────────────────────────────────────────────┐    │   │
│  │  │           HEAP (Young + Old Gen)             │    │   │
│  │  └─────────────────────────────────────────────┘    │   │
│  └─────────────────────────────────────────────────────┘   │
│                                                              │
└─────────────────────────────────────────────────────────────┘

┌─────────────────────────────────────────────────────────────┐
│              JAVA 8+ (Metaspace)                             │
├─────────────────────────────────────────────────────────────┤
│                                                              │
│  ┌─────────────────────────────────────────────────────┐   │
│  │                    HEAP MEMORY                       │   │
│  │  ┌─────────────────────────────────────────────┐    │   │
│  │  │           HEAP (Young + Old Gen)             │    │   │
│  │  │           (No PermGen here!)                 │    │   │
│  │  └─────────────────────────────────────────────┘    │   │
│  └─────────────────────────────────────────────────────┘   │
│                                                              │
│  ┌─────────────────────────────────────────────────────┐   │
│  │              NATIVE MEMORY (Off-Heap)                │   │
│  │  ┌─────────────────────────────────────────────┐    │   │
│  │  │           METASPACE                          │    │   │
│  │  │  - Class metadata                            │    │   │
│  │  │  - Method bytecode                           │    │   │
│  │  │  - Static variables                          │    │   │
│  │  │  - Constant pool                             │    │   │
│  │  │                                              │    │   │
│  │  │  ✅ Auto-expands (uses native memory)        │    │   │
│  │  │  ✅ -XX:MaxMetaspaceSize to limit            │    │   │
│  │  │  ✅ No more PermGen OOM!                     │    │   │
│  │  └─────────────────────────────────────────────┘    │   │
│  │  ┌─────────────────────────────────────────────┐    │   │
│  │  │           STRING POOL (in Heap)              │    │   │
│  │  │  (Moved from PermGen to Heap in Java 7+)     │    │   │
│  │  └─────────────────────────────────────────────┘    │   │
│  └─────────────────────────────────────────────────────┘   │
│                                                              │
└─────────────────────────────────────────────────────────────┘
```

---

## 🔑 Key Concepts

### 1. What Lives in Method Area / Metaspace?

| Data Type | Description |
|-----------|-------------|
| **Class Metadata** | Class name, superclass, interfaces, access modifiers |
| **Method Data** | Method bytecode, parameter types, return type |
| **Field Data** | Field names, types, modifiers |
| **Static Variables** | Class-level variables (`static` fields) |
| **Runtime Constant Pool** | Numeric literals, field/method references, string literals |
| **Constructor Data** | Constructor bytecode and metadata |

### 2. String Pool (String Interning)

```java
String s1 = "hello";           // Created in String Pool
String s2 = "hello";           // Reuses same object from pool
String s3 = new String("hello"); // New object on heap (NOT in pool)
String s4 = s3.intern();        // Moves/adds to pool, returns pooled reference

System.out.println(s1 == s2);   // true (same pool reference)
System.out.println(s1 == s3);   // false (different objects)
System.out.println(s1 == s4);   // true (interned)
```

- **Java 6**: String Pool in PermGen (limited, caused OOM)
- **Java 7+**: String Pool moved to Heap (GC can clean it up)
- **`-XX:StringTableSize`** controls the pool size (default ~60013)

### 3. Class Loading and Unloading

- Classes are loaded into Metaspace by ClassLoaders
- A class can be **unloaded** only if:
  1. Its ClassLoader is garbage collected
  2. No instances of the class exist
  3. No references to the Class object exist
- Common in dynamic frameworks (Spring, OSGi) that create many ClassLoaders

---

## ⚙️ JVM Flags

| Flag | Description | Example |
|------|-------------|---------|
| `-XX:MaxMetaspaceSize` | Max Metaspace size | `-XX:MaxMetaspaceSize=256m` |
| `-XX:MetaspaceSize` | Initial Metaspace size | `-XX:MetaspaceSize=64m` |
| `-XX:MinMetaspaceFreeRatio` | Min free space after GC | `-XX:MinMetaspaceFreeRatio=40` |
| `-XX:MaxMetaspaceFreeRatio` | Max free space after GC | `-XX:MaxMetaspaceFreeRatio=70` |
| `-XX:StringTableSize` | String pool bucket count | `-XX:StringTableSize=100003` |

---

## ⚡ Quick Facts

- **Metaspace** uses native memory → can grow until system memory is exhausted
- **`-XX:MaxMetaspaceSize`** is essential in containers to prevent OOM kills
- **String Pool** is a hash table; collisions can slow down `intern()`
- **Class unloading** helps prevent Metaspace leaks in dynamic environments
- **Reflection** and **Proxies** generate classes dynamically → consume Metaspace

---

## 🎯 Common Interview Questions

1. **Why was PermGen removed?** — Fixed size caused `OutOfMemoryError`; Metaspace auto-expands.
2. **Where is the String Pool in Java 8?** — In the heap, not Metaspace.
3. **Can Metaspace run out of memory?** — Yes, if `-XX:MaxMetaspaceSize` is set and exceeded.
4. **What causes Metaspace OOM?** — Classloader leaks, excessive dynamic class generation (CGLIB, reflection).
