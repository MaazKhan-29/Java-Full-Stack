# 01 — Introduction to JVM Memory

## 📖 Overview

The Java Virtual Machine (JVM) is an abstract computing machine that enables a computer to run Java programs. Understanding JVM memory architecture is fundamental to writing efficient, scalable, and bug-free Java applications.

---

## 🏗️ JVM Architecture Diagram

```
┌─────────────────────────────────────────────────────────────┐
│                      Java Source Code (.java)                │
└─────────────────────────────────────────────────────────────┘
                              ↓
┌─────────────────────────────────────────────────────────────┐
│                    Java Compiler (javac)                     │
│              → Bytecode (.class files)                       │
└─────────────────────────────────────────────────────────────┘
                              ↓
┌─────────────────────────────────────────────────────────────┐
│                    Class Loader Subsystem                    │
│  - Loading → Linking (Verify, Prepare, Resolve) → Initialize │
└─────────────────────────────────────────────────────────────┘
                              ↓
┌─────────────────────────────────────────────────────────────┐
│                   Runtime Data Areas                         │
│  ┌─────────────┐  ┌─────────────┐  ┌─────────────────────┐  │
│  │ Method Area │  │  Heap       │  │  Stack (per thread) │  │
│  │ (Metaspace) │  │  (Objects)  │  │  (Frames)           │  │
│  └─────────────┘  └─────────────┘  └─────────────────────┘  │
│  ┌─────────────┐  ┌─────────────┐  ┌─────────────────────┐  │
│  │ PC Register │  │ Native Stack│  │  Direct Memory      │  │
│  │ (per thread)│  │ (per thread)│  │  (Off-heap)         │  │
│  └─────────────┘  └─────────────┘  └─────────────────────┘  │
└─────────────────────────────────────────────────────────────┘
                              ↓
┌─────────────────────────────────────────────────────────────┐
│                   Execution Engine                           │
│  - Interpreter  - JIT Compiler  - Garbage Collector          │
└─────────────────────────────────────────────────────────────┘
```

---

## 🧠 Runtime Data Areas

### 1. Method Area (Metaspace since Java 8)
- Stores class-level data: class structures, method data, static variables, constant pool
- Shared among all threads
- **Java 7 and earlier**: PermGen (fixed size, part of heap)
- **Java 8+**: Metaspace (uses native memory, auto-expands)

### 2. Heap Memory
- Stores all Java objects and arrays
- Shared among all threads
- Divided into: **Young Generation** (Eden, Survivor S0/S1) and **Old Generation**
- Garbage Collection primarily targets the heap

### 3. Stack Memory (JVM Stack)
- One stack per thread
- Stores stack frames: local variables, operand stack, frame data
- Each method call pushes a new frame; return pops it
- **StackOverflowError** when depth exceeds limit

### 4. Program Counter (PC) Register
- One per thread
- Holds the address of the currently executing JVM instruction
- Undefined for native methods

### 5. Native Method Stack
- One per thread
- Used for native (C/C++) method execution
- Similar to JVM Stack but for native code

### 6. Direct Memory (Off-Heap)
- Not part of JVM heap
- Used by NIO (ByteBuffer.allocateDirect)
- Managed manually by the programmer
- `-XX:MaxDirectMemorySize` controls the limit

---

## 🔑 Key Concepts

| Concept | Description |
|---------|-------------|
| **Class Loading** | Loading → Verification → Preparation → Resolution → Initialization |
| **Bytecode** | Platform-independent intermediate code executed by JVM |
| **JIT Compiler** | HotSpot JIT compiles frequently executed bytecode to native code |
| **Memory Model** | Defines how threads interact through memory (happens-before, visibility) |

---

## ⚡ Quick Facts

- **Heap** is where GC happens; **Stack** is where method execution lives
- **Metaspace** replaced PermGen to avoid `OutOfMemoryError: PermGen space`
- **Stack** memory is faster but limited; **Heap** is slower but larger
- Each thread gets its own **Stack** and **PC Register**, but shares **Heap** and **Method Area**

---

## 📚 Further Reading

- [JVM Specification — Runtime Data Areas](https://docs.oracle.com/javase/specs/jvms/se17/html/jvms-2.html#jvms-2.5)
- [Java Memory Model (JMM)](https://docs.oracle.com/javase/specs/jls/se17/html/jls-17.html)
