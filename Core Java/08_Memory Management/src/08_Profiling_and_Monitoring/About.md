# 08 — Profiling and Monitoring

## 📖 Overview

Monitoring and profiling are essential for diagnosing memory issues, finding bottlenecks, and ensuring your Java application runs efficiently. This section covers built-in JDK tools, command-line utilities, and heap dump analysis.

---

## 🏗️ Monitoring Stack

```
┌─────────────────────────────────────────────────────────────┐
│                   MONITORING LAYERS                          │
├─────────────────────────────────────────────────────────────┤
│                                                              │
│  ┌─────────────────────────────────────────────────────┐   │
│  │              APPLICATION METRICS                      │   │
│  │  - Micrometer, Dropwizard Metrics, Prometheus        │   │
│  └─────────────────────────────────────────────────────┘   │
│                          ↓                                   │
│  ┌─────────────────────────────────────────────────────┐   │
│  │              JVM MONITORING TOOLS                     │   │
│  │  - JVisualVM, JConsole, JMC, JFR                     │   │
│  └─────────────────────────────────────────────────────┘   │
│                          ↓                                   │
│  ┌─────────────────────────────────────────────────────┐   │
│  │              COMMAND-LINE UTILITIES                   │   │
│  │  - jcmd, jstat, jmap, jstack, jhsdb                  │   │
│  └─────────────────────────────────────────────────────┘   │
│                          ↓                                   │
│  ┌─────────────────────────────────────────────────────┐   │
│  │              HEAP DUMP ANALYSIS                       │   │
│  │  - Eclipse MAT, VisualVM, JProfiler, YourKit         │   │
│  └─────────────────────────────────────────────────────┘   │
│                                                              │
└─────────────────────────────────────────────────────────────┘
```

---

## 🔑 JDK Command-Line Tools

### 1. jcmd — The Swiss Army Knife
```bash
# List all Java processes
jcmd -l

# JVM info for a process
jcmd <pid> VM.version
jcmd <pid> VM.flags
jcmd <pid> VM.system_properties

# Thread dump
jcmd <pid> Thread.print

# Heap dump
jcmd <pid> GC.heap_dump /path/to/heapdump.hprof

# GC info
jcmd <pid> GC.run          # Trigger GC
jcmd <pid> GC.class_histogram

# Metaspace info
jcmd <pid> VM.metaspace
```

### 2. jstat — JVM Statistics
```bash
# GC statistics every 1 second, 10 times
jstat -gc <pid> 1000 10

# GC capacity
jstat -gccapacity <pid> 1000

# Class loading stats
jstat -class <pid> 1000

# Columns: S0C S1C S0U S1U EC EU OC OU MC MU CCSC CCSU YGC YGCT FGC FGCT GCT
```

### 3. jmap — Memory Maps
```bash
# Heap histogram
jmap -histo <pid>

# Heap dump (live objects only)
jmap -dump:live,format=b,file=heap.hprof <pid>

# Finalizer info
jmap -finalizerinfo <pid>

# Clstats (classloader stats)
jmap -clstats <pid>
```

### 4. jstack — Thread Dumps
```bash
# Thread dump
jstack <pid>

# Thread dump with locked monitors
jstack -l <pid>

# Dump to file
jstack <pid> > threads.txt
```

### 5. jhsdb — Debugger (Java 9+)
```bash
# Attach to a core dump or live process
jhsdb jmap --pid <pid>
jhsdb jstack --pid <pid>
jhsdb clhsdb --pid <pid>  # Interactive debugger
```

---

## 🔑 GUI Tools

### JVisualVM (included in JDK 8, standalone afterwards)
```bash
jvisualvm
```
- Monitor CPU, memory, threads, GC
- Take heap dumps and thread dumps
- Profile CPU and memory usage

### JConsole
```bash
jconsole
```
- MBean browser
- Memory and thread monitoring
- Connect to local or remote JVMs

### Java Mission Control (JMC) + Java Flight Recorder (JFR)
```bash
jmc
```
- **JFR**: Low-overhead continuous profiling
- Events: GC, CPU, memory allocation, I/O, exceptions
- Analyze recordings in JMC

```bash
# Start JFR recording
jcmd <pid> JFR.start name=MyRecording duration=60s filename=recording.jfr
```

---

## 🔑 Heap Dump Analysis

### Taking Heap Dumps
```bash
# On OOM (automatic)
-XX:+HeapDumpOnOutOfMemoryError
-XX:HeapDumpPath=/var/log/app/

# On demand
jcmd <pid> GC.heap_dump dump.hprof
jmap -dump:live,format=b,file=dump.hprof <pid>
```

### Analyzing with Eclipse MAT
1. Open `.hprof` file
2. Run **Leak Suspects Report**
3. Check **Dominator Tree** for largest retained sizes
4. Look for **Path to GC Roots** to find what's holding references

### Key MAT Views
| View | Purpose |
|------|---------|
| **Histogram** | Object counts and sizes by class |
| **Dominator Tree** | Objects that dominate (retain) others |
| **Path to GC Roots** | Why an object is not garbage collected |
| **Leak Suspects** | Automated leak detection report |

---

## ⚡ Quick Reference

| Problem | Tool | Command |
|---------|------|---------|
| High CPU | jstack + async-profiler | `jstack -l <pid>` |
| Memory leak | jmap + MAT | `jmap -dump:live,file=dump.hprof <pid>` |
| GC issues | jstat + GC logs | `jstat -gc <pid> 1000` |
| Thread deadlock | jstack | `jstack -l <pid>` |
| Metaspace leak | jcmd | `jcmd <pid> VM.metaspace` |
| Slow methods | JFR + JMC | `jcmd <pid> JFR.start ...` |

---

## 🎯 Common Interview Questions

1. **How to find a memory leak?** — Heap dump → MAT → dominator tree → path to GC roots.
2. **Difference between jmap and jcmd?** — `jcmd` is the modern unified tool; `jmap` is older but still useful.
3. **What is JFR?** — Java Flight Recorder: low-overhead event-based profiler built into the JVM.
4. **When to use thread dumps?** — To diagnose deadlocks, thread starvation, or high CPU usage.
