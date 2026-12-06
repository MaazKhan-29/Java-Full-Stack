# 02 — Heap Memory

## 📖 Overview

The **Heap** is the runtime data area from which memory for all class instances and arrays is allocated. It is created on JVM startup and is shared among all threads. The heap is the primary target of the **Garbage Collector**.

---

## 🏗️ Heap Structure Diagram

```
┌─────────────────────────────────────────────────────────────┐
│                        HEAP MEMORY                          │
│  (Shared by all threads, managed by Garbage Collector)      │
├─────────────────────────────────────────────────────────────┤
│                                                             │
│  ┌─────────────────────────────────────────────────────┐   │
│  │              YOUNG GENERATION (NewGen)               │   │
│  │  ┌─────────────────────────────────────────────┐    │   │
│  │  │              EDEN SPACE                      │    │   │
│  │  │  (New objects allocated here)                │    │   │
│  │  │                                              │    │   │
│  │  │   Object obj = new Object();  → goes here    │    │   │
│  │  │                                              │    │   │
│  │  └─────────────────────────────────────────────┘    │   │
│  │  ┌─────────────────┐  ┌─────────────────┐           │   │
│  │  │  Survivor S0    │  │  Survivor S1    │           │   │
│  │  │  (From Space)   │  │  (To Space)     │           │   │
│  │  │  (Empty at      │  │  (Holds objects │           │   │
│  │  │   start of GC)  │  │   after GC)     │           │   │
│  │  └─────────────────┘  └─────────────────┘           │   │
│  └─────────────────────────────────────────────────────┘   │
│                          ↓ Promotion                        │
│  ┌─────────────────────────────────────────────────────┐   │
│  │              OLD GENERATION (Tenured)                │   │
│  │  (Long-lived objects promoted from Young Gen)        │   │
│  │                                                      │   │
│  │  Objects that survive multiple GC cycles end up here │   │
│  │                                                      │   │
│  └─────────────────────────────────────────────────────┘   │
│                                                             │
└─────────────────────────────────────────────────────────────┘
```

---

## 🔑 Key Concepts

### 1. Eden Space
- All new objects are allocated here (unless they are too large — then they go directly to Old Gen)
- When Eden fills up, a **Minor GC** is triggered
- Most objects die young (generational hypothesis), so Eden is cleared frequently

### 2. Survivor Spaces (S0 and S1)
- Two equally-sized spaces that swap roles during GC
- After Minor GC, surviving objects from Eden + one Survivor are copied to the other Survivor
- Objects that survive enough GC cycles get **promoted** to Old Generation
- **Tenuring Threshold**: configurable (default ~15), number of GC cycles before promotion

### 3. Old Generation (Tenured)
- Holds long-lived objects
- **Major GC / Full GC** cleans this area (much slower than Minor GC)
- Large objects may be allocated directly here

### 4. Object Allocation Flow

```
1. new Object() → Eden Space
2. Minor GC → Surviving objects → S0 or S1
3. Next Minor GC → Surviving objects from Eden + S0 → S1 (or vice versa)
4. After N Minor GCs → Object promoted to Old Generation
5. Old Generation full → Major GC / Full GC triggered
```

---

## ⚙️ JVM Flags for Heap

| Flag | Description | Example |
|------|-------------|---------|
| `-Xms` | Initial heap size | `-Xms512m` |
| `-Xmx` | Maximum heap size | `-Xmx2g` |
| `-Xmn` | Young generation size | `-Xmn256m` |
| `-XX:NewRatio` | Old:Young ratio | `-XX:NewRatio=2` (Old is 2x Young) |
| `-XX:SurvivorRatio` | Eden:Survivor ratio | `-XX:SurvivorRatio=8` |
| `-XX:MaxTenuringThreshold` | Promotion threshold | `-XX:MaxTenuringThreshold=15` |

---

## ⚡ Quick Facts

- **Minor GC** is fast (most objects die young, copying is efficient)
- **Major GC** is slow (scans and compacts large Old Gen)
- **Full GC** stops all application threads (STW — Stop The World)
- Large arrays/objects may bypass Young Gen and go straight to Old Gen
- `-Xms == -Xmx` prevents runtime heap resizing overhead

---

## 🎯 Common Interview Questions

1. **Why two Survivor spaces?** — One is always empty, enabling simple copying GC without fragmentation.
2. **What happens if an object is too big for Eden?** — Allocated directly in Old Generation.
3. **Can you force GC?** — `System.gc()` is a *hint*, not a command. JVM may ignore it.
