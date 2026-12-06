# 03 — Stack Memory

## 📖 Overview

The **JVM Stack** is a per-thread data structure that stores **stack frames**. Each time a method is invoked, a new frame is pushed onto the stack. When the method completes, the frame is popped. The stack is fast, automatically managed, and LIFO (Last-In-First-Out).

---

## 🏗️ Stack Frame Structure

```
┌─────────────────────────────────────────────────────────────┐
│                    JVM STACK (per thread)                    │
│                                                              │
│  ┌─────────────────────────────────────────────────────┐   │
│  │  Frame 3 (top) — currentMethod()                     │   │
│  │  ┌─────────────────────────────────────────────┐    │   │
│  │  │ Local Variables    │ Operand Stack          │    │   │
│  │  │ - int a = 10       │ - push a               │    │   │
│  │  │ - String s = "x"   │ - push b               │    │   │
│  │  │ - Object ref       │ - iadd                 │    │   │
│  │  └─────────────────────────────────────────────┘    │   │
│  ├─────────────────────────────────────────────────────┤   │
│  │  Frame 2 — callingMethod()                           │   │
│  │  ┌─────────────────────────────────────────────┐    │   │
│  │  │ Local Variables    │ Operand Stack          │    │   │
│  │  └─────────────────────────────────────────────┘    │   │
│  ├─────────────────────────────────────────────────────┤   │
│  │  Frame 1 — main()                                    │   │
│  │  ┌─────────────────────────────────────────────┐    │   │
│  │  │ Local Variables    │ Operand Stack          │    │   │
│  │  │ - String[] args    │                        │    │   │
│  │  └─────────────────────────────────────────────┘    │   │
│  └─────────────────────────────────────────────────────┘   │
│                                                              │
└─────────────────────────────────────────────────────────────┘
```

---

## 🔑 Key Concepts

### 1. Stack Frame Components

| Component | Description |
|-----------|-------------|
| **Local Variables** | Stores method parameters and local variables (primitives + object references) |
| **Operand Stack** | Used for bytecode instruction execution (push/pop operations) |
| **Frame Data** | Return address, reference to previous frame, exception table |
| **Constant Pool Reference** | Reference to runtime constant pool of the current class |

### 2. Stack vs Heap

| Aspect | Stack | Heap |
|--------|-------|------|
| **Size** | Small (~1MB per thread by default) | Large (GBs) |
| **Speed** | Very fast (LIFO, no GC) | Slower (GC overhead) |
| **Storage** | Primitives, references, method frames | Objects and arrays |
| **Lifetime** | Method scope | Object scope |
| **Thread-safe** | Yes (per-thread) | No (shared) |
| **Memory mgmt** | Automatic (push/pop) | Garbage Collector |

### 3. StackOverflowError

Occurs when:
- Infinite/deep recursion
- Very deep call chains
- Excessive method nesting

**Default stack size**: ~1MB (varies by JVM/OS)
**Configurable**: `-Xss` flag (e.g., `-Xss2m` for 2MB)

---

## ⚙️ JVM Flags for Stack

| Flag | Description | Example |
|------|-------------|---------|
| `-Xss` | Thread stack size | `-Xss1m` |
| `-XX:ThreadStackSize` | Alternative flag | `-XX:ThreadStackSize=1024` (in KB) |

---

## ⚡ Quick Facts

- **Primitive variables** live on the stack (inside frames)
- **Object references** live on the stack; the actual **objects** live on the heap
- **String literals** in the String Pool are in the heap (method area)
- Stack memory is reclaimed immediately when a method returns
- Deep recursion can exhaust stack space → `StackOverflowError`

---

## 🎯 Common Interview Questions

1. **Where is `new Object()` stored?** — Reference on stack, object on heap.
2. **Where is a local `int` stored?** — Directly on the stack.
3. **Can two threads share stack data?** — No, each thread has its own stack.
4. **What causes StackOverflowError?** — Deep recursion, infinite loops, excessive call depth.
