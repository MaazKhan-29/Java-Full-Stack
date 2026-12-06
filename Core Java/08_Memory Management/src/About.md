# 📚 Java Memory Management — Complete Learning Kit

A comprehensive, hands-on guide to Java Memory Management with practical code examples, diagrams, and real-world patterns.

---

## 📂 Folder Structure

```
G_Memory_Management/
├── 01_Introduction_to_JVM_Memory/
│   ├── README.md                    ← JVM architecture, runtime data areas
│   └── JVMRuntimeDataAreas.java     ← Runtime inspection demo
│
├── 02_Heap_Memory/
│   ├── README.md                    ← Young Gen, Old Gen, Eden, Survivor
│   └── HeapMemoryDemo.java          ← Object allocation & promotion demo
│
├── 03_Stack_Memory/
│   ├── README.md                    ← Stack frames, Stack vs Heap, StackOverflow
│   └── StackMemoryDemo.java         ← Frame inspection & pass-by-value demo
│
├── 04_Method_Area_and_Metaspace/
│   ├── README.md                    ← PermGen vs Metaspace, String Pool
│   └── MetaspaceAndStringPoolDemo.java
│
├── 05_Garbage_Collection/
│   ├── README.md                    ← GC algorithms, Mark & Sweep, G1, ZGC
│   └── GarbageCollectionDemo.java   ← Object lifecycle & reference types demo
│
├── 06_Memory_Leaks/
│   ├── README.md                    ← Common leaks, Weak/Soft references
│   └── MemoryLeakDemo.java          ← Leak patterns & fixes demo
│
├── 07_JVM_Memory_Tuning/
│   ├── README.md                    ← JVM flags, heap sizing, GC selection
│   └── JVMTuningDemo.java           ← Configuration inspection demo
│
├── 08_Profiling_and_Monitoring/
│   ├── README.md                    ← JVisualVM, JConsole, heap dumps
│   └── ProfilingAndMonitoringDemo.java
│
└── 09_Real_World_Best_Practices/
    ├── README.md                    ← Object pooling, StringBuilder, try-with-resources
    └── BestPracticesDemo.java       ← Benchmarks & efficiency patterns
```

---

## 🗓️ Suggested Learning Path (12 Days)

| Days | Topic | Key Takeaways |
|------|-------|---------------|
| **Day 1-2** | Introduction + Heap | JVM architecture, Eden/Survivor/Old Gen, object allocation flow |
| **Day 3** | Stack | Stack frames, pass-by-value, StackOverflowError |
| **Day 4** | Method Area & Metaspace | PermGen→Metaspace, String Pool, class metadata |
| **Day 5-7** | Garbage Collection | GC roots, Minor/Major/Full GC, G1 vs ZGC vs Parallel |
| **Day 8-9** | Memory Leaks | Static collections, listeners, ThreadLocal, WeakHashMap |
| **Day 10** | JVM Tuning | `-Xms/-Xmx`, GC selection, pause time targets |
| **Day 11** | Profiling | jcmd, jstat, jmap, JFR, heap dump analysis with MAT |
| **Day 12+** | Best Practices | StringBuilder, pooling, try-with-resources, streaming |

---

## 🚀 How to Use

### Read the README
Each folder has a detailed `README.md` with:
- ASCII architecture diagrams
- Concept explanations
- JVM flags reference tables
- Common interview questions

### Run the Demos
Each folder has a runnable `.java` file:
```bash
# Example: Compile and run a demo
javac HeapMemoryDemo.java
java -Xms32m -Xmx32m -Xmn16m HeapMemoryDemo
```

### Experiment
- Modify JVM flags and observe behavior
- Use `jvisualvm` or `jconsole` while demos run
- Take heap dumps with `jmap` and analyze with Eclipse MAT

---

## 🛠️ Essential JVM Flags Reference

| Flag | Purpose |
|------|---------|
| `-Xms<size>` | Initial heap size |
| `-Xmx<size>` | Maximum heap size |
| `-Xmn<size>` | Young generation size |
| `-Xss<size>` | Thread stack size |
| `-XX:+UseG1GC` | Use G1 Garbage Collector |
| `-XX:+UseZGC` | Use Z Garbage Collector |
| `-XX:MaxGCPauseMillis=200` | Target GC pause time |
| `-XX:+HeapDumpOnOutOfMemoryError` | Auto heap dump on OOM |
| `-XX:+PrintGCDetails` | Detailed GC logging |
| `-Xlog:gc*:file=gc.log` | Unified GC logging (Java 9+) |

---

## 🎯 Interview Preparation

Each README includes a **Common Interview Questions** section. Key topics:
- JVM memory areas and their purposes
- Heap structure (Eden, Survivor, Old Gen)
- Stack vs Heap differences
- GC algorithms and collector selection
- Memory leak causes and prevention
- JVM tuning for different workloads
- Profiling tools and heap dump analysis

---

## 📖 Further Reading

- [JVM Specification](https://docs.oracle.com/javase/specs/jvms/se17/html/)
- [Java Memory Model](https://docs.oracle.com/javase/specs/jls/se17/html/jls-17.html)
- [G1 GC Tuning Guide](https://docs.oracle.com/en/java/javase/17/gctuning/)
- [ZGC Documentation](https://wiki.openjdk.org/display/zgc/Main)

---

**Happy Learning! 🚀**
