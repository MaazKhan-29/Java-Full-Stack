# 05 — Garbage Collection

## 📖 Overview

**Garbage Collection (GC)** is the automatic memory management process in Java. The JVM identifies and removes objects that are no longer reachable, reclaiming memory for new allocations. Understanding GC is critical for building high-performance, low-latency applications.

---

## 🏗️ GC Process Flow

```
┌─────────────────────────────────────────────────────────────┐
│                    OBJECT LIFECYCLE                          │
├─────────────────────────────────────────────────────────────┤
│                                                              │
│   Created → In Use → Invisible → Unreachable → Collected    │
│      ↑                                              ↓        │
│   new Object()                                 finalize()    │
│                                                              │
└─────────────────────────────────────────────────────────────┘

┌─────────────────────────────────────────────────────────────┐
│              GARBAGE COLLECTION CYCLE                        │
├─────────────────────────────────────────────────────────────┤
│                                                              │
│  1. MARK: Identify all reachable objects (GC Roots)          │
│     ↓                                                        │
│  2. SWEEP: Remove unreachable objects                        │
│     ↓                                                        │
│  3. COMPACT: Defragment memory (optional, varies by GC)      │
│                                                              │
└─────────────────────────────────────────────────────────────┘
```

---

## 🔑 Key Concepts

### 1. GC Roots (Starting Points for Reachability)

| GC Root Type | Description |
|--------------|-------------|
| **Local Variables** | Active method parameters and local variables on stacks |
| **Active Threads** | All thread objects |
| **Static Fields** | Static variables in loaded classes |
| **JNI References** | Native code references |
| **Synchronized Objects** | Objects held by monitors |
| **JVM Internals** | System classes, exception handlers, etc. |

### 2. GC Types

| GC Type | Trigger | Scope | Speed |
|---------|---------|-------|-------|
| **Minor GC** | Young Gen (Eden) full | Young Gen only | Fast |
| **Major GC** | Old Gen threshold | Old Gen | Slow |
| **Full GC** | Heap nearly full | Entire heap + Metaspace | Very Slow |

### 3. GC Algorithms

#### 🔹 Mark-Sweep
```
Phase 1: MARK — Traverse from GC roots, mark reachable objects
Phase 2: SWEEP — Remove unmarked objects

❌ Problem: Memory fragmentation
```

#### 🔹 Mark-Sweep-Compact
```
Phase 1: MARK — Mark reachable objects
Phase 2: SWEEP — Remove unreachable
Phase 3: COMPACT — Move live objects together, eliminate gaps

✅ No fragmentation, but higher pause time
```

#### 🔹 Copying (Used in Young Gen)
```
Divide memory into two halves: From-Space and To-Space
Copy live objects from From-Space to To-Space
Swap roles

✅ Fast, no fragmentation
❌ Wastes 50% of space
```

### 4. GC Collectors (Java Implementations)

| Collector | Algorithm | Best For | Pause Time |
|-----------|-----------|----------|------------|
| **Serial GC** | Mark-Sweep-Compact | Single-threaded apps | High |
| **Parallel GC** | Parallel Mark-Sweep-Compact | Throughput-focused | Medium |
| **CMS** | Concurrent Mark-Sweep | Low-latency (deprecated) | Low |
| **G1 GC** | Region-based | Balanced (default Java 9+) | Targeted |
| **ZGC** | Concurrent, region-based | Ultra-low latency (<10ms) | Very Low |
| **Shenandoah** | Concurrent evacuation | Low latency | Very Low |

#### G1 GC (Garbage First)
```
┌─────────────────────────────────────────────────────────────┐
│  Heap divided into regions (~2048 regions, 1-32MB each)     │
│                                                              │
│  ┌────┬────┬────┬────┬────┬────┬────┬────┬────┬────┐     │
│  │ E  │ S  │ S  │ O  │ O  │ H  │ O  │ E  │ O  │ O  │     │
│  │den │0   │1   │ld  │ld  │um  │ld  │den │ld  │ld  │     │
│  └────┴────┴────┴────┴────┴────┴────┴────┴────┴────┘     │
│                                                              │
│  G1 prioritizes regions with most garbage ("Garbage First") │
│  -XX:MaxGCPauseMillis=200 (target pause time)               │
└─────────────────────────────────────────────────────────────┘
```

#### ZGC (Java 11+, production-ready Java 15+)
```
- Concurrent: GC threads run alongside application threads
- Region-based: Similar to G1 but more flexible
- Colored pointers: Tracks object state in pointer bits
- Load barriers: Ensures correct object access during relocation
- Pause times: < 10ms regardless of heap size (up to 16TB!)
```

---

## ⚙️ JVM GC Flags

| Flag | Description | Example |
|------|-------------|---------|
| `-XX:+UseSerialGC` | Use Serial collector | `-XX:+UseSerialGC` |
| `-XX:+UseParallelGC` | Use Parallel collector | `-XX:+UseParallelGC` |
| `-XX:+UseG1GC` | Use G1 collector | `-XX:+UseG1GC` |
| `-XX:+UseZGC` | Use ZGC (Java 15+) | `-XX:+UseZGC` |
| `-XX:+UseShenandoahGC` | Use Shenandoah | `-XX:+UseShenandoahGC` |
| `-XX:MaxGCPauseMillis` | Target max pause | `-XX:MaxGCPauseMillis=200` |
| `-XX:+PrintGCDetails` | Log GC details | `-XX:+PrintGCDetails` |
| `-Xlog:gc*` | Unified GC logging (Java 9+) | `-Xlog:gc*:file=gc.log` |

---

## ⚡ Quick Facts

- **Minor GC** is frequent and fast; **Full GC** is rare and pauses everything
- **G1 GC** is the default since Java 9 for heaps > 4GB
- **ZGC** and **Shenandoah** are designed for heaps of 100GB+ with sub-10ms pauses
- **System.gc()** is a hint — JVM may ignore it entirely
- **finalize()** is deprecated since Java 9; use `Cleaner` or `try-with-resources` instead

---

## 🎯 Common Interview Questions

1. **How does GC know an object is unreachable?** — Starts from GC roots, traverses references; unvisited = unreachable.
2. **Why generational GC?** — Most objects die young; collecting Young Gen is fast and effective.
3. **When is an object eligible for GC?** — When no references point to it (or only weak/soft references).
4. **Can you prevent GC?** — No, but you can tune it or use off-heap memory.
