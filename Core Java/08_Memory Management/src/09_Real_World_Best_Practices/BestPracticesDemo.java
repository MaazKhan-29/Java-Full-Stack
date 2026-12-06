import java.io.*;
import java.nio.ByteBuffer;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.*;
import java.util.stream.Stream;

/**
 * BestPracticesDemo.java
 * Demonstrates memory-efficient coding patterns with benchmarks.
 */
public class BestPracticesDemo {

    public static void main(String[] args) throws Exception {
        System.out.println("╔════════════════════════════════════════════════════════════╗");
        System.out.println("║       Real-World Best Practices — Memory Efficiency        ║");
        System.out.println("╚════════════════════════════════════════════════════════════╝\n");

        benchmarkStringConcatenation();
        benchmarkBoxedVsPrimitive();
        demonstrateCollectionSizing();
        demonstrateTryWithResources();
        demonstrateObjectPooling();
        demonstrateStreaming();
        demonstrateDirectBuffer();
    }

    private static void benchmarkStringConcatenation() {
        System.out.println("🔤 String Concatenation Benchmark");
        System.out.println("────────────────────────────────────────────");

        int iterations = 50000;
        String[] words = {"Hello", "World", "Java", "Memory", "Management"};

        // BAD: String concatenation in loop
        long start = System.currentTimeMillis();
        String result = "";
        for (int i = 0; i < iterations; i++) {
            result += words[i % words.length];
        }
        long stringTime = System.currentTimeMillis() - start;

        // GOOD: StringBuilder
        start = System.currentTimeMillis();
        StringBuilder sb = new StringBuilder(iterations * 10);
        for (int i = 0; i < iterations; i++) {
            sb.append(words[i % words.length]);
        }
        String builderResult = sb.toString();
        long builderTime = System.currentTimeMillis() - start;

        System.out.println("   ❌ String (+)    : " + stringTime + " ms");
        System.out.println("   ✅ StringBuilder : " + builderTime + " ms");
        System.out.println("   Speedup         : " + (stringTime / (double) builderTime) + "x faster");
        System.out.println();
    }

    private static void benchmarkBoxedVsPrimitive() {
        System.out.println("📦 Boxed vs Primitive Types Benchmark");
        System.out.println("────────────────────────────────────────────");

        int iterations = 10_000_000;

        // BAD: Boxed types with autoboxing
        long start = System.currentTimeMillis();
        Long sumBoxed = 0L;
        for (int i = 0; i < iterations; i++) {
            sumBoxed += i; // Autoboxing happens here!
        }
        long boxedTime = System.currentTimeMillis() - start;

        // GOOD: Primitive types
        start = System.currentTimeMillis();
        long sumPrimitive = 0L;
        for (int i = 0; i < iterations; i++) {
            sumPrimitive += i; // No objects created
        }
        long primitiveTime = System.currentTimeMillis() - start;

        System.out.println("   ❌ Long (boxed)  : " + boxedTime + " ms");
        System.out.println("   ✅ long (primitive): " + primitiveTime + " ms");
        System.out.println("   Speedup         : " + (boxedTime / (double) primitiveTime) + "x faster");
        System.out.println("   Note: Boxed version creates ~" + (iterations / 1000000) + "M temporary objects!");
        System.out.println();
    }

    private static void demonstrateCollectionSizing() {
        System.out.println("📊 Collection Pre-Sizing");
        System.out.println("────────────────────────────────────────────");

        int size = 100000;

        // BAD: Default sizing (multiple resizes)
        long start = System.currentTimeMillis();
        List<String> listDefault = new ArrayList<>();
        for (int i = 0; i < size; i++) {
            listDefault.add("item" + i);
        }
        long defaultTime = System.currentTimeMillis() - start;

        // GOOD: Pre-sized
        start = System.currentTimeMillis();
        List<String> listSized = new ArrayList<>(size);
        for (int i = 0; i < size; i++) {
            listSized.add("item" + i);
        }
        long sizedTime = System.currentTimeMillis() - start;

        System.out.println("   ❌ Default size  : " + defaultTime + " ms");
        System.out.println("   ✅ Pre-sized     : " + sizedTime + " ms");
        System.out.println("   Default list resized ~" + (int) (Math.log(size / 10) / Math.log(1.5)) + " times");
        System.out.println();
    }

    private static void demonstrateTryWithResources() {
        System.out.println("🔒 Try-With-Resources");
        System.out.println("────────────────────────────────────────────");

        // Create a temp file for demo
        File tempFile = new File("/tmp/demo_file.txt");
        try (FileWriter fw = new FileWriter(tempFile)) {
            fw.write("Hello, this is a demo file for try-with-resources!\n");
            fw.write("The FileWriter will be closed automatically.\n");
        } catch (IOException e) {
            e.printStackTrace();
        }

        System.out.println("   ✅ File written and closed automatically");
        System.out.println("   ✅ Even if an exception occurs, close() is called");
        System.out.println("   ✅ Supports multiple resources:");
        System.out.println();
        System.out.println("   try (InputStream in = new FileInputStream(...);");
        System.out.println("        OutputStream out = new FileOutputStream(...)) {");
        System.out.println("       // Both in and out are closed automatically");
        System.out.println("   }");
        System.out.println();

        // Clean up
        tempFile.delete();
    }

    private static void demonstrateObjectPooling() {
        System.out.println("🏊 Object Pooling (ThreadLocal)");
        System.out.println("────────────────────────────────────────────");

        // Simulate expensive object creation
        int iterations = 1000;

        // BAD: Create new object each time
        long start = System.currentTimeMillis();
        for (int i = 0; i < iterations; i++) {
            new StringBuilder(1000); // Simulating expensive object
        }
        long noPoolTime = System.currentTimeMillis() - start;

        // GOOD: Reuse via ThreadLocal
        ThreadLocal<StringBuilder> pool = ThreadLocal.withInitial(() -> new StringBuilder(1000));
        start = System.currentTimeMillis();
        for (int i = 0; i < iterations; i++) {
            StringBuilder sb = pool.get();
            sb.setLength(0); // Reset for reuse
            sb.append("Iteration ").append(i);
        }
        long pooledTime = System.currentTimeMillis() - start;

        System.out.println("   ❌ No pooling      : " + noPoolTime + " ms");
        System.out.println("   ✅ ThreadLocal pool: " + pooledTime + " ms");
        System.out.println("   Pooling is essential for: DB connections, parsers, formatters");
        System.out.println();
    }

    private static void demonstrateStreaming() {
        System.out.println("🌊 Streaming Large Data");
        System.out.println("────────────────────────────────────────────");

        // Create a temp file with many lines
        File tempFile = new File("/tmp/large_file.txt");
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(tempFile))) {
            for (int i = 0; i < 10000; i++) {
                writer.write("Line " + i + ": This is a sample log entry\n");
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        // GOOD: Stream processing (constant memory)
        long lineCount = 0;
        try (Stream<String> lines = Files.lines(Paths.get(tempFile.getAbsolutePath()))) {
            lineCount = lines.filter(line -> line.contains("5000"))
                           .peek(line -> {
                               if (line.contains("5000")) {
                                   System.out.println("   Found: " + line.trim());
                               }
                           })
                           .count();
        } catch (IOException e) {
            e.printStackTrace();
        }

        System.out.println("   ✅ Processed file with streaming (constant memory usage)");
        System.out.println("   ✅ Found " + lineCount + " matching lines");
        System.out.println("   ❌ Files.readAllLines() would load entire file into memory!");
        System.out.println();

        tempFile.delete();
    }

    private static void demonstrateDirectBuffer() {
        System.out.println("💾 Direct ByteBuffer (Off-Heap)");
        System.out.println("────────────────────────────────────────────");

        int size = 1024 * 1024; // 1MB

        // On-heap buffer
        ByteBuffer heapBuffer = ByteBuffer.allocate(size);
        System.out.println("   Heap Buffer     : " + heapBuffer.getClass().getSimpleName());
        System.out.println("   Is Direct       : " + heapBuffer.isDirect());

        // Off-heap (direct) buffer
        ByteBuffer directBuffer = ByteBuffer.allocateDirect(size);
        System.out.println("   Direct Buffer   : " + directBuffer.getClass().getSimpleName());
        System.out.println("   Is Direct       : " + directBuffer.isDirect());

        System.out.println();
        System.out.println("   Direct buffers:");
        System.out.println("   ✅ Faster for I/O (no JVM heap copy to native)");
        System.out.println("   ✅ Not managed by GC (reduces GC pressure)");
        System.out.println("   ⚠️  Must manually clean: ((DirectBuffer) buf).cleaner().clean()");
        System.out.println("   ⚠️  Allocation is slower than heap buffers");
        System.out.println();
    }
}
