# 07 — JVM Memory Tuning

## 📖 Overview

JVM tuning is the art of configuring memory settings and garbage collection parameters to match your application's workload. Proper tuning reduces GC pauses, prevents `OutOfMemoryError`, and maximizes throughput.

---

## 🏗️ Tuning Decision Tree

```
┌─────────────────────────────────────────────────────────────┐
│                  JVM TUNING DECISION TREE                    │
├─────────────────────────────────────────────────────────────┤
│                                                              │
│  What is your priority?                                      │
│                                                              │
│  ┌──────────────┐  ┌──────────────┐  ┌──────────────┐     │
│  │  Throughput  │  │  Low Latency │  │  Balanced    │     │
│  │  (batch jobs)│  │  (web apps)  │  │  (general)   │     │
│  └──────┬───────┘  └──────┬───────┘  └──────┬───────┘     │
│         ↓                 ↓                 ↓              │
│  ┌──────────────┐  ┌──────────────┐  ┌──────────────┐     │
│  │ Parallel GC  │  │ ZGC /        │  │ G1 GC        │     │
│  │ -XX:+Use     │  │ Shenandoah   │  │ (default)    │     │
│  │ ParallelGC   │  │ -XX:+UseZGC  │  │ -XX:+UseG1GC │     │
│  └──────────────┘  └──────────────┘  └──────────────┘     │
│                                                              │
└─────────────────────────────────────────────────────────────┘
```

---

## 🔑 Core Tuning Parameters

### 1. Heap Sizing

| Flag | Description | Recommended |
|------|-------------|-------------|
| `-Xms` | Initial heap size | Set equal to `-Xmx` to avoid resizing |
| `-Xmx` | Maximum heap size | 70-80% of available RAM (leave room for OS) |
| `-Xmn` | Young generation size | 1/3 to 1/4 of total heap |
| `-XX:NewRatio` | Old:Young ratio | 2 (Old is 2x Young) |
| `-XX:SurvivorRatio` | Eden:Survivor ratio | 8 (Eden is 8x each Survivor) |

```bash
# Example: 4GB heap, balanced generational sizing
java -Xms4g -Xmx4g -Xmn1g -XX:SurvivorRatio=8 -jar app.jar
```

### 2. Metaspace Sizing

| Flag | Description | Example |
|------|-------------|---------|
| `-XX:MetaspaceSize` | Initial Metaspace | `-XX:MetaspaceSize=128m` |
| `-XX:MaxMetaspaceSize` | Max Metaspace | `-XX:MaxMetaspaceSize=256m` |

### 3. GC Selection

| Collector | Flag | Best For | Pause Target |
|-----------|------|----------|--------------|
| **Serial** | `-XX:+UseSerialGC` | Single CPU, small heap | N/A |
| **Parallel** | `-XX:+UseParallelGC` | Throughput, batch jobs | N/A |
| **G1** | `-XX:+UseG1GC` | Balanced, default Java 9+ | `-XX:MaxGCPauseMillis=200` |
| **ZGC** | `-XX:+UseZGC` | Ultra-low latency, large heap | < 10ms |
| **Shenandoah** | `-XX:+UseShenandoahGC` | Low latency | < 10ms |

### 4. G1 GC Tuning

```bash
# G1 with aggressive low-latency target
java -XX:+UseG1GC      -XX:MaxGCPauseMillis=100      -XX:G1HeapRegionSize=16m      -XX:InitiatingHeapOccupancyPercent=35      -jar app.jar
```

| G1 Flag | Description |
|---------|-------------|
| `-XX:MaxGCPauseMillis` | Target max pause time (default 200ms) |
| `-XX:G1HeapRegionSize` | Region size (1MB - 32MB, auto by default) |
| `-XX:InitiatingHeapOccupancyPercent` | Trigger concurrent mark at % heap used |
| `-XX:G1MixedGCCountTarget` | Target mixed GCs per cycle |

### 5. ZGC Tuning (Java 15+)

```bash
# ZGC for ultra-low latency
java -XX:+UseZGC      -XX:+ZGenerational      -Xms16g -Xmx16g      -jar app.jar
```

| ZGC Flag | Description |
|----------|-------------|
| `-XX:+ZGenerational` | Enable generational ZGC (Java 21+) |
| `-XX:ZCollectionInterval` | Force GC interval (seconds) |
| `-XX:ZAllocationSpikeTolerance` | Tolerance for allocation spikes |

---

## 📊 GC Logging

### Java 8 Style
```bash
-XX:+PrintGCDetails
-XX:+PrintGCDateStamps
-Xloggc:/var/log/app/gc.log
-XX:+UseGCLogFileRotation
-XX:NumberOfGCLogFiles=10
-XX:GCLogFileSize=10M
```

### Java 9+ Unified Logging
```bash
-Xlog:gc*:file=/var/log/app/gc.log:time,uptime,level,tags:filecount=10,filesize=10m
```

---

## ⚡ Quick Tuning Guidelines

| Scenario | Recommendation |
|----------|----------------|
| **Small app (< 1GB heap)** | Default G1, no tuning needed |
| **Throughput batch jobs** | Parallel GC, large heap |
| **Web/API servers** | G1 GC, `-XX:MaxGCPauseMillis=100` |
| **Low-latency trading** | ZGC or Shenandoah |
| **Containerized apps** | Set `-XX:MaxRAMPercentage=75.0` |
| **Large heaps (> 32GB)** | ZGC or G1; avoid heaps > 32GB (compressed OOPs) |

---

## 🎯 Common Interview Questions

1. **Why set `-Xms == -Xmx`?** — Prevents runtime heap resizing, which causes full GCs.
2. **What is the compressed OOPs threshold?** — ~32GB; above this, object pointers use 8 bytes instead of 4.
3. **How to choose a GC?** — Throughput → Parallel; Balanced → G1; Low latency → ZGC/Shenandoah.
4. **What is ergonomics?** — JVM auto-selects GC and heap sizes based on hardware (can be overridden).
